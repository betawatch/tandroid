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
import android.util.SparseArray;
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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class f32 extends iz implements zu7, qy0, ab4 {
    public final io A0;
    public m52 A1;
    public boolean A2;
    public ValueAnimator A3;
    public boolean A4;
    public final io B0;
    public s92 B1;
    public final z12 B2;
    public int B3;
    public boolean B4;
    public final ImageView C0;
    public y52 C1;
    public final a22 C2;
    public int C3;
    public p1 C4;
    public final sc D0;
    public boolean D1;
    public final ra6 D2;
    public boolean D3;
    public boolean D4;
    public final ImageView E0;
    public float E1;
    public final y22 E2;
    public RecyclerView E3;
    public de E4;
    public final sc F0;
    public final t22[] F1;
    public boolean F2;
    public int F3;
    public boolean F4;
    public boolean G0;
    public final LongSparseArray G1;
    public final RadialProgressView G2;
    public int G3;
    public wc1 G4;
    public boolean H0;
    public t22 H1;
    public boolean H2;
    public int H3;
    public final m35 H4;
    public boolean I0;
    public t22 I1;
    public final io I2;
    public int I3;
    public final q45 I4;
    public int J0;
    public final qm0 J1;
    public float J2;
    public RecyclerView J3;
    public final s45 J4;
    public c K0;
    public final qm0 K1;
    public int K2;
    public final y K3;
    public final sm0 K4;
    public int L0;
    public final b22 L1;
    public pa7 L2;
    public boolean L3;
    public final us0 L4;
    public int M0;
    public final z12 M1;
    public boolean M2;
    public final int[] M3;
    public int M4;
    public boolean N0;
    public final c22 N1;
    public final int N2;
    public final int[] N3;
    public boolean O0;
    public final ImageView O1;
    public boolean O2;
    public final bm1 O3;
    public boolean P0;
    public final int[] P1;
    public boolean P2;
    public View P3;
    public boolean Q0;
    public final z12 Q1;
    public boolean Q2;
    public final l22 Q3;
    public kt5 R0;
    public final h22 R1;
    public boolean R2;
    public fya R3;
    public boolean S0;
    public final TextPaint S1;
    public boolean S2;
    public AnimatorSet S3;
    public final b78 T0;
    public final RectF T1;
    public boolean T2;
    public yo1 T3;
    public t92 U0;
    public final Paint U1;
    public boolean U2;
    public ValueAnimator U3;
    public mt5 V0;
    public AnimatorSet V1;
    public boolean V2;
    public int V3;
    public boolean W0;
    public long W1;
    public int W2;
    public int W3;
    public boolean X0;
    public final y12 X1;
    public boolean X2;
    public boolean X3;
    public b52 Y0;
    public final f22 Y1;
    public boolean Y2;
    public int Y3;
    public m32 Z0;
    public byte Z1;
    public float Z2;
    public int Z3;
    public long a1;
    public gh0 a2;
    public float a3;
    public final nd a4;
    public boolean b1;
    public boolean b2;
    public ValueAnimator b3;
    public final wy b4;
    public final e45 c1;
    public boolean c2;
    public int c3;
    public boolean c4;
    public final e45 d1;
    public boolean d2;
    public z22 d3;
    public final Paint d4;
    public final x12 e1;
    public final float e2;
    public l82 e3;
    public final ArrayList e4;
    public final Rect f1;
    public long f2;
    public final jz f3;
    public int f4;
    public final ArrayList g1;
    public final a g2;
    public boolean g3;
    public float g4;
    public boolean h1;
    public final xta h2;
    public final boolean h3;
    public final nn0 h4;
    public float i1;
    public final z52 i2;
    public boolean i3;
    public boolean i4;
    public final l22 j1;
    public boolean j2;
    public final ArrayList j3;
    public t22 j4;
    public final e k1;
    public gua k2;
    public final Rect k3;
    public CharSequence k4;
    public final boolean l1;
    public final eua l2;
    public boolean l3;
    public Runnable l4;
    public az1 m1;
    public final eua m2;
    public int m3;
    public byte m4;
    public vy0 n1;
    public final eua n2;
    public final ArrayList n3;
    public int n4;
    public boolean o1;
    public final eua o2;
    public final b32 o3;
    public final RectF o4;
    public final ChatAttachAlertPhotoLayout p1;
    public AnimatorSet p2;
    public View[] p3;
    public final RectF p4;
    public s42 q1;
    public final t7 q2;
    public boolean q3;
    public boolean q4;
    public p32 r1;
    public final mn7 r2;
    public boolean r3;
    public float r4;
    public final nn0 s0;
    public x82 s1;
    public final t7 s2;
    public boolean s3;
    public boolean s4;
    public final nn0 t0;
    public x82 t1;
    public yl5 t2;
    public final ds0 t3;
    public boolean t4;
    public final nn0 u0;
    public l62 u1;
    public final t7 u2;
    public t22 u3;
    public boolean u4;
    public final nn0 v0;
    public l52 v1;
    public final ny0 v2;
    public boolean v3;
    public j62 v4;
    public final nn0 w0;
    public y72 w1;
    public final t7 w2;
    public int w3;
    public boolean w4;
    public final nn0 x0;
    public d42 x1;
    public boolean x2;
    public int x3;
    public boolean x4;
    public final aj9 y0;
    public c92 y1;
    public final o22 y2;
    public boolean y3;
    public File y4;
    public iw1 z0;
    public m52 z1;
    public Object z2;
    public float z3;
    public double[] z4;

    public f32(Context context, e eVar, boolean z, boolean z2, boolean z3, final iwb iwbVar) {
        super(context, iwbVar);
        q45 q45Var;
        sm0 sm0Var;
        sm0 sm0Var2;
        v45 v45Var;
        v45 v45Var2;
        m35 m35Var;
        int i;
        int i2;
        t63 t63Var = t63.h;
        this.s0 = new nn0(0, this, t63Var, 380L, false);
        this.t0 = new nn0(1, this, t63Var, 380L, false);
        this.u0 = new nn0(2, this, t63Var, 380L, false);
        this.v0 = new nn0(3, this, t63Var, 380L, false);
        this.w0 = new nn0(4, this, t63Var, 380L, true);
        this.x0 = new nn0(5, this, t63Var, 320L, false);
        aj9 aj9Var = new aj9(new h12(this, (byte) 1), t63Var, 380L);
        this.y0 = aj9Var;
        this.N0 = false;
        this.O0 = false;
        this.P0 = false;
        this.Q0 = false;
        this.f1 = new Rect();
        this.g1 = new ArrayList();
        this.i1 = 0.0f;
        this.j1 = new l22(this, (byte) 0);
        this.o1 = false;
        t22[] t22VarArr = new t22[14];
        this.F1 = t22VarArr;
        this.G1 = new LongSparseArray();
        this.P1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.S1 = textPaint;
        this.T1 = new RectF();
        this.U1 = new Paint(1);
        this.d2 = true;
        this.e2 = 1.0f;
        fid fidVar = new fid(this, (byte) 20);
        this.j2 = true;
        this.F2 = false;
        this.H2 = false;
        int i3 = njc.t0;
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
        this.c3 = bm.M(85.0f);
        this.f3 = new jz();
        new Paint(1);
        this.i3 = false;
        ArrayList arrayList = new ArrayList();
        this.j3 = arrayList;
        Rect rect = new Rect();
        this.k3 = rect;
        this.n3 = new ArrayList();
        this.o3 = new b32();
        this.t3 = new ds0(this, (byte) 4);
        this.z3 = 1.0f;
        oo6 oo6Var = new oo6(this);
        this.K3 = new y(this, (byte) 16);
        this.M3 = new int[2];
        this.N3 = new int[2];
        byte b = 3;
        this.O3 = new bm1(this, b);
        this.Q3 = new l22(this, (byte) 1);
        this.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Z3 = TLObject.FLAG_31;
        this.a4 = new nd(this, b);
        this.d4 = new Paint();
        this.e4 = new ArrayList();
        this.h4 = new nn0(6, this, t63.f, 180L, false);
        this.o4 = new RectF();
        this.p4 = new RectF();
        this.r4 = Float.NaN;
        this.t4 = true;
        this.u4 = false;
        this.D4 = false;
        this.F4 = false;
        s45 s45Var = new s45();
        this.J4 = s45Var;
        s45Var.a(nwb.w0(nwb.d6, this.a));
        this.e.G.add(new w35(s45Var, new h12(this, (byte) 10)));
        if (Build.VERSION.SDK_INT < 31 || !bna.f()) {
            this.H4 = null;
            q45Var = u45.a;
            this.I4 = q45Var;
            sm0Var = new sm0(s45Var, s45Var, s45Var);
            this.K4 = sm0Var;
            sm0Var2 = new sm0(s45Var, s45Var, s45Var);
            v45Var = null;
            v45Var2 = null;
            m35Var = null;
        } else {
            m35 m35Var2 = new m35();
            this.H4 = m35Var2;
            v45 v45Var3 = new v45(s45Var);
            v45Var3.f = s45Var;
            v45Var3.h = m35Var2.d(2);
            v45Var = new v45(null);
            v45Var.f = s45Var;
            v45Var.h = m35Var2.d(3);
            q45Var = m35Var2.d(1);
            this.I4 = q45Var;
            sm0Var = new sm0(v45Var3, v45Var, s45Var);
            this.K4 = sm0Var;
            sm0Var.k = true;
            int M = be6.e(262144) ? bm.M(8.0f) : bm.M(48.0f);
            sm0Var.d = M;
            sm0Var.e = M;
            sm0 sm0Var3 = new sm0(v45Var, v45Var, s45Var);
            m35Var = m35Var2;
            sm0Var3.k = true;
            int M2 = bm.M(48.0f);
            sm0Var3.d = M2;
            sm0Var3.e = M2;
            sm0Var2 = sm0Var3;
            v45Var2 = v45Var3;
        }
        q45 q45Var2 = q45Var;
        this.L4 = new us0(this, (byte) 3);
        this.b4 = new wy(this.s, this.r);
        this.f4 = nwb.w0(nwb.h5, this.a);
        this.h3 = z;
        this.l1 = (eVar instanceof kw1) && eVar.isInBubbleMode();
        this.F = new OvershootInterpolator(0.7f);
        this.k1 = eVar;
        this.x = this;
        dv7.f(i3).b(this, dv7.V0);
        dv7.f(i3).b(this, dv7.b5);
        dv7.f(i3).b(this, dv7.k5);
        dv7.f(i3).b(this, dv7.H1);
        arrayList.add(rect);
        o22 o22Var = new o22(this, context);
        this.y2 = o22Var;
        o22Var.setDelegate(new p22(this));
        this.d = o22Var;
        o22Var.addOnAttachStateChangeListener(new id(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        o22 o22Var2 = this.d;
        int i4 = this.w;
        o22Var2.setPadding(i4, 0, i4, 0);
        a aVar = new a(context, iwbVar);
        this.g2 = aVar;
        aVar.d1 = true;
        aVar.setForcedMenuWidth(bm.M(46.0f));
        aVar.setBackButtonDrawable(new oe0(false));
        int i5 = nwb.j5;
        lxb.l(aVar, 1, i5, iwbVar);
        sm0 sm0Var4 = sm0Var2;
        int i6 = nwb.I5;
        lxb.l(aVar, 3, i6, iwbVar);
        lxb.l(aVar, 5, i5, iwbVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new q22(this, (byte) 0));
        xta xtaVar = new xta(context, iwbVar);
        this.h2 = xtaVar;
        sm0 sm0Var5 = sm0Var;
        xtaVar.setBackButtonDrawable(new oe0(false));
        xtaVar.setTitleGlass(true);
        xtaVar.setAlpha(0.0f);
        xtaVar.setVisibility(4);
        xtaVar.setMenuOverlayProvider(new gh0(this, (byte) 1));
        this.i2 = new z52(aVar, xtaVar, fidVar);
        xtaVar.setActionBarMenuOnItemClick(new q22(this, (byte) 1));
        eua a = xtaVar.E().a(-100, R.drawable.ic_ab_other);
        this.l2 = a;
        a.setContentDescription(kh6.M0(2131754834, null));
        a.Y(false, false);
        dua menu = xtaVar.getMenu();
        mn7 mn7Var = new mn7();
        this.r2 = mn7Var;
        menu.getClass();
        eua b2 = menu.b(-101, 0, null, mn7Var, bm.M(48.0f), null);
        this.m2 = b2;
        b2.setContentDescription(kh6.M0(2131754834, null));
        b2.Y(false, false);
        eua a2 = xtaVar.getMenu().a(-102, R.drawable.outline_header_search);
        this.n2 = a2;
        a2.setContentDescription(kh6.M0(2131745500, null));
        a2.Y(false, false);
        eua a3 = xtaVar.getMenu().a(-103, R.drawable.ic_ab_other);
        this.o2 = a3;
        a3.setContentDescription(kh6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        v45 v45Var4 = v45Var;
        t7 t7Var = new t7(context, null, 0, nwb.w0(i5, this.a), false, iwbVar);
        this.q2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(R.drawable.ic_ab_other);
        t7Var.setContentDescription(kh6.M0(2131754834, null));
        t7Var.setVisibility(4);
        t7Var.setAlpha(0.0f);
        t7Var.setScaleX(0.6f);
        t7Var.setScaleY(0.6f);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new h12(this, (byte) 11));
        t7Var.setAdditionalYOffset(bm.M(72.0f));
        t7Var.setTranslationX(bm.M(1.0f));
        pg0 f0 = nwb.f0(nwb.w0(i6, this.a), 6, -1);
        hxb M3 = lxb.M(i6);
        t7Var.setBackground(f0);
        lxb.j(t7Var, f0, null, M3, iwbVar);
        t7 t7Var2 = new t7(context, null, 0, nwb.w0(i5, this.a), false, iwbVar);
        this.s2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(new mn7());
        t7Var2.setContentDescription(kh6.M0(2131754834, null));
        t7Var2.setVisibility(8);
        t7Var2.setAlpha(0.0f);
        t7Var2.setScaleX(0.6f);
        t7Var2.setScaleY(0.6f);
        t7Var2.setAdditionalYOffset(bm.M(72.0f));
        t7Var2.setTranslationX(-bm.M(3.0f));
        pg0 f02 = nwb.f0(nwb.w0(i6, this.a), 6, -1);
        hxb M4 = lxb.M(i6);
        t7Var2.setBackground(f02);
        lxb.j(t7Var2, f02, null, M4, iwbVar);
        final byte b3 = 4;
        t7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: l12
            public final /* synthetic */ f32 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a42 a42Var;
                byte b4 = b3;
                f32 f32Var = this.b;
                switch (b4) {
                    case 0:
                        long j = f32Var.f2;
                        if (j < 0 && (a42Var = (a42) f32Var.G1.get(-j)) != null) {
                            zw0 webViewContainer = a42Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = f32Var.h1;
                        if (!z4) {
                            f32Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = f32Var.h1;
                        if (z5) {
                            f32Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        f32Var.H0();
                        break;
                    default:
                        if (f32Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f32Var.p1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof hu6) {
                                        hu6 hu6Var = (hu6) entry.getValue();
                                        if (hu6Var.d()) {
                                            hu6Var.O = Boolean.valueOf(h0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.Q.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.Q.getChildAt(i7);
                                                if (childAt instanceof xf8) {
                                                    xf8 xf8Var = (xf8) childAt;
                                                    if (xf8Var.getPhotoEntry() == hu6Var) {
                                                        xf8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                bna.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout.O0();
                            }
                            f32Var.r1(true);
                            eua euaVar = f32Var.m2;
                            xta xtaVar2 = f32Var.h2;
                            yl5 yl5Var = f32Var.t2;
                            if (yl5Var != null) {
                                yl5Var.f(true);
                            }
                            yl5 yl5Var2 = new yl5(f32Var.getContext(), 1);
                            f32Var.t2 = yl5Var2;
                            yl5Var2.u(bm.V2(kh6.M0(!h0 ? 2131748567 : 2131748568, null)));
                            f32Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            f32Var.t2.p(1.0f, -((f32Var.d.getWidth() - ((euaVar.getWidth() / 2.0f) + (euaVar.getX() + (xtaVar2.getMenu().getTranslationX() + xtaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            f32Var.t2.setTranslationY(((xtaVar2.getTranslationY() + f32Var.f3.f) + f32Var.N0()) - bm.M(54.0f));
                            yl5 yl5Var3 = f32Var.t2;
                            yl5Var3.r0 = new kz1(f32Var, yl5Var2, (byte) 5);
                            f32Var.d.addView(yl5Var3, k1f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            f32Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        if (eVar != null) {
            i = i5;
            t7 t7Var3 = new t7(context, null, 0, nwb.w0(i5, this.a), false, iwbVar);
            this.u2 = t7Var3;
            t7Var3.setLongClickEnabled(false);
            t7Var3.setIcon(R.drawable.outline_header_search);
            t7Var3.setContentDescription(kh6.M0(2131745500, null));
            t7Var3.setVisibility(4);
            t7Var3.setAlpha(0.0f);
            t7Var3.setTranslationX(-bm.M(42.0f));
            pg0 f03 = nwb.f0(nwb.w0(i6, this.a), 6, -1);
            hxb M5 = lxb.M(i6);
            t7Var3.setBackground(f03);
            lxb.j(t7Var3, f03, null, M5, iwbVar);
            t7Var3.setOnClickListener(new x6((byte) 2, this, z2));
        } else {
            i = i5;
        }
        t7 t7Var4 = new t7(context, null, 0, nwb.w0(i, this.a), false, iwbVar);
        this.w2 = t7Var4;
        t7Var4.setLongClickEnabled(false);
        t7Var4.setIcon(R.drawable.ic_ab_other);
        t7Var4.setContentDescription(kh6.M0(2131754834, null));
        t7Var4.setVisibility(8);
        pg0 f04 = nwb.f0(nwb.w0(i6, this.a), 3, -1);
        hxb M6 = lxb.M(i6);
        t7Var4.setBackground(f04);
        lxb.j(t7Var4, f04, null, M6, iwbVar);
        final byte b4 = 0;
        t7Var4.e(1, R.drawable.msg_addbot, kh6.M0(2131744467, null)).setOnClickListener(new View.OnClickListener(this) { // from class: k12
            public final /* synthetic */ f32 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                iwb iwbVar2 = iwbVar;
                final f32 f32Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c = 1;
                char c2 = 1;
                switch (b5) {
                    case 0:
                        f32Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = f32Var.k1;
                        r0.T1(null, eVar2, iwbVar2);
                        PhotoViewer.r0().U1(f32Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i7 = f32Var.W2;
                        boolean z4 = f32Var.X2;
                        r02.h = i7;
                        r02.n = z4;
                        if (!f32Var.d3.w()) {
                            bm.w1(eVar2.getFragmentView().findFocus());
                            f32Var.j(f32Var.b.findFocus());
                        }
                        File w = pgb.w(f32Var.N2, "webp");
                        Point point = bm.q;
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
                            mf4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        hu6 hu6Var = new hu6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(hu6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new w12(f32Var, hu6Var), eVar2 instanceof kw1 ? (kw1) eVar2 : null);
                        if (f32Var.H0) {
                            PhotoViewer.r0().V(null, null, true, f32Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        c22 c22Var = f32Var.N1;
                        if (c22Var != null) {
                            xi7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(f32Var.getContext(), iwbVar2);
                            b1Var.k1(c22Var.getText());
                            final char c3 = c2 == true ? 1 : 0;
                            b1Var.a2 = new glc() { // from class: n12
                                @Override // glc
                                public final void a(Object obj) {
                                    byte b6 = c3;
                                    f32 f32Var2 = f32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b6) {
                                        case 0:
                                            f22 f22Var = f32Var2.Y1;
                                            f22Var.setText(charSequence);
                                            f22Var.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            c22 c22Var2 = f32Var2.N1;
                                            c22Var2.setText(charSequence);
                                            c22Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.i1(f32Var.a1, f32Var.L2 != null, new o12(f32Var, c == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        f22 f22Var = f32Var.Y1;
                        if (f22Var != null) {
                            xi7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(f32Var.getContext(), iwbVar2);
                            b1Var2.k1(f22Var.getText());
                            final Object[] objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new glc() { // from class: n12
                                @Override // glc
                                public final void a(Object obj) {
                                    byte b6 = objArr3;
                                    f32 f32Var2 = f32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b6) {
                                        case 0:
                                            f22 f22Var2 = f32Var2.Y1;
                                            f22Var2.setText(charSequence);
                                            f22Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            c22 c22Var2 = f32Var2.N1;
                                            c22Var2.setText(charSequence);
                                            c22Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.i1(f32Var.a1, f32Var.L2 != null, new o12(f32Var, objArr == true ? 1 : 0));
                            b1Var2.show();
                            break;
                        }
                        break;
                }
            }
        });
        t7Var4.setMenuYOffset(bm.M(-12.0f));
        t7Var4.setAdditionalXOffset(bm.M(12.0f));
        ny0 ny0Var = new ny0((byte) 2, context, this);
        this.v2 = ny0Var;
        ny0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, iwbVar);
        this.p1 = chatAttachAlertPhotoLayout;
        t22VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.H1 = chatAttachAlertPhotoLayout;
        this.f2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, k1f.c(-1.0f, -1));
        x12 x12Var = new x12(this, context, (byte) 0);
        this.e1 = x12Var;
        this.d.addView(x12Var, k1f.g());
        y12 y12Var = new y12(context);
        this.X1 = y12Var;
        this.d.addView(y12Var, k1f.e(-1, -2, 55));
        this.d.addView(aVar, k1f.c(-2.0f, -1));
        this.d.addView(xtaVar, k1f.c(-2.0f, -1));
        z12 z12Var = new z12(this, context, (byte) 0);
        this.B2 = z12Var;
        a22 a22Var = new a22(this, context);
        this.C2 = a22Var;
        a22Var.setClipChildren(true);
        a22Var.setClipToPadding(false);
        y22 y22Var = new y22(this, context);
        this.E2 = y22Var;
        a22Var.setAdapter(y22Var);
        ra6 ra6Var = new ra6(0, false);
        this.D2 = ra6Var;
        a22Var.setLayoutManager(ra6Var);
        a22Var.setVerticalScrollBarEnabled(false);
        a22Var.setHorizontalScrollBarEnabled(false);
        a22Var.setItemAnimator(null);
        a22Var.setLayoutAnimation(null);
        lxb.l(a22Var, 21, nwb.A5, iwbVar);
        a22Var.z2 = true;
        a22Var.setOverScrollMode(2);
        y35 y35Var = this.e;
        sm0Var5.j = y35Var;
        sm0Var4.j = y35Var;
        v45 v45Var5 = v45Var2;
        e45 a4 = nh0.a(y35Var, q45Var2, s45Var, x12Var);
        this.c1 = a4;
        e45 c = nh0.c(this.e, q45Var2, s45Var, x12Var, bm.M(72.0f), bm.M(96.0f), bm.M(80.0f));
        this.d1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        qm0 c2 = sm0Var5.c(z12Var, v2e.g(iwbVar), false);
        c2.s(bm.M(28.0f));
        c2.r(bm.M(7.0f));
        z12Var.setBackground(c2);
        a22Var.setPadding(bm.M(11.0f), bm.M(11.0f), bm.M(11.0f), bm.M(11.0f));
        a22Var.setClipToOutline(true);
        int M7 = bm.M(11.0f);
        float M8 = bm.M(28.0f);
        sj sjVar = qqc.a;
        a22Var.setOutlineProvider(new oqc(M7, M8));
        a22Var.setImportantForAccessibility(1);
        z12Var.addView(a22Var, k1f.g());
        this.d.addView(z12Var, k1f.e(-1, 70, 81));
        a22Var.setOnItemClickListener(new l0(this, iwbVar, (byte) 8));
        a22Var.setOnItemLongClickListener(new h12(this, (byte) 2));
        final byte b5 = 0;
        io ioVar = new io(context, true, false, true);
        this.I2 = ioVar;
        ioVar.setVisibility(8);
        ioVar.setAlpha(0.0f);
        ioVar.setGravity(17);
        ioVar.setTypeface(bm.o());
        int M9 = bm.M(16.0f);
        ioVar.setPadding(M9, 0, M9, 0);
        ioVar.setTextSize(bm.M(14.0f));
        ioVar.setOnClickListener(new View.OnClickListener(this) { // from class: l12
            public final /* synthetic */ f32 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a42 a42Var;
                byte b42 = b5;
                f32 f32Var = this.b;
                switch (b42) {
                    case 0:
                        long j = f32Var.f2;
                        if (j < 0 && (a42Var = (a42) f32Var.G1.get(-j)) != null) {
                            zw0 webViewContainer = a42Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = f32Var.h1;
                        if (!z4) {
                            f32Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = f32Var.h1;
                        if (z5) {
                            f32Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        f32Var.H0();
                        break;
                    default:
                        if (f32Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = f32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof hu6) {
                                        hu6 hu6Var = (hu6) entry.getValue();
                                        if (hu6Var.d()) {
                                            hu6Var.O = Boolean.valueOf(h0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i7);
                                                if (childAt instanceof xf8) {
                                                    xf8 xf8Var = (xf8) childAt;
                                                    if (xf8Var.getPhotoEntry() == hu6Var) {
                                                        xf8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                bna.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            f32Var.r1(true);
                            eua euaVar = f32Var.m2;
                            xta xtaVar2 = f32Var.h2;
                            yl5 yl5Var = f32Var.t2;
                            if (yl5Var != null) {
                                yl5Var.f(true);
                            }
                            yl5 yl5Var2 = new yl5(f32Var.getContext(), 1);
                            f32Var.t2 = yl5Var2;
                            yl5Var2.u(bm.V2(kh6.M0(!h0 ? 2131748567 : 2131748568, null)));
                            f32Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            f32Var.t2.p(1.0f, -((f32Var.d.getWidth() - ((euaVar.getWidth() / 2.0f) + (euaVar.getX() + (xtaVar2.getMenu().getTranslationX() + xtaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            f32Var.t2.setTranslationY(((xtaVar2.getTranslationY() + f32Var.f3.f) + f32Var.N0()) - bm.M(54.0f));
                            yl5 yl5Var3 = f32Var.t2;
                            yl5Var3.r0 = new kz1(f32Var, yl5Var2, (byte) 5);
                            f32Var.d.addView(yl5Var3, k1f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            f32Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        this.d.addView(ioVar, k1f.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G2 = radialProgressView;
        radialProgressView.setSize(bm.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, k1f.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.O1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = nwb.z6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        lxb.s(imageView, i7, iwbVar, mode);
        imageView.setImageResource(R.drawable.menu_link_above);
        imageView.setVisibility(8);
        final byte b6 = 1;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: l12
            public final /* synthetic */ f32 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a42 a42Var;
                byte b42 = b6;
                f32 f32Var = this.b;
                switch (b42) {
                    case 0:
                        long j = f32Var.f2;
                        if (j < 0 && (a42Var = (a42) f32Var.G1.get(-j)) != null) {
                            zw0 webViewContainer = a42Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = f32Var.h1;
                        if (!z4) {
                            f32Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = f32Var.h1;
                        if (z5) {
                            f32Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        f32Var.H0();
                        break;
                    default:
                        if (f32Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = f32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof hu6) {
                                        hu6 hu6Var = (hu6) entry.getValue();
                                        if (hu6Var.d()) {
                                            hu6Var.O = Boolean.valueOf(h0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof xf8) {
                                                    xf8 xf8Var = (xf8) childAt;
                                                    if (xf8Var.getPhotoEntry() == hu6Var) {
                                                        xf8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                bna.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            f32Var.r1(true);
                            eua euaVar = f32Var.m2;
                            xta xtaVar2 = f32Var.h2;
                            yl5 yl5Var = f32Var.t2;
                            if (yl5Var != null) {
                                yl5Var.f(true);
                            }
                            yl5 yl5Var2 = new yl5(f32Var.getContext(), 1);
                            f32Var.t2 = yl5Var2;
                            yl5Var2.u(bm.V2(kh6.M0(!h0 ? 2131748567 : 2131748568, null)));
                            f32Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            f32Var.t2.p(1.0f, -((f32Var.d.getWidth() - ((euaVar.getWidth() / 2.0f) + (euaVar.getX() + (xtaVar2.getMenu().getTranslationX() + xtaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            f32Var.t2.setTranslationY(((xtaVar2.getTranslationY() + f32Var.f3.f) + f32Var.N0()) - bm.M(54.0f));
                            yl5 yl5Var3 = f32Var.t2;
                            yl5Var3.r0 = new kz1(f32Var, yl5Var2, (byte) 5);
                            f32Var.d.addView(yl5Var3, k1f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            f32Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        z12 z12Var2 = new z12(this, context, b6);
        this.M1 = z12Var2;
        b22 b22Var = new b22(this, context);
        this.L1 = b22Var;
        z12Var2.addView(b22Var, k1f.e(-1, -1, dv7.D1));
        qm0 c3 = sm0Var4.c(o22Var, v2e.n(iwbVar), false);
        this.J1 = c3;
        c3.V = true;
        c3.t(bm.M(29.0f), bm.M(29.0f), 0.0f, 0.0f);
        c3.v(bm.M(32.0f));
        c3.T.g = 0.4f;
        c3.o();
        qm0 c4 = sm0Var5.c(b22Var, v2e.n(iwbVar), false);
        this.K1 = c4;
        c4.s(bm.M(22.0f));
        c4.r(bm.M(7.0f));
        b22Var.setPadding(bm.M(7.0f), bm.M(5.0f), bm.M(7.0f), bm.M(5.0f));
        z12Var2.setWillNotDraw(false);
        z12Var2.setVisibility(4);
        z12Var2.setAlpha(0.0f);
        this.d.addView(z12Var2, k1f.e(-1, -2, 83));
        z12Var2.setOnTouchListener(new m12((byte) 0));
        io ioVar2 = new io(context, false, false, false);
        this.A0 = ioVar2;
        ioVar2.setAllowCancel(true);
        ioVar2.setScaleProperty(0.6f);
        ioVar2.setVisibility(8);
        ioVar2.setTextSize(bm.M(15.0f));
        int i8 = nwb.y6;
        lxb.U(ioVar2, i8, iwbVar);
        ioVar2.setTypeface(bm.o());
        ioVar2.setGravity(17);
        b22Var.addView(ioVar2, k1f.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.C0 = imageView2;
        sc scVar = new sc(context);
        this.D0 = scVar;
        imageView2.setImageDrawable(scVar);
        imageView2.setScaleType(scaleType);
        int i9 = nwb.Ll;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        lxb.s(imageView2, i9, iwbVar, mode2);
        int i10 = nwb.i6;
        pg0 f05 = nwb.f0(nwb.w0(i10, this.a), 1, bm.M(16.0f));
        hxb M10 = lxb.M(i10);
        imageView2.setBackground(f05);
        lxb.j(imageView2, f05, null, M10, iwbVar);
        b22Var.addView(imageView2, k1f.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(kh6.M0(2131755003, null));
        w7f.a(imageView2);
        final byte b7 = 1;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: k12
            public final /* synthetic */ f32 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b7;
                iwb iwbVar2 = iwbVar;
                final f32 f32Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c5 = 1;
                char c22 = 1;
                switch (b52) {
                    case 0:
                        f32Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = f32Var.k1;
                        r0.T1(null, eVar2, iwbVar2);
                        PhotoViewer.r0().U1(f32Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i72 = f32Var.W2;
                        boolean z4 = f32Var.X2;
                        r02.h = i72;
                        r02.n = z4;
                        if (!f32Var.d3.w()) {
                            bm.w1(eVar2.getFragmentView().findFocus());
                            f32Var.j(f32Var.b.findFocus());
                        }
                        File w = pgb.w(f32Var.N2, "webp");
                        Point point = bm.q;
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
                            mf4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        hu6 hu6Var = new hu6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(hu6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new w12(f32Var, hu6Var), eVar2 instanceof kw1 ? (kw1) eVar2 : null);
                        if (f32Var.H0) {
                            PhotoViewer.r0().V(null, null, true, f32Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        c22 c22Var = f32Var.N1;
                        if (c22Var != null) {
                            xi7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(f32Var.getContext(), iwbVar2);
                            b1Var.k1(c22Var.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            b1Var.a2 = new glc() { // from class: n12
                                @Override // glc
                                public final void a(Object obj) {
                                    byte b62 = c32;
                                    f32 f32Var2 = f32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            f22 f22Var2 = f32Var2.Y1;
                                            f22Var2.setText(charSequence);
                                            f22Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            c22 c22Var2 = f32Var2.N1;
                                            c22Var2.setText(charSequence);
                                            c22Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.i1(f32Var.a1, f32Var.L2 != null, new o12(f32Var, c5 == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        f22 f22Var = f32Var.Y1;
                        if (f22Var != null) {
                            xi7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(f32Var.getContext(), iwbVar2);
                            b1Var2.k1(f22Var.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new glc() { // from class: n12
                                @Override // glc
                                public final void a(Object obj) {
                                    byte b62 = objArr3;
                                    f32 f32Var2 = f32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            f22 f22Var2 = f32Var2.Y1;
                                            f22Var2.setText(charSequence);
                                            f22Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            c22 c22Var2 = f32Var2.N1;
                                            c22Var2.setText(charSequence);
                                            c22Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.i1(f32Var.a1, f32Var.L2 != null, new o12(f32Var, objArr == true ? 1 : 0));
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
        this.L0 = xi7.s1(njc.t0).H0();
        c22 c22Var = new c22(this, context, o22Var, iwbVar);
        this.N1 = c22Var;
        c22Var.K = true;
        c22Var.setKeyboardHost(oo6Var);
        c22Var.setHint(kh6.M0(2131754447, "AddCaption"));
        c22Var.v();
        c22Var.getEditText().setLayoutParams(k1f.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        c22Var.getEditText().addTextChangedListener(new d22(this, (byte) 0));
        b22Var.addView(c22Var, k1f.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        b22Var.setClipChildren(false);
        z12Var2.setClipChildren(false);
        c22Var.setClipChildren(false);
        y12Var.setPadding(bm.M(10.0f), bm.M(2.0f), bm.M(10.0f), bm.M(10.0f));
        y12Var.setWillNotDraw(false);
        f22 f22Var = new f22(this, context, o22Var, iwbVar);
        this.Y1 = f22Var;
        f22Var.K = true;
        f22Var.setKeyboardHost(oo6Var);
        f22Var.getEditText().addTextChangedListener(new g22(this, eVar));
        f22Var.getEditText().setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
        f22Var.getEditText().setLayoutParams(k1f.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        f22Var.getEditText().setTextSize(1, 17.0f);
        f22Var.getEmojiButton().setLayoutParams(k1f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        f22Var.setHint(kh6.M0(2131754447, "AddCaption"));
        y12Var.addView(f22Var, k1f.e(-1, -2, dv7.D1));
        y12Var.setAlpha(0.0f);
        y12Var.setVisibility(8);
        c22Var.addView(imageView, k1f.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        qm0 c5 = sm0Var5.c(y12Var, v2e.n(iwbVar), false);
        c5.s(bm.M(22.0f));
        c5.r(bm.M(7.0f));
        y12Var.setBackground(c5);
        y12Var.setPadding(bm.M(11.0f), bm.M(9.0f), bm.M(11.0f), bm.M(9.0f));
        io ioVar3 = new io(context, false, false, false);
        this.B0 = ioVar3;
        ioVar3.setScaleProperty(0.6f);
        ioVar3.setVisibility(8);
        ioVar3.setTextSize(bm.M(15.0f));
        lxb.U(ioVar3, i8, iwbVar);
        ioVar3.setTypeface(bm.o());
        ioVar3.setGravity(17);
        ioVar3.setAllowCancel(true);
        y12Var.addView(ioVar3, k1f.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_link_below);
        lxb.s(imageView3, nwb.Oe, iwbVar, mode);
        f22Var.addView(imageView3, k1f.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        final byte b8 = 2;
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: l12
            public final /* synthetic */ f32 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a42 a42Var;
                byte b42 = b8;
                f32 f32Var = this.b;
                switch (b42) {
                    case 0:
                        long j = f32Var.f2;
                        if (j < 0 && (a42Var = (a42) f32Var.G1.get(-j)) != null) {
                            zw0 webViewContainer = a42Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = f32Var.h1;
                        if (!z4) {
                            f32Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = f32Var.h1;
                        if (z5) {
                            f32Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        f32Var.H0();
                        break;
                    default:
                        if (f32Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = f32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof hu6) {
                                        hu6 hu6Var = (hu6) entry.getValue();
                                        if (hu6Var.d()) {
                                            hu6Var.O = Boolean.valueOf(h0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof xf8) {
                                                    xf8 xf8Var = (xf8) childAt;
                                                    if (xf8Var.getPhotoEntry() == hu6Var) {
                                                        xf8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                bna.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            f32Var.r1(true);
                            eua euaVar = f32Var.m2;
                            xta xtaVar2 = f32Var.h2;
                            yl5 yl5Var = f32Var.t2;
                            if (yl5Var != null) {
                                yl5Var.f(true);
                            }
                            yl5 yl5Var2 = new yl5(f32Var.getContext(), 1);
                            f32Var.t2 = yl5Var2;
                            yl5Var2.u(bm.V2(kh6.M0(!h0 ? 2131748567 : 2131748568, null)));
                            f32Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            f32Var.t2.p(1.0f, -((f32Var.d.getWidth() - ((euaVar.getWidth() / 2.0f) + (euaVar.getX() + (xtaVar2.getMenu().getTranslationX() + xtaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            f32Var.t2.setTranslationY(((xtaVar2.getTranslationY() + f32Var.f3.f) + f32Var.N0()) - bm.M(54.0f));
                            yl5 yl5Var3 = f32Var.t2;
                            yl5Var3.r0 = new kz1(f32Var, yl5Var2, (byte) 5);
                            f32Var.d.addView(yl5Var3, k1f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            f32Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.E0 = imageView4;
        sc scVar2 = new sc(context);
        this.F0 = scVar2;
        imageView4.setImageDrawable(scVar2);
        imageView4.setScaleType(scaleType);
        lxb.s(imageView4, i9, iwbVar, mode2);
        pg0 f06 = nwb.f0(nwb.w0(i10, this.a), 1, bm.M(16.0f));
        hxb M11 = lxb.M(i10);
        imageView4.setBackground(f06);
        lxb.j(imageView4, f06, null, M11, iwbVar);
        y12Var.addView(imageView4, k1f.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(kh6.M0(2131755003, null));
        w7f.a(imageView4);
        final byte b9 = 2;
        imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: k12
            public final /* synthetic */ f32 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b9;
                iwb iwbVar2 = iwbVar;
                final f32 f32Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c52 = 1;
                char c22 = 1;
                switch (b52) {
                    case 0:
                        f32Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = f32Var.k1;
                        r0.T1(null, eVar2, iwbVar2);
                        PhotoViewer.r0().U1(f32Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i72 = f32Var.W2;
                        boolean z4 = f32Var.X2;
                        r02.h = i72;
                        r02.n = z4;
                        if (!f32Var.d3.w()) {
                            bm.w1(eVar2.getFragmentView().findFocus());
                            f32Var.j(f32Var.b.findFocus());
                        }
                        File w = pgb.w(f32Var.N2, "webp");
                        Point point = bm.q;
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
                            mf4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        hu6 hu6Var = new hu6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(hu6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new w12(f32Var, hu6Var), eVar2 instanceof kw1 ? (kw1) eVar2 : null);
                        if (f32Var.H0) {
                            PhotoViewer.r0().V(null, null, true, f32Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        c22 c22Var2 = f32Var.N1;
                        if (c22Var2 != null) {
                            xi7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(f32Var.getContext(), iwbVar2);
                            b1Var.k1(c22Var2.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            b1Var.a2 = new glc() { // from class: n12
                                @Override // glc
                                public final void a(Object obj) {
                                    byte b62 = c32;
                                    f32 f32Var2 = f32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            f22 f22Var2 = f32Var2.Y1;
                                            f22Var2.setText(charSequence);
                                            f22Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            c22 c22Var22 = f32Var2.N1;
                                            c22Var22.setText(charSequence);
                                            c22Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.i1(f32Var.a1, f32Var.L2 != null, new o12(f32Var, c52 == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        f22 f22Var2 = f32Var.Y1;
                        if (f22Var2 != null) {
                            xi7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(f32Var.getContext(), iwbVar2);
                            b1Var2.k1(f22Var2.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new glc() { // from class: n12
                                @Override // glc
                                public final void a(Object obj) {
                                    byte b62 = objArr3;
                                    f32 f32Var2 = f32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            f22 f22Var22 = f32Var2.Y1;
                                            f22Var22.setText(charSequence);
                                            f22Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            c22 c22Var22 = f32Var2.N1;
                                            c22Var22.setText(charSequence);
                                            c22Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.i1(f32Var.a1, f32Var.L2 != null, new o12(f32Var, objArr == true ? 1 : 0));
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
        z12 z12Var3 = new z12(this, context, b9);
        this.Q1 = z12Var3;
        z12Var3.setFocusable(true);
        z12Var3.setFocusableInTouchMode(true);
        z12Var3.setVisibility(4);
        z12Var3.setScaleX(0.2f);
        z12Var3.setScaleY(0.2f);
        z12Var3.setAlpha(0.0f);
        z12Var3.setClipChildren(false);
        z12Var3.setClipToPadding(false);
        this.d.addView(z12Var3, k1f.e(dv7.u1, 50, 85));
        h22 h22Var = new h22(this, iwbVar, context);
        this.R1 = h22Var;
        h22Var.setImportantForAccessibility(2);
        z12Var3.addView(h22Var, k1f.e(-1, -1, dv7.D1));
        h22Var.setTranslationX(this.w);
        int M12 = bm.M(52.0f);
        int M13 = bm.M(38.0f);
        h22Var.L = M12;
        h22Var.M = M13;
        float M14 = bm.M(7.0f);
        float M15 = bm.M(6.0f);
        h22Var.P = M14;
        h22Var.Q = M15;
        h22Var.t0 = true;
        final byte b10 = 3;
        h22Var.setOnClickListener(new View.OnClickListener(this) { // from class: l12
            public final /* synthetic */ f32 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a42 a42Var;
                byte b42 = b10;
                f32 f32Var = this.b;
                switch (b42) {
                    case 0:
                        long j = f32Var.f2;
                        if (j < 0 && (a42Var = (a42) f32Var.G1.get(-j)) != null) {
                            zw0 webViewContainer = a42Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = f32Var.h1;
                        if (!z4) {
                            f32Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = f32Var.h1;
                        if (z5) {
                            f32Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        f32Var.H0();
                        break;
                    default:
                        if (f32Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = f32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof hu6) {
                                        hu6 hu6Var = (hu6) entry.getValue();
                                        if (hu6Var.d()) {
                                            hu6Var.O = Boolean.valueOf(h0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof xf8) {
                                                    xf8 xf8Var = (xf8) childAt;
                                                    if (xf8Var.getPhotoEntry() == hu6Var) {
                                                        xf8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                bna.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            f32Var.r1(true);
                            eua euaVar = f32Var.m2;
                            xta xtaVar2 = f32Var.h2;
                            yl5 yl5Var = f32Var.t2;
                            if (yl5Var != null) {
                                yl5Var.f(true);
                            }
                            yl5 yl5Var2 = new yl5(f32Var.getContext(), 1);
                            f32Var.t2 = yl5Var2;
                            yl5Var2.u(bm.V2(kh6.M0(!h0 ? 2131748567 : 2131748568, null)));
                            f32Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            f32Var.t2.p(1.0f, -((f32Var.d.getWidth() - ((euaVar.getWidth() / 2.0f) + (euaVar.getX() + (xtaVar2.getMenu().getTranslationX() + xtaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            f32Var.t2.setTranslationY(((xtaVar2.getTranslationY() + f32Var.f3.f) + f32Var.N0()) - bm.M(54.0f));
                            yl5 yl5Var3 = f32Var.t2;
                            yl5Var3.r0 = new kz1(f32Var, yl5Var2, (byte) 5);
                            f32Var.d.addView(yl5Var3, k1f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            f32Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        h22Var.setOnLongClickListener(new mn1(this, context, iwbVar, eVar, (byte) 1));
        textPaint.setTextSize(bm.M(12.0f));
        textPaint.setTypeface(bm.o());
        x12 x12Var2 = new x12(this, context, (byte) 1);
        x12Var2.setAlpha(0.0f);
        x12Var2.setScaleX(0.2f);
        x12Var2.setScaleY(0.2f);
        if (z) {
            O();
        }
        b78 b78Var = new b78(context);
        this.T0 = b78Var;
        this.d.addView(b78Var, k1f.c(-1.0f, -1));
        wm0 wm0Var = new wm0(iwbVar);
        wm0Var.e = new h12(this, (byte) 4);
        wm0Var.c = new h12(this, (byte) 5);
        wm0Var.d = new h12(this, (byte) 6);
        wm0Var.b = new h12(this, (byte) 7);
        float O = bm.O(3.3333333f);
        float O2 = bm.O(0.6666667f);
        wm0Var.n = O;
        wm0Var.r = O2;
        float O3 = bm.O(1.0f);
        float O4 = bm.O(0.6666667f);
        wm0Var.f = O3;
        wm0Var.h = O4;
        aVar.T(sm0Var5, wm0Var, false);
        xtaVar.a0 = sm0Var5;
        xtaVar.b0 = wm0Var;
        xtaVar.B();
        xtaVar.setMenuGlassColorProvider(v2e.l(iwbVar));
        chatAttachAlertPhotoLayout.Q.getFastScroll().a(sm0Var5, wm0Var);
        if (v45Var5 != null && v45Var4 != null) {
            t45 t45Var = new t45(v45Var5, v45Var4);
            sm0 sm0Var6 = new sm0(t45Var, v45Var4, s45Var);
            sm0Var6.k = true;
            int M16 = bm.M(48.0f);
            sm0Var6.d = M16;
            sm0Var6.e = M16;
            sm0Var6.j = this.e;
            xtaVar.B0 = sm0Var6;
            xtaVar.C0 = t45Var;
        }
        aj9Var.h(1L, false);
        this.e.i(this.d);
        y35 y35Var2 = this.e;
        y35Var2.a = new h12(this, (byte) 8);
        if (m35Var != null) {
            y35Var2.p = new h12(this, (byte) 9);
            hr hrVar = y35Var2.q;
            if (hrVar == null) {
                hrVar = new hr();
                hrVar.c = new float[64];
                hrVar.d = new float[64];
                i2 = -1;
                hrVar.b = -1;
                y35Var2.q = hrVar;
            } else {
                i2 = -1;
            }
            hrVar.b = i2;
        }
    }

    public static void A(jz jzVar, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() != 0 || f2 <= 0.0f) {
            return;
        }
        float f3 = i + f;
        float height = (f + view.getHeight()) - i2;
        boolean isEmpty = jzVar.A.isEmpty();
        RectF rectF = jzVar.A;
        if (isEmpty) {
            rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
        } else {
            rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
        }
        jzVar.B = Math.max(jzVar.B, f2);
    }

    public static boolean J(t22 t22Var) {
        return (t22Var == null || t22Var.getImeMode() != 0 || t22Var.getKeyboardList() == null) ? false : true;
    }

    public static void O0(t22 t22Var) {
        if (t22Var != null) {
            int i = lxb.b;
            Object tag = t22Var.getTag(R.id.theme_generation);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            t22Var.setTag(R.id.theme_generation, Integer.valueOf(i));
            try {
                lxb.c0(t22Var, true);
                t22Var.i();
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    public static float j1(t22 t22Var) {
        return (t22Var == null || t22Var.Z()) ? 1.0f : 0.0f;
    }

    public static boolean z0(TLRPC.User user) {
        return (user == null || bkc.D(user) || bkc.v(user) || bkc.z(user) || bkc.C(user.id) || bkc.B(user) || bkc.u(user) || user.id == 489000 || xi7.K2(user)) ? false : true;
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        z22 z22Var = this.d3;
        if (z22Var == null || this.A2) {
            return;
        }
        boolean w = z22Var.w();
        this.A2 = true;
        bm.g3(new bg7((Object) this, (Object) editTextBoldCursor, z, (byte) 11), w ? 200L : 0L);
    }

    public final void B(t22 t22Var) {
        float j1 = j1(t22Var);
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
        ofFloat.addUpdateListener(new i12(this, (byte) 2));
        ofFloat.addListener(new cz(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(t63.h);
        this.A3 = ofFloat;
        ofFloat.start();
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable == null || this.d == null) {
            return;
        }
        int p0 = p0();
        nwb.C1(p0, drawable);
        this.f4 = p0;
        N(p0);
        F(true);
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
            t22[] t22VarArr = this.F1;
            if (i >= t22VarArr.length) {
                break;
            }
            t22 t22Var = t22VarArr[i];
            if (t22Var != null) {
                t22Var.w();
            }
            i++;
        }
        int i2 = this.N2;
        dv7.f(i2).n(this, dv7.V0);
        dv7.f(i2).n(this, dv7.b5);
        dv7.f(i2).n(this, dv7.k5);
        dv7.f(i2).n(this, dv7.H1);
        this.W0 = true;
        c22 c22Var = this.N1;
        if (c22Var != null) {
            c22Var.q();
        }
        f22 f22Var = this.Y1;
        if (f22Var != null) {
            f22Var.q();
        }
    }

    @Override // ab4
    public final void D(float f, int i) {
        if (i == 6 && f == 0.0f && !this.i4) {
            F(true);
        }
    }

    public final void D0() {
        if (this.N || this.d == null || this.H1 == null) {
            return;
        }
        M0();
    }

    public final void E(jz jzVar) {
        xta xtaVar = this.h2;
        if (xtaVar != null) {
            xtaVar.setTranslationY(jzVar.D - jzVar.f);
            View backButton = xtaVar.getBackButton();
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = jzVar.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                int i = jzVar.l > 0.0f ? 0 : 4;
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            xtaVar.setForceSkipTouches(jzVar.l < 0.5f);
            if (xtaVar.getDoneButton() != null) {
                xtaVar.b0(1.0f - jzVar.l, m0() - bm.M(7.0f), bm.M(7.0f));
            }
        }
    }

    public final void E0(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r = tL_attachMenuBot != null ? tL_attachMenuBot.short_name : bkc.r(user);
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = dy6.d0(this.N2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = kh6.a0("BotRemoveFromMenu", null, 2131752976, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = kh6.M0(2131752975, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        if (tL_attachMenuBot == null) {
            a0 = kh6.a0("BotRemoveInlineFromMenu", null, 2131752974, r);
        }
        deVar.U = bm.V2(a0);
        alertDialog$Builder.j(kh6.M0(2131747497, "OK"), new cf((Object) this, (Object) tL_attachMenuBot, (Object) user, (byte) 20));
        js8.y("Cancel", 2131752563, alertDialog$Builder, null);
    }

    public final void F(boolean z) {
        t22 t22Var;
        CharSequence charSequence;
        y72 y72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        xta xtaVar = this.h2;
        if (xtaVar != null) {
            wta wtaVar = xtaVar.c;
            z52 z52Var = this.i2;
            if (z52Var == null || (t22Var = this.H1) == null) {
                return;
            }
            t22 t22Var2 = this.I1;
            t22 t22Var3 = (t22Var2 == null || z52Var.d != 0.0f) ? t22Var : t22Var2;
            a32 headerSpec = t22Var3.getHeaderSpec();
            t22 t22Var4 = this.j4;
            boolean z2 = t22Var3 != t22Var4 && (t22Var4 == null || (y72Var = this.w1) == null || !((t22Var3 == (chatAttachAlertPhotoLayout = this.p1) && t22Var4 == y72Var) || (t22Var3 == y72Var && t22Var4 == chatAttachAlertPhotoLayout)));
            if (z52Var.d == 0.0f && this.g4 > 0.0f && (headerSpec.c == null || z2 || !t22Var3.a0())) {
                W0(false, z);
                if (this.g4 > 0.0f) {
                    return;
                }
            }
            t22 t22Var5 = this.j4;
            if (t22Var5 != t22Var3) {
                this.j4 = t22Var3;
                if (t22Var5 != null) {
                    t22Var5.A(false);
                }
                t22Var3.A(true);
            }
            boolean z3 = z52Var.d >= 0.5f;
            if (z3 || (charSequence = headerSpec.c) == null) {
                charSequence = headerSpec.a;
            }
            boolean z4 = (z3 || headerSpec.c == null) ? false : true;
            Runnable runnable = z4 ? headerSpec.d : headerSpec.b;
            byte b = runnable == null ? (byte) 0 : z4 ? headerSpec.e : (byte) 1;
            if (!TextUtils.equals(charSequence, this.k4)) {
                this.k4 = charSequence;
                if (!z || xtaVar.getAlpha() <= 0.0f) {
                    xtaVar.setTitle(charSequence);
                } else {
                    boolean z5 = !z3;
                    if (xtaVar.N()) {
                        wtaVar.h = b;
                        wtaVar.e(charSequence, z5, 150L, t63.h);
                        wtaVar.a(0);
                    } else {
                        xtaVar.setTitle(charSequence);
                        xtaVar.f0(b, wtaVar.f);
                    }
                    this.m4 = b;
                }
            }
            if (runnable != this.l4 || b != this.m4) {
                this.l4 = runnable;
                this.m4 = b;
                xtaVar.f0(b, runnable);
            }
            int i = headerSpec.f;
            if (i == 0) {
                i = R.drawable.ic_ab_back;
            }
            int i2 = this.n4;
            if (i != i2) {
                if (i2 == 0 || !z) {
                    xtaVar.setBackButtonImage(i);
                } else {
                    xtaVar.setBackButtonImageAnimated(i);
                }
                this.n4 = i;
            }
            this.l2.Y(headerSpec.g, z);
            this.m2.Y(headerSpec.h, z);
            this.n2.Y(false, z);
            this.o2.Y(headerSpec.i, z);
            if (headerSpec.j) {
                if (xtaVar.getDoneButton() == null) {
                    xtaVar.C(40, kh6.M0(2131751711, null), zta.b, yta.b);
                    xtaVar.b0(1.0f - this.f3.l, m0() - bm.M(7.0f), bm.M(7.0f));
                }
                xtaVar.getDoneButton().a(headerSpec.k, z);
            } else {
                aua auaVar = xtaVar.n;
                if (auaVar != null) {
                    xtaVar.removeView(auaVar);
                    xtaVar.n = null;
                    xtaVar.r();
                    xtaVar.requestLayout();
                }
            }
            W0(headerSpec.c != null && t22Var3.a0(), z);
        }
    }

    public final void F0() {
        int i = 0;
        while (true) {
            t22[] t22VarArr = this.F1;
            if (i >= t22VarArr.length) {
                this.g3 = true;
                return;
            }
            t22 t22Var = t22VarArr[i];
            if (t22Var != null) {
                t22Var.L();
            }
            i++;
        }
    }

    public final void G(int i) {
        View[] g0 = g0();
        if (g0 != null) {
            if (i == 0 && this.A3 == null) {
                this.z3 = j1(this.H1);
            }
            int round = Math.round(i * this.z3);
            b32 b32Var = this.o3;
            if (i == b32Var.a && round == b32Var.b) {
                return;
            }
            int length = g0.length;
            for (int i2 = 0; i2 < length; i2++) {
                View view = g0[i2];
                z12 z12Var = this.B2;
                view.offsetTopAndBottom((view == z12Var ? b32Var.b : b32Var.a) - (view == z12Var ? round : i));
            }
            b32Var.a = i;
            b32Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void G0() {
        int i = 0;
        this.g3 = false;
        while (true) {
            t22[] t22VarArr = this.F1;
            if (i >= t22VarArr.length) {
                break;
            }
            t22 t22Var = t22VarArr[i];
            if (t22Var != null) {
                t22Var.O();
            }
            i++;
        }
        if (isShowing()) {
            this.d3.w();
        }
        y22 y22Var = this.E2;
        if (y22Var != null) {
            y22Var.f();
        }
    }

    public final void H() {
        bm.r3(this, 0, false, null);
        bm.l3(this, ((double) bm.B(p0())) > 0.721d);
    }

    public final void H0() {
        pa7 pa7Var = this.L2;
        e eVar = this.k1;
        int i = this.N2;
        if (pa7Var != null && pa7Var.q5() && !we2.z(i, 24, pa7.B0(this.L2.k)) && (eVar instanceof kw1)) {
            kw1 kw1Var = (kw1) eVar;
            bd7 bd7Var = kw1Var.y5;
            if (bd7Var == null) {
                bd7Var = bd7.b(this.L2.k.suggested_post);
            }
            if (!s5b.R(i, bd7Var.a)) {
                kw1Var.xc(bd7Var);
                return;
            }
        }
        if (this.L0 - this.M0 < 0) {
            bm.C3(this.A0);
            bm.C3(this.B0);
            try {
                this.R1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (xi7.s1(i).N3() || xi7.s1(i).n4.s1.f() <= this.M0) {
                return;
            }
            b1(eVar);
            return;
        }
        if (this.L2 == null && (eVar instanceof kw1)) {
            kw1 kw1Var2 = (kw1) eVar;
            if (kw1Var2.W7()) {
                oo6 I = dk.I(getContext(), kw1Var2.a(), new h12(this, (byte) 13), this.a);
                this.n1 = I != null ? (vy0) I.a : null;
                return;
            }
        }
        t22 t22Var = this.H1;
        if (t22Var == this.p1 || t22Var == this.w1) {
            R0(true, 0, 0, this.W1, w0());
        } else {
            if (t22Var.W(true, 0, 0, this.W1, w0())) {
                return;
            }
            this.F4 = true;
            dismiss();
        }
    }

    public final void I() {
        e45 e45Var;
        b72 b72Var;
        int i;
        jz jzVar = this.f3;
        xta xtaVar = this.h2;
        if (xtaVar != null) {
            xtaVar.setRowHeight(jzVar.C);
        }
        x12 x12Var = this.e1;
        if (x12Var != null && (e45Var = this.c1) != null) {
            int left = x12Var.getLeft();
            int top = x12Var.getTop();
            int i2 = jzVar.h;
            int max = (int) Math.max(jzVar.u, 0.0f);
            int i3 = jzVar.i;
            int ceil = (int) Math.ceil(jzVar.E);
            Rect rect = this.f1;
            rect.set(i2, max, i3, ceil);
            int i4 = -left;
            int i5 = -top;
            rect.offset(i4, i5);
            e45Var.setBounds(rect);
            e45Var.setAlpha((int) (jzVar.F * 255.0f));
            rect.set(jzVar.h, (int) Math.floor(jzVar.G), jzVar.i, jzVar.e);
            rect.offset(i4, i5);
            e45 e45Var2 = this.d1;
            e45Var2.setBounds(rect);
            e45Var2.setAlpha((int) (jzVar.H * 255.0f));
            x12Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if (chatAttachAlertPhotoLayout != null && (b72Var = chatAttachAlertPhotoLayout.Q) != null && b72Var.getFastScroll() != null && b72Var.getFastScroll().i0 != (i = ((int) (jzVar.E - jzVar.f)) + chatAttachAlertPhotoLayout.I1)) {
                b72Var.getFastScroll().i0 = i;
                if (b72Var.e1 != null && b72Var.getMeasuredHeight() != 0) {
                    b72Var.q1();
                    b72Var.p1(b72Var.getTop());
                    b72Var.e1.invalidate();
                }
            }
        }
        E(jzVar);
        y12 y12Var = this.X1;
        if (y12Var != null && y12Var.getVisibility() == 0) {
            u1();
        }
        if (jzVar.m && this.I1 != null) {
            t22 t22Var = this.H1;
            float f = jzVar.u - jzVar.q;
            if (t22Var.getTranslationY() != f) {
                t22Var.setTranslationY(f);
                t22Var.u();
            }
            t22 t22Var2 = this.I1;
            float f2 = jzVar.u - jzVar.k[1];
            if (t22Var2.getTranslationY() != f2) {
                t22Var2.setTranslationY(f2);
                t22Var2.u();
            }
        }
        int i6 = 0;
        while (i6 < 2) {
            t22 t22Var3 = i6 == 0 ? this.H1 : this.I1;
            if (t22Var3 != null) {
                t22Var3.R(jzVar);
            }
            i6++;
        }
        this.d.invalidate();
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
        if (i == 6 && bm.K1(eVar)) {
            if (this.u1 == null) {
                l62 l62Var = new l62(this, getContext(), this.a, (this.I0 || this.V2) ? false : true);
                this.u1 = l62Var;
                this.F1[5] = l62Var;
                j62 j62Var = this.v4;
                if (j62Var != null) {
                    l62Var.setDelegate(j62Var);
                } else if (eVar instanceof kw1) {
                    l62Var.setDelegate(new h12(this, (byte) 20));
                }
            }
            d1(this.u1);
        }
    }

    public final void J0(boolean z) {
        boolean z2 = this.R2;
        iwb iwbVar = this.a;
        if (!z2 && z) {
            t92 t92Var = new t92(3, this, iwbVar, getContext());
            this.U0 = t92Var;
            d1(t92Var);
        }
        int i = 1;
        if (this.r1 == null) {
            p32 p32Var = new p32(this, iwbVar, getContext());
            this.r1 = p32Var;
            this.F1[3] = p32Var;
            p32Var.setupBlurredSearchField(this.K4);
            this.r1.setDelegate(new h12(this, (byte) 19));
            if (this.I0) {
                this.r1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.k1;
        if (eVar instanceof kw1) {
            TLRPC.Chat chat = ((kw1) eVar).e;
            p32 p32Var2 = this.r1;
            if ((chat == null || we2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                i = -1;
            }
            p32Var2.setMaxSelectedFiles(i);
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
        iwb iwbVar = this.a;
        if (!z) {
            t92 t92Var = new t92(5, this, iwbVar, getContext());
            this.U0 = t92Var;
            d1(t92Var);
        }
        if (this.q1 == null) {
            s42 s42Var = new s42(this, iwbVar, getContext());
            this.q1 = s42Var;
            this.F1[2] = s42Var;
            s42Var.setupBlurredSearchField(this.K4);
            this.q1.setDelegate(new m22(this));
        }
        e eVar = this.k1;
        if (eVar instanceof kw1) {
            TLRPC.Chat chat = ((kw1) eVar).e;
            this.q1.setMultipleSelectionAllowed(chat == null || we2.N(chat) || !chat.slowmode_enabled);
        }
        d1(this.q1);
    }

    public final boolean L() {
        e eVar = this.k1;
        return (eVar instanceof kw1) && ((kw1) eVar).V4();
    }

    public final void L0(boolean z) {
        boolean z2 = this.O2;
        iwb iwbVar = this.a;
        if (!z2 && z) {
            t92 t92Var = new t92(4, this, iwbVar, getContext());
            this.U0 = t92Var;
            d1(t92Var);
        }
        boolean z3 = false;
        if (this.v1 == null) {
            l52 l52Var = new l52(this.O0 ? 2 : 0, this, iwbVar, getContext());
            this.v1 = l52Var;
            this.F1[4] = l52Var;
            l52Var.setDelegate(new n22(this));
        }
        int i = 1;
        if (this.I0) {
            this.v1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.k1;
            if (eVar instanceof kw1) {
                TLRPC.Chat chat = ((kw1) eVar).e;
                l52 l52Var2 = this.v1;
                if ((chat == null || we2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                    i = -1;
                }
                l52Var2.setMaxSelectedFiles(i);
            } else {
                this.v1.setMaxSelectedFiles(this.W2);
                l52 l52Var3 = this.v1;
                if (!this.O0 && !this.X0) {
                    z3 = true;
                }
                l52Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        l52 l52Var4 = this.v1;
        l52Var4.r0 = this.O0;
        if (z) {
            d1(l52Var4);
        }
    }

    public final boolean M(CharSequence charSequence) {
        e eVar = this.k1;
        if (!(eVar instanceof kw1)) {
            return false;
        }
        return ChatActivityEnterView.O(this.N2, ((kw1) eVar).a(), eVar, charSequence);
    }

    public final void M0() {
        if (this.E3 == null && r0() > this.T.e && !this.S0 && this.I1 == null && J(this.H1)) {
            int currentItemTop = this.H1.getCurrentItemTop();
            int o0 = o0(this.H1);
            if (currentItemTop == Integer.MAX_VALUE || currentItemTop <= o0) {
                return;
            }
            this.H1.getKeyboardList().B0(currentItemTop - o0, dv7.Y3, t63.h);
        }
    }

    public final void N(int i) {
        int customActionBarColorKey;
        if (this.l3) {
            t22 t22Var = this.I1;
            if (t22Var == null) {
                t22Var = this.H1;
            }
            if ((t22Var instanceof a42) && (customActionBarColorKey = ((a42) t22Var).getCustomActionBarColorKey()) >= 0) {
                this.m3 = nwb.w0(customActionBarColorKey, this.a);
            }
            i = this.m3;
        }
        s45 s45Var = this.J4;
        if (s45Var.b != i) {
            s45Var.a(i);
            o1();
            x12 x12Var = this.e1;
            if (x12Var != null) {
                x12Var.invalidate();
            }
        }
    }

    public final int N0() {
        int i = this.g0;
        int i2 = this.h0;
        if (i <= 0 || i2 <= 0) {
            Configuration configuration = getContext().getResources().getConfiguration();
            i = bm.M(configuration.screenWidthDp);
            i2 = bm.M(configuration.screenHeightDp);
        }
        return bm.M(Math.min(i, i2) >= bm.M(600.0f) ? 58.0f : i > i2 ? 48.0f : 56.0f);
    }

    public final void O() {
        a22 a22Var = this.C2;
        if (a22Var == null) {
            return;
        }
        int childCount = a22Var.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            a22Var.getChildAt(i2);
        }
        boolean z = this.h3;
        int i3 = z ? nwb.Wg : nwb.j5;
        ny0 ny0Var = this.v2;
        iwb iwbVar = this.a;
        lxb.X(ny0Var, i3, iwbVar);
        int w0 = nwb.w0(z ? nwb.Wg : nwb.j5, iwbVar);
        boolean z2 = (this.X3 && w0 == this.W3) ? false : true;
        this.X3 = true;
        this.W3 = w0;
        t7 t7Var = this.q2;
        if (z2) {
            t7Var.setIconColor(w0);
        }
        nwb.C1(nwb.w0(z ? nwb.Xg : nwb.I5, iwbVar), t7Var.getBackground());
        int i4 = nwb.E8;
        t7Var.O(nwb.w0(i4, iwbVar), false);
        t7Var.O(nwb.w0(i4, iwbVar), true);
        t7Var.I(nwb.w0(nwb.G8, iwbVar));
        t7 t7Var2 = this.s2;
        if (t7Var2 != null && z2) {
            t7Var2.setIconColor(w0);
        }
        t7 t7Var3 = this.u2;
        if (t7Var3 != null) {
            if (z2) {
                t7Var3.setIconColor(w0);
            }
            nwb.C1(nwb.w0(z ? nwb.Xg : nwb.I5, iwbVar), t7Var3.getBackground());
        }
        c22 c22Var = this.N1;
        iwb iwbVar2 = c22Var.M;
        rw3 rw3Var = c22Var.a;
        int i5 = c22Var.L;
        if (i5 == 0) {
            rw3Var.setHintTextColor(nwb.w0(nwb.H6, iwbVar2));
            int i6 = nwb.G6;
            rw3Var.setCursorColor(nwb.w0(i6, iwbVar2));
            rw3Var.setTextColor(nwb.w0(i6, iwbVar2));
        } else if (i5 == 2 || i5 == 3) {
            rw3Var.setHintTextColor(-1929379841);
            rw3Var.setTextColor(-1);
            rw3Var.setCursorColor(-1);
            rw3Var.setHandlesColor(-1);
            rw3Var.setHighlightColor(822083583);
            rw3Var.E = -1;
        } else {
            rw3Var.setHintTextColor(nwb.w0(nwb.t5, iwbVar2));
            rw3Var.setTextColor(nwb.w0(nwb.j5, iwbVar2));
        }
        c22Var.c.setColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.Oe, iwbVar2), PorterDuff.Mode.MULTIPLY));
        sw3 sw3Var = c22Var.d;
        if (sw3Var != null) {
            sw3Var.updateColors();
        }
        lxb.l(a22Var, 21, nwb.A5, iwbVar);
        int i7 = z ? nwb.Wg : nwb.j5;
        a aVar = this.g2;
        lxb.l(aVar, 1, i7, iwbVar);
        lxb.l(aVar, 3, z ? nwb.Xg : nwb.I5, iwbVar);
        lxb.l(aVar, 5, z ? nwb.Wg : nwb.j5, iwbVar);
        v1();
        int p0 = p0();
        nwb.C1(p0, this.r);
        this.f4 = p0;
        N(p0);
        this.d.invalidate();
        while (true) {
            t22[] t22VarArr = this.F1;
            if (i >= t22VarArr.length) {
                H();
                return;
            }
            t22 t22Var = t22VarArr[i];
            if (t22Var != null) {
                t22Var.i();
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r2.getSelectedItemsCount() > 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (pa7.d3(r0.k) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(boolean z) {
        boolean z2;
        e eVar = this.k1;
        if (eVar == null || !(eVar instanceof kw1)) {
            return;
        }
        kw1 kw1Var = (kw1) eVar;
        xw3 xw3Var = this.h1 ? this.Y1 : this.N1;
        String obj = xw3Var != null ? xw3Var.getText().toString() : null;
        if (this.L2 == null) {
            t22 t22Var = this.H1;
            z2 = true;
            if (t22Var != null) {
            }
            if (y64.g(this.N2).e(obj, kw1Var.w8) <= 0) {
                pa7 pa7Var = kw1Var.F5;
                if (pa7Var != null) {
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
        o22 o22Var = this.d;
        if (o22Var != null) {
            o22Var.setVisibility(4);
        }
        Object obj = this.z2;
        if (obj != null) {
            this.z2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof fya) {
                ((fya) obj).d();
            }
        }
        K();
        t22 t22Var = this.j4;
        this.j4 = null;
        if (t22Var != null) {
            t22Var.A(false);
        }
        S();
        xta xtaVar = this.h2;
        if (xtaVar != null) {
            xtaVar.w(false);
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
            a42 a42Var = (a42) longSparseArray.valueAt(i);
            if (a42Var != null) {
                ArrayList arrayList = this.n3;
                if (!arrayList.contains(a42Var)) {
                    arrayList.add(a42Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        V();
        int i2 = 1;
        while (true) {
            t22[] t22VarArr = this.F1;
            if (i2 >= t22VarArr.length) {
                break;
            }
            t22 t22Var2 = t22VarArr[i2];
            if (t22Var2 != null) {
                t22Var2.w();
                this.d.removeView(t22VarArr[i2]);
                t22VarArr[i2] = null;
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
            WeakHashMap weakHashMap = aqc.a;
            qpc.c(fragmentView);
        }
    }

    public final void Q() {
        it4.d(this.O1, kwb.C(this.v0.e, this.w0.e, iue.a(this.x0.e), this.V2 ? 0.0f : 1.0f));
    }

    public final void Q0() {
        o22 o22Var;
        K();
        this.L3 = false;
        if (g0() != null) {
            G(0);
        }
        b32 b32Var = this.o3;
        b32Var.a = 0;
        b32Var.b = 0;
        b32Var.c = 0;
        b32Var.d = 0;
        b32Var.e = 0;
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            this.A3 = null;
            valueAnimator.cancel();
        }
        this.z3 = j1(this.H1);
        t22 t22Var = this.u3;
        if (t22Var != null) {
            this.u3 = null;
            t22Var.H();
        }
        this.v3 = false;
        t22 t22Var2 = this.H1;
        if (t22Var2 != null) {
            t22Var2.F();
        }
        t22 t22Var3 = this.I1;
        if (t22Var3 != null && t22Var3 != this.H1) {
            t22Var3.F();
        }
        this.q3 = false;
        this.r3 = false;
        if (this.s3 && (o22Var = this.d) != null) {
            o22Var.removeCallbacks(this.t3);
        }
        this.s3 = false;
        c22 c22Var = this.N1;
        if (c22Var != null && this.G4 != null) {
            l1();
        }
        if (c22Var != null) {
            c22Var.s(false);
            c22Var.e();
        }
        f22 f22Var = this.Y1;
        if (f22Var != null) {
            f22Var.s(false);
            f22Var.e();
        }
    }

    public final void R() {
        h22 h22Var = this.R1;
        z12 z12Var = this.Q1;
        y12 y12Var = this.X1;
        if (y12Var == null || y12Var.getVisibility() != 0 || y12Var.getAlpha() == 0.0f) {
            z12Var.setTranslationY(0.0f);
            h22Var.setAlpha(1.0f);
            return;
        }
        float f = this.s0.e;
        float abs = Math.abs(bm.U1(-1.0f, 1.0f, f));
        h22Var.setAlpha(abs * abs * abs * abs);
        z12Var.setTranslationY(bm.U1(0.0f, ((y12Var.getTranslationY() + y12Var.getTop()) - z12Var.getTop()) + bm.M(8.0f), t63.j.getInterpolation(f)));
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.M2) {
            return false;
        }
        e eVar = this.k1;
        if (eVar instanceof kw1) {
            kw1 kw1Var = (kw1) eVar;
            TLRPC.Chat chat = kw1Var.e;
            if (kw1Var.i() != null || ((we2.T(chat) && chat.megagroup) || !we2.T(chat))) {
                xi7.s1(this.N2).Z3.edit().putBoolean("silent_" + kw1Var.a(), !z).commit();
            }
        }
        if (M(j0().getText())) {
            return true;
        }
        C();
        if (this.x0.f) {
            this.M2 = true;
            this.d3.x0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long k0 = k0();
        t22 t22Var = this.H1;
        return dk.Y(this.N2, k0, f0() + (t22Var != null ? t22Var.getSelectedItemsCount() : 1), new glc() { // from class: s12
            @Override // glc
            public final void a(Object obj) {
                f32 f32Var = f32.this;
                f32Var.M2 = true;
                f32Var.d3.x0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    public final void S() {
        a aVar = this.g2;
        if (aVar.o0) {
            aVar.r(true);
        }
        xta xtaVar = this.h2;
        if (xtaVar == null || !xtaVar.N) {
            return;
        }
        xtaVar.x(true);
    }

    public final void S0(boolean z) {
        e eVar;
        View view = this.P3;
        bm1 bm1Var = this.O3;
        if (view != null) {
            view.removeOnLayoutChangeListener(bm1Var);
            this.P3 = null;
        }
        if (!z || (eVar = this.k1) == null || eVar.getFragmentView() == null) {
            return;
        }
        View fragmentView = eVar.getFragmentView();
        this.P3 = fragmentView;
        fragmentView.addOnLayoutChangeListener(bm1Var);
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
        y12 y12Var;
        ?? r5;
        b22 b22Var;
        if (this.d == null || this.H1 == null || this.c4) {
            return;
        }
        jz jzVar = this.f3;
        jzVar.K = 0;
        RectF rectF = jzVar.A;
        RectF rectF2 = jzVar.y;
        int[] iArr = jzVar.b;
        float[] fArr = jzVar.k;
        jzVar.C = N0();
        fz fzVar = this.b;
        jzVar.a(fzVar.getWidth());
        jzVar.c = fzVar.getHeight();
        jzVar.d = this.d.getWidth();
        jzVar.e = this.d.getHeight();
        boolean z2 = this.l1;
        jzVar.f = z2 ? 0 : this.T.c;
        jzVar.g = this.T.e;
        int i2 = this.w;
        jzVar.h = i2;
        jzVar.i = this.d.getWidth() - i2;
        jzVar.j = q0();
        for (int i3 = 0; i3 < 2; i3++) {
            fArr[i3] = (jzVar.f + iArr[i3]) - jzVar.j;
        }
        t22 t22Var = this.I1;
        boolean z3 = t22Var != null && ((this.H1 instanceof y72) || (t22Var instanceof y72));
        jzVar.r = z3;
        jzVar.s = z3 ? this.i1 : 0.0f;
        z52 z52Var = this.i2;
        jzVar.l = z52Var != null ? z52Var.d : 0.0f;
        jzVar.a(this.g4);
        if (jzVar.m) {
            float f3 = jzVar.p;
            f = (bm.M(78.0f) * jzVar.o) + bh4.A(fArr[1], f3, jzVar.n, f3);
        } else if (jzVar.r) {
            float f4 = fArr[0];
            f = bh4.A(fArr[1], f4, jzVar.s, f4);
        } else {
            f = fArr[0];
        }
        float max = Math.max(f, 0.0f);
        float f5 = jzVar.l;
        jzVar.u = bh4.A(0.0f, max, f5, max) - jzVar.t;
        jzVar.v = 1.0f - f5;
        int i4 = this.f4;
        jzVar.w = i4;
        jzVar.x = Color.alpha(i4) == 255 && !z2;
        int M = bm.M(7.0f);
        rectF2.setEmpty();
        jzVar.z = 0.0f;
        y12 y12Var2 = this.X1;
        if (y12Var2 == null || y12Var2.getVisibility() != 0 || y12Var2.getAlpha() <= 0.0f) {
            i = 0;
            z = 1;
            f2 = 1.0f;
        } else {
            float s0 = s0(jzVar) + y12Var2.getTop();
            float f6 = M;
            i = 0;
            f2 = 1.0f;
            z = 1;
            rectF2.set(y12Var2.getX() + f6, s0 + f6, (y12Var2.getX() + y12Var2.getWidth()) - f6, (s0 + y12Var2.getHeight()) - f6);
            jzVar.z = y12Var2.getAlpha();
        }
        rectF.setEmpty();
        jzVar.B = 0.0f;
        z12 z12Var = this.B2;
        if (z12Var != null) {
            y12Var = y12Var2;
            A(jzVar, z12Var, z12Var.getY(), M, M, z12Var.getAlpha());
        } else {
            y12Var = y12Var2;
        }
        z12 z12Var2 = this.M1;
        if (z12Var2 != null && (b22Var = this.L1) != null && b22Var.getAlpha() > 0.0f) {
            A(jzVar, z12Var2, z12Var2.getY(), M + b22Var.getTop() + ((int) this.Z2), 0, z12Var2.getAlpha() * b22Var.getAlpha());
        }
        z12 z12Var3 = this.Q1;
        if (z12Var3 != null) {
            float f7 = (y12Var == null || y12Var.getVisibility() != 0 || y12Var.getAlpha() == 0.0f) ? 0.0f : this.s0.e;
            if (f7 < f2) {
                A(jzVar, z12Var3, z12Var3.getTop(), 0, 0, (f2 - f7) * z12Var3.getAlpha());
            }
        }
        io ioVar = this.I2;
        if (ioVar != null) {
            int i5 = i;
            A(jzVar, ioVar, ioVar.getY(), i5 == true ? 1 : 0, i, ioVar.getAlpha());
            r5 = i5;
        } else {
            r5 = i;
        }
        jzVar.a((int) this.a0);
        jzVar.D = Math.max(jzVar.f, jzVar.u - bm.M(f2));
        t22 t22Var2 = this.I1;
        if (t22Var2 == null || z52Var == null || z52Var.d != 0.0f) {
            t22Var2 = this.H1;
        }
        float f8 = this.H1.k() ? 0.0f : f2;
        t22 t22Var3 = this.I1;
        if (t22Var3 != null) {
            f8 = bh4.A(t22Var3.k() ? 0.0f : f2, f8, jzVar.m ? jzVar.n : jzVar.r ? jzVar.s : f2, f8);
        }
        float M2 = bm.M(6.0f) + N0() + jzVar.f;
        if (!rectF2.isEmpty()) {
            M2 = bh4.A(rectF2.bottom + bm.M(5.33f), M2, jzVar.z, M2);
        }
        jzVar.E = M2;
        jzVar.F = (t22Var2.l() || z52Var == null || !z52Var.h || !z52Var.g) ? 0.0f : z52Var.d;
        jzVar.G = rectF.isEmpty() ? jzVar.e : rectF.top - bm.M(9.0f);
        jzVar.H = jzVar.B * f8;
        t22 t22Var4 = this.H1;
        t22 t22Var5 = this.I1;
        jzVar.a(iArr[r5]);
        jzVar.a(iArr[z]);
        jzVar.a(jzVar.c);
        jzVar.a(jzVar.d);
        jzVar.a(jzVar.e);
        jzVar.a(jzVar.f);
        jzVar.a(jzVar.g);
        jzVar.a(jzVar.h);
        jzVar.a(jzVar.i);
        jzVar.a(jzVar.j);
        jzVar.a(fArr[r5]);
        jzVar.a(fArr[z]);
        jzVar.a(jzVar.l);
        jzVar.a(jzVar.m ? f2 : 0.0f);
        jzVar.a(jzVar.n);
        jzVar.a(jzVar.o);
        jzVar.a(jzVar.p);
        jzVar.a(jzVar.q);
        jzVar.a(jzVar.r ? f2 : 0.0f);
        jzVar.a(jzVar.s);
        jzVar.a(jzVar.t);
        jzVar.a(jzVar.u);
        jzVar.a(jzVar.v);
        jzVar.a(jzVar.w >>> 16);
        jzVar.a(jzVar.w & 65535);
        jzVar.a(jzVar.x ? f2 : 0.0f);
        jzVar.a(rectF2.left);
        jzVar.a(rectF2.top);
        jzVar.a(rectF2.right);
        jzVar.a(rectF2.bottom);
        jzVar.a(jzVar.z);
        jzVar.a(rectF.left);
        jzVar.a(rectF.top);
        jzVar.a(rectF.right);
        jzVar.a(rectF.bottom);
        jzVar.a(jzVar.B);
        jzVar.a(jzVar.C);
        jzVar.a(jzVar.D);
        jzVar.a(jzVar.E);
        jzVar.a(jzVar.F);
        jzVar.a(jzVar.G);
        jzVar.a(jzVar.H);
        boolean z4 = (t22Var4 == jzVar.M && t22Var5 == jzVar.N && jzVar.K == jzVar.L) ? r5 : z;
        if (!z4) {
            int i6 = r5;
            while (true) {
                if (i6 >= jzVar.K) {
                    break;
                }
                if (Float.compare(jzVar.I[i6], jzVar.J[i6]) != 0) {
                    z4 = z;
                    break;
                }
                i6++;
            }
        }
        float[] fArr2 = jzVar.J;
        jzVar.J = jzVar.I;
        jzVar.I = fArr2;
        jzVar.L = jzVar.K;
        jzVar.M = t22Var4;
        jzVar.N = t22Var5;
        if (z4) {
            jzVar.a++;
            this.c4 = z;
            try {
                I();
            } finally {
                this.c4 = r5;
            }
        }
    }

    public final void T0(boolean z, boolean z2) {
        this.s0.a(z, z2);
        xw3 j0 = j0();
        this.h1 = z;
        xw3 j02 = j0();
        final byte b = 1;
        final boolean z3 = this.M1.getTag() != null;
        t22 t22Var = this.H1;
        final boolean z4 = this.h1 && (t22Var == this.p1 || t22Var == this.w1);
        y12 y12Var = this.X1;
        b22 b22Var = this.L1;
        if (z2) {
            y12Var.setVisibility(z3 ? 0 : 8);
            ViewPropertyAnimator duration = y12Var.animate().alpha((z4 && z3) ? 1.0f : 0.0f).setDuration(320L);
            t63 t63Var = t63.h;
            duration.setInterpolator(t63Var).setUpdateListener(new i12(this, (byte) 4)).withEndAction(new Runnable(this) { // from class: j12
                public final /* synthetic */ f32 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    f32 f32Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                f32Var.L1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                f32Var.X1.setVisibility(8);
                            }
                            f32Var.w1();
                            break;
                    }
                }
            }).start();
            b22Var.setVisibility(0);
            b22Var.animate().translationY((z4 || !z3) ? b22Var.getMeasuredHeight() : 0.0f).alpha((z4 || !z3) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(t63Var).setUpdateListener(new i12(this, r3)).withEndAction(new Runnable(this) { // from class: j12
                public final /* synthetic */ f32 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = r4;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    f32 f32Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                f32Var.L1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                f32Var.X1.setVisibility(8);
                            }
                            f32Var.w1();
                            break;
                    }
                }
            }).start();
        } else {
            y12Var.setVisibility((z4 && z3) ? 0 : 8);
            y12Var.setAlpha((z4 && z3) ? 1.0f : 0.0f);
            w1();
            b22Var.setAlpha((z4 || !z3) ? 0.0f : 1.0f);
            b22Var.setTranslationY((z4 || !z3) ? b22Var.getMeasuredHeight() : 0.0f);
            b22Var.setVisibility((z4 || !z3) ? (byte) 8 : (byte) 0);
        }
        if (j0 != j02) {
            j0.m(true);
            j02.setText(bn.cloneSpans(j0.getText()));
            j02.getEditText().setAllowTextEntitiesIntersection(j0.getEditText().getAllowTextEntitiesIntersection());
            if (j0.getEditText().isFocused()) {
                j02.getEditText().requestFocus();
                j02.getEditText().setSelection(j0.getEditText().getSelectionStart(), j0.getEditText().getSelectionEnd());
            }
        }
        bm.f3(new ds0(this, b));
    }

    public final void U() {
        wc1 wc1Var = new wc1(this, getContext(), this.a1, LaunchActivity.Q(), this.a, (byte) 1);
        this.G4 = wc1Var;
        wc1Var.p(new xu9((Object) this, (byte) 15));
        o22 o22Var = this.d;
        o22Var.addView(this.G4, o22Var.indexOfChild(this.M1), k1f.e(-1, -1, 83));
        wc1 wc1Var2 = this.G4;
        wc1Var2.getAdapter().c = false;
        wc1Var2.getAdapter().d = false;
        wc1Var2.getAdapter().e = false;
        e eVar = this.k1;
        if (eVar instanceof kw1) {
            wc1Var2.getAdapter().n0 = false;
            kw1 kw1Var = (kw1) eVar;
            k77 adapter = wc1Var2.getAdapter();
            kw1Var.i();
            TLRPC.Chat chat = kw1Var.e;
            adapter.getClass();
            adapter.m0 = chat;
            wc1Var2.getAdapter().V(kw1Var.s8);
            wc1Var2.getAdapter().f0 = kw1Var.e != null;
        } else {
            wc1Var2.getAdapter().n0 = true;
            wc1Var2.getAdapter().V(null);
            wc1Var2.getAdapter().f0 = false;
        }
        wc1Var2.getAdapter().g0 = false;
        l1();
    }

    public final void U0(int i, pa7 pa7Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (pa7Var != null && (chatAttachAlertPhotoLayout = this.p1) != null) {
            chatAttachAlertPhotoLayout.o0();
        }
        if (this.L2 == pa7Var && this.K2 == i) {
            return;
        }
        this.L2 = pa7Var;
        if (pa7Var != null && pa7Var.A2()) {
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
            a42 a42Var = (a42) arrayList.get(size);
            if ((a42Var != this.H1 || this.N) && a42Var != this.I1) {
                arrayList.remove(size);
                a42Var.w();
                ViewParent parent = a42Var.getParent();
                o22 o22Var = this.d;
                if (parent == o22Var) {
                    o22Var.removeView(a42Var);
                }
            }
        }
    }

    public final void V0(float f) {
        int i;
        float translationY = this.d.getTranslationY() - this.E1;
        this.E1 = this.d.getHeight() * f;
        this.d.setTranslationY(translationY);
        y52 y52Var = this.C1;
        if (y52Var != null) {
            y52Var.setSendTransitionProgress(f);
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
        o22 o22Var;
        nn0 nn0Var = this.h4;
        if (nn0Var.f == z) {
            bb4 bb4Var = nn0Var.h;
            if (bb4Var != null && bb4Var.h) {
                return;
            }
            if (nn0Var.e == (z ? 1.0f : 0.0f)) {
                return;
            }
        }
        boolean z3 = z2 && (o22Var = this.d) != null && o22Var.isAttachedToWindow();
        this.i4 = !z3;
        try {
            nn0Var.a(z, z3);
        } finally {
            this.i4 = false;
        }
    }

    public final void X() {
        de deVar = this.E4;
        if (deVar != null) {
            this.E4 = null;
            deVar.dismiss();
        }
        x82 x82Var = this.s1;
        if (x82Var != null) {
            de deVar2 = x82Var.x1;
            if (deVar2 != null) {
                x82Var.x1 = null;
                deVar2.dismiss();
            }
            o51 o51Var = x82Var.w1;
            if (o51Var != null && o51Var.isShowing()) {
                o51Var.X();
                o51Var.C0();
            }
        }
        x82 x82Var2 = this.t1;
        if (x82Var2 != null) {
            de deVar3 = x82Var2.x1;
            if (deVar3 != null) {
                x82Var2.x1 = null;
                deVar3.dismiss();
            }
            o51 o51Var2 = x82Var2.w1;
            if (o51Var2 != null && o51Var2.isShowing()) {
                o51Var2.X();
                o51Var2.C0();
            }
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0() && PhotoViewer.r0().b2 == this) {
            PhotoViewer.r0().B(false, true);
        }
        az1 az1Var = this.m1;
        if (az1Var != null) {
            this.m1 = null;
            az1Var.f(false);
        }
        vy0 vy0Var = this.n1;
        if (vy0Var != null) {
            this.n1 = null;
            if (vy0Var.isShowing()) {
                vy0Var.dismiss();
            }
        }
        this.F4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.p0(false);
        }
        c22 c22Var = this.N1;
        if (c22Var != null) {
            bm.w1(c22Var.getEditText());
        }
        f22 f22Var = this.Y1;
        if (f22Var != null) {
            bm.w1(f22Var.getEditText());
        }
        d0();
        if (this.C4 != null) {
            this.C4 = null;
            P0();
        } else {
            p1 p1Var = this.O;
            if (p1Var != null) {
                bm.r(p1Var);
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
            o22 o22Var = this.d;
            byte b = 0;
            animatorSet.playTogether(ObjectAnimator.ofFloat(o22Var, (Property<o22, Float>) View.TRANSLATION_Y, bm.M(10.0f) + (o22Var != null ? o22Var.getMeasuredHeight() : 0)), ObjectAnimator.ofInt(this.f, so.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(t63.g);
            this.y.addListener(new cz(this, b));
            dv7.e().k(dv7.l1, 512);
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
            f32 f32Var = chatAttachAlertPhotoLayout.d;
            chatAttachAlertPhotoLayout.v1 = (f32Var.Z1 == 0 || f32Var.G0) ? false : true;
        }
    }

    public final void Z(t22 t22Var) {
        y72 y72Var = this.w1;
        if (t22Var == y72Var) {
            y72Var.f0 = false;
            ViewPropertyAnimator viewPropertyAnimator = y72Var.d0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                y72Var.d0 = null;
            }
            y72Var.O.setAlpha(0.0f);
            y72Var.V = null;
            x72 x72Var = y72Var.M;
            ArrayList arrayList = x72Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((w72) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    v72 v72Var = (v72) arrayList2.get(i2);
                    vxa vxaVar = v72Var.s;
                    if (vxaVar != null) {
                        vxaVar.b(v72Var.O.z);
                        v72Var.s = null;
                    }
                }
            }
            arrayList.clear();
            x72Var.c.clear();
            x72Var.h = new ArrayList();
            x72Var.d = new HashMap();
            x72Var.requestLayout();
            y72Var.f0();
        }
        t22Var.setVisibility(8);
        if (t22Var != this.p1) {
            ViewParent parent = t22Var.getParent();
            o22 o22Var = this.d;
            if (parent == o22Var) {
                o22Var.removeView(t22Var);
            }
        }
        t22Var.B();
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
            if ((eVar instanceof kw1) && !((kw1) eVar).z()) {
                z2 = true;
                if (this.A4 == z2) {
                    if (z2) {
                        xi7.s1(this.N2).Q1().b();
                    }
                    this.A4 = z2;
                    ImageView imageView = this.C0;
                    imageView.setVisibility(0);
                    ImageView imageView2 = this.E0;
                    imageView2.setVisibility(0);
                    ViewPropertyAnimator scaleY = imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f);
                    t63 t63Var = t63.h;
                    scaleY.setInterpolator(t63Var).setDuration(420L).withEndAction(new p12(this, z2, b2)).start();
                    imageView2.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(t63Var).setDuration(420L).withEndAction(new p12(this, z2, b)).start();
                    if (z2) {
                        sc scVar = this.D0;
                        Objects.requireNonNull(scVar);
                        imageView.postDelayed(new rc(scVar, (byte) 1), 220L);
                        sc scVar2 = this.F0;
                        Objects.requireNonNull(scVar2);
                        imageView2.postDelayed(new rc(scVar2, (byte) 1), 220L);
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

    @Override // qy0
    public final void a() {
        this.H1.K();
        if (this.h2 != null) {
            n0();
        }
        bm.j2(kh6.M0(2131754917, "AccDescrAttachButton"));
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
        if (longSparseArray.get(j) != null && Objects.equals(str, ((a42) longSparseArray.get(j)).getStartCommand())) {
            a42 a42Var = (a42) longSparseArray.get(j);
            if (a42Var.S) {
                a42Var.S = false;
            }
            z3 = true;
            if (longSparseArray.get(j) != null) {
                ((a42) longSparseArray.get(j)).U.setSwipeOffsetAnimationDisallowed(z3);
                e1((t22) longSparseArray.get(j), -j, z2);
                if (z) {
                    a42 a42Var2 = (a42) longSparseArray.get(j);
                    TLRPC.User X1 = xi7.s1(a42Var2.Q).X1(Long.valueOf(a42Var2.L));
                    ArrayList<TLRPC.TL_attachMenuBot> arrayList = dy6.d0(a42Var2.Q).b.bots;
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
                        if (tL_attachMenuBot.bot_id == a42Var2.L) {
                            break;
                        }
                    }
                    if (tL_attachMenuBot != null) {
                        bm.g3(new kz1(a42Var2, tL_attachMenuBot.show_in_side_menu ? tL_attachMenuBot.show_in_attach_menu ? kh6.a0("BotAttachMenuShortcatAddedAttachAndSide", null, 2131753124, X1.first_name) : kh6.a0("BotAttachMenuShortcatAddedSide", null, 2131753123, X1.first_name) : kh6.a0("BotAttachMenuShortcatAddedAttach", null, 2131753125, X1.first_name), (byte) 12), 200L);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        e eVar = this.k1;
        if (eVar instanceof kw1) {
            a42 a42Var3 = new a42(this, this.a, getContext());
            a42 a42Var4 = (a42) longSparseArray.get(j);
            if (a42Var4 != null) {
                ArrayList arrayList2 = this.n3;
                if (!arrayList2.contains(a42Var4)) {
                    arrayList2.add(a42Var4);
                }
            }
            longSparseArray.put(j, a42Var3);
            ((a42) longSparseArray.get(j)).setDelegate(new e22(this, a42Var3, str, j));
            kw1 kw1Var = (kw1) eVar;
            pa7 replyingMessageObject = kw1Var.a0.getReplyingMessageObject();
            a42 a42Var5 = (a42) longSparseArray.get(j);
            long a = kw1Var.a();
            int i2 = replyingMessageObject != null ? replyingMessageObject.k.id : 0;
            long j7 = kw1Var.j7();
            xx0 xx0Var = a42Var5.J;
            int i3 = this.N2;
            a42Var5.Q = i3;
            a42Var5.M = a;
            a42Var5.L = j;
            a42Var5.O = i2;
            a42Var5.P = j7;
            a42Var5.R = str;
            c8 c8Var = a42Var5.a0;
            if (c8Var != null) {
                dy6.d0(i3);
                c8Var.setVisibility(0);
            }
            z3 = true;
            xx0Var.setBotUser(xi7.s1(i3).X1(Long.valueOf(j)));
            xx0Var.p(i3, j);
            TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
            tL_messages_requestWebView.peer = xi7.s1(i3).j1(a);
            tL_messages_requestWebView.bot = xi7.s1(i3).o1(j);
            tL_messages_requestWebView.silent = false;
            tL_messages_requestWebView.platform = "android";
            if (a < 0 && (N0 = xi7.s1(i3).N0(-a)) != null && (peer = N0.default_send_as) != null) {
                tL_messages_requestWebView.send_as = xi7.s1(i3).m1(peer);
                tL_messages_requestWebView.flags |= TLObject.FLAG_13;
            }
            if (str != null) {
                tL_messages_requestWebView.start_param = str;
                tL_messages_requestWebView.flags |= 8;
            }
            if (i2 != 0) {
                qfa.B(i3);
                TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                tL_inputReplyToMessage.reply_to_msg_id = i2;
                tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                if (j7 != 0) {
                    tL_inputReplyToMessage.monoforum_peer_id = xi7.s1(i3).j1(j7);
                    tL_messages_requestWebView.reply_to.flags |= 32;
                }
                tL_messages_requestWebView.flags |= 1;
            } else if (j7 != 0) {
                TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                tL_inputReplyToMonoForum.monoforum_peer_id = xi7.s1(i3).j1(j7);
                tL_messages_requestWebView.flags |= 1;
            }
            JSONObject u = fy0.u(a42Var5.c, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_messages_requestWebView.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_messages_requestWebView.flags |= 4;
            }
            ConnectionsManager.getInstance(i3).sendRequest(tL_messages_requestWebView, new s32(a42Var5, i3, b));
            dv7.f(i3).b(a42Var5, dv7.B1);
            if (longSparseArray.get(j) != null) {
            }
        }
        z3 = true;
        if (longSparseArray.get(j) != null) {
        }
    }

    @Override // qy0
    public final boolean b() {
        return true;
    }

    public final void b0(c cVar) {
        String M0 = kh6.M0(2131752080, null);
        ny0 ny0Var = this.v2;
        ny0Var.setText(M0);
        this.b2 = false;
        this.B2.setVisibility(8);
        this.Z1 = (byte) 1;
        this.G0 = true;
        this.H0 = true;
        this.o1 = false;
        this.K0 = cVar;
        t7 t7Var = this.w2;
        if (t7Var != null) {
            ny0Var.setTranslationY(-bm.M(8.0f));
            t7Var.setVisibility(0);
            t7Var.setClickable(true);
            t7Var.setAlpha(1.0f);
            t7Var.setScaleX(1.0f);
            t7Var.setScaleY(1.0f);
        }
    }

    public final void b1(e eVar) {
        if ((eVar instanceof kw1) && we2.V(((kw1) eVar).e)) {
            new m41(this.y2, this.a).f(xi7.s1(this.N2).n4.s1.f(), new kz1(this, eVar, (byte) 6)).j();
        }
    }

    @Override // iz
    public final void c() {
        d0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            fya fyaVar = this.R3;
            if (fyaVar != null) {
                fyaVar.d();
            }
            AnimatorSet animatorSet2 = this.S3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.y = null;
            this.E = (byte) 0;
        }
    }

    public final void c0(a32 a32Var, boolean z) {
        boolean z2;
        boolean z3 = this.Z1 != 0 || this.c2 || this.G0 || this.O0;
        byte b = 3;
        byte b2 = 2;
        if (z) {
            a32Var.c = kh6.M0(2131753943, null);
            a32Var.d = new ds0(this, b2);
            a32Var.e = (byte) 3;
        } else if (this.x2 || z3) {
            ny0 ny0Var = this.v2;
            a32Var.c = ny0Var != null ? ny0Var.getText() : null;
            if (this.N0 && this.Z1 != 2 && this.x2 && !z3) {
                a32Var.d = new ds0(this, b);
                a32Var.e = (byte) 2;
            }
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        boolean z4 = (z || chatAttachAlertPhotoLayout == null) ? false : true;
        a32Var.g = ((z4 || z) && this.x2 && this.Z1 == 0 && !this.c2) || (z4 && !this.G0 && !this.c2 && (!(this.Z1 == 0 && this.x2) && (this.P2 || this.Q2)));
        if (z4 && this.x2 && this.o1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.u0()) {
                z2 = true;
                a32Var.h = z2;
                a32Var.i = (z4 || !this.H0 || this.w2 == null) ? false : true;
            }
        }
        z2 = false;
        a32Var.h = z2;
        a32Var.i = (z4 || !this.H0 || this.w2 == null) ? false : true;
    }

    public final boolean c1(boolean z, boolean z2) {
        c22 c22Var;
        float f;
        int i;
        t22 t22Var;
        this.t0.a(z, true);
        z12 z12Var = this.M1;
        if (z == (z12Var.getTag() != null)) {
            return false;
        }
        AnimatorSet animatorSet = this.V1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        z12Var.setTag(z ? 1 : null);
        c22 c22Var2 = this.N1;
        if (c22Var2.getEditText().isFocused()) {
            j(c22Var2.getEditText());
        }
        c22Var2.m(true);
        this.Y1.m(true);
        z52 z52Var = this.i2;
        z12 z12Var2 = this.B2;
        z12 z12Var3 = this.Q1;
        if (z) {
            if (!this.O0) {
                z12Var.setVisibility(0);
            }
            z12Var3.setVisibility(0);
        } else if (this.b2 && !z52Var.f) {
            z12Var2.setVisibility(0);
        }
        t22 t22Var2 = this.H1;
        boolean z3 = (t22Var2 == this.p1 || t22Var2 == this.w1) && this.h1;
        y12 y12Var = this.X1;
        b22 b22Var = this.L1;
        h22 h22Var = this.R1;
        if (z2) {
            this.V1 = new AnimatorSet();
            if (z3) {
                y12Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(z12Var, (Property<z12, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(b22Var, (Property<b22, Float>) property, (!z || z3) ? 0.0f : 1.0f));
            if (!z || z3) {
                c22Var = c22Var2;
            } else {
                b22Var.setVisibility(0);
                c22Var = c22Var2;
                arrayList.add(ObjectAnimator.ofFloat(b22Var, (Property<b22, Float>) View.TRANSLATION_Y, 0.0f));
            }
            arrayList.add(ObjectAnimator.ofFloat(y12Var, (Property<y12, Float>) property, (z && z3) ? 1.0f : 0.0f));
            Property property2 = View.SCALE_X;
            arrayList.add(ObjectAnimator.ofFloat(z12Var3, (Property<z12, Float>) property2, z ? 1.0f : 0.2f));
            Property property3 = View.SCALE_Y;
            arrayList.add(ObjectAnimator.ofFloat(z12Var3, (Property<z12, Float>) property3, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(z12Var3, (Property<z12, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(h22Var, (Property<h22, Float>) property2, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(h22Var, (Property<h22, Float>) property3, z ? 1.0f : 0.2f));
            if (z52Var.f) {
                arrayList.add(ObjectAnimator.ofFloat(z12Var, (Property<z12, Float>) View.TRANSLATION_Y, z ? 0.0f : bm.M(48.0f)));
            } else if (this.b2) {
                arrayList.add(ObjectAnimator.ofFloat(z12Var2, (Property<z12, Float>) View.TRANSLATION_Y, z ? bm.M(36.0f) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(z12Var2, (Property<z12, Float>) property, z ? 0.0f : 1.0f));
            }
            byte b = 3;
            if (z3) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new i12(this, b));
                arrayList.add(ofFloat);
            }
            this.V1.playTogether(arrayList);
            this.V1.setInterpolator(new DecelerateInterpolator());
            this.V1.setDuration(180L);
            this.V1.addListener(new y5(this, z, z3, b));
            this.V1.start();
            i = 0;
        } else {
            c22Var = c22Var2;
            z12Var.setAlpha(z ? 1.0f : 0.0f);
            b22Var.setAlpha((z && z3) ? 1.0f : 0.0f);
            if (!z || z3) {
                f = 0.0f;
                i = 0;
            } else {
                i = 0;
                b22Var.setVisibility(0);
                f = 0.0f;
                b22Var.setTranslationY(0.0f);
            }
            z12Var3.setScaleX(z ? 1.0f : 0.2f);
            z12Var3.setScaleY(z ? 1.0f : 0.2f);
            z12Var3.setAlpha(z ? 1.0f : f);
            y12Var.setVisibility((z && z3) ? i : 8);
            y12Var.setAlpha((z && z3) ? 1.0f : f);
            h22Var.setScaleX(z ? 1.0f : 0.2f);
            h22Var.setScaleY(z ? 1.0f : 0.2f);
            if (z52Var.f) {
                z12Var.setTranslationY(z ? f : bm.M(48.0f));
            } else if (this.b2 && ((t22Var = this.H1) == null || t22Var.X())) {
                z12Var2.setTranslationY(z ? bm.M(84.0f) : f);
            }
            if (!z) {
                z12Var.setVisibility(4);
                z12Var3.setVisibility(4);
            }
            if (z3) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.H1.getSelectedItemsCount());
        }
        h22Var.g(i, z2);
        h22Var.i(f0() + this.H1.getSelectedItemsCount(), this.L2 != null ? 0L : xi7.s1(this.N2).M1(k0()), true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c22Var.getLayoutParams();
        int max = Math.max(bm.M(48.0f), h22Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            c22Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override // iz
    public void d() {
        z22 z22Var = this.d3;
        if (z22Var == null || this.B4) {
            this.C4 = null;
            P0();
        } else {
            p1 p1Var = new p1(this, (byte) 16);
            this.C4 = p1Var;
            z22Var.l(p1Var);
        }
    }

    public final void d0() {
        t22 t22Var;
        if (this.E == 1) {
            jz jzVar = this.f3;
            float f = jzVar.t;
            fya fyaVar = this.R3;
            if (fyaVar != null) {
                this.R3 = null;
                fyaVar.d();
            }
            AnimatorSet animatorSet = this.S3;
            if (animatorSet != null) {
                this.S3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            l22 l22Var = this.Q3;
            l22Var.getClass();
            l22Var.a(this, valueOf);
            this.E = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            yo1 yo1Var = this.T3;
            this.T3 = null;
            if (yo1Var != null) {
                yo1Var.run();
            }
            this.B2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.U3;
            if (valueAnimator != null) {
                this.U3 = null;
                valueAnimator.cancel();
            }
            if (f <= 0.0f || (t22Var = this.H1) == null) {
                jzVar.t = 0.0f;
                t22 t22Var2 = this.H1;
                if (t22Var2 != null) {
                    t22Var2.setTranslationY(0.0f);
                    return;
                }
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
            ofFloat.addUpdateListener(new fl(this, t22Var, (byte) 7));
            ofFloat.addListener(new v5(this, t22Var, (byte) 15));
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(t63.f);
            this.U3 = ofFloat;
            ofFloat.start();
        }
    }

    public final void d1(t22 t22Var) {
        long j = this.f2;
        t92 t92Var = this.U0;
        if (t22Var == t92Var) {
            j = t92Var.L;
        } else if (t22Var == this.p1) {
            j = 1;
        } else if (t22Var == this.r1) {
            j = 3;
        } else if (t22Var == this.v1) {
            j = 4;
        } else if (t22Var == this.q1) {
            j = 5;
        } else if (t22Var == this.u1) {
            j = 6;
        } else if (t22Var == this.s1) {
            j = 9;
        } else if (t22Var == this.x1) {
            j = 10;
        } else if (t22Var == this.y1) {
            j = 11;
        } else if (t22Var == this.t1) {
            j = 12;
        } else if (t22Var == this.z1) {
            j = 14;
        } else if (t22Var == this.A1) {
            j = 13;
        } else if (t22Var == this.B1) {
            j = 16;
        } else if (t22Var == this.C1) {
            j = 17;
        }
        e1(t22Var, j, true);
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != dv7.V0 && i != dv7.b5 && i != dv7.H1) {
            if (i == dv7.k5) {
                this.L0 = xi7.s1(njc.t0).H0();
            }
        } else {
            y22 y22Var = this.E2;
            if (y22Var != null) {
                y22Var.f();
            }
        }
    }

    @Override // iz, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        f22 f22Var;
        c22 c22Var;
        if (this.H1.x() || this.N) {
            return;
        }
        t22 t22Var = this.H1;
        y52 y52Var = this.C1;
        byte b = 0;
        boolean z = (t22Var != y52Var || y52Var == null || y52Var.W || y52Var.a1 == null) ? false : true;
        this.D1 = z;
        if (!z && (c22Var = this.N1) != null) {
            j(c22Var.getEditText());
        }
        if (!this.D1 && (f22Var = this.Y1) != null) {
            j(f22Var.getEditText());
        }
        e eVar = this.k1;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        boolean z2 = this.F4;
        byte b2 = 14;
        iwb iwbVar = this.a;
        if (z2 || eVar == null || this.H1.getSelectedItemsCount() <= 0 || this.G0) {
            int i = 0;
            while (true) {
                t22[] t22VarArr = this.F1;
                if (i >= t22VarArr.length) {
                    break;
                }
                t22 t22Var2 = t22VarArr[i];
                if (t22Var2 != null && this.H1 != t22Var2) {
                    t22Var2.x();
                }
                i++;
            }
            bm.r3(this, vo2.o(nwb.w0(nwb.a7, iwbVar), 0), true, new h12(this, b2));
            if (eVar != null) {
                bm.o3(this, eVar.isLightStatusBar());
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
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, eVar.getParentActivity());
        String M0 = kh6.M0(2131751357, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131751358, null);
        alertDialog$Builder.j(kh6.M0(2131751364, null), new h12(this, b));
        byte b3 = 3;
        alertDialog$Builder.g(kh6.M0(2131752563, null), new h12(this, b3));
        deVar.setOnCancelListener(new lt0(this, b3));
        deVar.O = new o1(this, b2);
        this.E4 = deVar;
        deVar.show();
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            lxb.X(textView, nwb.q7, iwbVar);
        }
    }

    public final void e0(EditTextBoldCursor editTextBoldCursor, boolean z, int i) {
        if (this.N) {
            return;
        }
        if (!editTextBoldCursor.isFocusable() || !editTextBoldCursor.isShown()) {
            if (i > 0) {
                bm.g3(new zt1((Object) this, (Object) editTextBoldCursor, z, i, (byte) 1), 50L);
                return;
            } else {
                this.A2 = false;
                return;
            }
        }
        v(true, false);
        editTextBoldCursor.requestFocus();
        if (z) {
            bm.f3(new kz1(this, editTextBoldCursor, (byte) 7));
        }
    }

    public final void e1(t22 t22Var, long j, boolean z) {
        l72 l72Var;
        l72 l72Var2;
        int i;
        f32 f32Var = this;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (f32Var.z2 == null && f32Var.I1 == null && f32Var.V1 == null) {
            t22 t22Var2 = f32Var.H1;
            if (t22Var2 == t22Var) {
                t22Var2.V();
                return;
            }
            x82 x82Var = f32Var.t1;
            e eVar = f32Var.k1;
            if (t22Var == x82Var && !njc.h(f32Var.N2).p()) {
                new ys8(eVar, 39, false).show();
                return;
            }
            f32Var.w0.a(j == 1, z);
            f32Var.y0.h(Long.valueOf(j), z);
            f32Var.H2 = false;
            f32Var.F2 = false;
            f32Var.J2 = 0.0f;
            f32Var.I2.setVisibility(8);
            RadialProgressView radialProgressView = f32Var.G2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            z12 z12Var = f32Var.B2;
            z12Var.setAlpha(1.0f);
            z12Var.setTranslationY(f32Var.J2);
            int i2 = 0;
            while (true) {
                LongSparseArray longSparseArray = f32Var.G1;
                if (i2 >= longSparseArray.size()) {
                    break;
                }
                ((a42) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
                i2++;
            }
            f32Var.f2 = j;
            a22 a22Var = f32Var.C2;
            int childCount = a22Var.getChildCount();
            int i3 = 0;
            while (i3 < childCount) {
                View childAt = a22Var.getChildAt(i3);
                float f2 = f;
                if (childAt instanceof v22) {
                    ((v22) childAt).b(true);
                } else if (childAt instanceof u22) {
                    ((u22) childAt).a(true);
                }
                i3++;
                f = f2;
            }
            float f3 = f;
            f32Var.I1 = t22Var;
            xta xtaVar = f32Var.h2;
            if (xtaVar != null) {
                xtaVar.w(false);
            }
            z52 z52Var = f32Var.i2;
            if (z52Var.d == f3) {
                f32Var.p1(f32Var.I1);
            }
            boolean z2 = f32Var.I1.q() != 0;
            if (z52Var.g != z2) {
                z52Var.g = z2;
                z52Var.a();
            }
            f32Var.S();
            f32Var.H1.C();
            t22 t22Var3 = f32Var.I1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f32Var.p1;
            if (t22Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            f32Var.I1.T(f32Var.H1);
            f32Var.I1.setVisibility(0);
            f32Var.B(f32Var.I1);
            f32Var.K();
            if (t22Var.getParent() != null) {
                f32Var.d.removeView(f32Var.I1);
            }
            int indexOfChild = f32Var.d.indexOfChild(f32Var.H1);
            if (f32Var.I1.getParent() != f32Var.d) {
                O0(f32Var.I1);
                o22 o22Var = f32Var.d;
                t22 t22Var4 = f32Var.I1;
                if (t22Var4 != f32Var.u1) {
                    indexOfChild++;
                }
                o22Var.addView(t22Var4, indexOfChild, k1f.c(-1.0f, -1));
            }
            ds0 ds0Var = new ds0(f32Var, (byte) 7);
            t22 t22Var5 = f32Var.H1;
            boolean z3 = t22Var5 instanceof y72;
            l22 l22Var = f32Var.j1;
            if (z3 || (f32Var.I1 instanceof y72)) {
                int max = Math.max(f32Var.I1.getWidth(), f32Var.H1.getWidth());
                t22 t22Var6 = f32Var.I1;
                if (t22Var6 instanceof y72) {
                    t22Var6.setTranslationX(max);
                    t22 t22Var7 = f32Var.H1;
                    if ((t22Var7 instanceof ChatAttachAlertPhotoLayout) && (l72Var2 = ((ChatAttachAlertPhotoLayout) t22Var7).e0) != null) {
                        l72Var2.setVisibility(4);
                    }
                } else {
                    f32Var.H1.setTranslationX(-max);
                    t22 t22Var8 = f32Var.I1;
                    if (t22Var8 == chatAttachAlertPhotoLayout && (l72Var = ((ChatAttachAlertPhotoLayout) t22Var8).e0) != null) {
                        l72Var.setVisibility(0);
                    }
                }
                f32Var.I1.setAlpha(1.0f);
                f32Var.H1.setAlpha(1.0f);
                t22 t22Var9 = f32Var.H1;
                if (z) {
                    l22Var.getClass();
                    l22Var.a(t22Var9, valueOf);
                    f32Var.d.getViewTreeObserver().addOnPreDrawListener(new dh1(f32Var, t22Var, ds0Var, (byte) 1));
                } else {
                    t22Var9.E(1.0f);
                    f32Var.I1.E(1.0f);
                    f32Var.H1.u();
                    f32Var.I1.u();
                    f32Var.d.invalidate();
                    t22 t22Var10 = f32Var.H1;
                    Float valueOf2 = Float.valueOf(1.0f);
                    l22Var.getClass();
                    l22Var.a(t22Var10, valueOf2);
                    ds0Var.run();
                }
            } else if (z) {
                AnimatorSet animatorSet = f32Var.p2;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    f32Var.p2 = null;
                }
                f32Var.S0 = false;
                if (z52Var.f) {
                    z52Var.f = false;
                    f32Var.u0.a(false, true);
                    if (f32Var.b2 && f32Var.M1.getTag() == null) {
                        z12Var.setVisibility(0);
                    }
                    if (eVar != null) {
                        bm.o3(f32Var, eVar.isLightStatusBar());
                    }
                }
                f32Var.T();
                jz jzVar = f32Var.f3;
                jzVar.p = Math.max(jzVar.k[0], f3);
                jzVar.q = jzVar.u;
                jzVar.n = f3;
                jzVar.o = f3;
                jzVar.m = true;
                f32Var.I1.setAlpha(f3);
                t22 t22Var11 = f32Var.H1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat(f32Var.H1, l22Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(z52Var, z52.i, z52Var.d, 0.0f));
                animatorSet2.setDuration(180L);
                animatorSet2.setInterpolator(t63.f);
                f32Var = this;
                animatorSet2.addListener(new k22(f32Var, jzVar, ds0Var, t22Var11, (byte) 0));
                f32Var.z2 = animatorSet2;
                t22 t22Var12 = f32Var.H1;
                l22Var.getClass();
                l22Var.a(t22Var12, valueOf);
                animatorSet2.start();
            } else {
                t22Var5.setAlpha(f3);
                ds0Var.run();
                f32Var.u1();
                f32Var.d.invalidate();
            }
            a aVar = f32Var.g2;
            if (aVar != null) {
                boolean z4 = t22Var instanceof a42;
                a42 a42Var = z4 ? (a42) t22Var : null;
                if (a42Var == null || !a42Var.i0) {
                    i = 0;
                    if (f32Var.l3) {
                        f32Var.l3 = false;
                        f32Var.b1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        f32Var.v1();
                        f32Var.B0();
                    }
                } else {
                    int customActionBarColorKey = a42Var.getCustomActionBarColorKey();
                    iwb iwbVar = f32Var.a;
                    int w0 = customActionBarColorKey >= 0 ? nwb.w0(customActionBarColorKey, iwbVar) : a42Var.getCustomActionBarBackground();
                    boolean z5 = a42Var.l0;
                    f32Var.b1 = z5;
                    f32Var.m3 = w0;
                    f32Var.l3 = true;
                    ax0 ax0Var = new ax0();
                    ax0Var.c(ax0Var.a, z5 ? w0 : 0, iwbVar);
                    ax0Var.c(ax0Var.b, z5 ? w0 : 0, iwbVar);
                    aVar.updateColors();
                    ax0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (xtaVar != null) {
                        int a = ax0Var.a(nwb.G6);
                        xtaVar.setTitleColor(a);
                        i = 0;
                        xtaVar.d0(a, false);
                        xtaVar.c0(ax0Var.a(nwb.u8), false);
                        xtaVar.h0();
                    } else {
                        i = 0;
                    }
                    f32Var.N(w0);
                }
                aVar.setForcedMenuWidth((j == 1 || j == 6 || j == 17 || z4) ? bm.M(46.0f) : j == 4 ? bm.M(84.0f) : i);
            }
        }
    }

    public final int f0() {
        ta7 ta7Var;
        ra7 ra7Var;
        e eVar = this.k1;
        if (!(eVar instanceof kw1) || (ta7Var = ((kw1) eVar).x5) == null || (ra7Var = ta7Var.b) == null) {
            return 0;
        }
        return ra7Var.g.size();
    }

    public final void f1(boolean z, Boolean bool) {
        f32 f32Var;
        if (this.s1 == null) {
            f32Var = this;
            x82 x82Var = new x82(f32Var, getContext(), false, this.a, bool);
            f32Var.s1 = x82Var;
            f32Var.F1[1] = x82Var;
            x82Var.setDelegate(new h12(f32Var, (byte) 18));
        } else {
            f32Var = this;
        }
        f32Var.e1(f32Var.s1, 9L, z);
    }

    @Override // iz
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
        z12 z12Var;
        z12 z12Var2;
        z12 z12Var3;
        io ioVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.p3;
        if (viewArr != null || (z12Var = this.M1) == null || (z12Var2 = this.Q1) == null || (z12Var3 = this.B2) == null || (ioVar = this.I2) == null || (radialProgressView = this.G2) == null) {
            return viewArr;
        }
        View[] viewArr2 = {z12Var, z12Var2, z12Var3, ioVar, radialProgressView};
        this.p3 = viewArr2;
        return viewArr2;
    }

    public final void g1(int i) {
        b32 b32Var = this.o3;
        int i2 = b32Var.c - i;
        if (i2 > 0) {
            t22 t22Var = this.H1;
            RecyclerView keyboardList = t22Var != null ? t22Var.getKeyboardList() : null;
            if (keyboardList != null && keyboardList.isShown() && keyboardList.getLayoutManager() != null) {
                i2 = Math.min(i2, Math.max(0, keyboardList.canScrollVertically(1) ? (keyboardList.computeVerticalScrollRange() - keyboardList.computeVerticalScrollOffset()) - keyboardList.computeVerticalScrollExtent() : 0));
            }
            if (i2 > 0) {
                b32Var.c -= i2;
                this.d.requestLayout();
            }
        }
    }

    @Override // iz
    public final ArrayList h() {
        ArrayList<nxb> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            t22[] t22VarArr = this.F1;
            if (i >= t22VarArr.length) {
                arrayList.add(new nxb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.i5));
                return arrayList;
            }
            t22 t22Var = t22VarArr[i];
            if (t22Var != null && (themeDescriptions = t22Var.getThemeDescriptions()) != null) {
                arrayList.addAll(themeDescriptions);
            }
            i++;
        }
    }

    public final TLRPC.Chat h0() {
        e eVar = this.k1;
        return eVar instanceof kw1 ? ((kw1) eVar).e : xi7.s1(this.N2).M0(Long.valueOf(-this.a1));
    }

    public final void h1(boolean z) {
        this.v3 = false;
        t22 t22Var = this.u3;
        if (t22Var != null) {
            this.u3 = null;
            t22Var.H();
        }
        t22 t22Var2 = this.H1;
        if (t22Var2 == null) {
            return;
        }
        this.u3 = t22Var2;
        b32 b32Var = this.o3;
        int i = b32Var.a;
        int i2 = this.b0;
        if (i2 < 0) {
            i2 = this.T.g;
        }
        this.w3 = Math.max(i, Math.max(0, i2 - this.T.e));
        this.x3 = b32Var.a;
        this.y3 = z;
        if ((this.H1 instanceof a42) && !this.H2) {
            this.B2.setVisibility(z ? 8 : 0);
        }
        this.u3.I(z);
    }

    public final float i0() {
        return r3.getMeasuredHeight() - ((1.0f - this.M1.getAlpha()) * (r3.getMeasuredHeight() - bm.M(84.0f)));
    }

    public final void i1() {
        t22 t22Var;
        int i;
        if (this.N1 == null || this.Y1 == null || (t22Var = this.H1) == null) {
            return;
        }
        if (t22Var.getOwnEmojiPanelView() != null) {
            i = this.H1.p() ? this.H1.getOwnEmojiPadding() : 0;
        } else {
            xw3 j0 = j0();
            int emojiPadding = j0.e ? j0.getEmojiPadding() : 0;
            if (j0.N) {
                this.q3 = true;
            }
            i = emojiPadding;
        }
        zy zyVar = this.H;
        if (i <= 0) {
            if (zyVar.w == 0 || this.r3) {
                return;
            }
            this.r3 = true;
            zyVar.i(this.q3 && !this.G);
            return;
        }
        this.q3 = false;
        if (zyVar.w != i || zyVar.s == 1 || this.r3) {
            this.r3 = false;
            zyVar.g(i);
            t0(r0());
        }
    }

    public final xw3 j0() {
        t22 t22Var;
        return (this.h1 && ((t22Var = this.H1) == this.p1 || t22Var == this.w1)) ? this.Y1 : this.N1;
    }

    public final long k0() {
        e eVar = this.k1;
        return eVar instanceof kw1 ? ((kw1) eVar).a() : this.a1;
    }

    public final void k1(boolean z, boolean z2) {
        t22 t22Var;
        this.u0.a(z, z2);
        z52 z52Var = this.i2;
        if (z != z52Var.f) {
            z52Var.f = z;
            AnimatorSet animatorSet = this.p2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.p2 = null;
            }
            z12 z12Var = this.B2;
            if (!z && this.b2 && this.M1.getTag() == null) {
                z12Var.setVisibility(0);
            }
            e eVar = this.k1;
            if (eVar != null) {
                if (z) {
                    bm.o3(this, vo2.h(nwb.w0(this.h3 ? nwb.ih : nwb.h5, this.a)) > 0.699999988079071d);
                } else {
                    bm.o3(this, eVar.isLightStatusBar());
                }
            }
            if (!z2) {
                if (z && this.b2 && ((t22Var = this.H1) == null || t22Var.X())) {
                    z12Var.setVisibility(4);
                }
                z52Var.b(z ? 1.0f : 0.0f);
                return;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.p2 = animatorSet2;
            animatorSet2.setDuration((long) (Math.abs((z ? 1.0f : 0.0f) - z52Var.d) * 180.0f));
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(z52Var, z52.i, z ? 1.0f : 0.0f));
            this.p2.playTogether(arrayList);
            this.p2.addListener(new a8((byte) 15, (Object) this, z));
            this.p2.setInterpolator(t63.g);
            this.p2.setDuration(220L);
            this.p2.start();
        }
    }

    public final int l0() {
        y12 y12Var;
        int N0 = N0() + bm.M(7.0f);
        return (!this.h1 || (y12Var = this.X1) == null || y12Var.getVisibility() != 0 || y12Var.getAlpha() <= 0.0f) ? N0 : bm.X1(y12Var.getAlpha(), N0, y12Var.getMeasuredHeight() + bm.M(11.0f) + bm.M(1.0f) + m0());
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.P1;
        c22 c22Var = this.N1;
        c22Var.getLocationOnScreen(iArr);
        if (this.G4 != null) {
            t22 t22Var = this.H1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if ((t22Var == chatAttachAlertPhotoLayout || t22Var == this.w1) && this.h1) {
                y12 y12Var = this.X1;
                alpha = (y12Var.getAlpha() * y12Var.getMeasuredHeight()) + (y12Var.getY() - this.G4.getTop());
            } else {
                alpha = (-c22Var.getHeight()) - this.o3.a;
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
        return (bm.M(6.0f) + (bm.M(23.0f) + ((N0() / 2) - bm.M(1.0f)))) - bm.M(11.0f);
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
            h22 h22Var = this.R1;
            if (selectedItemsCount == 0) {
                h22Var.g(0, i != 0);
                c1(false, i != 0);
            } else {
                if (c1(true, i != 0) || i == 0) {
                    h22Var.g(selectedItemsCount, i != 0);
                    h22Var.a();
                } else {
                    h22Var.g(selectedItemsCount, true);
                    h22Var.a();
                }
            }
            this.H1.P(selectedItemsCount);
            P(i != 0);
            if (this.H1 == this.p1 && ((this.k1 instanceof kw1) || this.Z1 != 0 || this.c2)) {
                if (selectedItemsCount == 0) {
                    if (!this.x2) {
                        if (this.Z1 == 0) {
                        }
                    }
                    this.x2 = (selectedItemsCount == 0 && this.Z1 == 0 && !this.c2) ? false : true;
                }
            }
            F(true);
            r1(i != 0);
            pa7 pa7Var = this.L2;
            long M1 = (pa7Var == null || pa7Var.q5()) ? xi7.s1(this.N2).M1(k0()) : 0L;
            t22 t22Var = this.H1;
            h22Var.i(f0() + (t22Var != null ? t22Var.getSelectedItemsCount() : 0), M1, true);
            c22 c22Var = this.N1;
            if (c22Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c22Var.getLayoutParams();
                int max = Math.max(bm.M(48.0f), h22Var.l());
                if (marginLayoutParams.rightMargin != max) {
                    marginLayoutParams.rightMargin = max;
                    c22Var.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public final gua n0() {
        if (this.d == null) {
            return null;
        }
        if (this.k2 == null) {
            gua guaVar = new gua(getContext());
            this.k2 = guaVar;
            this.d.addView(guaVar, k1f.c(-1.0f, -1));
        }
        return this.k2;
    }

    public final void n1(float f) {
        int i = 0;
        while (i < 2) {
            xw3 xw3Var = i == 0 ? this.N1 : this.Y1;
            a54 emojiView = xw3Var != null ? xw3Var.getEmojiView() : null;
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

    public final int o0(t22 t22Var) {
        int q0 = (q0() + t22Var.getButtonsHideOffset()) - bm.M(13.0f);
        return t22Var == this.p1 ? Math.min(q0, l0()) : q0;
    }

    public final void o1() {
        e45 e45Var = this.d1;
        if (e45Var != null) {
            e45Var.updateColors();
            e45Var.invalidateSelf();
        }
        e45 e45Var2 = this.c1;
        if (e45Var2 != null) {
            e45Var2.updateColors();
            e45Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g1;
            if (i >= arrayList.size()) {
                return;
            }
            ((e45) arrayList.get(i)).updateColors();
            ((e45) arrayList.get(i)).invalidateSelf();
            i++;
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        xta xtaVar;
        if (this.T0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
                return;
            }
            return;
        }
        if (this.j2 && (xtaVar = this.h2) != null && xtaVar.R()) {
            return;
        }
        a aVar = this.g2;
        if (aVar.o0) {
            aVar.r(true);
            return;
        }
        if (this.H1.r()) {
            return;
        }
        if (j0() == null || !j0().e) {
            super.onBackPressed();
        } else {
            j0().m(true);
        }
    }

    @Override // iz, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.k1;
        if (eVar != null) {
            bm.o3(this, eVar.isLightStatusBar());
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
        iwb iwbVar = this.a;
        if (z) {
            return nwb.w0(nwb.ih, iwbVar);
        }
        boolean b = iwbVar != null ? iwbVar.b() : nwb.I.o();
        Iterator it = this.y0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            rc6 rc6Var = (rc6) it.next();
            long longValue = ((Long) rc6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += rc6Var.c();
            }
        }
        return vo2.f(r2f.a(f, 0.0f, 1.0f), nwb.w0(nwb.h5, iwbVar), nwb.w0(b ? nwb.a7 : nwb.i5, iwbVar));
    }

    public final void p1(t22 t22Var) {
        xta xtaVar;
        boolean z = t22Var == null || t22Var.a0();
        z52 z52Var = this.i2;
        if (z52Var != null && z52Var.h != z) {
            z52Var.h = z;
            z52Var.a();
        }
        if (this.j2 != z) {
            this.j2 = z;
            if (!z && (xtaVar = this.h2) != null) {
                xtaVar.w(false);
            }
            this.g2.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b4  */
    @Override // iz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        float c;
        o22 o22Var;
        float a;
        int i;
        int i2;
        if (this.d == null || g0() == null || this.H1 == null) {
            return;
        }
        zy zyVar = this.H;
        bb4 bb4Var = zyVar.a;
        slc slcVar = zyVar.d;
        float f = (bb4Var.h && zyVar.s != 1 && this.T.g == 0) ? slcVar.d.a : zyVar.w;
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
            c = slcVar.d.a;
        } else {
            if (zyVar.E != null && zyVar.H > 0) {
                float f3 = this.T.g;
                float f4 = zyVar.G;
                if (f3 < f4) {
                    c = Math.max(f4, Math.min(zyVar.w, slcVar.d.a));
                }
            }
            c = zyVar.c();
        }
        this.a0 = c;
        int max2 = Math.max(0, Math.round(c) - this.T.e);
        G(max2);
        n1(c);
        l1();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null && this.H1 == chatAttachAlertPhotoLayout) {
            chatAttachAlertPhotoLayout.k0();
        }
        int max3 = Math.max(0, r0() - this.T.e);
        b32 b32Var = this.o3;
        boolean z2 = b32Var.e == 0 && max3 > 0;
        b32Var.e = max3;
        t22 t22Var = this.H1;
        RecyclerView keyboardList = (max3 <= 0 || !J(t22Var)) ? null : t22Var.getKeyboardList();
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
        if (z2 && this.E3 == null && !this.S0 && this.I1 == null && this.z2 == null && J(t22Var)) {
            int currentItemTop = t22Var.getCurrentItemTop();
            int o0 = o0(t22Var);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                RecyclerView keyboardList2 = t22Var.getKeyboardList();
                keyboardList2.G0();
                this.E3 = keyboardList2;
                this.F3 = currentItemTop;
                this.G3 = o0;
                this.H3 = Math.max(1, max3 - max2);
                this.I3 = max2;
                this.D3 = false;
                t1();
                if (!k() && !zyVar.a.h && Math.abs(this.a0 - r0()) < 1.0f) {
                    int i4 = this.G3;
                    if (currentItemTop <= i4) {
                        this.E3 = null;
                    } else {
                        this.D3 = true;
                        keyboardList2.B0(currentItemTop - i4, dv7.Y3, t63.h);
                    }
                    if (this.u3 != null) {
                        if (!this.y3 || (i = this.w3) <= (i2 = this.x3)) {
                            int i5 = this.w3;
                            a = i5 > 0 ? r2f.a(max2 / i5, 0.0f, 1.0f) : x0() ? 1.0f : 0.0f;
                        } else {
                            a = r2f.a((max2 - i2) / (i - i2), 0.0f, 1.0f);
                        }
                        t22 t22Var2 = this.u3;
                        int i6 = this.b0;
                        if (i6 < 0) {
                            i6 = this.T.g;
                        }
                        t22Var2.G(a, Math.max(0, i6 - this.T.e) - b32Var.a);
                    }
                    int r0 = r0();
                    t0(r0);
                    if (this.v3 && (o22Var = this.d) != null && !o22Var.isLayoutRequested()) {
                        this.d.requestLayout();
                    }
                    if (!k() || Math.abs(c - r0) >= 1.0f) {
                    }
                    t0(r0);
                    if (zyVar.w == 0) {
                        boolean z3 = this.r3;
                        xw3 xw3Var = this.Y1;
                        xw3 xw3Var2 = this.N1;
                        if (z3) {
                            if (xw3Var2 != null) {
                                xw3Var2.e();
                            }
                            if (xw3Var != null) {
                                xw3Var.e();
                            }
                        }
                        int i7 = 0;
                        while (i7 < 2) {
                            xw3 xw3Var3 = i7 == 0 ? xw3Var2 : xw3Var;
                            if (xw3Var3 != null && xw3Var3.getEmojiView() != null && xw3Var3.getEmojiView().getVisibility() != 8 && !xw3Var3.e && !xw3Var3.N) {
                                xw3Var3.k();
                                xw3Var3.getEmojiView().setTranslationY(0.0f);
                            }
                            i7++;
                        }
                    }
                    g1(r0);
                    if (this.G) {
                        int i8 = b32Var.d;
                        int i9 = this.T.g;
                        if (i8 != i9) {
                            b32Var.d = i9;
                            this.d.requestLayout();
                            if ((this.H1 instanceof a42) && !this.H2) {
                                int i10 = 0;
                                while (true) {
                                    LongSparseArray longSparseArray = this.G1;
                                    if (i10 >= longSparseArray.size()) {
                                        break;
                                    }
                                    ((a42) longSparseArray.valueAt(i10)).setMeasureOffsetY(bm.M(84.0f));
                                    i10++;
                                }
                            }
                            t22 t22Var3 = this.H1;
                            if (t22Var3 != null) {
                                View findFocus = t22Var3.findFocus();
                                if (findFocus instanceof EditText) {
                                    findFocus.requestRectangleOnScreen(new Rect(0, 0, findFocus.getWidth(), findFocus.getHeight()), false);
                                }
                            }
                        }
                    }
                    t22 t22Var4 = this.u3;
                    if (t22Var4 != null) {
                        this.u3 = null;
                        t22Var4.H();
                        this.d.requestLayout();
                        return;
                    }
                    return;
                }
            }
        }
        RecyclerView recyclerView2 = this.E3;
        if (recyclerView2 != null && !this.D3) {
            if (t22Var != null && t22Var.getKeyboardList() == recyclerView2 && this.I1 == null && recyclerView2.H) {
                int currentItemTop2 = t22Var.getCurrentItemTop();
                if (currentItemTop2 != Integer.MAX_VALUE) {
                    if (max3 == 0) {
                        int i11 = this.G3;
                        if (currentItemTop2 <= i11) {
                            this.E3 = null;
                        } else {
                            this.D3 = true;
                            recyclerView2.B0(currentItemTop2 - i11, dv7.Y3, t63.h);
                        }
                    } else {
                        float a2 = r2f.a((max2 - this.I3) / this.H3, 0.0f, 1.0f);
                        int round = Math.round(bm.X1(a2, this.F3, this.G3));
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

    public final int q0() {
        y12 y12Var = this.X1;
        return r0 + (y12Var != null ? (int) (y12Var.getAlpha() * y12Var.getMeasuredHeight()) : 0);
    }

    public final void q1(t22 t22Var, int i) {
        int currentItemTop;
        t22 t22Var2;
        if (t22Var == null || (currentItemTop = t22Var.getCurrentItemTop()) == Integer.MAX_VALUE) {
            return;
        }
        boolean z = false;
        if (t22Var == this.H1) {
            this.Y3 = currentItemTop;
            RecyclerView recyclerView = this.E3;
            if (recyclerView != null && (currentItemTop <= this.G3 || (this.D3 && recyclerView.getScrollState() == 0))) {
                this.E3 = null;
                this.D3 = false;
            }
            t1();
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t22Var.getLayoutParams();
        int A = k10.A(11.0f, layoutParams == null ? 0 : layoutParams.topMargin, currentItemTop);
        t22 t22Var3 = this.H1;
        char c = t22Var3 == t22Var ? (char) 0 : (char) 1;
        if ((t22Var3 instanceof y72) || (this.I1 instanceof y72)) {
            Object obj = this.z2;
            if ((obj instanceof fya) && ((fya) obj).f) {
                z = true;
            }
        }
        int[] iArr = this.f3.b;
        if (iArr[c] != A || z) {
            iArr[c] = A;
            this.d.invalidate();
        }
        if (i == 0 || t22Var != (t22Var2 = this.H1)) {
            return;
        }
        RecyclerView keyboardList = t22Var2 != null ? t22Var2.getKeyboardList() : null;
        if (keyboardList == null || keyboardList.getScrollState() == 0 || k() || this.o3.c <= r0()) {
            return;
        }
        g1(r0());
    }

    public final int r0() {
        int i = this.b0;
        if (i < 0) {
            i = this.T.g;
        }
        return Math.max(i, this.H.w);
    }

    public final void r1(boolean z) {
        mn7 mn7Var;
        if (this.p1 == null || (mn7Var = this.r2) == null) {
            return;
        }
        boolean z2 = !ChatAttachAlertPhotoLayout.h0();
        mn7Var.e = z2;
        if (!z) {
            mn7Var.f.a(z2);
        }
        mn7Var.invalidateSelf();
        F(true);
    }

    public final float s0(jz jzVar) {
        float N0 = N0() - ((r0 - bm.M(46.0f)) / 2.0f);
        return Math.max(N0, (jzVar.u - this.X1.getTop()) + bm.U1(bm.X1(this.g4, bm.M(13.0f), m0()) + bm.M(9.0f), N0 - bm.M(1.0f), this.g4));
    }

    public final void s1(boolean z) {
        t22 t22Var = this.p1;
        if (!z) {
            d1(t22Var);
            return;
        }
        if (this.N0) {
            if (this.w1 == null) {
                Context context = getContext();
                iwb iwbVar = this.z0;
                if (iwbVar == null) {
                    iwbVar = this.a;
                }
                y72 y72Var = new y72(this, iwbVar, context);
                y72Var.P = 0.0f;
                y72Var.Q = 0.0f;
                y72Var.R = 0.0f;
                y72Var.S = 0.0f;
                y72Var.T = 0.0f;
                y72Var.U = 0.0f;
                y72Var.V = null;
                y72Var.W = false;
                y72Var.b0 = 0.0f;
                y72Var.f0 = false;
                y72Var.h0 = TLObject.FLAG_31;
                y72Var.i0 = false;
                f32 f32Var = y72Var.d;
                y72Var.j0 = !f32Var.o();
                y72Var.J = iwbVar;
                y72Var.n = true;
                y72Var.setWillNotDraw(false);
                TextView textView = new TextView(context);
                y72Var.O = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = nwb.j5;
                iwb iwbVar2 = y72Var.c;
                lxb.X(textView, i, iwbVar2);
                textView.setText(kh6.M0(2131753943, null));
                textView.setTypeface(bm.o());
                textView.setCompoundDrawablePadding(bm.M(4.0f));
                textView.setPadding(0, 0, bm.M(10.0f), 0);
                textView.setAlpha(0.0f);
                cv cvVar = new cv(y72Var, context, iwbVar2, (byte) 10);
                y72Var.K = cvVar;
                cvVar.setAdapter(new is(y72Var, (byte) 3));
                ra6 ra6Var = new ra6(1, false);
                y72Var.L = ra6Var;
                cvVar.setLayoutManager(ra6Var);
                cvVar.setClipChildren(false);
                cvVar.setClipToPadding(false);
                cvVar.setOverScrollMode(2);
                cvVar.setVerticalScrollBarEnabled(false);
                x72 x72Var = new x72(y72Var, context);
                y72Var.M = x72Var;
                x72Var.setClipToPadding(true);
                x72Var.setClipChildren(true);
                y72Var.addView(cvVar, k1f.c(-1.0f, -1));
                y72Var.setBlur3Capture(cvVar);
                y72Var.e0 = f32Var.p1;
                x72Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y72Var.e0;
                x72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                x72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                x72Var.c();
                UndoView undoView = new UndoView(context, null, false, f32Var.z0);
                y72Var.N = undoView;
                undoView.setEnterOffsetMargin(bm.M(32.0f));
                y72Var.addView(undoView, k1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                y72Var.c0 = context.getResources().getDrawable(R.drawable.play_mini_video);
                this.w1 = y72Var;
                y72Var.bringToFront();
            }
            t22 t22Var2 = this.H1;
            y72 y72Var2 = this.w1;
            if (t22Var2 != y72Var2) {
                t22Var = y72Var2;
            }
            d1(t22Var);
        }
    }

    @Override // iz, android.app.Dialog
    public final void show() {
        super.show();
        this.M2 = false;
        F(true);
        H();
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

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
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
            h22 h22Var = this.R1;
            if (h22Var != null) {
                h22Var.setEphemeralFactor(f);
                h22Var.setSameWidthFactor(f);
                return;
            }
            return;
        }
        if (i == 6) {
            this.g4 = f;
            z52 z52Var = this.i2;
            if (z52Var != null && z52Var.e != f) {
                z52Var.e = f;
                z52Var.a();
            }
            o22 o22Var = this.d;
            if (o22Var != null) {
                o22Var.invalidate();
            }
        }
    }

    public final void t0(int i) {
        b32 b32Var = this.o3;
        if (i > b32Var.c) {
            b32Var.c = i;
            o22 o22Var = this.d;
            if (o22Var != null) {
                o22Var.requestLayout();
            }
        }
    }

    public final void t1() {
        boolean z;
        t22 t22Var = this.H1;
        if (t22Var == null || this.i2 == null || this.Y3 == Integer.MAX_VALUE || this.f3.m) {
            return;
        }
        t22 t22Var2 = this.I1;
        if (t22Var2 == null || !((t22Var instanceof y72) || (t22Var2 instanceof y72))) {
            this.Z3 = q0();
            if (this.E3 == null) {
                if (op9.f(13.0f, q0(), this.Y3) > this.H1.getButtonsHideOffset()) {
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
        xw3 j0;
        this.L3 = true;
        K();
        o22 o22Var = this.d;
        View findFocus = o22Var != null ? o22Var.findFocus() : null;
        if (findFocus != null && this.G) {
            j(findFocus);
        }
        t22 t22Var = this.H1;
        if ((t22Var == null || !t22Var.m()) && (j0 = j0()) != null && j0.e) {
            j0.m(true);
        }
    }

    public final void u1() {
        y12 y12Var = this.X1;
        if (y12Var == null) {
            return;
        }
        y12Var.setTranslationY(s0(this.f3));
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
    /* JADX WARN: Removed duplicated region for block: B:130:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x033e  */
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
        f32 f32Var;
        n54 n54Var;
        l72 l72Var;
        uw4 uw4Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        t22 t22Var;
        t22 t22Var2;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2;
        boolean isShowing = isShowing();
        z52 z52Var = this.i2;
        z12 z12Var = this.B2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = this.p1;
        if (!isShowing) {
            Object obj = this.z2;
            if (obj != null) {
                this.z2 = null;
                if (obj instanceof Animator) {
                    ((Animator) obj).cancel();
                } else if (obj instanceof fya) {
                    ((fya) obj).d();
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
                fya fyaVar = this.R3;
                if (fyaVar != null) {
                    this.R3 = null;
                    fyaVar.d();
                }
                AnimatorSet animatorSet2 = this.S3;
                if (animatorSet2 != null) {
                    this.S3 = null;
                    animatorSet2.cancel();
                }
                t22 t22Var3 = this.I1;
                if (t22Var3 != null) {
                    this.I1 = null;
                    t22 t22Var4 = this.H1;
                    if (t22Var3 == chatAttachAlertPhotoLayout3) {
                        if (t22Var4 != null && t22Var4 != chatAttachAlertPhotoLayout3) {
                            Z(t22Var4);
                        }
                        this.H1 = chatAttachAlertPhotoLayout3;
                        this.s4 = true;
                    } else if (t22Var3 != t22Var4) {
                        Z(t22Var3);
                        if (this.H1 == chatAttachAlertPhotoLayout3) {
                            this.s4 = true;
                        }
                    }
                }
                t22 t22Var5 = this.H1;
                y72 y72Var = this.w1;
                if (t22Var5 == y72Var && y72Var != null) {
                    Z(y72Var);
                    this.H1 = chatAttachAlertPhotoLayout3;
                    this.s4 = true;
                }
                this.i1 = 0.0f;
                t22[] t22VarArr = {chatAttachAlertPhotoLayout3, this.w1};
                for (int i = 0; i < 2; i++) {
                    t22 t22Var6 = t22VarArr[i];
                    if (t22Var6 != null) {
                        t22Var6.setTranslationX(0.0f);
                        t22Var6.setTranslationY(0.0f);
                        t22Var6.setAlpha(1.0f);
                    }
                }
                S();
                xta xtaVar = this.h2;
                if (xtaVar != null) {
                    xtaVar.w(false);
                }
                if (z52Var != null) {
                    z52Var.f = false;
                    z52Var.b(0.0f);
                    if (z52Var.e != 0.0f) {
                        z52Var.e = 0.0f;
                        z52Var.a();
                    }
                }
                this.u0.a(false, false);
                this.g4 = 0.0f;
                t22 t22Var7 = this.j4;
                this.j4 = null;
                if (t22Var7 != null) {
                    t22Var7.A(false);
                }
                this.k4 = null;
                this.l4 = null;
                this.m4 = (byte) 0;
                this.n4 = 0;
                if (this.b2 && z12Var != null) {
                    z12Var.setVisibility(0);
                }
                this.S0 = false;
                this.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                this.Z3 = TLObject.FLAG_31;
                jz jzVar = this.f3;
                jzVar.m = false;
                jzVar.r = false;
                jzVar.n = 0.0f;
                jzVar.o = 0.0f;
                jzVar.s = 0.0f;
                jzVar.t = 0.0f;
                int[] iArr = jzVar.b;
                iArr[0] = 0;
                iArr[1] = 0;
                this.D4 = false;
                this.F4 = false;
                this.i3 = false;
                if (this.H1 == chatAttachAlertPhotoLayout3 && !this.s4) {
                    F(false);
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
        z12Var.setAlpha(1.0f);
        z12Var.setTranslationY(0.0f);
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.G1;
            if (i2 >= longSparseArray.size()) {
                break;
            }
            ((a42) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
            i2++;
        }
        byte b = this.Z1;
        e eVar = this.k1;
        if (b != 2) {
            if (eVar instanceof kw1) {
                kw1 kw1Var = (kw1) eVar;
                chat = kw1Var.e;
                user = kw1Var.i();
            } else {
                long j = this.a1;
                int i3 = this.N2;
                if (j >= 0) {
                    user = xi7.s1(i3).X1(Long.valueOf(this.a1));
                    chat = null;
                } else if (j < 0) {
                    chat = xi7.s1(i3).M0(Long.valueOf(-this.a1));
                    user = null;
                }
            }
            z = eVar instanceof kw1;
            if ((z && this.Z1 != 2) || chat != null || user != null) {
                if (chat != null) {
                    this.P2 = we2.p(chat);
                    this.Q2 = we2.u(chat);
                    this.R2 = we2.o(chat);
                    this.S2 = we2.r(chat);
                    this.T2 = !we2.V(chat) && we2.r(chat);
                    this.U2 = we2.q(chat);
                    this.O2 = we2.l(chat);
                } else {
                    this.S2 = bkc.v(user) || bkc.D(user);
                    this.T2 = !z || ((kw1) eVar).h == null;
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
            c22 c22Var = this.N1;
            if (z || this.Z1 == 2) {
                c22Var.setVisibility(this.X0 ? 0 : 4);
            }
            boolean z3 = this.Q2;
            boolean z4 = this.P2;
            boolean z5 = this.O2;
            f32Var = chatAttachAlertPhotoLayout3.d;
            n54Var = chatAttachAlertPhotoLayout3.T;
            boolean z6 = !z3 || z4;
            chatAttachAlertPhotoLayout3.H0 = z6;
            chatAttachAlertPhotoLayout3.I0 = z3;
            chatAttachAlertPhotoLayout3.J0 = z4;
            chatAttachAlertPhotoLayout3.L0 = z5;
            l72Var = chatAttachAlertPhotoLayout3.e0;
            if (l72Var != null) {
                l72Var.setAlpha(z6 ? 1.0f : 0.2f);
                chatAttachAlertPhotoLayout3.e0.setEnabled(chatAttachAlertPhotoLayout3.H0);
            }
            chatAttachAlertPhotoLayout3.i1 = by4.a().d;
            chatAttachAlertPhotoLayout3.j1 = null;
            bm.r(chatAttachAlertPhotoLayout3.k1);
            if (!((f32Var.k1 instanceof kw1) && f32Var.h0() == null) && f32Var.Z1 == 0) {
                xx4 xx4Var = chatAttachAlertPhotoLayout3.i1;
                chatAttachAlertPhotoLayout3.g1 = xx4Var != null ? xx4Var.e : null;
                if (chatAttachAlertPhotoLayout3.H0) {
                    n54Var.setText(kh6.M0(2131747850, null));
                    n54Var.a(0, 0, 0);
                } else {
                    TLRPC.Chat h0 = f32Var.h0();
                    n54Var.a(R.raw.media_forbidden, dv7.f2, dv7.f2);
                    if (we2.P(7, h0)) {
                        n54Var.setText(kh6.M0(2131749298, null));
                    } else if (bm.E1(h0.banned_rights)) {
                        n54Var.setText(kh6.a0("AttachMediaRestrictedForever", null, 2131753940, new Object[0]));
                    } else {
                        n54Var.setText(kh6.a0("AttachMediaRestricted", null, 2131753941, kh6.v(h0.banned_rights.until_date)));
                    }
                }
            } else {
                xx4 xx4Var2 = chatAttachAlertPhotoLayout3.i1;
                chatAttachAlertPhotoLayout3.g1 = xx4Var2 == null ? null : chatAttachAlertPhotoLayout3.J0() ? xx4Var2.e : xx4Var2.f;
            }
            chatAttachAlertPhotoLayout3.b1 = chatAttachAlertPhotoLayout3.w0();
            chatAttachAlertPhotoLayout3.o0();
            if (!PhotoViewer.r0().V0()) {
                ((SparseArray) ChatAttachAlertPhotoLayout.O1.b).clear();
            }
            chatAttachAlertPhotoLayout3.R0(false);
            chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.O.setText(kh6.M0(2131752196, null));
            chatAttachAlertPhotoLayout3.d.F(true);
            uw4Var = chatAttachAlertPhotoLayout3.g1;
            chatAttachAlertPhotoLayout3.f1 = uw4Var;
            if (uw4Var == null || chatAttachAlertPhotoLayout3.i1 != null) {
                chatAttachAlertPhotoLayout3.m1 = false;
                if (n54Var != null) {
                    n54Var.c();
                }
            }
            chatAttachAlertPhotoLayout3.N0();
            c22Var.m(true);
            this.Y1.m(true);
            this.A2 = false;
            v(false, false);
            if (!this.P0 || this.Q0) {
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                if (this.u1 == null) {
                    l62 l62Var = new l62(this, getContext(), this.a, (this.I0 || this.Q0 || this.V2) ? false : true);
                    this.u1 = l62Var;
                    this.F1[5] = l62Var;
                    j62 j62Var = this.v4;
                    if (j62Var != null) {
                        l62Var.setDelegate(j62Var);
                    } else {
                        l62Var.setDelegate(new h12(this, (byte) 12));
                    }
                }
                this.f2 = 5L;
                t22Var = this.u1;
            } else if (this.O0) {
                L0(false);
                t22Var = this.v1;
                this.f2 = 4L;
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            } else {
                pa7 pa7Var = this.L2;
                if (pa7Var != null) {
                    int i4 = this.K2;
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    if (i4 == -1) {
                        this.b2 = true;
                        if (pa7Var.J3()) {
                            J0(false);
                            t22Var = this.r1;
                            this.f2 = 3L;
                        } else if (this.L2.V2()) {
                            L0(false);
                            t22Var = this.v1;
                            this.f2 = 4L;
                        } else {
                            this.f2 = 1L;
                        }
                    } else {
                        if (i4 == 2) {
                            J0(false);
                            t22Var = this.r1;
                            this.f2 = 3L;
                        } else if (i4 == 1) {
                            L0(false);
                            t22Var = this.v1;
                            this.f2 = 4L;
                        } else {
                            this.f2 = 1L;
                            t22Var = chatAttachAlertPhotoLayout;
                        }
                        this.b2 = false;
                    }
                } else {
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    this.b2 = this.Z1 == 0 && !this.c2;
                    this.f2 = 1L;
                }
                t22Var = chatAttachAlertPhotoLayout;
            }
            z12Var.setVisibility(this.b2 ? 0 : 8);
            if (this.H1 == t22Var || this.s4) {
                S();
                t22Var2 = this.H1;
                if (t22Var2 != t22Var) {
                    this.d.removeView(t22Var2);
                    this.H1.C();
                    this.H1.setVisibility(8);
                    this.H1.B();
                }
                this.s4 = false;
                this.H1 = t22Var;
                this.J = true;
                if (t22Var.getParent() == null) {
                    O0(this.H1);
                    this.d.addView(this.H1, 0, k1f.c(-1.0f, -1));
                }
                t22Var.setAlpha(1.0f);
                t22Var.setVisibility(0);
                t22Var.T(null);
                t22Var.U();
                p1(t22Var);
                z2 = t22Var.q() != 0;
                if (z52Var.g != z2) {
                    z52Var.g = z2;
                    z52Var.a();
                }
                F(false);
                T0(this.h1, false);
                F(true);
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
        z = eVar instanceof kw1;
        if (z) {
            if (chat != null) {
            }
            if (this.H0) {
            }
            if (this.V2) {
            }
            c22 c22Var2 = this.N1;
            if (z) {
            }
            c22Var2.setVisibility(this.X0 ? 0 : 4);
            boolean z32 = this.Q2;
            boolean z42 = this.P2;
            boolean z52 = this.O2;
            f32Var = chatAttachAlertPhotoLayout3.d;
            n54Var = chatAttachAlertPhotoLayout3.T;
            if (z32) {
            }
            chatAttachAlertPhotoLayout3.H0 = z6;
            chatAttachAlertPhotoLayout3.I0 = z32;
            chatAttachAlertPhotoLayout3.J0 = z42;
            chatAttachAlertPhotoLayout3.L0 = z52;
            l72Var = chatAttachAlertPhotoLayout3.e0;
            if (l72Var != null) {
            }
            chatAttachAlertPhotoLayout3.i1 = by4.a().d;
            chatAttachAlertPhotoLayout3.j1 = null;
            bm.r(chatAttachAlertPhotoLayout3.k1);
            if (f32Var.k1 instanceof kw1) {
            }
            xx4 xx4Var3 = chatAttachAlertPhotoLayout3.i1;
            chatAttachAlertPhotoLayout3.g1 = xx4Var3 != null ? xx4Var3.e : null;
            if (chatAttachAlertPhotoLayout3.H0) {
            }
            chatAttachAlertPhotoLayout3.b1 = chatAttachAlertPhotoLayout3.w0();
            chatAttachAlertPhotoLayout3.o0();
            if (!PhotoViewer.r0().V0()) {
            }
            chatAttachAlertPhotoLayout3.R0(false);
            chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.O.setText(kh6.M0(2131752196, null));
            chatAttachAlertPhotoLayout3.d.F(true);
            uw4Var = chatAttachAlertPhotoLayout3.g1;
            chatAttachAlertPhotoLayout3.f1 = uw4Var;
            if (uw4Var == null) {
            }
            chatAttachAlertPhotoLayout3.m1 = false;
            if (n54Var != null) {
            }
            chatAttachAlertPhotoLayout3.N0();
            c22Var2.m(true);
            this.Y1.m(true);
            this.A2 = false;
            v(false, false);
            if (this.P0) {
            }
            chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            if (this.u1 == null) {
            }
            this.f2 = 5L;
            t22Var = this.u1;
            z12Var.setVisibility(this.b2 ? 0 : 8);
            if (this.H1 == t22Var) {
            }
            S();
            t22Var2 = this.H1;
            if (t22Var2 != t22Var) {
            }
            this.s4 = false;
            this.H1 = t22Var;
            this.J = true;
            if (t22Var.getParent() == null) {
            }
            t22Var.setAlpha(1.0f);
            t22Var.setVisibility(0);
            t22Var.T(null);
            t22Var.U();
            p1(t22Var);
            if (t22Var.q() != 0) {
            }
            if (z52Var.g != z2) {
            }
            F(false);
            T0(this.h1, false);
            F(true);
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
        c22 c22Var22 = this.N1;
        if (z) {
        }
        c22Var22.setVisibility(this.X0 ? 0 : 4);
        boolean z322 = this.Q2;
        boolean z422 = this.P2;
        boolean z522 = this.O2;
        f32Var = chatAttachAlertPhotoLayout3.d;
        n54Var = chatAttachAlertPhotoLayout3.T;
        if (z322) {
        }
        chatAttachAlertPhotoLayout3.H0 = z6;
        chatAttachAlertPhotoLayout3.I0 = z322;
        chatAttachAlertPhotoLayout3.J0 = z422;
        chatAttachAlertPhotoLayout3.L0 = z522;
        l72Var = chatAttachAlertPhotoLayout3.e0;
        if (l72Var != null) {
        }
        chatAttachAlertPhotoLayout3.i1 = by4.a().d;
        chatAttachAlertPhotoLayout3.j1 = null;
        bm.r(chatAttachAlertPhotoLayout3.k1);
        if (f32Var.k1 instanceof kw1) {
        }
        xx4 xx4Var32 = chatAttachAlertPhotoLayout3.i1;
        chatAttachAlertPhotoLayout3.g1 = xx4Var32 != null ? xx4Var32.e : null;
        if (chatAttachAlertPhotoLayout3.H0) {
        }
        chatAttachAlertPhotoLayout3.b1 = chatAttachAlertPhotoLayout3.w0();
        chatAttachAlertPhotoLayout3.o0();
        if (!PhotoViewer.r0().V0()) {
        }
        chatAttachAlertPhotoLayout3.R0(false);
        chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.O.setText(kh6.M0(2131752196, null));
        chatAttachAlertPhotoLayout3.d.F(true);
        uw4Var = chatAttachAlertPhotoLayout3.g1;
        chatAttachAlertPhotoLayout3.f1 = uw4Var;
        if (uw4Var == null) {
        }
        chatAttachAlertPhotoLayout3.m1 = false;
        if (n54Var != null) {
        }
        chatAttachAlertPhotoLayout3.N0();
        c22Var22.m(true);
        this.Y1.m(true);
        this.A2 = false;
        v(false, false);
        if (this.P0) {
        }
        chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
        if (this.u1 == null) {
        }
        this.f2 = 5L;
        t22Var = this.u1;
        z12Var.setVisibility(this.b2 ? 0 : 8);
        if (this.H1 == t22Var) {
        }
        S();
        t22Var2 = this.H1;
        if (t22Var2 != t22Var) {
        }
        this.s4 = false;
        this.H1 = t22Var;
        this.J = true;
        if (t22Var.getParent() == null) {
        }
        t22Var.setAlpha(1.0f);
        t22Var.setVisibility(0);
        t22Var.T(null);
        t22Var.U();
        p1(t22Var);
        if (t22Var.q() != 0) {
        }
        if (z52Var.g != z2) {
        }
        F(false);
        T0(this.h1, false);
        F(true);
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
        xta xtaVar = this.h2;
        if (xtaVar == null) {
            return;
        }
        boolean z = this.h3;
        int i = z ? nwb.Wg : nwb.j5;
        iwb iwbVar = this.a;
        int w0 = nwb.w0(i, iwbVar);
        xtaVar.setTitleColor(w0);
        xtaVar.d0(w0, false);
        xtaVar.c0(nwb.w0(z ? nwb.Xg : nwb.I5, iwbVar), false);
        xtaVar.updateColors();
    }

    public final boolean w0() {
        if (!this.h1) {
            return false;
        }
        t22 t22Var = this.H1;
        return t22Var == this.p1 || t22Var == this.w1;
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
        return i > bm.M(20.0f);
    }

    public final boolean y0(View view) {
        t22 t22Var = this.H1;
        return r0() > this.T.e && this.I1 == null && J(t22Var) && t22Var.getKeyboardList() == view;
    }

    public f32(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
