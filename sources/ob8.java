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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public abstract class ob8 extends psa implements as7 {
    public static final /* synthetic */ int Y3 = 0;
    public fk5 A0;
    public boolean A1;
    public boolean A2;
    public final b35 A3;
    public fk5 B0;
    public long B1;
    public float B2;
    public final zl0 B3;
    public int C0;
    public final float C1;
    public d51 C2;
    public TL_stories.TL_premium_boostsStatus C3;
    public final hib D0;
    public int D1;
    public r D2;
    public xh1 D3;
    public final xa8 E0;
    public boolean E1;
    public int E2;
    public long E3;
    public final ba8 F0;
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
    public final nb8 I1;
    public final tm I2;
    public final u98 I3;
    public final oa8 J0;
    public final qp J1;
    public final tm J2;
    public int J3;
    public tn K0;
    public jb8 K1;
    public float K2;
    public final u98 K3;
    public tn L0;
    public boolean L1;
    public long L2;
    public final ArrayList L3;
    public tm M0;
    public xbb M1;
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
    public final z87 P3;
    public long Q0;
    public oa8 Q1;
    public gk5 Q2;
    public final tm Q3;
    public long R0;
    public so2 R1;
    public final ij8 R2;
    public final tm R3;
    public boolean S0;
    public zz7 S1;
    public boolean S2;
    public final tm S3;
    public boolean T0;
    public a08 T1;
    public ma8 T2;
    public float T3;
    public boolean U0;
    public vn7 U1;
    public FrameLayout U2;
    private final Path U3;
    public boolean V0;
    public ga8 V1;
    public xb V2;
    public boolean V3;
    public final ta8 W0;
    public w02 W1;
    public boolean W2;
    public ValueAnimator W3;
    public final FrameLayout X0;
    public fk5 X1;
    public ia8 X2;
    public float X3;
    public final ul Y0;
    public ValueAnimator Y1;
    public float Y2;
    public final ImageReceiver Z0;
    public r99 Z1;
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
    public final ra8 d1;
    public xdb d2;
    public boolean d3;
    public final wx3 e1;
    public ViewPropertyAnimator e2;
    public boolean e3;
    public r8a f1;
    public final gm0 f2;
    public final ImageReceiver f3;
    public float g1;
    public final gm0 g2;
    public fm g3;
    public final oc0 h1;
    public final Paint h2;
    public final ImageReceiver h3;
    public final lb8 i1;
    public int i2;
    public dm i3;
    public final ydb j1;
    public ValueAnimator j2;
    public boolean j3;
    public qrf k1;
    public float k2;
    public boolean k3;
    public int l1;
    public float l2;
    public r99 l3;
    public a8 m1;
    public float m2;
    public boolean m3;
    public ib8 n1;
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
    public final mb8 r1;
    public boolean r2;
    public int r3;
    public final b6 s0;
    public final ns9 s1;
    public int s2;
    public int s3;
    public final o79 t0;
    public ArrayList t1;
    public final int t2;
    public u98 t3;
    public final ImageView u0;
    public int u1;
    public TextView u2;
    public float u3;
    public final w73 v0;
    public long v1;
    public n02 v2;
    public boolean v3;
    public final tfb w0;
    public boolean w1;
    public int w2;
    public o17 w3;
    public final oa8 x0;
    public boolean x1;
    public int x2;
    public a8 x3;
    public bcb y0;
    public boolean y1;
    public boolean y2;
    public a8 y3;
    public fk5 z0;
    public boolean z1;
    public y81 z2;
    public final im0 z3;

    /* JADX WARN: Multi-variable type inference failed */
    public ob8(Context context, final hib hibVar, mb8 mb8Var, w73 w73Var) {
        super(context, null);
        this.V0 = true;
        this.b1 = new ArrayList();
        this.l1 = -5;
        this.C1 = 1.0f;
        nb8 nb8Var = new nb8(this);
        this.I1 = nb8Var;
        this.k2 = -1.0f;
        this.l2 = -1.0f;
        this.m2 = -1.0f;
        this.t2 = ConnectionsManager.generateClassGuid();
        this.I2 = new tm(this);
        this.J2 = new tm(this);
        ij8 ij8Var = new ij8();
        this.R2 = ij8Var;
        this.Y2 = 1.0f;
        this.I3 = new u98(this, (byte) 0);
        this.K3 = new u98(this, (byte) 1);
        this.L3 = new ArrayList();
        this.M3 = new ArrayList();
        this.P3 = new z87(this, (byte) 8);
        this.Q3 = new tm(this);
        this.R3 = new tm(this);
        this.S3 = new tm(this);
        this.U3 = new Path();
        ij8Var.E = new nz3((Object) this, (byte) 25);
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
        this.h1 = new oc0((stb) null);
        this.D0 = hibVar;
        this.r1 = mb8Var;
        this.J1 = mb8Var.g;
        this.M1 = zg7.s1(ygc.t0).O1();
        mb8Var.l.setColor(-16777216);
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
        ra8 ra8Var = new ra8(this, context, this.W0, w73Var, hibVar);
        this.d1 = ra8Var;
        zl0 zl0Var = new zl0(w73Var, xtb.Je, 0.8f);
        this.B3 = zl0Var;
        y25 y25Var = new y25();
        y25Var.a(lo2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !mka.e()) {
            this.A3 = null;
        } else {
            b35 b35Var = new b35(y25Var);
            this.A3 = b35Var;
            b35Var.l(ol.M(8.0f));
            y25Var = b35Var;
        }
        zoc zocVar = new zoc(this);
        im0 im0Var = new im0(y25Var, y25Var, y25Var);
        im0Var.h = zocVar;
        im0Var.i = this;
        this.z3 = im0Var;
        this.f2 = im0Var.c(this, zl0Var, false);
        gm0 c = im0Var.c(this, zl0Var, false);
        this.g2 = c;
        c.v(ol.M(32.0f));
        ta8 ta8Var = new ta8(this, context, mb8Var, hibVar);
        this.W0 = ta8Var;
        ta8Var.setClipChildren(false);
        this.e1 = new wx3(this.w2, ta8Var);
        ta8Var.addView(ra8Var, tye.c(-1.0f, -1));
        xa8 xa8Var = new xa8(this, getContext(), hibVar.E, hibVar, w73Var);
        this.E0 = xa8Var;
        xa8Var.b0.setOnClickListener(new v98(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.H0 = imageView;
        imageView.setImageDrawable(mb8Var.m);
        int M = ol.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new v98(this, (byte) 2));
        imageView.setContentDescription(pf6.M0(2131745174, null));
        e5f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(mb8Var.n);
        imageView2.setPadding(M, M, M, M);
        oa8 oa8Var = new oa8(this, getContext(), (byte) 1);
        this.J0 = oa8Var;
        tn tnVar = this.L0;
        if (tnVar != null) {
            tnVar.setCallback(oa8Var);
        }
        oa8Var.setWillNotDraw(false);
        oa8Var.setOnClickListener(new v98(this, (byte) 3));
        oa8 oa8Var2 = new oa8(this, getContext(), (byte) 2);
        this.x0 = oa8Var2;
        tn tnVar2 = this.K0;
        if (tnVar2 != null) {
            tnVar2.setCallback(oa8Var2);
        }
        oa8Var2.setWillNotDraw(false);
        byte b = 4;
        oa8Var2.setOnClickListener(new v98(this, b));
        oa8Var2.setOnLongClickListener(new v0(this, hibVar, b));
        bcb bcbVar = new bcb(context, mb8Var);
        this.y0 = bcbVar;
        bcbVar.setPadding(M, M, M, M);
        oa8Var2.addView(this.y0, tye.e(40, 40, 3));
        oa8Var.addView(imageView2, tye.e(40, 40, 3));
        e5f.b(oa8Var2, 0.3f, 5.0f);
        e5f.b(oa8Var, 0.3f, 5.0f);
        final byte b2 = 1;
        ulVar.A1 = true;
        ulVar.p0(ta8Var);
        ns9 ns9Var = new ns9(10);
        this.s1 = ns9Var;
        ta8Var.setOutlineProvider(ns9Var);
        ta8Var.setClipToOutline(true);
        addView(ta8Var);
        lb8 lb8Var = new lb8(context, nb8Var);
        this.i1 = lb8Var;
        lb8Var.setOnClickListener(new View.OnClickListener(this) { // from class: w98
            public final /* synthetic */ ob8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                hib hibVar2 = hibVar;
                ob8 ob8Var = this.b;
                switch (b3) {
                    case 0:
                        if (!ob8Var.I1.h()) {
                            ob8Var.Z0(true);
                            break;
                        } else {
                            hibVar2.T();
                            if (!hib.D1) {
                                zg7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            ob8Var.s0.setContentDescription(pf6.M0(!hib.D1 ? 2131748057 : 2131743490, null));
                            break;
                        }
                    default:
                        long j = ygc.h(ob8Var.w2).n;
                        long j2 = ob8Var.v1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                hibVar2.L(bw1.ga(j2));
                                break;
                            } else {
                                hibVar2.L(ProfileActivity.Q2(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = ny6.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", ob8Var.v1);
                            hibVar2.L(new dq6(j3, null));
                            break;
                        }
                }
            }
        });
        ta8Var.addView(lb8Var, tye.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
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
        linearLayout.addView(imageView, tye.r(40, 40, 5));
        linearLayout.addView(oa8Var, tye.r(40, 40, 5));
        linearLayout.addView(oa8Var2, tye.r(40, 40, 5));
        addView(linearLayout, tye.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.q0 = imageView3;
        imageView3.setImageDrawable(mb8Var.q);
        imageView3.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        imageView3.setBackground(xtb.f0(-1, 1, -1));
        imageView3.setContentDescription(pf6.M0(2131754834, null));
        ta8Var.addView(imageView3, tye.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.r0 = imageView4;
        imageView4.setImageDrawable(mb8Var.r);
        imageView4.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        imageView4.setBackground(xtb.f0(-1, 1, -1));
        imageView4.setContentDescription(pf6.M0(2131754803, null));
        ta8Var.addView(imageView4, tye.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new ov7(hibVar, (byte) 8));
        imageView3.setOnClickListener(new uh(this, w73Var, hibVar, context, mb8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.s0 = b6Var;
        ta8Var.addView(b6Var, tye.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        o79 o79Var = new o79(context);
        this.t0 = o79Var;
        o79Var.setPadding(ol.M(6.0f), ol.M(6.0f), ol.M(6.0f), ol.M(6.0f));
        b6Var.addView(o79Var);
        ImageView imageView5 = new ImageView(context);
        this.u0 = imageView5;
        imageView5.setPadding(ol.M(6.0f), ol.M(6.0f), ol.M(6.0f), ol.M(6.0f));
        imageView5.setImageDrawable(mb8Var.t);
        b6Var.addView(imageView5);
        imageView5.setVisibility(8);
        tfb tfbVar = new tfb(context);
        this.w0 = tfbVar;
        tfbVar.setOnClickListener(new v98(this, (byte) 0));
        ta8Var.addView(tfbVar, tye.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b3 = 0;
        b6Var.setOnClickListener(new View.OnClickListener(this) { // from class: w98
            public final /* synthetic */ ob8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                hib hibVar2 = hibVar;
                ob8 ob8Var = this.b;
                switch (b32) {
                    case 0:
                        if (!ob8Var.I1.h()) {
                            ob8Var.Z0(true);
                            break;
                        } else {
                            hibVar2.T();
                            if (!hib.D1) {
                                zg7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            ob8Var.s0.setContentDescription(pf6.M0(!hib.D1 ? 2131748057 : 2131743490, null));
                            break;
                        }
                    default:
                        long j = ygc.h(ob8Var.w2).n;
                        long j2 = ob8Var.v1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                hibVar2.L(bw1.ga(j2));
                                break;
                            } else {
                                hibVar2.L(ProfileActivity.Q2(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = ny6.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", ob8Var.v1);
                            hibVar2.L(new dq6(j3, null));
                            break;
                        }
                }
            }
        });
        this.j1 = new ydb(this, mb8Var);
        ta8Var.addView(xa8Var, tye.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.G0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        ba8 ba8Var = new ba8(this, context, hibVar, hibVar.w, view, frameLayout, hibVar);
        this.F0 = ba8Var;
        ta8Var.addView(view, tye.e(-1, es7.d3, 87));
        ta8Var.addView(ba8Var, tye.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        ta8Var.addView(frameLayout, tye.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = ol.M(20.0f);
        int o = lo2.o(-1, 100);
        b6Var.setBackground(xtb.i0(M2, M2, M2, M2, 0, o, o));
        int M3 = ol.M(20.0f);
        int o2 = lo2.o(-1, 100);
        imageView3.setBackground(xtb.i0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = ol.M(20.0f);
        int o3 = lo2.o(-1, 100);
        imageView4.setBackground(xtb.i0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = ol.M(20.0f);
        int o4 = lo2.o(-1, 100);
        imageView.setBackground(xtb.i0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = ol.M(20.0f);
        int o5 = lo2.o(-1, 100);
        oa8Var2.setBackground(xtb.i0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = ol.M(20.0f);
        int o6 = lo2.o(-1, 100);
        oa8Var.setBackground(xtb.i0(M7, M7, M7, M7, 0, o6, o6));
        isb isbVar = xa8Var.W;
        View m = isbVar.m(context);
        ol.C2(m);
        addView(m);
        isbVar.D = new us1(this, (byte) 2);
        isbVar.Q(this);
    }

    public static void S0(wbb wbbVar, ImageReceiver imageReceiver, String str) {
        if (wbbVar.s) {
            imageReceiver.Y(null, null, dr5.g(wbbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(dr5.g(wbbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public k5 getAccountInstance() {
        return k5.a(this.w2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.I2.c;
        r9a r9aVar = this.D0.x;
        return (1.0f - (r9aVar == null ? 0.0f : r9aVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        hib hibVar;
        if (!this.I1.f || (hibVar = this.D0) == null || hibVar.B0 == null || x0(true)) {
            return 0L;
        }
        return hibVar.B0.m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.Z1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0(ViewGroup viewGroup, float f, float f2, boolean z) {
        fk5 fk5Var;
        z30 z30Var;
        ux uxVar;
        if (viewGroup != null) {
            fk5 fk5Var2 = this.z0;
            if ((fk5Var2 == null || !fk5Var2.W) && ((fk5Var = this.A0) == null || !fk5Var.W)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        xa8 xa8Var = this.E0;
                        if (childAt == xa8Var) {
                            Rect rect = ol.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                adb adbVar = xa8Var.b0;
                                if (adbVar.x == 1.0f && !xa8Var.s0) {
                                    if (top > adbVar.getTranslationY() + (xa8Var.r0.getTop() - xa8Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = ol.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.W0 || (z30Var = this.G2) == null || (uxVar = (ux) z30Var.e) == null || !A0(uxVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            ra8 ra8Var = this.d1;
                            if (childAt == ra8Var && ra8Var.b == null && (f < ol.M(60.0f) || f > viewGroup.getMeasuredWidth() - ol.M(60.0f))) {
                                Matrix matrix = ra8Var.e;
                                float[] fArr = ra8Var.f;
                                for (int i2 = 0; i2 < ra8Var.getChildCount(); i2++) {
                                    View childAt2 = ra8Var.getChildAt(i2);
                                    if (childAt2 != ra8Var.d && (childAt2 instanceof wfb)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                ba8 ba8Var = this.F0;
                                if (childAt == ba8Var) {
                                    nub nubVar = ba8Var.f;
                                    ru ruVar = ba8Var.c;
                                    nub nubVar2 = ba8Var.f;
                                    nubVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - ba8Var.getX()) - nubVar2.getX()), (int) ((f2 - ba8Var.getY()) - nubVar2.getY()))) {
                                        if (ba8Var.g0) {
                                            continue;
                                        } else if (!this.p2) {
                                            if (f2 <= ba8Var.r() + ba8Var.getY() && ruVar.F(f, (f2 - ba8Var.getY()) - ruVar.getY()) == null) {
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
                                            ga8 ga8Var = this.V1;
                                            if (ga8Var != null && childAt == ga8Var.getRecordCircle()) {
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
        ta8 ta8Var = this.W0;
        float x2 = view.getX() + ta8Var.getX() + x;
        float y = view.getY() + ta8Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }

    public final boolean C0() {
        qbb qbbVar;
        hib hibVar = this.D0;
        return (hibVar == null || (qbbVar = hibVar.O0) == null || qbbVar.e != 4) ? false : true;
    }

    public final boolean D0() {
        TLRPC.User X1;
        return C0() && (X1 = zg7.s1(this.w2).X1(Long.valueOf(this.D0.O0.d))) != null && X1.bot && X1.bot_can_edit;
    }

    public abstract boolean E0();

    public final void F0(ValueAnimator valueAnimator) {
        this.X3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-ol.M(8.0f)) * this.X3;
        lb8 lb8Var = this.i1;
        lb8Var.setTranslationY(f);
        lb8Var.setAlpha(1.0f - this.X3);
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
        oa8 oa8Var = this.Q1;
        if (oa8Var != null) {
            oa8Var.setTranslationY(ol.M(8.0f) * this.X3);
            this.Q1.setAlpha(1.0f - this.X3);
        }
        tfb tfbVar = this.w0;
        if (tfbVar != null) {
            tfbVar.setTranslationY((-ol.M(8.0f)) * this.X3);
            tfbVar.setAlpha(1.0f - this.X3);
        }
        this.E0.setAlpha(1.0f - this.X3);
        jb8 jb8Var = this.K1;
        float f5 = jb8Var == null ? 0.0f : ((yhb) jb8Var).d.W;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        oa8 oa8Var2 = this.x0;
        if (oa8Var2 != null) {
            oa8Var2.setAlpha((1.0f - this.X3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.H0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.X3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        oa8 oa8Var3 = this.J0;
        if (oa8Var3 != null) {
            oa8Var3.setAlpha((1.0f - this.X3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ga8 ga8Var = this.V1;
        if (ga8Var != null) {
            ga8Var.setAlpha(1.0f - this.X3);
            invalidate();
        }
        this.W0.invalidate();
    }

    public final void G0(fa9 fa9Var) {
        boolean z;
        TLRPC.Reaction reaction;
        nb8 nb8Var = this.I1;
        TL_stories.StoryItem storyItem = nb8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && fa9Var == null) {
            d0();
            this.M1.i0(this.v1, nb8Var.a, null);
        } else if (fa9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hw6.d0(this.w2).r.get("❤");
            if (tL_availableReaction != null) {
                this.j3 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = ba9.a();
                dr5 b = dr5.b(document);
                ImageReceiver imageReceiver = this.f3;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().I(0, false, true);
                }
                this.k3 = true;
                this.M1.i0(this.v1, nb8Var.a, fa9.c(tL_availableReaction));
            }
        } else {
            d0();
            this.M1.i0(this.v1, nb8Var.a, fa9Var);
        }
        TL_stories.StoryItem storyItem2 = nb8Var.a;
        oa8 oa8Var = this.x0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.y0.setReaction(null);
            oa8Var.setContentDescription(pf6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.y0.setReaction(fa9.d(reaction));
            oa8Var.setContentDescription(pf6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.x1 && z2) {
            TL_stories.StoryItem storyItem3 = nb8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = nb8Var.a.views;
            int i = storyViews.reactions_count + (z ? 1 : -1);
            storyViews.reactions_count = i;
            if (i < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = nb8Var.a;
        ia9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        k1(true);
    }

    public final void H0() {
        xd6 xd6Var;
        if (this.H3 == null) {
            hib hibVar = this.D0;
            if (hibVar != null && (xd6Var = hibVar.B0) != null) {
                if (xd6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = zg7.s1(this.w2).L1(this.v1, true);
            this.H3 = L1;
            ga8 ga8Var = this.V1;
            if (ga8Var == null || L1 == null) {
                return;
            }
            ga8Var.H2(true);
        }
    }

    public final boolean I0() {
        ga8 ga8Var = this.V1;
        if (ga8Var == null) {
            return false;
        }
        boolean z = ga8Var.o3;
        if (z) {
            ga8Var.h2();
        }
        ol.e3(new u98(this, (byte) 5), 300L);
        return z;
    }

    public final void J0() {
        long j;
        aa8 aa8Var;
        ky0 ky0Var;
        int i;
        zg7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.V1.getTextWithEntities();
        long e = ygc.h(this.w2).e();
        TLRPC.Peer l = this.D0.B0.l();
        if (l != null) {
            e = uh3.n(l);
        }
        Context context = getContext();
        int i2 = this.w2;
        String r = uh3.r(i2, this.v1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.E3;
        aa8 aa8Var2 = new aa8(this, (byte) 0);
        w73 w73Var = new w73();
        ky0 ky0Var2 = new ky0(1, (stb) w73Var, context, false);
        ky0Var2.F();
        ky0Var2.u0 = false;
        LinearLayout j3 = dn9.j(context, 1);
        ky0Var2.N = j3;
        int[] iArr = zg7.s1(i2).U3;
        CharSequence j0 = t87.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j2;
            aa8Var = aa8Var2;
            ky0Var = ky0Var2;
            i = ((om[]) spannable.getSpans(0, j0.length(), om.class)).length + ((px3[]) spannable.getSpans(0, j0.length(), px3.class)).length;
        } else {
            j = j2;
            aa8Var = aa8Var2;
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
        nd6 nd6Var = new nd6();
        nd6Var.c = e;
        nd6Var.f = textWithEntities;
        nd6Var.g = jArr[0];
        id6 id6Var = new id6(i2, context, true);
        LinearLayout j4 = dn9.j(context, 0);
        gd gdVar = new gd(context, pf6.M0(2131748557, null), w73Var);
        j4.addView(gdVar, tye.q(-1, -1, 1.0f, es7.w1, 0, 0, 5, 0));
        gd gdVar2 = new gd(context, pf6.M0(2131748558, null), w73Var);
        j4.addView(gdVar2, tye.q(-1, -1, 1.0f, es7.w1, 5, 0, 5, 0));
        gd gdVar3 = new gd(context, pf6.M0(2131748559, null), w73Var);
        j4.addView(gdVar3, tye.q(-1, -1, 1.0f, es7.w1, 5, 0, 0, 0));
        xj5 xj5Var = new xj5(context, w73Var, r6);
        aa8 aa8Var3 = aa8Var;
        qic[] qicVarArr = {new wj5(jArr, a61Var, new mo2[1], nd6Var, id6Var, i2, gdVar, gdVar2, gdVar3, xj5Var, new boolean[]{true}, (byte) 0)};
        id6Var.set(nd6Var);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = zg7.s1(i2).l4.U2.f();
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
        xj5Var.f0 = iArr5;
        xj5Var.setValue((int) jArr[0]);
        j3.addView(xj5Var, tye.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        qicVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j3.addView(j4, tye.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = xtb.j5;
        TextView b = u6f.b(context, 20.0f, i10, true, w73Var);
        dn9.q(b, 17, null, 2131748554);
        j3.addView(b, tye.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = u6f.b(context, 14.0f, i10, false, w73Var);
        b2.setGravity(17);
        dn9.r(null, null, 2131748555, new Object[]{r}, b2);
        j3.addView(b2, tye.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j3.addView(id6Var, tye.t(-2, -2, 17, 42, 22, 42, 20));
        j3.addView(a61Var, tye.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        ky0Var.show();
        a61Var.setOnClickListener(new uz4(aa8Var3, jArr, ky0Var, (byte) 4));
    }

    public final void K0() {
        nb8 nb8Var = this.I1;
        if (nb8Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = nb8Var.a.id;
        tL_stories_exportStoryLink.peer = zg7.s1(this.w2).j1(this.v1);
        ConnectionsManager.getInstance(this.w2).sendRequest(tL_stories_exportStoryLink, new na8());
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
        ((yhb) this.K1).h(this.C2);
    }

    public final void M0() {
        Bundle bundle = new Bundle();
        long j = this.v1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = zg7.s1(this.w2).S0(this.v1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.D0.L(new bw1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((uv9) r5).U == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((nv9) r5).b0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        xd6 xd6Var;
        sj8 sj8Var;
        sj8 sj8Var2;
        if (!this.E1) {
            this.G2.e = null;
            return;
        }
        nb8 nb8Var = this.I1;
        if (!nb8Var.f) {
            if (!nb8Var.e) {
                ve4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((yhb) this.K1).c(null, null, 0L, this.G2);
                z30 z30Var = this.G2;
                z30Var.e = null;
                z30Var.a = false;
                return;
            }
            if (nb8Var.c() == null || !new File(this.I1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.I1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.v1;
                    try {
                        document2 = xbb.B(this.w2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.I1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = qe4.H(this.w2).G(this.I1.a);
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
                            sb.append(URLEncoder.encode(qe4.C(document2), "UTF-8"));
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
                            Uri parse = Uri.parse("tg://" + qe4.s(null, document2) + sb.toString());
                            ve4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.L2 = (long) (t87.H0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((yhb) this.K1).c(document, uri, j, this.G2);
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
                ve4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.L2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                ve4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((yhb) this.K1).c(document, uri, j, this.G2);
            this.W0.invalidate();
            return;
        }
        jb8 jb8Var = this.K1;
        TL_stories.StoryItem storyItem3 = nb8Var.a;
        long j2 = this.v1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        TLRPC.InputGroupCall inputGroupCall = tL_messageMediaVideoStream.call;
        z30 z30Var2 = this.G2;
        yhb yhbVar = (yhb) jb8Var;
        yhbVar.i(true, true);
        xd6 xd6Var2 = yhbVar.d.B0;
        if (xd6Var2 == null || xd6Var2.b != j2 || !xd6Var2.i(inputGroupCall)) {
            yd6 yd6Var = yhbVar.d.E0;
            if (yd6Var != null) {
                yd6Var.e(j2, null);
                yd6 yd6Var2 = yhbVar.d.E0;
                yd6Var2.getClass();
                zsb zsbVar = yd6Var2.c;
                if (zsbVar != null) {
                    zsbVar.a();
                }
                ee6 ee6Var = yd6Var2.e;
                if (ee6Var != null) {
                    if (ee6Var.d != 0 || ee6Var.e != 0) {
                        ee6Var.e = 0;
                        ee6Var.d = 0;
                        ee6Var.requestLayout();
                    }
                    y81 y81Var = yd6Var2.f;
                    y81Var.c = null;
                    y81Var.invalidate();
                }
                yd6Var2.y = false;
                yd6Var2.f(false, false);
            }
            be6 be6Var = be6.E;
            if (be6Var == null || be6Var.b == null || (sj8Var2 = be6Var.a) == null || !sj8Var2.g() || !be6Var.b.i(inputGroupCall)) {
                xd6Var = null;
            } else {
                xd6Var = be6Var.b;
                if (be6Var.a != null) {
                    pj8 pj8Var = be6Var.e;
                    be6Var.e = null;
                    ae6 ae6Var = be6Var.d;
                    if (ae6Var != null) {
                        ae6Var.a = null;
                    }
                    de6 de6Var = be6Var.f;
                    be6Var.f = null;
                    be6Var.a.a(new u65(pj8Var, de6Var, (byte) 8));
                }
            }
            hib hibVar = yhbVar.d;
            xd6 xd6Var3 = hibVar.B0;
            if (xd6Var3 != null && xd6Var3 != xd6Var) {
                if (xd6Var3.n || be6.a(xd6Var3)) {
                    if (xd6Var == null) {
                        hib hibVar2 = yhbVar.d;
                        yd6 yd6Var3 = hibVar2.E0;
                        xd6 xd6Var4 = hibVar2.B0;
                        if (xd6Var4 instanceof uv9) {
                            ee6 ee6Var2 = yd6Var3.e;
                            if (ee6Var2 != null) {
                            }
                        } else if (xd6Var4 instanceof nv9) {
                            zsb zsbVar2 = yd6Var3.c;
                            if (zsbVar2 == null) {
                                zsbVar2 = null;
                            }
                            if (zsbVar2 != null) {
                            }
                        } else {
                            yd6Var3.getClass();
                        }
                    }
                    yhbVar.d.B0.d();
                } else {
                    yhbVar.d.B0.h();
                }
                hibVar = yhbVar.d;
                hibVar.B0 = null;
            }
            if (xd6Var != null) {
                hibVar.B0 = xd6Var;
            }
            be6 be6Var2 = be6.E;
            if (be6Var2 != null && (sj8Var = be6Var2.a) != null && sj8Var.g()) {
                be6Var2.a.b();
            }
            hib hibVar3 = yhbVar.d;
            gib gibVar = hibVar3.A0;
            if (gibVar != null) {
                gibVar.release(null);
                hibVar3 = yhbVar.d;
                hibVar3.A0 = null;
            }
            z30 z30Var3 = hibVar3.G0;
            if (z30Var3 != null) {
                z30Var3.c = null;
                z30Var3.b = null;
                z30Var3.a = false;
                z30Var3.e = null;
                z30Var3.f = null;
                z30Var3.d = null;
                z30Var3.m();
                hibVar3 = yhbVar.d;
                hibVar3.G0 = null;
            }
            if (hibVar3.B0 == null) {
                xd6 xd6Var5 = xd6.N;
                if (xd6Var5 == null || !xd6Var5.i(inputGroupCall)) {
                    hib hibVar4 = yhbVar.d;
                    hibVar4.B0 = xd6.g(yhbVar.c, hibVar4.h, storyItem3, j2, i, z, inputGroupCall, false, false);
                } else {
                    yhbVar.d.B0 = xd6.N;
                }
            }
            hib hibVar5 = yhbVar.d;
            hibVar5.E0.a(hibVar5.B0);
            hib hibVar6 = yhbVar.d;
            xd6 xd6Var6 = hibVar6.B0;
            be6 be6Var3 = be6.E;
            if (be6Var3 == null) {
                be6Var3 = new be6();
                be6.E = be6Var3;
            }
            sj8 sj8Var3 = be6Var3.a;
            if (sj8Var3 != null && sj8Var3.f()) {
                sj8 sj8Var4 = be6Var3.a;
                if (sj8Var4.c != 0) {
                    if (be6Var3.b != xd6Var6) {
                        sj8Var4.b();
                    }
                    hib hibVar7 = yhbVar.d;
                    hibVar7.G0 = z30Var2;
                    z30Var2.a = false;
                    z30Var2.e = hibVar7.z0;
                    z30Var2.f = hibVar7.E0.getVideoTextureView();
                    hib hibVar8 = yhbVar.d;
                    z30 z30Var4 = hibVar8.G0;
                    yd6 yd6Var4 = hibVar8.E0;
                    yd6Var4.getClass();
                    z30Var4.d = null;
                    z30Var4.b = hibVar8.B0;
                    yd6Var4.e(j2, z30Var4);
                    yhbVar.d.G0.m();
                }
            }
            be6Var3.c = hibVar6;
            be6Var3.c(xd6Var6);
            sj8 sj8Var5 = be6Var3.a;
            if (sj8Var5 == null || !sj8Var5.f()) {
                be6Var3.a = ee3.b().h(be6Var3);
            }
            zd6 zd6Var = be6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.H1;
            LaunchActivity launchActivity2 = be6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.a1.remove(zd6Var);
                }
                be6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.a1.add(zd6Var);
                }
            }
            be6Var3.a.e();
            hib hibVar72 = yhbVar.d;
            hibVar72.G0 = z30Var2;
            z30Var2.a = false;
            z30Var2.e = hibVar72.z0;
            z30Var2.f = hibVar72.E0.getVideoTextureView();
            hib hibVar82 = yhbVar.d;
            z30 z30Var42 = hibVar82.G0;
            yd6 yd6Var42 = hibVar82.E0;
            yd6Var42.getClass();
            z30Var42.d = null;
            z30Var42.b = hibVar82.B0;
            yd6Var42.e(j2, z30Var42);
            yhbVar.d.G0.m();
        }
        this.W0.invalidate();
    }

    public final void O0() {
        nb8 nb8Var = this.I1;
        TL_stories.StoryItem storyItem = nb8Var.a;
        if ((storyItem == null && nb8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = nb8Var.f();
        boolean z = nb8Var.e;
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
                ve4.g(e, true);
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
                            dda.S(getAccountInstance(), null, null, parse, null, null, this.v1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            dda.S(getAccountInstance(), T0, str2, null, null, null, this.v1, null, null, storyItem, null, true, null, null);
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
            o79 o79Var = this.t0;
            if (z) {
                if (this.D0.a && Build.VERSION.SDK_INT < 33) {
                    hib hibVar = ((yhb) this.K1).d;
                    hibVar.l1 = true;
                    hibVar.U();
                    z87 z87Var = this.P3;
                    ol.r(z87Var);
                    ol.e3(z87Var, 100L);
                }
                N0(j);
                f1();
                o79Var.setAnimation(this.r1.u);
                this.E1 = true;
                this.i1.a.getImageReceiver().v0(true, true);
                nb8 nb8Var = this.I1;
                if (nb8Var.a != null) {
                    ve4.b("StoryViewer displayed story dialogId=" + this.v1 + " storyId=" + nb8Var.a.id + " " + nb8Var.d());
                }
            } else {
                h0();
                o79Var.a();
                this.f1 = null;
                this.F2 = false;
                this.I2.e(true, 0.0f);
                this.W0.invalidate();
                invalidate();
                i0();
                hib hibVar2 = ((yhb) this.K1).d;
                hibVar2.I0 = false;
                hibVar2.U();
            }
            this.Y0.T(this.E1 ? 3 : 2);
            this.Z0.T(this.E1 ? 2 : 0);
            this.a1.T(this.E1 ? 2 : 0);
            if (this.w1 || this.x1) {
                xbb xbbVar = this.M1;
                long j2 = this.v1;
                boolean z2 = this.E1;
                am6 am6Var = xbbVar.m;
                jpc jpcVar = (jpc) am6Var.f(j2);
                if (jpcVar == null) {
                    jpcVar = new jpc(xbbVar.a, j2, xbbVar);
                    am6Var.k(j2, jpcVar);
                }
                jpcVar.b(z2);
            }
        }
    }

    public final void R0(int i, long j) {
        if (this.v1 != j) {
            nb8 nb8Var = this.I1;
            nb8Var.b = null;
            nb8Var.a = null;
        }
        this.v1 = j;
        this.t1 = null;
        g0(i);
        TL_stories.PeerStories peerStories = this.D0.Q0;
        xbb xbbVar = this.M1;
        boolean z = true;
        if (peerStories != null) {
            xbbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = xbbVar.x(j);
        if (x == null) {
            x = xbbVar.y(j);
        } else {
            z = false;
        }
        xbbVar.U(x, z);
    }

    public final void T0(long j, boolean z, boolean z2) {
        if (!z && j == this.F3 && this.G3 == z2) {
            return;
        }
        this.F3 = j;
        this.G3 = z2;
        lb8 lb8Var = this.i1;
        if (j < 0) {
            TLRPC.Chat M0 = zg7.s1(this.w2).M0(Long.valueOf(-j));
            cg0 cg0Var = lb8Var.b;
            cg0 cg0Var2 = lb8Var.b;
            cg0Var.l(ol.B2(M0 == null ? "" : M0.title), false);
            if (M0 == null || !M0.verified) {
                cg0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(es7.d4);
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
            lb8Var.b.l(pf6.M0(2131745356, null), false);
            lb8Var.b.i(null);
            return;
        }
        TLRPC.User X1 = zg7.s1(this.w2).X1(Long.valueOf(j));
        if (X1 == null || !X1.verified) {
            lb8Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(es7.d4);
            po2 po2Var2 = new po2(mutate2, null);
            po2Var2.x = true;
            int M3 = ol.M(16.0f);
            int M4 = ol.M(16.0f);
            po2Var2.h = M3;
            po2Var2.n = M4;
            lb8Var.b.i(po2Var2);
        }
        if (X1 != null) {
            lb8Var.b.l(sx3.m(ol.B2(ix2.p(X1)), lb8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            lb8Var.b.l(null, false);
        }
    }

    public final void U0(float f, float f2, r8a r8aVar) {
        this.g1 = f;
        this.u3 = 1.0f / f2;
        if (this.f1 != r8aVar) {
            this.f1 = r8aVar;
            if (r8aVar != null) {
                ImageReceiver imageReceiver = r8aVar.a;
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
        nb8 nb8Var = this.I1;
        if (nb8Var.a != null) {
            hib hibVar = this.D0;
            if (hibVar.f != null) {
                String b = nb8Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.H1.startActivityForResult(Intent.createChooser(intent, pf6.M0(2131744489, null)), 500);
                    return;
                }
                ma8 ma8Var = new ma8(this, hibVar.f.getContext(), b, b, zg7.s1(this.w2).j5() && (!(this.x1 || mhc.C(this.v1)) || ne2.t0(this.x1 ? zg7.s1(this.w2).M0(Long.valueOf(-this.v1)) : null)), new nv0(this.v0, (byte) 5));
                this.T2 = ma8Var;
                ma8Var.Z1 = true;
                TL_stories.StoryItem storyItem = nb8Var.a;
                storyItem.dialogId = this.v1;
                ma8Var.w2 = storyItem;
                ma8Var.j2 = new co4((Object) this, (byte) 24);
                ((yhb) this.K1).h(ma8Var);
            }
        }
    }

    public final void W0() {
        ta8 ta8Var = this.W0;
        w73 w73Var = this.v0;
        new b41(ta8Var, w73Var).t(pf6.M0(2131743474, null), w73Var).j();
    }

    public final void X0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.v0, getContext());
        String M0 = pf6.M0(R.string.AppName, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        alertDialog$Builder.j(pf6.M0(2131747545, null), null);
        pdVar.U = pf6.M0(2131746932, null);
        ((yhb) this.K1).h(pdVar);
    }

    public final void Y0(boolean z) {
        if (this.m3 != z) {
            nb8 nb8Var = this.I1;
            if (nb8Var.a != null) {
                this.m3 = z;
                byte b = 0;
                if (z) {
                    this.l3.setVisibility(0);
                }
                this.l3.setStoryItem(nb8Var.a);
                hib hibVar = ((yhb) this.K1).d;
                hibVar.p1 = z;
                hibVar.U();
                if (!z) {
                    if (this.l3.getReactionsWindow() != null) {
                        this.l3.getReactionsWindow().e();
                    }
                    this.l3.animate().alpha(0.0f).setDuration(150L).setListener(new ea8(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n3, z ? 1.0f : 0.0f);
                this.l3.setTransitionProgress(this.n3);
                ofFloat.addUpdateListener(new y98(this, (byte) 1));
                ofFloat.addListener(new da8(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(j63.g);
                ofFloat.start();
            }
        }
    }

    public final void Z0(boolean z) {
        if (this.A0 == null) {
            fk5 fk5Var = new fk5(getContext(), 1);
            fk5Var.o(1.0f, -56.0f);
            this.A0 = fk5Var;
            fk5Var.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
            this.W0.addView(this.A0, tye.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.A0.u(pf6.M0(z ? 2131744247 : 2131744097, null));
        this.A0.w();
    }

    public final void a1() {
        if (this.A1) {
            return;
        }
        byte b = 1;
        if (this.y1) {
            if (this.C3 != null && this.D3 != null) {
                j86.i1(new ov0(this, (byte) 9), this.C3, this.D3, this.v1, true);
                return;
            }
            hib hibVar = this.D0;
            if (hibVar != null) {
                hibVar.k1 = true;
                hibVar.U();
            }
            zg7.s1(this.w2).G0().a(this.v1, new aa8(this, b));
            return;
        }
        ga8 ga8Var = this.V1;
        int i = -this.l1;
        this.l1 = i;
        ol.B3(i, ga8Var, null);
        vx0.E.a();
        String r = this.v1 >= 0 ? mhc.r(zg7.s1(this.w2).X1(Long.valueOf(this.v1))) : "";
        boolean L3 = zg7.s1(this.w2).L3();
        w73 w73Var = this.v0;
        ta8 ta8Var = this.W0;
        (L3 ? new b41(ta8Var, w73Var).Q(R.raw.star_premium_2, 36, ol.T2(pf6.a0(null, null, 2131743399, r))) : new b41(ta8Var, w73Var).K(R.raw.star_premium_2, ol.T2(pf6.a0(null, null, 2131743399, r)), pf6.M0(2131743400, null), new u98(this, (byte) 11))).j();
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
        ob8 currentPeerView;
        r rVar = this.D2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.v1;
        TL_stories.StoryItem storyItem = this.I1.a;
        hib hibVar = this.D0;
        hibVar.getClass();
        if (j != 0 && storyItem != null) {
            hib.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.c3 = true;
        xhb xhbVar = hibVar.o0;
        if (xhbVar != null && (currentPeerView = xhbVar.getCurrentPeerView()) != null) {
            currentPeerView.k0();
        }
        if (z) {
            t31 J = new b41(this.W0, this.v0).J(R.raw.forward, pf6.M0(2131748226, null), pf6.M0(2131743190, null), 5000, false, new u98(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        zg7.s1(this.w2).r0(this.v1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c1(long j) {
        String str;
        boolean z;
        TLRPC.Chat chat;
        int i = this.w2;
        if (j > 0) {
            TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            chat = X1;
        } else {
            TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            chat = M0;
        }
        ol.e3(new st0(this, zg7.s1(this.w2), j, !z, str, chat), 200L);
    }

    public final void d0() {
        bcb bcbVar = this.y0;
        bcbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new cl(bcbVar, (byte) 1)).setDuration(150L).start();
        int M = ol.M(8.0f);
        bcb bcbVar2 = new bcb(getContext(), this.r1);
        this.y0 = bcbVar2;
        bcbVar2.setPadding(M, M, M, M);
        this.y0.setAlpha(0.0f);
        this.y0.setScaleX(0.8f);
        this.y0.setScaleY(0.8f);
        this.y0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.x0.addView(this.y0, tye.e(40, 40, 3));
        this.k3 = false;
    }

    public final void d1() {
        if (zg7.s1(this.w2).j5()) {
            File f = this.I1.f();
            if (f == null || !f.exists()) {
                X0();
                return;
            }
            ma8 ma8Var = this.T2;
            if (ma8Var != null) {
                ma8Var.dismiss();
            }
            ol.e3(new u98(this, (byte) 8), 120L);
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xd6 xd6Var;
        int i3 = es7.y5;
        hib hibVar = this.D0;
        boolean z = false;
        if (i == i3 || (i == es7.A5 && hibVar.O0 == objArr[0])) {
            jb8 jb8Var = this.K1;
            if (jb8Var == null || !((yhb) jb8Var).d.H0) {
                if (this.E1) {
                    j1();
                    if (this.u1 == 0) {
                        if (this.y2) {
                            return;
                        }
                        this.y2 = true;
                        ((yhb) this.K1).j();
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
                TL_stories.PeerStories peerStories = hibVar.Q0;
                if (peerStories != null) {
                    this.M1.U(peerStories, true);
                } else {
                    long j = this.v1;
                    if (j != 0) {
                        xbb xbbVar = this.M1;
                        TL_stories.PeerStories x = xbbVar.x(j);
                        if (x == null) {
                            x = xbbVar.y(j);
                            z = true;
                        }
                        xbbVar.U(x, z);
                    }
                }
                a8 a8Var = this.m1;
                if (a8Var != null) {
                    a8Var.animate().alpha((this.M1.L(this.v1) && this.I1.e && !mka.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == es7.n3) {
            e1(false);
            return;
        }
        if (i == es7.l4) {
            this.E0.b0.invalidate();
            return;
        }
        if (i == es7.G5) {
            j0(true);
            return;
        }
        if (i == es7.c3) {
            jy n = zg7.s1(this.w2).O1().n();
            if (n == null || !n.a(this.w2, 1) || this.K1 == null) {
                return;
            }
            ov0 ov0Var = new ov0(this, (byte) 9);
            Context X = ol.X(getContext());
            if (X == null) {
                X = LaunchActivity.H1;
            }
            ((yhb) this.K1).h(new j86(n.b(), this.w2, null, X, ov0Var));
            return;
        }
        if (i == es7.j3) {
            TL_account.RequirementToContact O2 = zg7.s1(this.w2).O2(this.v1);
            boolean z2 = this.v1 >= 0 && !ygc.h(this.w2).p() && (O2 instanceof TL_account.requirementToContactPremium);
            if (this.z1 == z2 && this.B1 == uh3.j(O2)) {
                return;
            }
            this.z1 = z2;
            this.B1 = uh3.j(O2);
            e1(false);
            j0(true);
            return;
        }
        if (i == es7.T) {
            Object obj = objArr[0];
            if ((obj instanceof TLRPC.ChatFull) && this.v1 == (-((TLRPC.ChatFull) obj).id)) {
                e1(false);
                return;
            }
            return;
        }
        if (i != es7.F2) {
            if (i == es7.E && ((Boolean) objArr[2]).booleanValue()) {
                H0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (hibVar == null || (xd6Var = hibVar.B0) == null || xd6Var.j() != longValue) {
            return;
        }
        e1(false);
        ga8 ga8Var = this.V1;
        if (ga8Var != null) {
            ga8Var.Q(true);
            this.V1.H2(true);
            j0(true);
        }
        ba8 ba8Var = this.F0;
        if (ba8Var != null) {
            xd6 xd6Var2 = ba8Var.Q;
            if (ba8Var.I != (xd6Var2 != null ? xd6Var2.m() : 0L)) {
                ba8Var.e.O(true);
            }
        }
    }

    @Override // psa, android.view.ViewGroup, android.view.View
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
        oa8 oa8Var = this.x0;
        if (z) {
            float measuredWidth = (oa8Var.getMeasuredWidth() / 2.0f) + oa8Var.getX() + linearLayout.getX();
            float measuredHeight = (oa8Var.getMeasuredHeight() / 2.0f) + oa8Var.getY() + linearLayout.getY();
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
            float measuredWidth2 = (oa8Var.getMeasuredWidth() / 2.0f) + oa8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (oa8Var.getMeasuredHeight() / 2.0f) + oa8Var.getY() + linearLayout.getY();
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
                if (imageReceiver2.y() != null && imageReceiver2.y().v()) {
                    this.k3 = false;
                }
            }
        }
        ga8 ga8Var = this.V1;
        if (ga8Var != null) {
            tx1 tx1Var2 = ga8Var.n2;
            tx1 tx1Var3 = ga8Var.o2;
            if (ga8Var.getAlpha() == 0.0f || (tx1Var = ga8Var.f1) == null || tx1Var.getParent() == null || ga8Var.f1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(ga8Var.f1.getX() + tx1Var2.getX() + tx1Var3.getX() + ga8Var.getX(), ga8Var.f1.getY() + tx1Var2.getY() + tx1Var3.getY() + ga8Var.getY());
            if (ga8Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, ga8Var.getMeasuredWidth(), ga8Var.getMeasuredHeight(), (int) (ga8Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            ga8Var.f1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        b35 b35Var;
        float M;
        if (view == this.X2) {
            canvas.save();
            canvas.clipRect(0.0f, this.X2.getY(), getMeasuredWidth(), this.X2.getY() + this.X2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        ga8 ga8Var = this.V1;
        Paint paint = this.h2;
        oa8 oa8Var = this.x0;
        mb8 mb8Var = this.r1;
        if (view == ga8Var) {
            float f = this.k2;
            nb8 nb8Var = this.I1;
            if (f > 0.0f && !nb8Var.f) {
                mb8Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), mb8Var.l);
            }
            RectF rectF = mb8Var.h;
            RectF rectF2 = mb8Var.i;
            RectF rectF3 = mb8Var.j;
            rectF.set(this.V1.getX(), this.V1.getY() + this.V1.getAnimatedTop() + ol.M(1.33f), this.V1.getX() + this.V1.getMeasuredWidth(), this.V1.getY() + this.V1.getMeasuredHeight());
            float M2 = ol.M(40.0f);
            if (nb8Var.f) {
                M = ol.M(46.0f);
                M2 = ol.M(46.0f);
                vn7 vn7Var = this.U1;
                if (vn7Var != null && vn7Var.getVisibility() == 0) {
                    M2 += ol.M(46.0f);
                }
            } else {
                if (this.M2) {
                    M2 += ol.M(46.0f);
                }
                if (this.N2 && this.x1) {
                    M2 += ol.M(46.0f);
                }
                if (oa8Var != null && oa8Var.getVisibility() == 0) {
                    M2 = (M2 - ol.M(40.0f)) + oa8Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(ol.M(10.0f) + M, ((this.V1.getY() + this.V1.getMeasuredHeight()) - ol.M(5.0f)) - ol.M(38.0f), (getMeasuredWidth() - ol.M(10.0f)) - M2, (this.V1.getY() + this.V1.getMeasuredHeight()) - ol.M(5.0f));
            this.V1.setTranslationX((1.0f - this.k2) * M);
            this.V1.getEditField().setTranslationY(jg4.A(1.0f, this.k2, -ol.M(2.0f), this.V1.getMeasuredHeight() > ol.M(50.0f) ? ((1.0f - this.k2) * (this.V1.getMeasuredHeight() - ol.M(50.0f))) + 0.0f : 0.0f));
            float M3 = ol.M(50.0f) / 2.0f;
            ol.W1(this.k2, rectF2, mb8Var.h, rectF3);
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
            if (ga8Var != null && ga8Var.V0(view)) {
                float M4 = ol.M(30.0f);
                RectF rectF4 = mb8Var.k;
                RectF rectF5 = mb8Var.k;
                rectF4.set(0.0f, view.getY() + ol.M(1.0f), getWidth(), ol.M(20.0f) + getHeight());
                this.U3.rewind();
                this.U3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.U3);
                gm0 gm0Var2 = this.g2;
                if (gm0Var2 != null) {
                    gm0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    gm0Var2.t(M4, M4, M4, M4);
                    gm0Var2.setAlpha(es7.d4);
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
                    view.setTranslationY((this.I0.getY() + (oa8Var.getY() + (-(r2.getMeasuredHeight() - this.l3.getPaddingBottom())))) - ol.M(18.0f));
                } else {
                    ta8 ta8Var = this.W0;
                    if (view == ta8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (b35Var = this.A3) != null && !b35Var.r) {
                        RecordingCanvas i = b35Var.i(getMeasuredWidth(), getMeasuredHeight());
                        i.drawColor(lo2.f(0.2f, -16777216, -1));
                        i.translate(ta8Var.getX(), ta8Var.getY());
                        view.draw(i);
                        b35Var.j();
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
        ofFloat.addUpdateListener(new y98(this, (byte) 2));
        this.W3.addListener(new da8(this, z, (byte) 1));
        this.W3.setDuration(420L);
        this.W3.setInterpolator(j63.h);
        this.W3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, p9c.B0()))) goto L413;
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
        wbb wbbVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        eib eibVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        wbb wbbVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        wdb wdbVar;
        wdb wdbVar2;
        hib hibVar;
        boolean z7;
        ga8 ga8Var;
        wbb wbbVar3;
        t31 t31Var;
        TL_stories.StoryItem storyItem5;
        wbb wbbVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        xd6 xd6Var;
        TLRPC.MessageMedia messageMedia2;
        fk5 fk5Var;
        fk5 fk5Var2;
        qbb qbbVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        nb8 nb8Var;
        jb8 jb8Var;
        boolean z8;
        LinearLayout linearLayout;
        ga8 ga8Var2;
        byte b3;
        ga8 ga8Var3;
        w02 w02Var;
        so2 so2Var;
        vn7 vn7Var;
        nb8 nb8Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        wbb wbbVar5;
        wbb wbbVar6;
        fk5 fk5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        nb8 nb8Var3;
        TLRPC.Reaction reaction;
        TL_stories.StoryItem storyItem10;
        int i4;
        boolean z11;
        TL_stories.StoryItem storyItem11;
        int i5;
        xd6 xd6Var2;
        boolean z12;
        hib hibVar2;
        xd6 xd6Var3;
        String str;
        xd6 xd6Var4;
        int i6;
        TLRPC.GroupCall groupCall;
        BitmapDrawable bitmapDrawable;
        wbb wbbVar7;
        TLRPC.MessageMedia messageMedia3;
        qbb qbbVar2;
        if (this.p1.isEmpty() && this.q1.isEmpty()) {
            return;
        }
        this.P2 = true;
        nb8 nb8Var4 = this.I1;
        TL_stories.StoryItem storyItem12 = nb8Var4.a;
        wbb wbbVar8 = nb8Var4.b;
        String s = ncb.s();
        this.T0 = false;
        this.W2 = false;
        int i7 = this.D1;
        boolean z13 = this.N1;
        boolean z14 = this.O1;
        boolean z15 = this.P1;
        hib hibVar3 = this.D0;
        if (hibVar3 == null || (qbbVar2 = hibVar3.O0) == null || qbbVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.p1.size()) ? null : (TL_stories.StoryItem) this.p1.get(i7);
            int size = i7 - this.p1.size();
            wbbVar = (size < 0 || size >= this.q1.size()) ? null : (wbb) this.q1.get(size);
        } else {
            wbbVar = (i7 < 0 || i7 >= this.q1.size()) ? null : (wbb) this.q1.get(i7);
            int size2 = i7 - this.q1.size();
            storyItem = (size2 < 0 || size2 >= this.p1.size()) ? null : (TL_stories.StoryItem) this.p1.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.I1.c = null;
        if (wbbVar != null) {
            this.O1 = false;
            boolean z16 = wbbVar.J;
            this.P1 = z16;
            this.N1 = !z16;
            ul ulVar = this.Y0;
            ulVar.B0 = false;
            ulVar.t1 = (short) 150;
            Bitmap bitmap = wbbVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (wbbVar.s || wbbVar.I) {
                i = i7;
                z2 = z13;
                z3 = z14;
                z4 = z15;
                wbbVar7 = wbbVar;
                this.Y0.Y(null, null, dr5.g(wbbVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z14;
                i = i7;
                z2 = z13;
                z4 = z15;
                wbbVar7 = wbbVar;
                this.Y0.Y(null, null, dr5.g(wbbVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            nb8 nb8Var5 = this.I1;
            nb8Var5.b = wbbVar7;
            nb8Var5.j = null;
            nb8Var5.i = null;
            nb8Var5.a = null;
            nb8Var5.d = false;
            nb8Var5.e = nb8Var5.j();
            TL_stories.StoryItem storyItem14 = nb8Var5.a;
            nb8Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.d1.d(null, peb.a(wbbVar7.c), this.e1);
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
                hib hibVar4 = this.D0;
                if (hibVar4 != null) {
                    hibVar4.o(true);
                    return;
                }
                return;
            }
            wbb s2 = this.M1.s(this.v1, storyItem13);
            if (s2 != null) {
                this.O1 = true;
                ul ulVar2 = this.Y0;
                ulVar2.B0 = false;
                ulVar2.t1 = this.c1 != null ? (short) 0 : (short) 150;
                boolean z17 = s2.s;
                String str2 = s2.f;
                if (z17) {
                    wbbVar2 = s2;
                    ulVar2.Z(null, null, dr5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    wbbVar2 = s2;
                    ulVar2.Z(null, null, dr5.g(str2), s, null, 0L, null, null, 0);
                }
                nb8 nb8Var6 = this.I1;
                nb8Var6.b = wbbVar2;
                nb8Var6.j = null;
                nb8Var6.i = null;
                nb8Var6.a = null;
                nb8Var6.d = false;
                nb8Var6.e = nb8Var6.j();
                TL_stories.StoryItem storyItem15 = nb8Var6.a;
                nb8Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.d1.d(null, peb.a(wbbVar2.c), this.e1);
                this.I1.c = storyItem13;
                this.O2 = false;
                this.N2 = false;
                this.M2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z18 = messageMedia4 != null && t87.J4(messageMedia4.getDocument());
                storyItem13.dialogId = this.v1;
                ul ulVar3 = this.Y0;
                ulVar3.B0 = z3;
                ulVar3.t1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.W2 = true;
                    zg7.s1(this.w2).O1().o(storyItem13.id, this.v1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z18 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z18) {
                            BitmapDrawable i8 = messageMedia6 != null ? cr5.i(messageMedia6.getDocument().thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (cr5.z().F(dr5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.Y0.Y(null, null, dr5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.Y0.Y(null, null, dr5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? cr5.i(photo.sizes) : null;
                            ul ulVar4 = this.Y0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                ulVar4.Z(dr5.g(str4), s, dr5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                ulVar4.Z(dr5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        hib hibVar5 = this.D0;
                        Drawable t = ((hibVar5.O0 != null || hibVar5.N0) && (eibVar = hibVar5.t0) != null && (imageReceiver = eibVar.c) != null && eibVar.o == storyItem13.id) ? imageReceiver.t() : null;
                        storyItem13.dialogId = this.v1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z18) {
                            TLRPC.PhotoSize v = qe4.v(1000, messageMedia7.getDocument().thumbs);
                            if (t == null) {
                                t = cr5.i(storyItem13.media.getDocument().thumbs);
                            }
                            this.Y0.Y(null, null, dr5.b(xbb.B(this.w2, storyItem13)), s.concat("_pframe"), dr5.c(v, storyItem13.media.getDocument()), s, t, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.Y0.f();
                            } else {
                                if (t == null) {
                                    t = cr5.i(arrayList);
                                }
                                TLRPC.PhotoSize v2 = qe4.v(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                qe4.v(800, photo2.sizes);
                                ul ulVar5 = this.Y0;
                                dr5 i10 = dr5.i(v2, photo2);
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
                    z19 = storyItem16.pinned || !ncb.w(this.w2, storyItem16);
                    this.M2 = z19;
                }
                this.N2 = z19;
                if (z19 && this.x1) {
                    TLRPC.Chat M0 = zg7.s1(this.w2).M0(Long.valueOf(-this.v1));
                    this.N2 = M0 != null && ne2.t0(M0);
                }
                if (this.O2) {
                    boolean z20 = this.x1;
                    int i11 = this.w2;
                    if (z20) {
                        TLRPC.Chat M02 = zg7.s1(i11).M0(Long.valueOf(-this.v1));
                        this.O2 = (M02 == null || ne2.K(M02, false) == null) ? false : true;
                    } else {
                        TLRPC.User X1 = zg7.s1(i11).X1(Long.valueOf(this.v1));
                        this.O2 = (X1 == null || mhc.p(X1) == null || !this.I1.a.isPublic) ? false : true;
                    }
                }
                fu7.l0.c(new vt7(fu7.n(this.w2), this.v1, storyItem13.id, (byte) 1));
                storyItem4 = this.I1.a;
                if (storyItem4 != null && !z) {
                    this.D0.P0 = storyItem4.id;
                }
                this.D0.o0.A();
                this.S2 = true;
                if (!this.w1 || this.x1) {
                    k1(false);
                }
                nb8 nb8Var7 = this.I1;
                TL_stories.StoryItem storyItem17 = nb8Var7.a;
                wbb wbbVar9 = nb8Var7.b;
                boolean z21 = ((storyItem17 == null ? storyItem17.id : (wbbVar9 == null || (wdbVar = wbbVar9.c) == null) ? 0 : wdbVar.f) == (storyItem12 == null ? storyItem12.id : (wbbVar8 == null || (wdbVar2 = wbbVar8.c) == null) ? 0 : wdbVar2.f) && (wbbVar8 == null || storyItem17 == null || !TextUtils.equals(wbbVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z22 = (z21 || (this.O1 == z6 && this.N1 == z2 && this.P1 == z4)) ? false : true;
                hibVar = this.D0;
                if (hibVar != null && (xd6Var4 = hibVar.B0) != null) {
                    i6 = this.J3;
                    groupCall = xd6Var4.s;
                    if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
                        z7 = true;
                        if ((wbbVar8 != null || (str = wbbVar8.e) == null || !str.equals(this.I1.c())) && (storyItem12 == null || (storyItem5 = this.I1.a) == null || storyItem12.id != storyItem5.id)) {
                            ga8Var = this.V1;
                            if (ga8Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(ga8Var.getEditField().getText())) {
                                    hib hibVar6 = this.D0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.V1.getEditField().getText();
                                    hibVar6.getClass();
                                    hib.N(j2, storyItem12, text);
                                }
                                zv3 editField = this.V1.getEditField();
                                hib hibVar7 = this.D0;
                                long j3 = this.v1;
                                TL_stories.StoryItem storyItem18 = this.I1.a;
                                hibVar7.getClass();
                                editField.setText(hib.y(j3, storyItem18));
                                boolean z23 = this.I1.f;
                                ga8 ga8Var4 = this.V1;
                                if (z23) {
                                    ga8Var4.G1(false, false, false);
                                } else {
                                    ga8Var4.G1(true, true, false);
                                }
                            }
                            if (this.I1.f) {
                                H0();
                            }
                            this.e1.c();
                            this.Q0 = 0L;
                            this.S0 = false;
                            wbbVar3 = this.I1.b;
                            if (wbbVar3 != null) {
                                q79 q79Var = this.i1.d;
                                if (q79Var != null) {
                                    q79Var.e(false, wbbVar3.h);
                                }
                                this.i1.a.invalidate();
                            } else if (!z22) {
                                this.i1.h = 0.0f;
                            }
                            ta8 ta8Var = this.W0;
                            t31Var = t31.x;
                            if (t31Var != null && t31Var.h == ta8Var) {
                                t31Var.b();
                            }
                            this.E0.J();
                            i0();
                            z7 = true;
                        }
                        if (!z7 || (wbbVar8 != null && this.I1.b == null)) {
                            this.i1.setOnSubtitleClick(null);
                            this.J3 = 0;
                            T0(this.v1, false, this.I1.f);
                            wbbVar4 = this.I1.b;
                            if (wbbVar4 != null) {
                                charSequence2 = wbbVar4.J ? pf6.L0(2131750801) : ncb.u(this.i1.c[0], this.O1);
                            } else {
                                boolean C0 = C0();
                                nb8 nb8Var8 = this.I1;
                                if (C0) {
                                    TL_stories.StoryItem storyItem19 = nb8Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = pf6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = pf6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        hib hibVar8 = this.D0;
                                        if (hibVar8 != null && (qbbVar = hibVar8.O0) != null && (storyItem7 = this.I1.a) != null && qbbVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new mo2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.i1.b(charSequence, z22);
                                    }
                                    fk5Var = this.z0;
                                    if (fk5Var != null) {
                                        fk5Var.f(false);
                                    }
                                    fk5Var2 = this.A0;
                                    if (fk5Var2 != null) {
                                        fk5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = nb8Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pf6.L0(2131748568));
                                        spannableStringBuilder.setSpan(new fd6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        hib hibVar9 = this.D0;
                                        if (hibVar9 == null || (xd6Var = hibVar9.B0) == null) {
                                            i2 = 1;
                                        } else {
                                            TLRPC.GroupCall groupCall2 = xd6Var.s;
                                            i2 = 1;
                                            this.J3 = Math.max(1, groupCall2 == null ? 0 : groupCall2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) pf6.I(Math.max(i2, this.J3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = pf6.L0(2131752617);
                                    } else {
                                        b2 = 2;
                                        if (nb8Var8.g() != null) {
                                            wcb g = this.I1.g();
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
                                                    TLRPC.User X12 = zg7.s1(i12).X1(g.b);
                                                    dd0Var.e(X12);
                                                    spannableStringBuilder2.append((CharSequence) mhc.r(X12));
                                                } else {
                                                    TLRPC.Chat M03 = zg7.s1(i12).M0(Long.valueOf(-g.b.longValue()));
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
                                            this.i1.setOnSubtitleClick(new rz5(this, g, (byte) 18));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            or3 or3Var = new or3();
                                            or3Var.b = ol.M(1.5f);
                                            or3Var.c = 5.0f;
                                            spannableString4.setSpan(or3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) pf6.P(this.I1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z22 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.y1 || (storyItem6 = this.I1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = pf6.X(this.I1.a.date);
                                                String str6 = X;
                                                if (this.I1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    or3 or3Var2 = new or3();
                                                    or3Var2.b = ol.M(1.5f);
                                                    or3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(or3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) pf6.L0(2131751167));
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
                                                    TLRPC.User X13 = zg7.s1(i13).X1(Long.valueOf(n));
                                                    dd0Var2.e(X13);
                                                    spannableStringBuilder3.append((CharSequence) mhc.r(X13));
                                                } else {
                                                    TLRPC.Chat M04 = zg7.s1(i13).M0(Long.valueOf(-n));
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
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) pf6.P(this.I1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z22 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    fk5Var = this.z0;
                                    if (fk5Var != null) {
                                    }
                                    fk5Var2 = this.A0;
                                    if (fk5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            fk5Var = this.z0;
                            if (fk5Var != null) {
                            }
                            fk5Var2 = this.A0;
                            if (fk5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        nb8 nb8Var9 = this.I1;
                        storyItem8 = nb8Var9.a;
                        if (storyItem12 == storyItem8 && wbbVar8 == nb8Var9.b) {
                        }
                        this.I1.l();
                        nb8Var = this.I1;
                        if ((!nb8Var.g || storyItem12 != nb8Var.a) && (jb8Var = this.K1) != null) {
                            hib hibVar10 = ((yhb) jb8Var).d;
                            hibVar10.Z0 = false;
                            hibVar10.U();
                        }
                        nb8 nb8Var10 = this.I1;
                        z8 = (nb8Var10.f || (hibVar2 = this.D0) == null || (xd6Var3 = hibVar2.B0) == null || !nb8Var10.i(xd6Var3.j()) || !this.D0.B0.e()) ? false : true;
                        if (z8 != this.A1) {
                            this.A1 = z8;
                            if (z8) {
                                r0();
                            }
                            if (this.a2 != null && (this.z1 || this.A1)) {
                                g1();
                            }
                            ga8 ga8Var5 = this.V1;
                            if (ga8Var5 != null) {
                                ga8Var5.setEnabled((!this.z1 || this.I1.f) && !this.A1);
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
                            ga8 ga8Var6 = this.V1;
                            if (ga8Var6 != null) {
                                ga8Var6.setVisibility(8);
                            }
                            oa8 oa8Var = this.Q1;
                            if (oa8Var != null) {
                                oa8Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.I0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            TLRPC.Chat M05 = this.v1 < j ? zg7.s1(this.w2).M0(Long.valueOf(-this.v1)) : null;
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
                                if ((mhc.C(this.v1) || C0()) && (ga8Var2 = this.V1) != null) {
                                    ga8Var2.setVisibility(8);
                                } else if (!this.w1 && ((!this.x1 || (this.y1 && (ne2.q(M05) || ne2.s0(M05)))) && (ga8Var3 = this.V1) != null)) {
                                    b3 = 0;
                                    ga8Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            ga8 ga8Var7 = this.V1;
                            if (ga8Var7 != null) {
                                ga8Var7.setOnSendButtonLongClick(this.I1.f ? new x98(this, b3) : null);
                                ga8 ga8Var8 = this.V1;
                                boolean z24 = this.I1.f;
                                x0(true);
                                ga8Var8.U1(z24);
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
                            ga8 ga8Var9 = this.V1;
                            if (ga8Var9 != null) {
                                ga8Var9.setEnabled((!this.z1 || this.I1.f) && !this.A1);
                            }
                            oa8 oa8Var2 = this.Q1;
                            if (oa8Var2 != null) {
                                oa8Var2.setVisibility((!this.w1 || this.I1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.U2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (mhc.C(this.v1)) {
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
                            ga8 ga8Var10 = this.V1;
                            w02Var.setVisibility((ga8Var10 == null || ga8Var10.getVisibility() != 0 || this.I1.f) ? 8 : 0);
                        }
                        so2Var = this.R1;
                        if (so2Var != null) {
                            so2Var.setVisibility((this.W2 || !this.I1.f) ? 8 : 0);
                            this.R1.a(this.F0.g0, false);
                            this.R1.setCount(this.F0.getUnreadMessagesCount());
                        }
                        vn7Var = this.U1;
                        if (vn7Var != null) {
                            if (!this.W2) {
                                nb8 nb8Var11 = this.I1;
                                if (nb8Var11.f && (xd6Var2 = xd6.N) != null && nb8Var11.i(xd6Var2.j())) {
                                    i5 = 0;
                                    vn7Var.setVisibility(i5);
                                    vn7 vn7Var2 = this.U1;
                                    xd6 xd6Var5 = xd6.N;
                                    vn7Var2.b(xd6Var5 == null && xd6Var5.r(), true);
                                    vn7 vn7Var3 = this.U1;
                                    xd6 xd6Var6 = xd6.N;
                                    vn7Var3.a(xd6Var6 != null || xd6Var6.G, true);
                                }
                            }
                            i5 = 8;
                            vn7Var.setVisibility(i5);
                            vn7 vn7Var22 = this.U1;
                            xd6 xd6Var52 = xd6.N;
                            vn7Var22.b(xd6Var52 == null && xd6Var52.r(), true);
                            vn7 vn7Var32 = this.U1;
                            xd6 xd6Var62 = xd6.N;
                            vn7Var32.a(xd6Var62 != null || xd6Var62.G, true);
                        }
                        if (this.T1 != null) {
                            this.S1.setVisibility((this.W2 || !this.I1.f) ? 8 : 0);
                            this.T1.setVisibility((this.W2 || !this.I1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T1.getLayoutParams();
                            vn7 vn7Var4 = this.U1;
                            int M = ol.M((vn7Var4 == null || vn7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.T1.setLayoutParams(layoutParams);
                            }
                        }
                        nb8Var2 = this.I1;
                        if (!nb8Var2.f || ((nb8Var2.h == null && nb8Var2.g() == null && this.I1.e() == null) || this.W2)) {
                            if (this.E1) {
                                hib hibVar11 = ((yhb) this.K1).d;
                                hibVar11.L0 = false;
                                hibVar11.U();
                                jb8 jb8Var2 = this.K1;
                                this.d3 = false;
                                ((yhb) jb8Var2).e();
                            }
                            this.E0.setVisibility(8);
                        } else {
                            adb adbVar = this.E0.b0;
                            nb8 nb8Var12 = this.I1;
                            CharSequence charSequence3 = nb8Var12.h;
                            wcb g2 = nb8Var12.g();
                            wcb e = this.I1.e();
                            if (this.D0.Z0) {
                                nb8 nb8Var13 = this.I1;
                                if (!nb8Var13.g && (storyItem11 = nb8Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    adbVar.b(charSequence3, g2, e, z11, storyItem12 != this.I1.a);
                                    this.E0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            adbVar.b(charSequence3, g2, e, z11, storyItem12 != this.I1.a);
                            this.E0.setVisibility(0);
                        }
                        storyItem9 = this.I1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.F0.q(this.v1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.F0.p(false, false);
                                    this.E3 = j;
                                    ga8 ga8Var11 = this.V1;
                                    if (ga8Var11 != null) {
                                        ga8Var11.Q(true);
                                        this.V1.J2();
                                        j0(true);
                                    }
                                }
                                this.F0.setVisibility(0);
                                this.W0.invalidate();
                                if (this.K1 != null && E0()) {
                                    ((yhb) this.K1).a(this.D1, this.v1);
                                }
                                z9 = this.x1;
                                ImageView imageView3 = this.H0;
                                boolean z25 = this.M2;
                                if (z9) {
                                    if (z25 && !this.I1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    oa8 oa8Var3 = this.J0;
                                    if (oa8Var3 != null) {
                                        oa8Var3.setVisibility(8);
                                    }
                                    this.x0.setVisibility((this.w1 || this.I1.f) ? 8 : 0);
                                    this.x0.getLayoutParams().width = ol.M(40.0f);
                                } else {
                                    if (z25 && !this.I1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    oa8 oa8Var4 = this.J0;
                                    if (oa8Var4 != null) {
                                        oa8Var4.setVisibility((!this.N2 || this.I1.f) ? 8 : 0);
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
                                            t87 t87Var = (t87) this.D0.O0.i.get(i4);
                                            if (t87Var != null && t87Var.e1() == i14) {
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
                                    o79 o79Var = this.t0;
                                    if (h) {
                                        o79Var.setVisibility(0);
                                        this.u0.setVisibility(8);
                                        b6 b6Var2 = this.s0;
                                        this.D0.getClass();
                                        b6Var2.setContentDescription(pf6.L0(!hib.D1 ? 2131748057 : 2131743490));
                                    } else {
                                        o79Var.setVisibility(8);
                                        this.u0.setVisibility(0);
                                        this.s0.setContentDescription(pf6.L0(2131747869));
                                    }
                                    this.s0.setAlpha((1.0f - this.X3) * this.Y2);
                                }
                                nb8 nb8Var14 = this.I1;
                                wbbVar5 = nb8Var14.b;
                                if (wbbVar5 == null) {
                                    this.w0.a(this.w1, wbbVar5, z21 && this.V3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = nb8Var14.a;
                                    tfb tfbVar = this.w0;
                                    boolean z26 = this.w1;
                                    if (storyItem21 != null) {
                                        tfbVar.b(z26, storyItem21, z21 && this.V3);
                                    } else {
                                        tfbVar.b(z26, null, z21 && this.V3);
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
                                        this.y0.setReaction(fa9.d(reaction));
                                    }
                                }
                                wbbVar6 = this.I1.b;
                                if (wbbVar6 == null && wbbVar6.J) {
                                    o0();
                                    this.d2.set(this.I1.b.c.x);
                                    this.d2.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.e2;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.e2 = null;
                                    }
                                    xdb xdbVar = this.d2;
                                    if (z21) {
                                        ViewPropertyAnimator interpolator = xdbVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(j63.h);
                                        this.e2 = interpolator;
                                        interpolator.start();
                                    } else {
                                        xdbVar.setAlpha(1.0f);
                                    }
                                } else if (this.d2 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.e2;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.e2 = null;
                                    }
                                    if (z21 && this.d2.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.d2.animate().alpha(0.0f).setDuration(180L).setInterpolator(j63.h).withEndAction(new u98(this, b2));
                                        this.e2 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.d2.setAlpha(0.0f);
                                        this.d2.setVisibility(8);
                                    }
                                }
                                mb8 mb8Var = this.r1;
                                this.D0.getClass();
                                mb8Var.a(hib.D1, false);
                                if (this.E1 && this.I1.a != null) {
                                    ve4.b("StoryViewer displayed story dialogId=" + this.v1 + " storyId=" + this.I1.a.id + " " + this.I1.d());
                                }
                                if (this.w1) {
                                    k9a.d(this.w2, this.v1, this.I1.a);
                                }
                                cg0 cg0Var = this.i1.b;
                                qbb qbbVar3 = this.D0.O0;
                                cg0Var.setPadding(0, 0, (qbbVar3 != null || qbbVar3.g() == this.H1) ? 0 : ol.M(56.0f), 0);
                                zg7.s1(this.w2).j4.k(this.I1.a);
                                if (!z && !this.w1 && this.t3 == null && !mka.R && mka.S) {
                                    u98 u98Var = new u98(this, (byte) 3);
                                    this.t3 = u98Var;
                                    ol.e3(u98Var, 500L);
                                }
                                fk5Var3 = this.A0;
                                if ((fk5Var3 != null || !fk5Var3.W) && this.I1.h()) {
                                    this.D0.getClass();
                                    if (hib.D1) {
                                        i3 = 0;
                                        if (zg7.e1().getInt("taptostorysoundhint", 0) < 2) {
                                            ol.r(this.K3);
                                            ol.e3(this.K3, 250L);
                                        }
                                        imageView = this.q0;
                                        if (imageView != null) {
                                            imageView.setVisibility((!C0() || D0() || ((nb8Var3 = this.I1) != null && nb8Var3.e)) ? i3 : 8);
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
                            ((yhb) this.K1).a(this.D1, this.v1);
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
                        nb8 nb8Var142 = this.I1;
                        wbbVar5 = nb8Var142.b;
                        if (wbbVar5 == null) {
                        }
                        this.V3 = false;
                        this.w0.setTranslationX(this.s0.getVisibility() != 0 ? -ol.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        wbbVar6 = this.I1.b;
                        if (wbbVar6 == null) {
                        }
                        if (this.d2 != null) {
                        }
                        mb8 mb8Var2 = this.r1;
                        this.D0.getClass();
                        mb8Var2.a(hib.D1, false);
                        if (this.E1) {
                            ve4.b("StoryViewer displayed story dialogId=" + this.v1 + " storyId=" + this.I1.a.id + " " + this.I1.d());
                        }
                        if (this.w1) {
                        }
                        cg0 cg0Var2 = this.i1.b;
                        qbb qbbVar32 = this.D0.O0;
                        cg0Var2.setPadding(0, 0, (qbbVar32 != null || qbbVar32.g() == this.H1) ? 0 : ol.M(56.0f), 0);
                        zg7.s1(this.w2).j4.k(this.I1.a);
                        if (!z) {
                            u98 u98Var2 = new u98(this, (byte) 3);
                            this.t3 = u98Var2;
                            ol.e3(u98Var2, 500L);
                        }
                        fk5Var3 = this.A0;
                        if (fk5Var3 != null) {
                        }
                        this.D0.getClass();
                        if (hib.D1) {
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
                if (wbbVar8 != null) {
                }
                ga8Var = this.V1;
                if (ga8Var != null) {
                }
                if (this.I1.f) {
                }
                this.e1.c();
                this.Q0 = 0L;
                this.S0 = false;
                wbbVar3 = this.I1.b;
                if (wbbVar3 != null) {
                }
                ta8 ta8Var2 = this.W0;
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
                wbbVar4 = this.I1.b;
                if (wbbVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                fk5Var = this.z0;
                if (fk5Var != null) {
                }
                fk5Var2 = this.A0;
                if (fk5Var2 != null) {
                }
                nb8 nb8Var92 = this.I1;
                storyItem8 = nb8Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.I1.l();
                nb8Var = this.I1;
                if (!nb8Var.g) {
                }
                hib hibVar102 = ((yhb) jb8Var).d;
                hibVar102.Z0 = false;
                hibVar102.U();
                nb8 nb8Var102 = this.I1;
                if (nb8Var102.f) {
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
                vn7Var = this.U1;
                if (vn7Var != null) {
                }
                if (this.T1 != null) {
                }
                nb8Var2 = this.I1;
                if (nb8Var2.f) {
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
                nb8 nb8Var1422 = this.I1;
                wbbVar5 = nb8Var1422.b;
                if (wbbVar5 == null) {
                }
                this.V3 = false;
                this.w0.setTranslationX(this.s0.getVisibility() != 0 ? -ol.M(44.0f) : 0.0f);
                if (z7) {
                }
                wbbVar6 = this.I1.b;
                if (wbbVar6 == null) {
                }
                if (this.d2 != null) {
                }
                mb8 mb8Var22 = this.r1;
                this.D0.getClass();
                mb8Var22.a(hib.D1, false);
                if (this.E1) {
                }
                if (this.w1) {
                }
                cg0 cg0Var22 = this.i1.b;
                qbb qbbVar322 = this.D0.O0;
                cg0Var22.setPadding(0, 0, (qbbVar322 != null || qbbVar322.g() == this.H1) ? 0 : ol.M(56.0f), 0);
                zg7.s1(this.w2).j4.k(this.I1.a);
                if (!z) {
                }
                fk5Var3 = this.A0;
                if (fk5Var3 != null) {
                }
                this.D0.getClass();
                if (hib.D1) {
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
        nb8 nb8Var72 = this.I1;
        TL_stories.StoryItem storyItem172 = nb8Var72.a;
        wbb wbbVar92 = nb8Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (wbbVar92 == null || (wdbVar = wbbVar92.c) == null) ? 0 : wdbVar.f) == (storyItem12 == null ? storyItem12.id : (wbbVar8 == null || (wdbVar2 = wbbVar8.c) == null) ? 0 : wdbVar2.f)) {
        }
        if (z21) {
        }
        hibVar = this.D0;
        if (hibVar != null) {
            i6 = this.J3;
            groupCall = xd6Var4.s;
            if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
            }
        }
        z7 = false;
        if (wbbVar8 != null) {
        }
        ga8Var = this.V1;
        if (ga8Var != null) {
        }
        if (this.I1.f) {
        }
        this.e1.c();
        this.Q0 = 0L;
        this.S0 = false;
        wbbVar3 = this.I1.b;
        if (wbbVar3 != null) {
        }
        ta8 ta8Var22 = this.W0;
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
        wbbVar4 = this.I1.b;
        if (wbbVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        fk5Var = this.z0;
        if (fk5Var != null) {
        }
        fk5Var2 = this.A0;
        if (fk5Var2 != null) {
        }
        nb8 nb8Var922 = this.I1;
        storyItem8 = nb8Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.I1.l();
        nb8Var = this.I1;
        if (!nb8Var.g) {
        }
        hib hibVar1022 = ((yhb) jb8Var).d;
        hibVar1022.Z0 = false;
        hibVar1022.U();
        nb8 nb8Var1022 = this.I1;
        if (nb8Var1022.f) {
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
        vn7Var = this.U1;
        if (vn7Var != null) {
        }
        if (this.T1 != null) {
        }
        nb8Var2 = this.I1;
        if (nb8Var2.f) {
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
        nb8 nb8Var14222 = this.I1;
        wbbVar5 = nb8Var14222.b;
        if (wbbVar5 == null) {
        }
        this.V3 = false;
        this.w0.setTranslationX(this.s0.getVisibility() != 0 ? -ol.M(44.0f) : 0.0f);
        if (z7) {
        }
        wbbVar6 = this.I1.b;
        if (wbbVar6 == null) {
        }
        if (this.d2 != null) {
        }
        mb8 mb8Var222 = this.r1;
        this.D0.getClass();
        mb8Var222.a(hib.D1, false);
        if (this.E1) {
        }
        if (this.w1) {
        }
        cg0 cg0Var222 = this.i1.b;
        qbb qbbVar3222 = this.D0.O0;
        cg0Var222.setPadding(0, 0, (qbbVar3222 != null || qbbVar3222.g() == this.H1) ? 0 : ol.M(56.0f), 0);
        zg7.s1(this.w2).j4.k(this.I1.a);
        if (!z) {
        }
        fk5Var3 = this.A0;
        if (fk5Var3 != null) {
        }
        this.D0.getClass();
        if (hib.D1) {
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
        if (zg7.s1(this.w2).w2()) {
            i5.b(this.w2);
            return;
        }
        int i = mka.a0;
        if (i <= 0 || !this.e3) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        mka.a0 = i2;
        mka.Q(i2);
        pd pdVar = new pd(0, this.v0, getContext());
        pdVar.setTitle(pf6.M0(2131744528, null));
        pdVar.m(pf6.M0(2131744529, null));
        String M0 = pf6.M0(2131746459, null);
        ae aeVar = new ae(runnable, (byte) 15);
        pdVar.m0 = M0;
        pdVar.n0 = aeVar;
        String M02 = pf6.M0(2131752562, null);
        rt7 rt7Var = new rt7((byte) 27);
        pdVar.o0 = M02;
        pdVar.p0 = rt7Var;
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
        String m = jg4.m(max, max, "_");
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
            ((z89) arrayList.get(i6)).b(false);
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
                    S0((wbb) arrayList14.get(i - arrayList2.size()), imageReceiver, m);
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
                    wbb s = this.M1.s(j, storyItem3);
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
                        int i10 = (messageMedia == null || !t87.J4(messageMedia.getDocument())) ? i5 : 1;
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
                                imageReceiver.Y(dr5.g(str4), m.concat("_pframe"), dr5.g(storyItem3.firstFramePath), m, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = m;
                                imageReceiver.Z(dr5.g(str4), str5, null, null, null, 0L, null, null, 0);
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
                                TLRPC.PhotoSize x = qe4.x(messageMedia2.getDocument().thumbs, 1000, z, null, z);
                                dr5 b = dr5.b(xbb.B(this.w2, storyItem3));
                                String concat = m.concat("_pframe");
                                dr5 c = dr5.c(x, storyItem3.media.getDocument());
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
                                    TLRPC.PhotoSize x2 = qe4.x(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    qe4.v(800, photo.sizes);
                                    imageReceiver2.Y(null, null, dr5.i(x2, photo), m, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !t87.J4(messageMedia3.getDocument())) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = xbb.B(this.w2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = qe4.H(this.w2).G(storyItem);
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
                            sb2.append(URLEncoder.encode(qe4.C(B), "UTF-8"));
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
                            arrayList7.add(Uri.parse("tg://" + qe4.s(str, B) + sb));
                            arrayList8 = arrayList4;
                            try {
                                arrayList8.add(B);
                                i7 = i2;
                                if (i7 == 1) {
                                    try {
                                        if (qs3.d()) {
                                            qe4.H(this.w2).Z(B, storyItem, 1, 1);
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
                                z89 z89Var = new z89(this);
                                z89Var.e(fa9.d(tL_mediaAreaSuggestedReaction.reaction));
                                z89Var.b(this.U0);
                                arrayList10 = arrayList5;
                                arrayList10.add(z89Var);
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
        yhb yhbVar = (yhb) this.K1;
        hib hibVar = yhbVar.d;
        if (mka.j() && mka.b()) {
            boolean z2 = hibVar.H0;
            ArrayList arrayList17 = hibVar.M0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((gib) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                gib gibVar = new gib(hibVar, hibVar.D0, hibVar.C0);
                gibVar.setOnSeekUpdate(new ieb((Object) yhbVar, (Object) gibVar, (byte) 7));
                gibVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                gibVar.document = document;
                if (document != null) {
                    ag4.J.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = ag4.I;
                }
                gibVar.preparePlayer(uri, hib.D1, hib.B1);
                arrayList17.add(gibVar);
                if (arrayList17.size() > 2) {
                    ((gib) arrayList17.remove(i13)).release(null);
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
        lb8 lb8Var = this.i1;
        oc0 oc0Var = this.h1;
        if (j >= 0) {
            this.w1 = j == ygc.h(this.w2).e();
            TLRPC.User X1 = zg7.s1(this.w2).X1(Long.valueOf(this.v1));
            TL_account.RequirementToContact O2 = zg7.s1(this.w2).O2(this.v1);
            this.z1 = !ygc.h(this.w2).p() && (O2 instanceof TL_account.requirementToContactPremium);
            this.B1 = uh3.j(O2);
            oc0Var.q(X1);
            lb8Var.a.getImageReceiver().U(X1, oc0Var, null);
            T0(this.v1, true, false);
        } else {
            this.w1 = false;
            this.x1 = true;
            if (this.M1.g(j)) {
                this.v3 = true;
            } else {
                boolean z = d21.a;
            }
            TLRPC.Chat M0 = zg7.s1(this.w2).M0(Long.valueOf(-this.v1));
            boolean V = ne2.V(M0);
            this.y1 = !V;
            if (!V && zg7.s1(this.w2).N0(-this.v1) == null) {
                pj7.a0(this.w2).F0(-this.v1, true, new CountDownLatch(1), false, false, 0);
            }
            this.z1 = this.y1 && !ne2.q(M0);
            this.B1 = zg7.s1(this.w2).M1(this.v1);
            oc0Var.p(M0);
            lb8Var.a.getImageReceiver().U(M0, oc0Var, null);
            T0(this.v1, true, false);
        }
        if (this.E1 && (this.w1 || this.x1)) {
            xbb xbbVar = this.M1;
            long j2 = this.v1;
            am6 am6Var = xbbVar.m;
            jpc jpcVar = (jpc) am6Var.f(j2);
            if (jpcVar == null) {
                jpcVar = new jpc(xbbVar.a, j2, xbbVar);
                am6Var.k(j2, jpcVar);
            }
            jpcVar.b(true);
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
        ta8 ta8Var = this.W0;
        hib hibVar = this.D0;
        int i2 = 8;
        nb8 nb8Var = this.I1;
        if (z2) {
            t0();
            if (this.V1 == null && (this.y1 || nb8Var.f)) {
                n0();
            }
            if (this.V1 != null) {
                TLRPC.Chat M02 = zg7.s1(this.w2).M0(Long.valueOf(-this.v1));
                ga8 ga8Var = this.V1;
                if (nb8Var.f || (!C0() && this.y1 && (ne2.q(M02) || ne2.s0(M02)))) {
                    i2 = 0;
                }
                ga8Var.setVisibility(i2);
                ga8 ga8Var2 = this.V1;
                boolean z3 = nb8Var.f;
                x0(true);
                ga8Var2.U1(z3);
                this.V1.b2(nb8Var.f && !x0(true) && (this.p2 || this.V1.X0), true);
                zv3 editField = this.V1.getEditField();
                long j3 = this.v1;
                TL_stories.StoryItem storyItem = nb8Var.a;
                hibVar.getClass();
                editField.setText(hib.y(j3, storyItem));
                this.V1.M1(this.w2, this.v1);
                this.V1.C2(M02, null);
            }
            tn tnVar = this.K0;
            w73 w73Var = this.v0;
            if (tnVar == null) {
                tn tnVar2 = new tn(false, false, false);
                this.K0 = tnVar2;
                oa8 oa8Var = this.x0;
                tnVar2.setCallback(oa8Var);
                this.K0.u(w73Var.i(xtb.G6));
                this.K0.w(ol.M(14.0f));
                this.M0 = new tm(oa8Var);
            }
            oa8 oa8Var2 = this.J0;
            if (oa8Var2 != null && this.L0 == null) {
                tn tnVar3 = new tn(false, false, false);
                this.L0 = tnVar3;
                tnVar3.setCallback(oa8Var2);
                this.L0.u(w73Var.i(xtb.G6));
                this.L0.w(ol.M(14.0f));
                this.N0 = new tm(oa8Var2);
            }
            if (i == -1) {
                h1();
            }
            e1(false);
            this.u1 = getStoriesCount();
            ta8Var.invalidate();
            invalidate();
        } else if (this.w1) {
            t0();
            boolean z4 = nb8Var.f;
            oa8 oa8Var3 = this.Q1;
            if (z4) {
                oa8Var3.setVisibility(8);
                if (this.V1 == null) {
                    n0();
                }
                this.V1.setVisibility(0);
            } else {
                oa8Var3.setVisibility(0);
                ga8 ga8Var3 = this.V1;
                if (ga8Var3 != null) {
                    ga8Var3.setVisibility(8);
                }
            }
            ga8 ga8Var4 = this.V1;
            if (ga8Var4 != null) {
                boolean z5 = nb8Var.f;
                x0(true);
                ga8Var4.U1(z5);
                this.V1.b2(nb8Var.f && !x0(true) && (this.p2 || this.V1.X0), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.t1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(hibVar.P0));
                    if (indexOf < 0 && !this.t1.isEmpty()) {
                        if (hibVar.P0 > ((Integer) this.t1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (hibVar.P0 < ((Integer) z00.g(1, this.t1)).intValue()) {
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
            ta8Var.invalidate();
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
                this.a2.setVisibility(((!this.z1 || nb8Var.f) && !this.A1) ? 8 : 0);
            }
            xdb xdbVar = this.d2;
            if (xdbVar != null) {
                xdbVar.setVisibility(8);
            }
            if (i == -1) {
                h1();
            }
            e1(false);
            ga8 ga8Var5 = this.V1;
            if (ga8Var5 != null) {
                ga8Var5.setVisibility((C0() || mhc.C(this.v1)) ? 8 : 0);
                ga8 ga8Var6 = this.V1;
                boolean z6 = nb8Var.f;
                x0(true);
                ga8Var6.U1(z6);
                this.V1.b2(nb8Var.f && !x0(true) && (this.p2 || this.V1.X0), true);
                zv3 editField2 = this.V1.getEditField();
                long j4 = this.v1;
                TL_stories.StoryItem storyItem2 = nb8Var.a;
                hibVar.getClass();
                editField2.setText(hib.y(j4, storyItem2));
                this.V1.M1(this.w2, this.v1);
                TLRPC.UserFull Y1 = zg7.s1(this.w2).Y1(this.v1);
                if (Y1 != null) {
                    this.V1.C2(null, Y1);
                } else {
                    zg7.s1(this.w2).e3(zg7.s1(this.w2).X1(Long.valueOf(this.v1)), this.t2, false, null);
                }
            }
            this.u1 = getStoriesCount();
            oa8 oa8Var4 = this.Q1;
            if (oa8Var4 != null) {
                oa8Var4.setVisibility(8);
            }
            ta8Var.invalidate();
            invalidate();
        }
        j0(false);
    }

    public final void g1() {
        boolean z = this.A1;
        TextView textView = this.b2;
        if (z) {
            if (textView != null) {
                textView.setText(pf6.M0(2131748566, null));
            }
            TextView textView2 = this.c2;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(pf6.M0(this.y1 ? 2131744305 : 2131744133, null));
        }
        TextView textView3 = this.c2;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.c2.setText(pf6.M0(2131744132, null));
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
        ta8 ta8Var = this.W0;
        Bitmap createBitmap = Bitmap.createBitmap(ta8Var.getWidth(), ta8Var.getHeight(), Bitmap.Config.ARGB_8888);
        y0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.D1;
    }

    public xbb getStoriesController() {
        return zg7.s1(this.w2).O1();
    }

    public int getStoriesCount() {
        return Math.max(this.x2, this.p1.size()) + this.q1.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.p1;
    }

    public final void h0() {
        xa8 xa8Var = this.E0;
        if (xa8Var.W.w()) {
            xa8Var.W.e(false);
        }
    }

    public final void h1() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.t1;
        hib hibVar = this.D0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.q1;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((wbb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == hibVar.P0) {
                        this.D1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.t1.indexOf(Integer.valueOf(hibVar.P0));
            if (indexOf < 0 && !this.t1.isEmpty()) {
                if (hibVar.P0 > ((Integer) this.t1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (hibVar.P0 < ((Integer) z00.g(1, this.t1)).intValue()) {
                    indexOf = this.t1.size() - 1;
                }
            }
            this.D1 = i + indexOf;
        } else {
            int i3 = hibVar.e1.get(this.v1, -1);
            this.D1 = i3;
            if (i3 == -1 && !hibVar.N0 && (peerStories = this.o1) != null && peerStories.max_read_id > 0) {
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
            ((yhb) this.K1).d.U();
        }
    }

    public final void i1(boolean z) {
        a8 a8Var = this.x3;
        if (a8Var == null || this.w3 == null || a8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(hib.B1 - 0.2f) < 0.05f) {
                this.x3.setSubtext(pf6.M0(2131743212, null));
            } else if (Math.abs(hib.B1 - 0.5f) < 0.05f) {
                this.x3.setSubtext(pf6.M0(2131743214, null));
            } else if (Math.abs(hib.B1 - 1.0f) < 0.05f) {
                this.x3.setSubtext(pf6.M0(2131743215, null));
            } else if (Math.abs(hib.B1 - 1.5f) < 0.05f) {
                this.x3.setSubtext(pf6.M0(2131743216, null));
            } else {
                float abs = Math.abs(hib.B1 - 2.0f);
                a8 a8Var2 = this.x3;
                if (abs < 0.05f) {
                    a8Var2.setSubtext(pf6.M0(2131743213, null));
                } else {
                    a8Var2.setSubtext(pf6.a0(null, null, 2131743217, rua.a(hib.B1).concat("x")));
                }
            }
        }
        this.w3.E0(z, hib.B1);
    }

    public final void j0(boolean z) {
        if (this.V1 != null && this.Z2 && this.U0) {
            u98 u98Var = this.I3;
            ol.r(u98Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.M1.B;
            this.V1.Q(true);
            boolean z2 = this.z1;
            nb8 nb8Var = this.I1;
            if ((z2 && !nb8Var.f) || this.A1) {
                this.e3 = false;
                this.V1.setEnabled(false);
                this.V1.W1(" ", z);
                return;
            }
            if (this.B1 > 0) {
                this.e3 = false;
                this.V1.setEnabled(true);
                this.V1.W1(f5b.T0(pf6.a0(null, null, 2131743567, pf6.E(this.B1, ','))), z);
                return;
            }
            if (!nb8Var.f && tL_storiesStealthMode != null) {
                int currentTime = ConnectionsManager.getInstance(this.w2).getCurrentTime();
                int i = tL_storiesStealthMode.active_until_date;
                if (currentTime < i) {
                    this.e3 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.w2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.V1.getEditField().getPaint().measureText(pf6.a0(null, null, 2131744531, String.format(locale, "%02d:%02d", 99, 99)));
                    this.V1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.V1.getEditField().getMeasuredWidth();
                    ga8 ga8Var = this.V1;
                    if (f >= measuredWidth) {
                        String a0 = pf6.a0(null, null, 2131744531, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        ga8Var.e = a0;
                        ga8Var.f = format;
                        ga8Var.y2(z);
                    } else {
                        ga8Var.W1(pf6.a0(null, null, 2131744532, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    ol.e3(u98Var, 1000L);
                    return;
                }
            }
            this.e3 = false;
            this.V1.setEnabled(true);
            boolean z3 = nb8Var.f;
            ga8 ga8Var2 = this.V1;
            if (!z3) {
                ga8Var2.W1(pf6.M0(this.y1 ? 2131745964 : 2131745969, null), z);
                return;
            }
            long starsPrice = ga8Var2.getStarsPrice();
            ga8 ga8Var3 = this.V1;
            if (starsPrice <= 0) {
                ga8Var3.W1(pf6.M0(2131751962, null), z);
                return;
            }
            ga8Var3.W1(f5b.Z0(false, pf6.a0(null, null, 2131751961, pf6.E((int) starsPrice, ',')), this.V1.k7), z);
            mo2 mo2Var = this.V1.k7[0];
            if (mo2Var != null) {
                mo2Var.H = 0.9f;
            }
        }
    }

    public final void j1() {
        TL_stories.PeerStories x;
        qbb qbbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.p1;
        arrayList.clear();
        hib hibVar = this.D0;
        if (!hibVar.N0) {
            ArrayList arrayList2 = this.t1;
            int i = 0;
            ArrayList arrayList3 = this.q1;
            if (arrayList2 != null && (qbbVar = hibVar.O0) != null) {
                if (qbbVar instanceof kbb) {
                    arrayList3.clear();
                    ArrayList E = zg7.s1(this.w2).O1().E(this.v1);
                    String str = ((kbb) hibVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            wbb wbbVar = (wbb) E.get(i2);
                            wdb wdbVar = wbbVar.c;
                            if (wdbVar != null && !wdbVar.g && TextUtils.equals(wdbVar.K0, str)) {
                                arrayList3.add(wbbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.t1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    t87 f = hibVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (hibVar.O0 != null) {
                while (i < hibVar.O0.i.size()) {
                    arrayList.add(((t87) hibVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = hibVar.Q0;
                if (peerStories == null || uh3.n(peerStories.peer) != this.v1) {
                    x = this.M1.x(this.v1);
                    this.o1 = x;
                    if (x == null) {
                        x = this.M1.y(this.v1);
                        this.o1 = x;
                    }
                } else {
                    x = hibVar.Q0;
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
        } else if (!hibVar.S0) {
            arrayList.add(hibVar.T0);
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
            r99 r99Var = this.l3;
            if (i > 0) {
                ol.u1(r99Var.getReactionsWindow().c);
                return true;
            }
            r99Var.getReactionsWindow().d();
            return true;
        }
        ra8 ra8Var = this.d1;
        if (ra8Var != null) {
            fk5 fk5Var = ra8Var.c;
            if (fk5Var != null) {
                fk5Var.f(true);
                ra8Var.c = null;
            }
            ra8Var.b = null;
            ra8Var.invalidate();
            ra8Var.b(false);
        }
        xa8 xa8Var = this.E0;
        if (xa8Var.W.w()) {
            xa8Var.W.e(false);
            return true;
        }
        fk5 fk5Var2 = this.z0;
        if (fk5Var2 != null) {
            fk5Var2.f(true);
        }
        fk5 fk5Var3 = this.A0;
        if (fk5Var3 != null) {
            fk5Var3.f(true);
        }
        gk5 gk5Var = this.Q2;
        if (gk5Var != null) {
            gk5Var.a();
        }
        ib8 ib8Var = this.n1;
        if (ib8Var != null && ib8Var.a) {
            ib8Var.a();
            return true;
        }
        ga8 ga8Var = this.V1;
        if (ga8Var != null && ga8Var.W0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.v0, getContext());
            boolean z = this.V1.d1;
            pd pdVar = alertDialog$Builder.a;
            if (z) {
                pdVar.S = pf6.M0(2131751352, null);
                pdVar.U = pf6.M0(2131751353, null);
            } else {
                pdVar.S = pf6.M0(2131751349, null);
                pdVar.U = pf6.M0(2131751350, null);
            }
            alertDialog$Builder.j(pf6.M0(2131751351, null), new s98(this, b));
            alertDialog$Builder.g(pf6.M0(2131751728, null), null);
            ((yhb) this.K1).h(pdVar);
            return true;
        }
        r99 r99Var2 = this.Z1;
        if (r99Var2 != null && r99Var2.getReactionsWindow() != null && !this.Z1.getReactionsWindow().r) {
            this.Z1.getReactionsWindow().d();
            return true;
        }
        ga8 ga8Var2 = this.V1;
        if (ga8Var2 != null && ga8Var2.U0()) {
            int i2 = this.s2;
            ga8 ga8Var3 = this.V1;
            if (i2 > 0) {
                ol.u1(ga8Var3.getEmojiView());
                return true;
            }
            ga8Var3.O0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < ol.M(20.0f)) {
            if (xa8Var.getVisibility() != 0 || xa8Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            xa8Var.D();
            this.a3 = false;
            this.W0.invalidate();
            return true;
        }
        ga8 ga8Var4 = this.V1;
        if (ga8Var4 != null) {
            long j = this.v1;
            TL_stories.StoryItem storyItem = this.I1.a;
            Editable editText = ga8Var4.getEditText();
            this.D0.getClass();
            hib.N(j, storyItem, editText);
        }
        ol.u1(this.V1);
        return true;
    }

    public final void k1(boolean z) {
        int i;
        n02 n02Var;
        boolean z2;
        int i2;
        nb8 nb8Var = this.I1;
        TL_stories.StoryItem storyItem = nb8Var.a;
        if (storyItem == null) {
            storyItem = nb8Var.c;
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
            hib hibVar = this.D0;
            oa8 oa8Var = this.x0;
            if (!z3) {
                int i3 = 3;
                if (storyViews == null || storyViews.views_count <= 0) {
                    this.u2.setText(hibVar.O0 == null ? pf6.M0(2131747841, null) : pf6.M0(2131747840, null));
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
                        TLObject b2 = zg7.s1(this.w2).b2(storyItem.views.recent_viewers.get(i4).longValue());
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
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pf6.H(',', "Views", storyItem.views.views_count));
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
                oa8Var.getLayoutParams().width = ol.M(40.0f);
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
            TLRPC.Chat M0 = zg7.s1(this.w2).M0(Long.valueOf(-this.v1));
            if (!(this.y1 && (ne2.q(M0) || ne2.s0(M0))) && storyItem.views.views_count > 0) {
                this.u2.setText(hibVar.O0 == null ? pf6.M0(2131747841, null) : pf6.M0(2131747840, null));
                this.u2.setTranslationX(ol.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new mo2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) ol.p0(storyItem.views.views_count, 0));
                this.u2.setText(spannableStringBuilder2);
            } else {
                this.u2.setText("");
            }
            oa8Var.getLayoutParams().width = (int) (ol.M(40.0f) + (this.O0 ? this.K0.d + ol.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.Q1.getLayoutParams()).rightMargin = ol.M(40.0f) + oa8Var.getLayoutParams().width;
            oa8 oa8Var2 = this.J0;
            if (oa8Var2 != null) {
                oa8Var2.getLayoutParams().width = (int) (ol.M(40.0f) + (this.P0 ? this.L0.d + ol.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.Q1.getLayoutParams()).rightMargin += oa8Var2.getLayoutParams().width;
                oa8Var2.requestLayout();
            }
            this.Q1.requestLayout();
            oa8Var.requestLayout();
            this.v2.setVisibility(8);
            this.z2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = nb8Var.a;
            ra8 ra8Var = this.d1;
            if (storyItem2 == null) {
                ra8Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < ra8Var.getChildCount(); i8++) {
                if (ra8Var.getChildAt(i8) instanceof wfb) {
                    ((wfb) ra8Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void l0() {
        if (this.C2 == null) {
            d51 d51Var = new d51(this, getContext(), this.v0);
            this.C2 = d51Var;
            d51Var.d3 = new ka8(this);
            d51Var.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            d51 d51Var2 = this.C2;
            d51Var2.X0 = true;
            d51Var2.v0();
            d51 d51Var3 = this.C2;
            d51Var3.Y0 = new la8(this);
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
        throw new UnsupportedOperationException("Method not decompiled: ob8.l1():void");
    }

    public final void m0() {
        if (this.R1 != null || getContext() == null) {
            return;
        }
        so2 so2Var = new so2(getContext(), this.B3);
        this.R1 = so2Var;
        so2Var.setOnClickListener(new v98(this, (byte) 5));
        addView(this.R1, tye.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void n0() {
        w73 w73Var = this.v0;
        ga8 ga8Var = new ga8(this, ol.X(getContext()), this, new nv0(w73Var, (byte) 4));
        this.V1 = ga8Var;
        zv3 editField = ga8Var.getEditField();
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
        this.V1.setDelegate(new ha8(this));
        setDelegate(this.V1);
        ga8 ga8Var2 = this.V1;
        ga8Var2.j6 = false;
        ga8Var2.k6 = true;
        if (this.I1.f) {
            ga8Var2.G1(false, false, false);
        } else {
            ga8Var2.G1(true, true, false);
        }
        this.V1.updateColors();
        ga8 ga8Var3 = this.V1;
        ga8Var3.l6 = true;
        addView(ga8Var3, tye.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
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
        w02Var.setOnClickListener(new s98(this, (byte) 2));
        addView(this.W1, tye.e(57, es7.W4, 85));
        this.W1.setVisibility(8);
        this.V1.setSideButtonsForAttach(this.W1);
        this.C0 = getChildCount();
    }

    public final void o0() {
        if (this.d2 != null) {
            return;
        }
        xdb xdbVar = new xdb(getContext(), this.v0);
        this.d2 = xdbVar;
        xdbVar.setOnClickListener(new v98(this, (byte) 7));
        this.d2.setAlpha(0.0f);
        this.d2.setVisibility(8);
        addView(this.d2, tye.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.U0 = true;
        this.Y0.I();
        this.a1.I();
        this.Z0.I();
        this.f3.I();
        this.h3.I();
        ga8 ga8Var = this.V1;
        if (ga8Var != null) {
            ga8Var.j1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b1;
            if (i >= arrayList.size()) {
                es7.f(this.w2).b(this, es7.T);
                es7.f(this.w2).b(this, es7.F2);
                es7.f(this.w2).b(this, es7.y5);
                es7.f(this.w2).b(this, es7.n3);
                es7.f(this.w2).b(this, es7.A5);
                es7.f(this.w2).b(this, es7.G5);
                es7.f(this.w2).b(this, es7.c3);
                es7.f(this.w2).b(this, es7.j3);
                es7.f(this.w2).b(this, es7.E);
                es7.e().b(this, es7.l4);
                return;
            }
            ((z89) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U0 = false;
        this.Y0.K();
        this.a1.K();
        this.Z0.K();
        this.f3.K();
        this.h3.K();
        ga8 ga8Var = this.V1;
        if (ga8Var != null) {
            ga8Var.i1();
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
                es7.f(this.w2).n(this, es7.T);
                es7.f(this.w2).n(this, es7.F2);
                es7.f(this.w2).n(this, es7.y5);
                es7.f(this.w2).n(this, es7.n3);
                es7.f(this.w2).n(this, es7.A5);
                es7.f(this.w2).n(this, es7.G5);
                es7.f(this.w2).n(this, es7.c3);
                es7.f(this.w2).n(this, es7.j3);
                es7.f(this.w2).n(this, es7.E);
                es7.e().n(this, es7.l4);
                return;
            }
            ((z89) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // psa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        r99 r99Var;
        ia8 ia8Var;
        hib hibVar = this.D0;
        if (hibVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = ol.m;
        }
        byte b = 0;
        if (this.E1 && this.T2 == null) {
            this.s2 = ((yhb) this.K1).d.q0;
        } else {
            this.s2 = 0;
        }
        int size = hibVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.s2;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.s2 < ol.M(20.0f)) {
            this.s2 = 0;
        }
        int i3 = this.s2;
        r99 r99Var2 = this.l3;
        if (r99Var2 == null || r99Var2.getReactionsWindow() == null || this.l3.getReactionsWindow().r) {
            ga8 ga8Var = this.V1;
            if (ga8Var != null && (ga8Var.U0() || this.V1.Z3)) {
                int measuredHeight = this.V1.getEmojiView().getMeasuredHeight();
                ga8 ga8Var2 = this.V1;
                if (measuredHeight == 0) {
                    i3 = ga8Var2.getEmojiPadding();
                } else if (ga8Var2.o4) {
                    ga8Var2.R();
                    i3 = this.V1.getStickersExpandedHeight();
                } else {
                    i3 = ga8Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.l3.getReactionsWindow().c.animate().translationY(-this.s2).setDuration(250L).setInterpolator(hb.w).start();
            i3 = 0;
        }
        boolean z2 = this.p2;
        int i4 = this.i2;
        lb8 lb8Var = this.i1;
        byte b2 = 1;
        if (i4 != i3) {
            this.p2 = false;
            nb8 nb8Var = this.I1;
            if (i3 <= 0 || !this.E1) {
                f = 8.0f;
                ga8 ga8Var3 = this.V1;
                if (ga8Var3 != null) {
                    hib.N(this.v1, nb8Var.a, ga8Var3.getEditText());
                }
            } else {
                this.p2 = true;
                this.c3 = false;
                this.n2 = i3;
                if (this.Z1 == null) {
                    f = 8.0f;
                    r99 r99Var3 = new r99(1, this.w2, new nv0(this.v0, (byte) 6), getContext(), LaunchActivity.Q());
                    this.Z1 = r99Var3;
                    r99Var3.setHint(pf6.M0(this.y1 ? 2131744306 : 2131744143, null));
                    r99 r99Var4 = this.Z1;
                    r99Var4.O0 = true;
                    addView(r99Var4, this.C0, tye.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.Z1.setDelegate(new qa8(this));
                    this.Z1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.Z1.setFragment(LaunchActivity.Q());
                this.Z1.setHint(pf6.M0(this.y1 ? 2131744306 : 2131744143, null));
                ba9 ba9Var = ba9.B;
                if (ba9Var != null) {
                    ba9Var.l = true;
                }
                ba9 ba9Var2 = ba9.C;
                if (ba9Var2 != null) {
                    ba9Var2.l = true;
                }
            }
            ga8 ga8Var4 = this.V1;
            if (ga8Var4 != null) {
                ga8Var4.b2(nb8Var.f && !x0(true) && this.p2, true);
            }
            if (this.p2 && (ia8Var = this.X2) != null) {
                ia8Var.setVisibility(0);
            }
            if (!this.p2 && (r99Var = this.Z1) != null) {
                r99Var.k();
            }
            lb8Var.setEnabled(!this.p2);
            if (this.V1 != null) {
                ol.U3(null, !this.p2, 0.1f, true, true);
            }
            if (this.E1 && this.p2) {
                hib hibVar2 = ((yhb) this.K1).d;
                if (!hibVar2.y) {
                    hibVar2.y = true;
                    hibVar2.U();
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
            ofFloat.addUpdateListener(new y98(this, b));
            this.j2.addListener(new ea8(this, b2));
            boolean z3 = this.p2;
            ValueAnimator valueAnimator2 = this.j2;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.j2.setInterpolator(hb.w);
                hibVar.h();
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
                        canvas.drawColor(lo2.o(-1, es7.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (nb8Var.f) {
                        fk5 fk5Var = this.X1;
                        if (fk5Var != null) {
                            if (!fk5Var.W) {
                                removeView(fk5Var);
                            }
                        }
                        if (!x0(true) && zg7.e1().getInt("taptostoryhighlighthint", 0) < 3) {
                            zg7.e1().edit().putInt("taptostoryhighlighthint", zg7.e1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            fk5 fk5Var2 = new fk5(getContext(), 3);
                            this.X1 = fk5Var2;
                            fk5Var2.u(pf6.M0(2131748556, null));
                            this.X1.setPadding(ol.M(f), 0, ol.M(f), 0);
                            fk5 fk5Var3 = this.X1;
                            fk5Var3.L = Layout.Alignment.ALIGN_OPPOSITE;
                            fk5Var3.r0 = new d78(this, fk5Var2, (byte) 4);
                            addView(fk5Var3, tye.e(-1, 100, 87));
                            this.X1.w();
                            l1();
                        }
                    }
                } else {
                    ga8 ga8Var5 = this.V1;
                    if (ga8Var5 != null) {
                        ga8Var5.getEditField().clearFocus();
                    }
                    fk5 fk5Var4 = this.X1;
                    if (fk5Var4 != null) {
                        fk5Var4.f(true);
                    }
                }
                this.o2 = true;
            } else {
                this.o2 = false;
            }
        } else {
            f = 8.0f;
        }
        ga8 ga8Var6 = this.V1;
        if (ga8Var6 != null && ga8Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.V1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        ta8 ta8Var = this.W0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ta8Var.getLayoutParams();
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
            ta8Var.setLayoutParams(layoutParams2);
        }
        oa8 oa8Var = this.Q1;
        if (oa8Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) oa8Var.getLayoutParams();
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
                        layoutParams5.bottomMargin = dn9.f(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = ol.M(64.0f) + i3;
                    }
                }
                z = this.r2;
                xa8 xa8Var = this.E0;
                LinearLayout linearLayout = this.I0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - ol.M(12.0f)) - ol.M(40.0f);
                    int M3 = this.w1 ? ol.M(40.0f) : ol.M(56.0f);
                    ((FrameLayout.LayoutParams) xa8Var.getLayoutParams()).bottomMargin = M3;
                    if (this.q2 != this.r2) {
                        xa8Var.setLayoutParams((FrameLayout.LayoutParams) xa8Var.getLayoutParams());
                    }
                    xa8Var.u0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ol.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) xa8Var.getLayoutParams()).bottomMargin = ol.M(f);
                    if (this.q2 != this.r2) {
                        xa8Var.setLayoutParams((FrameLayout.LayoutParams) xa8Var.getLayoutParams());
                    }
                    xa8Var.u0 = ol.M(f);
                }
                this.P2 = true;
                M = ol.M(48.0f);
                if (this.w0.getVisibility() == 0) {
                    M += ol.M(60.0f);
                }
                if (this.s0.getVisibility() == 0) {
                    M += ol.M(40.0f);
                }
                cg0 cg0Var = lb8Var.b;
                TextView[] textViewArr = lb8Var.c;
                layoutParams = (FrameLayout.LayoutParams) cg0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    lb8Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.q2 = this.r2;
            }
            xbVar2.setTextColor(lo2.o(-1, es7.U2));
            layoutParams4.topMargin = ((M2 + size2) - ol.M(12.0f)) - ol.M(40.0f);
        }
        c = 0;
        rVar = this.D2;
        if (rVar != null) {
        }
        z = this.r2;
        xa8 xa8Var2 = this.E0;
        LinearLayout linearLayout2 = this.I0;
        if (z) {
        }
        this.P2 = true;
        M = ol.M(48.0f);
        if (this.w0.getVisibility() == 0) {
        }
        if (this.s0.getVisibility() == 0) {
        }
        cg0 cg0Var2 = lb8Var.b;
        TextView[] textViewArr2 = lb8Var.c;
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
        vn7 vn7Var = new vn7(getContext(), this.B3);
        this.U1 = vn7Var;
        vn7Var.setOnClickListener(new v98(this, (byte) 9));
        vn7 vn7Var2 = this.U1;
        xd6 xd6Var = xd6.N;
        boolean z = true;
        vn7Var2.b(xd6Var != null && xd6Var.r(), false);
        vn7 vn7Var3 = this.U1;
        xd6 xd6Var2 = xd6.N;
        if (xd6Var2 != null && !xd6Var2.G) {
            z = false;
        }
        vn7Var3.a(z, false);
        addView(this.U1, tye.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void q0() {
        if (this.T1 != null || getContext() == null) {
            return;
        }
        this.S1 = new zz7(getContext(), this.w2);
        a08 a08Var = new a08(getContext(), this.S1, this.B3);
        this.T1 = a08Var;
        a08Var.setOnClickListener(new v98(this, (byte) 10));
        this.T1.setOnLongClickListener(new x98(this, (byte) 1));
        addView(this.T1, tye.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.S1, tye.d(es7.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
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
        this.b2.setText(pf6.M0(this.y1 ? 2131744305 : 2131744133, null));
        TextView textView2 = new TextView(getContext());
        this.c2 = textView2;
        textView2.setTextColor(-1);
        this.c2.setTextSize(1, 12.0f);
        TextView textView3 = this.c2;
        int M = ol.M(40.0f);
        textView3.setBackground(xtb.i0(M, M, M, M, 452984831, 855638015, 855638015));
        this.c2.setGravity(17);
        e5f.a(this.c2);
        this.c2.setText(pf6.M0(2131744132, null));
        this.c2.setPadding(ol.M(7.0f), 0, ol.M(7.0f), 0);
        this.a2.addView(imageView, tye.t(22, 22, 16, 12, 1, 4, 0));
        this.a2.addView(this.b2, tye.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.a2.addView(this.c2, tye.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.V1.addView(this.a2, tye.d(-1, -1.0f, es7.D1, 14.0f, 0.0f, 8.0f, 0.0f));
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
        this.V2.setText(pf6.M0(2131744131, null));
        addView(this.V2, tye.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public void setAccount(int i) {
        this.w2 = i;
        this.M1 = zg7.s1(i).e0;
        this.e1.b = i;
        r99 r99Var = this.Z1;
        if (r99Var != null) {
            r99Var.setCurrentAccount(i);
            this.Z1.m(null, null, true);
        }
        r99 r99Var2 = this.l3;
        if (r99Var2 != null) {
            r99Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        Q0(0L, z);
    }

    public void setDelegate(jb8 jb8Var) {
        this.K1 = jb8Var;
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
                z87 z87Var = this.P3;
                if (z) {
                    ol.r(z87Var);
                    ol.e3(z87Var, 250L);
                } else {
                    ol.r(z87Var);
                    hib hibVar = ((yhb) this.K1).d;
                    hibVar.l1 = true;
                    hibVar.U();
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
        oa8 oa8Var = new oa8(this, getContext(), (byte) 0);
        this.Q1 = oa8Var;
        oa8Var.setClickable(true);
        addView(this.Q1, tye.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        y81 y81Var = new y81(this, getContext());
        this.z2 = y81Var;
        y81Var.setOnClickListener(new v98(this, (byte) 8));
        this.Q1.addView(this.z2, tye.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        n02 n02Var = new n02((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.v2 = n02Var;
        n02Var.setAvatarsTextSize(ol.M(18.0f));
        this.Q1.addView(this.v2, tye.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.u2 = textView;
        textView.setTextSize(1, 14.0f);
        this.u2.setTextColor(-1);
        this.Q1.addView(this.u2, tye.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.r1.s);
        y81 y81Var2 = this.z2;
        int M = ol.M(15.0f);
        int o = lo2.o(-1, es7.E1);
        y81Var2.setBackground(xtb.i0(M, M, M, M, 0, o, o));
        imageView.setBackground(xtb.N(lo2.o(-1, es7.E1), -ol.M(2.0f), -ol.M(2.0f)));
    }

    public final void u0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (C0() || this.I1.f) {
            return;
        }
        boolean p = ygc.h(this.w2).p();
        w73 w73Var = this.v0;
        if (p) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, pf6.M0(2131744530, null), false, w73Var).setOnClickListener(new v98(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(lo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        ca8 ca8Var = new ca8(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, pf6.M0(2131744530, null), false, w73Var);
        c.setOnClickListener(new v98(this, (byte) 13));
        c.setIcon(ca8Var);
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
        textView.setText(pf6.M0(2131744093, null));
        int i = xtb.G6;
        w73 w73Var = this.v0;
        vub.X(textView, i, w73Var);
        TextView textView2 = new TextView(getContext());
        e5f.a(textView2);
        textView2.setText(pf6.M0(2131754215, null));
        int i2 = xtb.Ji;
        vub.X(textView2, i2, w73Var);
        textView2.setPadding(ol.M(16.0f), ol.M(12.0f), ol.M(16.0f), ol.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(ol.o());
        textView2.setTextSize(1, 15.0f);
        int M = ol.M(8.0f);
        int i3 = xtb.Fi;
        int v0 = xtb.v0(i3, w73Var);
        int o = lo2.o(xtb.v0(i2, w73Var), 30);
        eg0 i0 = xtb.i0(M, M, M, M, v0, o, o);
        rub M2 = vub.M(i3);
        rub g = vub.g(i2, 30);
        textView2.setBackground(i0);
        vub.j(textView2, i0, M2, g, w73Var);
        textView2.setOnClickListener(new v98(this, (byte) 6));
        linearLayout.addView(textView, tye.o(-1, -2));
        linearLayout.addView(textView2, tye.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, tye.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.W0.addView(frameLayout);
        this.U2 = frameLayout;
    }

    public final void w0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.v0, getContext());
        String M0 = pf6.M0(C0() ? 2131751521 : 2131751444, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.M0(C0() ? 2131751522 : 2131751445, null);
        alertDialog$Builder.j(pf6.M0(2131751555, null), new s98(this, b));
        alertDialog$Builder.g(pf6.M0(2131752562, null), new rt7((byte) 26));
        ((yhb) this.K1).h(pdVar);
        pdVar.h();
    }

    public final boolean x0(boolean z) {
        xd6 xd6Var;
        TLRPC.Peer l;
        long e = ygc.h(this.w2).e();
        long j = this.v1;
        hib hibVar = this.D0;
        if (j >= 0) {
            if (hibVar == null || (xd6Var = hibVar.B0) == null || !xd6Var.o()) {
                return false;
            }
            return !z || (l = hibVar.B0.l()) == null || this.v1 == uh3.n(l) || uh3.n(l) == e || this.v1 == e;
        }
        xd6 xd6Var2 = hibVar.B0;
        if (xd6Var2 == null || !z) {
            return false;
        }
        TLRPC.Peer l2 = xd6Var2.l();
        TLRPC.Chat M0 = zg7.s1(this.w2).M0(Long.valueOf(-this.v1));
        if (hibVar.B0.o() || ne2.w(14, M0)) {
            return l2 == null || this.v1 == uh3.n(l2) || uh3.n(l2) == ygc.h(this.w2).e();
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
        ta8 ta8Var = this.W0;
        canvas.scale(i / ta8Var.getMeasuredWidth(), i2 / ta8Var.getMeasuredHeight());
        this.Y0.h(canvas, null);
        canvas.restore();
    }

    public final void z0(qfb qfbVar, TL_stories.StoryItem storyItem) {
        jb8 jb8Var = this.K1;
        sfb sfbVar = new sfb(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.v0);
        sfbVar.M0(qfbVar);
        is1 is1Var = sfbVar.h1;
        if (is1Var != null) {
            for (View view : is1Var.getViewPages()) {
                if (view instanceof nfb) {
                    ((nfb) view).f(false);
                }
            }
        }
        sfbVar.G0(true);
        sfbVar.J1 = new qq6(this, storyItem, (byte) 27);
        ((yhb) jb8Var).h(sfbVar);
    }
}
