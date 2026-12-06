// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class b32 extends cz implements ut7, ly0, wa4 {
    public final ao A0;
    public i52 A1;
    public boolean A2;
    public ValueAnimator A3;
    public boolean A4;
    public final ao B0;
    public o92 B1;
    public final v12 B2;
    public int B3;
    public boolean B4;
    public final ImageView C0;
    public u52 C1;
    public final w12 C2;
    public int C3;
    public p1 C4;
    public final rc D0;
    public boolean D1;
    public final l96 D2;
    public boolean D3;
    public boolean D4;
    public final ImageView E0;
    public float E1;
    public final u22 E2;
    public RecyclerView E3;
    public wd E4;
    public final rc F0;
    public final p22[] F1;
    public boolean F2;
    public int F3;
    public boolean F4;
    public boolean G0;
    public final LongSparseArray G1;
    public final RadialProgressView G2;
    public int G3;
    public rc1 G4;
    public boolean H0;
    public p22 H1;
    public boolean H2;
    public int H3;
    public final h25 H4;
    public boolean I0;
    public p22 I1;
    public final ao I2;
    public int I3;
    public final l35 I4;
    public int J0;
    public final lm0 J1;
    public float J2;
    public RecyclerView J3;
    public final n35 J4;
    public c K0;
    public final lm0 K1;
    public int K2;
    public final y K3;
    public final nm0 K4;
    public int L0;
    public final x12 L1;
    public k97 L2;
    public boolean L3;
    public final ps0 L4;
    public int M0;
    public final v12 M1;
    public boolean M2;
    public final int[] M3;
    public int M4;
    public boolean N0;
    public final y12 N1;
    public final int N2;
    public final int[] N3;
    public boolean O0;
    public final ImageView O1;
    public boolean O2;
    public final wl1 O3;
    public boolean P0;
    public final int[] P1;
    public boolean P2;
    public View P3;
    public boolean Q0;
    public final v12 Q1;
    public boolean Q2;
    public final h22 Q3;
    public gs5 R0;
    public final d22 R1;
    public boolean R2;
    public jxa R3;
    public boolean S0;
    public final TextPaint S1;
    public boolean S2;
    public AnimatorSet S3;
    public final v58 T0;
    public final RectF T1;
    public boolean T2;
    public to1 T3;
    public p92 U0;
    public final Paint U1;
    public boolean U2;
    public ValueAnimator U3;
    public is5 V0;
    public AnimatorSet V1;
    public boolean V2;
    public int V3;
    public boolean W0;
    public long W1;
    public int W2;
    public int W3;
    public boolean X0;
    public final u12 X1;
    public boolean X2;
    public boolean X3;
    public x42 Y0;
    public final b22 Y1;
    public boolean Y2;
    public int Y3;
    public i32 Z0;
    public byte Z1;
    public float Z2;
    public int Z3;
    public long a1;
    public bh0 a2;
    public float a3;
    public final od a4;
    public boolean b1;
    public boolean b2;
    public ValueAnimator b3;
    public final ry b4;
    public final z25 c1;
    public boolean c2;
    public int c3;
    public boolean c4;
    public final z25 d1;
    public boolean d2;
    public v22 d3;
    public final Paint d4;
    public final t12 e1;
    public final float e2;
    public h82 e3;
    public final ArrayList e4;
    public final Rect f1;
    public long f2;
    public final dz f3;
    public int f4;
    public final ArrayList g1;
    public final a g2;
    public boolean g3;
    public float g4;
    public boolean h1;
    public final ata h2;
    public final boolean h3;
    public final in0 h4;
    public float i1;
    public final v52 i2;
    public boolean i3;
    public boolean i4;
    public final h22 j1;
    public boolean j2;
    public final ArrayList j3;
    public p22 j4;
    public final e k1;
    public jta k2;
    public final Rect k3;
    public CharSequence k4;
    public final boolean l1;
    public final hta l2;
    public boolean l3;
    public Runnable l4;
    public vy1 m1;
    public final hta m2;
    public int m3;
    public byte m4;
    public qy0 n1;
    public final hta n2;
    public final ArrayList n3;
    public int n4;
    public boolean o1;
    public final hta o2;
    public final x22 o3;
    public final RectF o4;
    public final ChatAttachAlertPhotoLayout p1;
    public AnimatorSet p2;
    public View[] p3;
    public final RectF p4;
    public o42 q1;
    public final t7 q2;
    public boolean q3;
    public boolean q4;
    public l32 r1;
    public final gm7 r2;
    public boolean r3;
    public float r4;
    public final in0 s0;
    public t82 s1;
    public final t7 s2;
    public boolean s3;
    public boolean s4;
    public final in0 t0;
    public t82 t1;
    public uk5 t2;
    public final yr0 t3;
    public boolean t4;
    public final in0 u0;
    public h62 u1;
    public final t7 u2;
    public p22 u3;
    public boolean u4;
    public final in0 v0;
    public h52 v1;
    public final iy0 v2;
    public boolean v3;
    public f62 v4;
    public final in0 w0;
    public u72 w1;
    public final t7 w2;
    public int w3;
    public boolean w4;
    public final in0 x0;
    public z32 x1;
    public boolean x2;
    public int x3;
    public boolean x4;
    public final xh9 y0;
    public y82 y1;
    public final k22 y2;
    public boolean y3;
    public File y4;
    public ew1 z0;
    public i52 z1;
    public Object z2;
    public float z3;
    public double[] z4;

    public b32(Context context, e eVar, boolean z, boolean z2, boolean z3, final nvb nvbVar) {
        super(context, nvbVar);
        l35 l35Var;
        nm0 nm0Var;
        nm0 nm0Var2;
        q35 q35Var;
        q35 q35Var2;
        h25 h25Var;
        int i;
        int i2;
        n63 n63Var = n63.h;
        this.s0 = new in0(0, this, n63Var, 380L, false);
        this.t0 = new in0(1, this, n63Var, 380L, false);
        this.u0 = new in0(2, this, n63Var, 380L, false);
        this.v0 = new in0(3, this, n63Var, 380L, false);
        this.w0 = new in0(4, this, n63Var, 380L, true);
        this.x0 = new in0(5, this, n63Var, 320L, false);
        xh9 xh9Var = new xh9(new d12(this, (byte) 1), n63Var, 380L);
        this.y0 = xh9Var;
        this.N0 = false;
        this.O0 = false;
        this.P0 = false;
        this.Q0 = false;
        this.f1 = new Rect();
        this.g1 = new ArrayList();
        this.i1 = 0.0f;
        this.j1 = new h22(this, (byte) 0);
        this.o1 = false;
        p22[] p22VarArr = new p22[14];
        this.F1 = p22VarArr;
        this.G1 = new LongSparseArray();
        this.P1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.S1 = textPaint;
        this.T1 = new RectF();
        this.U1 = new Paint(1);
        this.d2 = true;
        this.e2 = 1.0f;
        mhd mhdVar = new mhd(this);
        this.j2 = true;
        this.F2 = false;
        this.H2 = false;
        int i3 = uic.t0;
        this.N2 = i3;
        this.O2 = true;
        this.P2 = true;
        this.Q2 = true;
        this.R2 = true;
        this.S2 = true;
        this.T2 = true;
        this.U2 = true;
        this.W2 = -1;
        this.X2 = true;
        this.c3 = ul.M(85.0f);
        this.f3 = new dz();
        new Paint(1);
        this.i3 = false;
        ArrayList arrayList = new ArrayList();
        this.j3 = arrayList;
        Rect rect = new Rect();
        this.k3 = rect;
        this.n3 = new ArrayList();
        this.o3 = new x22();
        this.t3 = new yr0(this, (byte) 4);
        this.z3 = 1.0f;
        in6 in6Var = new in6(this);
        this.K3 = new y(this, (byte) 16);
        this.M3 = new int[2];
        this.N3 = new int[2];
        this.O3 = new wl1(this, (byte) 3);
        this.Q3 = new h22(this, (byte) 1);
        this.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Z3 = TLObject.FLAG_31;
        this.a4 = new od(this, (byte) 2);
        this.d4 = new Paint();
        this.e4 = new ArrayList();
        this.h4 = new in0(6, this, n63.f, 180L, false);
        this.o4 = new RectF();
        this.p4 = new RectF();
        this.r4 = Float.NaN;
        this.t4 = true;
        this.u4 = false;
        this.D4 = false;
        this.F4 = false;
        n35 n35Var = new n35();
        this.J4 = n35Var;
        n35Var.a(svb.w0(svb.d6, this.a));
        this.e.G.add(new r25(n35Var, new d12(this, (byte) 10)));
        if (Build.VERSION.SDK_INT < 31 || !fma.f()) {
            this.H4 = null;
            l35Var = p35.a;
            this.I4 = l35Var;
            nm0Var = new nm0(n35Var, n35Var, n35Var);
            this.K4 = nm0Var;
            nm0Var2 = new nm0(n35Var, n35Var, n35Var);
            q35Var = null;
            q35Var2 = null;
            h25Var = null;
        } else {
            h25 h25Var2 = new h25();
            this.H4 = h25Var2;
            q35 q35Var3 = new q35(n35Var);
            q35Var3.f = n35Var;
            q35Var3.h = h25Var2.d(2);
            q35Var = new q35(null);
            q35Var.f = n35Var;
            q35Var.h = h25Var2.d(3);
            l35Var = h25Var2.d(1);
            this.I4 = l35Var;
            nm0Var = new nm0(q35Var3, q35Var, n35Var);
            this.K4 = nm0Var;
            nm0Var.k = true;
            int M = wc6.e(262144) ? ul.M(8.0f) : ul.M(48.0f);
            nm0Var.d = M;
            nm0Var.e = M;
            nm0 nm0Var3 = new nm0(q35Var, q35Var, n35Var);
            h25Var = h25Var2;
            nm0Var3.k = true;
            int M2 = ul.M(48.0f);
            nm0Var3.d = M2;
            nm0Var3.e = M2;
            nm0Var2 = nm0Var3;
            q35Var2 = q35Var3;
        }
        l35 l35Var2 = l35Var;
        this.L4 = new ps0(this, (byte) 3);
        this.b4 = new ry(this.s, this.r);
        this.f4 = svb.w0(svb.h5, this.a);
        this.h3 = z;
        this.l1 = (eVar instanceof gw1) && eVar.isInBubbleMode();
        this.F = new OvershootInterpolator(0.7f);
        this.k1 = eVar;
        this.x = this;
        yt7.f(i3).b(this, yt7.V0);
        yt7.f(i3).b(this, yt7.b5);
        yt7.f(i3).b(this, yt7.k5);
        yt7.f(i3).b(this, yt7.H1);
        arrayList.add(rect);
        k22 k22Var = new k22(this, context);
        this.y2 = k22Var;
        k22Var.setDelegate(new l22(this));
        this.d = k22Var;
        k22Var.addOnAttachStateChangeListener(new jd(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        k22 k22Var2 = this.d;
        int i4 = this.w;
        k22Var2.setPadding(i4, 0, i4, 0);
        a aVar = new a(context, nvbVar);
        this.g2 = aVar;
        aVar.d1 = true;
        aVar.setForcedMenuWidth(ul.M(46.0f));
        aVar.setBackButtonDrawable(new je0(false));
        int i5 = svb.j5;
        qwb.l(aVar, 1, i5, nvbVar);
        nm0 nm0Var4 = nm0Var2;
        int i6 = svb.I5;
        qwb.l(aVar, 3, i6, nvbVar);
        qwb.l(aVar, 5, i5, nvbVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new m22(this, (byte) 0));
        ata ataVar = new ata(context, nvbVar);
        this.h2 = ataVar;
        nm0 nm0Var5 = nm0Var;
        ataVar.setBackButtonDrawable(new je0(false));
        ataVar.setTitleGlass(true);
        ataVar.setAlpha(0.0f);
        ataVar.setVisibility(4);
        ataVar.setMenuOverlayProvider(new bh0(this, (byte) 1));
        this.i2 = new v52(aVar, ataVar, mhdVar);
        ataVar.setActionBarMenuOnItemClick(new m22(this, (byte) 1));
        hta a = ataVar.D().a(-100, R.drawable.ic_ab_other);
        this.l2 = a;
        a.setContentDescription(fg6.M0(2131754834, null));
        a.Y(false, false);
        gta menu = ataVar.getMenu();
        gm7 gm7Var = new gm7();
        this.r2 = gm7Var;
        menu.getClass();
        hta b = menu.b(-101, 0, null, gm7Var, ul.M(48.0f), null);
        this.m2 = b;
        b.setContentDescription(fg6.M0(2131754834, null));
        b.Y(false, false);
        hta a2 = ataVar.getMenu().a(-102, R.drawable.outline_header_search);
        this.n2 = a2;
        a2.setContentDescription(fg6.M0(2131745509, null));
        a2.Y(false, false);
        hta a3 = ataVar.getMenu().a(-103, R.drawable.ic_ab_other);
        this.o2 = a3;
        a3.setContentDescription(fg6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        q35 q35Var4 = q35Var;
        t7 t7Var = new t7(context, null, 0, svb.w0(i5, this.a), false, nvbVar);
        this.q2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(R.drawable.ic_ab_other);
        t7Var.setContentDescription(fg6.M0(2131754834, null));
        t7Var.setVisibility(4);
        t7Var.setAlpha(0.0f);
        t7Var.setScaleX(0.6f);
        t7Var.setScaleY(0.6f);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new d12(this, (byte) 11));
        t7Var.setAdditionalYOffset(ul.M(72.0f));
        t7Var.setTranslationX(ul.M(1.0f));
        kg0 f0 = svb.f0(svb.w0(i6, this.a), 6, -1);
        mwb M3 = qwb.M(i6);
        t7Var.setBackground(f0);
        qwb.j(t7Var, f0, null, M3, nvbVar);
        t7 t7Var2 = new t7(context, null, 0, svb.w0(i5, this.a), false, nvbVar);
        this.s2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(new gm7());
        t7Var2.setContentDescription(fg6.M0(2131754834, null));
        t7Var2.setVisibility(8);
        t7Var2.setAlpha(0.0f);
        t7Var2.setScaleX(0.6f);
        t7Var2.setScaleY(0.6f);
        t7Var2.setAdditionalYOffset(ul.M(72.0f));
        t7Var2.setTranslationX(-ul.M(3.0f));
        kg0 f02 = svb.f0(svb.w0(i6, this.a), 6, -1);
        mwb M4 = qwb.M(i6);
        t7Var2.setBackground(f02);
        qwb.j(t7Var2, f02, null, M4, nvbVar);
        final byte b2 = 4;
        t7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: h12
            public final /* synthetic */ b32 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w32 w32Var;
                byte b3 = b2;
                b32 b32Var = this.b;
                switch (b3) {
                    case 0:
                        long j = b32Var.f2;
                        if (j < 0 && (w32Var = (w32) b32Var.G1.get(-j)) != null) {
                            uw0 webViewContainer = w32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = b32Var.h1;
                        if (!z4) {
                            b32Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = b32Var.h1;
                        if (z5) {
                            b32Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        b32Var.H0();
                        break;
                    default:
                        if (b32Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ct6) {
                                        ct6 ct6Var = (ct6) entry.getValue();
                                        if (ct6Var.d()) {
                                            ct6Var.O = Boolean.valueOf(h0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.Q.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.Q.getChildAt(i7);
                                                if (childAt instanceof se8) {
                                                    se8 se8Var = (se8) childAt;
                                                    if (se8Var.getPhotoEntry() == ct6Var) {
                                                        se8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                fma.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout.O0();
                            }
                            b32Var.r1(true);
                            hta htaVar = b32Var.m2;
                            ata ataVar2 = b32Var.h2;
                            uk5 uk5Var = b32Var.t2;
                            if (uk5Var != null) {
                                uk5Var.f(true);
                            }
                            uk5 uk5Var2 = new uk5(b32Var.getContext(), 1);
                            b32Var.t2 = uk5Var2;
                            uk5Var2.u(ul.U2(fg6.M0(!h0 ? 2131748576 : 2131748577, null)));
                            b32Var.t2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((htaVar.getWidth() / 2.0f) + (htaVar.getX() + (ataVar2.getMenu().getTranslationX() + ataVar2.getMenu().getX())))) - ul.M(14.0f)));
                            b32Var.t2.setTranslationY(((ataVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - ul.M(54.0f));
                            uk5 uk5Var3 = b32Var.t2;
                            uk5Var3.r0 = new kz1(b32Var, uk5Var2, (byte) 4);
                            b32Var.d.addView(uk5Var3, n0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            b32Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        if (eVar != null) {
            i = i5;
            t7 t7Var3 = new t7(context, null, 0, svb.w0(i5, this.a), false, nvbVar);
            this.u2 = t7Var3;
            t7Var3.setLongClickEnabled(false);
            t7Var3.setIcon(R.drawable.outline_header_search);
            t7Var3.setContentDescription(fg6.M0(2131745509, null));
            t7Var3.setVisibility(4);
            t7Var3.setAlpha(0.0f);
            t7Var3.setTranslationX(-ul.M(42.0f));
            kg0 f03 = svb.f0(svb.w0(i6, this.a), 6, -1);
            mwb M5 = qwb.M(i6);
            t7Var3.setBackground(f03);
            qwb.j(t7Var3, f03, null, M5, nvbVar);
            t7Var3.setOnClickListener(new x6((byte) 2, this, z2));
        } else {
            i = i5;
        }
        t7 t7Var4 = new t7(context, null, 0, svb.w0(i, this.a), false, nvbVar);
        this.w2 = t7Var4;
        t7Var4.setLongClickEnabled(false);
        t7Var4.setIcon(R.drawable.ic_ab_other);
        t7Var4.setContentDescription(fg6.M0(2131754834, null));
        t7Var4.setVisibility(8);
        kg0 f04 = svb.f0(svb.w0(i6, this.a), 3, -1);
        mwb M6 = qwb.M(i6);
        t7Var4.setBackground(f04);
        qwb.j(t7Var4, f04, null, M6, nvbVar);
        final byte b3 = 0;
        t7Var4.e(1, R.drawable.msg_addbot, fg6.M0(2131744476, null)).setOnClickListener(new View.OnClickListener(this) { // from class: g12
            public final /* synthetic */ b32 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                nvb nvbVar2 = nvbVar;
                final b32 b32Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c = 1;
                char c2 = 1;
                switch (b4) {
                    case 0:
                        b32Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = b32Var.k1;
                        r0.T1(null, eVar2, nvbVar2);
                        PhotoViewer.r0().U1(b32Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i7 = b32Var.W2;
                        boolean z4 = b32Var.X2;
                        r02.h = i7;
                        r02.n = z4;
                        if (!b32Var.d3.x()) {
                            ul.v1(eVar2.getFragmentView().findFocus());
                            b32Var.j(b32Var.b.findFocus());
                        }
                        File w = ufb.w(b32Var.N2, "webp");
                        Point point = ul.q;
                        int i8 = point.x;
                        int i9 = point.y;
                        if (i8 > 1080 || i9 > 1080) {
                            float min = Math.min(i8, i9) / 1080.0f;
                            i8 = (int) (i8 * min);
                            i9 = (int) (i9 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i8, i9, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            if4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ct6 ct6Var = new ct6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ct6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new s12(b32Var, ct6Var), eVar2 instanceof gw1 ? (gw1) eVar2 : null);
                        if (b32Var.H0) {
                            PhotoViewer.r0().V(null, null, true, b32Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        y12 y12Var = b32Var.N1;
                        if (y12Var != null) {
                            qh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(b32Var.getContext(), nvbVar2);
                            b1Var.k1(y12Var.getText());
                            final char c3 = c2 == true ? 1 : 0;
                            b1Var.a2 = new mkc() { // from class: j12
                                @Override // mkc
                                public final void a(Object obj) {
                                    byte b5 = c3;
                                    b32 b32Var2 = b32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b5) {
                                        case 0:
                                            b22 b22Var = b32Var2.Y1;
                                            b22Var.setText(charSequence);
                                            b22Var.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            y12 y12Var2 = b32Var2.N1;
                                            y12Var2.setText(charSequence);
                                            y12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.i1(b32Var.a1, b32Var.L2 != null, new k12(b32Var, c == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        b22 b22Var = b32Var.Y1;
                        if (b22Var != null) {
                            qh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(b32Var.getContext(), nvbVar2);
                            b1Var2.k1(b22Var.getText());
                            final Object[] objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new mkc() { // from class: j12
                                @Override // mkc
                                public final void a(Object obj) {
                                    byte b5 = objArr3;
                                    b32 b32Var2 = b32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b5) {
                                        case 0:
                                            b22 b22Var2 = b32Var2.Y1;
                                            b22Var2.setText(charSequence);
                                            b22Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            y12 y12Var2 = b32Var2.N1;
                                            y12Var2.setText(charSequence);
                                            y12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.i1(b32Var.a1, b32Var.L2 != null, new k12(b32Var, objArr == true ? 1 : 0));
                            b1Var2.show();
                            break;
                        }
                        break;
                }
            }
        });
        t7Var4.setMenuYOffset(ul.M(-12.0f));
        t7Var4.setAdditionalXOffset(ul.M(12.0f));
        iy0 iy0Var = new iy0((byte) 2, context, this);
        this.v2 = iy0Var;
        iy0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, nvbVar);
        this.p1 = chatAttachAlertPhotoLayout;
        p22VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.H1 = chatAttachAlertPhotoLayout;
        this.f2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, n0f.c(-1.0f, -1));
        t12 t12Var = new t12(this, context, (byte) 0);
        this.e1 = t12Var;
        this.d.addView(t12Var, n0f.g());
        u12 u12Var = new u12(context);
        this.X1 = u12Var;
        this.d.addView(u12Var, n0f.e(-1, -2, 55));
        this.d.addView(aVar, n0f.c(-2.0f, -1));
        this.d.addView(ataVar, n0f.c(-2.0f, -1));
        v12 v12Var = new v12(this, context, (byte) 0);
        this.B2 = v12Var;
        w12 w12Var = new w12(this, context);
        this.C2 = w12Var;
        w12Var.setClipChildren(true);
        w12Var.setClipToPadding(false);
        u22 u22Var = new u22(this, context);
        this.E2 = u22Var;
        w12Var.setAdapter(u22Var);
        l96 l96Var = new l96(0, false);
        this.D2 = l96Var;
        w12Var.setLayoutManager(l96Var);
        w12Var.setVerticalScrollBarEnabled(false);
        w12Var.setHorizontalScrollBarEnabled(false);
        w12Var.setItemAnimator(null);
        w12Var.setLayoutAnimation(null);
        qwb.l(w12Var, 21, svb.A5, nvbVar);
        w12Var.z2 = true;
        w12Var.setOverScrollMode(2);
        t25 t25Var = this.e;
        nm0Var5.j = t25Var;
        nm0Var4.j = t25Var;
        q35 q35Var5 = q35Var2;
        z25 a4 = hh0.a(t25Var, l35Var2, n35Var, t12Var);
        this.c1 = a4;
        z25 c = hh0.c(this.e, l35Var2, n35Var, t12Var, ul.M(72.0f), ul.M(96.0f), ul.M(80.0f));
        this.d1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        lm0 c2 = nm0Var5.c(v12Var, c2e.g(nvbVar), false);
        c2.s(ul.M(28.0f));
        c2.r(ul.M(7.0f));
        v12Var.setBackground(c2);
        w12Var.setPadding(ul.M(11.0f), ul.M(11.0f), ul.M(11.0f), ul.M(11.0f));
        w12Var.setClipToOutline(true);
        int M7 = ul.M(11.0f);
        float M8 = ul.M(28.0f);
        mj mjVar = wpc.a;
        w12Var.setOutlineProvider(new upc(M7, M8));
        w12Var.setImportantForAccessibility(1);
        v12Var.addView(w12Var, n0f.g());
        this.d.addView(v12Var, n0f.e(-1, 70, 81));
        w12Var.setOnItemClickListener(new l0(this, nvbVar, (byte) 8));
        w12Var.setOnItemLongClickListener(new d12(this, (byte) 2));
        final byte b4 = 0;
        ao aoVar = new ao(context, true, false, true);
        this.I2 = aoVar;
        aoVar.setVisibility(8);
        aoVar.setAlpha(0.0f);
        aoVar.setGravity(17);
        aoVar.setTypeface(ul.o());
        int M9 = ul.M(16.0f);
        aoVar.setPadding(M9, 0, M9, 0);
        aoVar.setTextSize(ul.M(14.0f));
        aoVar.setOnClickListener(new View.OnClickListener(this) { // from class: h12
            public final /* synthetic */ b32 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w32 w32Var;
                byte b32 = b4;
                b32 b32Var = this.b;
                switch (b32) {
                    case 0:
                        long j = b32Var.f2;
                        if (j < 0 && (w32Var = (w32) b32Var.G1.get(-j)) != null) {
                            uw0 webViewContainer = w32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = b32Var.h1;
                        if (!z4) {
                            b32Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = b32Var.h1;
                        if (z5) {
                            b32Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        b32Var.H0();
                        break;
                    default:
                        if (b32Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = b32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ct6) {
                                        ct6 ct6Var = (ct6) entry.getValue();
                                        if (ct6Var.d()) {
                                            ct6Var.O = Boolean.valueOf(h0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i7);
                                                if (childAt instanceof se8) {
                                                    se8 se8Var = (se8) childAt;
                                                    if (se8Var.getPhotoEntry() == ct6Var) {
                                                        se8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                fma.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            b32Var.r1(true);
                            hta htaVar = b32Var.m2;
                            ata ataVar2 = b32Var.h2;
                            uk5 uk5Var = b32Var.t2;
                            if (uk5Var != null) {
                                uk5Var.f(true);
                            }
                            uk5 uk5Var2 = new uk5(b32Var.getContext(), 1);
                            b32Var.t2 = uk5Var2;
                            uk5Var2.u(ul.U2(fg6.M0(!h0 ? 2131748576 : 2131748577, null)));
                            b32Var.t2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((htaVar.getWidth() / 2.0f) + (htaVar.getX() + (ataVar2.getMenu().getTranslationX() + ataVar2.getMenu().getX())))) - ul.M(14.0f)));
                            b32Var.t2.setTranslationY(((ataVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - ul.M(54.0f));
                            uk5 uk5Var3 = b32Var.t2;
                            uk5Var3.r0 = new kz1(b32Var, uk5Var2, (byte) 4);
                            b32Var.d.addView(uk5Var3, n0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            b32Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        this.d.addView(aoVar, n0f.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G2 = radialProgressView;
        radialProgressView.setSize(ul.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, n0f.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.O1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = svb.z6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qwb.s(imageView, i7, nvbVar, mode);
        imageView.setImageResource(R.drawable.menu_link_above);
        imageView.setVisibility(8);
        final byte b5 = 1;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: h12
            public final /* synthetic */ b32 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w32 w32Var;
                byte b32 = b5;
                b32 b32Var = this.b;
                switch (b32) {
                    case 0:
                        long j = b32Var.f2;
                        if (j < 0 && (w32Var = (w32) b32Var.G1.get(-j)) != null) {
                            uw0 webViewContainer = w32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = b32Var.h1;
                        if (!z4) {
                            b32Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = b32Var.h1;
                        if (z5) {
                            b32Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        b32Var.H0();
                        break;
                    default:
                        if (b32Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = b32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ct6) {
                                        ct6 ct6Var = (ct6) entry.getValue();
                                        if (ct6Var.d()) {
                                            ct6Var.O = Boolean.valueOf(h0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof se8) {
                                                    se8 se8Var = (se8) childAt;
                                                    if (se8Var.getPhotoEntry() == ct6Var) {
                                                        se8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                fma.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            b32Var.r1(true);
                            hta htaVar = b32Var.m2;
                            ata ataVar2 = b32Var.h2;
                            uk5 uk5Var = b32Var.t2;
                            if (uk5Var != null) {
                                uk5Var.f(true);
                            }
                            uk5 uk5Var2 = new uk5(b32Var.getContext(), 1);
                            b32Var.t2 = uk5Var2;
                            uk5Var2.u(ul.U2(fg6.M0(!h0 ? 2131748576 : 2131748577, null)));
                            b32Var.t2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((htaVar.getWidth() / 2.0f) + (htaVar.getX() + (ataVar2.getMenu().getTranslationX() + ataVar2.getMenu().getX())))) - ul.M(14.0f)));
                            b32Var.t2.setTranslationY(((ataVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - ul.M(54.0f));
                            uk5 uk5Var3 = b32Var.t2;
                            uk5Var3.r0 = new kz1(b32Var, uk5Var2, (byte) 4);
                            b32Var.d.addView(uk5Var3, n0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            b32Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        v12 v12Var2 = new v12(this, context, b5);
        this.M1 = v12Var2;
        x12 x12Var = new x12(this, context);
        this.L1 = x12Var;
        v12Var2.addView(x12Var, n0f.e(-1, -1, yt7.D1));
        lm0 c3 = nm0Var4.c(k22Var, c2e.n(nvbVar), false);
        this.J1 = c3;
        c3.V = true;
        c3.t(ul.M(29.0f), ul.M(29.0f), 0.0f, 0.0f);
        c3.v(ul.M(32.0f));
        c3.T.g = 0.4f;
        c3.o();
        lm0 c4 = nm0Var5.c(x12Var, c2e.n(nvbVar), false);
        this.K1 = c4;
        c4.s(ul.M(22.0f));
        c4.r(ul.M(7.0f));
        x12Var.setPadding(ul.M(7.0f), ul.M(5.0f), ul.M(7.0f), ul.M(5.0f));
        v12Var2.setWillNotDraw(false);
        v12Var2.setVisibility(4);
        v12Var2.setAlpha(0.0f);
        this.d.addView(v12Var2, n0f.e(-1, -2, 83));
        v12Var2.setOnTouchListener(new i12((byte) 0));
        ao aoVar2 = new ao(context, false, false, false);
        this.A0 = aoVar2;
        aoVar2.setAllowCancel(true);
        aoVar2.setScaleProperty(0.6f);
        aoVar2.setVisibility(8);
        aoVar2.setTextSize(ul.M(15.0f));
        int i8 = svb.y6;
        qwb.U(aoVar2, i8, nvbVar);
        aoVar2.setTypeface(ul.o());
        aoVar2.setGravity(17);
        x12Var.addView(aoVar2, n0f.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.C0 = imageView2;
        rc rcVar = new rc(context);
        this.D0 = rcVar;
        imageView2.setImageDrawable(rcVar);
        imageView2.setScaleType(scaleType);
        int i9 = svb.Ll;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        qwb.s(imageView2, i9, nvbVar, mode2);
        int i10 = svb.i6;
        kg0 f05 = svb.f0(svb.w0(i10, this.a), 1, ul.M(16.0f));
        mwb M10 = qwb.M(i10);
        imageView2.setBackground(f05);
        qwb.j(imageView2, f05, null, M10, nvbVar);
        x12Var.addView(imageView2, n0f.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(fg6.M0(2131755003, null));
        b7f.a(imageView2);
        final byte b6 = 1;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: g12
            public final /* synthetic */ b32 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                nvb nvbVar2 = nvbVar;
                final b32 b32Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c5 = 1;
                char c22 = 1;
                switch (b42) {
                    case 0:
                        b32Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = b32Var.k1;
                        r0.T1(null, eVar2, nvbVar2);
                        PhotoViewer.r0().U1(b32Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i72 = b32Var.W2;
                        boolean z4 = b32Var.X2;
                        r02.h = i72;
                        r02.n = z4;
                        if (!b32Var.d3.x()) {
                            ul.v1(eVar2.getFragmentView().findFocus());
                            b32Var.j(b32Var.b.findFocus());
                        }
                        File w = ufb.w(b32Var.N2, "webp");
                        Point point = ul.q;
                        int i82 = point.x;
                        int i92 = point.y;
                        if (i82 > 1080 || i92 > 1080) {
                            float min = Math.min(i82, i92) / 1080.0f;
                            i82 = (int) (i82 * min);
                            i92 = (int) (i92 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i82, i92, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            if4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ct6 ct6Var = new ct6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ct6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new s12(b32Var, ct6Var), eVar2 instanceof gw1 ? (gw1) eVar2 : null);
                        if (b32Var.H0) {
                            PhotoViewer.r0().V(null, null, true, b32Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        y12 y12Var = b32Var.N1;
                        if (y12Var != null) {
                            qh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(b32Var.getContext(), nvbVar2);
                            b1Var.k1(y12Var.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            b1Var.a2 = new mkc() { // from class: j12
                                @Override // mkc
                                public final void a(Object obj) {
                                    byte b52 = c32;
                                    b32 b32Var2 = b32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            b22 b22Var2 = b32Var2.Y1;
                                            b22Var2.setText(charSequence);
                                            b22Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            y12 y12Var2 = b32Var2.N1;
                                            y12Var2.setText(charSequence);
                                            y12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.i1(b32Var.a1, b32Var.L2 != null, new k12(b32Var, c5 == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        b22 b22Var = b32Var.Y1;
                        if (b22Var != null) {
                            qh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(b32Var.getContext(), nvbVar2);
                            b1Var2.k1(b22Var.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new mkc() { // from class: j12
                                @Override // mkc
                                public final void a(Object obj) {
                                    byte b52 = objArr3;
                                    b32 b32Var2 = b32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            b22 b22Var2 = b32Var2.Y1;
                                            b22Var2.setText(charSequence);
                                            b22Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            y12 y12Var2 = b32Var2.N1;
                                            y12Var2.setText(charSequence);
                                            y12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.i1(b32Var.a1, b32Var.L2 != null, new k12(b32Var, objArr == true ? 1 : 0));
                            b1Var2.show();
                            break;
                        }
                        break;
                }
            }
        });
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.6f);
        imageView2.setScaleY(0.6f);
        this.L0 = qh7.s1(uic.t0).H0();
        y12 y12Var = new y12(this, context, k22Var, nvbVar);
        this.N1 = y12Var;
        y12Var.K = true;
        y12Var.setKeyboardHost(in6Var);
        y12Var.setHint(fg6.M0(2131754447, "AddCaption"));
        y12Var.v();
        y12Var.getEditText().setLayoutParams(n0f.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        y12Var.getEditText().addTextChangedListener(new z12(this, (byte) 0));
        x12Var.addView(y12Var, n0f.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        x12Var.setClipChildren(false);
        v12Var2.setClipChildren(false);
        y12Var.setClipChildren(false);
        u12Var.setPadding(ul.M(10.0f), ul.M(2.0f), ul.M(10.0f), ul.M(10.0f));
        u12Var.setWillNotDraw(false);
        b22 b22Var = new b22(this, context, k22Var, nvbVar);
        this.Y1 = b22Var;
        b22Var.K = true;
        b22Var.setKeyboardHost(in6Var);
        b22Var.getEditText().addTextChangedListener(new c22(this, eVar));
        b22Var.getEditText().setPadding(0, ul.M(9.0f), 0, ul.M(9.0f));
        b22Var.getEditText().setLayoutParams(n0f.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        b22Var.getEditText().setTextSize(1, 17.0f);
        b22Var.getEmojiButton().setLayoutParams(n0f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        b22Var.setHint(fg6.M0(2131754447, "AddCaption"));
        u12Var.addView(b22Var, n0f.e(-1, -2, yt7.D1));
        u12Var.setAlpha(0.0f);
        u12Var.setVisibility(8);
        y12Var.addView(imageView, n0f.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        lm0 c5 = nm0Var5.c(u12Var, c2e.n(nvbVar), false);
        c5.s(ul.M(22.0f));
        c5.r(ul.M(7.0f));
        u12Var.setBackground(c5);
        u12Var.setPadding(ul.M(11.0f), ul.M(9.0f), ul.M(11.0f), ul.M(9.0f));
        ao aoVar3 = new ao(context, false, false, false);
        this.B0 = aoVar3;
        aoVar3.setScaleProperty(0.6f);
        aoVar3.setVisibility(8);
        aoVar3.setTextSize(ul.M(15.0f));
        qwb.U(aoVar3, i8, nvbVar);
        aoVar3.setTypeface(ul.o());
        aoVar3.setGravity(17);
        aoVar3.setAllowCancel(true);
        u12Var.addView(aoVar3, n0f.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_link_below);
        qwb.s(imageView3, svb.Oe, nvbVar, mode);
        b22Var.addView(imageView3, n0f.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        final byte b7 = 2;
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: h12
            public final /* synthetic */ b32 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w32 w32Var;
                byte b32 = b7;
                b32 b32Var = this.b;
                switch (b32) {
                    case 0:
                        long j = b32Var.f2;
                        if (j < 0 && (w32Var = (w32) b32Var.G1.get(-j)) != null) {
                            uw0 webViewContainer = w32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = b32Var.h1;
                        if (!z4) {
                            b32Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = b32Var.h1;
                        if (z5) {
                            b32Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        b32Var.H0();
                        break;
                    default:
                        if (b32Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = b32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ct6) {
                                        ct6 ct6Var = (ct6) entry.getValue();
                                        if (ct6Var.d()) {
                                            ct6Var.O = Boolean.valueOf(h0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof se8) {
                                                    se8 se8Var = (se8) childAt;
                                                    if (se8Var.getPhotoEntry() == ct6Var) {
                                                        se8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                fma.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            b32Var.r1(true);
                            hta htaVar = b32Var.m2;
                            ata ataVar2 = b32Var.h2;
                            uk5 uk5Var = b32Var.t2;
                            if (uk5Var != null) {
                                uk5Var.f(true);
                            }
                            uk5 uk5Var2 = new uk5(b32Var.getContext(), 1);
                            b32Var.t2 = uk5Var2;
                            uk5Var2.u(ul.U2(fg6.M0(!h0 ? 2131748576 : 2131748577, null)));
                            b32Var.t2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((htaVar.getWidth() / 2.0f) + (htaVar.getX() + (ataVar2.getMenu().getTranslationX() + ataVar2.getMenu().getX())))) - ul.M(14.0f)));
                            b32Var.t2.setTranslationY(((ataVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - ul.M(54.0f));
                            uk5 uk5Var3 = b32Var.t2;
                            uk5Var3.r0 = new kz1(b32Var, uk5Var2, (byte) 4);
                            b32Var.d.addView(uk5Var3, n0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            b32Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.E0 = imageView4;
        rc rcVar2 = new rc(context);
        this.F0 = rcVar2;
        imageView4.setImageDrawable(rcVar2);
        imageView4.setScaleType(scaleType);
        qwb.s(imageView4, i9, nvbVar, mode2);
        kg0 f06 = svb.f0(svb.w0(i10, this.a), 1, ul.M(16.0f));
        mwb M11 = qwb.M(i10);
        imageView4.setBackground(f06);
        qwb.j(imageView4, f06, null, M11, nvbVar);
        u12Var.addView(imageView4, n0f.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(fg6.M0(2131755003, null));
        b7f.a(imageView4);
        final byte b8 = 2;
        imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: g12
            public final /* synthetic */ b32 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b8;
                nvb nvbVar2 = nvbVar;
                final b32 b32Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c52 = 1;
                char c22 = 1;
                switch (b42) {
                    case 0:
                        b32Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = b32Var.k1;
                        r0.T1(null, eVar2, nvbVar2);
                        PhotoViewer.r0().U1(b32Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i72 = b32Var.W2;
                        boolean z4 = b32Var.X2;
                        r02.h = i72;
                        r02.n = z4;
                        if (!b32Var.d3.x()) {
                            ul.v1(eVar2.getFragmentView().findFocus());
                            b32Var.j(b32Var.b.findFocus());
                        }
                        File w = ufb.w(b32Var.N2, "webp");
                        Point point = ul.q;
                        int i82 = point.x;
                        int i92 = point.y;
                        if (i82 > 1080 || i92 > 1080) {
                            float min = Math.min(i82, i92) / 1080.0f;
                            i82 = (int) (i82 * min);
                            i92 = (int) (i92 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i82, i92, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            if4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ct6 ct6Var = new ct6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ct6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new s12(b32Var, ct6Var), eVar2 instanceof gw1 ? (gw1) eVar2 : null);
                        if (b32Var.H0) {
                            PhotoViewer.r0().V(null, null, true, b32Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        y12 y12Var2 = b32Var.N1;
                        if (y12Var2 != null) {
                            qh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(b32Var.getContext(), nvbVar2);
                            b1Var.k1(y12Var2.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            b1Var.a2 = new mkc() { // from class: j12
                                @Override // mkc
                                public final void a(Object obj) {
                                    byte b52 = c32;
                                    b32 b32Var2 = b32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            b22 b22Var2 = b32Var2.Y1;
                                            b22Var2.setText(charSequence);
                                            b22Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            y12 y12Var22 = b32Var2.N1;
                                            y12Var22.setText(charSequence);
                                            y12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.i1(b32Var.a1, b32Var.L2 != null, new k12(b32Var, c52 == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        b22 b22Var2 = b32Var.Y1;
                        if (b22Var2 != null) {
                            qh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(b32Var.getContext(), nvbVar2);
                            b1Var2.k1(b22Var2.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new mkc() { // from class: j12
                                @Override // mkc
                                public final void a(Object obj) {
                                    byte b52 = objArr3;
                                    b32 b32Var2 = b32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            b22 b22Var22 = b32Var2.Y1;
                                            b22Var22.setText(charSequence);
                                            b22Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            y12 y12Var22 = b32Var2.N1;
                                            y12Var22.setText(charSequence);
                                            y12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.i1(b32Var.a1, b32Var.L2 != null, new k12(b32Var, objArr == true ? 1 : 0));
                            b1Var2.show();
                            break;
                        }
                        break;
                }
            }
        });
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setScaleX(0.6f);
        imageView4.setScaleY(0.6f);
        v12 v12Var3 = new v12(this, context, b8);
        this.Q1 = v12Var3;
        v12Var3.setFocusable(true);
        v12Var3.setFocusableInTouchMode(true);
        v12Var3.setVisibility(4);
        v12Var3.setScaleX(0.2f);
        v12Var3.setScaleY(0.2f);
        v12Var3.setAlpha(0.0f);
        v12Var3.setClipChildren(false);
        v12Var3.setClipToPadding(false);
        this.d.addView(v12Var3, n0f.e(yt7.u1, 50, 85));
        d22 d22Var = new d22(this, nvbVar, context);
        this.R1 = d22Var;
        d22Var.setImportantForAccessibility(2);
        v12Var3.addView(d22Var, n0f.e(-1, -1, yt7.D1));
        d22Var.setTranslationX(this.w);
        int M12 = ul.M(52.0f);
        int M13 = ul.M(38.0f);
        d22Var.L = M12;
        d22Var.M = M13;
        float M14 = ul.M(7.0f);
        float M15 = ul.M(6.0f);
        d22Var.P = M14;
        d22Var.Q = M15;
        d22Var.t0 = true;
        final byte b9 = 3;
        d22Var.setOnClickListener(new View.OnClickListener(this) { // from class: h12
            public final /* synthetic */ b32 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w32 w32Var;
                byte b32 = b9;
                b32 b32Var = this.b;
                switch (b32) {
                    case 0:
                        long j = b32Var.f2;
                        if (j < 0 && (w32Var = (w32) b32Var.G1.get(-j)) != null) {
                            uw0 webViewContainer = w32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = b32Var.h1;
                        if (!z4) {
                            b32Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = b32Var.h1;
                        if (z5) {
                            b32Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        b32Var.H0();
                        break;
                    default:
                        if (b32Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = b32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ct6) {
                                        ct6 ct6Var = (ct6) entry.getValue();
                                        if (ct6Var.d()) {
                                            ct6Var.O = Boolean.valueOf(h0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof se8) {
                                                    se8 se8Var = (se8) childAt;
                                                    if (se8Var.getPhotoEntry() == ct6Var) {
                                                        se8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                fma.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            b32Var.r1(true);
                            hta htaVar = b32Var.m2;
                            ata ataVar2 = b32Var.h2;
                            uk5 uk5Var = b32Var.t2;
                            if (uk5Var != null) {
                                uk5Var.f(true);
                            }
                            uk5 uk5Var2 = new uk5(b32Var.getContext(), 1);
                            b32Var.t2 = uk5Var2;
                            uk5Var2.u(ul.U2(fg6.M0(!h0 ? 2131748576 : 2131748577, null)));
                            b32Var.t2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((htaVar.getWidth() / 2.0f) + (htaVar.getX() + (ataVar2.getMenu().getTranslationX() + ataVar2.getMenu().getX())))) - ul.M(14.0f)));
                            b32Var.t2.setTranslationY(((ataVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - ul.M(54.0f));
                            uk5 uk5Var3 = b32Var.t2;
                            uk5Var3.r0 = new kz1(b32Var, uk5Var2, (byte) 4);
                            b32Var.d.addView(uk5Var3, n0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            b32Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        d22Var.setOnLongClickListener(new hn1(this, context, nvbVar, eVar, (byte) 1));
        textPaint.setTextSize(ul.M(12.0f));
        textPaint.setTypeface(ul.o());
        t12 t12Var2 = new t12(this, context, (byte) 1);
        t12Var2.setAlpha(0.0f);
        t12Var2.setScaleX(0.2f);
        t12Var2.setScaleY(0.2f);
        if (z) {
            O();
        }
        v58 v58Var = new v58(context);
        this.T0 = v58Var;
        this.d.addView(v58Var, n0f.c(-1.0f, -1));
        rm0 rm0Var = new rm0(nvbVar);
        rm0Var.e = new d12(this, (byte) 4);
        rm0Var.c = new d12(this, (byte) 5);
        rm0Var.d = new d12(this, (byte) 6);
        rm0Var.b = new d12(this, (byte) 7);
        float O = ul.O(3.3333333f);
        float O2 = ul.O(0.6666667f);
        rm0Var.n = O;
        rm0Var.r = O2;
        float O3 = ul.O(1.0f);
        float O4 = ul.O(0.6666667f);
        rm0Var.f = O3;
        rm0Var.h = O4;
        aVar.T(nm0Var5, rm0Var, false);
        ataVar.a0 = nm0Var5;
        ataVar.b0 = rm0Var;
        ataVar.B();
        ataVar.setMenuGlassColorProvider(c2e.l(nvbVar));
        chatAttachAlertPhotoLayout.Q.getFastScroll().a(nm0Var5, rm0Var);
        if (q35Var5 != null && q35Var4 != null) {
            o35 o35Var = new o35(q35Var5, q35Var4);
            nm0 nm0Var6 = new nm0(o35Var, q35Var4, n35Var);
            nm0Var6.k = true;
            int M16 = ul.M(48.0f);
            nm0Var6.d = M16;
            nm0Var6.e = M16;
            nm0Var6.j = this.e;
            ataVar.B0 = nm0Var6;
            ataVar.C0 = o35Var;
        }
        xh9Var.h(1L, false);
        this.e.i(this.d);
        t25 t25Var2 = this.e;
        t25Var2.a = new d12(this, (byte) 8);
        if (h25Var != null) {
            t25Var2.p = new d12(this, (byte) 9);
            ar arVar = t25Var2.q;
            if (arVar == null) {
                arVar = new ar();
                arVar.c = new float[64];
                arVar.d = new float[64];
                i2 = -1;
                arVar.b = -1;
                t25Var2.q = arVar;
            } else {
                i2 = -1;
            }
            arVar.b = i2;
        }
    }

    public static void A(dz dzVar, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() != 0 || f2 <= 0.0f) {
            return;
        }
        float f3 = i + f;
        float height = (f + view.getHeight()) - i2;
        boolean isEmpty = dzVar.A.isEmpty();
        RectF rectF = dzVar.A;
        if (isEmpty) {
            rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
        } else {
            rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
        }
        dzVar.B = Math.max(dzVar.B, f2);
    }

    public static boolean I(p22 p22Var) {
        return (p22Var == null || p22Var.getImeMode() != 0 || p22Var.getKeyboardList() == null) ? false : true;
    }

    public static void O0(p22 p22Var) {
        if (p22Var != null) {
            int i = qwb.b;
            Object tag = p22Var.getTag(R.id.theme_generation);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            p22Var.setTag(R.id.theme_generation, Integer.valueOf(i));
            try {
                qwb.c0(p22Var, true);
                p22Var.i();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    public static float j1(p22 p22Var) {
        return (p22Var == null || p22Var.Z()) ? 1.0f : 0.0f;
    }

    public static boolean z0(TLRPC.User user) {
        return (user == null || ijc.D(user) || ijc.v(user) || ijc.z(user) || ijc.C(user.id) || ijc.B(user) || ijc.u(user) || user.id == 489000 || qh7.K2(user)) ? false : true;
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        v22 v22Var = this.d3;
        if (v22Var == null || this.A2) {
            return;
        }
        boolean x = v22Var.x();
        this.A2 = true;
        ul.f3(new we7((Object) this, (Object) editTextBoldCursor, z, (byte) 11), x ? 200L : 0L);
    }

    public final void B(p22 p22Var) {
        float j1 = j1(p22Var);
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            this.A3 = null;
            valueAnimator.cancel();
        }
        float f = this.z3;
        if (f == j1) {
            return;
        }
        if (this.o3.a == 0) {
            this.z3 = j1;
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, j1);
        ofFloat.addUpdateListener(new e12(this, (byte) 2));
        ofFloat.addListener(new wy(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(n63.h);
        this.A3 = ofFloat;
        ofFloat.start();
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable == null || this.d == null) {
            return;
        }
        int p0 = p0();
        svb.C1(p0, drawable);
        this.f4 = p0;
        N(p0);
        E(true);
        this.d.invalidate();
    }

    public final void C() {
        if (j0().a.length() <= 0) {
            return;
        }
        this.H1.c(j0().getText());
    }

    public final void C0() {
        int i = 0;
        while (true) {
            p22[] p22VarArr = this.F1;
            if (i >= p22VarArr.length) {
                break;
            }
            p22 p22Var = p22VarArr[i];
            if (p22Var != null) {
                p22Var.w();
            }
            i++;
        }
        int i2 = this.N2;
        yt7.f(i2).n(this, yt7.V0);
        yt7.f(i2).n(this, yt7.b5);
        yt7.f(i2).n(this, yt7.k5);
        yt7.f(i2).n(this, yt7.H1);
        this.W0 = true;
        y12 y12Var = this.N1;
        if (y12Var != null) {
            y12Var.q();
        }
        b22 b22Var = this.Y1;
        if (b22Var != null) {
            b22Var.q();
        }
    }

    public final void D(dz dzVar) {
        ata ataVar = this.h2;
        if (ataVar != null) {
            ataVar.setTranslationY(dzVar.D - dzVar.f);
            View backButton = ataVar.getBackButton();
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = dzVar.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                int i = dzVar.l > 0.0f ? 0 : 4;
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            ataVar.setForceSkipTouches(dzVar.l < 0.5f);
            if (ataVar.getDoneButton() != null) {
                ataVar.b0(1.0f - dzVar.l, m0() - ul.M(7.0f), ul.M(7.0f));
            }
        }
    }

    public final void D0() {
        if (this.N || this.d == null || this.H1 == null) {
            return;
        }
        M0();
    }

    public final void E(boolean z) {
        p22 p22Var;
        CharSequence charSequence;
        u72 u72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        ata ataVar = this.h2;
        if (ataVar != null) {
            zsa zsaVar = ataVar.c;
            v52 v52Var = this.i2;
            if (v52Var == null || (p22Var = this.H1) == null) {
                return;
            }
            p22 p22Var2 = this.I1;
            p22 p22Var3 = (p22Var2 == null || v52Var.d != 0.0f) ? p22Var : p22Var2;
            w22 headerSpec = p22Var3.getHeaderSpec();
            p22 p22Var4 = this.j4;
            boolean z2 = p22Var3 != p22Var4 && (p22Var4 == null || (u72Var = this.w1) == null || !((p22Var3 == (chatAttachAlertPhotoLayout = this.p1) && p22Var4 == u72Var) || (p22Var3 == u72Var && p22Var4 == chatAttachAlertPhotoLayout)));
            if (v52Var.d == 0.0f && this.g4 > 0.0f && (headerSpec.c == null || z2 || !p22Var3.a0())) {
                W0(false, z);
                if (this.g4 > 0.0f) {
                    return;
                }
            }
            p22 p22Var5 = this.j4;
            if (p22Var5 != p22Var3) {
                this.j4 = p22Var3;
                if (p22Var5 != null) {
                    p22Var5.A(false);
                }
                p22Var3.A(true);
            }
            boolean z3 = v52Var.d >= 0.5f;
            if (z3 || (charSequence = headerSpec.c) == null) {
                charSequence = headerSpec.a;
            }
            boolean z4 = (z3 || headerSpec.c == null) ? false : true;
            Runnable runnable = z4 ? headerSpec.d : headerSpec.b;
            byte b = runnable == null ? (byte) 0 : z4 ? headerSpec.e : (byte) 1;
            if (!TextUtils.equals(charSequence, this.k4)) {
                this.k4 = charSequence;
                if (!z || ataVar.getAlpha() <= 0.0f) {
                    ataVar.setTitle(charSequence);
                } else {
                    boolean z5 = !z3;
                    if (ataVar.N()) {
                        zsaVar.h = b;
                        zsaVar.e(charSequence, z5, 150L, n63.h);
                        zsaVar.a(0);
                    } else {
                        ataVar.setTitle(charSequence);
                        ataVar.f0(b, zsaVar.f);
                    }
                    this.m4 = b;
                }
            }
            if (runnable != this.l4 || b != this.m4) {
                this.l4 = runnable;
                this.m4 = b;
                ataVar.f0(b, runnable);
            }
            int i = headerSpec.f;
            if (i == 0) {
                i = R.drawable.ic_ab_back;
            }
            int i2 = this.n4;
            if (i != i2) {
                if (i2 == 0 || !z) {
                    ataVar.setBackButtonImage(i);
                } else {
                    ataVar.setBackButtonImageAnimated(i);
                }
                this.n4 = i;
            }
            this.l2.Y(headerSpec.g, z);
            this.m2.Y(headerSpec.h, z);
            this.n2.Y(false, z);
            this.o2.Y(headerSpec.i, z);
            if (headerSpec.j) {
                if (ataVar.getDoneButton() == null) {
                    ataVar.C(40, fg6.M0(2131751711, null), cta.b, bta.b);
                    ataVar.b0(1.0f - this.f3.l, m0() - ul.M(7.0f), ul.M(7.0f));
                }
                ataVar.getDoneButton().a(headerSpec.k, z);
            } else {
                dta dtaVar = ataVar.n;
                if (dtaVar != null) {
                    ataVar.removeView(dtaVar);
                    ataVar.n = null;
                    ataVar.s();
                    ataVar.requestLayout();
                }
            }
            W0(headerSpec.c != null && p22Var3.a0(), z);
        }
    }

    public final void E0(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r = tL_attachMenuBot != null ? tL_attachMenuBot.short_name : ijc.r(user);
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = yw6.d0(this.N2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = fg6.a0("BotRemoveFromMenu", null, 2131752976, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = fg6.M0(2131752975, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        if (tL_attachMenuBot == null) {
            a0 = fg6.a0("BotRemoveInlineFromMenu", null, 2131752974, r);
        }
        wdVar.U = ul.U2(a0);
        alertDialog$Builder.j(fg6.M0(2131747506, "OK"), new we((Object) this, (Object) tL_attachMenuBot, (Object) user, (byte) 20));
        er8.y("Cancel", 2131752563, alertDialog$Builder, null);
    }

    public final void F(int i) {
        View[] g0 = g0();
        if (g0 != null) {
            if (i == 0 && this.A3 == null) {
                this.z3 = j1(this.H1);
            }
            int round = Math.round(i * this.z3);
            x22 x22Var = this.o3;
            if (i == x22Var.a && round == x22Var.b) {
                return;
            }
            int length = g0.length;
            for (int i2 = 0; i2 < length; i2++) {
                View view = g0[i2];
                v12 v12Var = this.B2;
                view.offsetTopAndBottom((view == v12Var ? x22Var.b : x22Var.a) - (view == v12Var ? round : i));
            }
            x22Var.a = i;
            x22Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void F0() {
        int i = 0;
        while (true) {
            p22[] p22VarArr = this.F1;
            if (i >= p22VarArr.length) {
                this.g3 = true;
                return;
            }
            p22 p22Var = p22VarArr[i];
            if (p22Var != null) {
                p22Var.L();
            }
            i++;
        }
    }

    public final void G() {
        ul.q3(this, 0, false, null);
        ul.k3(this, ((double) ul.B(p0())) > 0.721d);
    }

    public final void G0() {
        int i = 0;
        this.g3 = false;
        while (true) {
            p22[] p22VarArr = this.F1;
            if (i >= p22VarArr.length) {
                break;
            }
            p22 p22Var = p22VarArr[i];
            if (p22Var != null) {
                p22Var.O();
            }
            i++;
        }
        if (isShowing()) {
            this.d3.x();
        }
        u22 u22Var = this.E2;
        if (u22Var != null) {
            u22Var.f();
        }
    }

    public final void H() {
        z25 z25Var;
        x62 x62Var;
        int i;
        dz dzVar = this.f3;
        ata ataVar = this.h2;
        if (ataVar != null) {
            ataVar.setRowHeight(dzVar.C);
        }
        t12 t12Var = this.e1;
        if (t12Var != null && (z25Var = this.c1) != null) {
            int left = t12Var.getLeft();
            int top = t12Var.getTop();
            int i2 = dzVar.h;
            int max = (int) Math.max(dzVar.u, 0.0f);
            int i3 = dzVar.i;
            int ceil = (int) Math.ceil(dzVar.E);
            Rect rect = this.f1;
            rect.set(i2, max, i3, ceil);
            int i4 = -left;
            int i5 = -top;
            rect.offset(i4, i5);
            z25Var.setBounds(rect);
            z25Var.setAlpha((int) (dzVar.F * 255.0f));
            rect.set(dzVar.h, (int) Math.floor(dzVar.G), dzVar.i, dzVar.e);
            rect.offset(i4, i5);
            z25 z25Var2 = this.d1;
            z25Var2.setBounds(rect);
            z25Var2.setAlpha((int) (dzVar.H * 255.0f));
            t12Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if (chatAttachAlertPhotoLayout != null && (x62Var = chatAttachAlertPhotoLayout.Q) != null && x62Var.getFastScroll() != null && x62Var.getFastScroll().i0 != (i = ((int) (dzVar.E - dzVar.f)) + chatAttachAlertPhotoLayout.I1)) {
                x62Var.getFastScroll().i0 = i;
                if (x62Var.e1 != null && x62Var.getMeasuredHeight() != 0) {
                    x62Var.q1();
                    x62Var.p1(x62Var.getTop());
                    x62Var.e1.invalidate();
                }
            }
        }
        D(dzVar);
        u12 u12Var = this.X1;
        if (u12Var != null && u12Var.getVisibility() == 0) {
            u1();
        }
        if (dzVar.m && this.I1 != null) {
            p22 p22Var = this.H1;
            float f = dzVar.u - dzVar.q;
            if (p22Var.getTranslationY() != f) {
                p22Var.setTranslationY(f);
                p22Var.u();
            }
            p22 p22Var2 = this.I1;
            float f2 = dzVar.u - dzVar.k[1];
            if (p22Var2.getTranslationY() != f2) {
                p22Var2.setTranslationY(f2);
                p22Var2.u();
            }
        }
        int i6 = 0;
        while (i6 < 2) {
            p22 p22Var3 = i6 == 0 ? this.H1 : this.I1;
            if (p22Var3 != null) {
                p22Var3.R(dzVar);
            }
            i6++;
        }
        this.d.invalidate();
    }

    public final void H0() {
        k97 k97Var = this.L2;
        e eVar = this.k1;
        int i = this.N2;
        if (k97Var != null && k97Var.q5() && !se2.z(i, 24, k97.B0(this.L2.k)) && (eVar instanceof gw1)) {
            gw1 gw1Var = (gw1) eVar;
            wb7 wb7Var = gw1Var.y5;
            if (wb7Var == null) {
                wb7Var = wb7.b(this.L2.k.suggested_post);
            }
            if (!x4b.R(i, wb7Var.a)) {
                gw1Var.xc(wb7Var);
                return;
            }
        }
        if (this.L0 - this.M0 < 0) {
            ul.B3(this.A0);
            ul.B3(this.B0);
            try {
                this.R1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (qh7.s1(i).N3() || qh7.s1(i).n4.s1.f() <= this.M0) {
                return;
            }
            b1(eVar);
            return;
        }
        if (this.L2 == null && (eVar instanceof gw1)) {
            gw1 gw1Var2 = (gw1) eVar;
            if (gw1Var2.W7()) {
                in6 I = xj.I(getContext(), gw1Var2.a(), new d12(this, (byte) 13), this.a);
                this.n1 = I != null ? (qy0) I.a : null;
                return;
            }
        }
        p22 p22Var = this.H1;
        if (p22Var == this.p1 || p22Var == this.w1) {
            R0(true, 0, 0, this.W1, w0());
        } else {
            if (p22Var.W(true, 0, 0, this.W1, w0())) {
                return;
            }
            this.F4 = true;
            dismiss();
        }
    }

    public final void I0(int i) {
        e eVar = this.k1;
        if (i == 3) {
            if (this.R2 || !L()) {
                Activity parentActivity = eVar != null ? eVar.getParentActivity() : null;
                if (parentActivity != null) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                            parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                            return;
                        }
                    } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                        parentActivity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        return;
                    }
                }
                J0(true);
                return;
            }
            return;
        }
        if (i == 6 && ul.J1(eVar)) {
            if (this.u1 == null) {
                h62 h62Var = new h62(this, getContext(), this.a, (this.I0 || this.V2) ? false : true);
                this.u1 = h62Var;
                this.F1[5] = h62Var;
                f62 f62Var = this.v4;
                if (f62Var != null) {
                    h62Var.setDelegate(f62Var);
                } else if (eVar instanceof gw1) {
                    h62Var.setDelegate(new d12(this, (byte) 20));
                }
            }
            d1(this.u1);
        }
    }

    @Override // wa4
    public final void J(float f, int i) {
        if (i == 6 && f == 0.0f && !this.i4) {
            E(true);
        }
    }

    public final void J0(boolean z) {
        boolean z2 = this.R2;
        nvb nvbVar = this.a;
        if (!z2 && z) {
            p92 p92Var = new p92(3, this, nvbVar, getContext());
            this.U0 = p92Var;
            d1(p92Var);
        }
        int i = 1;
        if (this.r1 == null) {
            l32 l32Var = new l32(this, nvbVar, getContext());
            this.r1 = l32Var;
            this.F1[3] = l32Var;
            l32Var.setupBlurredSearchField(this.K4);
            this.r1.setDelegate(new d12(this, (byte) 19));
            if (this.I0) {
                this.r1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.k1;
        if (eVar instanceof gw1) {
            TLRPC.Chat chat = ((gw1) eVar).e;
            l32 l32Var2 = this.r1;
            if ((chat == null || se2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                i = -1;
            }
            l32Var2.setMaxSelectedFiles(i);
        }
        if (z) {
            d1(this.r1);
        }
    }

    public final void K() {
        this.E3 = null;
        this.D3 = false;
        RecyclerView recyclerView = this.J3;
        if (recyclerView == null) {
            return;
        }
        if (recyclerView != null) {
            recyclerView.u0(this.K3);
        }
        this.J3 = null;
    }

    public final void K0() {
        boolean z = this.U2;
        nvb nvbVar = this.a;
        if (!z) {
            p92 p92Var = new p92(5, this, nvbVar, getContext());
            this.U0 = p92Var;
            d1(p92Var);
        }
        if (this.q1 == null) {
            o42 o42Var = new o42(this, nvbVar, getContext());
            this.q1 = o42Var;
            this.F1[2] = o42Var;
            o42Var.setupBlurredSearchField(this.K4);
            this.q1.setDelegate(new i22(this));
        }
        e eVar = this.k1;
        if (eVar instanceof gw1) {
            TLRPC.Chat chat = ((gw1) eVar).e;
            this.q1.setMultipleSelectionAllowed(chat == null || se2.N(chat) || !chat.slowmode_enabled);
        }
        d1(this.q1);
    }

    public final boolean L() {
        e eVar = this.k1;
        return (eVar instanceof gw1) && ((gw1) eVar).V4();
    }

    public final void L0(boolean z) {
        boolean z2 = this.O2;
        nvb nvbVar = this.a;
        if (!z2 && z) {
            p92 p92Var = new p92(4, this, nvbVar, getContext());
            this.U0 = p92Var;
            d1(p92Var);
        }
        boolean z3 = false;
        if (this.v1 == null) {
            h52 h52Var = new h52(this.O0 ? 2 : 0, this, nvbVar, getContext());
            this.v1 = h52Var;
            this.F1[4] = h52Var;
            h52Var.setDelegate(new j22(this));
        }
        int i = 1;
        if (this.I0) {
            this.v1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.k1;
            if (eVar instanceof gw1) {
                TLRPC.Chat chat = ((gw1) eVar).e;
                h52 h52Var2 = this.v1;
                if ((chat == null || se2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                    i = -1;
                }
                h52Var2.setMaxSelectedFiles(i);
            } else {
                this.v1.setMaxSelectedFiles(this.W2);
                h52 h52Var3 = this.v1;
                if (!this.O0 && !this.X0) {
                    z3 = true;
                }
                h52Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        h52 h52Var4 = this.v1;
        h52Var4.r0 = this.O0;
        if (z) {
            d1(h52Var4);
        }
    }

    public final boolean M(CharSequence charSequence) {
        e eVar = this.k1;
        if (!(eVar instanceof gw1)) {
            return false;
        }
        return ChatActivityEnterView.O(this.N2, ((gw1) eVar).a(), eVar, charSequence);
    }

    public final void M0() {
        if (this.E3 == null && r0() > this.T.e && !this.S0 && this.I1 == null && I(this.H1)) {
            int currentItemTop = this.H1.getCurrentItemTop();
            int o0 = o0(this.H1);
            if (currentItemTop == Integer.MAX_VALUE || currentItemTop <= o0) {
                return;
            }
            this.H1.getKeyboardList().B0(currentItemTop - o0, yt7.Y3, n63.h);
        }
    }

    public final void N(int i) {
        int customActionBarColorKey;
        if (this.l3) {
            p22 p22Var = this.I1;
            if (p22Var == null) {
                p22Var = this.H1;
            }
            if ((p22Var instanceof w32) && (customActionBarColorKey = ((w32) p22Var).getCustomActionBarColorKey()) >= 0) {
                this.m3 = svb.w0(customActionBarColorKey, this.a);
            }
            i = this.m3;
        }
        n35 n35Var = this.J4;
        if (n35Var.b != i) {
            n35Var.a(i);
            o1();
            t12 t12Var = this.e1;
            if (t12Var != null) {
                t12Var.invalidate();
            }
        }
    }

    public final int N0() {
        int i = this.g0;
        int i2 = this.h0;
        if (i <= 0 || i2 <= 0) {
            Configuration configuration = getContext().getResources().getConfiguration();
            i = ul.M(configuration.screenWidthDp);
            i2 = ul.M(configuration.screenHeightDp);
        }
        return ul.M(Math.min(i, i2) >= ul.M(600.0f) ? 58.0f : i > i2 ? 48.0f : 56.0f);
    }

    public final void O() {
        w12 w12Var = this.C2;
        if (w12Var == null) {
            return;
        }
        int childCount = w12Var.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            w12Var.getChildAt(i2);
        }
        boolean z = this.h3;
        int i3 = z ? svb.Wg : svb.j5;
        iy0 iy0Var = this.v2;
        nvb nvbVar = this.a;
        qwb.X(iy0Var, i3, nvbVar);
        int w0 = svb.w0(z ? svb.Wg : svb.j5, nvbVar);
        boolean z2 = (this.X3 && w0 == this.W3) ? false : true;
        this.X3 = true;
        this.W3 = w0;
        t7 t7Var = this.q2;
        if (z2) {
            t7Var.setIconColor(w0);
        }
        svb.C1(svb.w0(z ? svb.Xg : svb.I5, nvbVar), t7Var.getBackground());
        int i4 = svb.E8;
        t7Var.O(svb.w0(i4, nvbVar), false);
        t7Var.O(svb.w0(i4, nvbVar), true);
        t7Var.I(svb.w0(svb.G8, nvbVar));
        t7 t7Var2 = this.s2;
        if (t7Var2 != null && z2) {
            t7Var2.setIconColor(w0);
        }
        t7 t7Var3 = this.u2;
        if (t7Var3 != null) {
            if (z2) {
                t7Var3.setIconColor(w0);
            }
            svb.C1(svb.w0(z ? svb.Xg : svb.I5, nvbVar), t7Var3.getBackground());
        }
        y12 y12Var = this.N1;
        nvb nvbVar2 = y12Var.M;
        mw3 mw3Var = y12Var.a;
        int i5 = y12Var.L;
        if (i5 == 0) {
            mw3Var.setHintTextColor(svb.w0(svb.H6, nvbVar2));
            int i6 = svb.G6;
            mw3Var.setCursorColor(svb.w0(i6, nvbVar2));
            mw3Var.setTextColor(svb.w0(i6, nvbVar2));
        } else if (i5 == 2 || i5 == 3) {
            mw3Var.setHintTextColor(-1929379841);
            mw3Var.setTextColor(-1);
            mw3Var.setCursorColor(-1);
            mw3Var.setHandlesColor(-1);
            mw3Var.setHighlightColor(822083583);
            mw3Var.E = -1;
        } else {
            mw3Var.setHintTextColor(svb.w0(svb.t5, nvbVar2));
            mw3Var.setTextColor(svb.w0(svb.j5, nvbVar2));
        }
        y12Var.c.setColorFilter(new PorterDuffColorFilter(svb.w0(svb.Oe, nvbVar2), PorterDuff.Mode.MULTIPLY));
        nw3 nw3Var = y12Var.d;
        if (nw3Var != null) {
            nw3Var.updateColors();
        }
        qwb.l(w12Var, 21, svb.A5, nvbVar);
        int i7 = z ? svb.Wg : svb.j5;
        a aVar = this.g2;
        qwb.l(aVar, 1, i7, nvbVar);
        qwb.l(aVar, 3, z ? svb.Xg : svb.I5, nvbVar);
        qwb.l(aVar, 5, z ? svb.Wg : svb.j5, nvbVar);
        v1();
        int p0 = p0();
        svb.C1(p0, this.r);
        this.f4 = p0;
        N(p0);
        this.d.invalidate();
        while (true) {
            p22[] p22VarArr = this.F1;
            if (i >= p22VarArr.length) {
                G();
                return;
            }
            p22 p22Var = p22VarArr[i];
            if (p22Var != null) {
                p22Var.i();
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r2.getSelectedItemsCount() > 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (k97.d3(r0.k) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(boolean z) {
        boolean z2;
        e eVar = this.k1;
        if (eVar == null || !(eVar instanceof gw1)) {
            return;
        }
        gw1 gw1Var = (gw1) eVar;
        tw3 tw3Var = this.h1 ? this.Y1 : this.N1;
        String obj = tw3Var != null ? tw3Var.getText().toString() : null;
        if (this.L2 == null) {
            p22 p22Var = this.H1;
            z2 = true;
            if (p22Var != null) {
            }
            if (u64.g(this.N2).e(obj, gw1Var.w8) <= 0) {
                k97 k97Var = gw1Var.F5;
                if (k97Var != null) {
                }
            }
            this.x0.a(z2, z);
            if (z2 || !w0()) {
            }
            T0(false, z);
            return;
        }
        z2 = false;
        this.x0.a(z2, z);
        if (z2) {
        }
    }

    public final void P0() {
        LongSparseArray longSparseArray;
        k22 k22Var = this.d;
        if (k22Var != null) {
            k22Var.setVisibility(4);
        }
        Object obj = this.z2;
        if (obj != null) {
            this.z2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof jxa) {
                ((jxa) obj).d();
            }
        }
        K();
        p22 p22Var = this.j4;
        this.j4 = null;
        if (p22Var != null) {
            p22Var.A(false);
        }
        S();
        ata ataVar = this.h2;
        if (ataVar != null) {
            ataVar.w(false);
        }
        this.q1 = null;
        this.y1 = null;
        this.r1 = null;
        this.s1 = null;
        this.t1 = null;
        this.u1 = null;
        this.v1 = null;
        this.C1 = null;
        this.A1 = null;
        this.z1 = null;
        this.B1 = null;
        this.x1 = null;
        int i = 0;
        while (true) {
            longSparseArray = this.G1;
            if (i >= longSparseArray.size()) {
                break;
            }
            w32 w32Var = (w32) longSparseArray.valueAt(i);
            if (w32Var != null) {
                ArrayList arrayList = this.n3;
                if (!arrayList.contains(w32Var)) {
                    arrayList.add(w32Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        V();
        int i2 = 1;
        while (true) {
            p22[] p22VarArr = this.F1;
            if (i2 >= p22VarArr.length) {
                break;
            }
            p22 p22Var2 = p22VarArr[i2];
            if (p22Var2 != null) {
                p22Var2.w();
                this.d.removeView(p22VarArr[i2]);
                p22VarArr[i2] = null;
            }
            i2++;
        }
        k1(false, false);
        super.d();
        if (this.D1) {
            this.D1 = false;
            this.E1 = 0.0f;
            e eVar = this.k1;
            if (eVar == null || eVar.getFragmentView() == null) {
                return;
            }
            View fragmentView = eVar.getFragmentView();
            WeakHashMap weakHashMap = gpc.a;
            woc.c(fragmentView);
        }
    }

    public final void Q() {
        ct4.d(this.O1, pvb.C(this.v0.e, this.w0.e, pte.a(this.x0.e), this.V2 ? 0.0f : 1.0f));
    }

    public final void Q0() {
        k22 k22Var;
        K();
        this.L3 = false;
        if (g0() != null) {
            F(0);
        }
        x22 x22Var = this.o3;
        x22Var.a = 0;
        x22Var.b = 0;
        x22Var.c = 0;
        x22Var.d = 0;
        x22Var.e = 0;
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            this.A3 = null;
            valueAnimator.cancel();
        }
        this.z3 = j1(this.H1);
        p22 p22Var = this.u3;
        if (p22Var != null) {
            this.u3 = null;
            p22Var.G();
        }
        this.v3 = false;
        p22 p22Var2 = this.H1;
        if (p22Var2 != null) {
            p22Var2.E();
        }
        p22 p22Var3 = this.I1;
        if (p22Var3 != null && p22Var3 != this.H1) {
            p22Var3.E();
        }
        this.q3 = false;
        this.r3 = false;
        if (this.s3 && (k22Var = this.d) != null) {
            k22Var.removeCallbacks(this.t3);
        }
        this.s3 = false;
        y12 y12Var = this.N1;
        if (y12Var != null && this.G4 != null) {
            l1();
        }
        if (y12Var != null) {
            y12Var.s(false);
            y12Var.e();
        }
        b22 b22Var = this.Y1;
        if (b22Var != null) {
            b22Var.s(false);
            b22Var.e();
        }
    }

    public final void R() {
        d22 d22Var = this.R1;
        v12 v12Var = this.Q1;
        u12 u12Var = this.X1;
        if (u12Var == null || u12Var.getVisibility() != 0 || u12Var.getAlpha() == 0.0f) {
            v12Var.setTranslationY(0.0f);
            d22Var.setAlpha(1.0f);
            return;
        }
        float f = this.s0.e;
        float abs = Math.abs(ul.T1(-1.0f, 1.0f, f));
        d22Var.setAlpha(abs * abs * abs * abs);
        v12Var.setTranslationY(ul.T1(0.0f, ((u12Var.getTranslationY() + u12Var.getTop()) - v12Var.getTop()) + ul.M(8.0f), n63.j.getInterpolation(f)));
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.M2) {
            return false;
        }
        e eVar = this.k1;
        if (eVar instanceof gw1) {
            gw1 gw1Var = (gw1) eVar;
            TLRPC.Chat chat = gw1Var.e;
            if (gw1Var.i() != null || ((se2.T(chat) && chat.megagroup) || !se2.T(chat))) {
                qh7.s1(this.N2).Z3.edit().putBoolean("silent_" + gw1Var.a(), !z).commit();
            }
        }
        if (M(j0().getText())) {
            return true;
        }
        C();
        if (this.x0.f) {
            this.M2 = true;
            this.d3.C0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long k0 = k0();
        p22 p22Var = this.H1;
        return xj.Y(this.N2, k0, f0() + (p22Var != null ? p22Var.getSelectedItemsCount() : 1), new mkc() { // from class: o12
            @Override // mkc
            public final void a(Object obj) {
                b32 b32Var = b32.this;
                b32Var.M2 = true;
                b32Var.d3.C0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    public final void S() {
        a aVar = this.g2;
        if (aVar.o0) {
            aVar.s(true);
        }
        ata ataVar = this.h2;
        if (ataVar == null || !ataVar.N) {
            return;
        }
        ataVar.x(true);
    }

    public final void S0(boolean z) {
        e eVar;
        View view = this.P3;
        wl1 wl1Var = this.O3;
        if (view != null) {
            view.removeOnLayoutChangeListener(wl1Var);
            this.P3 = null;
        }
        if (!z || (eVar = this.k1) == null || eVar.getFragmentView() == null) {
            return;
        }
        View fragmentView = eVar.getFragmentView();
        this.P3 = fragmentView;
        fragmentView.addOnLayoutChangeListener(wl1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v32 */
    public final void T() {
        float f;
        int i;
        boolean z;
        float f2;
        u12 u12Var;
        ?? r5;
        x12 x12Var;
        if (this.d == null || this.H1 == null || this.c4) {
            return;
        }
        dz dzVar = this.f3;
        dzVar.K = 0;
        RectF rectF = dzVar.A;
        RectF rectF2 = dzVar.y;
        int[] iArr = dzVar.b;
        float[] fArr = dzVar.k;
        dzVar.C = N0();
        zy zyVar = this.b;
        dzVar.a(zyVar.getWidth());
        dzVar.c = zyVar.getHeight();
        dzVar.d = this.d.getWidth();
        dzVar.e = this.d.getHeight();
        boolean z2 = this.l1;
        dzVar.f = z2 ? 0 : this.T.c;
        dzVar.g = this.T.e;
        int i2 = this.w;
        dzVar.h = i2;
        dzVar.i = this.d.getWidth() - i2;
        dzVar.j = q0();
        for (int i3 = 0; i3 < 2; i3++) {
            fArr[i3] = (dzVar.f + iArr[i3]) - dzVar.j;
        }
        p22 p22Var = this.I1;
        boolean z3 = p22Var != null && ((this.H1 instanceof u72) || (p22Var instanceof u72));
        dzVar.r = z3;
        dzVar.s = z3 ? this.i1 : 0.0f;
        v52 v52Var = this.i2;
        dzVar.l = v52Var != null ? v52Var.d : 0.0f;
        dzVar.a(this.g4);
        if (dzVar.m) {
            float f3 = dzVar.p;
            f = (ul.M(78.0f) * dzVar.o) + xg4.A(fArr[1], f3, dzVar.n, f3);
        } else if (dzVar.r) {
            float f4 = fArr[0];
            f = xg4.A(fArr[1], f4, dzVar.s, f4);
        } else {
            f = fArr[0];
        }
        float max = Math.max(f, 0.0f);
        float f5 = dzVar.l;
        dzVar.u = xg4.A(0.0f, max, f5, max) - dzVar.t;
        dzVar.v = 1.0f - f5;
        int i4 = this.f4;
        dzVar.w = i4;
        dzVar.x = Color.alpha(i4) == 255 && !z2;
        int M = ul.M(7.0f);
        rectF2.setEmpty();
        dzVar.z = 0.0f;
        u12 u12Var2 = this.X1;
        if (u12Var2 == null || u12Var2.getVisibility() != 0 || u12Var2.getAlpha() <= 0.0f) {
            i = 0;
            z = 1;
            f2 = 1.0f;
        } else {
            float s0 = s0(dzVar) + u12Var2.getTop();
            float f6 = M;
            i = 0;
            f2 = 1.0f;
            z = 1;
            rectF2.set(u12Var2.getX() + f6, s0 + f6, (u12Var2.getX() + u12Var2.getWidth()) - f6, (s0 + u12Var2.getHeight()) - f6);
            dzVar.z = u12Var2.getAlpha();
        }
        rectF.setEmpty();
        dzVar.B = 0.0f;
        v12 v12Var = this.B2;
        if (v12Var != null) {
            u12Var = u12Var2;
            A(dzVar, v12Var, v12Var.getY(), M, M, v12Var.getAlpha());
        } else {
            u12Var = u12Var2;
        }
        v12 v12Var2 = this.M1;
        if (v12Var2 != null && (x12Var = this.L1) != null && x12Var.getAlpha() > 0.0f) {
            A(dzVar, v12Var2, v12Var2.getY(), M + x12Var.getTop() + ((int) this.Z2), 0, v12Var2.getAlpha() * x12Var.getAlpha());
        }
        v12 v12Var3 = this.Q1;
        if (v12Var3 != null) {
            float f7 = (u12Var == null || u12Var.getVisibility() != 0 || u12Var.getAlpha() == 0.0f) ? 0.0f : this.s0.e;
            if (f7 < f2) {
                A(dzVar, v12Var3, v12Var3.getTop(), 0, 0, (f2 - f7) * v12Var3.getAlpha());
            }
        }
        ao aoVar = this.I2;
        if (aoVar != null) {
            int i5 = i;
            A(dzVar, aoVar, aoVar.getY(), i5 == true ? 1 : 0, i, aoVar.getAlpha());
            r5 = i5;
        } else {
            r5 = i;
        }
        dzVar.a((int) this.a0);
        dzVar.D = Math.max(dzVar.f, dzVar.u - ul.M(f2));
        p22 p22Var2 = this.I1;
        if (p22Var2 == null || v52Var == null || v52Var.d != 0.0f) {
            p22Var2 = this.H1;
        }
        float f8 = this.H1.k() ? 0.0f : f2;
        p22 p22Var3 = this.I1;
        if (p22Var3 != null) {
            f8 = xg4.A(p22Var3.k() ? 0.0f : f2, f8, dzVar.m ? dzVar.n : dzVar.r ? dzVar.s : f2, f8);
        }
        float M2 = ul.M(6.0f) + N0() + dzVar.f;
        if (!rectF2.isEmpty()) {
            M2 = xg4.A(rectF2.bottom + ul.M(5.33f), M2, dzVar.z, M2);
        }
        dzVar.E = M2;
        dzVar.F = (p22Var2.l() || v52Var == null || !v52Var.h || !v52Var.g) ? 0.0f : v52Var.d;
        dzVar.G = rectF.isEmpty() ? dzVar.e : rectF.top - ul.M(9.0f);
        dzVar.H = dzVar.B * f8;
        p22 p22Var4 = this.H1;
        p22 p22Var5 = this.I1;
        dzVar.a(iArr[r5]);
        dzVar.a(iArr[z]);
        dzVar.a(dzVar.c);
        dzVar.a(dzVar.d);
        dzVar.a(dzVar.e);
        dzVar.a(dzVar.f);
        dzVar.a(dzVar.g);
        dzVar.a(dzVar.h);
        dzVar.a(dzVar.i);
        dzVar.a(dzVar.j);
        dzVar.a(fArr[r5]);
        dzVar.a(fArr[z]);
        dzVar.a(dzVar.l);
        dzVar.a(dzVar.m ? f2 : 0.0f);
        dzVar.a(dzVar.n);
        dzVar.a(dzVar.o);
        dzVar.a(dzVar.p);
        dzVar.a(dzVar.q);
        dzVar.a(dzVar.r ? f2 : 0.0f);
        dzVar.a(dzVar.s);
        dzVar.a(dzVar.t);
        dzVar.a(dzVar.u);
        dzVar.a(dzVar.v);
        dzVar.a(dzVar.w >>> 16);
        dzVar.a(dzVar.w & 65535);
        dzVar.a(dzVar.x ? f2 : 0.0f);
        dzVar.a(rectF2.left);
        dzVar.a(rectF2.top);
        dzVar.a(rectF2.right);
        dzVar.a(rectF2.bottom);
        dzVar.a(dzVar.z);
        dzVar.a(rectF.left);
        dzVar.a(rectF.top);
        dzVar.a(rectF.right);
        dzVar.a(rectF.bottom);
        dzVar.a(dzVar.B);
        dzVar.a(dzVar.C);
        dzVar.a(dzVar.D);
        dzVar.a(dzVar.E);
        dzVar.a(dzVar.F);
        dzVar.a(dzVar.G);
        dzVar.a(dzVar.H);
        boolean z4 = (p22Var4 == dzVar.M && p22Var5 == dzVar.N && dzVar.K == dzVar.L) ? r5 : z;
        if (!z4) {
            int i6 = r5;
            while (true) {
                if (i6 >= dzVar.K) {
                    break;
                }
                if (Float.compare(dzVar.I[i6], dzVar.J[i6]) != 0) {
                    z4 = z;
                    break;
                }
                i6++;
            }
        }
        float[] fArr2 = dzVar.J;
        dzVar.J = dzVar.I;
        dzVar.I = fArr2;
        dzVar.L = dzVar.K;
        dzVar.M = p22Var4;
        dzVar.N = p22Var5;
        if (z4) {
            dzVar.a++;
            this.c4 = z;
            try {
                H();
            } finally {
                this.c4 = r5;
            }
        }
    }

    public final void T0(boolean z, boolean z2) {
        this.s0.a(z, z2);
        tw3 j0 = j0();
        this.h1 = z;
        tw3 j02 = j0();
        final byte b = 1;
        final boolean z3 = this.M1.getTag() != null;
        p22 p22Var = this.H1;
        final boolean z4 = this.h1 && (p22Var == this.p1 || p22Var == this.w1);
        u12 u12Var = this.X1;
        x12 x12Var = this.L1;
        if (z2) {
            u12Var.setVisibility(z3 ? 0 : 8);
            ViewPropertyAnimator duration = u12Var.animate().alpha((z4 && z3) ? 1.0f : 0.0f).setDuration(320L);
            n63 n63Var = n63.h;
            duration.setInterpolator(n63Var).setUpdateListener(new e12(this, (byte) 4)).withEndAction(new Runnable(this) { // from class: f12
                public final /* synthetic */ b32 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    b32 b32Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                b32Var.L1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                b32Var.X1.setVisibility(8);
                            }
                            b32Var.w1();
                            break;
                    }
                }
            }).start();
            x12Var.setVisibility(0);
            x12Var.animate().translationY((z4 || !z3) ? x12Var.getMeasuredHeight() : 0.0f).alpha((z4 || !z3) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(n63Var).setUpdateListener(new e12(this, r3)).withEndAction(new Runnable(this) { // from class: f12
                public final /* synthetic */ b32 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = r4;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    b32 b32Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                b32Var.L1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                b32Var.X1.setVisibility(8);
                            }
                            b32Var.w1();
                            break;
                    }
                }
            }).start();
        } else {
            u12Var.setVisibility((z4 && z3) ? 0 : 8);
            u12Var.setAlpha((z4 && z3) ? 1.0f : 0.0f);
            w1();
            x12Var.setAlpha((z4 || !z3) ? 0.0f : 1.0f);
            x12Var.setTranslationY((z4 || !z3) ? x12Var.getMeasuredHeight() : 0.0f);
            x12Var.setVisibility((z4 || !z3) ? (byte) 8 : (byte) 0);
        }
        if (j0 != j02) {
            j0.m(true);
            j02.setText(um.cloneSpans(j0.getText()));
            j02.getEditText().setAllowTextEntitiesIntersection(j0.getEditText().getAllowTextEntitiesIntersection());
            if (j0.getEditText().isFocused()) {
                j02.getEditText().requestFocus();
                j02.getEditText().setSelection(j0.getEditText().getSelectionStart(), j0.getEditText().getSelectionEnd());
            }
        }
        ul.e3(new yr0(this, b));
    }

    public final void U() {
        rc1 rc1Var = new rc1(this, getContext(), this.a1, LaunchActivity.Q(), this.a, (byte) 1);
        this.G4 = rc1Var;
        rc1Var.p(new bu9((Object) this, (byte) 14));
        k22 k22Var = this.d;
        k22Var.addView(this.G4, k22Var.indexOfChild(this.M1), n0f.e(-1, -1, 83));
        rc1 rc1Var2 = this.G4;
        rc1Var2.getAdapter().c = false;
        rc1Var2.getAdapter().d = false;
        rc1Var2.getAdapter().e = false;
        e eVar = this.k1;
        if (eVar instanceof gw1) {
            rc1Var2.getAdapter().n0 = false;
            gw1 gw1Var = (gw1) eVar;
            g67 adapter = rc1Var2.getAdapter();
            gw1Var.i();
            TLRPC.Chat chat = gw1Var.e;
            adapter.getClass();
            adapter.m0 = chat;
            rc1Var2.getAdapter().V(gw1Var.s8);
            rc1Var2.getAdapter().f0 = gw1Var.e != null;
        } else {
            rc1Var2.getAdapter().n0 = true;
            rc1Var2.getAdapter().V(null);
            rc1Var2.getAdapter().f0 = false;
        }
        rc1Var2.getAdapter().g0 = false;
        l1();
    }

    public final void U0(int i, k97 k97Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (k97Var != null && (chatAttachAlertPhotoLayout = this.p1) != null) {
            chatAttachAlertPhotoLayout.o0();
        }
        if (this.L2 == k97Var && this.K2 == i) {
            return;
        }
        this.L2 = k97Var;
        if (k97Var != null && k97Var.A2()) {
            i = this.L2.J3() ? 2 : this.L2.V2() ? 1 : 0;
        }
        this.K2 = i;
        if (this.L2 != null) {
            this.W2 = 1;
            this.X2 = false;
        } else {
            this.W2 = -1;
            this.X2 = true;
        }
        this.E2.f();
        m1(0);
    }

    public final void V() {
        ArrayList arrayList = this.n3;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            w32 w32Var = (w32) arrayList.get(size);
            if ((w32Var != this.H1 || this.N) && w32Var != this.I1) {
                arrayList.remove(size);
                w32Var.w();
                ViewParent parent = w32Var.getParent();
                k22 k22Var = this.d;
                if (parent == k22Var) {
                    k22Var.removeView(w32Var);
                }
            }
        }
    }

    public final void V0(float f) {
        int i;
        float translationY = this.d.getTranslationY() - this.E1;
        this.E1 = this.d.getHeight() * f;
        this.d.setTranslationY(translationY);
        u52 u52Var = this.C1;
        if (u52Var != null) {
            u52Var.setSendTransitionProgress(f);
        }
        if (this.h) {
            i = Math.round((1.0f - f) * this.n);
        } else {
            i = 0;
        }
        this.f.setAlpha(i);
        this.b.invalidate();
    }

    public final void W(boolean z) {
        this.F4 = true;
        dismiss();
    }

    public final void W0(boolean z, boolean z2) {
        k22 k22Var;
        in0 in0Var = this.h4;
        if (in0Var.f == z) {
            xa4 xa4Var = in0Var.h;
            if (xa4Var != null && xa4Var.h) {
                return;
            }
            if (in0Var.e == (z ? 1.0f : 0.0f)) {
                return;
            }
        }
        boolean z3 = z2 && (k22Var = this.d) != null && k22Var.isAttachedToWindow();
        this.i4 = !z3;
        try {
            in0Var.a(z, z3);
        } finally {
            this.i4 = false;
        }
    }

    public final void X() {
        wd wdVar = this.E4;
        if (wdVar != null) {
            this.E4 = null;
            wdVar.dismiss();
        }
        t82 t82Var = this.s1;
        if (t82Var != null) {
            wd wdVar2 = t82Var.x1;
            if (wdVar2 != null) {
                t82Var.x1 = null;
                wdVar2.dismiss();
            }
            j51 j51Var = t82Var.w1;
            if (j51Var != null && j51Var.isShowing()) {
                j51Var.X();
                j51Var.C0();
            }
        }
        t82 t82Var2 = this.t1;
        if (t82Var2 != null) {
            wd wdVar3 = t82Var2.x1;
            if (wdVar3 != null) {
                t82Var2.x1 = null;
                wdVar3.dismiss();
            }
            j51 j51Var2 = t82Var2.w1;
            if (j51Var2 != null && j51Var2.isShowing()) {
                j51Var2.X();
                j51Var2.C0();
            }
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0() && PhotoViewer.r0().b2 == this) {
            PhotoViewer.r0().B(false, true);
        }
        vy1 vy1Var = this.m1;
        if (vy1Var != null) {
            this.m1 = null;
            vy1Var.f(false);
        }
        qy0 qy0Var = this.n1;
        if (qy0Var != null) {
            this.n1 = null;
            if (qy0Var.isShowing()) {
                qy0Var.dismiss();
            }
        }
        this.F4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.p0(false);
        }
        y12 y12Var = this.N1;
        if (y12Var != null) {
            ul.v1(y12Var.getEditText());
        }
        b22 b22Var = this.Y1;
        if (b22Var != null) {
            ul.v1(b22Var.getEditText());
        }
        d0();
        if (this.C4 != null) {
            this.C4 = null;
            P0();
        } else {
            p1 p1Var = this.O;
            if (p1Var != null) {
                ul.r(p1Var);
                this.O = null;
            }
            this.P = false;
            c();
            if (!this.N) {
                this.N = true;
                DialogInterface.OnDismissListener onDismissListener = this.R;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(this);
                }
                p();
            }
            this.B4 = true;
            try {
                d();
            } finally {
                this.B4 = false;
            }
        }
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.v0(true);
        }
    }

    public final void X0(int i, boolean z) {
        if (this.L2 != null) {
            return;
        }
        this.W2 = i;
        this.X2 = z;
    }

    public final void Y(int i) {
        if (!this.N) {
            this.N = true;
            c();
            this.E = (byte) 2;
            AnimatorSet animatorSet = new AnimatorSet();
            this.y = animatorSet;
            k22 k22Var = this.d;
            byte b = 0;
            animatorSet.playTogether(ObjectAnimator.ofFloat(k22Var, (Property<k22, Float>) View.TRANSLATION_Y, ul.M(10.0f) + (k22Var != null ? k22Var.getMeasuredHeight() : 0)), ObjectAnimator.ofInt(this.f, lo.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(n63.g);
            this.y.addListener(new wy(this, b));
            yt7.e().k(yt7.l1, 512);
            this.y.start();
        }
        this.H1.y(i);
    }

    public final void Y0(String str) {
        this.Z1 = (byte) 1;
        this.G0 = true;
        this.b2 = false;
        this.Q2 = false;
        this.B2.setVisibility(8);
        this.v2.setText(str);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            b32 b32Var = chatAttachAlertPhotoLayout.d;
            chatAttachAlertPhotoLayout.v1 = (b32Var.Z1 == 0 || b32Var.G0) ? false : true;
        }
    }

    public final void Z(p22 p22Var) {
        u72 u72Var = this.w1;
        if (p22Var == u72Var) {
            u72Var.f0 = false;
            ViewPropertyAnimator viewPropertyAnimator = u72Var.d0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                u72Var.d0 = null;
            }
            u72Var.O.setAlpha(0.0f);
            u72Var.V = null;
            t72 t72Var = u72Var.M;
            ArrayList arrayList = t72Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((s72) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    r72 r72Var = (r72) arrayList2.get(i2);
                    zwa zwaVar = r72Var.s;
                    if (zwaVar != null) {
                        zwaVar.b(r72Var.O.z);
                        r72Var.s = null;
                    }
                }
            }
            arrayList.clear();
            t72Var.c.clear();
            t72Var.h = new ArrayList();
            t72Var.d = new HashMap();
            t72Var.requestLayout();
            u72Var.f0();
        }
        p22Var.setVisibility(8);
        if (p22Var != this.p1) {
            ViewParent parent = p22Var.getParent();
            k22 k22Var = this.d;
            if (parent == k22Var) {
                k22Var.removeView(p22Var);
            }
        }
        p22Var.B();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(boolean z) {
        boolean z2;
        byte b = 1;
        byte b2 = 0;
        if (z) {
            e eVar = this.k1;
            if ((eVar instanceof gw1) && !((gw1) eVar).z()) {
                z2 = true;
                if (this.A4 == z2) {
                    if (z2) {
                        qh7.s1(this.N2).Q1().b();
                    }
                    this.A4 = z2;
                    ImageView imageView = this.C0;
                    imageView.setVisibility(0);
                    ImageView imageView2 = this.E0;
                    imageView2.setVisibility(0);
                    ViewPropertyAnimator scaleY = imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f);
                    n63 n63Var = n63.h;
                    scaleY.setInterpolator(n63Var).setDuration(420L).withEndAction(new l12(this, z2, b2)).start();
                    imageView2.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(n63Var).setDuration(420L).withEndAction(new l12(this, z2, b)).start();
                    if (z2) {
                        rc rcVar = this.D0;
                        Objects.requireNonNull(rcVar);
                        imageView.postDelayed(new qc(rcVar, (byte) 1), 220L);
                        rc rcVar2 = this.F0;
                        Objects.requireNonNull(rcVar2);
                        imageView2.postDelayed(new qc(rcVar2, (byte) 1), 220L);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z2 = false;
        if (this.A4 == z2) {
        }
    }

    @Override // ly0
    public final void a() {
        this.H1.K();
        if (this.h2 != null) {
            n0();
        }
        ul.i2(fg6.M0(2131754917, "AccDescrAttachButton"));
        if (this.Q2 || this.P2) {
            return;
        }
        L();
    }

    public final void a0(int i) {
        this.b2 = true;
        this.B2.setVisibility(0);
        this.I0 = true;
        this.J0 = i;
        this.Z1 = (byte) 0;
        this.G0 = false;
        this.H0 = false;
        this.K0 = null;
        t7 t7Var = this.w2;
        if (t7Var != null) {
            this.v2.setTranslationY(0.0f);
            t7Var.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(long j, String str, boolean z, boolean z2) {
        boolean z3;
        TLRPC.ChatFull N0;
        TLRPC.Peer peer;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        LongSparseArray longSparseArray = this.G1;
        byte b = 0;
        if (longSparseArray.get(j) != null && Objects.equals(str, ((w32) longSparseArray.get(j)).getStartCommand())) {
            w32 w32Var = (w32) longSparseArray.get(j);
            if (w32Var.S) {
                w32Var.S = false;
            }
            z3 = true;
            if (longSparseArray.get(j) != null) {
                ((w32) longSparseArray.get(j)).U.setSwipeOffsetAnimationDisallowed(z3);
                e1((p22) longSparseArray.get(j), -j, z2);
                if (z) {
                    w32 w32Var2 = (w32) longSparseArray.get(j);
                    TLRPC.User X1 = qh7.s1(w32Var2.Q).X1(Long.valueOf(w32Var2.L));
                    ArrayList<TLRPC.TL_attachMenuBot> arrayList = yw6.d0(w32Var2.Q).b.bots;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            tL_attachMenuBot = null;
                            break;
                        }
                        TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
                        i++;
                        tL_attachMenuBot = tL_attachMenuBot2;
                        if (tL_attachMenuBot.bot_id == w32Var2.L) {
                            break;
                        }
                    }
                    if (tL_attachMenuBot != null) {
                        ul.f3(new kz1(w32Var2, tL_attachMenuBot.show_in_side_menu ? tL_attachMenuBot.show_in_attach_menu ? fg6.a0("BotAttachMenuShortcatAddedAttachAndSide", null, 2131753124, X1.first_name) : fg6.a0("BotAttachMenuShortcatAddedSide", null, 2131753123, X1.first_name) : fg6.a0("BotAttachMenuShortcatAddedAttach", null, 2131753125, X1.first_name), (byte) 11), 200L);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        e eVar = this.k1;
        if (eVar instanceof gw1) {
            w32 w32Var3 = new w32(this, this.a, getContext());
            w32 w32Var4 = (w32) longSparseArray.get(j);
            if (w32Var4 != null) {
                ArrayList arrayList2 = this.n3;
                if (!arrayList2.contains(w32Var4)) {
                    arrayList2.add(w32Var4);
                }
            }
            longSparseArray.put(j, w32Var3);
            ((w32) longSparseArray.get(j)).setDelegate(new a22(this, w32Var3, str, j));
            gw1 gw1Var = (gw1) eVar;
            k97 replyingMessageObject = gw1Var.a0.getReplyingMessageObject();
            w32 w32Var5 = (w32) longSparseArray.get(j);
            long a = gw1Var.a();
            int i2 = replyingMessageObject != null ? replyingMessageObject.k.id : 0;
            long j7 = gw1Var.j7();
            sx0 sx0Var = w32Var5.J;
            int i3 = this.N2;
            w32Var5.Q = i3;
            w32Var5.M = a;
            w32Var5.L = j;
            w32Var5.O = i2;
            w32Var5.P = j7;
            w32Var5.R = str;
            c8 c8Var = w32Var5.a0;
            if (c8Var != null) {
                yw6.d0(i3);
                c8Var.setVisibility(0);
            }
            z3 = true;
            sx0Var.setBotUser(qh7.s1(i3).X1(Long.valueOf(j)));
            sx0Var.p(i3, j);
            TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
            tL_messages_requestWebView.peer = qh7.s1(i3).j1(a);
            tL_messages_requestWebView.bot = qh7.s1(i3).o1(j);
            tL_messages_requestWebView.silent = false;
            tL_messages_requestWebView.platform = "android";
            if (a < 0 && (N0 = qh7.s1(i3).N0(-a)) != null && (peer = N0.default_send_as) != null) {
                tL_messages_requestWebView.send_as = qh7.s1(i3).m1(peer);
                tL_messages_requestWebView.flags |= TLObject.FLAG_13;
            }
            if (str != null) {
                tL_messages_requestWebView.start_param = str;
                tL_messages_requestWebView.flags |= 8;
            }
            if (i2 != 0) {
                vea.B(i3);
                TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                tL_inputReplyToMessage.reply_to_msg_id = i2;
                tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                if (j7 != 0) {
                    tL_inputReplyToMessage.monoforum_peer_id = qh7.s1(i3).j1(j7);
                    tL_messages_requestWebView.reply_to.flags |= 32;
                }
                tL_messages_requestWebView.flags |= 1;
            } else if (j7 != 0) {
                TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                tL_inputReplyToMonoForum.monoforum_peer_id = qh7.s1(i3).j1(j7);
                tL_messages_requestWebView.flags |= 1;
            }
            JSONObject u = ay0.u(w32Var5.c, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_messages_requestWebView.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_messages_requestWebView.flags |= 4;
            }
            ConnectionsManager.getInstance(i3).sendRequest(tL_messages_requestWebView, new o32(w32Var5, i3, b));
            yt7.f(i3).b(w32Var5, yt7.B1);
            if (longSparseArray.get(j) != null) {
            }
        }
        z3 = true;
        if (longSparseArray.get(j) != null) {
        }
    }

    @Override // ly0
    public final boolean b() {
        return true;
    }

    public final void b0(c cVar) {
        String M0 = fg6.M0(2131752080, null);
        iy0 iy0Var = this.v2;
        iy0Var.setText(M0);
        this.b2 = false;
        this.B2.setVisibility(8);
        this.Z1 = (byte) 1;
        this.G0 = true;
        this.H0 = true;
        this.o1 = false;
        this.K0 = cVar;
        t7 t7Var = this.w2;
        if (t7Var != null) {
            iy0Var.setTranslationY(-ul.M(8.0f));
            t7Var.setVisibility(0);
            t7Var.setClickable(true);
            t7Var.setAlpha(1.0f);
            t7Var.setScaleX(1.0f);
            t7Var.setScaleY(1.0f);
        }
    }

    public final void b1(e eVar) {
        if ((eVar instanceof gw1) && se2.V(((gw1) eVar).e)) {
            new h41(this.y2, this.a).f(qh7.s1(this.N2).n4.s1.f(), new kz1(this, eVar, (byte) 5)).j();
        }
    }

    @Override // cz
    public final void c() {
        d0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            jxa jxaVar = this.R3;
            if (jxaVar != null) {
                jxaVar.d();
            }
            AnimatorSet animatorSet2 = this.S3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.y = null;
            this.E = (byte) 0;
        }
    }

    public final void c0(w22 w22Var, boolean z) {
        boolean z2;
        boolean z3 = this.Z1 != 0 || this.c2 || this.G0 || this.O0;
        byte b = 3;
        byte b2 = 2;
        if (z) {
            w22Var.c = fg6.M0(2131753943, null);
            w22Var.d = new yr0(this, b2);
            w22Var.e = (byte) 3;
        } else if (this.x2 || z3) {
            iy0 iy0Var = this.v2;
            w22Var.c = iy0Var != null ? iy0Var.getText() : null;
            if (this.N0 && this.Z1 != 2 && this.x2 && !z3) {
                w22Var.d = new yr0(this, b);
                w22Var.e = (byte) 2;
            }
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        boolean z4 = (z || chatAttachAlertPhotoLayout == null) ? false : true;
        w22Var.g = ((z4 || z) && this.x2 && this.Z1 == 0 && !this.c2) || (z4 && !this.G0 && !this.c2 && (!(this.Z1 == 0 && this.x2) && (this.P2 || this.Q2)));
        if (z4 && this.x2 && this.o1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.u0()) {
                z2 = true;
                w22Var.h = z2;
                w22Var.i = (z4 || !this.H0 || this.w2 == null) ? false : true;
            }
        }
        z2 = false;
        w22Var.h = z2;
        w22Var.i = (z4 || !this.H0 || this.w2 == null) ? false : true;
    }

    public final boolean c1(boolean z, boolean z2) {
        y12 y12Var;
        float f;
        int i;
        p22 p22Var;
        this.t0.a(z, true);
        v12 v12Var = this.M1;
        if (z == (v12Var.getTag() != null)) {
            return false;
        }
        AnimatorSet animatorSet = this.V1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        v12Var.setTag(z ? 1 : null);
        y12 y12Var2 = this.N1;
        if (y12Var2.getEditText().isFocused()) {
            j(y12Var2.getEditText());
        }
        y12Var2.m(true);
        this.Y1.m(true);
        v52 v52Var = this.i2;
        v12 v12Var2 = this.B2;
        v12 v12Var3 = this.Q1;
        if (z) {
            if (!this.O0) {
                v12Var.setVisibility(0);
            }
            v12Var3.setVisibility(0);
        } else if (this.b2 && !v52Var.f) {
            v12Var2.setVisibility(0);
        }
        p22 p22Var2 = this.H1;
        boolean z3 = (p22Var2 == this.p1 || p22Var2 == this.w1) && this.h1;
        u12 u12Var = this.X1;
        x12 x12Var = this.L1;
        d22 d22Var = this.R1;
        if (z2) {
            this.V1 = new AnimatorSet();
            if (z3) {
                u12Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(v12Var, (Property<v12, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(x12Var, (Property<x12, Float>) property, (!z || z3) ? 0.0f : 1.0f));
            if (!z || z3) {
                y12Var = y12Var2;
            } else {
                x12Var.setVisibility(0);
                y12Var = y12Var2;
                arrayList.add(ObjectAnimator.ofFloat(x12Var, (Property<x12, Float>) View.TRANSLATION_Y, 0.0f));
            }
            arrayList.add(ObjectAnimator.ofFloat(u12Var, (Property<u12, Float>) property, (z && z3) ? 1.0f : 0.0f));
            Property property2 = View.SCALE_X;
            arrayList.add(ObjectAnimator.ofFloat(v12Var3, (Property<v12, Float>) property2, z ? 1.0f : 0.2f));
            Property property3 = View.SCALE_Y;
            arrayList.add(ObjectAnimator.ofFloat(v12Var3, (Property<v12, Float>) property3, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(v12Var3, (Property<v12, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(d22Var, (Property<d22, Float>) property2, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(d22Var, (Property<d22, Float>) property3, z ? 1.0f : 0.2f));
            if (v52Var.f) {
                arrayList.add(ObjectAnimator.ofFloat(v12Var, (Property<v12, Float>) View.TRANSLATION_Y, z ? 0.0f : ul.M(48.0f)));
            } else if (this.b2) {
                arrayList.add(ObjectAnimator.ofFloat(v12Var2, (Property<v12, Float>) View.TRANSLATION_Y, z ? ul.M(36.0f) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(v12Var2, (Property<v12, Float>) property, z ? 0.0f : 1.0f));
            }
            byte b = 3;
            if (z3) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new e12(this, b));
                arrayList.add(ofFloat);
            }
            this.V1.playTogether(arrayList);
            this.V1.setInterpolator(new DecelerateInterpolator());
            this.V1.setDuration(180L);
            this.V1.addListener(new y5(this, z, z3, b));
            this.V1.start();
            i = 0;
        } else {
            y12Var = y12Var2;
            v12Var.setAlpha(z ? 1.0f : 0.0f);
            x12Var.setAlpha((z && z3) ? 1.0f : 0.0f);
            if (!z || z3) {
                f = 0.0f;
                i = 0;
            } else {
                i = 0;
                x12Var.setVisibility(0);
                f = 0.0f;
                x12Var.setTranslationY(0.0f);
            }
            v12Var3.setScaleX(z ? 1.0f : 0.2f);
            v12Var3.setScaleY(z ? 1.0f : 0.2f);
            v12Var3.setAlpha(z ? 1.0f : f);
            u12Var.setVisibility((z && z3) ? i : 8);
            u12Var.setAlpha((z && z3) ? 1.0f : f);
            d22Var.setScaleX(z ? 1.0f : 0.2f);
            d22Var.setScaleY(z ? 1.0f : 0.2f);
            if (v52Var.f) {
                v12Var.setTranslationY(z ? f : ul.M(48.0f));
            } else if (this.b2 && ((p22Var = this.H1) == null || p22Var.X())) {
                v12Var2.setTranslationY(z ? ul.M(84.0f) : f);
            }
            if (!z) {
                v12Var.setVisibility(4);
                v12Var3.setVisibility(4);
            }
            if (z3) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.H1.getSelectedItemsCount());
        }
        d22Var.g(i, z2);
        d22Var.i(f0() + this.H1.getSelectedItemsCount(), this.L2 != null ? 0L : qh7.s1(this.N2).M1(k0()), true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) y12Var.getLayoutParams();
        int max = Math.max(ul.M(48.0f), d22Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            y12Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override // cz
    public void d() {
        v22 v22Var = this.d3;
        if (v22Var == null || this.B4) {
            this.C4 = null;
            P0();
        } else {
            p1 p1Var = new p1(this, (byte) 16);
            this.C4 = p1Var;
            v22Var.n(p1Var);
        }
    }

    public final void d0() {
        p22 p22Var;
        if (this.E == 1) {
            dz dzVar = this.f3;
            float f = dzVar.t;
            jxa jxaVar = this.R3;
            if (jxaVar != null) {
                this.R3 = null;
                jxaVar.d();
            }
            AnimatorSet animatorSet = this.S3;
            if (animatorSet != null) {
                this.S3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            h22 h22Var = this.Q3;
            h22Var.getClass();
            h22Var.b(this, valueOf.floatValue());
            this.E = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            to1 to1Var = this.T3;
            this.T3 = null;
            if (to1Var != null) {
                to1Var.run();
            }
            this.B2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.U3;
            if (valueAnimator != null) {
                this.U3 = null;
                valueAnimator.cancel();
            }
            if (f <= 0.0f || (p22Var = this.H1) == null) {
                dzVar.t = 0.0f;
                p22 p22Var2 = this.H1;
                if (p22Var2 != null) {
                    p22Var2.setTranslationY(0.0f);
                    return;
                }
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
            ofFloat.addUpdateListener(new zk(this, p22Var, (byte) 7));
            ofFloat.addListener(new v5(this, p22Var, (byte) 15));
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(n63.f);
            this.U3 = ofFloat;
            ofFloat.start();
        }
    }

    public final void d1(p22 p22Var) {
        long j = this.f2;
        p92 p92Var = this.U0;
        if (p22Var == p92Var) {
            j = p92Var.L;
        } else if (p22Var == this.p1) {
            j = 1;
        } else if (p22Var == this.r1) {
            j = 3;
        } else if (p22Var == this.v1) {
            j = 4;
        } else if (p22Var == this.q1) {
            j = 5;
        } else if (p22Var == this.u1) {
            j = 6;
        } else if (p22Var == this.s1) {
            j = 9;
        } else if (p22Var == this.x1) {
            j = 10;
        } else if (p22Var == this.y1) {
            j = 11;
        } else if (p22Var == this.t1) {
            j = 12;
        } else if (p22Var == this.z1) {
            j = 14;
        } else if (p22Var == this.A1) {
            j = 13;
        } else if (p22Var == this.B1) {
            j = 16;
        } else if (p22Var == this.C1) {
            j = 17;
        }
        e1(p22Var, j, true);
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != yt7.V0 && i != yt7.b5 && i != yt7.H1) {
            if (i == yt7.k5) {
                this.L0 = qh7.s1(uic.t0).H0();
            }
        } else {
            u22 u22Var = this.E2;
            if (u22Var != null) {
                u22Var.f();
            }
        }
    }

    @Override // cz, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        b22 b22Var;
        y12 y12Var;
        if (this.H1.x() || this.N) {
            return;
        }
        p22 p22Var = this.H1;
        u52 u52Var = this.C1;
        byte b = 0;
        boolean z = (p22Var != u52Var || u52Var == null || u52Var.W || u52Var.a1 == null) ? false : true;
        this.D1 = z;
        if (!z && (y12Var = this.N1) != null) {
            j(y12Var.getEditText());
        }
        if (!this.D1 && (b22Var = this.Y1) != null) {
            j(b22Var.getEditText());
        }
        e eVar = this.k1;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        boolean z2 = this.F4;
        byte b2 = 14;
        nvb nvbVar = this.a;
        if (z2 || eVar == null || this.H1.getSelectedItemsCount() <= 0 || this.G0) {
            int i = 0;
            while (true) {
                p22[] p22VarArr = this.F1;
                if (i >= p22VarArr.length) {
                    break;
                }
                p22 p22Var2 = p22VarArr[i];
                if (p22Var2 != null && this.H1 != p22Var2) {
                    p22Var2.x();
                }
                i++;
            }
            ul.q3(this, qo2.o(svb.w0(svb.a7, nvbVar), 0), true, new d12(this, b2));
            if (eVar != null) {
                ul.n3(this, eVar.isLightStatusBar());
            }
            this.i3 = false;
            super.dismiss();
            this.F4 = false;
            return;
        }
        if (this.D4) {
            return;
        }
        this.D4 = true;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, eVar.getParentActivity());
        String M0 = fg6.M0(2131751357, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131751358, null);
        alertDialog$Builder.j(fg6.M0(2131751364, null), new d12(this, b));
        byte b3 = 3;
        alertDialog$Builder.g(fg6.M0(2131752563, null), new d12(this, b3));
        wdVar.setOnCancelListener(new gt0(this, b3));
        wdVar.O = new o1(this, b2);
        this.E4 = wdVar;
        wdVar.show();
        TextView textView = (TextView) wdVar.f(-1);
        if (textView != null) {
            qwb.X(textView, svb.q7, nvbVar);
        }
    }

    public final void e0(EditTextBoldCursor editTextBoldCursor, boolean z, int i) {
        if (this.N) {
            return;
        }
        if (!editTextBoldCursor.isFocusable() || !editTextBoldCursor.isShown()) {
            if (i > 0) {
                ul.f3(new vt1((Object) this, (Object) editTextBoldCursor, z, i, (byte) 1), 50L);
                return;
            } else {
                this.A2 = false;
                return;
            }
        }
        v(true, false);
        editTextBoldCursor.requestFocus();
        if (z) {
            ul.e3(new kz1(this, editTextBoldCursor, (byte) 6));
        }
    }

    public final void e1(p22 p22Var, long j, boolean z) {
        h72 h72Var;
        h72 h72Var2;
        int i;
        if (this.z2 == null && this.I1 == null && this.V1 == null) {
            p22 p22Var2 = this.H1;
            if (p22Var2 == p22Var) {
                p22Var2.V();
                return;
            }
            t82 t82Var = this.t1;
            e eVar = this.k1;
            if (p22Var == t82Var && !uic.h(this.N2).p()) {
                new tr8(eVar, 39, false).show();
                return;
            }
            this.w0.a(j == 1, z);
            this.y0.h(Long.valueOf(j), z);
            this.H2 = false;
            this.F2 = false;
            this.J2 = 0.0f;
            this.I2.setVisibility(8);
            RadialProgressView radialProgressView = this.G2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            v12 v12Var = this.B2;
            v12Var.setAlpha(1.0f);
            v12Var.setTranslationY(this.J2);
            int i2 = 0;
            while (true) {
                LongSparseArray longSparseArray = this.G1;
                if (i2 >= longSparseArray.size()) {
                    break;
                }
                ((w32) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
                i2++;
            }
            this.f2 = j;
            w12 w12Var = this.C2;
            int childCount = w12Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = w12Var.getChildAt(i3);
                if (childAt instanceof r22) {
                    ((r22) childAt).b(true);
                } else if (childAt instanceof q22) {
                    ((q22) childAt).a(true);
                }
            }
            this.I1 = p22Var;
            ata ataVar = this.h2;
            if (ataVar != null) {
                ataVar.w(false);
            }
            v52 v52Var = this.i2;
            if (v52Var.d == 0.0f) {
                p1(this.I1);
            }
            boolean z2 = this.I1.r() != 0;
            if (v52Var.g != z2) {
                v52Var.g = z2;
                v52Var.a();
            }
            S();
            this.H1.C();
            p22 p22Var3 = this.I1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if (p22Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            this.I1.T(this.H1);
            this.I1.setVisibility(0);
            B(this.I1);
            K();
            if (p22Var.getParent() != null) {
                this.d.removeView(this.I1);
            }
            int indexOfChild = this.d.indexOfChild(this.H1);
            if (this.I1.getParent() != this.d) {
                O0(this.I1);
                k22 k22Var = this.d;
                p22 p22Var4 = this.I1;
                if (p22Var4 != this.u1) {
                    indexOfChild++;
                }
                k22Var.addView(p22Var4, indexOfChild, n0f.c(-1.0f, -1));
            }
            yr0 yr0Var = new yr0(this, (byte) 7);
            p22 p22Var5 = this.H1;
            boolean z3 = p22Var5 instanceof u72;
            h22 h22Var = this.j1;
            if (z3 || (this.I1 instanceof u72)) {
                int max = Math.max(this.I1.getWidth(), this.H1.getWidth());
                p22 p22Var6 = this.I1;
                if (p22Var6 instanceof u72) {
                    p22Var6.setTranslationX(max);
                    p22 p22Var7 = this.H1;
                    if ((p22Var7 instanceof ChatAttachAlertPhotoLayout) && (h72Var2 = ((ChatAttachAlertPhotoLayout) p22Var7).e0) != null) {
                        h72Var2.setVisibility(4);
                    }
                } else {
                    this.H1.setTranslationX(-max);
                    p22 p22Var8 = this.I1;
                    if (p22Var8 == chatAttachAlertPhotoLayout && (h72Var = ((ChatAttachAlertPhotoLayout) p22Var8).e0) != null) {
                        h72Var.setVisibility(0);
                    }
                }
                this.I1.setAlpha(1.0f);
                this.H1.setAlpha(1.0f);
                p22 p22Var9 = this.H1;
                if (z) {
                    h22Var.getClass();
                    h22Var.b(p22Var9, 0.0f);
                    this.d.getViewTreeObserver().addOnPreDrawListener(new zg1(this, p22Var, yr0Var, (byte) 1));
                } else {
                    p22Var9.D(1.0f);
                    this.I1.D(1.0f);
                    this.H1.u();
                    this.I1.u();
                    this.d.invalidate();
                    p22 p22Var10 = this.H1;
                    h22Var.getClass();
                    h22Var.b(p22Var10, 1.0f);
                    yr0Var.run();
                }
            } else if (z) {
                AnimatorSet animatorSet = this.p2;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.p2 = null;
                }
                this.S0 = false;
                if (v52Var.f) {
                    v52Var.f = false;
                    this.u0.a(false, true);
                    if (this.b2 && this.M1.getTag() == null) {
                        v12Var.setVisibility(0);
                    }
                    if (eVar != null) {
                        ul.n3(this, eVar.isLightStatusBar());
                    }
                }
                T();
                dz dzVar = this.f3;
                dzVar.p = Math.max(dzVar.k[0], 0.0f);
                dzVar.q = dzVar.u;
                dzVar.n = 0.0f;
                dzVar.o = 0.0f;
                dzVar.m = true;
                this.I1.setAlpha(0.0f);
                p22 p22Var11 = this.H1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.H1, h22Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(v52Var, v52.i, v52Var.d, 0.0f));
                animatorSet2.setDuration(180L);
                animatorSet2.setInterpolator(n63.f);
                animatorSet2.addListener(new g22(this, dzVar, yr0Var, p22Var11, (byte) 0));
                this.z2 = animatorSet2;
                p22 p22Var12 = this.H1;
                h22Var.getClass();
                h22Var.b(p22Var12, 0.0f);
                animatorSet2.start();
            } else {
                p22Var5.setAlpha(0.0f);
                yr0Var.run();
                u1();
                this.d.invalidate();
            }
            a aVar = this.g2;
            if (aVar != null) {
                boolean z4 = p22Var instanceof w32;
                w32 w32Var = z4 ? (w32) p22Var : null;
                if (w32Var == null || !w32Var.i0) {
                    i = 0;
                    if (this.l3) {
                        this.l3 = false;
                        this.b1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        v1();
                        B0();
                    }
                } else {
                    int customActionBarColorKey = w32Var.getCustomActionBarColorKey();
                    nvb nvbVar = this.a;
                    int w0 = customActionBarColorKey >= 0 ? svb.w0(customActionBarColorKey, nvbVar) : w32Var.getCustomActionBarBackground();
                    boolean z5 = w32Var.l0;
                    this.b1 = z5;
                    this.m3 = w0;
                    this.l3 = true;
                    vw0 vw0Var = new vw0();
                    vw0Var.c(vw0Var.a, z5 ? w0 : 0, nvbVar);
                    vw0Var.c(vw0Var.b, z5 ? w0 : 0, nvbVar);
                    aVar.updateColors();
                    vw0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (ataVar != null) {
                        int a = vw0Var.a(svb.G6);
                        ataVar.setTitleColor(a);
                        i = 0;
                        ataVar.d0(a, false);
                        ataVar.c0(vw0Var.a(svb.u8), false);
                        ataVar.h0();
                    } else {
                        i = 0;
                    }
                    N(w0);
                }
                aVar.setForcedMenuWidth((j == 1 || j == 6 || j == 17 || z4) ? ul.M(46.0f) : j == 4 ? ul.M(84.0f) : i);
            }
        }
    }

    public final int f0() {
        o97 o97Var;
        m97 m97Var;
        e eVar = this.k1;
        if (!(eVar instanceof gw1) || (o97Var = ((gw1) eVar).x5) == null || (m97Var = o97Var.b) == null) {
            return 0;
        }
        return m97Var.g.size();
    }

    public final void f1(boolean z, Boolean bool) {
        b32 b32Var;
        if (this.s1 == null) {
            b32Var = this;
            t82 t82Var = new t82(b32Var, getContext(), false, this.a, bool);
            b32Var.s1 = t82Var;
            b32Var.F1[1] = t82Var;
            t82Var.setDelegate(new d12(b32Var, (byte) 18));
        } else {
            b32Var = this;
        }
        b32Var.e1(b32Var.s1, 9L, z);
    }

    @Override // cz
    public final boolean g(Rect rect) {
        e eVar = this.k1;
        View fragmentView = eVar != null ? eVar.getFragmentView() : null;
        if (fragmentView == null || !fragmentView.isAttachedToWindow() || fragmentView.getWidth() <= 0) {
            return false;
        }
        int[] iArr = this.M3;
        fragmentView.getLocationOnScreen(iArr);
        View view = this.b;
        if (view.getWidth() <= 0) {
            view = fragmentView.getRootView();
        }
        int[] iArr2 = this.N3;
        view.getLocationOnScreen(iArr2);
        int i = iArr[0] - iArr2[0];
        rect.set(i, 0, fragmentView.getWidth() + i, view.getHeight());
        return true;
    }

    public final View[] g0() {
        v12 v12Var;
        v12 v12Var2;
        v12 v12Var3;
        ao aoVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.p3;
        if (viewArr != null || (v12Var = this.M1) == null || (v12Var2 = this.Q1) == null || (v12Var3 = this.B2) == null || (aoVar = this.I2) == null || (radialProgressView = this.G2) == null) {
            return viewArr;
        }
        View[] viewArr2 = {v12Var, v12Var2, v12Var3, aoVar, radialProgressView};
        this.p3 = viewArr2;
        return viewArr2;
    }

    public final void g1(int i) {
        x22 x22Var = this.o3;
        int i2 = x22Var.c - i;
        if (i2 > 0) {
            p22 p22Var = this.H1;
            RecyclerView keyboardList = p22Var != null ? p22Var.getKeyboardList() : null;
            if (keyboardList != null && keyboardList.isShown() && keyboardList.getLayoutManager() != null) {
                i2 = Math.min(i2, Math.max(0, keyboardList.canScrollVertically(1) ? (keyboardList.computeVerticalScrollRange() - keyboardList.computeVerticalScrollOffset()) - keyboardList.computeVerticalScrollExtent() : 0));
            }
            if (i2 > 0) {
                x22Var.c -= i2;
                this.d.requestLayout();
            }
        }
    }

    @Override // cz
    public final ArrayList h() {
        ArrayList<swb> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            p22[] p22VarArr = this.F1;
            if (i >= p22VarArr.length) {
                arrayList.add(new swb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.i5));
                return arrayList;
            }
            p22 p22Var = p22VarArr[i];
            if (p22Var != null && (themeDescriptions = p22Var.getThemeDescriptions()) != null) {
                arrayList.addAll(themeDescriptions);
            }
            i++;
        }
    }

    public final TLRPC.Chat h0() {
        e eVar = this.k1;
        return eVar instanceof gw1 ? ((gw1) eVar).e : qh7.s1(this.N2).M0(Long.valueOf(-this.a1));
    }

    public final void h1(boolean z) {
        this.v3 = false;
        p22 p22Var = this.u3;
        if (p22Var != null) {
            this.u3 = null;
            p22Var.G();
        }
        p22 p22Var2 = this.H1;
        if (p22Var2 == null) {
            return;
        }
        this.u3 = p22Var2;
        x22 x22Var = this.o3;
        int i = x22Var.a;
        int i2 = this.b0;
        if (i2 < 0) {
            i2 = this.T.g;
        }
        this.w3 = Math.max(i, Math.max(0, i2 - this.T.e));
        this.x3 = x22Var.a;
        this.y3 = z;
        if ((this.H1 instanceof w32) && !this.H2) {
            this.B2.setVisibility(z ? 8 : 0);
        }
        this.u3.H(z);
    }

    public final float i0() {
        return r3.getMeasuredHeight() - ((1.0f - this.M1.getAlpha()) * (r3.getMeasuredHeight() - ul.M(84.0f)));
    }

    public final void i1() {
        p22 p22Var;
        int i;
        if (this.N1 == null || this.Y1 == null || (p22Var = this.H1) == null) {
            return;
        }
        if (p22Var.getOwnEmojiPanelView() != null) {
            i = this.H1.p() ? this.H1.getOwnEmojiPadding() : 0;
        } else {
            tw3 j0 = j0();
            int emojiPadding = j0.e ? j0.getEmojiPadding() : 0;
            if (j0.N) {
                this.q3 = true;
            }
            i = emojiPadding;
        }
        uy uyVar = this.H;
        if (i <= 0) {
            if (uyVar.w == 0 || this.r3) {
                return;
            }
            this.r3 = true;
            uyVar.i(this.q3 && !this.G);
            return;
        }
        this.q3 = false;
        if (uyVar.w != i || uyVar.s == 1 || this.r3) {
            this.r3 = false;
            uyVar.g(i);
            t0(r0());
        }
    }

    public final tw3 j0() {
        p22 p22Var;
        return (this.h1 && ((p22Var = this.H1) == this.p1 || p22Var == this.w1)) ? this.Y1 : this.N1;
    }

    public final long k0() {
        e eVar = this.k1;
        return eVar instanceof gw1 ? ((gw1) eVar).a() : this.a1;
    }

    public final void k1(boolean z, boolean z2) {
        p22 p22Var;
        this.u0.a(z, z2);
        v52 v52Var = this.i2;
        if (z != v52Var.f) {
            v52Var.f = z;
            AnimatorSet animatorSet = this.p2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.p2 = null;
            }
            v12 v12Var = this.B2;
            if (!z && this.b2 && this.M1.getTag() == null) {
                v12Var.setVisibility(0);
            }
            e eVar = this.k1;
            if (eVar != null) {
                if (z) {
                    ul.n3(this, qo2.h(svb.w0(this.h3 ? svb.ih : svb.h5, this.a)) > 0.699999988079071d);
                } else {
                    ul.n3(this, eVar.isLightStatusBar());
                }
            }
            if (!z2) {
                if (z && this.b2 && ((p22Var = this.H1) == null || p22Var.X())) {
                    v12Var.setVisibility(4);
                }
                v52Var.b(z ? 1.0f : 0.0f);
                return;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.p2 = animatorSet2;
            animatorSet2.setDuration((long) (Math.abs((z ? 1.0f : 0.0f) - v52Var.d) * 180.0f));
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(v52Var, v52.i, z ? 1.0f : 0.0f));
            this.p2.playTogether(arrayList);
            this.p2.addListener(new a8((byte) 15, (Object) this, z));
            this.p2.setInterpolator(n63.g);
            this.p2.setDuration(220L);
            this.p2.start();
        }
    }

    public final int l0() {
        u12 u12Var;
        int N0 = N0() + ul.M(7.0f);
        return (!this.h1 || (u12Var = this.X1) == null || u12Var.getVisibility() != 0 || u12Var.getAlpha() <= 0.0f) ? N0 : ul.W1(u12Var.getAlpha(), N0, u12Var.getMeasuredHeight() + ul.M(11.0f) + ul.M(1.0f) + m0());
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.P1;
        y12 y12Var = this.N1;
        y12Var.getLocationOnScreen(iArr);
        if (this.G4 != null) {
            p22 p22Var = this.H1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if ((p22Var == chatAttachAlertPhotoLayout || p22Var == this.w1) && this.h1) {
                u12 u12Var = this.X1;
                alpha = (u12Var.getAlpha() * u12Var.getMeasuredHeight()) + (u12Var.getY() - this.G4.getTop());
            } else {
                alpha = (-y12Var.getHeight()) - this.o3.a;
            }
            if (Math.abs(this.G4.getTranslationY() - alpha) > 0.5f) {
                this.G4.setTranslationY(alpha);
                this.G4.invalidate();
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.k0();
                }
            }
        }
        R();
    }

    public final int m0() {
        return (ul.M(6.0f) + (ul.M(23.0f) + ((N0() / 2) - ul.M(1.0f)))) - ul.M(11.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        if (r6.c2 == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        if (r6.x2 == false) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1(int i) {
        if (this.z2 == null) {
            int selectedItemsCount = this.H1.getSelectedItemsCount();
            d22 d22Var = this.R1;
            if (selectedItemsCount == 0) {
                d22Var.g(0, i != 0);
                c1(false, i != 0);
            } else {
                if (c1(true, i != 0) || i == 0) {
                    d22Var.g(selectedItemsCount, i != 0);
                    d22Var.a();
                } else {
                    d22Var.g(selectedItemsCount, true);
                    d22Var.a();
                }
            }
            this.H1.P(selectedItemsCount);
            P(i != 0);
            if (this.H1 == this.p1 && ((this.k1 instanceof gw1) || this.Z1 != 0 || this.c2)) {
                if (selectedItemsCount == 0) {
                    if (!this.x2) {
                        if (this.Z1 == 0) {
                        }
                    }
                    this.x2 = (selectedItemsCount == 0 && this.Z1 == 0 && !this.c2) ? false : true;
                }
            }
            E(true);
            r1(i != 0);
            k97 k97Var = this.L2;
            long M1 = (k97Var == null || k97Var.q5()) ? qh7.s1(this.N2).M1(k0()) : 0L;
            p22 p22Var = this.H1;
            d22Var.i(f0() + (p22Var != null ? p22Var.getSelectedItemsCount() : 0), M1, true);
            y12 y12Var = this.N1;
            if (y12Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) y12Var.getLayoutParams();
                int max = Math.max(ul.M(48.0f), d22Var.l());
                if (marginLayoutParams.rightMargin != max) {
                    marginLayoutParams.rightMargin = max;
                    y12Var.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public final jta n0() {
        if (this.d == null) {
            return null;
        }
        if (this.k2 == null) {
            jta jtaVar = new jta(getContext());
            this.k2 = jtaVar;
            this.d.addView(jtaVar, n0f.c(-1.0f, -1));
        }
        return this.k2;
    }

    public final void n1(float f) {
        int i = 0;
        while (i < 2) {
            tw3 tw3Var = i == 0 ? this.N1 : this.Y1;
            w44 emojiView = tw3Var != null ? tw3Var.getEmojiView() : null;
            if (emojiView != null && emojiView.getVisibility() == 0) {
                float top = f <= ((float) this.T.e) ? r2 - emojiView.getTop() : Math.max(0.0f, (this.d.getHeight() - f) - emojiView.getTop());
                if (emojiView.getTranslationY() != top) {
                    emojiView.setTranslationY(top);
                    this.d.invalidate();
                }
            }
            i++;
        }
    }

    public final int o0(p22 p22Var) {
        int q0 = (q0() + p22Var.getButtonsHideOffset()) - ul.M(13.0f);
        return p22Var == this.p1 ? Math.min(q0, l0()) : q0;
    }

    public final void o1() {
        z25 z25Var = this.d1;
        if (z25Var != null) {
            z25Var.updateColors();
            z25Var.invalidateSelf();
        }
        z25 z25Var2 = this.c1;
        if (z25Var2 != null) {
            z25Var2.updateColors();
            z25Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g1;
            if (i >= arrayList.size()) {
                return;
            }
            ((z25) arrayList.get(i)).updateColors();
            ((z25) arrayList.get(i)).invalidateSelf();
            i++;
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        ata ataVar;
        if (this.T0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
                return;
            }
            return;
        }
        if (this.j2 && (ataVar = this.h2) != null && ataVar.R()) {
            return;
        }
        a aVar = this.g2;
        if (aVar.o0) {
            aVar.s(true);
            return;
        }
        if (this.H1.s()) {
            return;
        }
        if (j0() == null || !j0().e) {
            super.onBackPressed();
        } else {
            j0().m(true);
        }
    }

    @Override // cz, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.k1;
        if (eVar != null) {
            ul.n3(this, eVar.isLightStatusBar());
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.H1.Q(i)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).A0.add(this.T0);
        }
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).A0.remove(this.T0);
        }
    }

    public final int p0() {
        boolean z = this.h3;
        nvb nvbVar = this.a;
        if (z) {
            return svb.w0(svb.ih, nvbVar);
        }
        boolean b = nvbVar != null ? nvbVar.b() : svb.I.o();
        Iterator it = this.y0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            mb6 mb6Var = (mb6) it.next();
            long longValue = ((Long) mb6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += mb6Var.c();
            }
        }
        return qo2.f(t1f.a(f, 0.0f, 1.0f), svb.w0(svb.h5, nvbVar), svb.w0(b ? svb.a7 : svb.i5, nvbVar));
    }

    public final void p1(p22 p22Var) {
        ata ataVar;
        boolean z = p22Var == null || p22Var.a0();
        v52 v52Var = this.i2;
        if (v52Var != null && v52Var.h != z) {
            v52Var.h = z;
            v52Var.a();
        }
        if (this.j2 != z) {
            this.j2 = z;
            if (!z && (ataVar = this.h2) != null) {
                ataVar.w(false);
            }
            this.g2.invalidate();
        }
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 0) {
            R();
            return;
        }
        if (i == 3) {
            Q();
            return;
        }
        if (i == 4) {
            Q();
            return;
        }
        if (i == 5) {
            Q();
            d22 d22Var = this.R1;
            if (d22Var != null) {
                d22Var.setEphemeralFactor(f);
                d22Var.setSameWidthFactor(f);
                return;
            }
            return;
        }
        if (i == 6) {
            this.g4 = f;
            v52 v52Var = this.i2;
            if (v52Var != null && v52Var.e != f) {
                v52Var.e = f;
                v52Var.a();
            }
            k22 k22Var = this.d;
            if (k22Var != null) {
                k22Var.invalidate();
            }
        }
    }

    public final int q0() {
        u12 u12Var = this.X1;
        return r0 + (u12Var != null ? (int) (u12Var.getAlpha() * u12Var.getMeasuredHeight()) : 0);
    }

    public final void q1(p22 p22Var, int i) {
        int currentItemTop;
        p22 p22Var2;
        if (p22Var == null || (currentItemTop = p22Var.getCurrentItemTop()) == Integer.MAX_VALUE) {
            return;
        }
        boolean z = false;
        if (p22Var == this.H1) {
            this.Y3 = currentItemTop;
            RecyclerView recyclerView = this.E3;
            if (recyclerView != null && (currentItemTop <= this.G3 || (this.D3 && recyclerView.getScrollState() == 0))) {
                this.E3 = null;
                this.D3 = false;
            }
            t1();
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p22Var.getLayoutParams();
        int A = f10.A(11.0f, layoutParams == null ? 0 : layoutParams.topMargin, currentItemTop);
        p22 p22Var3 = this.H1;
        char c = p22Var3 == p22Var ? (char) 0 : (char) 1;
        if ((p22Var3 instanceof u72) || (this.I1 instanceof u72)) {
            Object obj = this.z2;
            if ((obj instanceof jxa) && ((jxa) obj).f) {
                z = true;
            }
        }
        int[] iArr = this.f3.b;
        if (iArr[c] != A || z) {
            iArr[c] = A;
            this.d.invalidate();
        }
        if (i == 0 || p22Var != (p22Var2 = this.H1)) {
            return;
        }
        RecyclerView keyboardList = p22Var2 != null ? p22Var2.getKeyboardList() : null;
        if (keyboardList == null || keyboardList.getScrollState() == 0 || k() || this.o3.c <= r0()) {
            return;
        }
        g1(r0());
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b4  */
    @Override // cz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r() {
        float c;
        k22 k22Var;
        float a;
        int i;
        int i2;
        if (this.d == null || g0() == null || this.H1 == null) {
            return;
        }
        uy uyVar = this.H;
        xa4 xa4Var = uyVar.a;
        ykc ykcVar = uyVar.d;
        float f = (xa4Var.h && uyVar.s != 1 && this.T.g == 0) ? ykcVar.d.a : uyVar.w;
        boolean z = this.W;
        int i3 = this.b0;
        if (z) {
            if (i3 < 0) {
                i3 = this.T.g;
            }
            float max = Math.max(i3, f);
            float f2 = this.X;
            c = ((max - f2) * this.Y) + f2;
        } else if (i3 >= 0) {
            c = Math.max(i3, f);
        } else if (Build.VERSION.SDK_INT < 30) {
            c = ykcVar.d.a;
        } else {
            if (uyVar.E != null && uyVar.H > 0) {
                float f3 = this.T.g;
                float f4 = uyVar.G;
                if (f3 < f4) {
                    c = Math.max(f4, Math.min(uyVar.w, ykcVar.d.a));
                }
            }
            c = uyVar.c();
        }
        this.a0 = c;
        int max2 = Math.max(0, Math.round(c) - this.T.e);
        F(max2);
        n1(c);
        l1();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null && this.H1 == chatAttachAlertPhotoLayout) {
            chatAttachAlertPhotoLayout.k0();
        }
        int max3 = Math.max(0, r0() - this.T.e);
        x22 x22Var = this.o3;
        boolean z2 = x22Var.e == 0 && max3 > 0;
        x22Var.e = max3;
        p22 p22Var = this.H1;
        RecyclerView keyboardList = (max3 <= 0 || !I(p22Var)) ? null : p22Var.getKeyboardList();
        RecyclerView recyclerView = this.J3;
        if (recyclerView != keyboardList) {
            y yVar = this.K3;
            if (recyclerView != null) {
                recyclerView.u0(yVar);
            }
            this.J3 = keyboardList;
            if (keyboardList != null) {
                keyboardList.j(yVar);
            }
        }
        if (z2 && this.E3 == null && !this.S0 && this.I1 == null && this.z2 == null && I(p22Var)) {
            int currentItemTop = p22Var.getCurrentItemTop();
            int o0 = o0(p22Var);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                RecyclerView keyboardList2 = p22Var.getKeyboardList();
                keyboardList2.G0();
                this.E3 = keyboardList2;
                this.F3 = currentItemTop;
                this.G3 = o0;
                this.H3 = Math.max(1, max3 - max2);
                this.I3 = max2;
                this.D3 = false;
                t1();
                if (!k() && !uyVar.a.h && Math.abs(this.a0 - r0()) < 1.0f) {
                    int i4 = this.G3;
                    if (currentItemTop <= i4) {
                        this.E3 = null;
                    } else {
                        this.D3 = true;
                        keyboardList2.B0(currentItemTop - i4, yt7.Y3, n63.h);
                    }
                    if (this.u3 != null) {
                        if (!this.y3 || (i = this.w3) <= (i2 = this.x3)) {
                            int i5 = this.w3;
                            a = i5 > 0 ? t1f.a(max2 / i5, 0.0f, 1.0f) : x0() ? 1.0f : 0.0f;
                        } else {
                            a = t1f.a((max2 - i2) / (i - i2), 0.0f, 1.0f);
                        }
                        p22 p22Var2 = this.u3;
                        int i6 = this.b0;
                        if (i6 < 0) {
                            i6 = this.T.g;
                        }
                        p22Var2.F(a, Math.max(0, i6 - this.T.e) - x22Var.a);
                    }
                    int r0 = r0();
                    t0(r0);
                    if (this.v3 && (k22Var = this.d) != null && !k22Var.isLayoutRequested()) {
                        this.d.requestLayout();
                    }
                    if (!k() || Math.abs(c - r0) >= 1.0f) {
                    }
                    t0(r0);
                    if (uyVar.w == 0) {
                        boolean z3 = this.r3;
                        tw3 tw3Var = this.Y1;
                        tw3 tw3Var2 = this.N1;
                        if (z3) {
                            if (tw3Var2 != null) {
                                tw3Var2.e();
                            }
                            if (tw3Var != null) {
                                tw3Var.e();
                            }
                        }
                        int i7 = 0;
                        while (i7 < 2) {
                            tw3 tw3Var3 = i7 == 0 ? tw3Var2 : tw3Var;
                            if (tw3Var3 != null && tw3Var3.getEmojiView() != null && tw3Var3.getEmojiView().getVisibility() != 8 && !tw3Var3.e && !tw3Var3.N) {
                                tw3Var3.k();
                                tw3Var3.getEmojiView().setTranslationY(0.0f);
                            }
                            i7++;
                        }
                    }
                    g1(r0);
                    if (this.G) {
                        int i8 = x22Var.d;
                        int i9 = this.T.g;
                        if (i8 != i9) {
                            x22Var.d = i9;
                            this.d.requestLayout();
                            if ((this.H1 instanceof w32) && !this.H2) {
                                int i10 = 0;
                                while (true) {
                                    LongSparseArray longSparseArray = this.G1;
                                    if (i10 >= longSparseArray.size()) {
                                        break;
                                    }
                                    ((w32) longSparseArray.valueAt(i10)).setMeasureOffsetY(ul.M(84.0f));
                                    i10++;
                                }
                            }
                            p22 p22Var3 = this.H1;
                            if (p22Var3 != null) {
                                View findFocus = p22Var3.findFocus();
                                if (findFocus instanceof EditText) {
                                    findFocus.requestRectangleOnScreen(new Rect(0, 0, findFocus.getWidth(), findFocus.getHeight()), false);
                                }
                            }
                        }
                    }
                    p22 p22Var4 = this.u3;
                    if (p22Var4 != null) {
                        this.u3 = null;
                        p22Var4.G();
                        this.d.requestLayout();
                        return;
                    }
                    return;
                }
            }
        }
        RecyclerView recyclerView2 = this.E3;
        if (recyclerView2 != null && !this.D3) {
            if (p22Var != null && p22Var.getKeyboardList() == recyclerView2 && this.I1 == null && recyclerView2.H) {
                int currentItemTop2 = p22Var.getCurrentItemTop();
                if (currentItemTop2 != Integer.MAX_VALUE) {
                    if (max3 == 0) {
                        int i11 = this.G3;
                        if (currentItemTop2 <= i11) {
                            this.E3 = null;
                        } else {
                            this.D3 = true;
                            recyclerView2.B0(currentItemTop2 - i11, yt7.Y3, n63.h);
                        }
                    } else {
                        float a2 = t1f.a((max2 - this.I3) / this.H3, 0.0f, 1.0f);
                        int round = Math.round(ul.W1(a2, this.F3, this.G3));
                        if (currentItemTop2 > round) {
                            recyclerView2.scrollBy(0, currentItemTop2 - round);
                        }
                        if (a2 >= 1.0f) {
                            this.E3 = null;
                        }
                    }
                }
            } else {
                this.E3 = null;
            }
        }
        if (this.u3 != null) {
        }
        int r02 = r0();
        t0(r02);
        if (this.v3) {
            this.d.requestLayout();
        }
        if (k()) {
        }
    }

    public final int r0() {
        int i = this.b0;
        if (i < 0) {
            i = this.T.g;
        }
        return Math.max(i, this.H.w);
    }

    public final void r1(boolean z) {
        gm7 gm7Var;
        if (this.p1 == null || (gm7Var = this.r2) == null) {
            return;
        }
        boolean z2 = !ChatAttachAlertPhotoLayout.h0();
        gm7Var.e = z2;
        if (!z) {
            gm7Var.f.a(z2);
        }
        gm7Var.invalidateSelf();
        E(true);
    }

    public final float s0(dz dzVar) {
        float N0 = N0() - ((r0 - ul.M(46.0f)) / 2.0f);
        return Math.max(N0, (dzVar.u - this.X1.getTop()) + ul.T1(ul.W1(this.g4, ul.M(13.0f), m0()) + ul.M(9.0f), N0 - ul.M(1.0f), this.g4));
    }

    public final void s1(boolean z) {
        p22 p22Var = this.p1;
        if (!z) {
            d1(p22Var);
            return;
        }
        if (this.N0) {
            if (this.w1 == null) {
                Context context = getContext();
                nvb nvbVar = this.z0;
                if (nvbVar == null) {
                    nvbVar = this.a;
                }
                u72 u72Var = new u72(this, nvbVar, context);
                u72Var.P = 0.0f;
                u72Var.Q = 0.0f;
                u72Var.R = 0.0f;
                u72Var.S = 0.0f;
                u72Var.T = 0.0f;
                u72Var.U = 0.0f;
                u72Var.V = null;
                u72Var.W = false;
                u72Var.b0 = 0.0f;
                u72Var.f0 = false;
                u72Var.h0 = TLObject.FLAG_31;
                u72Var.i0 = false;
                b32 b32Var = u72Var.d;
                u72Var.j0 = !b32Var.o();
                u72Var.J = nvbVar;
                u72Var.n = true;
                u72Var.setWillNotDraw(false);
                TextView textView = new TextView(context);
                u72Var.O = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = svb.j5;
                nvb nvbVar2 = u72Var.c;
                qwb.X(textView, i, nvbVar2);
                textView.setText(fg6.M0(2131753943, null));
                textView.setTypeface(ul.o());
                textView.setCompoundDrawablePadding(ul.M(4.0f));
                textView.setPadding(0, 0, ul.M(10.0f), 0);
                textView.setAlpha(0.0f);
                xu xuVar = new xu(u72Var, context, nvbVar2, (byte) 10);
                u72Var.K = xuVar;
                xuVar.setAdapter(new bs(u72Var, (byte) 3));
                l96 l96Var = new l96(1, false);
                u72Var.L = l96Var;
                xuVar.setLayoutManager(l96Var);
                xuVar.setClipChildren(false);
                xuVar.setClipToPadding(false);
                xuVar.setOverScrollMode(2);
                xuVar.setVerticalScrollBarEnabled(false);
                t72 t72Var = new t72(u72Var, context);
                u72Var.M = t72Var;
                t72Var.setClipToPadding(true);
                t72Var.setClipChildren(true);
                u72Var.addView(xuVar, n0f.c(-1.0f, -1));
                u72Var.setBlur3Capture(xuVar);
                u72Var.e0 = b32Var.p1;
                t72Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = u72Var.e0;
                t72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                t72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                t72Var.c();
                UndoView undoView = new UndoView(context, null, false, b32Var.z0);
                u72Var.N = undoView;
                undoView.setEnterOffsetMargin(ul.M(32.0f));
                u72Var.addView(undoView, n0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                u72Var.c0 = context.getResources().getDrawable(R.drawable.play_mini_video);
                this.w1 = u72Var;
                u72Var.bringToFront();
            }
            p22 p22Var2 = this.H1;
            u72 u72Var2 = this.w1;
            if (p22Var2 != u72Var2) {
                p22Var = u72Var2;
            }
            d1(p22Var);
        }
    }

    @Override // cz, android.app.Dialog
    public final void show() {
        super.show();
        this.M2 = false;
        E(true);
        G();
        if (this.l3) {
            this.l3 = false;
            this.b1 = false;
            a aVar = this.g2;
            aVar.updateColors();
            aVar.invalidate();
            v1();
            B0();
        }
    }

    public final void t0(int i) {
        x22 x22Var = this.o3;
        if (i > x22Var.c) {
            x22Var.c = i;
            k22 k22Var = this.d;
            if (k22Var != null) {
                k22Var.requestLayout();
            }
        }
    }

    public final void t1() {
        boolean z;
        p22 p22Var = this.H1;
        if (p22Var == null || this.i2 == null || this.Y3 == Integer.MAX_VALUE || this.f3.m) {
            return;
        }
        p22 p22Var2 = this.I1;
        if (p22Var2 == null || !((p22Var instanceof u72) || (p22Var2 instanceof u72))) {
            this.Z3 = q0();
            if (this.E3 == null) {
                if (to9.f(13.0f, q0(), this.Y3) > this.H1.getButtonsHideOffset()) {
                    z = false;
                    this.S0 = z;
                    k1(z, true);
                }
            }
            z = true;
            this.S0 = z;
            k1(z, true);
        }
    }

    public final void u0() {
        tw3 j0;
        this.L3 = true;
        K();
        k22 k22Var = this.d;
        View findFocus = k22Var != null ? k22Var.findFocus() : null;
        if (findFocus != null && this.G) {
            j(findFocus);
        }
        p22 p22Var = this.H1;
        if ((p22Var == null || !p22Var.m()) && (j0 = j0()) != null && j0.e) {
            j0.m(true);
        }
    }

    public final void u1() {
        u12 u12Var = this.X1;
        if (u12Var == null) {
            return;
        }
        u12Var.setTranslationY(s0(this.f3));
        if (this.h1) {
            l1();
        }
        R();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0233 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0() {
        TLRPC.User user;
        TLRPC.Chat chat;
        boolean z;
        b32 b32Var;
        j54 j54Var;
        h72 h72Var;
        pw4 pw4Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        p22 p22Var;
        p22 p22Var2;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2;
        boolean isShowing = isShowing();
        v52 v52Var = this.i2;
        v12 v12Var = this.B2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = this.p1;
        if (!isShowing) {
            Object obj = this.z2;
            if (obj != null) {
                this.z2 = null;
                if (obj instanceof Animator) {
                    ((Animator) obj).cancel();
                } else if (obj instanceof jxa) {
                    ((jxa) obj).d();
                }
            }
            AnimatorSet animatorSet = this.p2;
            if (animatorSet != null) {
                this.p2 = null;
                animatorSet.cancel();
            }
            this.i4 = true;
            try {
                this.h4.a(false, false);
                this.i4 = false;
                ValueAnimator valueAnimator = this.A3;
                if (valueAnimator != null) {
                    this.A3 = null;
                    valueAnimator.cancel();
                }
                K();
                jxa jxaVar = this.R3;
                if (jxaVar != null) {
                    this.R3 = null;
                    jxaVar.d();
                }
                AnimatorSet animatorSet2 = this.S3;
                if (animatorSet2 != null) {
                    this.S3 = null;
                    animatorSet2.cancel();
                }
                p22 p22Var3 = this.I1;
                if (p22Var3 != null) {
                    this.I1 = null;
                    p22 p22Var4 = this.H1;
                    if (p22Var3 == chatAttachAlertPhotoLayout3) {
                        if (p22Var4 != null && p22Var4 != chatAttachAlertPhotoLayout3) {
                            Z(p22Var4);
                        }
                        this.H1 = chatAttachAlertPhotoLayout3;
                        this.s4 = true;
                    } else if (p22Var3 != p22Var4) {
                        Z(p22Var3);
                        if (this.H1 == chatAttachAlertPhotoLayout3) {
                            this.s4 = true;
                        }
                    }
                }
                p22 p22Var5 = this.H1;
                u72 u72Var = this.w1;
                if (p22Var5 == u72Var && u72Var != null) {
                    Z(u72Var);
                    this.H1 = chatAttachAlertPhotoLayout3;
                    this.s4 = true;
                }
                this.i1 = 0.0f;
                p22[] p22VarArr = {chatAttachAlertPhotoLayout3, this.w1};
                for (int i = 0; i < 2; i++) {
                    p22 p22Var6 = p22VarArr[i];
                    if (p22Var6 != null) {
                        p22Var6.setTranslationX(0.0f);
                        p22Var6.setTranslationY(0.0f);
                        p22Var6.setAlpha(1.0f);
                    }
                }
                S();
                ata ataVar = this.h2;
                if (ataVar != null) {
                    ataVar.w(false);
                }
                if (v52Var != null) {
                    v52Var.f = false;
                    v52Var.b(0.0f);
                    if (v52Var.e != 0.0f) {
                        v52Var.e = 0.0f;
                        v52Var.a();
                    }
                }
                this.u0.a(false, false);
                this.g4 = 0.0f;
                p22 p22Var7 = this.j4;
                this.j4 = null;
                if (p22Var7 != null) {
                    p22Var7.A(false);
                }
                this.k4 = null;
                this.l4 = null;
                this.m4 = (byte) 0;
                this.n4 = 0;
                if (this.b2 && v12Var != null) {
                    v12Var.setVisibility(0);
                }
                this.S0 = false;
                this.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                this.Z3 = TLObject.FLAG_31;
                dz dzVar = this.f3;
                dzVar.m = false;
                dzVar.r = false;
                dzVar.n = 0.0f;
                dzVar.o = 0.0f;
                dzVar.s = 0.0f;
                dzVar.t = 0.0f;
                int[] iArr = dzVar.b;
                iArr[0] = 0;
                iArr[1] = 0;
                this.D4 = false;
                this.F4 = false;
                this.i3 = false;
                if (this.H1 == chatAttachAlertPhotoLayout3 && !this.s4) {
                    E(false);
                }
                Q0();
            } catch (Throwable th) {
                this.i4 = false;
                throw th;
            }
        }
        this.W1 = 0L;
        this.R1.setEffect(0L);
        this.H2 = false;
        this.F2 = false;
        this.J2 = 0.0f;
        this.I2.setVisibility(8);
        RadialProgressView radialProgressView = this.G2;
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        v12Var.setAlpha(1.0f);
        v12Var.setTranslationY(0.0f);
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.G1;
            if (i2 >= longSparseArray.size()) {
                break;
            }
            ((w32) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
            i2++;
        }
        byte b = this.Z1;
        e eVar = this.k1;
        if (b != 2) {
            if (eVar instanceof gw1) {
                gw1 gw1Var = (gw1) eVar;
                chat = gw1Var.e;
                user = gw1Var.i();
            } else {
                long j = this.a1;
                int i3 = this.N2;
                if (j >= 0) {
                    user = qh7.s1(i3).X1(Long.valueOf(this.a1));
                    chat = null;
                } else if (j < 0) {
                    chat = qh7.s1(i3).M0(Long.valueOf(-this.a1));
                    user = null;
                }
            }
            z = eVar instanceof gw1;
            if ((z && this.Z1 != 2) || chat != null || user != null) {
                if (chat != null) {
                    this.P2 = se2.p(chat);
                    this.Q2 = se2.u(chat);
                    this.R2 = se2.o(chat);
                    this.S2 = se2.r(chat);
                    this.T2 = !se2.V(chat) && se2.r(chat);
                    this.U2 = se2.q(chat);
                    this.O2 = se2.l(chat);
                } else {
                    this.S2 = ijc.v(user) || ijc.D(user);
                    this.T2 = !z || ((gw1) eVar).h == null;
                }
            }
            if (this.H0) {
                this.P2 = true;
                this.Q2 = true;
            }
            if (this.V2) {
                this.S2 = false;
                this.T2 = false;
            }
            y12 y12Var = this.N1;
            if (z || this.Z1 == 2) {
                y12Var.setVisibility(this.X0 ? 0 : 4);
            }
            boolean z3 = this.Q2;
            boolean z4 = this.P2;
            boolean z5 = this.O2;
            b32Var = chatAttachAlertPhotoLayout3.d;
            j54Var = chatAttachAlertPhotoLayout3.T;
            boolean z6 = !z3 || z4;
            chatAttachAlertPhotoLayout3.H0 = z6;
            chatAttachAlertPhotoLayout3.I0 = z3;
            chatAttachAlertPhotoLayout3.J0 = z4;
            chatAttachAlertPhotoLayout3.L0 = z5;
            h72Var = chatAttachAlertPhotoLayout3.e0;
            if (h72Var != null) {
                h72Var.setAlpha(z6 ? 1.0f : 0.2f);
                chatAttachAlertPhotoLayout3.e0.setEnabled(chatAttachAlertPhotoLayout3.H0);
            }
            chatAttachAlertPhotoLayout3.i1 = xx4.a().d;
            chatAttachAlertPhotoLayout3.j1 = null;
            ul.r(chatAttachAlertPhotoLayout3.k1);
            if (!((b32Var.k1 instanceof gw1) && b32Var.h0() == null) && b32Var.Z1 == 0) {
                tx4 tx4Var = chatAttachAlertPhotoLayout3.i1;
                chatAttachAlertPhotoLayout3.g1 = tx4Var != null ? tx4Var.e : null;
                if (chatAttachAlertPhotoLayout3.H0) {
                    j54Var.setText(fg6.M0(2131747859, null));
                    j54Var.a(0, 0, 0);
                } else {
                    TLRPC.Chat h0 = b32Var.h0();
                    j54Var.a(R.raw.media_forbidden, yt7.f2, yt7.f2);
                    if (se2.P(7, h0)) {
                        j54Var.setText(fg6.M0(2131749307, null));
                    } else if (ul.D1(h0.banned_rights)) {
                        j54Var.setText(fg6.a0("AttachMediaRestrictedForever", null, 2131753940, new Object[0]));
                    } else {
                        j54Var.setText(fg6.a0("AttachMediaRestricted", null, 2131753941, fg6.v(h0.banned_rights.until_date)));
                    }
                }
            } else {
                tx4 tx4Var2 = chatAttachAlertPhotoLayout3.i1;
                chatAttachAlertPhotoLayout3.g1 = tx4Var2 == null ? null : chatAttachAlertPhotoLayout3.J0() ? tx4Var2.e : tx4Var2.f;
            }
            chatAttachAlertPhotoLayout3.b1 = chatAttachAlertPhotoLayout3.w0();
            chatAttachAlertPhotoLayout3.o0();
            if (!PhotoViewer.r0().V0()) {
                ChatAttachAlertPhotoLayout.O1.a.clear();
            }
            chatAttachAlertPhotoLayout3.R0(false);
            chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.O.setText(fg6.M0(2131752196, null));
            chatAttachAlertPhotoLayout3.d.E(true);
            pw4Var = chatAttachAlertPhotoLayout3.g1;
            chatAttachAlertPhotoLayout3.f1 = pw4Var;
            if (pw4Var == null || chatAttachAlertPhotoLayout3.i1 != null) {
                chatAttachAlertPhotoLayout3.m1 = false;
                if (j54Var != null) {
                    j54Var.c();
                }
            }
            chatAttachAlertPhotoLayout3.N0();
            y12Var.m(true);
            this.Y1.m(true);
            this.A2 = false;
            v(false, false);
            if (!this.P0 || this.Q0) {
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                if (this.u1 == null) {
                    h62 h62Var = new h62(this, getContext(), this.a, (this.I0 || this.Q0 || this.V2) ? false : true);
                    this.u1 = h62Var;
                    this.F1[5] = h62Var;
                    f62 f62Var = this.v4;
                    if (f62Var != null) {
                        h62Var.setDelegate(f62Var);
                    } else {
                        h62Var.setDelegate(new d12(this, (byte) 12));
                    }
                }
                this.f2 = 5L;
                p22Var = this.u1;
            } else if (this.O0) {
                L0(false);
                p22Var = this.v1;
                this.f2 = 4L;
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            } else {
                k97 k97Var = this.L2;
                if (k97Var != null) {
                    int i4 = this.K2;
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    if (i4 == -1) {
                        this.b2 = true;
                        if (k97Var.J3()) {
                            J0(false);
                            p22Var = this.r1;
                            this.f2 = 3L;
                        } else if (this.L2.V2()) {
                            L0(false);
                            p22Var = this.v1;
                            this.f2 = 4L;
                        } else {
                            this.f2 = 1L;
                        }
                    } else {
                        if (i4 == 2) {
                            J0(false);
                            p22Var = this.r1;
                            this.f2 = 3L;
                        } else if (i4 == 1) {
                            L0(false);
                            p22Var = this.v1;
                            this.f2 = 4L;
                        } else {
                            this.f2 = 1L;
                            p22Var = chatAttachAlertPhotoLayout;
                        }
                        this.b2 = false;
                    }
                } else {
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    this.b2 = this.Z1 == 0 && !this.c2;
                    this.f2 = 1L;
                }
                p22Var = chatAttachAlertPhotoLayout;
            }
            v12Var.setVisibility(this.b2 ? 0 : 8);
            if (this.H1 == p22Var || this.s4) {
                S();
                p22Var2 = this.H1;
                if (p22Var2 != p22Var) {
                    this.d.removeView(p22Var2);
                    this.H1.C();
                    this.H1.setVisibility(8);
                    this.H1.B();
                }
                this.s4 = false;
                this.H1 = p22Var;
                this.J = true;
                if (p22Var.getParent() == null) {
                    O0(this.H1);
                    this.d.addView(this.H1, 0, n0f.c(-1.0f, -1));
                }
                p22Var.setAlpha(1.0f);
                p22Var.setVisibility(0);
                p22Var.T(null);
                p22Var.U();
                p1(p22Var);
                z2 = p22Var.r() != 0;
                if (v52Var.g != z2) {
                    v52Var.g = z2;
                    v52Var.a();
                }
                E(false);
                T0(this.h1, false);
                E(true);
            }
            this.z3 = j1(this.H1);
            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
            if (this.H1 != chatAttachAlertPhotoLayout2) {
                chatAttachAlertPhotoLayout2.setCheckCameraWhenShown(true);
            }
            m1(0);
            this.E2.f();
            j0().setText("");
            this.D2.g1(0, 1000000);
        }
        user = null;
        chat = null;
        z = eVar instanceof gw1;
        if (z) {
            if (chat != null) {
            }
            if (this.H0) {
            }
            if (this.V2) {
            }
            y12 y12Var2 = this.N1;
            if (z) {
            }
            y12Var2.setVisibility(this.X0 ? 0 : 4);
            boolean z32 = this.Q2;
            boolean z42 = this.P2;
            boolean z52 = this.O2;
            b32Var = chatAttachAlertPhotoLayout3.d;
            j54Var = chatAttachAlertPhotoLayout3.T;
            if (z32) {
            }
            chatAttachAlertPhotoLayout3.H0 = z6;
            chatAttachAlertPhotoLayout3.I0 = z32;
            chatAttachAlertPhotoLayout3.J0 = z42;
            chatAttachAlertPhotoLayout3.L0 = z52;
            h72Var = chatAttachAlertPhotoLayout3.e0;
            if (h72Var != null) {
            }
            chatAttachAlertPhotoLayout3.i1 = xx4.a().d;
            chatAttachAlertPhotoLayout3.j1 = null;
            ul.r(chatAttachAlertPhotoLayout3.k1);
            if (b32Var.k1 instanceof gw1) {
            }
            tx4 tx4Var3 = chatAttachAlertPhotoLayout3.i1;
            chatAttachAlertPhotoLayout3.g1 = tx4Var3 != null ? tx4Var3.e : null;
            if (chatAttachAlertPhotoLayout3.H0) {
            }
            chatAttachAlertPhotoLayout3.b1 = chatAttachAlertPhotoLayout3.w0();
            chatAttachAlertPhotoLayout3.o0();
            if (!PhotoViewer.r0().V0()) {
            }
            chatAttachAlertPhotoLayout3.R0(false);
            chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.O.setText(fg6.M0(2131752196, null));
            chatAttachAlertPhotoLayout3.d.E(true);
            pw4Var = chatAttachAlertPhotoLayout3.g1;
            chatAttachAlertPhotoLayout3.f1 = pw4Var;
            if (pw4Var == null) {
            }
            chatAttachAlertPhotoLayout3.m1 = false;
            if (j54Var != null) {
            }
            chatAttachAlertPhotoLayout3.N0();
            y12Var2.m(true);
            this.Y1.m(true);
            this.A2 = false;
            v(false, false);
            if (this.P0) {
            }
            chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            if (this.u1 == null) {
            }
            this.f2 = 5L;
            p22Var = this.u1;
            v12Var.setVisibility(this.b2 ? 0 : 8);
            if (this.H1 == p22Var) {
            }
            S();
            p22Var2 = this.H1;
            if (p22Var2 != p22Var) {
            }
            this.s4 = false;
            this.H1 = p22Var;
            this.J = true;
            if (p22Var.getParent() == null) {
            }
            p22Var.setAlpha(1.0f);
            p22Var.setVisibility(0);
            p22Var.T(null);
            p22Var.U();
            p1(p22Var);
            if (p22Var.r() != 0) {
            }
            if (v52Var.g != z2) {
            }
            E(false);
            T0(this.h1, false);
            E(true);
            this.z3 = j1(this.H1);
            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
            if (this.H1 != chatAttachAlertPhotoLayout2) {
            }
            m1(0);
            this.E2.f();
            j0().setText("");
            this.D2.g1(0, 1000000);
        }
        if (chat != null) {
        }
        if (this.H0) {
        }
        if (this.V2) {
        }
        y12 y12Var22 = this.N1;
        if (z) {
        }
        y12Var22.setVisibility(this.X0 ? 0 : 4);
        boolean z322 = this.Q2;
        boolean z422 = this.P2;
        boolean z522 = this.O2;
        b32Var = chatAttachAlertPhotoLayout3.d;
        j54Var = chatAttachAlertPhotoLayout3.T;
        if (z322) {
        }
        chatAttachAlertPhotoLayout3.H0 = z6;
        chatAttachAlertPhotoLayout3.I0 = z322;
        chatAttachAlertPhotoLayout3.J0 = z422;
        chatAttachAlertPhotoLayout3.L0 = z522;
        h72Var = chatAttachAlertPhotoLayout3.e0;
        if (h72Var != null) {
        }
        chatAttachAlertPhotoLayout3.i1 = xx4.a().d;
        chatAttachAlertPhotoLayout3.j1 = null;
        ul.r(chatAttachAlertPhotoLayout3.k1);
        if (b32Var.k1 instanceof gw1) {
        }
        tx4 tx4Var32 = chatAttachAlertPhotoLayout3.i1;
        chatAttachAlertPhotoLayout3.g1 = tx4Var32 != null ? tx4Var32.e : null;
        if (chatAttachAlertPhotoLayout3.H0) {
        }
        chatAttachAlertPhotoLayout3.b1 = chatAttachAlertPhotoLayout3.w0();
        chatAttachAlertPhotoLayout3.o0();
        if (!PhotoViewer.r0().V0()) {
        }
        chatAttachAlertPhotoLayout3.R0(false);
        chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.O.setText(fg6.M0(2131752196, null));
        chatAttachAlertPhotoLayout3.d.E(true);
        pw4Var = chatAttachAlertPhotoLayout3.g1;
        chatAttachAlertPhotoLayout3.f1 = pw4Var;
        if (pw4Var == null) {
        }
        chatAttachAlertPhotoLayout3.m1 = false;
        if (j54Var != null) {
        }
        chatAttachAlertPhotoLayout3.N0();
        y12Var22.m(true);
        this.Y1.m(true);
        this.A2 = false;
        v(false, false);
        if (this.P0) {
        }
        chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
        if (this.u1 == null) {
        }
        this.f2 = 5L;
        p22Var = this.u1;
        v12Var.setVisibility(this.b2 ? 0 : 8);
        if (this.H1 == p22Var) {
        }
        S();
        p22Var2 = this.H1;
        if (p22Var2 != p22Var) {
        }
        this.s4 = false;
        this.H1 = p22Var;
        this.J = true;
        if (p22Var.getParent() == null) {
        }
        p22Var.setAlpha(1.0f);
        p22Var.setVisibility(0);
        p22Var.T(null);
        p22Var.U();
        p1(p22Var);
        if (p22Var.r() != 0) {
        }
        if (v52Var.g != z2) {
        }
        E(false);
        T0(this.h1, false);
        E(true);
        this.z3 = j1(this.H1);
        chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
        if (this.H1 != chatAttachAlertPhotoLayout2) {
        }
        m1(0);
        this.E2.f();
        j0().setText("");
        this.D2.g1(0, 1000000);
    }

    public final void v1() {
        ata ataVar = this.h2;
        if (ataVar == null) {
            return;
        }
        boolean z = this.h3;
        int i = z ? svb.Wg : svb.j5;
        nvb nvbVar = this.a;
        int w0 = svb.w0(i, nvbVar);
        ataVar.setTitleColor(w0);
        ataVar.d0(w0, false);
        ataVar.c0(svb.w0(z ? svb.Xg : svb.I5, nvbVar), false);
        ataVar.updateColors();
    }

    public final boolean w0() {
        if (!this.h1) {
            return false;
        }
        p22 p22Var = this.H1;
        return p22Var == this.p1 || p22Var == this.w1;
    }

    public final void w1() {
        u1();
        this.y2.invalidate();
        this.X1.invalidate();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.k0();
        }
        l1();
        R();
    }

    public final boolean x0() {
        int i = this.b0;
        if (i < 0) {
            i = this.T.g;
        }
        return i > ul.M(20.0f);
    }

    public final boolean y0(View view) {
        p22 p22Var = this.H1;
        return r0() > this.T.e && this.I1 == null && I(p22Var) && p22Var.getKeyboardList() == view;
    }

    public b32(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
