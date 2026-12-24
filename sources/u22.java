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
import org.telegram.tlgen.TLMethod_messages_requestWebView;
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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class u22 extends hz implements tw7, my0, nb4 {
    public final jo A0;
    public c52 A1;
    public boolean A2;
    public ValueAnimator A3;
    public boolean A4;
    public final jo B0;
    public l92 B1;
    public final o12 B2;
    public int B3;
    public boolean B4;
    public final ImageView C0;
    public o52 C1;
    public final p12 C2;
    public int C3;
    public p1 C4;
    public final sc D0;
    public boolean D1;
    public final cc6 D2;
    public boolean D3;
    public boolean D4;
    public final ImageView E0;
    public float E1;
    public final n22 E2;
    public RecyclerView E3;
    public de E4;
    public final sc F0;
    public final i22[] F1;
    public boolean F2;
    public int F3;
    public boolean F4;
    public boolean G0;
    public final LongSparseArray G1;
    public final RadialProgressView G2;
    public int G3;
    public wc1 G4;
    public boolean H0;
    public i22 H1;
    public boolean H2;
    public int H3;
    public final m45 H4;
    public boolean I0;
    public i22 I1;
    public final jo I2;
    public int I3;
    public final p55 I4;
    public int J0;
    public final qm0 J1;
    public float J2;
    public RecyclerView J3;
    public final u55 J4;
    public c K0;
    public final qm0 K1;
    public int K2;
    public final y K3;
    public final sm0 K4;
    public int L0;
    public final q12 L1;
    public fc7 L2;
    public boolean L3;
    public final jc0 L4;
    public int M0;
    public final o12 M1;
    public boolean M2;
    public final int[] M3;
    public int M4;
    public boolean N0;
    public final r12 N1;
    public final int N2;
    public final int[] N3;
    public boolean O0;
    public final ImageView O1;
    public boolean O2;
    public final yl1 O3;
    public boolean P0;
    public final int[] P1;
    public boolean P2;
    public View P3;
    public boolean Q0;
    public final o12 Q1;
    public boolean Q2;
    public final a22 Q3;
    public tu5 R0;
    public final w12 R1;
    public boolean R2;
    public l1b R3;
    public boolean S0;
    public final TextPaint S1;
    public boolean S2;
    public AnimatorSet S3;
    public final n98 T0;
    public final RectF T1;
    public boolean T2;
    public op1 T3;
    public m92 U0;
    public final Paint U1;
    public boolean U2;
    public ValueAnimator U3;
    public vu5 V0;
    public AnimatorSet V1;
    public boolean V2;
    public int V3;
    public boolean W0;
    public long W1;
    public int W2;
    public int W3;
    public boolean X0;
    public final n12 X1;
    public boolean X2;
    public boolean X3;
    public r42 Y0;
    public final u12 Y1;
    public boolean Y2;
    public int Y3;
    public b32 Z0;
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
    public final d55 c1;
    public boolean c2;
    public int c3;
    public boolean c4;
    public final d55 d1;
    public boolean d2;
    public o22 d3;
    public final Paint d4;
    public final m12 e1;
    public final float e2;
    public d82 e3;
    public final ArrayList e4;
    public final Rect f1;
    public long f2;
    public final iz f3;
    public int f4;
    public final ArrayList g1;
    public final a g2;
    public boolean g3;
    public float g4;
    public boolean h1;
    public final dxa h2;
    public final boolean h3;
    public final mn0 h4;
    public float i1;
    public final p52 i2;
    public boolean i3;
    public boolean i4;
    public final a22 j1;
    public boolean j2;
    public final ArrayList j3;
    public i22 j4;
    public final e k1;
    public mxa k2;
    public final Rect k3;
    public CharSequence k4;
    public final boolean l1;
    public final kxa l2;
    public boolean l3;
    public Runnable l4;
    public py1 m1;
    public final kxa m2;
    public int m3;
    public byte m4;
    public ry0 n1;
    public final kxa n2;
    public final ArrayList n3;
    public int n4;
    public boolean o1;
    public final kxa o2;
    public final q22 o3;
    public final RectF o4;
    public final ChatAttachAlertPhotoLayout p1;
    public AnimatorSet p2;
    public View[] p3;
    public final RectF p4;
    public i42 q1;
    public final t7 q2;
    public boolean q3;
    public boolean q4;
    public e32 r1;
    public final ep7 r2;
    public boolean r3;
    public float r4;
    public final mn0 s0;
    public q82 s1;
    public final t7 s2;
    public boolean s3;
    public boolean s4;
    public final mn0 t0;
    public q82 t1;
    public in5 t2;
    public final cs0 t3;
    public boolean t4;
    public final mn0 u0;
    public c62 u1;
    public final t7 u2;
    public i22 u3;
    public boolean u4;
    public final mn0 v0;
    public b52 v1;
    public final jy0 v2;
    public boolean v3;
    public a62 v4;
    public final mn0 w0;
    public q72 w1;
    public final t7 w2;
    public int w3;
    public boolean w4;
    public final mn0 x0;
    public t32 x1;
    public boolean x2;
    public int x3;
    public boolean x4;
    public final ul9 y0;
    public v82 y1;
    public final d22 y2;
    public boolean y3;
    public File y4;
    public xv1 z0;
    public c52 z1;
    public Object z2;
    public float z3;
    public double[] z4;

    public u22(Context context, e eVar, boolean z, boolean z2, boolean z3, final k0c k0cVar) {
        super(context, k0cVar);
        p55 p55Var;
        sm0 sm0Var;
        sm0 sm0Var2;
        y55 y55Var;
        y55 y55Var2;
        m45 m45Var;
        int i;
        int i2;
        a73 a73Var = a73.h;
        this.s0 = new mn0(0, this, a73Var, 380L, false);
        this.t0 = new mn0(1, this, a73Var, 380L, false);
        this.u0 = new mn0(2, this, a73Var, 380L, false);
        this.v0 = new mn0(3, this, a73Var, 380L, false);
        this.w0 = new mn0(4, this, a73Var, 380L, true);
        this.x0 = new mn0(5, this, a73Var, 320L, false);
        ul9 ul9Var = new ul9(new x02(this, (byte) 1), a73Var, 380L);
        this.y0 = ul9Var;
        this.N0 = false;
        this.O0 = false;
        this.P0 = false;
        this.Q0 = false;
        this.f1 = new Rect();
        this.g1 = new ArrayList();
        this.i1 = 0.0f;
        this.j1 = new a22(this, (byte) 0);
        this.o1 = false;
        i22[] i22VarArr = new i22[14];
        this.F1 = i22VarArr;
        this.G1 = new LongSparseArray();
        this.P1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.S1 = textPaint;
        this.T1 = new RectF();
        this.U1 = new Paint(1);
        this.d2 = true;
        this.e2 = 1.0f;
        vx9 vx9Var = new vx9((Object) this, (byte) 22);
        this.j2 = true;
        this.F2 = false;
        this.H2 = false;
        int i3 = znc.t0;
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
        this.f3 = new iz();
        new Paint(1);
        this.i3 = false;
        ArrayList arrayList = new ArrayList();
        this.j3 = arrayList;
        Rect rect = new Rect();
        this.k3 = rect;
        this.n3 = new ArrayList();
        this.o3 = new q22();
        this.t3 = new cs0(this, (byte) 4);
        this.z3 = 1.0f;
        mnd mndVar = new mnd((Object) this, (byte) 18);
        this.K3 = new y(this, (byte) 16);
        this.M3 = new int[2];
        this.N3 = new int[2];
        byte b = 3;
        this.O3 = new yl1(this, b);
        this.Q3 = new a22(this, (byte) 1);
        this.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Z3 = TLObject.FLAG_31;
        this.a4 = new nd(this, b);
        this.d4 = new Paint();
        this.e4 = new ArrayList();
        this.h4 = new mn0(6, this, a73.f, 180L, false);
        this.o4 = new RectF();
        this.p4 = new RectF();
        this.r4 = Float.NaN;
        this.t4 = true;
        this.u4 = false;
        this.D4 = false;
        this.F4 = false;
        u55 u55Var = new u55();
        this.J4 = u55Var;
        u55Var.a(p0c.u0(p0c.X5, this.a));
        this.e.G.add(new v45(u55Var, new x02(this, (byte) 10)));
        if (Build.VERSION.SDK_INT < 31 || !hqa.f()) {
            this.H4 = null;
            p55Var = w55.a;
            this.I4 = p55Var;
            sm0Var = new sm0(u55Var, u55Var, u55Var);
            this.K4 = sm0Var;
            sm0Var2 = new sm0(u55Var, u55Var, u55Var);
            y55Var = null;
            y55Var2 = null;
            m45Var = null;
        } else {
            m45 m45Var2 = new m45();
            this.H4 = m45Var2;
            y55 y55Var3 = new y55(u55Var);
            y55Var3.f = u55Var;
            y55Var3.h = m45Var2.d(2);
            y55Var = new y55(null);
            y55Var.f = u55Var;
            y55Var.h = m45Var2.d(3);
            p55Var = m45Var2.d(1);
            this.I4 = p55Var;
            sm0Var = new sm0(y55Var3, y55Var, u55Var);
            this.K4 = sm0Var;
            sm0Var.k = true;
            int M = nf6.e(262144) ? bm.M(8.0f) : bm.M(48.0f);
            sm0Var.d = M;
            sm0Var.e = M;
            sm0 sm0Var3 = new sm0(y55Var, y55Var, u55Var);
            m45Var = m45Var2;
            sm0Var3.k = true;
            int M2 = bm.M(48.0f);
            sm0Var3.d = M2;
            sm0Var3.e = M2;
            sm0Var2 = sm0Var3;
            y55Var2 = y55Var3;
        }
        p55 p55Var2 = p55Var;
        this.L4 = new jc0(this, (byte) 4);
        this.b4 = new wy(this.s, this.r);
        this.f4 = p0c.u0(p0c.b5, this.a);
        this.h3 = z;
        this.l1 = (eVar instanceof zv1) && eVar.isInBubbleMode();
        this.F = new OvershootInterpolator(0.7f);
        this.k1 = eVar;
        this.x = this;
        xw7.f(i3).b(this, xw7.V0);
        xw7.f(i3).b(this, xw7.e5);
        xw7.f(i3).b(this, xw7.n5);
        xw7.f(i3).b(this, xw7.H1);
        arrayList.add(rect);
        d22 d22Var = new d22(this, context);
        this.y2 = d22Var;
        d22Var.setDelegate(new e22(this));
        this.d = d22Var;
        d22Var.addOnAttachStateChangeListener(new id(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        d22 d22Var2 = this.d;
        int i4 = this.w;
        d22Var2.setPadding(i4, 0, i4, 0);
        a aVar = new a(context, k0cVar);
        this.g2 = aVar;
        aVar.d1 = true;
        aVar.setForcedMenuWidth(bm.M(46.0f));
        aVar.setBackButtonDrawable(new pe0(false));
        int i5 = p0c.d5;
        r1c.l(aVar, 1, i5, k0cVar);
        sm0 sm0Var4 = sm0Var2;
        int i6 = p0c.C5;
        r1c.l(aVar, 3, i6, k0cVar);
        r1c.l(aVar, 5, i5, k0cVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new f22(this, (byte) 0));
        dxa dxaVar = new dxa(context, k0cVar);
        this.h2 = dxaVar;
        sm0 sm0Var5 = sm0Var;
        dxaVar.setBackButtonDrawable(new pe0(false));
        dxaVar.setTitleGlass(true);
        dxaVar.setAlpha(0.0f);
        dxaVar.setVisibility(4);
        dxaVar.setMenuOverlayProvider(new gh0(this, (byte) 1));
        this.i2 = new p52(aVar, dxaVar, vx9Var);
        dxaVar.setActionBarMenuOnItemClick(new f22(this, (byte) 1));
        kxa a = dxaVar.D().a(-100, R.drawable.ic_ab_other);
        this.l2 = a;
        a.setContentDescription(wi6.M0(2131754834, null));
        a.Y(false, false);
        jxa menu = dxaVar.getMenu();
        ep7 ep7Var = new ep7();
        this.r2 = ep7Var;
        menu.getClass();
        kxa b2 = menu.b(-101, 0, null, ep7Var, bm.M(48.0f), null);
        this.m2 = b2;
        b2.setContentDescription(wi6.M0(2131754834, null));
        b2.Y(false, false);
        kxa a2 = dxaVar.getMenu().a(-102, R.drawable.outline_header_search);
        this.n2 = a2;
        a2.setContentDescription(wi6.M0(2131745426, null));
        a2.Y(false, false);
        kxa a3 = dxaVar.getMenu().a(-103, R.drawable.ic_ab_other);
        this.o2 = a3;
        a3.setContentDescription(wi6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        y55 y55Var4 = y55Var;
        t7 t7Var = new t7(context, null, 0, p0c.u0(i5, this.a), false, k0cVar);
        this.q2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(R.drawable.ic_ab_other);
        t7Var.setContentDescription(wi6.M0(2131754834, null));
        t7Var.setVisibility(4);
        t7Var.setAlpha(0.0f);
        t7Var.setScaleX(0.6f);
        t7Var.setScaleY(0.6f);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new x02(this, (byte) 11));
        t7Var.setAdditionalYOffset(bm.M(72.0f));
        t7Var.setTranslationX(bm.M(1.0f));
        tx9 d0 = p0c.d0(p0c.u0(i6, this.a), 6, -1);
        n1c M3 = r1c.M(i6);
        t7Var.setBackground(d0);
        r1c.j(t7Var, d0, null, M3, k0cVar);
        t7 t7Var2 = new t7(context, null, 0, p0c.u0(i5, this.a), false, k0cVar);
        this.s2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(new ep7());
        t7Var2.setContentDescription(wi6.M0(2131754834, null));
        t7Var2.setVisibility(8);
        t7Var2.setAlpha(0.0f);
        t7Var2.setScaleX(0.6f);
        t7Var2.setScaleY(0.6f);
        t7Var2.setAdditionalYOffset(bm.M(72.0f));
        t7Var2.setTranslationX(-bm.M(3.0f));
        tx9 d02 = p0c.d0(p0c.u0(i6, this.a), 6, -1);
        n1c M4 = r1c.M(i6);
        t7Var2.setBackground(d02);
        r1c.j(t7Var2, d02, null, M4, k0cVar);
        final byte b3 = 4;
        t7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: b12
            public final /* synthetic */ u22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p32 p32Var;
                byte b4 = b3;
                u22 u22Var = this.b;
                switch (b4) {
                    case 0:
                        long j = u22Var.f2;
                        if (j < 0 && (p32Var = (p32) u22Var.G1.get(-j)) != null) {
                            vw0 webViewContainer = p32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = u22Var.h1;
                        if (!z4) {
                            u22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = u22Var.h1;
                        if (z5) {
                            u22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        u22Var.H0();
                        break;
                    default:
                        if (u22Var.p1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z6 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = u22Var.p1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.S1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof xv6) {
                                        xv6 xv6Var = (xv6) entry.getValue();
                                        if (xv6Var.d()) {
                                            xv6Var.O = Boolean.valueOf(i0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.Q.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.Q.getChildAt(i7);
                                                if (childAt instanceof li8) {
                                                    li8 li8Var = (li8) childAt;
                                                    if (li8Var.getPhotoEntry() == xv6Var) {
                                                        li8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                hqa.f1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout.X0();
                            }
                            u22Var.r1(true);
                            kxa kxaVar = u22Var.m2;
                            dxa dxaVar2 = u22Var.h2;
                            in5 in5Var = u22Var.t2;
                            if (in5Var != null) {
                                in5Var.f(true);
                            }
                            in5 in5Var2 = new in5(u22Var.getContext(), 1);
                            u22Var.t2 = in5Var2;
                            in5Var2.u(bm.W2(wi6.M0(!i0 ? 2131748501 : 2131748502, null)));
                            u22Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            u22Var.t2.p(1.0f, -((u22Var.d.getWidth() - ((kxaVar.getWidth() / 2.0f) + (kxaVar.getX() + (dxaVar2.getMenu().getTranslationX() + dxaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            u22Var.t2.setTranslationY(((dxaVar2.getTranslationY() + u22Var.f3.f) + u22Var.N0()) - bm.M(54.0f));
                            in5 in5Var3 = u22Var.t2;
                            in5Var3.r0 = new dz1(u22Var, in5Var2, (byte) 3);
                            u22Var.d.addView(in5Var3, o6f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            u22Var.t2.x();
                            break;
                        }
                        break;
                }
            }
        });
        if (eVar != null) {
            i = i5;
            t7 t7Var3 = new t7(context, null, 0, p0c.u0(i5, this.a), false, k0cVar);
            this.u2 = t7Var3;
            t7Var3.setLongClickEnabled(false);
            t7Var3.setIcon(R.drawable.outline_header_search);
            t7Var3.setContentDescription(wi6.M0(2131745426, null));
            t7Var3.setVisibility(4);
            t7Var3.setAlpha(0.0f);
            t7Var3.setTranslationX(-bm.M(42.0f));
            tx9 d03 = p0c.d0(p0c.u0(i6, this.a), 6, -1);
            n1c M5 = r1c.M(i6);
            t7Var3.setBackground(d03);
            r1c.j(t7Var3, d03, null, M5, k0cVar);
            t7Var3.setOnClickListener(new x6((byte) 2, this, z2));
        } else {
            i = i5;
        }
        t7 t7Var4 = new t7(context, null, 0, p0c.u0(i, this.a), false, k0cVar);
        this.w2 = t7Var4;
        t7Var4.setLongClickEnabled(false);
        t7Var4.setIcon(R.drawable.ic_ab_other);
        t7Var4.setContentDescription(wi6.M0(2131754834, null));
        t7Var4.setVisibility(8);
        tx9 d04 = p0c.d0(p0c.u0(i6, this.a), 3, -1);
        n1c M6 = r1c.M(i6);
        t7Var4.setBackground(d04);
        r1c.j(t7Var4, d04, null, M6, k0cVar);
        final byte b4 = 0;
        t7Var4.e(1, R.drawable.msg_addbot, wi6.M0(2131744358, null)).setOnClickListener(new View.OnClickListener(this) { // from class: a12
            public final /* synthetic */ u22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                k0c k0cVar2 = k0cVar;
                final u22 u22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c = 1;
                char c2 = 1;
                switch (b5) {
                    case 0:
                        u22Var.h2.v(true);
                        PhotoViewer s0 = PhotoViewer.s0();
                        e eVar2 = u22Var.k1;
                        s0.U1(null, eVar2, k0cVar2);
                        PhotoViewer.s0().V1(u22Var);
                        PhotoViewer s02 = PhotoViewer.s0();
                        int i7 = u22Var.W2;
                        boolean z4 = u22Var.X2;
                        s02.h = i7;
                        s02.n = z4;
                        if (!u22Var.d3.I()) {
                            bm.x1(eVar2.getFragmentView().findFocus());
                            u22Var.j(u22Var.b.findFocus());
                        }
                        File w = hkb.w(u22Var.N2, "webp");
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
                            zf4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        xv6 xv6Var = new xv6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(xv6Var);
                        PhotoViewer.s0().p1(arrayList2, 0, 11, false, new l12(u22Var, xv6Var), eVar2 instanceof zv1 ? (zv1) eVar2 : null);
                        if (u22Var.H0) {
                            PhotoViewer.s0().V(null, null, true, u22Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        r12 r12Var = u22Var.N1;
                        if (r12Var != null) {
                            pk7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(u22Var.getContext(), k0cVar2);
                            b1Var.l1(r12Var.getText());
                            final char c3 = c2 == true ? 1 : 0;
                            b1Var.a2 = new cqc() { // from class: c12
                                @Override // cqc
                                public final void a(Object obj) {
                                    byte b6 = c3;
                                    u22 u22Var2 = u22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b6) {
                                        case 0:
                                            u12 u12Var = u22Var2.Y1;
                                            u12Var.setText(charSequence);
                                            u12Var.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            r12 r12Var2 = u22Var2.N1;
                                            r12Var2.setText(charSequence);
                                            r12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.j1(u22Var.a1, u22Var.L2 != null, new d12(u22Var, c == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        u12 u12Var = u22Var.Y1;
                        if (u12Var != null) {
                            pk7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(u22Var.getContext(), k0cVar2);
                            b1Var2.l1(u12Var.getText());
                            final Object[] objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new cqc() { // from class: c12
                                @Override // cqc
                                public final void a(Object obj) {
                                    byte b6 = objArr3;
                                    u22 u22Var2 = u22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b6) {
                                        case 0:
                                            u12 u12Var2 = u22Var2.Y1;
                                            u12Var2.setText(charSequence);
                                            u12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            r12 r12Var2 = u22Var2.N1;
                                            r12Var2.setText(charSequence);
                                            r12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.j1(u22Var.a1, u22Var.L2 != null, new d12(u22Var, objArr == true ? 1 : 0));
                            b1Var2.show();
                            break;
                        }
                        break;
                }
            }
        });
        t7Var4.setMenuYOffset(bm.M(-12.0f));
        t7Var4.setAdditionalXOffset(bm.M(12.0f));
        jy0 jy0Var = new jy0((byte) 2, context, this);
        this.v2 = jy0Var;
        jy0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, k0cVar);
        this.p1 = chatAttachAlertPhotoLayout;
        i22VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.H1 = chatAttachAlertPhotoLayout;
        this.f2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, o6f.c(-1.0f, -1));
        m12 m12Var = new m12(this, context, (byte) 0);
        this.e1 = m12Var;
        this.d.addView(m12Var, o6f.g());
        n12 n12Var = new n12(context);
        this.X1 = n12Var;
        this.d.addView(n12Var, o6f.e(-1, -2, 55));
        this.d.addView(aVar, o6f.c(-2.0f, -1));
        this.d.addView(dxaVar, o6f.c(-2.0f, -1));
        o12 o12Var = new o12(this, context, (byte) 0);
        this.B2 = o12Var;
        p12 p12Var = new p12(this, context);
        this.C2 = p12Var;
        p12Var.setClipChildren(true);
        p12Var.setClipToPadding(false);
        n22 n22Var = new n22(this, context);
        this.E2 = n22Var;
        p12Var.setAdapter(n22Var);
        cc6 cc6Var = new cc6(0, false);
        this.D2 = cc6Var;
        p12Var.setLayoutManager(cc6Var);
        p12Var.setVerticalScrollBarEnabled(false);
        p12Var.setHorizontalScrollBarEnabled(false);
        p12Var.setItemAnimator(null);
        p12Var.setLayoutAnimation(null);
        r1c.l(p12Var, 21, p0c.u5, k0cVar);
        p12Var.z2 = true;
        p12Var.setOverScrollMode(2);
        x45 x45Var = this.e;
        sm0Var5.j = x45Var;
        sm0Var4.j = x45Var;
        y55 y55Var5 = y55Var2;
        d55 a4 = oh0.a(x45Var, p55Var2, u55Var, m12Var);
        this.c1 = a4;
        d55 c = oh0.c(this.e, p55Var2, u55Var, m12Var, bm.M(72.0f), bm.M(96.0f), bm.M(80.0f));
        this.d1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        qm0 c2 = sm0Var5.c(o12Var, v7e.g(k0cVar), false);
        c2.s(bm.M(28.0f));
        c2.r(bm.M(7.0f));
        o12Var.setBackground(c2);
        p12Var.setPadding(bm.M(11.0f), bm.M(11.0f), bm.M(11.0f), bm.M(11.0f));
        p12Var.setClipToOutline(true);
        int M7 = bm.M(11.0f);
        float M8 = bm.M(28.0f);
        sj sjVar = svc.a;
        p12Var.setOutlineProvider(new qvc(M7, M8));
        p12Var.setImportantForAccessibility(1);
        o12Var.addView(p12Var, o6f.g());
        this.d.addView(o12Var, o6f.e(-1, 70, 81));
        p12Var.setOnItemClickListener(new l0(this, k0cVar, (byte) 8));
        p12Var.setOnItemLongClickListener(new x02(this, (byte) 2));
        final byte b5 = 0;
        jo joVar = new jo(context, true, false, true);
        this.I2 = joVar;
        joVar.setVisibility(8);
        joVar.setAlpha(0.0f);
        joVar.setGravity(17);
        joVar.setTypeface(bm.o());
        int M9 = bm.M(16.0f);
        joVar.setPadding(M9, 0, M9, 0);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setOnClickListener(new View.OnClickListener(this) { // from class: b12
            public final /* synthetic */ u22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p32 p32Var;
                byte b42 = b5;
                u22 u22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = u22Var.f2;
                        if (j < 0 && (p32Var = (p32) u22Var.G1.get(-j)) != null) {
                            vw0 webViewContainer = p32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = u22Var.h1;
                        if (!z4) {
                            u22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = u22Var.h1;
                        if (z5) {
                            u22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        u22Var.H0();
                        break;
                    default:
                        if (u22Var.p1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z6 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = u22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.S1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof xv6) {
                                        xv6 xv6Var = (xv6) entry.getValue();
                                        if (xv6Var.d()) {
                                            xv6Var.O = Boolean.valueOf(i0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i7);
                                                if (childAt instanceof li8) {
                                                    li8 li8Var = (li8) childAt;
                                                    if (li8Var.getPhotoEntry() == xv6Var) {
                                                        li8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                hqa.f1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            u22Var.r1(true);
                            kxa kxaVar = u22Var.m2;
                            dxa dxaVar2 = u22Var.h2;
                            in5 in5Var = u22Var.t2;
                            if (in5Var != null) {
                                in5Var.f(true);
                            }
                            in5 in5Var2 = new in5(u22Var.getContext(), 1);
                            u22Var.t2 = in5Var2;
                            in5Var2.u(bm.W2(wi6.M0(!i0 ? 2131748501 : 2131748502, null)));
                            u22Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            u22Var.t2.p(1.0f, -((u22Var.d.getWidth() - ((kxaVar.getWidth() / 2.0f) + (kxaVar.getX() + (dxaVar2.getMenu().getTranslationX() + dxaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            u22Var.t2.setTranslationY(((dxaVar2.getTranslationY() + u22Var.f3.f) + u22Var.N0()) - bm.M(54.0f));
                            in5 in5Var3 = u22Var.t2;
                            in5Var3.r0 = new dz1(u22Var, in5Var2, (byte) 3);
                            u22Var.d.addView(in5Var3, o6f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            u22Var.t2.x();
                            break;
                        }
                        break;
                }
            }
        });
        this.d.addView(joVar, o6f.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G2 = radialProgressView;
        radialProgressView.setSize(bm.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, o6f.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.O1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = p0c.t6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        r1c.s(imageView, i7, k0cVar, mode);
        imageView.setImageResource(R.drawable.menu_link_above);
        imageView.setVisibility(8);
        final byte b6 = 1;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: b12
            public final /* synthetic */ u22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p32 p32Var;
                byte b42 = b6;
                u22 u22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = u22Var.f2;
                        if (j < 0 && (p32Var = (p32) u22Var.G1.get(-j)) != null) {
                            vw0 webViewContainer = p32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = u22Var.h1;
                        if (!z4) {
                            u22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = u22Var.h1;
                        if (z5) {
                            u22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        u22Var.H0();
                        break;
                    default:
                        if (u22Var.p1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z6 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = u22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.S1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof xv6) {
                                        xv6 xv6Var = (xv6) entry.getValue();
                                        if (xv6Var.d()) {
                                            xv6Var.O = Boolean.valueOf(i0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof li8) {
                                                    li8 li8Var = (li8) childAt;
                                                    if (li8Var.getPhotoEntry() == xv6Var) {
                                                        li8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                hqa.f1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            u22Var.r1(true);
                            kxa kxaVar = u22Var.m2;
                            dxa dxaVar2 = u22Var.h2;
                            in5 in5Var = u22Var.t2;
                            if (in5Var != null) {
                                in5Var.f(true);
                            }
                            in5 in5Var2 = new in5(u22Var.getContext(), 1);
                            u22Var.t2 = in5Var2;
                            in5Var2.u(bm.W2(wi6.M0(!i0 ? 2131748501 : 2131748502, null)));
                            u22Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            u22Var.t2.p(1.0f, -((u22Var.d.getWidth() - ((kxaVar.getWidth() / 2.0f) + (kxaVar.getX() + (dxaVar2.getMenu().getTranslationX() + dxaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            u22Var.t2.setTranslationY(((dxaVar2.getTranslationY() + u22Var.f3.f) + u22Var.N0()) - bm.M(54.0f));
                            in5 in5Var3 = u22Var.t2;
                            in5Var3.r0 = new dz1(u22Var, in5Var2, (byte) 3);
                            u22Var.d.addView(in5Var3, o6f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            u22Var.t2.x();
                            break;
                        }
                        break;
                }
            }
        });
        o12 o12Var2 = new o12(this, context, b6);
        this.M1 = o12Var2;
        q12 q12Var = new q12(this, context);
        this.L1 = q12Var;
        o12Var2.addView(q12Var, o6f.e(-1, -1, xw7.D1));
        qm0 c3 = sm0Var4.c(d22Var, v7e.o(k0cVar), false);
        this.J1 = c3;
        c3.U = true;
        c3.t(bm.M(29.0f), bm.M(29.0f), 0.0f, 0.0f);
        c3.v(bm.M(32.0f));
        c3.S.g = 0.4f;
        c3.o();
        qm0 c4 = sm0Var5.c(q12Var, v7e.o(k0cVar), false);
        this.K1 = c4;
        c4.s(bm.M(22.0f));
        c4.r(bm.M(7.0f));
        q12Var.setPadding(bm.M(7.0f), bm.M(5.0f), bm.M(7.0f), bm.M(5.0f));
        o12Var2.setWillNotDraw(false);
        o12Var2.setVisibility(4);
        o12Var2.setAlpha(0.0f);
        this.d.addView(o12Var2, o6f.e(-1, -2, 83));
        o12Var2.setOnTouchListener(new s8((byte) 28));
        jo joVar2 = new jo(context, false, false, false);
        this.A0 = joVar2;
        joVar2.setAllowCancel(true);
        joVar2.setScaleProperty(0.6f);
        joVar2.setVisibility(8);
        joVar2.setTextSize(bm.M(15.0f));
        int i8 = p0c.s6;
        r1c.U(joVar2, i8, k0cVar);
        joVar2.setTypeface(bm.o());
        joVar2.setGravity(17);
        q12Var.addView(joVar2, o6f.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.C0 = imageView2;
        sc scVar = new sc(context);
        this.D0 = scVar;
        imageView2.setImageDrawable(scVar);
        imageView2.setScaleType(scaleType);
        int i9 = p0c.Fl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        r1c.s(imageView2, i9, k0cVar, mode2);
        int i10 = p0c.c6;
        tx9 d05 = p0c.d0(p0c.u0(i10, this.a), 1, bm.M(16.0f));
        n1c M10 = r1c.M(i10);
        imageView2.setBackground(d05);
        r1c.j(imageView2, d05, null, M10, k0cVar);
        q12Var.addView(imageView2, o6f.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(wi6.M0(2131755003, null));
        cdf.a(imageView2);
        final byte b7 = 1;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: a12
            public final /* synthetic */ u22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b7;
                k0c k0cVar2 = k0cVar;
                final u22 u22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c5 = 1;
                char c22 = 1;
                switch (b52) {
                    case 0:
                        u22Var.h2.v(true);
                        PhotoViewer s0 = PhotoViewer.s0();
                        e eVar2 = u22Var.k1;
                        s0.U1(null, eVar2, k0cVar2);
                        PhotoViewer.s0().V1(u22Var);
                        PhotoViewer s02 = PhotoViewer.s0();
                        int i72 = u22Var.W2;
                        boolean z4 = u22Var.X2;
                        s02.h = i72;
                        s02.n = z4;
                        if (!u22Var.d3.I()) {
                            bm.x1(eVar2.getFragmentView().findFocus());
                            u22Var.j(u22Var.b.findFocus());
                        }
                        File w = hkb.w(u22Var.N2, "webp");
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
                            zf4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        xv6 xv6Var = new xv6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(xv6Var);
                        PhotoViewer.s0().p1(arrayList2, 0, 11, false, new l12(u22Var, xv6Var), eVar2 instanceof zv1 ? (zv1) eVar2 : null);
                        if (u22Var.H0) {
                            PhotoViewer.s0().V(null, null, true, u22Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        r12 r12Var = u22Var.N1;
                        if (r12Var != null) {
                            pk7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(u22Var.getContext(), k0cVar2);
                            b1Var.l1(r12Var.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            b1Var.a2 = new cqc() { // from class: c12
                                @Override // cqc
                                public final void a(Object obj) {
                                    byte b62 = c32;
                                    u22 u22Var2 = u22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            u12 u12Var2 = u22Var2.Y1;
                                            u12Var2.setText(charSequence);
                                            u12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            r12 r12Var2 = u22Var2.N1;
                                            r12Var2.setText(charSequence);
                                            r12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.j1(u22Var.a1, u22Var.L2 != null, new d12(u22Var, c5 == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        u12 u12Var = u22Var.Y1;
                        if (u12Var != null) {
                            pk7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(u22Var.getContext(), k0cVar2);
                            b1Var2.l1(u12Var.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new cqc() { // from class: c12
                                @Override // cqc
                                public final void a(Object obj) {
                                    byte b62 = objArr3;
                                    u22 u22Var2 = u22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            u12 u12Var2 = u22Var2.Y1;
                                            u12Var2.setText(charSequence);
                                            u12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            r12 r12Var2 = u22Var2.N1;
                                            r12Var2.setText(charSequence);
                                            r12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.j1(u22Var.a1, u22Var.L2 != null, new d12(u22Var, objArr == true ? 1 : 0));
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
        this.L0 = pk7.u1(znc.t0).H0();
        r12 r12Var = new r12(this, context, d22Var, k0cVar);
        this.N1 = r12Var;
        r12Var.K = true;
        r12Var.setKeyboardHost(mndVar);
        r12Var.setHint(wi6.M0(2131754447, "AddCaption"));
        r12Var.v();
        r12Var.getEditText().setLayoutParams(o6f.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        r12Var.getEditText().addTextChangedListener(new s12(this, (byte) 0));
        q12Var.addView(r12Var, o6f.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        q12Var.setClipChildren(false);
        o12Var2.setClipChildren(false);
        r12Var.setClipChildren(false);
        n12Var.setPadding(bm.M(10.0f), bm.M(2.0f), bm.M(10.0f), bm.M(10.0f));
        n12Var.setWillNotDraw(false);
        u12 u12Var = new u12(this, context, d22Var, k0cVar);
        this.Y1 = u12Var;
        u12Var.K = true;
        u12Var.setKeyboardHost(mndVar);
        u12Var.getEditText().addTextChangedListener(new v12(this, eVar));
        u12Var.getEditText().setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
        u12Var.getEditText().setLayoutParams(o6f.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        u12Var.getEditText().setTextSize(1, 17.0f);
        u12Var.getEmojiButton().setLayoutParams(o6f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        u12Var.setHint(wi6.M0(2131754447, "AddCaption"));
        n12Var.addView(u12Var, o6f.e(-1, -2, xw7.D1));
        n12Var.setAlpha(0.0f);
        n12Var.setVisibility(8);
        r12Var.addView(imageView, o6f.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        qm0 c5 = sm0Var5.c(n12Var, v7e.o(k0cVar), false);
        c5.s(bm.M(22.0f));
        c5.r(bm.M(7.0f));
        n12Var.setBackground(c5);
        n12Var.setPadding(bm.M(11.0f), bm.M(9.0f), bm.M(11.0f), bm.M(9.0f));
        jo joVar3 = new jo(context, false, false, false);
        this.B0 = joVar3;
        joVar3.setScaleProperty(0.6f);
        joVar3.setVisibility(8);
        joVar3.setTextSize(bm.M(15.0f));
        r1c.U(joVar3, i8, k0cVar);
        joVar3.setTypeface(bm.o());
        joVar3.setGravity(17);
        joVar3.setAllowCancel(true);
        n12Var.addView(joVar3, o6f.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_link_below);
        r1c.s(imageView3, p0c.Ie, k0cVar, mode);
        u12Var.addView(imageView3, o6f.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        final byte b8 = 2;
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: b12
            public final /* synthetic */ u22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p32 p32Var;
                byte b42 = b8;
                u22 u22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = u22Var.f2;
                        if (j < 0 && (p32Var = (p32) u22Var.G1.get(-j)) != null) {
                            vw0 webViewContainer = p32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = u22Var.h1;
                        if (!z4) {
                            u22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = u22Var.h1;
                        if (z5) {
                            u22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        u22Var.H0();
                        break;
                    default:
                        if (u22Var.p1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z6 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = u22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.S1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof xv6) {
                                        xv6 xv6Var = (xv6) entry.getValue();
                                        if (xv6Var.d()) {
                                            xv6Var.O = Boolean.valueOf(i0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof li8) {
                                                    li8 li8Var = (li8) childAt;
                                                    if (li8Var.getPhotoEntry() == xv6Var) {
                                                        li8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                hqa.f1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            u22Var.r1(true);
                            kxa kxaVar = u22Var.m2;
                            dxa dxaVar2 = u22Var.h2;
                            in5 in5Var = u22Var.t2;
                            if (in5Var != null) {
                                in5Var.f(true);
                            }
                            in5 in5Var2 = new in5(u22Var.getContext(), 1);
                            u22Var.t2 = in5Var2;
                            in5Var2.u(bm.W2(wi6.M0(!i0 ? 2131748501 : 2131748502, null)));
                            u22Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            u22Var.t2.p(1.0f, -((u22Var.d.getWidth() - ((kxaVar.getWidth() / 2.0f) + (kxaVar.getX() + (dxaVar2.getMenu().getTranslationX() + dxaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            u22Var.t2.setTranslationY(((dxaVar2.getTranslationY() + u22Var.f3.f) + u22Var.N0()) - bm.M(54.0f));
                            in5 in5Var3 = u22Var.t2;
                            in5Var3.r0 = new dz1(u22Var, in5Var2, (byte) 3);
                            u22Var.d.addView(in5Var3, o6f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            u22Var.t2.x();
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
        r1c.s(imageView4, i9, k0cVar, mode2);
        tx9 d06 = p0c.d0(p0c.u0(i10, this.a), 1, bm.M(16.0f));
        n1c M11 = r1c.M(i10);
        imageView4.setBackground(d06);
        r1c.j(imageView4, d06, null, M11, k0cVar);
        n12Var.addView(imageView4, o6f.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(wi6.M0(2131755003, null));
        cdf.a(imageView4);
        final byte b9 = 2;
        imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: a12
            public final /* synthetic */ u22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b9;
                k0c k0cVar2 = k0cVar;
                final u22 u22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c52 = 1;
                char c22 = 1;
                switch (b52) {
                    case 0:
                        u22Var.h2.v(true);
                        PhotoViewer s0 = PhotoViewer.s0();
                        e eVar2 = u22Var.k1;
                        s0.U1(null, eVar2, k0cVar2);
                        PhotoViewer.s0().V1(u22Var);
                        PhotoViewer s02 = PhotoViewer.s0();
                        int i72 = u22Var.W2;
                        boolean z4 = u22Var.X2;
                        s02.h = i72;
                        s02.n = z4;
                        if (!u22Var.d3.I()) {
                            bm.x1(eVar2.getFragmentView().findFocus());
                            u22Var.j(u22Var.b.findFocus());
                        }
                        File w = hkb.w(u22Var.N2, "webp");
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
                            zf4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        xv6 xv6Var = new xv6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(xv6Var);
                        PhotoViewer.s0().p1(arrayList2, 0, 11, false, new l12(u22Var, xv6Var), eVar2 instanceof zv1 ? (zv1) eVar2 : null);
                        if (u22Var.H0) {
                            PhotoViewer.s0().V(null, null, true, u22Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        r12 r12Var2 = u22Var.N1;
                        if (r12Var2 != null) {
                            pk7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(u22Var.getContext(), k0cVar2);
                            b1Var.l1(r12Var2.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            b1Var.a2 = new cqc() { // from class: c12
                                @Override // cqc
                                public final void a(Object obj) {
                                    byte b62 = c32;
                                    u22 u22Var2 = u22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            u12 u12Var2 = u22Var2.Y1;
                                            u12Var2.setText(charSequence);
                                            u12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            r12 r12Var22 = u22Var2.N1;
                                            r12Var22.setText(charSequence);
                                            r12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.j1(u22Var.a1, u22Var.L2 != null, new d12(u22Var, c52 == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        u12 u12Var2 = u22Var.Y1;
                        if (u12Var2 != null) {
                            pk7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(u22Var.getContext(), k0cVar2);
                            b1Var2.l1(u12Var2.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new cqc() { // from class: c12
                                @Override // cqc
                                public final void a(Object obj) {
                                    byte b62 = objArr3;
                                    u22 u22Var2 = u22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            u12 u12Var22 = u22Var2.Y1;
                                            u12Var22.setText(charSequence);
                                            u12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            r12 r12Var22 = u22Var2.N1;
                                            r12Var22.setText(charSequence);
                                            r12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.j1(u22Var.a1, u22Var.L2 != null, new d12(u22Var, objArr == true ? 1 : 0));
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
        o12 o12Var3 = new o12(this, context, b9);
        this.Q1 = o12Var3;
        o12Var3.setFocusable(true);
        o12Var3.setFocusableInTouchMode(true);
        o12Var3.setVisibility(4);
        o12Var3.setScaleX(0.2f);
        o12Var3.setScaleY(0.2f);
        o12Var3.setAlpha(0.0f);
        o12Var3.setClipChildren(false);
        o12Var3.setClipToPadding(false);
        this.d.addView(o12Var3, o6f.e(xw7.u1, 50, 85));
        w12 w12Var = new w12(this, k0cVar, context);
        this.R1 = w12Var;
        w12Var.setImportantForAccessibility(2);
        o12Var3.addView(w12Var, o6f.e(-1, -1, xw7.D1));
        w12Var.setTranslationX(this.w);
        int M12 = bm.M(52.0f);
        int M13 = bm.M(38.0f);
        w12Var.L = M12;
        w12Var.M = M13;
        float M14 = bm.M(7.0f);
        float M15 = bm.M(6.0f);
        w12Var.P = M14;
        w12Var.Q = M15;
        w12Var.t0 = true;
        final byte b10 = 3;
        w12Var.setOnClickListener(new View.OnClickListener(this) { // from class: b12
            public final /* synthetic */ u22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p32 p32Var;
                byte b42 = b10;
                u22 u22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = u22Var.f2;
                        if (j < 0 && (p32Var = (p32) u22Var.G1.get(-j)) != null) {
                            vw0 webViewContainer = p32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = u22Var.h1;
                        if (!z4) {
                            u22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = u22Var.h1;
                        if (z5) {
                            u22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        u22Var.H0();
                        break;
                    default:
                        if (u22Var.p1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z6 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = u22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.S1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof xv6) {
                                        xv6 xv6Var = (xv6) entry.getValue();
                                        if (xv6Var.d()) {
                                            xv6Var.O = Boolean.valueOf(i0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof li8) {
                                                    li8 li8Var = (li8) childAt;
                                                    if (li8Var.getPhotoEntry() == xv6Var) {
                                                        li8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                hqa.f1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            u22Var.r1(true);
                            kxa kxaVar = u22Var.m2;
                            dxa dxaVar2 = u22Var.h2;
                            in5 in5Var = u22Var.t2;
                            if (in5Var != null) {
                                in5Var.f(true);
                            }
                            in5 in5Var2 = new in5(u22Var.getContext(), 1);
                            u22Var.t2 = in5Var2;
                            in5Var2.u(bm.W2(wi6.M0(!i0 ? 2131748501 : 2131748502, null)));
                            u22Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            u22Var.t2.p(1.0f, -((u22Var.d.getWidth() - ((kxaVar.getWidth() / 2.0f) + (kxaVar.getX() + (dxaVar2.getMenu().getTranslationX() + dxaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            u22Var.t2.setTranslationY(((dxaVar2.getTranslationY() + u22Var.f3.f) + u22Var.N0()) - bm.M(54.0f));
                            in5 in5Var3 = u22Var.t2;
                            in5Var3.r0 = new dz1(u22Var, in5Var2, (byte) 3);
                            u22Var.d.addView(in5Var3, o6f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            u22Var.t2.x();
                            break;
                        }
                        break;
                }
            }
        });
        w12Var.setOnLongClickListener(new fn1(this, context, k0cVar, eVar, (byte) 1));
        textPaint.setTextSize(bm.M(12.0f));
        textPaint.setTypeface(bm.o());
        m12 m12Var2 = new m12(this, context, (byte) 1);
        m12Var2.setAlpha(0.0f);
        m12Var2.setScaleX(0.2f);
        m12Var2.setScaleY(0.2f);
        if (z) {
            N();
        }
        n98 n98Var = new n98(context);
        this.T0 = n98Var;
        this.d.addView(n98Var, o6f.c(-1.0f, -1));
        vm0 vm0Var = new vm0(k0cVar);
        vm0Var.e = new x02(this, (byte) 4);
        vm0Var.c = new x02(this, (byte) 5);
        vm0Var.d = new x02(this, (byte) 6);
        vm0Var.b = new x02(this, (byte) 7);
        float O = bm.O(3.3333333f);
        float O2 = bm.O(0.6666667f);
        vm0Var.n = O;
        vm0Var.r = O2;
        float O3 = bm.O(1.0f);
        float O4 = bm.O(0.6666667f);
        vm0Var.f = O3;
        vm0Var.h = O4;
        aVar.S(sm0Var5, vm0Var, false);
        dxaVar.a0 = sm0Var5;
        dxaVar.b0 = vm0Var;
        dxaVar.B();
        dxaVar.setMenuGlassColorProvider(v7e.m(k0cVar));
        chatAttachAlertPhotoLayout.Q.getFastScroll().a(sm0Var5, vm0Var);
        if (y55Var5 != null && y55Var4 != null) {
            v55 v55Var = new v55(y55Var5, y55Var4);
            sm0 sm0Var6 = new sm0(v55Var, y55Var4, u55Var);
            sm0Var6.k = true;
            int M16 = bm.M(48.0f);
            sm0Var6.d = M16;
            sm0Var6.e = M16;
            sm0Var6.j = this.e;
            dxaVar.B0 = sm0Var6;
            dxaVar.C0 = v55Var;
        }
        ul9Var.c(1L, false);
        this.e.i(this.d);
        x45 x45Var2 = this.e;
        x45Var2.a = new x02(this, (byte) 8);
        if (m45Var != null) {
            x45Var2.p = new x02(this, (byte) 9);
            ir irVar = x45Var2.q;
            if (irVar == null) {
                irVar = new ir();
                irVar.c = new float[64];
                irVar.d = new float[64];
                i2 = -1;
                irVar.b = -1;
                x45Var2.q = irVar;
            } else {
                i2 = -1;
            }
            irVar.b = i2;
        }
    }

    public static void A(iz izVar, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() != 0 || f2 <= 0.0f) {
            return;
        }
        float f3 = i + f;
        float height = (f + view.getHeight()) - i2;
        boolean isEmpty = izVar.A.isEmpty();
        RectF rectF = izVar.A;
        if (isEmpty) {
            rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
        } else {
            rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
        }
        izVar.B = Math.max(izVar.B, f2);
    }

    public static boolean I(i22 i22Var) {
        return (i22Var == null || i22Var.getImeMode() != 0 || i22Var.getKeyboardList() == null) ? false : true;
    }

    public static void O0(i22 i22Var) {
        if (i22Var != null) {
            int i = r1c.b;
            Object tag = i22Var.getTag(R.id.theme_generation);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            i22Var.setTag(R.id.theme_generation, Integer.valueOf(i));
            try {
                r1c.c0(i22Var, true);
                i22Var.i();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public static float j1(i22 i22Var) {
        return (i22Var == null || i22Var.Z()) ? 1.0f : 0.0f;
    }

    public static boolean z0(TLRPC.User user) {
        return (user == null || moc.D(user) || moc.v(user) || moc.z(user) || moc.C(user.id) || moc.B(user) || moc.u(user) || user.id == 489000 || pk7.L2(user)) ? false : true;
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        o22 o22Var = this.d3;
        if (o22Var == null || this.A2) {
            return;
        }
        boolean I = o22Var.I();
        this.A2 = true;
        bm.h3(new vh7((Object) this, (Object) editTextBoldCursor, z, (byte) 11), I ? 200L : 0L);
    }

    public final void B(i22 i22Var) {
        float j1 = j1(i22Var);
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
        ofFloat.addUpdateListener(new y02(this, (byte) 2));
        ofFloat.addListener(new bz(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(a73.h);
        this.A3 = ofFloat;
        ofFloat.start();
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable == null || this.d == null) {
            return;
        }
        int p0 = p0();
        p0c.A1(p0, drawable);
        this.f4 = p0;
        M(p0);
        E(true);
        this.d.invalidate();
    }

    public final void C() {
        if (i0().a.length() <= 0) {
            return;
        }
        this.H1.c(i0().getText());
    }

    public final void C0() {
        int i = 0;
        while (true) {
            i22[] i22VarArr = this.F1;
            if (i >= i22VarArr.length) {
                break;
            }
            i22 i22Var = i22VarArr[i];
            if (i22Var != null) {
                i22Var.w();
            }
            i++;
        }
        int i2 = this.N2;
        xw7.f(i2).n(this, xw7.V0);
        xw7.f(i2).n(this, xw7.e5);
        xw7.f(i2).n(this, xw7.n5);
        xw7.f(i2).n(this, xw7.H1);
        this.W0 = true;
        r12 r12Var = this.N1;
        if (r12Var != null) {
            r12Var.q();
        }
        u12 u12Var = this.Y1;
        if (u12Var != null) {
            u12Var.q();
        }
    }

    public final void D(iz izVar) {
        dxa dxaVar = this.h2;
        if (dxaVar != null) {
            dxaVar.setTranslationY(izVar.D - izVar.f);
            View backButton = dxaVar.getBackButton();
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = izVar.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                int i = izVar.l > 0.0f ? 0 : 4;
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            dxaVar.setForceSkipTouches(izVar.l < 0.5f);
            if (dxaVar.getDoneButton() != null) {
                dxaVar.Z(1.0f - izVar.l, l0() - bm.M(7.0f), bm.M(7.0f));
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
        i22 i22Var;
        CharSequence charSequence;
        q72 q72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        dxa dxaVar = this.h2;
        if (dxaVar != null) {
            cxa cxaVar = dxaVar.c;
            p52 p52Var = this.i2;
            if (p52Var == null || (i22Var = this.H1) == null) {
                return;
            }
            i22 i22Var2 = this.I1;
            i22 i22Var3 = (i22Var2 == null || p52Var.d != 0.0f) ? i22Var : i22Var2;
            p22 headerSpec = i22Var3.getHeaderSpec();
            i22 i22Var4 = this.j4;
            boolean z2 = i22Var3 != i22Var4 && (i22Var4 == null || (q72Var = this.w1) == null || !((i22Var3 == (chatAttachAlertPhotoLayout = this.p1) && i22Var4 == q72Var) || (i22Var3 == q72Var && i22Var4 == chatAttachAlertPhotoLayout)));
            if (p52Var.d == 0.0f && this.g4 > 0.0f && (headerSpec.c == null || z2 || !i22Var3.a0())) {
                W0(false, z);
                if (this.g4 > 0.0f) {
                    return;
                }
            }
            i22 i22Var5 = this.j4;
            if (i22Var5 != i22Var3) {
                this.j4 = i22Var3;
                if (i22Var5 != null) {
                    i22Var5.B(false);
                }
                i22Var3.B(true);
            }
            boolean z3 = p52Var.d >= 0.5f;
            if (z3 || (charSequence = headerSpec.c) == null) {
                charSequence = headerSpec.a;
            }
            boolean z4 = (z3 || headerSpec.c == null) ? false : true;
            Runnable runnable = z4 ? headerSpec.d : headerSpec.b;
            byte b = runnable == null ? (byte) 0 : z4 ? headerSpec.e : (byte) 1;
            if (!TextUtils.equals(charSequence, this.k4)) {
                this.k4 = charSequence;
                if (!z || dxaVar.getAlpha() <= 0.0f) {
                    dxaVar.setTitle(charSequence);
                } else {
                    boolean z5 = !z3;
                    if (dxaVar.M()) {
                        cxaVar.n = b;
                        cxaVar.f(charSequence, z5, 150L, a73.h);
                        cxaVar.a(0);
                    } else {
                        dxaVar.setTitle(charSequence);
                        dxaVar.d0(b, cxaVar.h);
                    }
                    this.m4 = b;
                }
            }
            if (runnable != this.l4 || b != this.m4) {
                this.l4 = runnable;
                this.m4 = b;
                dxaVar.d0(b, runnable);
            }
            int i = headerSpec.f;
            if (i == 0) {
                i = R.drawable.ic_ab_back;
            }
            int i2 = this.n4;
            if (i != i2) {
                if (i2 == 0 || !z) {
                    dxaVar.setBackButtonImage(i);
                } else {
                    dxaVar.setBackButtonImageAnimated(i);
                }
                this.n4 = i;
            }
            this.l2.Y(headerSpec.g, z);
            this.m2.Y(headerSpec.h, z);
            this.n2.Y(false, z);
            this.o2.Y(headerSpec.i, z);
            if (headerSpec.j) {
                if (dxaVar.getDoneButton() == null) {
                    dxaVar.C(40, wi6.M0(2131751709, null), fxa.b, exa.b);
                    dxaVar.Z(1.0f - this.f3.l, l0() - bm.M(7.0f), bm.M(7.0f));
                }
                dxaVar.getDoneButton().a(headerSpec.k, z);
            } else {
                gxa gxaVar = dxaVar.n;
                if (gxaVar != null) {
                    dxaVar.removeView(gxaVar);
                    dxaVar.n = null;
                    dxaVar.r();
                    dxaVar.requestLayout();
                }
            }
            W0(headerSpec.c != null && i22Var3.a0(), z);
        }
    }

    public final void E0(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r = tL_attachMenuBot != null ? tL_attachMenuBot.short_name : moc.r(user);
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = uz6.e0(this.N2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = wi6.a0("BotRemoveFromMenu", null, 2131752977, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = wi6.M0(2131752976, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        if (tL_attachMenuBot == null) {
            a0 = wi6.a0("BotRemoveInlineFromMenu", null, 2131752975, r);
        }
        deVar.U = bm.W2(a0);
        alertDialog$Builder.j(wi6.M0(2131747424, "OK"), new cf((Object) this, (Object) tL_attachMenuBot, (Object) user, (byte) 20));
        vu8.z("Cancel", 2131752564, alertDialog$Builder, null);
    }

    public final void F(int i) {
        View[] f0 = f0();
        if (f0 != null) {
            if (i == 0 && this.A3 == null) {
                this.z3 = j1(this.H1);
            }
            int round = Math.round(i * this.z3);
            q22 q22Var = this.o3;
            if (i == q22Var.a && round == q22Var.b) {
                return;
            }
            int length = f0.length;
            for (int i2 = 0; i2 < length; i2++) {
                View view = f0[i2];
                o12 o12Var = this.B2;
                view.offsetTopAndBottom((view == o12Var ? q22Var.b : q22Var.a) - (view == o12Var ? round : i));
            }
            q22Var.a = i;
            q22Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void F0() {
        int i = 0;
        while (true) {
            i22[] i22VarArr = this.F1;
            if (i >= i22VarArr.length) {
                this.g3 = true;
                return;
            }
            i22 i22Var = i22VarArr[i];
            if (i22Var != null) {
                i22Var.M();
            }
            i++;
        }
    }

    public final void G() {
        bm.s3(this, 0, false, null);
        bm.m3(this, ((double) bm.B(p0())) > 0.721d);
    }

    public final void G0() {
        int i = 0;
        this.g3 = false;
        while (true) {
            i22[] i22VarArr = this.F1;
            if (i >= i22VarArr.length) {
                break;
            }
            i22 i22Var = i22VarArr[i];
            if (i22Var != null) {
                i22Var.O();
            }
            i++;
        }
        if (isShowing()) {
            this.d3.I();
        }
        n22 n22Var = this.E2;
        if (n22Var != null) {
            n22Var.f();
        }
    }

    public final void H() {
        d55 d55Var;
        s62 s62Var;
        int i;
        iz izVar = this.f3;
        dxa dxaVar = this.h2;
        if (dxaVar != null) {
            dxaVar.setRowHeight(izVar.C);
        }
        m12 m12Var = this.e1;
        if (m12Var != null && (d55Var = this.c1) != null) {
            int left = m12Var.getLeft();
            int top = m12Var.getTop();
            int i2 = izVar.h;
            int max = (int) Math.max(izVar.u, 0.0f);
            int i3 = izVar.i;
            int ceil = (int) Math.ceil(izVar.E);
            Rect rect = this.f1;
            rect.set(i2, max, i3, ceil);
            int i4 = -left;
            int i5 = -top;
            rect.offset(i4, i5);
            d55Var.setBounds(rect);
            d55Var.setAlpha((int) (izVar.F * 255.0f));
            rect.set(izVar.h, (int) Math.floor(izVar.G), izVar.i, izVar.e);
            rect.offset(i4, i5);
            d55 d55Var2 = this.d1;
            d55Var2.setBounds(rect);
            d55Var2.setAlpha((int) (izVar.H * 255.0f));
            m12Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if (chatAttachAlertPhotoLayout != null && (s62Var = chatAttachAlertPhotoLayout.Q) != null && s62Var.getFastScroll() != null && s62Var.getFastScroll().i0 != (i = ((int) (izVar.E - izVar.f)) + chatAttachAlertPhotoLayout.P1)) {
                s62Var.getFastScroll().i0 = i;
                if (s62Var.e1 != null && s62Var.getMeasuredHeight() != 0) {
                    s62Var.r1();
                    s62Var.q1(s62Var.getTop());
                    s62Var.e1.invalidate();
                }
            }
        }
        D(izVar);
        n12 n12Var = this.X1;
        if (n12Var != null && n12Var.getVisibility() == 0) {
            u1();
        }
        if (izVar.m && this.I1 != null) {
            i22 i22Var = this.H1;
            float f = izVar.u - izVar.q;
            if (i22Var.getTranslationY() != f) {
                i22Var.setTranslationY(f);
                i22Var.u();
            }
            i22 i22Var2 = this.I1;
            float f2 = izVar.u - izVar.k[1];
            if (i22Var2.getTranslationY() != f2) {
                i22Var2.setTranslationY(f2);
                i22Var2.u();
            }
        }
        int i6 = 0;
        while (i6 < 2) {
            i22 i22Var3 = i6 == 0 ? this.H1 : this.I1;
            if (i22Var3 != null) {
                i22Var3.R(izVar);
            }
            i6++;
        }
        this.d.invalidate();
    }

    public final void H0() {
        fc7 fc7Var = this.L2;
        e eVar = this.k1;
        int i = this.N2;
        if (fc7Var != null && fc7Var.B5() && !bf2.z(i, 24, fc7.E0(this.L2.k)) && (eVar instanceof zv1)) {
            zv1 zv1Var = (zv1) eVar;
            te7 te7Var = zv1Var.z5;
            if (te7Var == null) {
                te7Var = te7.b(this.L2.k.suggested_post);
            }
            if (!a9b.R(i, te7Var.a)) {
                zv1Var.yc(te7Var);
                return;
            }
        }
        if (this.L0 - this.M0 < 0) {
            bm.D3(this.A0);
            bm.D3(this.B0);
            try {
                this.R1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (pk7.u1(i).P3() || pk7.u1(i).n4.w1.f() <= this.M0) {
                return;
            }
            b1(eVar);
            return;
        }
        if (this.L2 == null && (eVar instanceof zv1)) {
            zv1 zv1Var2 = (zv1) eVar;
            if (zv1Var2.U7()) {
                mnd I = dk.I(getContext(), zv1Var2.a(), new x02(this, (byte) 13), this.a);
                this.n1 = I != null ? (ry0) I.b : null;
                return;
            }
        }
        i22 i22Var = this.H1;
        if (i22Var == this.p1 || i22Var == this.w1) {
            R0(true, 0, 0, this.W1, w0());
        } else {
            if (i22Var.W(true, 0, 0, this.W1, w0())) {
                return;
            }
            this.F4 = true;
            dismiss();
        }
    }

    public final void I0(int i) {
        e eVar = this.k1;
        if (i == 3) {
            if (this.R2 || !K()) {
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
        if (i == 6 && bm.L1(eVar)) {
            if (this.u1 == null) {
                c62 c62Var = new c62(this, getContext(), this.a, (this.I0 || this.V2) ? false : true);
                this.u1 = c62Var;
                this.F1[5] = c62Var;
                a62 a62Var = this.v4;
                if (a62Var != null) {
                    c62Var.setDelegate(a62Var);
                } else if (eVar instanceof zv1) {
                    c62Var.setDelegate(new x02(this, (byte) 20));
                }
            }
            d1(this.u1);
        }
    }

    public final void J() {
        this.E3 = null;
        this.D3 = false;
        RecyclerView recyclerView = this.J3;
        if (recyclerView == null) {
            return;
        }
        if (recyclerView != null) {
            recyclerView.w0(this.K3);
        }
        this.J3 = null;
    }

    public final void J0(boolean z) {
        boolean z2 = this.R2;
        k0c k0cVar = this.a;
        if (!z2 && z) {
            m92 m92Var = new m92(3, this, k0cVar, getContext());
            this.U0 = m92Var;
            d1(m92Var);
        }
        int i = 1;
        if (this.r1 == null) {
            e32 e32Var = new e32(this, k0cVar, getContext());
            this.r1 = e32Var;
            this.F1[3] = e32Var;
            e32Var.setupBlurredSearchField(this.K4);
            this.r1.setDelegate(new x02(this, (byte) 19));
            if (this.I0) {
                this.r1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.k1;
        if (eVar instanceof zv1) {
            TLRPC.Chat chat = ((zv1) eVar).e;
            e32 e32Var2 = this.r1;
            if ((chat == null || bf2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                i = -1;
            }
            e32Var2.setMaxSelectedFiles(i);
        }
        if (z) {
            d1(this.r1);
        }
    }

    public final boolean K() {
        e eVar = this.k1;
        return (eVar instanceof zv1) && ((zv1) eVar).U4();
    }

    public final void K0() {
        boolean z = this.U2;
        k0c k0cVar = this.a;
        if (!z) {
            m92 m92Var = new m92(5, this, k0cVar, getContext());
            this.U0 = m92Var;
            d1(m92Var);
        }
        if (this.q1 == null) {
            i42 i42Var = new i42(this, k0cVar, getContext());
            this.q1 = i42Var;
            this.F1[2] = i42Var;
            i42Var.setupBlurredSearchField(this.K4);
            this.q1.setDelegate(new b22(this));
        }
        e eVar = this.k1;
        if (eVar instanceof zv1) {
            TLRPC.Chat chat = ((zv1) eVar).e;
            this.q1.setMultipleSelectionAllowed(chat == null || bf2.N(chat) || !chat.slowmode_enabled);
        }
        d1(this.q1);
    }

    public final boolean L(CharSequence charSequence) {
        e eVar = this.k1;
        if (!(eVar instanceof zv1)) {
            return false;
        }
        return ChatActivityEnterView.O(this.N2, ((zv1) eVar).a(), eVar, charSequence);
    }

    public final void L0(boolean z) {
        boolean z2 = this.O2;
        k0c k0cVar = this.a;
        if (!z2 && z) {
            m92 m92Var = new m92(4, this, k0cVar, getContext());
            this.U0 = m92Var;
            d1(m92Var);
        }
        boolean z3 = false;
        if (this.v1 == null) {
            b52 b52Var = new b52(this.O0 ? 2 : 0, this, k0cVar, getContext());
            this.v1 = b52Var;
            this.F1[4] = b52Var;
            b52Var.setDelegate(new c22(this));
        }
        int i = 1;
        if (this.I0) {
            this.v1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.k1;
            if (eVar instanceof zv1) {
                TLRPC.Chat chat = ((zv1) eVar).e;
                b52 b52Var2 = this.v1;
                if ((chat == null || bf2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                    i = -1;
                }
                b52Var2.setMaxSelectedFiles(i);
            } else {
                this.v1.setMaxSelectedFiles(this.W2);
                b52 b52Var3 = this.v1;
                if (!this.O0 && !this.X0) {
                    z3 = true;
                }
                b52Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        b52 b52Var4 = this.v1;
        b52Var4.r0 = this.O0;
        if (z) {
            d1(b52Var4);
        }
    }

    public final void M(int i) {
        int customActionBarColorKey;
        if (this.l3) {
            i22 i22Var = this.I1;
            if (i22Var == null) {
                i22Var = this.H1;
            }
            if ((i22Var instanceof p32) && (customActionBarColorKey = ((p32) i22Var).getCustomActionBarColorKey()) >= 0) {
                this.m3 = p0c.u0(customActionBarColorKey, this.a);
            }
            i = this.m3;
        }
        u55 u55Var = this.J4;
        if (u55Var.b != i) {
            u55Var.a(i);
            o1();
            m12 m12Var = this.e1;
            if (m12Var != null) {
                m12Var.invalidate();
            }
        }
    }

    public final void M0() {
        if (this.E3 == null && r0() > this.T.e && !this.S0 && this.I1 == null && I(this.H1)) {
            int currentItemTop = this.H1.getCurrentItemTop();
            int n0 = n0(this.H1);
            if (currentItemTop == Integer.MAX_VALUE || currentItemTop <= n0) {
                return;
            }
            this.H1.getKeyboardList().D0(currentItemTop - n0, xw7.Y3, a73.h);
        }
    }

    public final void N() {
        p12 p12Var = this.C2;
        if (p12Var == null) {
            return;
        }
        int childCount = p12Var.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            p12Var.getChildAt(i2);
        }
        boolean z = this.h3;
        int i3 = z ? p0c.Qg : p0c.d5;
        jy0 jy0Var = this.v2;
        k0c k0cVar = this.a;
        r1c.X(jy0Var, i3, k0cVar);
        int u0 = p0c.u0(z ? p0c.Qg : p0c.d5, k0cVar);
        boolean z2 = (this.X3 && u0 == this.W3) ? false : true;
        this.X3 = true;
        this.W3 = u0;
        t7 t7Var = this.q2;
        if (z2) {
            t7Var.setIconColor(u0);
        }
        p0c.A1(p0c.u0(z ? p0c.Rg : p0c.C5, k0cVar), t7Var.getBackground());
        int i4 = p0c.y8;
        t7Var.O(p0c.u0(i4, k0cVar), false);
        t7Var.O(p0c.u0(i4, k0cVar), true);
        t7Var.I(p0c.u0(p0c.A8, k0cVar));
        t7 t7Var2 = this.s2;
        if (t7Var2 != null && z2) {
            t7Var2.setIconColor(u0);
        }
        t7 t7Var3 = this.u2;
        if (t7Var3 != null) {
            if (z2) {
                t7Var3.setIconColor(u0);
            }
            p0c.A1(p0c.u0(z ? p0c.Rg : p0c.C5, k0cVar), t7Var3.getBackground());
        }
        r12 r12Var = this.N1;
        k0c k0cVar2 = r12Var.M;
        hx3 hx3Var = r12Var.a;
        int i5 = r12Var.L;
        if (i5 == 0) {
            hx3Var.setHintTextColor(p0c.u0(p0c.B6, k0cVar2));
            int i6 = p0c.A6;
            hx3Var.setCursorColor(p0c.u0(i6, k0cVar2));
            hx3Var.setTextColor(p0c.u0(i6, k0cVar2));
        } else if (i5 == 2 || i5 == 3) {
            hx3Var.setHintTextColor(-1929379841);
            hx3Var.setTextColor(-1);
            hx3Var.setCursorColor(-1);
            hx3Var.setHandlesColor(-1);
            hx3Var.setHighlightColor(822083583);
            hx3Var.E = -1;
        } else {
            hx3Var.setHintTextColor(p0c.u0(p0c.n5, k0cVar2));
            hx3Var.setTextColor(p0c.u0(p0c.d5, k0cVar2));
        }
        r12Var.c.setColorFilter(new PorterDuffColorFilter(p0c.u0(p0c.Ie, k0cVar2), PorterDuff.Mode.MULTIPLY));
        ix3 ix3Var = r12Var.d;
        if (ix3Var != null) {
            ix3Var.updateColors();
        }
        r1c.l(p12Var, 21, p0c.u5, k0cVar);
        int i7 = z ? p0c.Qg : p0c.d5;
        a aVar = this.g2;
        r1c.l(aVar, 1, i7, k0cVar);
        r1c.l(aVar, 3, z ? p0c.Rg : p0c.C5, k0cVar);
        r1c.l(aVar, 5, z ? p0c.Qg : p0c.d5, k0cVar);
        v1();
        int p0 = p0();
        p0c.A1(p0, this.r);
        this.f4 = p0;
        M(p0);
        this.d.invalidate();
        while (true) {
            i22[] i22VarArr = this.F1;
            if (i >= i22VarArr.length) {
                G();
                return;
            }
            i22 i22Var = i22VarArr[i];
            if (i22Var != null) {
                i22Var.i();
            }
            i++;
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

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r2.getSelectedItemsCount() > 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (fc7.m3(r0.k) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O(boolean z) {
        boolean z2;
        e eVar = this.k1;
        if (eVar == null || !(eVar instanceof zv1)) {
            return;
        }
        zv1 zv1Var = (zv1) eVar;
        nx3 nx3Var = this.h1 ? this.Y1 : this.N1;
        String obj = nx3Var != null ? nx3Var.getText().toString() : null;
        if (this.L2 == null) {
            i22 i22Var = this.H1;
            z2 = true;
            if (i22Var != null) {
            }
            if (l74.g(this.N2).e(obj, zv1Var.y8) <= 0) {
                fc7 fc7Var = zv1Var.G5;
                if (fc7Var != null) {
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

    public final void P() {
        wt4.d(this.O1, m0c.C(this.v0.e, this.w0.e, kze.a(this.x0.e), this.V2 ? 0.0f : 1.0f));
    }

    public final void P0() {
        LongSparseArray longSparseArray;
        d22 d22Var = this.d;
        if (d22Var != null) {
            d22Var.setVisibility(4);
        }
        Object obj = this.z2;
        if (obj != null) {
            this.z2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof l1b) {
                ((l1b) obj).d();
            }
        }
        J();
        i22 i22Var = this.j4;
        this.j4 = null;
        if (i22Var != null) {
            i22Var.B(false);
        }
        R();
        dxa dxaVar = this.h2;
        if (dxaVar != null) {
            dxaVar.v(false);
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
            p32 p32Var = (p32) longSparseArray.valueAt(i);
            if (p32Var != null) {
                ArrayList arrayList = this.n3;
                if (!arrayList.contains(p32Var)) {
                    arrayList.add(p32Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        U();
        int i2 = 1;
        while (true) {
            i22[] i22VarArr = this.F1;
            if (i2 >= i22VarArr.length) {
                break;
            }
            i22 i22Var2 = i22VarArr[i2];
            if (i22Var2 != null) {
                i22Var2.w();
                this.d.removeView(i22VarArr[i2]);
                i22VarArr[i2] = null;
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
            WeakHashMap weakHashMap = cvc.a;
            suc.c(fragmentView);
        }
    }

    public final void Q() {
        w12 w12Var = this.R1;
        o12 o12Var = this.Q1;
        n12 n12Var = this.X1;
        if (n12Var == null || n12Var.getVisibility() != 0 || n12Var.getAlpha() == 0.0f) {
            o12Var.setTranslationY(0.0f);
            w12Var.setAlpha(1.0f);
            return;
        }
        float f = this.s0.e;
        float abs = Math.abs(bm.V1(-1.0f, 1.0f, f));
        w12Var.setAlpha(abs * abs * abs * abs);
        o12Var.setTranslationY(bm.V1(0.0f, ((n12Var.getTranslationY() + n12Var.getTop()) - o12Var.getTop()) + bm.M(8.0f), a73.j.getInterpolation(f)));
    }

    public final void Q0() {
        d22 d22Var;
        J();
        this.L3 = false;
        if (f0() != null) {
            F(0);
        }
        q22 q22Var = this.o3;
        q22Var.a = 0;
        q22Var.b = 0;
        q22Var.c = 0;
        q22Var.d = 0;
        q22Var.e = 0;
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            this.A3 = null;
            valueAnimator.cancel();
        }
        this.z3 = j1(this.H1);
        i22 i22Var = this.u3;
        if (i22Var != null) {
            this.u3 = null;
            i22Var.H();
        }
        this.v3 = false;
        i22 i22Var2 = this.H1;
        if (i22Var2 != null) {
            i22Var2.F();
        }
        i22 i22Var3 = this.I1;
        if (i22Var3 != null && i22Var3 != this.H1) {
            i22Var3.F();
        }
        this.q3 = false;
        this.r3 = false;
        if (this.s3 && (d22Var = this.d) != null) {
            d22Var.removeCallbacks(this.t3);
        }
        this.s3 = false;
        r12 r12Var = this.N1;
        if (r12Var != null && this.G4 != null) {
            l1();
        }
        if (r12Var != null) {
            r12Var.s(false);
            r12Var.e();
        }
        u12 u12Var = this.Y1;
        if (u12Var != null) {
            u12Var.s(false);
            u12Var.e();
        }
    }

    public final void R() {
        a aVar = this.g2;
        if (aVar.o0) {
            aVar.r(true);
        }
        dxa dxaVar = this.h2;
        if (dxaVar == null || !dxaVar.N) {
            return;
        }
        dxaVar.w(true);
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.M2) {
            return false;
        }
        e eVar = this.k1;
        if (eVar instanceof zv1) {
            zv1 zv1Var = (zv1) eVar;
            TLRPC.Chat chat = zv1Var.e;
            if (zv1Var.i() != null || ((bf2.T(chat) && chat.megagroup) || !bf2.T(chat))) {
                pk7.u1(this.N2).Z3.edit().putBoolean("silent_" + zv1Var.a(), !z).commit();
            }
        }
        if (L(i0().getText())) {
            return true;
        }
        C();
        if (this.x0.f) {
            this.M2 = true;
            this.d3.E0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long j0 = j0();
        i22 i22Var = this.H1;
        return dk.Y(this.N2, j0, e0() + (i22Var != null ? i22Var.getSelectedItemsCount() : 1), new cqc() { // from class: h12
            @Override // cqc
            public final void a(Object obj) {
                u22 u22Var = u22.this;
                u22Var.M2 = true;
                u22Var.d3.E0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v32 */
    public final void S() {
        float f;
        int i;
        boolean z;
        float f2;
        n12 n12Var;
        ?? r5;
        q12 q12Var;
        if (this.d == null || this.H1 == null || this.c4) {
            return;
        }
        iz izVar = this.f3;
        izVar.K = 0;
        RectF rectF = izVar.A;
        RectF rectF2 = izVar.y;
        int[] iArr = izVar.b;
        float[] fArr = izVar.k;
        izVar.C = N0();
        ez ezVar = this.b;
        izVar.a(ezVar.getWidth());
        izVar.c = ezVar.getHeight();
        izVar.d = this.d.getWidth();
        izVar.e = this.d.getHeight();
        boolean z2 = this.l1;
        izVar.f = z2 ? 0 : this.T.c;
        izVar.g = this.T.e;
        int i2 = this.w;
        izVar.h = i2;
        izVar.i = this.d.getWidth() - i2;
        izVar.j = q0();
        for (int i3 = 0; i3 < 2; i3++) {
            fArr[i3] = (izVar.f + iArr[i3]) - izVar.j;
        }
        i22 i22Var = this.I1;
        boolean z3 = i22Var != null && ((this.H1 instanceof q72) || (i22Var instanceof q72));
        izVar.r = z3;
        izVar.s = z3 ? this.i1 : 0.0f;
        p52 p52Var = this.i2;
        izVar.l = p52Var != null ? p52Var.d : 0.0f;
        izVar.a(this.g4);
        if (izVar.m) {
            float f3 = izVar.p;
            f = (bm.M(78.0f) * izVar.o) + ho4.z(fArr[1], f3, izVar.n, f3);
        } else if (izVar.r) {
            float f4 = fArr[0];
            f = ho4.z(fArr[1], f4, izVar.s, f4);
        } else {
            f = fArr[0];
        }
        float max = Math.max(f, 0.0f);
        float f5 = izVar.l;
        izVar.u = ho4.z(0.0f, max, f5, max) - izVar.t;
        izVar.v = 1.0f - f5;
        int i4 = this.f4;
        izVar.w = i4;
        izVar.x = Color.alpha(i4) == 255 && !z2;
        int M = bm.M(7.0f);
        rectF2.setEmpty();
        izVar.z = 0.0f;
        n12 n12Var2 = this.X1;
        if (n12Var2 == null || n12Var2.getVisibility() != 0 || n12Var2.getAlpha() <= 0.0f) {
            i = 0;
            z = 1;
            f2 = 1.0f;
        } else {
            float s0 = s0(izVar) + n12Var2.getTop();
            float f6 = M;
            i = 0;
            f2 = 1.0f;
            z = 1;
            rectF2.set(n12Var2.getX() + f6, s0 + f6, (n12Var2.getX() + n12Var2.getWidth()) - f6, (s0 + n12Var2.getHeight()) - f6);
            izVar.z = n12Var2.getAlpha();
        }
        rectF.setEmpty();
        izVar.B = 0.0f;
        o12 o12Var = this.B2;
        if (o12Var != null) {
            n12Var = n12Var2;
            A(izVar, o12Var, o12Var.getY(), M, M, o12Var.getAlpha());
        } else {
            n12Var = n12Var2;
        }
        o12 o12Var2 = this.M1;
        if (o12Var2 != null && (q12Var = this.L1) != null && q12Var.getAlpha() > 0.0f) {
            A(izVar, o12Var2, o12Var2.getY(), M + q12Var.getTop() + ((int) this.Z2), 0, o12Var2.getAlpha() * q12Var.getAlpha());
        }
        o12 o12Var3 = this.Q1;
        if (o12Var3 != null) {
            float f7 = (n12Var == null || n12Var.getVisibility() != 0 || n12Var.getAlpha() == 0.0f) ? 0.0f : this.s0.e;
            if (f7 < f2) {
                A(izVar, o12Var3, o12Var3.getTop(), 0, 0, (f2 - f7) * o12Var3.getAlpha());
            }
        }
        jo joVar = this.I2;
        if (joVar != null) {
            int i5 = i;
            A(izVar, joVar, joVar.getY(), i5 == true ? 1 : 0, i, joVar.getAlpha());
            r5 = i5;
        } else {
            r5 = i;
        }
        izVar.a((int) this.a0);
        izVar.D = Math.max(izVar.f, izVar.u - bm.M(f2));
        i22 i22Var2 = this.I1;
        if (i22Var2 == null || p52Var == null || p52Var.d != 0.0f) {
            i22Var2 = this.H1;
        }
        float f8 = this.H1.k() ? 0.0f : f2;
        i22 i22Var3 = this.I1;
        if (i22Var3 != null) {
            f8 = ho4.z(i22Var3.k() ? 0.0f : f2, f8, izVar.m ? izVar.n : izVar.r ? izVar.s : f2, f8);
        }
        float M2 = bm.M(6.0f) + N0() + izVar.f;
        if (!rectF2.isEmpty()) {
            M2 = ho4.z(rectF2.bottom + bm.M(5.33f), M2, izVar.z, M2);
        }
        izVar.E = M2;
        izVar.F = (i22Var2.l() || p52Var == null || !p52Var.h || !p52Var.g) ? 0.0f : p52Var.d;
        izVar.G = rectF.isEmpty() ? izVar.e : rectF.top - bm.M(9.0f);
        izVar.H = izVar.B * f8;
        i22 i22Var4 = this.H1;
        i22 i22Var5 = this.I1;
        izVar.a(iArr[r5]);
        izVar.a(iArr[z]);
        izVar.a(izVar.c);
        izVar.a(izVar.d);
        izVar.a(izVar.e);
        izVar.a(izVar.f);
        izVar.a(izVar.g);
        izVar.a(izVar.h);
        izVar.a(izVar.i);
        izVar.a(izVar.j);
        izVar.a(fArr[r5]);
        izVar.a(fArr[z]);
        izVar.a(izVar.l);
        izVar.a(izVar.m ? f2 : 0.0f);
        izVar.a(izVar.n);
        izVar.a(izVar.o);
        izVar.a(izVar.p);
        izVar.a(izVar.q);
        izVar.a(izVar.r ? f2 : 0.0f);
        izVar.a(izVar.s);
        izVar.a(izVar.t);
        izVar.a(izVar.u);
        izVar.a(izVar.v);
        izVar.a(izVar.w >>> 16);
        izVar.a(izVar.w & 65535);
        izVar.a(izVar.x ? f2 : 0.0f);
        izVar.a(rectF2.left);
        izVar.a(rectF2.top);
        izVar.a(rectF2.right);
        izVar.a(rectF2.bottom);
        izVar.a(izVar.z);
        izVar.a(rectF.left);
        izVar.a(rectF.top);
        izVar.a(rectF.right);
        izVar.a(rectF.bottom);
        izVar.a(izVar.B);
        izVar.a(izVar.C);
        izVar.a(izVar.D);
        izVar.a(izVar.E);
        izVar.a(izVar.F);
        izVar.a(izVar.G);
        izVar.a(izVar.H);
        boolean z4 = (i22Var4 == izVar.M && i22Var5 == izVar.N && izVar.K == izVar.L) ? r5 : z;
        if (!z4) {
            int i6 = r5;
            while (true) {
                if (i6 >= izVar.K) {
                    break;
                }
                if (Float.compare(izVar.I[i6], izVar.J[i6]) != 0) {
                    z4 = z;
                    break;
                }
                i6++;
            }
        }
        float[] fArr2 = izVar.J;
        izVar.J = izVar.I;
        izVar.I = fArr2;
        izVar.L = izVar.K;
        izVar.M = i22Var4;
        izVar.N = i22Var5;
        if (z4) {
            izVar.a++;
            this.c4 = z;
            try {
                H();
            } finally {
                this.c4 = r5;
            }
        }
    }

    public final void S0(boolean z) {
        e eVar;
        View view = this.P3;
        yl1 yl1Var = this.O3;
        if (view != null) {
            view.removeOnLayoutChangeListener(yl1Var);
            this.P3 = null;
        }
        if (!z || (eVar = this.k1) == null || eVar.getFragmentView() == null) {
            return;
        }
        View fragmentView = eVar.getFragmentView();
        this.P3 = fragmentView;
        fragmentView.addOnLayoutChangeListener(yl1Var);
    }

    public final void T() {
        wc1 wc1Var = new wc1(this, getContext(), this.a1, LaunchActivity.R(), this.a, (byte) 1);
        this.G4 = wc1Var;
        wc1Var.p(new d65(this));
        d22 d22Var = this.d;
        d22Var.addView(this.G4, d22Var.indexOfChild(this.M1), o6f.e(-1, -1, 83));
        wc1 wc1Var2 = this.G4;
        wc1Var2.getAdapter().c = false;
        wc1Var2.getAdapter().d = false;
        wc1Var2.getAdapter().e = false;
        e eVar = this.k1;
        if (eVar instanceof zv1) {
            wc1Var2.getAdapter().n0 = false;
            zv1 zv1Var = (zv1) eVar;
            b97 adapter = wc1Var2.getAdapter();
            zv1Var.i();
            TLRPC.Chat chat = zv1Var.e;
            adapter.getClass();
            adapter.m0 = chat;
            wc1Var2.getAdapter().V(zv1Var.u8);
            wc1Var2.getAdapter().f0 = zv1Var.e != null;
        } else {
            wc1Var2.getAdapter().n0 = true;
            wc1Var2.getAdapter().V(null);
            wc1Var2.getAdapter().f0 = false;
        }
        wc1Var2.getAdapter().g0 = false;
        l1();
    }

    public final void T0(boolean z, boolean z2) {
        this.s0.a(z, z2);
        nx3 i0 = i0();
        this.h1 = z;
        nx3 i02 = i0();
        final byte b = 1;
        final boolean z3 = this.M1.getTag() != null;
        i22 i22Var = this.H1;
        final boolean z4 = this.h1 && (i22Var == this.p1 || i22Var == this.w1);
        n12 n12Var = this.X1;
        q12 q12Var = this.L1;
        if (z2) {
            n12Var.setVisibility(z3 ? 0 : 8);
            ViewPropertyAnimator duration = n12Var.animate().alpha((z4 && z3) ? 1.0f : 0.0f).setDuration(320L);
            a73 a73Var = a73.h;
            duration.setInterpolator(a73Var).setUpdateListener(new y02(this, (byte) 4)).withEndAction(new Runnable(this) { // from class: z02
                public final /* synthetic */ u22 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    u22 u22Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                u22Var.L1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                u22Var.X1.setVisibility(8);
                            }
                            u22Var.w1();
                            break;
                    }
                }
            }).start();
            q12Var.setVisibility(0);
            q12Var.animate().translationY((z4 || !z3) ? q12Var.getMeasuredHeight() : 0.0f).alpha((z4 || !z3) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(a73Var).setUpdateListener(new y02(this, r3)).withEndAction(new Runnable(this) { // from class: z02
                public final /* synthetic */ u22 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = r4;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    u22 u22Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                u22Var.L1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                u22Var.X1.setVisibility(8);
                            }
                            u22Var.w1();
                            break;
                    }
                }
            }).start();
        } else {
            n12Var.setVisibility((z4 && z3) ? 0 : 8);
            n12Var.setAlpha((z4 && z3) ? 1.0f : 0.0f);
            w1();
            q12Var.setAlpha((z4 || !z3) ? 0.0f : 1.0f);
            q12Var.setTranslationY((z4 || !z3) ? q12Var.getMeasuredHeight() : 0.0f);
            q12Var.setVisibility((z4 || !z3) ? (byte) 8 : (byte) 0);
        }
        if (i0 != i02) {
            i0.m(true);
            i02.setText(bn.cloneSpans(i0.getText()));
            i02.getEditText().setAllowTextEntitiesIntersection(i0.getEditText().getAllowTextEntitiesIntersection());
            if (i0.getEditText().isFocused()) {
                i02.getEditText().requestFocus();
                i02.getEditText().setSelection(i0.getEditText().getSelectionStart(), i0.getEditText().getSelectionEnd());
            }
        }
        bm.g3(new cs0(this, b));
    }

    public final void U() {
        ArrayList arrayList = this.n3;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            p32 p32Var = (p32) arrayList.get(size);
            if ((p32Var != this.H1 || this.N) && p32Var != this.I1) {
                arrayList.remove(size);
                p32Var.w();
                ViewParent parent = p32Var.getParent();
                d22 d22Var = this.d;
                if (parent == d22Var) {
                    d22Var.removeView(p32Var);
                }
            }
        }
    }

    public final void U0(int i, fc7 fc7Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (fc7Var != null && (chatAttachAlertPhotoLayout = this.p1) != null) {
            chatAttachAlertPhotoLayout.q0();
        }
        if (this.L2 == fc7Var && this.K2 == i) {
            return;
        }
        this.L2 = fc7Var;
        if (fc7Var != null && fc7Var.F2()) {
            i = this.L2.S3() ? 2 : this.L2.e3() ? 1 : 0;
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

    public final void V(boolean z) {
        this.F4 = true;
        dismiss();
    }

    public final void V0(float f) {
        int i;
        float translationY = this.d.getTranslationY() - this.E1;
        this.E1 = this.d.getHeight() * f;
        this.d.setTranslationY(translationY);
        o52 o52Var = this.C1;
        if (o52Var != null) {
            o52Var.setSendTransitionProgress(f);
        }
        if (this.h) {
            i = Math.round((1.0f - f) * this.n);
        } else {
            i = 0;
        }
        this.f.setAlpha(i);
        this.b.invalidate();
    }

    public final void W() {
        de deVar = this.E4;
        if (deVar != null) {
            this.E4 = null;
            deVar.dismiss();
        }
        q82 q82Var = this.s1;
        if (q82Var != null) {
            de deVar2 = q82Var.x1;
            if (deVar2 != null) {
                q82Var.x1 = null;
                deVar2.dismiss();
            }
            l51 l51Var = q82Var.w1;
            if (l51Var != null && l51Var.isShowing()) {
                l51Var.W();
                l51Var.C0();
            }
        }
        q82 q82Var2 = this.t1;
        if (q82Var2 != null) {
            de deVar3 = q82Var2.x1;
            if (deVar3 != null) {
                q82Var2.x1 = null;
                deVar3.dismiss();
            }
            l51 l51Var2 = q82Var2.w1;
            if (l51Var2 != null && l51Var2.isShowing()) {
                l51Var2.W();
                l51Var2.C0();
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0() && PhotoViewer.s0().b2 == this) {
            PhotoViewer.s0().C(false, true);
        }
        py1 py1Var = this.m1;
        if (py1Var != null) {
            this.m1 = null;
            py1Var.f(false);
        }
        ry0 ry0Var = this.n1;
        if (ry0Var != null) {
            this.n1 = null;
            if (ry0Var.isShowing()) {
                ry0Var.dismiss();
            }
        }
        this.F4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.r0(false);
        }
        r12 r12Var = this.N1;
        if (r12Var != null) {
            bm.x1(r12Var.getEditText());
        }
        u12 u12Var = this.Y1;
        if (u12Var != null) {
            bm.x1(u12Var.getEditText());
        }
        c0();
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
            chatAttachAlertPhotoLayout.A0(true);
        }
    }

    public final void W0(boolean z, boolean z2) {
        d22 d22Var;
        mn0 mn0Var = this.h4;
        if (mn0Var.f == z) {
            ob4 ob4Var = mn0Var.h;
            if (ob4Var != null && ob4Var.h) {
                return;
            }
            if (mn0Var.e == (z ? 1.0f : 0.0f)) {
                return;
            }
        }
        boolean z3 = z2 && (d22Var = this.d) != null && d22Var.isAttachedToWindow();
        this.i4 = !z3;
        try {
            mn0Var.a(z, z3);
        } finally {
            this.i4 = false;
        }
    }

    public final void X(int i) {
        if (!this.N) {
            this.N = true;
            c();
            this.E = (byte) 2;
            AnimatorSet animatorSet = new AnimatorSet();
            this.y = animatorSet;
            d22 d22Var = this.d;
            byte b = 0;
            animatorSet.playTogether(ObjectAnimator.ofFloat(d22Var, (Property<d22, Float>) View.TRANSLATION_Y, bm.M(10.0f) + (d22Var != null ? d22Var.getMeasuredHeight() : 0)), ObjectAnimator.ofInt(this.f, to.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(a73.g);
            this.y.addListener(new bz(this, b));
            xw7.e().k(xw7.l1, 512);
            this.y.start();
        }
        this.H1.z(i);
    }

    public final void X0(int i, boolean z) {
        if (this.L2 != null) {
            return;
        }
        this.W2 = i;
        this.X2 = z;
    }

    public final void Y(i22 i22Var) {
        q72 q72Var = this.w1;
        if (i22Var == q72Var) {
            q72Var.f0 = false;
            ViewPropertyAnimator viewPropertyAnimator = q72Var.d0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                q72Var.d0 = null;
            }
            q72Var.O.setAlpha(0.0f);
            q72Var.V = null;
            p72 p72Var = q72Var.M;
            ArrayList arrayList = p72Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((o72) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    n72 n72Var = (n72) arrayList2.get(i2);
                    c1b c1bVar = n72Var.s;
                    if (c1bVar != null) {
                        c1bVar.b(n72Var.O.z);
                        n72Var.s = null;
                    }
                }
            }
            arrayList.clear();
            p72Var.c.clear();
            p72Var.h = new ArrayList();
            p72Var.d = new HashMap();
            p72Var.requestLayout();
            q72Var.f0();
        }
        i22Var.setVisibility(8);
        if (i22Var != this.p1) {
            ViewParent parent = i22Var.getParent();
            d22 d22Var = this.d;
            if (parent == d22Var) {
                d22Var.removeView(i22Var);
            }
        }
        i22Var.C();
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
            u22 u22Var = chatAttachAlertPhotoLayout.d;
            chatAttachAlertPhotoLayout.B1 = (u22Var.Z1 == 0 || u22Var.G0) ? false : true;
        }
    }

    public final void Z(int i) {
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
            if ((eVar instanceof zv1) && !((zv1) eVar).z()) {
                z2 = true;
                if (this.A4 == z2) {
                    if (z2) {
                        pk7.u1(this.N2).S1().b();
                    }
                    this.A4 = z2;
                    ImageView imageView = this.C0;
                    imageView.setVisibility(0);
                    ImageView imageView2 = this.E0;
                    imageView2.setVisibility(0);
                    ViewPropertyAnimator scaleY = imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f);
                    a73 a73Var = a73.h;
                    scaleY.setInterpolator(a73Var).setDuration(420L).withEndAction(new e12(this, z2, b2)).start();
                    imageView2.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(a73Var).setDuration(420L).withEndAction(new e12(this, z2, b)).start();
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

    @Override // my0
    public final void a() {
        this.H1.K();
        if (this.h2 != null) {
            m0();
        }
        bm.k2(wi6.M0(2131754917, "AccDescrAttachButton"));
        if (this.Q2 || this.P2) {
            return;
        }
        K();
    }

    public final void a0(c cVar) {
        String M0 = wi6.M0(2131752078, null);
        jy0 jy0Var = this.v2;
        jy0Var.setText(M0);
        this.b2 = false;
        this.B2.setVisibility(8);
        this.Z1 = (byte) 1;
        this.G0 = true;
        this.H0 = true;
        this.o1 = false;
        this.K0 = cVar;
        t7 t7Var = this.w2;
        if (t7Var != null) {
            jy0Var.setTranslationY(-bm.M(8.0f));
            t7Var.setVisibility(0);
            t7Var.setClickable(true);
            t7Var.setAlpha(1.0f);
            t7Var.setScaleX(1.0f);
            t7Var.setScaleY(1.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(long j, String str, boolean z, boolean z2) {
        long j2;
        TLRPC.Peer peer;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        LongSparseArray longSparseArray = this.G1;
        byte b = 0;
        if (longSparseArray.get(j) != null && Objects.equals(str, ((p32) longSparseArray.get(j)).getStartCommand())) {
            p32 p32Var = (p32) longSparseArray.get(j);
            if (p32Var.S) {
                p32Var.S = false;
            }
            if (longSparseArray.get(j) == null) {
                ((p32) longSparseArray.get(j)).U.setSwipeOffsetAnimationDisallowed(true);
                e1((i22) longSparseArray.get(j), -j, z2);
                if (z) {
                    p32 p32Var2 = (p32) longSparseArray.get(j);
                    TLRPC.User Z1 = pk7.u1(p32Var2.Q).Z1(Long.valueOf(p32Var2.L));
                    ArrayList<TLRPC.TL_attachMenuBot> arrayList = uz6.e0(p32Var2.Q).b.bots;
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
                        if (tL_attachMenuBot.bot_id == p32Var2.L) {
                            break;
                        }
                    }
                    if (tL_attachMenuBot != null) {
                        bm.h3(new dz1(p32Var2, tL_attachMenuBot.show_in_side_menu ? tL_attachMenuBot.show_in_attach_menu ? wi6.a0("BotAttachMenuShortcatAddedAttachAndSide", null, 2131753125, Z1.first_name) : wi6.a0("BotAttachMenuShortcatAddedSide", null, 2131753124, Z1.first_name) : wi6.a0("BotAttachMenuShortcatAddedAttach", null, 2131753126, Z1.first_name), (byte) 10), 200L);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        e eVar = this.k1;
        if (eVar instanceof zv1) {
            p32 p32Var3 = new p32(this, this.a, getContext());
            p32 p32Var4 = (p32) longSparseArray.get(j);
            if (p32Var4 != null) {
                ArrayList arrayList2 = this.n3;
                if (!arrayList2.contains(p32Var4)) {
                    arrayList2.add(p32Var4);
                }
            }
            longSparseArray.put(j, p32Var3);
            ((p32) longSparseArray.get(j)).setDelegate(new t12(this, p32Var3, str, j));
            zv1 zv1Var = (zv1) eVar;
            fc7 replyingMessageObject = zv1Var.b0.getReplyingMessageObject();
            p32 p32Var5 = (p32) longSparseArray.get(j);
            long a = zv1Var.a();
            int i2 = replyingMessageObject != null ? replyingMessageObject.k.id : 0;
            long i7 = zv1Var.i7();
            tx0 tx0Var = p32Var5.J;
            int i3 = this.N2;
            p32Var5.Q = i3;
            p32Var5.M = a;
            p32Var5.L = j;
            p32Var5.O = i2;
            p32Var5.P = i7;
            p32Var5.R = str;
            c8 c8Var = p32Var5.a0;
            if (c8Var != null) {
                uz6.e0(i3);
                c8Var.setVisibility(0);
            }
            tx0Var.setBotUser(pk7.u1(i3).Z1(Long.valueOf(j)));
            tx0Var.p(i3, j);
            TLMethod_messages_requestWebView tLMethod_messages_requestWebView = new TLMethod_messages_requestWebView();
            tLMethod_messages_requestWebView.peer = pk7.u1(i3).l1(a);
            tLMethod_messages_requestWebView.bot = pk7.u1(i3).q1(j);
            tLMethod_messages_requestWebView.silent = false;
            tLMethod_messages_requestWebView.platform = "android";
            if (a < 0) {
                j2 = 0;
                TLRPC.ChatFull N0 = pk7.u1(i3).N0(-a);
                if (N0 != null && (peer = N0.default_send_as) != null) {
                    tLMethod_messages_requestWebView.send_as = pk7.u1(i3).o1(peer);
                }
            } else {
                j2 = 0;
            }
            if (str != null) {
                tLMethod_messages_requestWebView.start_param = str;
            }
            if (i2 != 0) {
                pia.B(i3);
                TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                tL_inputReplyToMessage.reply_to_msg_id = i2;
                tLMethod_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                if (i7 != j2) {
                    tL_inputReplyToMessage.monoforum_peer_id = pk7.u1(i3).l1(i7);
                    tLMethod_messages_requestWebView.reply_to.flags |= 32;
                }
            } else if (i7 != j2) {
                TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                tLMethod_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                tL_inputReplyToMonoForum.monoforum_peer_id = pk7.u1(i3).l1(i7);
            }
            JSONObject u = by0.u(p32Var5.c, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tLMethod_messages_requestWebView.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
            }
            ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_requestWebView, new h32(p32Var5, i3, b));
            xw7.f(i3).b(p32Var5, xw7.B1);
        }
        if (longSparseArray.get(j) == null) {
        }
    }

    @Override // my0
    public final boolean b() {
        return true;
    }

    public final void b0(p22 p22Var, boolean z) {
        boolean z2;
        boolean z3 = this.Z1 != 0 || this.c2 || this.G0 || this.O0;
        byte b = 3;
        byte b2 = 2;
        if (z) {
            p22Var.c = wi6.M0(2131753943, null);
            p22Var.d = new cs0(this, b2);
            p22Var.e = (byte) 3;
        } else if (this.x2 || z3) {
            jy0 jy0Var = this.v2;
            p22Var.c = jy0Var != null ? jy0Var.getText() : null;
            if (this.N0 && this.Z1 != 2 && this.x2 && !z3) {
                p22Var.d = new cs0(this, b);
                p22Var.e = (byte) 2;
            }
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        boolean z4 = (z || chatAttachAlertPhotoLayout == null) ? false : true;
        p22Var.g = ((z4 || z) && this.x2 && this.Z1 == 0 && !this.c2) || (z4 && !this.G0 && !this.c2 && (!(this.Z1 == 0 && this.x2) && (this.P2 || this.Q2)));
        if (z4 && this.x2 && this.o1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.z0()) {
                z2 = true;
                p22Var.h = z2;
                p22Var.i = (z4 || !this.H0 || this.w2 == null) ? false : true;
            }
        }
        z2 = false;
        p22Var.h = z2;
        p22Var.i = (z4 || !this.H0 || this.w2 == null) ? false : true;
    }

    public final void b1(e eVar) {
        if ((eVar instanceof zv1) && bf2.V(((zv1) eVar).e)) {
            new j41(this.y2, this.a).f(pk7.u1(this.N2).n4.w1.f(), new dz1(this, eVar, (byte) 4)).j();
        }
    }

    @Override // hz
    public final void c() {
        c0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            l1b l1bVar = this.R3;
            if (l1bVar != null) {
                l1bVar.d();
            }
            AnimatorSet animatorSet2 = this.S3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.y = null;
            this.E = (byte) 0;
        }
    }

    public final void c0() {
        i22 i22Var;
        if (this.E == 1) {
            iz izVar = this.f3;
            float f = izVar.t;
            l1b l1bVar = this.R3;
            if (l1bVar != null) {
                this.R3 = null;
                l1bVar.d();
            }
            AnimatorSet animatorSet = this.S3;
            if (animatorSet != null) {
                this.S3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            a22 a22Var = this.Q3;
            a22Var.getClass();
            a22Var.a(this, valueOf);
            this.E = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            op1 op1Var = this.T3;
            this.T3 = null;
            if (op1Var != null) {
                op1Var.run();
            }
            this.B2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.U3;
            if (valueAnimator != null) {
                this.U3 = null;
                valueAnimator.cancel();
            }
            if (f <= 0.0f || (i22Var = this.H1) == null) {
                izVar.t = 0.0f;
                i22 i22Var2 = this.H1;
                if (i22Var2 != null) {
                    i22Var2.setTranslationY(0.0f);
                    return;
                }
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
            ofFloat.addUpdateListener(new fl(this, i22Var, (byte) 7));
            ofFloat.addListener(new v5((Object) this, (Object) i22Var, (byte) 15));
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(a73.f);
            this.U3 = ofFloat;
            ofFloat.start();
        }
    }

    public final boolean c1(boolean z, boolean z2) {
        r12 r12Var;
        float f;
        int i;
        i22 i22Var;
        this.t0.a(z, true);
        o12 o12Var = this.M1;
        if (z == (o12Var.getTag() != null)) {
            return false;
        }
        AnimatorSet animatorSet = this.V1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        o12Var.setTag(z ? 1 : null);
        r12 r12Var2 = this.N1;
        if (r12Var2.getEditText().isFocused()) {
            j(r12Var2.getEditText());
        }
        r12Var2.m(true);
        this.Y1.m(true);
        p52 p52Var = this.i2;
        o12 o12Var2 = this.B2;
        o12 o12Var3 = this.Q1;
        if (z) {
            if (!this.O0) {
                o12Var.setVisibility(0);
            }
            o12Var3.setVisibility(0);
        } else if (this.b2 && !p52Var.f) {
            o12Var2.setVisibility(0);
        }
        i22 i22Var2 = this.H1;
        boolean z3 = (i22Var2 == this.p1 || i22Var2 == this.w1) && this.h1;
        n12 n12Var = this.X1;
        q12 q12Var = this.L1;
        w12 w12Var = this.R1;
        if (z2) {
            this.V1 = new AnimatorSet();
            if (z3) {
                n12Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(o12Var, (Property<o12, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(q12Var, (Property<q12, Float>) property, (!z || z3) ? 0.0f : 1.0f));
            if (!z || z3) {
                r12Var = r12Var2;
            } else {
                q12Var.setVisibility(0);
                r12Var = r12Var2;
                arrayList.add(ObjectAnimator.ofFloat(q12Var, (Property<q12, Float>) View.TRANSLATION_Y, 0.0f));
            }
            arrayList.add(ObjectAnimator.ofFloat(n12Var, (Property<n12, Float>) property, (z && z3) ? 1.0f : 0.0f));
            Property property2 = View.SCALE_X;
            arrayList.add(ObjectAnimator.ofFloat(o12Var3, (Property<o12, Float>) property2, z ? 1.0f : 0.2f));
            Property property3 = View.SCALE_Y;
            arrayList.add(ObjectAnimator.ofFloat(o12Var3, (Property<o12, Float>) property3, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(o12Var3, (Property<o12, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(w12Var, (Property<w12, Float>) property2, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(w12Var, (Property<w12, Float>) property3, z ? 1.0f : 0.2f));
            if (p52Var.f) {
                arrayList.add(ObjectAnimator.ofFloat(o12Var, (Property<o12, Float>) View.TRANSLATION_Y, z ? 0.0f : bm.M(48.0f)));
            } else if (this.b2) {
                arrayList.add(ObjectAnimator.ofFloat(o12Var2, (Property<o12, Float>) View.TRANSLATION_Y, z ? bm.M(36.0f) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(o12Var2, (Property<o12, Float>) property, z ? 0.0f : 1.0f));
            }
            byte b = 3;
            if (z3) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new y02(this, b));
                arrayList.add(ofFloat);
            }
            this.V1.playTogether(arrayList);
            this.V1.setInterpolator(new DecelerateInterpolator());
            this.V1.setDuration(180L);
            this.V1.addListener(new y5(this, z, z3, b));
            this.V1.start();
            i = 0;
        } else {
            r12Var = r12Var2;
            o12Var.setAlpha(z ? 1.0f : 0.0f);
            q12Var.setAlpha((z && z3) ? 1.0f : 0.0f);
            if (!z || z3) {
                f = 0.0f;
                i = 0;
            } else {
                i = 0;
                q12Var.setVisibility(0);
                f = 0.0f;
                q12Var.setTranslationY(0.0f);
            }
            o12Var3.setScaleX(z ? 1.0f : 0.2f);
            o12Var3.setScaleY(z ? 1.0f : 0.2f);
            o12Var3.setAlpha(z ? 1.0f : f);
            n12Var.setVisibility((z && z3) ? i : 8);
            n12Var.setAlpha((z && z3) ? 1.0f : f);
            w12Var.setScaleX(z ? 1.0f : 0.2f);
            w12Var.setScaleY(z ? 1.0f : 0.2f);
            if (p52Var.f) {
                o12Var.setTranslationY(z ? f : bm.M(48.0f));
            } else if (this.b2 && ((i22Var = this.H1) == null || i22Var.X())) {
                o12Var2.setTranslationY(z ? bm.M(84.0f) : f);
            }
            if (!z) {
                o12Var.setVisibility(4);
                o12Var3.setVisibility(4);
            }
            if (z3) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.H1.getSelectedItemsCount());
        }
        w12Var.g(i, z2);
        w12Var.i(e0() + this.H1.getSelectedItemsCount(), this.L2 != null ? 0L : pk7.u1(this.N2).O1(j0()), true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) r12Var.getLayoutParams();
        int max = Math.max(bm.M(48.0f), w12Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            r12Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override // hz
    public void d() {
        o22 o22Var = this.d3;
        if (o22Var == null || this.B4) {
            this.C4 = null;
            P0();
        } else {
            p1 p1Var = new p1(this, (byte) 16);
            this.C4 = p1Var;
            o22Var.s(p1Var);
        }
    }

    public final void d0(EditTextBoldCursor editTextBoldCursor, boolean z, int i) {
        if (this.N) {
            return;
        }
        if (!editTextBoldCursor.isFocusable() || !editTextBoldCursor.isShown()) {
            if (i > 0) {
                bm.h3(new pt1((Object) this, (Object) editTextBoldCursor, z, i, (byte) 1), 50L);
                return;
            } else {
                this.A2 = false;
                return;
            }
        }
        u(true, false);
        editTextBoldCursor.requestFocus();
        if (z) {
            bm.g3(new dz1(this, editTextBoldCursor, (byte) 5));
        }
    }

    public final void d1(i22 i22Var) {
        long j = this.f2;
        m92 m92Var = this.U0;
        if (i22Var == m92Var) {
            j = m92Var.L;
        } else if (i22Var == this.p1) {
            j = 1;
        } else if (i22Var == this.r1) {
            j = 3;
        } else if (i22Var == this.v1) {
            j = 4;
        } else if (i22Var == this.q1) {
            j = 5;
        } else if (i22Var == this.u1) {
            j = 6;
        } else if (i22Var == this.s1) {
            j = 9;
        } else if (i22Var == this.x1) {
            j = 10;
        } else if (i22Var == this.y1) {
            j = 11;
        } else if (i22Var == this.t1) {
            j = 12;
        } else if (i22Var == this.z1) {
            j = 14;
        } else if (i22Var == this.A1) {
            j = 13;
        } else if (i22Var == this.B1) {
            j = 16;
        } else if (i22Var == this.C1) {
            j = 17;
        }
        e1(i22Var, j, true);
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != xw7.V0 && i != xw7.e5 && i != xw7.H1) {
            if (i == xw7.n5) {
                this.L0 = pk7.u1(znc.t0).H0();
            }
        } else {
            n22 n22Var = this.E2;
            if (n22Var != null) {
                n22Var.f();
            }
        }
    }

    @Override // hz, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        u12 u12Var;
        r12 r12Var;
        if (this.H1.x() || this.N) {
            return;
        }
        i22 i22Var = this.H1;
        o52 o52Var = this.C1;
        byte b = 0;
        boolean z = (i22Var != o52Var || o52Var == null || o52Var.W || o52Var.a1 == null) ? false : true;
        this.D1 = z;
        if (!z && (r12Var = this.N1) != null) {
            j(r12Var.getEditText());
        }
        if (!this.D1 && (u12Var = this.Y1) != null) {
            j(u12Var.getEditText());
        }
        e eVar = this.k1;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        boolean z2 = this.F4;
        byte b2 = 14;
        k0c k0cVar = this.a;
        if (z2 || eVar == null || this.H1.getSelectedItemsCount() <= 0 || this.G0) {
            int i = 0;
            while (true) {
                i22[] i22VarArr = this.F1;
                if (i >= i22VarArr.length) {
                    break;
                }
                i22 i22Var2 = i22VarArr[i];
                if (i22Var2 != null && this.H1 != i22Var2) {
                    i22Var2.x();
                }
                i++;
            }
            bm.s3(this, fp2.p(p0c.u0(p0c.U6, k0cVar), 0), true, new x02(this, b2));
            if (eVar != null) {
                bm.p3(this, eVar.isLightStatusBar());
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
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, eVar.getParentActivity());
        String M0 = wi6.M0(2131751355, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131751356, null);
        alertDialog$Builder.j(wi6.M0(2131751362, null), new x02(this, b));
        byte b3 = 3;
        alertDialog$Builder.g(wi6.M0(2131752564, null), new x02(this, b3));
        deVar.setOnCancelListener(new ht0(this, b3));
        deVar.O = new o1(this, b2);
        this.E4 = deVar;
        deVar.show();
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            r1c.X(textView, p0c.k7, k0cVar);
        }
    }

    public final int e0() {
        jc7 jc7Var;
        hc7 hc7Var;
        e eVar = this.k1;
        if (!(eVar instanceof zv1) || (jc7Var = ((zv1) eVar).y5) == null || (hc7Var = jc7Var.b) == null) {
            return 0;
        }
        return hc7Var.g.size();
    }

    public final void e1(i22 i22Var, long j, boolean z) {
        d72 d72Var;
        d72 d72Var2;
        int i;
        u22 u22Var = this;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (u22Var.z2 == null && u22Var.I1 == null && u22Var.V1 == null) {
            i22 i22Var2 = u22Var.H1;
            if (i22Var2 == i22Var) {
                i22Var2.V();
                return;
            }
            q82 q82Var = u22Var.t1;
            e eVar = u22Var.k1;
            if (i22Var == q82Var && !znc.h(u22Var.N2).p()) {
                new lv8(eVar, 39, false).show();
                return;
            }
            u22Var.w0.a(j == 1, z);
            u22Var.y0.c(Long.valueOf(j), z);
            u22Var.H2 = false;
            u22Var.F2 = false;
            u22Var.J2 = 0.0f;
            u22Var.I2.setVisibility(8);
            RadialProgressView radialProgressView = u22Var.G2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            o12 o12Var = u22Var.B2;
            o12Var.setAlpha(1.0f);
            o12Var.setTranslationY(u22Var.J2);
            int i2 = 0;
            while (true) {
                LongSparseArray longSparseArray = u22Var.G1;
                if (i2 >= longSparseArray.size()) {
                    break;
                }
                ((p32) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
                i2++;
            }
            u22Var.f2 = j;
            p12 p12Var = u22Var.C2;
            int childCount = p12Var.getChildCount();
            int i3 = 0;
            while (i3 < childCount) {
                View childAt = p12Var.getChildAt(i3);
                float f2 = f;
                if (childAt instanceof k22) {
                    ((k22) childAt).b(true);
                } else if (childAt instanceof j22) {
                    ((j22) childAt).a(true);
                }
                i3++;
                f = f2;
            }
            float f3 = f;
            u22Var.I1 = i22Var;
            dxa dxaVar = u22Var.h2;
            if (dxaVar != null) {
                dxaVar.v(false);
            }
            p52 p52Var = u22Var.i2;
            if (p52Var.d == f3) {
                u22Var.p1(u22Var.I1);
            }
            boolean z2 = u22Var.I1.r() != 0;
            if (p52Var.g != z2) {
                p52Var.g = z2;
                p52Var.a();
            }
            u22Var.R();
            u22Var.H1.D();
            i22 i22Var3 = u22Var.I1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = u22Var.p1;
            if (i22Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            u22Var.I1.T(u22Var.H1);
            u22Var.I1.setVisibility(0);
            u22Var.B(u22Var.I1);
            u22Var.J();
            if (i22Var.getParent() != null) {
                u22Var.d.removeView(u22Var.I1);
            }
            int indexOfChild = u22Var.d.indexOfChild(u22Var.H1);
            if (u22Var.I1.getParent() != u22Var.d) {
                O0(u22Var.I1);
                d22 d22Var = u22Var.d;
                i22 i22Var4 = u22Var.I1;
                if (i22Var4 != u22Var.u1) {
                    indexOfChild++;
                }
                d22Var.addView(i22Var4, indexOfChild, o6f.c(-1.0f, -1));
            }
            cs0 cs0Var = new cs0(u22Var, (byte) 7);
            i22 i22Var5 = u22Var.H1;
            boolean z3 = i22Var5 instanceof q72;
            a22 a22Var = u22Var.j1;
            if (z3 || (u22Var.I1 instanceof q72)) {
                int max = Math.max(u22Var.I1.getWidth(), u22Var.H1.getWidth());
                i22 i22Var6 = u22Var.I1;
                if (i22Var6 instanceof q72) {
                    i22Var6.setTranslationX(max);
                    i22 i22Var7 = u22Var.H1;
                    if ((i22Var7 instanceof ChatAttachAlertPhotoLayout) && (d72Var2 = ((ChatAttachAlertPhotoLayout) i22Var7).e0) != null) {
                        d72Var2.setVisibility(4);
                    }
                } else {
                    u22Var.H1.setTranslationX(-max);
                    i22 i22Var8 = u22Var.I1;
                    if (i22Var8 == chatAttachAlertPhotoLayout && (d72Var = ((ChatAttachAlertPhotoLayout) i22Var8).e0) != null) {
                        d72Var.setVisibility(0);
                    }
                }
                u22Var.I1.setAlpha(1.0f);
                u22Var.H1.setAlpha(1.0f);
                i22 i22Var9 = u22Var.H1;
                if (z) {
                    a22Var.getClass();
                    a22Var.a(i22Var9, valueOf);
                    u22Var.d.getViewTreeObserver().addOnPreDrawListener(new bh1(u22Var, i22Var, cs0Var, (byte) 1));
                } else {
                    i22Var9.E(1.0f);
                    u22Var.I1.E(1.0f);
                    u22Var.H1.u();
                    u22Var.I1.u();
                    u22Var.d.invalidate();
                    i22 i22Var10 = u22Var.H1;
                    Float valueOf2 = Float.valueOf(1.0f);
                    a22Var.getClass();
                    a22Var.a(i22Var10, valueOf2);
                    cs0Var.run();
                }
            } else if (z) {
                AnimatorSet animatorSet = u22Var.p2;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    u22Var.p2 = null;
                }
                u22Var.S0 = false;
                if (p52Var.f) {
                    p52Var.f = false;
                    u22Var.u0.a(false, true);
                    if (u22Var.b2 && u22Var.M1.getTag() == null) {
                        o12Var.setVisibility(0);
                    }
                    if (eVar != null) {
                        bm.p3(u22Var, eVar.isLightStatusBar());
                    }
                }
                u22Var.S();
                iz izVar = u22Var.f3;
                izVar.p = Math.max(izVar.k[0], f3);
                izVar.q = izVar.u;
                izVar.n = f3;
                izVar.o = f3;
                izVar.m = true;
                u22Var.I1.setAlpha(f3);
                i22 i22Var11 = u22Var.H1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat(u22Var.H1, a22Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(p52Var, p52.i, p52Var.d, 0.0f));
                animatorSet2.setDuration(180L);
                animatorSet2.setInterpolator(a73.f);
                u22Var = this;
                animatorSet2.addListener(new z12(u22Var, izVar, cs0Var, i22Var11, (byte) 0));
                u22Var.z2 = animatorSet2;
                i22 i22Var12 = u22Var.H1;
                a22Var.getClass();
                a22Var.a(i22Var12, valueOf);
                animatorSet2.start();
            } else {
                i22Var5.setAlpha(f3);
                cs0Var.run();
                u22Var.u1();
                u22Var.d.invalidate();
            }
            a aVar = u22Var.g2;
            if (aVar != null) {
                boolean z4 = i22Var instanceof p32;
                p32 p32Var = z4 ? (p32) i22Var : null;
                if (p32Var == null || !p32Var.i0) {
                    i = 0;
                    if (u22Var.l3) {
                        u22Var.l3 = false;
                        u22Var.b1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        u22Var.v1();
                        u22Var.B0();
                    }
                } else {
                    int customActionBarColorKey = p32Var.getCustomActionBarColorKey();
                    k0c k0cVar = u22Var.a;
                    int u0 = customActionBarColorKey >= 0 ? p0c.u0(customActionBarColorKey, k0cVar) : p32Var.getCustomActionBarBackground();
                    boolean z5 = p32Var.l0;
                    u22Var.b1 = z5;
                    u22Var.m3 = u0;
                    u22Var.l3 = true;
                    ww0 ww0Var = new ww0();
                    ww0Var.c(ww0Var.a, z5 ? u0 : 0, k0cVar);
                    ww0Var.c(ww0Var.b, z5 ? u0 : 0, k0cVar);
                    aVar.updateColors();
                    ww0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (dxaVar != null) {
                        int a = ww0Var.a(p0c.A6);
                        dxaVar.setTitleColor(a);
                        i = 0;
                        dxaVar.b0(a, false);
                        dxaVar.a0(ww0Var.a(p0c.o8), false);
                        dxaVar.f0();
                    } else {
                        i = 0;
                    }
                    u22Var.M(u0);
                }
                aVar.setForcedMenuWidth((j == 1 || j == 6 || j == 17 || z4) ? bm.M(46.0f) : j == 4 ? bm.M(84.0f) : i);
            }
        }
    }

    public final View[] f0() {
        o12 o12Var;
        o12 o12Var2;
        o12 o12Var3;
        jo joVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.p3;
        if (viewArr != null || (o12Var = this.M1) == null || (o12Var2 = this.Q1) == null || (o12Var3 = this.B2) == null || (joVar = this.I2) == null || (radialProgressView = this.G2) == null) {
            return viewArr;
        }
        View[] viewArr2 = {o12Var, o12Var2, o12Var3, joVar, radialProgressView};
        this.p3 = viewArr2;
        return viewArr2;
    }

    public final void f1(boolean z, Boolean bool) {
        u22 u22Var;
        if (this.s1 == null) {
            u22Var = this;
            q82 q82Var = new q82(u22Var, getContext(), false, this.a, bool);
            u22Var.s1 = q82Var;
            u22Var.F1[1] = q82Var;
            q82Var.setDelegate(new x02(u22Var, (byte) 18));
        } else {
            u22Var = this;
        }
        u22Var.e1(u22Var.s1, 9L, z);
    }

    @Override // hz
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

    public final TLRPC.Chat g0() {
        e eVar = this.k1;
        return eVar instanceof zv1 ? ((zv1) eVar).e : pk7.u1(this.N2).M0(Long.valueOf(-this.a1));
    }

    public final void g1(int i) {
        q22 q22Var = this.o3;
        int i2 = q22Var.c - i;
        if (i2 > 0) {
            i22 i22Var = this.H1;
            RecyclerView keyboardList = i22Var != null ? i22Var.getKeyboardList() : null;
            if (keyboardList != null && keyboardList.isShown() && keyboardList.getLayoutManager() != null) {
                i2 = Math.min(i2, Math.max(0, keyboardList.canScrollVertically(1) ? (keyboardList.computeVerticalScrollRange() - keyboardList.computeVerticalScrollOffset()) - keyboardList.computeVerticalScrollExtent() : 0));
            }
            if (i2 > 0) {
                q22Var.c -= i2;
                this.d.requestLayout();
            }
        }
    }

    @Override // hz
    public final ArrayList h() {
        ArrayList<t1c> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            i22[] i22VarArr = this.F1;
            if (i >= i22VarArr.length) {
                arrayList.add(new t1c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.c5));
                return arrayList;
            }
            i22 i22Var = i22VarArr[i];
            if (i22Var != null && (themeDescriptions = i22Var.getThemeDescriptions()) != null) {
                arrayList.addAll(themeDescriptions);
            }
            i++;
        }
    }

    public final float h0() {
        return r3.getMeasuredHeight() - ((1.0f - this.M1.getAlpha()) * (r3.getMeasuredHeight() - bm.M(84.0f)));
    }

    public final void h1(boolean z) {
        this.v3 = false;
        i22 i22Var = this.u3;
        if (i22Var != null) {
            this.u3 = null;
            i22Var.H();
        }
        i22 i22Var2 = this.H1;
        if (i22Var2 == null) {
            return;
        }
        this.u3 = i22Var2;
        q22 q22Var = this.o3;
        int i = q22Var.a;
        int i2 = this.b0;
        if (i2 < 0) {
            i2 = this.T.g;
        }
        this.w3 = Math.max(i, Math.max(0, i2 - this.T.e));
        this.x3 = q22Var.a;
        this.y3 = z;
        if ((this.H1 instanceof p32) && !this.H2) {
            this.B2.setVisibility(z ? 8 : 0);
        }
        this.u3.I(z);
    }

    public final nx3 i0() {
        i22 i22Var;
        return (this.h1 && ((i22Var = this.H1) == this.p1 || i22Var == this.w1)) ? this.Y1 : this.N1;
    }

    public final void i1() {
        i22 i22Var;
        int i;
        if (this.N1 == null || this.Y1 == null || (i22Var = this.H1) == null) {
            return;
        }
        if (i22Var.getOwnEmojiPanelView() != null) {
            i = this.H1.q() ? this.H1.getOwnEmojiPadding() : 0;
        } else {
            nx3 i0 = i0();
            int emojiPadding = i0.e ? i0.getEmojiPadding() : 0;
            if (i0.N) {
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

    public final long j0() {
        e eVar = this.k1;
        return eVar instanceof zv1 ? ((zv1) eVar).a() : this.a1;
    }

    public final int k0() {
        n12 n12Var;
        int N0 = N0() + bm.M(7.0f);
        return (!this.h1 || (n12Var = this.X1) == null || n12Var.getVisibility() != 0 || n12Var.getAlpha() <= 0.0f) ? N0 : bm.Y1(n12Var.getAlpha(), N0, n12Var.getMeasuredHeight() + bm.M(11.0f) + bm.M(1.0f) + l0());
    }

    public final void k1(boolean z, boolean z2) {
        i22 i22Var;
        this.u0.a(z, z2);
        p52 p52Var = this.i2;
        if (z != p52Var.f) {
            p52Var.f = z;
            AnimatorSet animatorSet = this.p2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.p2 = null;
            }
            o12 o12Var = this.B2;
            if (!z && this.b2 && this.M1.getTag() == null) {
                o12Var.setVisibility(0);
            }
            e eVar = this.k1;
            if (eVar != null) {
                if (z) {
                    bm.p3(this, fp2.h(p0c.u0(this.h3 ? p0c.ch : p0c.b5, this.a)) > 0.699999988079071d);
                } else {
                    bm.p3(this, eVar.isLightStatusBar());
                }
            }
            if (!z2) {
                if (z && this.b2 && ((i22Var = this.H1) == null || i22Var.X())) {
                    o12Var.setVisibility(4);
                }
                p52Var.b(z ? 1.0f : 0.0f);
                return;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.p2 = animatorSet2;
            animatorSet2.setDuration((long) (Math.abs((z ? 1.0f : 0.0f) - p52Var.d) * 180.0f));
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(p52Var, p52.i, z ? 1.0f : 0.0f));
            this.p2.playTogether(arrayList);
            this.p2.addListener(new a8((byte) 14, (Object) this, z));
            this.p2.setInterpolator(a73.g);
            this.p2.setDuration(220L);
            this.p2.start();
        }
    }

    public final int l0() {
        return (bm.M(6.0f) + (bm.M(23.0f) + ((N0() / 2) - bm.M(1.0f)))) - bm.M(11.0f);
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.P1;
        r12 r12Var = this.N1;
        r12Var.getLocationOnScreen(iArr);
        if (this.G4 != null) {
            i22 i22Var = this.H1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if ((i22Var == chatAttachAlertPhotoLayout || i22Var == this.w1) && this.h1) {
                n12 n12Var = this.X1;
                alpha = (n12Var.getAlpha() * n12Var.getMeasuredHeight()) + (n12Var.getY() - this.G4.getTop());
            } else {
                alpha = (-r12Var.getHeight()) - this.o3.a;
            }
            if (Math.abs(this.G4.getTranslationY() - alpha) > 0.5f) {
                this.G4.setTranslationY(alpha);
                this.G4.invalidate();
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.l0();
                }
            }
        }
        Q();
    }

    public final mxa m0() {
        if (this.d == null) {
            return null;
        }
        if (this.k2 == null) {
            mxa mxaVar = new mxa(getContext());
            this.k2 = mxaVar;
            this.d.addView(mxaVar, o6f.c(-1.0f, -1));
        }
        return this.k2;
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
            w12 w12Var = this.R1;
            if (selectedItemsCount == 0) {
                w12Var.g(0, i != 0);
                c1(false, i != 0);
            } else {
                if (c1(true, i != 0) || i == 0) {
                    w12Var.g(selectedItemsCount, i != 0);
                    w12Var.a();
                } else {
                    w12Var.g(selectedItemsCount, true);
                    w12Var.a();
                }
            }
            this.H1.P(selectedItemsCount);
            O(i != 0);
            if (this.H1 == this.p1 && ((this.k1 instanceof zv1) || this.Z1 != 0 || this.c2)) {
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
            fc7 fc7Var = this.L2;
            long O1 = (fc7Var == null || fc7Var.B5()) ? pk7.u1(this.N2).O1(j0()) : 0L;
            i22 i22Var = this.H1;
            w12Var.i(e0() + (i22Var != null ? i22Var.getSelectedItemsCount() : 0), O1, true);
            r12 r12Var = this.N1;
            if (r12Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) r12Var.getLayoutParams();
                int max = Math.max(bm.M(48.0f), w12Var.l());
                if (marginLayoutParams.rightMargin != max) {
                    marginLayoutParams.rightMargin = max;
                    r12Var.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public final int n0(i22 i22Var) {
        int q0 = (q0() + i22Var.getButtonsHideOffset()) - bm.M(13.0f);
        return i22Var == this.p1 ? Math.min(q0, k0()) : q0;
    }

    public final void n1(float f) {
        int i = 0;
        while (i < 2) {
            nx3 nx3Var = i == 0 ? this.N1 : this.Y1;
            n54 emojiView = nx3Var != null ? nx3Var.getEmojiView() : null;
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

    @Override // nb4
    public final void o0(float f, int i) {
        if (i == 6 && f == 0.0f && !this.i4) {
            E(true);
        }
    }

    public final void o1() {
        d55 d55Var = this.d1;
        if (d55Var != null) {
            d55Var.updateColors();
            d55Var.invalidateSelf();
        }
        d55 d55Var2 = this.c1;
        if (d55Var2 != null) {
            d55Var2.updateColors();
            d55Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g1;
            if (i >= arrayList.size()) {
                return;
            }
            ((d55) arrayList.get(i)).updateColors();
            ((d55) arrayList.get(i)).invalidateSelf();
            i++;
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        dxa dxaVar;
        if (this.T0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
                return;
            }
            return;
        }
        if (this.j2 && (dxaVar = this.h2) != null && dxaVar.Q()) {
            return;
        }
        a aVar = this.g2;
        if (aVar.o0) {
            aVar.r(true);
            return;
        }
        if (this.H1.s()) {
            return;
        }
        if (i0() == null || !i0().e) {
            super.onBackPressed();
        } else {
            i0().m(true);
        }
    }

    @Override // hz, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.k1;
        if (eVar != null) {
            bm.p3(this, eVar.isLightStatusBar());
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
        k0c k0cVar = this.a;
        if (z) {
            return p0c.u0(p0c.ch, k0cVar);
        }
        boolean a = k0cVar != null ? k0cVar.a() : p0c.I.o();
        Iterator it = this.y0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            de6 de6Var = (de6) it.next();
            long longValue = ((Long) de6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += de6Var.c();
            }
        }
        return fp2.f(u7f.a(f, 0.0f, 1.0f), p0c.u0(p0c.b5, k0cVar), p0c.u0(a ? p0c.U6 : p0c.c5, k0cVar));
    }

    public final void p1(i22 i22Var) {
        dxa dxaVar;
        boolean z = i22Var == null || i22Var.a0();
        p52 p52Var = this.i2;
        if (p52Var != null && p52Var.h != z) {
            p52Var.h = z;
            p52Var.a();
        }
        if (this.j2 != z) {
            this.j2 = z;
            if (!z && (dxaVar = this.h2) != null) {
                dxaVar.v(false);
            }
            this.g2.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b4  */
    @Override // hz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        float c;
        d22 d22Var;
        float a;
        int i;
        int i2;
        if (this.d == null || f0() == null || this.H1 == null) {
            return;
        }
        zy zyVar = this.H;
        ob4 ob4Var = zyVar.a;
        oqc oqcVar = zyVar.d;
        float f = (ob4Var.h && zyVar.s != 1 && this.T.g == 0) ? oqcVar.d.a : zyVar.w;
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
            c = oqcVar.d.a;
        } else {
            if (zyVar.E != null && zyVar.H > 0) {
                float f3 = this.T.g;
                float f4 = zyVar.G;
                if (f3 < f4) {
                    c = Math.max(f4, Math.min(zyVar.w, oqcVar.d.a));
                }
            }
            c = zyVar.c();
        }
        this.a0 = c;
        int max2 = Math.max(0, Math.round(c) - this.T.e);
        F(max2);
        n1(c);
        l1();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null && this.H1 == chatAttachAlertPhotoLayout) {
            chatAttachAlertPhotoLayout.l0();
        }
        int max3 = Math.max(0, r0() - this.T.e);
        q22 q22Var = this.o3;
        boolean z2 = q22Var.e == 0 && max3 > 0;
        q22Var.e = max3;
        i22 i22Var = this.H1;
        RecyclerView keyboardList = (max3 <= 0 || !I(i22Var)) ? null : i22Var.getKeyboardList();
        RecyclerView recyclerView = this.J3;
        if (recyclerView != keyboardList) {
            y yVar = this.K3;
            if (recyclerView != null) {
                recyclerView.w0(yVar);
            }
            this.J3 = keyboardList;
            if (keyboardList != null) {
                keyboardList.l(yVar);
            }
        }
        if (z2 && this.E3 == null && !this.S0 && this.I1 == null && this.z2 == null && I(i22Var)) {
            int currentItemTop = i22Var.getCurrentItemTop();
            int n0 = n0(i22Var);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > n0) {
                RecyclerView keyboardList2 = i22Var.getKeyboardList();
                keyboardList2.I0();
                this.E3 = keyboardList2;
                this.F3 = currentItemTop;
                this.G3 = n0;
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
                        keyboardList2.D0(currentItemTop - i4, xw7.Y3, a73.h);
                    }
                    if (this.u3 != null) {
                        if (!this.y3 || (i = this.w3) <= (i2 = this.x3)) {
                            int i5 = this.w3;
                            a = i5 > 0 ? u7f.a(max2 / i5, 0.0f, 1.0f) : x0() ? 1.0f : 0.0f;
                        } else {
                            a = u7f.a((max2 - i2) / (i - i2), 0.0f, 1.0f);
                        }
                        i22 i22Var2 = this.u3;
                        int i6 = this.b0;
                        if (i6 < 0) {
                            i6 = this.T.g;
                        }
                        i22Var2.G(a, Math.max(0, i6 - this.T.e) - q22Var.a);
                    }
                    int r0 = r0();
                    t0(r0);
                    if (this.v3 && (d22Var = this.d) != null && !d22Var.isLayoutRequested()) {
                        this.d.requestLayout();
                    }
                    if (!k() || Math.abs(c - r0) >= 1.0f) {
                    }
                    t0(r0);
                    if (zyVar.w == 0) {
                        boolean z3 = this.r3;
                        nx3 nx3Var = this.Y1;
                        nx3 nx3Var2 = this.N1;
                        if (z3) {
                            if (nx3Var2 != null) {
                                nx3Var2.e();
                            }
                            if (nx3Var != null) {
                                nx3Var.e();
                            }
                        }
                        int i7 = 0;
                        while (i7 < 2) {
                            nx3 nx3Var3 = i7 == 0 ? nx3Var2 : nx3Var;
                            if (nx3Var3 != null && nx3Var3.getEmojiView() != null && nx3Var3.getEmojiView().getVisibility() != 8 && !nx3Var3.e && !nx3Var3.N) {
                                nx3Var3.k();
                                nx3Var3.getEmojiView().setTranslationY(0.0f);
                            }
                            i7++;
                        }
                    }
                    g1(r0);
                    if (this.G) {
                        int i8 = q22Var.d;
                        int i9 = this.T.g;
                        if (i8 != i9) {
                            q22Var.d = i9;
                            this.d.requestLayout();
                            if ((this.H1 instanceof p32) && !this.H2) {
                                int i10 = 0;
                                while (true) {
                                    LongSparseArray longSparseArray = this.G1;
                                    if (i10 >= longSparseArray.size()) {
                                        break;
                                    }
                                    ((p32) longSparseArray.valueAt(i10)).setMeasureOffsetY(bm.M(84.0f));
                                    i10++;
                                }
                            }
                            i22 i22Var3 = this.H1;
                            if (i22Var3 != null) {
                                View findFocus = i22Var3.findFocus();
                                if (findFocus instanceof EditText) {
                                    findFocus.requestRectangleOnScreen(new Rect(0, 0, findFocus.getWidth(), findFocus.getHeight()), false);
                                }
                            }
                        }
                    }
                    i22 i22Var4 = this.u3;
                    if (i22Var4 != null) {
                        this.u3 = null;
                        i22Var4.H();
                        this.d.requestLayout();
                        return;
                    }
                    return;
                }
            }
        }
        RecyclerView recyclerView2 = this.E3;
        if (recyclerView2 != null && !this.D3) {
            if (i22Var != null && i22Var.getKeyboardList() == recyclerView2 && this.I1 == null && recyclerView2.H) {
                int currentItemTop2 = i22Var.getCurrentItemTop();
                if (currentItemTop2 != Integer.MAX_VALUE) {
                    if (max3 == 0) {
                        int i11 = this.G3;
                        if (currentItemTop2 <= i11) {
                            this.E3 = null;
                        } else {
                            this.D3 = true;
                            recyclerView2.D0(currentItemTop2 - i11, xw7.Y3, a73.h);
                        }
                    } else {
                        float a2 = u7f.a((max2 - this.I3) / this.H3, 0.0f, 1.0f);
                        int round = Math.round(bm.Y1(a2, this.F3, this.G3));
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
        n12 n12Var = this.X1;
        return r0 + (n12Var != null ? (int) (n12Var.getAlpha() * n12Var.getMeasuredHeight()) : 0);
    }

    public final void q1(i22 i22Var, int i) {
        int currentItemTop;
        i22 i22Var2;
        if (i22Var == null || (currentItemTop = i22Var.getCurrentItemTop()) == Integer.MAX_VALUE) {
            return;
        }
        boolean z = false;
        if (i22Var == this.H1) {
            this.Y3 = currentItemTop;
            RecyclerView recyclerView = this.E3;
            if (recyclerView != null && (currentItemTop <= this.G3 || (this.D3 && recyclerView.getScrollState() == 0))) {
                this.E3 = null;
                this.D3 = false;
            }
            t1();
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i22Var.getLayoutParams();
        int k = xr1.k(11.0f, layoutParams == null ? 0 : layoutParams.topMargin, currentItemTop);
        i22 i22Var3 = this.H1;
        char c = i22Var3 == i22Var ? (char) 0 : (char) 1;
        if ((i22Var3 instanceof q72) || (this.I1 instanceof q72)) {
            Object obj = this.z2;
            if ((obj instanceof l1b) && ((l1b) obj).f) {
                z = true;
            }
        }
        int[] iArr = this.f3.b;
        if (iArr[c] != k || z) {
            iArr[c] = k;
            this.d.invalidate();
        }
        if (i == 0 || i22Var != (i22Var2 = this.H1)) {
            return;
        }
        RecyclerView keyboardList = i22Var2 != null ? i22Var2.getKeyboardList() : null;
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
        ep7 ep7Var;
        if (this.p1 == null || (ep7Var = this.r2) == null) {
            return;
        }
        boolean z2 = !ChatAttachAlertPhotoLayout.i0();
        ep7Var.e = z2;
        if (!z) {
            ep7Var.f.a(z2);
        }
        ep7Var.invalidateSelf();
        E(true);
    }

    public final float s0(iz izVar) {
        float N0 = N0() - ((r0 - bm.M(46.0f)) / 2.0f);
        return Math.max(N0, (izVar.u - this.X1.getTop()) + bm.V1(bm.Y1(this.g4, bm.M(13.0f), l0()) + bm.M(9.0f), N0 - bm.M(1.0f), this.g4));
    }

    public final void s1(boolean z) {
        i22 i22Var = this.p1;
        if (!z) {
            d1(i22Var);
            return;
        }
        if (this.N0) {
            if (this.w1 == null) {
                Context context = getContext();
                k0c k0cVar = this.z0;
                if (k0cVar == null) {
                    k0cVar = this.a;
                }
                q72 q72Var = new q72(this, k0cVar, context);
                q72Var.P = 0.0f;
                q72Var.Q = 0.0f;
                q72Var.R = 0.0f;
                q72Var.S = 0.0f;
                q72Var.T = 0.0f;
                q72Var.U = 0.0f;
                q72Var.V = null;
                q72Var.W = false;
                q72Var.b0 = 0.0f;
                q72Var.f0 = false;
                q72Var.h0 = TLObject.FLAG_31;
                q72Var.i0 = false;
                u22 u22Var = q72Var.d;
                q72Var.j0 = !u22Var.o();
                q72Var.J = k0cVar;
                q72Var.n = true;
                q72Var.setWillNotDraw(false);
                TextView textView = new TextView(context);
                q72Var.O = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = p0c.d5;
                k0c k0cVar2 = q72Var.c;
                r1c.X(textView, i, k0cVar2);
                textView.setText(wi6.M0(2131753943, null));
                textView.setTypeface(bm.o());
                textView.setCompoundDrawablePadding(bm.M(4.0f));
                textView.setPadding(0, 0, bm.M(10.0f), 0);
                textView.setAlpha(0.0f);
                cv cvVar = new cv(q72Var, context, k0cVar2, (byte) 10);
                q72Var.K = cvVar;
                cvVar.setAdapter(new js(q72Var, (byte) 3));
                cc6 cc6Var = new cc6(1, false);
                q72Var.L = cc6Var;
                cvVar.setLayoutManager(cc6Var);
                cvVar.setClipChildren(false);
                cvVar.setClipToPadding(false);
                cvVar.setOverScrollMode(2);
                cvVar.setVerticalScrollBarEnabled(false);
                p72 p72Var = new p72(q72Var, context);
                q72Var.M = p72Var;
                p72Var.setClipToPadding(true);
                p72Var.setClipChildren(true);
                q72Var.addView(cvVar, o6f.c(-1.0f, -1));
                q72Var.setBlur3Capture(cvVar);
                q72Var.e0 = u22Var.p1;
                p72Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = q72Var.e0;
                p72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                p72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                p72Var.c();
                UndoView undoView = new UndoView(context, null, false, u22Var.z0);
                q72Var.N = undoView;
                undoView.setEnterOffsetMargin(bm.M(32.0f));
                q72Var.addView(undoView, o6f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                q72Var.c0 = context.getResources().getDrawable(R.drawable.play_mini_video);
                this.w1 = q72Var;
                q72Var.bringToFront();
            }
            i22 i22Var2 = this.H1;
            q72 q72Var2 = this.w1;
            if (i22Var2 != q72Var2) {
                i22Var = q72Var2;
            }
            d1(i22Var);
        }
    }

    @Override // hz, android.app.Dialog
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
        q22 q22Var = this.o3;
        if (i > q22Var.c) {
            q22Var.c = i;
            d22 d22Var = this.d;
            if (d22Var != null) {
                d22Var.requestLayout();
            }
        }
    }

    public final void t1() {
        boolean z;
        i22 i22Var = this.H1;
        if (i22Var == null || this.i2 == null || this.Y3 == Integer.MAX_VALUE || this.f3.m) {
            return;
        }
        i22 i22Var2 = this.I1;
        if (i22Var2 == null || !((i22Var instanceof q72) || (i22Var2 instanceof q72))) {
            this.Z3 = q0();
            if (this.E3 == null) {
                if (nu9.f(13.0f, q0(), this.Y3) > this.H1.getButtonsHideOffset()) {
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
        nx3 i0;
        this.L3 = true;
        J();
        d22 d22Var = this.d;
        View findFocus = d22Var != null ? d22Var.findFocus() : null;
        if (findFocus != null && this.G) {
            j(findFocus);
        }
        i22 i22Var = this.H1;
        if ((i22Var == null || !i22Var.m()) && (i0 = i0()) != null && i0.e) {
            i0.m(true);
        }
    }

    public final void u1() {
        n12 n12Var = this.X1;
        if (n12Var == null) {
            return;
        }
        n12Var.setTranslationY(s0(this.f3));
        if (this.h1) {
            l1();
        }
        Q();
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
        u22 u22Var;
        a64 a64Var;
        d72 d72Var;
        px4 px4Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        i22 i22Var;
        i22 i22Var2;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2;
        boolean isShowing = isShowing();
        p52 p52Var = this.i2;
        o12 o12Var = this.B2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = this.p1;
        if (!isShowing) {
            Object obj = this.z2;
            if (obj != null) {
                this.z2 = null;
                if (obj instanceof Animator) {
                    ((Animator) obj).cancel();
                } else if (obj instanceof l1b) {
                    ((l1b) obj).d();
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
                J();
                l1b l1bVar = this.R3;
                if (l1bVar != null) {
                    this.R3 = null;
                    l1bVar.d();
                }
                AnimatorSet animatorSet2 = this.S3;
                if (animatorSet2 != null) {
                    this.S3 = null;
                    animatorSet2.cancel();
                }
                i22 i22Var3 = this.I1;
                if (i22Var3 != null) {
                    this.I1 = null;
                    i22 i22Var4 = this.H1;
                    if (i22Var3 == chatAttachAlertPhotoLayout3) {
                        if (i22Var4 != null && i22Var4 != chatAttachAlertPhotoLayout3) {
                            Y(i22Var4);
                        }
                        this.H1 = chatAttachAlertPhotoLayout3;
                        this.s4 = true;
                    } else if (i22Var3 != i22Var4) {
                        Y(i22Var3);
                        if (this.H1 == chatAttachAlertPhotoLayout3) {
                            this.s4 = true;
                        }
                    }
                }
                i22 i22Var5 = this.H1;
                q72 q72Var = this.w1;
                if (i22Var5 == q72Var && q72Var != null) {
                    Y(q72Var);
                    this.H1 = chatAttachAlertPhotoLayout3;
                    this.s4 = true;
                }
                this.i1 = 0.0f;
                i22[] i22VarArr = {chatAttachAlertPhotoLayout3, this.w1};
                for (int i = 0; i < 2; i++) {
                    i22 i22Var6 = i22VarArr[i];
                    if (i22Var6 != null) {
                        i22Var6.setTranslationX(0.0f);
                        i22Var6.setTranslationY(0.0f);
                        i22Var6.setAlpha(1.0f);
                    }
                }
                R();
                dxa dxaVar = this.h2;
                if (dxaVar != null) {
                    dxaVar.v(false);
                }
                if (p52Var != null) {
                    p52Var.f = false;
                    p52Var.b(0.0f);
                    if (p52Var.e != 0.0f) {
                        p52Var.e = 0.0f;
                        p52Var.a();
                    }
                }
                this.u0.a(false, false);
                this.g4 = 0.0f;
                i22 i22Var7 = this.j4;
                this.j4 = null;
                if (i22Var7 != null) {
                    i22Var7.B(false);
                }
                this.k4 = null;
                this.l4 = null;
                this.m4 = (byte) 0;
                this.n4 = 0;
                if (this.b2 && o12Var != null) {
                    o12Var.setVisibility(0);
                }
                this.S0 = false;
                this.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                this.Z3 = TLObject.FLAG_31;
                iz izVar = this.f3;
                izVar.m = false;
                izVar.r = false;
                izVar.n = 0.0f;
                izVar.o = 0.0f;
                izVar.s = 0.0f;
                izVar.t = 0.0f;
                int[] iArr = izVar.b;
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
        o12Var.setAlpha(1.0f);
        o12Var.setTranslationY(0.0f);
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.G1;
            if (i2 >= longSparseArray.size()) {
                break;
            }
            ((p32) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
            i2++;
        }
        byte b = this.Z1;
        e eVar = this.k1;
        if (b != 2) {
            if (eVar instanceof zv1) {
                zv1 zv1Var = (zv1) eVar;
                chat = zv1Var.e;
                user = zv1Var.i();
            } else {
                long j = this.a1;
                int i3 = this.N2;
                if (j >= 0) {
                    user = pk7.u1(i3).Z1(Long.valueOf(this.a1));
                    chat = null;
                } else if (j < 0) {
                    chat = pk7.u1(i3).M0(Long.valueOf(-this.a1));
                    user = null;
                }
            }
            z = eVar instanceof zv1;
            if ((z && this.Z1 != 2) || chat != null || user != null) {
                if (chat != null) {
                    this.P2 = bf2.p(chat);
                    this.Q2 = bf2.u(chat);
                    this.R2 = bf2.o(chat);
                    this.S2 = bf2.r(chat);
                    this.T2 = !bf2.V(chat) && bf2.r(chat);
                    this.U2 = bf2.q(chat);
                    this.O2 = bf2.l(chat);
                } else {
                    this.S2 = moc.v(user) || moc.D(user);
                    this.T2 = !z || ((zv1) eVar).h == null;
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
            r12 r12Var = this.N1;
            if (z || this.Z1 == 2) {
                r12Var.setVisibility(this.X0 ? 0 : 4);
            }
            boolean z3 = this.Q2;
            boolean z4 = this.P2;
            boolean z5 = this.O2;
            u22Var = chatAttachAlertPhotoLayout3.d;
            a64Var = chatAttachAlertPhotoLayout3.T;
            boolean z6 = !z3 || z4;
            chatAttachAlertPhotoLayout3.H0 = z6;
            chatAttachAlertPhotoLayout3.I0 = z3;
            chatAttachAlertPhotoLayout3.J0 = z4;
            chatAttachAlertPhotoLayout3.L0 = z5;
            d72Var = chatAttachAlertPhotoLayout3.e0;
            if (d72Var != null) {
                d72Var.setAlpha(z6 ? 1.0f : 0.2f);
                chatAttachAlertPhotoLayout3.e0.setEnabled(chatAttachAlertPhotoLayout3.H0);
            }
            chatAttachAlertPhotoLayout3.o1 = wy4.a().d;
            chatAttachAlertPhotoLayout3.p1 = null;
            bm.r(chatAttachAlertPhotoLayout3.q1);
            if (!((u22Var.k1 instanceof zv1) && u22Var.g0() == null) && u22Var.Z1 == 0) {
                sy4 sy4Var = chatAttachAlertPhotoLayout3.o1;
                chatAttachAlertPhotoLayout3.m1 = sy4Var != null ? sy4Var.e : null;
                if (chatAttachAlertPhotoLayout3.H0) {
                    a64Var.setText(wi6.M0(2131747777, null));
                    a64Var.a(0, 0, 0);
                } else {
                    TLRPC.Chat g0 = u22Var.g0();
                    a64Var.a(R.raw.media_forbidden, xw7.f2, xw7.f2);
                    if (bf2.P(7, g0)) {
                        a64Var.setText(wi6.M0(2131749232, null));
                    } else if (bm.F1(g0.banned_rights)) {
                        a64Var.setText(wi6.a0("AttachMediaRestrictedForever", null, 2131753940, new Object[0]));
                    } else {
                        a64Var.setText(wi6.a0("AttachMediaRestricted", null, 2131753941, wi6.v(g0.banned_rights.until_date)));
                    }
                }
            } else {
                sy4 sy4Var2 = chatAttachAlertPhotoLayout3.o1;
                chatAttachAlertPhotoLayout3.m1 = sy4Var2 == null ? null : chatAttachAlertPhotoLayout3.P0() ? sy4Var2.e : sy4Var2.f;
            }
            chatAttachAlertPhotoLayout3.h1 = chatAttachAlertPhotoLayout3.B0();
            chatAttachAlertPhotoLayout3.q0();
            if (!PhotoViewer.s0().W0()) {
                ((SparseArray) ChatAttachAlertPhotoLayout.V1.b).clear();
            }
            chatAttachAlertPhotoLayout3.a1(false);
            chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.O.setText(wi6.M0(2131752194, null));
            chatAttachAlertPhotoLayout3.d.E(true);
            px4Var = chatAttachAlertPhotoLayout3.m1;
            chatAttachAlertPhotoLayout3.l1 = px4Var;
            if (px4Var == null || chatAttachAlertPhotoLayout3.o1 != null) {
                chatAttachAlertPhotoLayout3.s1 = false;
                if (a64Var != null) {
                    a64Var.c();
                }
            }
            chatAttachAlertPhotoLayout3.U0();
            r12Var.m(true);
            this.Y1.m(true);
            this.A2 = false;
            u(false, false);
            if (!this.P0 || this.Q0) {
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                if (this.u1 == null) {
                    c62 c62Var = new c62(this, getContext(), this.a, (this.I0 || this.Q0 || this.V2) ? false : true);
                    this.u1 = c62Var;
                    this.F1[5] = c62Var;
                    a62 a62Var = this.v4;
                    if (a62Var != null) {
                        c62Var.setDelegate(a62Var);
                    } else {
                        c62Var.setDelegate(new x02(this, (byte) 12));
                    }
                }
                this.f2 = 5L;
                i22Var = this.u1;
            } else if (this.O0) {
                L0(false);
                i22Var = this.v1;
                this.f2 = 4L;
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            } else {
                fc7 fc7Var = this.L2;
                if (fc7Var != null) {
                    int i4 = this.K2;
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    if (i4 == -1) {
                        this.b2 = true;
                        if (fc7Var.S3()) {
                            J0(false);
                            i22Var = this.r1;
                            this.f2 = 3L;
                        } else if (this.L2.e3()) {
                            L0(false);
                            i22Var = this.v1;
                            this.f2 = 4L;
                        } else {
                            this.f2 = 1L;
                        }
                    } else {
                        if (i4 == 2) {
                            J0(false);
                            i22Var = this.r1;
                            this.f2 = 3L;
                        } else if (i4 == 1) {
                            L0(false);
                            i22Var = this.v1;
                            this.f2 = 4L;
                        } else {
                            this.f2 = 1L;
                            i22Var = chatAttachAlertPhotoLayout;
                        }
                        this.b2 = false;
                    }
                } else {
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    this.b2 = this.Z1 == 0 && !this.c2;
                    this.f2 = 1L;
                }
                i22Var = chatAttachAlertPhotoLayout;
            }
            o12Var.setVisibility(this.b2 ? 0 : 8);
            if (this.H1 == i22Var || this.s4) {
                R();
                i22Var2 = this.H1;
                if (i22Var2 != i22Var) {
                    this.d.removeView(i22Var2);
                    this.H1.D();
                    this.H1.setVisibility(8);
                    this.H1.C();
                }
                this.s4 = false;
                this.H1 = i22Var;
                this.J = true;
                if (i22Var.getParent() == null) {
                    O0(this.H1);
                    this.d.addView(this.H1, 0, o6f.c(-1.0f, -1));
                }
                i22Var.setAlpha(1.0f);
                i22Var.setVisibility(0);
                i22Var.T(null);
                i22Var.U();
                p1(i22Var);
                z2 = i22Var.r() != 0;
                if (p52Var.g != z2) {
                    p52Var.g = z2;
                    p52Var.a();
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
            i0().setText("");
            this.D2.g1(0, 1000000);
        }
        user = null;
        chat = null;
        z = eVar instanceof zv1;
        if (z) {
            if (chat != null) {
            }
            if (this.H0) {
            }
            if (this.V2) {
            }
            r12 r12Var2 = this.N1;
            if (z) {
            }
            r12Var2.setVisibility(this.X0 ? 0 : 4);
            boolean z32 = this.Q2;
            boolean z42 = this.P2;
            boolean z52 = this.O2;
            u22Var = chatAttachAlertPhotoLayout3.d;
            a64Var = chatAttachAlertPhotoLayout3.T;
            if (z32) {
            }
            chatAttachAlertPhotoLayout3.H0 = z6;
            chatAttachAlertPhotoLayout3.I0 = z32;
            chatAttachAlertPhotoLayout3.J0 = z42;
            chatAttachAlertPhotoLayout3.L0 = z52;
            d72Var = chatAttachAlertPhotoLayout3.e0;
            if (d72Var != null) {
            }
            chatAttachAlertPhotoLayout3.o1 = wy4.a().d;
            chatAttachAlertPhotoLayout3.p1 = null;
            bm.r(chatAttachAlertPhotoLayout3.q1);
            if (u22Var.k1 instanceof zv1) {
            }
            sy4 sy4Var3 = chatAttachAlertPhotoLayout3.o1;
            chatAttachAlertPhotoLayout3.m1 = sy4Var3 != null ? sy4Var3.e : null;
            if (chatAttachAlertPhotoLayout3.H0) {
            }
            chatAttachAlertPhotoLayout3.h1 = chatAttachAlertPhotoLayout3.B0();
            chatAttachAlertPhotoLayout3.q0();
            if (!PhotoViewer.s0().W0()) {
            }
            chatAttachAlertPhotoLayout3.a1(false);
            chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.O.setText(wi6.M0(2131752194, null));
            chatAttachAlertPhotoLayout3.d.E(true);
            px4Var = chatAttachAlertPhotoLayout3.m1;
            chatAttachAlertPhotoLayout3.l1 = px4Var;
            if (px4Var == null) {
            }
            chatAttachAlertPhotoLayout3.s1 = false;
            if (a64Var != null) {
            }
            chatAttachAlertPhotoLayout3.U0();
            r12Var2.m(true);
            this.Y1.m(true);
            this.A2 = false;
            u(false, false);
            if (this.P0) {
            }
            chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            if (this.u1 == null) {
            }
            this.f2 = 5L;
            i22Var = this.u1;
            o12Var.setVisibility(this.b2 ? 0 : 8);
            if (this.H1 == i22Var) {
            }
            R();
            i22Var2 = this.H1;
            if (i22Var2 != i22Var) {
            }
            this.s4 = false;
            this.H1 = i22Var;
            this.J = true;
            if (i22Var.getParent() == null) {
            }
            i22Var.setAlpha(1.0f);
            i22Var.setVisibility(0);
            i22Var.T(null);
            i22Var.U();
            p1(i22Var);
            if (i22Var.r() != 0) {
            }
            if (p52Var.g != z2) {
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
            i0().setText("");
            this.D2.g1(0, 1000000);
        }
        if (chat != null) {
        }
        if (this.H0) {
        }
        if (this.V2) {
        }
        r12 r12Var22 = this.N1;
        if (z) {
        }
        r12Var22.setVisibility(this.X0 ? 0 : 4);
        boolean z322 = this.Q2;
        boolean z422 = this.P2;
        boolean z522 = this.O2;
        u22Var = chatAttachAlertPhotoLayout3.d;
        a64Var = chatAttachAlertPhotoLayout3.T;
        if (z322) {
        }
        chatAttachAlertPhotoLayout3.H0 = z6;
        chatAttachAlertPhotoLayout3.I0 = z322;
        chatAttachAlertPhotoLayout3.J0 = z422;
        chatAttachAlertPhotoLayout3.L0 = z522;
        d72Var = chatAttachAlertPhotoLayout3.e0;
        if (d72Var != null) {
        }
        chatAttachAlertPhotoLayout3.o1 = wy4.a().d;
        chatAttachAlertPhotoLayout3.p1 = null;
        bm.r(chatAttachAlertPhotoLayout3.q1);
        if (u22Var.k1 instanceof zv1) {
        }
        sy4 sy4Var32 = chatAttachAlertPhotoLayout3.o1;
        chatAttachAlertPhotoLayout3.m1 = sy4Var32 != null ? sy4Var32.e : null;
        if (chatAttachAlertPhotoLayout3.H0) {
        }
        chatAttachAlertPhotoLayout3.h1 = chatAttachAlertPhotoLayout3.B0();
        chatAttachAlertPhotoLayout3.q0();
        if (!PhotoViewer.s0().W0()) {
        }
        chatAttachAlertPhotoLayout3.a1(false);
        chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.O.setText(wi6.M0(2131752194, null));
        chatAttachAlertPhotoLayout3.d.E(true);
        px4Var = chatAttachAlertPhotoLayout3.m1;
        chatAttachAlertPhotoLayout3.l1 = px4Var;
        if (px4Var == null) {
        }
        chatAttachAlertPhotoLayout3.s1 = false;
        if (a64Var != null) {
        }
        chatAttachAlertPhotoLayout3.U0();
        r12Var22.m(true);
        this.Y1.m(true);
        this.A2 = false;
        u(false, false);
        if (this.P0) {
        }
        chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
        if (this.u1 == null) {
        }
        this.f2 = 5L;
        i22Var = this.u1;
        o12Var.setVisibility(this.b2 ? 0 : 8);
        if (this.H1 == i22Var) {
        }
        R();
        i22Var2 = this.H1;
        if (i22Var2 != i22Var) {
        }
        this.s4 = false;
        this.H1 = i22Var;
        this.J = true;
        if (i22Var.getParent() == null) {
        }
        i22Var.setAlpha(1.0f);
        i22Var.setVisibility(0);
        i22Var.T(null);
        i22Var.U();
        p1(i22Var);
        if (i22Var.r() != 0) {
        }
        if (p52Var.g != z2) {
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
        i0().setText("");
        this.D2.g1(0, 1000000);
    }

    public final void v1() {
        dxa dxaVar = this.h2;
        if (dxaVar == null) {
            return;
        }
        boolean z = this.h3;
        int i = z ? p0c.Qg : p0c.d5;
        k0c k0cVar = this.a;
        int u0 = p0c.u0(i, k0cVar);
        dxaVar.setTitleColor(u0);
        dxaVar.b0(u0, false);
        dxaVar.a0(p0c.u0(z ? p0c.Rg : p0c.C5, k0cVar), false);
        dxaVar.updateColors();
    }

    public final boolean w0() {
        if (!this.h1) {
            return false;
        }
        i22 i22Var = this.H1;
        return i22Var == this.p1 || i22Var == this.w1;
    }

    public final void w1() {
        u1();
        this.y2.invalidate();
        this.X1.invalidate();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.l0();
        }
        l1();
        Q();
    }

    public final boolean x0() {
        int i = this.b0;
        if (i < 0) {
            i = this.T.g;
        }
        return i > bm.M(20.0f);
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            Q();
            return;
        }
        if (i == 3) {
            P();
            return;
        }
        if (i == 4) {
            P();
            return;
        }
        if (i == 5) {
            P();
            w12 w12Var = this.R1;
            if (w12Var != null) {
                w12Var.setEphemeralFactor(f);
                w12Var.setSameWidthFactor(f);
                return;
            }
            return;
        }
        if (i == 6) {
            this.g4 = f;
            p52 p52Var = this.i2;
            if (p52Var != null && p52Var.e != f) {
                p52Var.e = f;
                p52Var.a();
            }
            d22 d22Var = this.d;
            if (d22Var != null) {
                d22Var.invalidate();
            }
        }
    }

    public final boolean y0(View view) {
        i22 i22Var = this.H1;
        return r0() > this.T.e && this.I1 == null && I(i22Var) && i22Var.getKeyboardList() == view;
    }

    public u22(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
