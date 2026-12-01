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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class j22 extends jy implements kr7, tx0, y94 {
    public final hn A0;
    public q42 A1;
    public boolean A2;
    public ValueAnimator A3;
    public boolean A4;
    public final hn B0;
    public w82 B1;
    public final d12 B2;
    public int B3;
    public boolean B4;
    public final ImageView C0;
    public c52 C1;
    public final e12 C2;
    public int C3;
    public p1 C4;
    public final gc D0;
    public boolean D1;
    public final a86 D2;
    public boolean D3;
    public boolean D4;
    public final ImageView E0;
    public float E1;
    public final c22 E2;
    public RecyclerView E3;
    public hd E4;
    public final gc F0;
    public final x12[] F1;
    public boolean F2;
    public int F3;
    public boolean F4;
    public boolean G0;
    public final LongSparseArray G1;
    public final RadialProgressView G2;
    public int G3;
    public zb1 G4;
    public boolean H0;
    public x12 H1;
    public boolean H2;
    public int H3;
    public final x05 H4;
    public boolean I0;
    public x12 I1;
    public final hn I2;
    public int I3;
    public final b25 I4;
    public int J0;
    public final ul0 J1;
    public float J2;
    public RecyclerView J3;
    public final d25 J4;
    public c K0;
    public final ul0 K1;
    public int K2;
    public final y K3;
    public final wl0 K4;
    public int L0;
    public final f12 L1;
    public z77 L2;
    public boolean L3;
    public final xr0 L4;
    public int M0;
    public final d12 M1;
    public boolean M2;
    public final int[] M3;
    public int M4;
    public boolean N0;
    public final g12 N1;
    public final int N2;
    public final int[] N3;
    public boolean O0;
    public final ImageView O1;
    public boolean O2;
    public final dl1 O3;
    public boolean P0;
    public final int[] P1;
    public boolean P2;
    public View P3;
    public boolean Q0;
    public final d12 Q1;
    public boolean Q2;
    public final p12 Q3;
    public wq5 R0;
    public final l12 R1;
    public boolean R2;
    public uua R3;
    public boolean S0;
    public final TextPaint S1;
    public boolean S2;
    public AnimatorSet S3;
    public final o38 T0;
    public final RectF T1;
    public boolean T2;
    public co1 T3;
    public x82 U0;
    public final Paint U1;
    public boolean U2;
    public ValueAnimator U3;
    public yq5 V0;
    public AnimatorSet V1;
    public boolean V2;
    public int V3;
    public boolean W0;
    public long W1;
    public int W2;
    public int W3;
    public boolean X0;
    public final c12 X1;
    public boolean X2;
    public boolean X3;
    public f42 Y0;
    public final j12 Y1;
    public boolean Y2;
    public int Y3;
    public q22 Z0;
    public byte Z1;
    public float Z2;
    public int Z3;
    public long a1;
    public ig0 a2;
    public float a3;
    public final rs1 a4;
    public boolean b1;
    public boolean b2;
    public ValueAnimator b3;
    public final xx b4;
    public final p15 c1;
    public boolean c2;
    public int c3;
    public boolean c4;
    public final p15 d1;
    public boolean d2;
    public d22 d3;
    public final Paint d4;
    public final b12 e1;
    public final float e2;
    public p72 e3;
    public final ArrayList e4;
    public final Rect f1;
    public long f2;
    public final ky f3;
    public int f4;
    public final ArrayList g1;
    public final a g2;
    public boolean g3;
    public float g4;
    public boolean h1;
    public final lqa h2;
    public final boolean h3;
    public final qm0 h4;
    public float i1;
    public final d52 i2;
    public boolean i3;
    public boolean i4;
    public final p12 j1;
    public boolean j2;
    public final ArrayList j3;
    public x12 j4;
    public final e k1;
    public uqa k2;
    public final Rect k3;
    public CharSequence k4;
    public final boolean l1;
    public final sqa l2;
    public boolean l3;
    public Runnable l4;
    public dy1 m1;
    public final sqa m2;
    public int m3;
    public byte m4;
    public yx0 n1;
    public final sqa n2;
    public final ArrayList n3;
    public int n4;
    public boolean o1;
    public final sqa o2;
    public final f22 o3;
    public final RectF o4;
    public final ChatAttachAlertPhotoLayout p1;
    public AnimatorSet p2;
    public View[] p3;
    public final RectF p4;
    public w32 q1;
    public final r7 q2;
    public boolean q3;
    public boolean q4;
    public t22 r1;
    public final zk7 r2;
    public boolean r3;
    public float r4;
    public final qm0 s0;
    public b82 s1;
    public final r7 s2;
    public boolean s3;
    public boolean s4;
    public final qm0 t0;
    public b82 t1;
    public kj5 t2;
    public final gr0 t3;
    public boolean t4;
    public final qm0 u0;
    public p52 u1;
    public final r7 u2;
    public x12 u3;
    public boolean u4;
    public final qm0 v0;
    public p42 v1;
    public final qx0 v2;
    public boolean v3;
    public n52 v4;
    public final qm0 w0;
    public c72 w1;
    public final r7 w2;
    public int w3;
    public boolean w4;
    public final qm0 x0;
    public h32 x1;
    public boolean x2;
    public int x3;
    public boolean x4;
    public final rf9 y0;
    public g82 y1;
    public final s12 y2;
    public boolean y3;
    public File y4;
    public mv1 z0;
    public q42 z1;
    public Object z2;
    public float z3;
    public double[] z4;

    public j22(Context context, e eVar, boolean z, boolean z2, boolean z3, final atb atbVar) {
        super(context, atbVar);
        b25 b25Var;
        wl0 wl0Var;
        wl0 wl0Var2;
        g25 g25Var;
        g25 g25Var2;
        x05 x05Var;
        int i;
        int i2;
        q53 q53Var = q53.h;
        this.s0 = new qm0(0, this, q53Var, 380L, false);
        this.t0 = new qm0(1, this, q53Var, 380L, false);
        this.u0 = new qm0(2, this, q53Var, 380L, false);
        this.v0 = new qm0(3, this, q53Var, 380L, false);
        this.w0 = new qm0(4, this, q53Var, 380L, true);
        this.x0 = new qm0(5, this, q53Var, 320L, false);
        byte b = 1;
        rf9 rf9Var = new rf9(new l02(this, b), q53Var, 380L);
        this.y0 = rf9Var;
        this.N0 = false;
        this.O0 = false;
        this.P0 = false;
        this.Q0 = false;
        this.f1 = new Rect();
        this.g1 = new ArrayList();
        this.i1 = 0.0f;
        this.j1 = new p12(this, (byte) 0);
        this.o1 = false;
        x12[] x12VarArr = new x12[14];
        this.F1 = x12VarArr;
        this.G1 = new LongSparseArray();
        this.P1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.S1 = textPaint;
        this.T1 = new RectF();
        this.U1 = new Paint(1);
        this.d2 = true;
        this.e2 = 1.0f;
        vr9 vr9Var = new vr9((Object) this, (byte) 19);
        this.j2 = true;
        this.F2 = false;
        this.H2 = false;
        int i3 = dgc.t0;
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
        this.c3 = gl.M(85.0f);
        this.f3 = new ky();
        new Paint(1);
        this.i3 = false;
        ArrayList arrayList = new ArrayList();
        this.j3 = arrayList;
        Rect rect = new Rect();
        this.k3 = rect;
        this.n3 = new ArrayList();
        this.o3 = new f22();
        this.t3 = new gr0(this, (byte) 4);
        this.z3 = 1.0f;
        sed sedVar = new sed(this);
        this.K3 = new y(this, (byte) 16);
        this.M3 = new int[2];
        this.N3 = new int[2];
        this.O3 = new dl1(this, (byte) 2);
        this.Q3 = new p12(this, (byte) 1);
        this.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Z3 = TLObject.FLAG_31;
        this.a4 = new rs1(this, b);
        this.d4 = new Paint();
        this.e4 = new ArrayList();
        this.h4 = new qm0(6, this, q53.f, 180L, false);
        this.o4 = new RectF();
        this.p4 = new RectF();
        this.r4 = Float.NaN;
        this.t4 = true;
        this.u4 = false;
        this.D4 = false;
        this.F4 = false;
        d25 d25Var = new d25();
        this.J4 = d25Var;
        d25Var.a(etb.v0(etb.d6, this.a));
        this.e.G.add(new h15(d25Var, new l02(this, (byte) 10)));
        if (Build.VERSION.SDK_INT < 31 || !wja.f()) {
            this.H4 = null;
            b25Var = f25.a;
            this.I4 = b25Var;
            wl0Var = new wl0(d25Var, d25Var, d25Var);
            this.K4 = wl0Var;
            wl0Var2 = new wl0(d25Var, d25Var, d25Var);
            g25Var = null;
            g25Var2 = null;
            x05Var = null;
        } else {
            x05 x05Var2 = new x05();
            this.H4 = x05Var2;
            g25 g25Var3 = new g25(d25Var);
            g25Var3.f = d25Var;
            g25Var3.h = x05Var2.d(2);
            g25 g25Var4 = new g25(null);
            g25Var4.f = d25Var;
            g25Var4.h = x05Var2.d(3);
            b25Var = x05Var2.d(1);
            this.I4 = b25Var;
            wl0Var = new wl0(g25Var3, g25Var4, d25Var);
            this.K4 = wl0Var;
            wl0Var.k = true;
            int M = mb6.e(262144) ? gl.M(8.0f) : gl.M(48.0f);
            wl0Var.d = M;
            wl0Var.e = M;
            wl0Var2 = new wl0(g25Var4, g25Var4, d25Var);
            x05Var = x05Var2;
            wl0Var2.k = true;
            int M2 = gl.M(48.0f);
            wl0Var2.d = M2;
            wl0Var2.e = M2;
            g25Var = g25Var4;
            g25Var2 = g25Var3;
        }
        b25 b25Var2 = b25Var;
        this.L4 = new xr0(this, (byte) 3);
        this.b4 = new xx(this.s, this.r);
        this.f4 = etb.v0(etb.h5, this.a);
        this.h3 = z;
        this.l1 = (eVar instanceof ov1) && eVar.isInBubbleMode();
        this.F = new OvershootInterpolator(0.7f);
        this.k1 = eVar;
        this.x = this;
        or7.f(i3).b(this, or7.T0);
        or7.f(i3).b(this, or7.Z4);
        or7.f(i3).b(this, or7.i5);
        or7.f(i3).b(this, or7.F1);
        arrayList.add(rect);
        s12 s12Var = new s12(this, context);
        this.y2 = s12Var;
        s12Var.setDelegate(new t12(this));
        this.d = s12Var;
        s12Var.addOnAttachStateChangeListener(new wc(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        s12 s12Var2 = this.d;
        int i4 = this.w;
        s12Var2.setPadding(i4, 0, i4, 0);
        a aVar = new a(context, atbVar);
        this.g2 = aVar;
        aVar.d1 = true;
        aVar.setForcedMenuWidth(gl.M(46.0f));
        aVar.setBackButtonDrawable(new qd0(false));
        int i5 = etb.j5;
        cub.l(aVar, 1, i5, atbVar);
        g25 g25Var5 = g25Var;
        int i6 = etb.I5;
        cub.l(aVar, 3, i6, atbVar);
        cub.l(aVar, 5, i5, atbVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new u12(this, (byte) 0));
        lqa lqaVar = new lqa(context, atbVar);
        this.h2 = lqaVar;
        wl0 wl0Var3 = wl0Var;
        lqaVar.setBackButtonDrawable(new qd0(false));
        lqaVar.setTitleGlass(true);
        lqaVar.setAlpha(0.0f);
        lqaVar.setVisibility(4);
        lqaVar.setMenuOverlayProvider(new ig0(this, (byte) 1));
        this.i2 = new d52(aVar, lqaVar, vr9Var);
        lqaVar.setActionBarMenuOnItemClick(new u12(this, (byte) 1));
        sqa a = lqaVar.F().a(-100, R.drawable.ic_ab_other);
        this.l2 = a;
        a.setContentDescription(ue6.M0(2131754834, null));
        a.Y(false, false);
        rqa menu = lqaVar.getMenu();
        zk7 zk7Var = new zk7();
        this.r2 = zk7Var;
        menu.getClass();
        sqa b2 = menu.b(-101, 0, null, zk7Var, gl.M(48.0f), null);
        this.m2 = b2;
        b2.setContentDescription(ue6.M0(2131754834, null));
        b2.Y(false, false);
        sqa a2 = lqaVar.getMenu().a(-102, R.drawable.outline_header_search);
        this.n2 = a2;
        a2.setContentDescription(ue6.M0(2131745554, null));
        a2.Y(false, false);
        sqa a3 = lqaVar.getMenu().a(-103, R.drawable.ic_ab_other);
        this.o2 = a3;
        a3.setContentDescription(ue6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        wl0 wl0Var4 = wl0Var2;
        r7 r7Var = new r7(context, null, 0, etb.v0(i5, this.a), false, atbVar);
        this.q2 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(R.drawable.ic_ab_other);
        r7Var.setContentDescription(ue6.M0(2131754834, null));
        r7Var.setVisibility(4);
        r7Var.setAlpha(0.0f);
        r7Var.setScaleX(0.6f);
        r7Var.setScaleY(0.6f);
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new l02(this, (byte) 11));
        r7Var.setAdditionalYOffset(gl.M(72.0f));
        r7Var.setTranslationX(gl.M(1.0f));
        rf0 f0 = etb.f0(etb.v0(i6, this.a), 6, -1);
        ytb M3 = cub.M(i6);
        r7Var.setBackground(f0);
        cub.j(r7Var, f0, null, M3, atbVar);
        r7 r7Var2 = new r7(context, null, 0, etb.v0(i5, this.a), false, atbVar);
        this.s2 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(new zk7());
        r7Var2.setContentDescription(ue6.M0(2131754834, null));
        r7Var2.setVisibility(8);
        r7Var2.setAlpha(0.0f);
        r7Var2.setScaleX(0.6f);
        r7Var2.setScaleY(0.6f);
        r7Var2.setAdditionalYOffset(gl.M(72.0f));
        r7Var2.setTranslationX(-gl.M(3.0f));
        rf0 f02 = etb.f0(etb.v0(i6, this.a), 6, -1);
        ytb M4 = cub.M(i6);
        r7Var2.setBackground(f02);
        cub.j(r7Var2, f02, null, M4, atbVar);
        final byte b3 = 4;
        r7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: p02
            public final /* synthetic */ j22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e32 e32Var;
                byte b4 = b3;
                j22 j22Var = this.b;
                switch (b4) {
                    case 0:
                        long j = j22Var.f2;
                        if (j < 0 && (e32Var = (e32) j22Var.G1.get(-j)) != null) {
                            cw0 webViewContainer = e32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = j22Var.h1;
                        if (!z4) {
                            j22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = j22Var.h1;
                        if (z5) {
                            j22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        j22Var.H0();
                        break;
                    default:
                        if (j22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof rr6) {
                                        rr6 rr6Var = (rr6) entry.getValue();
                                        if (rr6Var.d()) {
                                            rr6Var.O = Boolean.valueOf(h0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.Q.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.Q.getChildAt(i7);
                                                if (childAt instanceof nc8) {
                                                    nc8 nc8Var = (nc8) childAt;
                                                    if (nc8Var.getPhotoEntry() == rr6Var) {
                                                        nc8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                wja.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout.O0();
                            }
                            j22Var.r1(true);
                            sqa sqaVar = j22Var.m2;
                            lqa lqaVar2 = j22Var.h2;
                            kj5 kj5Var = j22Var.t2;
                            if (kj5Var != null) {
                                kj5Var.f(true);
                            }
                            kj5 kj5Var2 = new kj5(j22Var.getContext(), 1);
                            j22Var.t2 = kj5Var2;
                            kj5Var2.u(gl.T2(ue6.M0(!h0 ? 2131748578 : 2131748579, null)));
                            j22Var.t2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            j22Var.t2.p(1.0f, -((j22Var.d.getWidth() - ((sqaVar.getWidth() / 2.0f) + (sqaVar.getX() + (lqaVar2.getMenu().getTranslationX() + lqaVar2.getMenu().getX())))) - gl.M(14.0f)));
                            j22Var.t2.setTranslationY(((lqaVar2.getTranslationY() + j22Var.f3.f) + j22Var.N0()) - gl.M(54.0f));
                            kj5 kj5Var3 = j22Var.t2;
                            kj5Var3.r0 = new sy1(j22Var, kj5Var2, (byte) 4);
                            j22Var.d.addView(kj5Var3, vxe.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            j22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        if (eVar != null) {
            i = i5;
            r7 r7Var3 = new r7(context, null, 0, etb.v0(i5, this.a), false, atbVar);
            this.u2 = r7Var3;
            r7Var3.setLongClickEnabled(false);
            r7Var3.setIcon(R.drawable.outline_header_search);
            r7Var3.setContentDescription(ue6.M0(2131745554, null));
            r7Var3.setVisibility(4);
            r7Var3.setAlpha(0.0f);
            r7Var3.setTranslationX(-gl.M(42.0f));
            rf0 f03 = etb.f0(etb.v0(i6, this.a), 6, -1);
            ytb M5 = cub.M(i6);
            r7Var3.setBackground(f03);
            cub.j(r7Var3, f03, null, M5, atbVar);
            r7Var3.setOnClickListener(new v6((byte) 2, this, z2));
        } else {
            i = i5;
        }
        r7 r7Var4 = new r7(context, null, 0, etb.v0(i, this.a), false, atbVar);
        this.w2 = r7Var4;
        r7Var4.setLongClickEnabled(false);
        r7Var4.setIcon(R.drawable.ic_ab_other);
        r7Var4.setContentDescription(ue6.M0(2131754834, null));
        r7Var4.setVisibility(8);
        rf0 f04 = etb.f0(etb.v0(i6, this.a), 3, -1);
        ytb M6 = cub.M(i6);
        r7Var4.setBackground(f04);
        cub.j(r7Var4, f04, null, M6, atbVar);
        final byte b4 = 0;
        r7Var4.e(1, R.drawable.msg_addbot, ue6.M0(2131744524, null)).setOnClickListener(new View.OnClickListener(this) { // from class: o02
            public final /* synthetic */ j22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                atb atbVar2 = atbVar;
                final j22 j22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c = 1;
                char c2 = 1;
                switch (b5) {
                    case 0:
                        j22Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = j22Var.k1;
                        r0.T1(null, eVar2, atbVar2);
                        PhotoViewer.r0().U1(j22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i7 = j22Var.W2;
                        boolean z4 = j22Var.X2;
                        r02.h = i7;
                        r02.n = z4;
                        if (!j22Var.d3.x()) {
                            gl.u1(eVar2.getFragmentView().findFocus());
                            j22Var.j(j22Var.b.findFocus());
                        }
                        File w = ddb.w(j22Var.N2, "webp");
                        Point point = gl.q;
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
                            zd4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        rr6 rr6Var = new rr6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(rr6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new a12(j22Var, rr6Var), eVar2 instanceof ov1 ? (ov1) eVar2 : null);
                        if (j22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, j22Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        g12 g12Var = j22Var.N1;
                        if (g12Var != null) {
                            fg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(j22Var.getContext(), atbVar2);
                            b1Var.k1(g12Var.getText());
                            final char c3 = c2 == true ? 1 : 0;
                            b1Var.a2 = new vhc() { // from class: r02
                                @Override // vhc
                                public final void a(Object obj) {
                                    byte b6 = c3;
                                    j22 j22Var2 = j22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b6) {
                                        case 0:
                                            j12 j12Var = j22Var2.Y1;
                                            j12Var.setText(charSequence);
                                            j12Var.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            g12 g12Var2 = j22Var2.N1;
                                            g12Var2.setText(charSequence);
                                            g12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.i1(j22Var.a1, j22Var.L2 != null, new s02(j22Var, c == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        j12 j12Var = j22Var.Y1;
                        if (j12Var != null) {
                            fg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(j22Var.getContext(), atbVar2);
                            b1Var2.k1(j12Var.getText());
                            final Object[] objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new vhc() { // from class: r02
                                @Override // vhc
                                public final void a(Object obj) {
                                    byte b6 = objArr3;
                                    j22 j22Var2 = j22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b6) {
                                        case 0:
                                            j12 j12Var2 = j22Var2.Y1;
                                            j12Var2.setText(charSequence);
                                            j12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            g12 g12Var2 = j22Var2.N1;
                                            g12Var2.setText(charSequence);
                                            g12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.i1(j22Var.a1, j22Var.L2 != null, new s02(j22Var, objArr == true ? 1 : 0));
                            b1Var2.show();
                            break;
                        }
                        break;
                }
            }
        });
        r7Var4.setMenuYOffset(gl.M(-12.0f));
        r7Var4.setAdditionalXOffset(gl.M(12.0f));
        qx0 qx0Var = new qx0((byte) 2, context, this);
        this.v2 = qx0Var;
        qx0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, atbVar);
        this.p1 = chatAttachAlertPhotoLayout;
        x12VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.H1 = chatAttachAlertPhotoLayout;
        this.f2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, vxe.c(-1.0f, -1));
        b12 b12Var = new b12(this, context, (byte) 0);
        this.e1 = b12Var;
        this.d.addView(b12Var, vxe.g());
        c12 c12Var = new c12(context);
        this.X1 = c12Var;
        this.d.addView(c12Var, vxe.e(-1, -2, 55));
        this.d.addView(aVar, vxe.c(-2.0f, -1));
        this.d.addView(lqaVar, vxe.c(-2.0f, -1));
        d12 d12Var = new d12(this, context, (byte) 0);
        this.B2 = d12Var;
        e12 e12Var = new e12(this, context);
        this.C2 = e12Var;
        e12Var.setClipChildren(true);
        e12Var.setClipToPadding(false);
        c22 c22Var = new c22(this, context);
        this.E2 = c22Var;
        e12Var.setAdapter(c22Var);
        a86 a86Var = new a86(0, false);
        this.D2 = a86Var;
        e12Var.setLayoutManager(a86Var);
        e12Var.setVerticalScrollBarEnabled(false);
        e12Var.setHorizontalScrollBarEnabled(false);
        e12Var.setItemAnimator(null);
        e12Var.setLayoutAnimation(null);
        cub.l(e12Var, 21, etb.A5, atbVar);
        e12Var.z2 = true;
        e12Var.setOverScrollMode(2);
        j15 j15Var = this.e;
        wl0Var3.j = j15Var;
        wl0Var4.j = j15Var;
        g25 g25Var6 = g25Var2;
        p15 a4 = pg0.a(j15Var, b25Var2, d25Var, b12Var);
        this.c1 = a4;
        p15 c = pg0.c(this.e, b25Var2, d25Var, b12Var, gl.M(72.0f), gl.M(96.0f), gl.M(80.0f));
        this.d1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        ul0 c2 = wl0Var3.c(d12Var, izd.g(atbVar), false);
        c2.s(gl.M(28.0f));
        c2.r(gl.M(7.0f));
        d12Var.setBackground(c2);
        e12Var.setPadding(gl.M(11.0f), gl.M(11.0f), gl.M(11.0f), gl.M(11.0f));
        e12Var.setClipToOutline(true);
        int M7 = gl.M(11.0f);
        float M8 = gl.M(28.0f);
        xi xiVar = fnc.a;
        e12Var.setOutlineProvider(new dnc(M7, M8));
        e12Var.setImportantForAccessibility(1);
        d12Var.addView(e12Var, vxe.g());
        this.d.addView(d12Var, vxe.e(-1, 70, 81));
        e12Var.setOnItemClickListener(new l0(this, atbVar, (byte) 8));
        e12Var.setOnItemLongClickListener(new l02(this, (byte) 2));
        final byte b5 = 0;
        hn hnVar = new hn(context, true, false, true);
        this.I2 = hnVar;
        hnVar.setVisibility(8);
        hnVar.setAlpha(0.0f);
        hnVar.setGravity(17);
        hnVar.setTypeface(gl.o());
        int M9 = gl.M(16.0f);
        hnVar.setPadding(M9, 0, M9, 0);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setOnClickListener(new View.OnClickListener(this) { // from class: p02
            public final /* synthetic */ j22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e32 e32Var;
                byte b42 = b5;
                j22 j22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = j22Var.f2;
                        if (j < 0 && (e32Var = (e32) j22Var.G1.get(-j)) != null) {
                            cw0 webViewContainer = e32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = j22Var.h1;
                        if (!z4) {
                            j22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = j22Var.h1;
                        if (z5) {
                            j22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        j22Var.H0();
                        break;
                    default:
                        if (j22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = j22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof rr6) {
                                        rr6 rr6Var = (rr6) entry.getValue();
                                        if (rr6Var.d()) {
                                            rr6Var.O = Boolean.valueOf(h0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i7);
                                                if (childAt instanceof nc8) {
                                                    nc8 nc8Var = (nc8) childAt;
                                                    if (nc8Var.getPhotoEntry() == rr6Var) {
                                                        nc8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                wja.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            j22Var.r1(true);
                            sqa sqaVar = j22Var.m2;
                            lqa lqaVar2 = j22Var.h2;
                            kj5 kj5Var = j22Var.t2;
                            if (kj5Var != null) {
                                kj5Var.f(true);
                            }
                            kj5 kj5Var2 = new kj5(j22Var.getContext(), 1);
                            j22Var.t2 = kj5Var2;
                            kj5Var2.u(gl.T2(ue6.M0(!h0 ? 2131748578 : 2131748579, null)));
                            j22Var.t2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            j22Var.t2.p(1.0f, -((j22Var.d.getWidth() - ((sqaVar.getWidth() / 2.0f) + (sqaVar.getX() + (lqaVar2.getMenu().getTranslationX() + lqaVar2.getMenu().getX())))) - gl.M(14.0f)));
                            j22Var.t2.setTranslationY(((lqaVar2.getTranslationY() + j22Var.f3.f) + j22Var.N0()) - gl.M(54.0f));
                            kj5 kj5Var3 = j22Var.t2;
                            kj5Var3.r0 = new sy1(j22Var, kj5Var2, (byte) 4);
                            j22Var.d.addView(kj5Var3, vxe.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            j22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        this.d.addView(hnVar, vxe.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G2 = radialProgressView;
        radialProgressView.setSize(gl.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, vxe.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.O1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = etb.z6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cub.s(imageView, i7, atbVar, mode);
        imageView.setImageResource(R.drawable.menu_link_above);
        imageView.setVisibility(8);
        final byte b6 = 1;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: p02
            public final /* synthetic */ j22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e32 e32Var;
                byte b42 = b6;
                j22 j22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = j22Var.f2;
                        if (j < 0 && (e32Var = (e32) j22Var.G1.get(-j)) != null) {
                            cw0 webViewContainer = e32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = j22Var.h1;
                        if (!z4) {
                            j22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = j22Var.h1;
                        if (z5) {
                            j22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        j22Var.H0();
                        break;
                    default:
                        if (j22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = j22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof rr6) {
                                        rr6 rr6Var = (rr6) entry.getValue();
                                        if (rr6Var.d()) {
                                            rr6Var.O = Boolean.valueOf(h0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof nc8) {
                                                    nc8 nc8Var = (nc8) childAt;
                                                    if (nc8Var.getPhotoEntry() == rr6Var) {
                                                        nc8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                wja.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            j22Var.r1(true);
                            sqa sqaVar = j22Var.m2;
                            lqa lqaVar2 = j22Var.h2;
                            kj5 kj5Var = j22Var.t2;
                            if (kj5Var != null) {
                                kj5Var.f(true);
                            }
                            kj5 kj5Var2 = new kj5(j22Var.getContext(), 1);
                            j22Var.t2 = kj5Var2;
                            kj5Var2.u(gl.T2(ue6.M0(!h0 ? 2131748578 : 2131748579, null)));
                            j22Var.t2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            j22Var.t2.p(1.0f, -((j22Var.d.getWidth() - ((sqaVar.getWidth() / 2.0f) + (sqaVar.getX() + (lqaVar2.getMenu().getTranslationX() + lqaVar2.getMenu().getX())))) - gl.M(14.0f)));
                            j22Var.t2.setTranslationY(((lqaVar2.getTranslationY() + j22Var.f3.f) + j22Var.N0()) - gl.M(54.0f));
                            kj5 kj5Var3 = j22Var.t2;
                            kj5Var3.r0 = new sy1(j22Var, kj5Var2, (byte) 4);
                            j22Var.d.addView(kj5Var3, vxe.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            j22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        d12 d12Var2 = new d12(this, context, b6);
        this.M1 = d12Var2;
        f12 f12Var = new f12(this, context);
        this.L1 = f12Var;
        d12Var2.addView(f12Var, vxe.e(-1, -1, or7.D1));
        ul0 c3 = wl0Var4.c(s12Var, izd.n(atbVar), false);
        this.J1 = c3;
        c3.U = true;
        c3.t(gl.M(29.0f), gl.M(29.0f), 0.0f, 0.0f);
        c3.v(gl.M(32.0f));
        c3.S.g = 0.4f;
        c3.o();
        ul0 c4 = wl0Var3.c(f12Var, izd.n(atbVar), false);
        this.K1 = c4;
        c4.s(gl.M(22.0f));
        c4.r(gl.M(7.0f));
        f12Var.setPadding(gl.M(7.0f), gl.M(5.0f), gl.M(7.0f), gl.M(5.0f));
        d12Var2.setWillNotDraw(false);
        d12Var2.setVisibility(4);
        d12Var2.setAlpha(0.0f);
        this.d.addView(d12Var2, vxe.e(-1, -2, 83));
        d12Var2.setOnTouchListener(new q02((byte) 0));
        hn hnVar2 = new hn(context, false, false, false);
        this.A0 = hnVar2;
        hnVar2.setAllowCancel(true);
        hnVar2.setScaleProperty(0.6f);
        hnVar2.setVisibility(8);
        hnVar2.setTextSize(gl.M(15.0f));
        int i8 = etb.y6;
        cub.U(hnVar2, i8, atbVar);
        hnVar2.setTypeface(gl.o());
        hnVar2.setGravity(17);
        f12Var.addView(hnVar2, vxe.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.C0 = imageView2;
        gc gcVar = new gc(context);
        this.D0 = gcVar;
        imageView2.setImageDrawable(gcVar);
        imageView2.setScaleType(scaleType);
        int i9 = etb.Nl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        cub.s(imageView2, i9, atbVar, mode2);
        int i10 = etb.i6;
        rf0 f05 = etb.f0(etb.v0(i10, this.a), 1, gl.M(16.0f));
        ytb M10 = cub.M(i10);
        imageView2.setBackground(f05);
        cub.j(imageView2, f05, null, M10, atbVar);
        f12Var.addView(imageView2, vxe.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(ue6.M0(2131755003, null));
        g4f.a(imageView2);
        final byte b7 = 1;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: o02
            public final /* synthetic */ j22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b7;
                atb atbVar2 = atbVar;
                final j22 j22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c5 = 1;
                char c22 = 1;
                switch (b52) {
                    case 0:
                        j22Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = j22Var.k1;
                        r0.T1(null, eVar2, atbVar2);
                        PhotoViewer.r0().U1(j22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i72 = j22Var.W2;
                        boolean z4 = j22Var.X2;
                        r02.h = i72;
                        r02.n = z4;
                        if (!j22Var.d3.x()) {
                            gl.u1(eVar2.getFragmentView().findFocus());
                            j22Var.j(j22Var.b.findFocus());
                        }
                        File w = ddb.w(j22Var.N2, "webp");
                        Point point = gl.q;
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
                            zd4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        rr6 rr6Var = new rr6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(rr6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new a12(j22Var, rr6Var), eVar2 instanceof ov1 ? (ov1) eVar2 : null);
                        if (j22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, j22Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        g12 g12Var = j22Var.N1;
                        if (g12Var != null) {
                            fg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(j22Var.getContext(), atbVar2);
                            b1Var.k1(g12Var.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            b1Var.a2 = new vhc() { // from class: r02
                                @Override // vhc
                                public final void a(Object obj) {
                                    byte b62 = c32;
                                    j22 j22Var2 = j22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            j12 j12Var2 = j22Var2.Y1;
                                            j12Var2.setText(charSequence);
                                            j12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            g12 g12Var2 = j22Var2.N1;
                                            g12Var2.setText(charSequence);
                                            g12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.i1(j22Var.a1, j22Var.L2 != null, new s02(j22Var, c5 == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        j12 j12Var = j22Var.Y1;
                        if (j12Var != null) {
                            fg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(j22Var.getContext(), atbVar2);
                            b1Var2.k1(j12Var.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new vhc() { // from class: r02
                                @Override // vhc
                                public final void a(Object obj) {
                                    byte b62 = objArr3;
                                    j22 j22Var2 = j22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            j12 j12Var2 = j22Var2.Y1;
                                            j12Var2.setText(charSequence);
                                            j12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            g12 g12Var2 = j22Var2.N1;
                                            g12Var2.setText(charSequence);
                                            g12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.i1(j22Var.a1, j22Var.L2 != null, new s02(j22Var, objArr == true ? 1 : 0));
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
        this.L0 = fg7.s1(dgc.t0).H0();
        g12 g12Var = new g12(this, context, s12Var, atbVar);
        this.N1 = g12Var;
        g12Var.K = true;
        g12Var.setKeyboardHost(sedVar);
        g12Var.setHint(ue6.M0(2131754447, "AddCaption"));
        g12Var.v();
        g12Var.getEditText().setLayoutParams(vxe.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        g12Var.getEditText().addTextChangedListener(new h12(this, (byte) 0));
        f12Var.addView(g12Var, vxe.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        f12Var.setClipChildren(false);
        d12Var2.setClipChildren(false);
        g12Var.setClipChildren(false);
        c12Var.setPadding(gl.M(10.0f), gl.M(2.0f), gl.M(10.0f), gl.M(10.0f));
        c12Var.setWillNotDraw(false);
        j12 j12Var = new j12(this, context, s12Var, atbVar);
        this.Y1 = j12Var;
        j12Var.K = true;
        j12Var.setKeyboardHost(sedVar);
        j12Var.getEditText().addTextChangedListener(new k12(this, eVar));
        j12Var.getEditText().setPadding(0, gl.M(9.0f), 0, gl.M(9.0f));
        j12Var.getEditText().setLayoutParams(vxe.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        j12Var.getEditText().setTextSize(1, 17.0f);
        j12Var.getEmojiButton().setLayoutParams(vxe.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        j12Var.setHint(ue6.M0(2131754447, "AddCaption"));
        c12Var.addView(j12Var, vxe.e(-1, -2, or7.D1));
        c12Var.setAlpha(0.0f);
        c12Var.setVisibility(8);
        g12Var.addView(imageView, vxe.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        ul0 c5 = wl0Var3.c(c12Var, izd.n(atbVar), false);
        c5.s(gl.M(22.0f));
        c5.r(gl.M(7.0f));
        c12Var.setBackground(c5);
        c12Var.setPadding(gl.M(11.0f), gl.M(9.0f), gl.M(11.0f), gl.M(9.0f));
        hn hnVar3 = new hn(context, false, false, false);
        this.B0 = hnVar3;
        hnVar3.setScaleProperty(0.6f);
        hnVar3.setVisibility(8);
        hnVar3.setTextSize(gl.M(15.0f));
        cub.U(hnVar3, i8, atbVar);
        hnVar3.setTypeface(gl.o());
        hnVar3.setGravity(17);
        hnVar3.setAllowCancel(true);
        c12Var.addView(hnVar3, vxe.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_link_below);
        cub.s(imageView3, etb.Oe, atbVar, mode);
        j12Var.addView(imageView3, vxe.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        final byte b8 = 2;
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: p02
            public final /* synthetic */ j22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e32 e32Var;
                byte b42 = b8;
                j22 j22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = j22Var.f2;
                        if (j < 0 && (e32Var = (e32) j22Var.G1.get(-j)) != null) {
                            cw0 webViewContainer = e32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = j22Var.h1;
                        if (!z4) {
                            j22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = j22Var.h1;
                        if (z5) {
                            j22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        j22Var.H0();
                        break;
                    default:
                        if (j22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = j22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof rr6) {
                                        rr6 rr6Var = (rr6) entry.getValue();
                                        if (rr6Var.d()) {
                                            rr6Var.O = Boolean.valueOf(h0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof nc8) {
                                                    nc8 nc8Var = (nc8) childAt;
                                                    if (nc8Var.getPhotoEntry() == rr6Var) {
                                                        nc8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                wja.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            j22Var.r1(true);
                            sqa sqaVar = j22Var.m2;
                            lqa lqaVar2 = j22Var.h2;
                            kj5 kj5Var = j22Var.t2;
                            if (kj5Var != null) {
                                kj5Var.f(true);
                            }
                            kj5 kj5Var2 = new kj5(j22Var.getContext(), 1);
                            j22Var.t2 = kj5Var2;
                            kj5Var2.u(gl.T2(ue6.M0(!h0 ? 2131748578 : 2131748579, null)));
                            j22Var.t2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            j22Var.t2.p(1.0f, -((j22Var.d.getWidth() - ((sqaVar.getWidth() / 2.0f) + (sqaVar.getX() + (lqaVar2.getMenu().getTranslationX() + lqaVar2.getMenu().getX())))) - gl.M(14.0f)));
                            j22Var.t2.setTranslationY(((lqaVar2.getTranslationY() + j22Var.f3.f) + j22Var.N0()) - gl.M(54.0f));
                            kj5 kj5Var3 = j22Var.t2;
                            kj5Var3.r0 = new sy1(j22Var, kj5Var2, (byte) 4);
                            j22Var.d.addView(kj5Var3, vxe.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            j22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.E0 = imageView4;
        gc gcVar2 = new gc(context);
        this.F0 = gcVar2;
        imageView4.setImageDrawable(gcVar2);
        imageView4.setScaleType(scaleType);
        cub.s(imageView4, i9, atbVar, mode2);
        rf0 f06 = etb.f0(etb.v0(i10, this.a), 1, gl.M(16.0f));
        ytb M11 = cub.M(i10);
        imageView4.setBackground(f06);
        cub.j(imageView4, f06, null, M11, atbVar);
        c12Var.addView(imageView4, vxe.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(ue6.M0(2131755003, null));
        g4f.a(imageView4);
        final byte b9 = 2;
        imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: o02
            public final /* synthetic */ j22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b9;
                atb atbVar2 = atbVar;
                final j22 j22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c52 = 1;
                char c22 = 1;
                switch (b52) {
                    case 0:
                        j22Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = j22Var.k1;
                        r0.T1(null, eVar2, atbVar2);
                        PhotoViewer.r0().U1(j22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i72 = j22Var.W2;
                        boolean z4 = j22Var.X2;
                        r02.h = i72;
                        r02.n = z4;
                        if (!j22Var.d3.x()) {
                            gl.u1(eVar2.getFragmentView().findFocus());
                            j22Var.j(j22Var.b.findFocus());
                        }
                        File w = ddb.w(j22Var.N2, "webp");
                        Point point = gl.q;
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
                            zd4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        rr6 rr6Var = new rr6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(rr6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new a12(j22Var, rr6Var), eVar2 instanceof ov1 ? (ov1) eVar2 : null);
                        if (j22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, j22Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        g12 g12Var2 = j22Var.N1;
                        if (g12Var2 != null) {
                            fg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(j22Var.getContext(), atbVar2);
                            b1Var.k1(g12Var2.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            b1Var.a2 = new vhc() { // from class: r02
                                @Override // vhc
                                public final void a(Object obj) {
                                    byte b62 = c32;
                                    j22 j22Var2 = j22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            j12 j12Var2 = j22Var2.Y1;
                                            j12Var2.setText(charSequence);
                                            j12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            g12 g12Var22 = j22Var2.N1;
                                            g12Var22.setText(charSequence);
                                            g12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.i1(j22Var.a1, j22Var.L2 != null, new s02(j22Var, c52 == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        j12 j12Var2 = j22Var.Y1;
                        if (j12Var2 != null) {
                            fg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(j22Var.getContext(), atbVar2);
                            b1Var2.k1(j12Var2.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new vhc() { // from class: r02
                                @Override // vhc
                                public final void a(Object obj) {
                                    byte b62 = objArr3;
                                    j22 j22Var2 = j22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            j12 j12Var22 = j22Var2.Y1;
                                            j12Var22.setText(charSequence);
                                            j12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            g12 g12Var22 = j22Var2.N1;
                                            g12Var22.setText(charSequence);
                                            g12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.i1(j22Var.a1, j22Var.L2 != null, new s02(j22Var, objArr == true ? 1 : 0));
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
        d12 d12Var3 = new d12(this, context, b9);
        this.Q1 = d12Var3;
        d12Var3.setFocusable(true);
        d12Var3.setFocusableInTouchMode(true);
        d12Var3.setVisibility(4);
        d12Var3.setScaleX(0.2f);
        d12Var3.setScaleY(0.2f);
        d12Var3.setAlpha(0.0f);
        d12Var3.setClipChildren(false);
        d12Var3.setClipToPadding(false);
        this.d.addView(d12Var3, vxe.e(or7.u1, 50, 85));
        l12 l12Var = new l12(this, atbVar, context);
        this.R1 = l12Var;
        l12Var.setImportantForAccessibility(2);
        d12Var3.addView(l12Var, vxe.e(-1, -1, or7.D1));
        l12Var.setTranslationX(this.w);
        int M12 = gl.M(52.0f);
        int M13 = gl.M(38.0f);
        l12Var.L = M12;
        l12Var.M = M13;
        float M14 = gl.M(7.0f);
        float M15 = gl.M(6.0f);
        l12Var.P = M14;
        l12Var.Q = M15;
        l12Var.t0 = true;
        final byte b10 = 3;
        l12Var.setOnClickListener(new View.OnClickListener(this) { // from class: p02
            public final /* synthetic */ j22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e32 e32Var;
                byte b42 = b10;
                j22 j22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = j22Var.f2;
                        if (j < 0 && (e32Var = (e32) j22Var.G1.get(-j)) != null) {
                            cw0 webViewContainer = e32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = j22Var.h1;
                        if (!z4) {
                            j22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = j22Var.h1;
                        if (z5) {
                            j22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        j22Var.H0();
                        break;
                    default:
                        if (j22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = j22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof rr6) {
                                        rr6 rr6Var = (rr6) entry.getValue();
                                        if (rr6Var.d()) {
                                            rr6Var.O = Boolean.valueOf(h0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof nc8) {
                                                    nc8 nc8Var = (nc8) childAt;
                                                    if (nc8Var.getPhotoEntry() == rr6Var) {
                                                        nc8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                wja.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            j22Var.r1(true);
                            sqa sqaVar = j22Var.m2;
                            lqa lqaVar2 = j22Var.h2;
                            kj5 kj5Var = j22Var.t2;
                            if (kj5Var != null) {
                                kj5Var.f(true);
                            }
                            kj5 kj5Var2 = new kj5(j22Var.getContext(), 1);
                            j22Var.t2 = kj5Var2;
                            kj5Var2.u(gl.T2(ue6.M0(!h0 ? 2131748578 : 2131748579, null)));
                            j22Var.t2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            j22Var.t2.p(1.0f, -((j22Var.d.getWidth() - ((sqaVar.getWidth() / 2.0f) + (sqaVar.getX() + (lqaVar2.getMenu().getTranslationX() + lqaVar2.getMenu().getX())))) - gl.M(14.0f)));
                            j22Var.t2.setTranslationY(((lqaVar2.getTranslationY() + j22Var.f3.f) + j22Var.N0()) - gl.M(54.0f));
                            kj5 kj5Var3 = j22Var.t2;
                            kj5Var3.r0 = new sy1(j22Var, kj5Var2, (byte) 4);
                            j22Var.d.addView(kj5Var3, vxe.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            j22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        l12Var.setOnLongClickListener(new om1(this, context, atbVar, eVar, (byte) 1));
        textPaint.setTextSize(gl.M(12.0f));
        textPaint.setTypeface(gl.o());
        b12 b12Var2 = new b12(this, context, (byte) 1);
        b12Var2.setAlpha(0.0f);
        b12Var2.setScaleX(0.2f);
        b12Var2.setScaleY(0.2f);
        if (z) {
            O();
        }
        o38 o38Var = new o38(context);
        this.T0 = o38Var;
        this.d.addView(o38Var, vxe.c(-1.0f, -1));
        zl0 zl0Var = new zl0(atbVar);
        zl0Var.e = new l02(this, (byte) 4);
        zl0Var.c = new l02(this, (byte) 5);
        zl0Var.d = new l02(this, (byte) 6);
        zl0Var.b = new l02(this, (byte) 7);
        float O = gl.O(3.3333333f);
        float O2 = gl.O(0.6666667f);
        zl0Var.n = O;
        zl0Var.r = O2;
        float O3 = gl.O(1.0f);
        float O4 = gl.O(0.6666667f);
        zl0Var.f = O3;
        zl0Var.h = O4;
        aVar.T(wl0Var3, zl0Var, false);
        lqaVar.a0 = wl0Var3;
        lqaVar.b0 = zl0Var;
        lqaVar.B();
        lqaVar.setMenuGlassColorProvider(izd.l(atbVar));
        chatAttachAlertPhotoLayout.Q.getFastScroll().a(wl0Var3, zl0Var);
        if (g25Var6 != null && g25Var5 != null) {
            e25 e25Var = new e25(g25Var6, g25Var5);
            wl0 wl0Var5 = new wl0(e25Var, g25Var5, d25Var);
            wl0Var5.k = true;
            int M16 = gl.M(48.0f);
            wl0Var5.d = M16;
            wl0Var5.e = M16;
            wl0Var5.j = this.e;
            lqaVar.B0 = wl0Var5;
            lqaVar.C0 = e25Var;
        }
        rf9Var.h(1L, false);
        this.e.i(this.d);
        j15 j15Var2 = this.e;
        j15Var2.a = new l02(this, (byte) 8);
        if (x05Var != null) {
            j15Var2.p = new l02(this, (byte) 9);
            hq hqVar = j15Var2.q;
            if (hqVar == null) {
                hqVar = new hq();
                hqVar.c = new float[64];
                hqVar.d = new float[64];
                i2 = -1;
                hqVar.b = -1;
                j15Var2.q = hqVar;
            } else {
                i2 = -1;
            }
            hqVar.b = i2;
        }
    }

    public static void A(ky kyVar, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() != 0 || f2 <= 0.0f) {
            return;
        }
        float f3 = i + f;
        float height = (f + view.getHeight()) - i2;
        boolean isEmpty = kyVar.A.isEmpty();
        RectF rectF = kyVar.A;
        if (isEmpty) {
            rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
        } else {
            rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
        }
        kyVar.B = Math.max(kyVar.B, f2);
    }

    public static boolean J(x12 x12Var) {
        return (x12Var == null || x12Var.getImeMode() != 0 || x12Var.getKeyboardList() == null) ? false : true;
    }

    public static void O0(x12 x12Var) {
        if (x12Var != null) {
            int i = cub.b;
            Object tag = x12Var.getTag(R.id.theme_generation);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            x12Var.setTag(R.id.theme_generation, Integer.valueOf(i));
            try {
                cub.c0(x12Var, true);
                x12Var.i();
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    public static float j1(x12 x12Var) {
        return (x12Var == null || x12Var.Z()) ? 1.0f : 0.0f;
    }

    public static boolean z0(TLRPC.User user) {
        return (user == null || rgc.D(user) || rgc.v(user) || rgc.z(user) || rgc.C(user.id) || rgc.B(user) || rgc.u(user) || user.id == 489000 || fg7.K2(user)) ? false : true;
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        d22 d22Var = this.d3;
        if (d22Var == null || this.A2) {
            return;
        }
        boolean x = d22Var.x();
        this.A2 = true;
        gl.e3(new kd7((Object) this, (Object) editTextBoldCursor, z, (byte) 11), x ? 200L : 0L);
    }

    public final void B(x12 x12Var) {
        float j1 = j1(x12Var);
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
        ofFloat.addUpdateListener(new m02(this, (byte) 2));
        ofFloat.addListener(new dy(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(q53.h);
        this.A3 = ofFloat;
        ofFloat.start();
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable == null || this.d == null) {
            return;
        }
        int p0 = p0();
        etb.A1(p0, drawable);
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
            x12[] x12VarArr = this.F1;
            if (i >= x12VarArr.length) {
                break;
            }
            x12 x12Var = x12VarArr[i];
            if (x12Var != null) {
                x12Var.w();
            }
            i++;
        }
        int i2 = this.N2;
        or7.f(i2).n(this, or7.T0);
        or7.f(i2).n(this, or7.Z4);
        or7.f(i2).n(this, or7.i5);
        or7.f(i2).n(this, or7.F1);
        this.W0 = true;
        g12 g12Var = this.N1;
        if (g12Var != null) {
            g12Var.q();
        }
        j12 j12Var = this.Y1;
        if (j12Var != null) {
            j12Var.q();
        }
    }

    @Override // y94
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

    public final void E(ky kyVar) {
        lqa lqaVar = this.h2;
        if (lqaVar != null) {
            lqaVar.setTranslationY(kyVar.D - kyVar.f);
            View backButton = lqaVar.getBackButton();
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = kyVar.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                int i = kyVar.l > 0.0f ? 0 : 4;
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            lqaVar.setForceSkipTouches(kyVar.l < 0.5f);
            if (lqaVar.getDoneButton() != null) {
                lqaVar.b0(1.0f - kyVar.l, m0() - gl.M(7.0f), gl.M(7.0f));
            }
        }
    }

    public final void E0(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r = tL_attachMenuBot != null ? tL_attachMenuBot.short_name : rgc.r(user);
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = nv6.d0(this.N2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = ue6.a0("BotRemoveFromMenu", null, 2131752975, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = ue6.M0(2131752974, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        if (tL_attachMenuBot == null) {
            a0 = ue6.a0("BotRemoveInlineFromMenu", null, 2131752973, r);
        }
        hdVar.U = gl.T2(a0);
        alertDialog$Builder.j(ue6.M0(2131747548, "OK"), new he((Object) this, (Object) tL_attachMenuBot, (Object) user, (byte) 20));
        zo8.y("Cancel", 2131752562, alertDialog$Builder, null);
    }

    public final void F(boolean z) {
        x12 x12Var;
        CharSequence charSequence;
        c72 c72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        lqa lqaVar = this.h2;
        if (lqaVar != null) {
            kqa kqaVar = lqaVar.c;
            d52 d52Var = this.i2;
            if (d52Var == null || (x12Var = this.H1) == null) {
                return;
            }
            x12 x12Var2 = this.I1;
            x12 x12Var3 = (x12Var2 == null || d52Var.d != 0.0f) ? x12Var : x12Var2;
            e22 headerSpec = x12Var3.getHeaderSpec();
            x12 x12Var4 = this.j4;
            boolean z2 = x12Var3 != x12Var4 && (x12Var4 == null || (c72Var = this.w1) == null || !((x12Var3 == (chatAttachAlertPhotoLayout = this.p1) && x12Var4 == c72Var) || (x12Var3 == c72Var && x12Var4 == chatAttachAlertPhotoLayout)));
            if (d52Var.d == 0.0f && this.g4 > 0.0f && (headerSpec.c == null || z2 || !x12Var3.a0())) {
                W0(false, z);
                if (this.g4 > 0.0f) {
                    return;
                }
            }
            x12 x12Var5 = this.j4;
            if (x12Var5 != x12Var3) {
                this.j4 = x12Var3;
                if (x12Var5 != null) {
                    x12Var5.A(false);
                }
                x12Var3.A(true);
            }
            boolean z3 = d52Var.d >= 0.5f;
            if (z3 || (charSequence = headerSpec.c) == null) {
                charSequence = headerSpec.a;
            }
            boolean z4 = (z3 || headerSpec.c == null) ? false : true;
            Runnable runnable = z4 ? headerSpec.d : headerSpec.b;
            byte b = runnable == null ? (byte) 0 : z4 ? headerSpec.e : (byte) 1;
            if (!TextUtils.equals(charSequence, this.k4)) {
                this.k4 = charSequence;
                if (!z || lqaVar.getAlpha() <= 0.0f) {
                    lqaVar.setTitle(charSequence);
                } else {
                    boolean z5 = !z3;
                    if (lqaVar.O()) {
                        kqaVar.h = b;
                        kqaVar.e(charSequence, z5, 150L, q53.h);
                        kqaVar.a(0);
                    } else {
                        lqaVar.setTitle(charSequence);
                        lqaVar.f0(b, kqaVar.f);
                    }
                    this.m4 = b;
                }
            }
            if (runnable != this.l4 || b != this.m4) {
                this.l4 = runnable;
                this.m4 = b;
                lqaVar.f0(b, runnable);
            }
            int i = headerSpec.f;
            if (i == 0) {
                i = R.drawable.ic_ab_back;
            }
            int i2 = this.n4;
            if (i != i2) {
                if (i2 == 0 || !z) {
                    lqaVar.setBackButtonImage(i);
                } else {
                    lqaVar.setBackButtonImageAnimated(i);
                }
                this.n4 = i;
            }
            this.l2.Y(headerSpec.g, z);
            this.m2.Y(headerSpec.h, z);
            this.n2.Y(false, z);
            this.o2.Y(headerSpec.i, z);
            if (headerSpec.j) {
                if (lqaVar.getDoneButton() == null) {
                    lqaVar.C(40, ue6.M0(2131751710, null), nqa.b, mqa.b);
                    lqaVar.b0(1.0f - this.f3.l, m0() - gl.M(7.0f), gl.M(7.0f));
                }
                lqaVar.getDoneButton().a(headerSpec.k, z);
            } else {
                oqa oqaVar = lqaVar.n;
                if (oqaVar != null) {
                    lqaVar.removeView(oqaVar);
                    lqaVar.n = null;
                    lqaVar.r();
                    lqaVar.requestLayout();
                }
            }
            W0(headerSpec.c != null && x12Var3.a0(), z);
        }
    }

    public final void F0() {
        int i = 0;
        while (true) {
            x12[] x12VarArr = this.F1;
            if (i >= x12VarArr.length) {
                this.g3 = true;
                return;
            }
            x12 x12Var = x12VarArr[i];
            if (x12Var != null) {
                x12Var.L();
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
            f22 f22Var = this.o3;
            if (i == f22Var.a && round == f22Var.b) {
                return;
            }
            int length = g0.length;
            for (int i2 = 0; i2 < length; i2++) {
                View view = g0[i2];
                d12 d12Var = this.B2;
                view.offsetTopAndBottom((view == d12Var ? f22Var.b : f22Var.a) - (view == d12Var ? round : i));
            }
            f22Var.a = i;
            f22Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void G0() {
        int i = 0;
        this.g3 = false;
        while (true) {
            x12[] x12VarArr = this.F1;
            if (i >= x12VarArr.length) {
                break;
            }
            x12 x12Var = x12VarArr[i];
            if (x12Var != null) {
                x12Var.O();
            }
            i++;
        }
        if (isShowing()) {
            this.d3.x();
        }
        c22 c22Var = this.E2;
        if (c22Var != null) {
            c22Var.f();
        }
    }

    public final void H() {
        gl.p3(this, 0, false, null);
        gl.j3(this, ((double) gl.B(p0())) > 0.721d);
    }

    public final void H0() {
        z77 z77Var = this.L2;
        e eVar = this.k1;
        int i = this.N2;
        if (z77Var != null && z77Var.o5() && !ae2.z(i, 24, z77.B0(this.L2.k)) && (eVar instanceof ov1)) {
            ov1 ov1Var = (ov1) eVar;
            la7 la7Var = ov1Var.y5;
            if (la7Var == null) {
                la7Var = la7.b(this.L2.k.suggested_post);
            }
            if (!j2b.R(i, la7Var.a)) {
                ov1Var.vc(la7Var);
                return;
            }
        }
        if (this.L0 - this.M0 < 0) {
            gl.A3(this.A0);
            gl.A3(this.B0);
            try {
                this.R1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (fg7.s1(i).M3() || fg7.s1(i).l4.q1.f() <= this.M0) {
                return;
            }
            b1(eVar);
            return;
        }
        if (this.L2 == null && (eVar instanceof ov1)) {
            ov1 ov1Var2 = (ov1) eVar;
            if (ov1Var2.W7()) {
                sed I = ij.I(getContext(), ov1Var2.a(), new l02(this, (byte) 13), this.a);
                this.n1 = I != null ? (yx0) I.a : null;
                return;
            }
        }
        x12 x12Var = this.H1;
        if (x12Var == this.p1 || x12Var == this.w1) {
            R0(true, 0, 0, this.W1, w0());
        } else {
            if (x12Var.W(true, 0, 0, this.W1, w0())) {
                return;
            }
            this.F4 = true;
            dismiss();
        }
    }

    public final void I() {
        p15 p15Var;
        f62 f62Var;
        int i;
        ky kyVar = this.f3;
        lqa lqaVar = this.h2;
        if (lqaVar != null) {
            lqaVar.setRowHeight(kyVar.C);
        }
        b12 b12Var = this.e1;
        if (b12Var != null && (p15Var = this.c1) != null) {
            int left = b12Var.getLeft();
            int top = b12Var.getTop();
            int i2 = kyVar.h;
            int max = (int) Math.max(kyVar.u, 0.0f);
            int i3 = kyVar.i;
            int ceil = (int) Math.ceil(kyVar.E);
            Rect rect = this.f1;
            rect.set(i2, max, i3, ceil);
            int i4 = -left;
            int i5 = -top;
            rect.offset(i4, i5);
            p15Var.setBounds(rect);
            p15Var.setAlpha((int) (kyVar.F * 255.0f));
            rect.set(kyVar.h, (int) Math.floor(kyVar.G), kyVar.i, kyVar.e);
            rect.offset(i4, i5);
            p15 p15Var2 = this.d1;
            p15Var2.setBounds(rect);
            p15Var2.setAlpha((int) (kyVar.H * 255.0f));
            b12Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if (chatAttachAlertPhotoLayout != null && (f62Var = chatAttachAlertPhotoLayout.Q) != null && f62Var.getFastScroll() != null && f62Var.getFastScroll().i0 != (i = ((int) (kyVar.E - kyVar.f)) + chatAttachAlertPhotoLayout.I1)) {
                f62Var.getFastScroll().i0 = i;
                if (f62Var.e1 != null && f62Var.getMeasuredHeight() != 0) {
                    f62Var.p1();
                    f62Var.o1(f62Var.getTop());
                    f62Var.e1.invalidate();
                }
            }
        }
        E(kyVar);
        c12 c12Var = this.X1;
        if (c12Var != null && c12Var.getVisibility() == 0) {
            u1();
        }
        if (kyVar.m && this.I1 != null) {
            x12 x12Var = this.H1;
            float f = kyVar.u - kyVar.q;
            if (x12Var.getTranslationY() != f) {
                x12Var.setTranslationY(f);
                x12Var.t();
            }
            x12 x12Var2 = this.I1;
            float f2 = kyVar.u - kyVar.k[1];
            if (x12Var2.getTranslationY() != f2) {
                x12Var2.setTranslationY(f2);
                x12Var2.t();
            }
        }
        int i6 = 0;
        while (i6 < 2) {
            x12 x12Var3 = i6 == 0 ? this.H1 : this.I1;
            if (x12Var3 != null) {
                x12Var3.R(kyVar);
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
        if (i == 6 && gl.I1(eVar)) {
            if (this.u1 == null) {
                p52 p52Var = new p52(this, getContext(), this.a, (this.I0 || this.V2) ? false : true);
                this.u1 = p52Var;
                this.F1[5] = p52Var;
                n52 n52Var = this.v4;
                if (n52Var != null) {
                    p52Var.setDelegate(n52Var);
                } else if (eVar instanceof ov1) {
                    p52Var.setDelegate(new l02(this, (byte) 20));
                }
            }
            d1(this.u1);
        }
    }

    public final void J0(boolean z) {
        boolean z2 = this.R2;
        atb atbVar = this.a;
        if (!z2 && z) {
            x82 x82Var = new x82(3, this, atbVar, getContext());
            this.U0 = x82Var;
            d1(x82Var);
        }
        int i = 1;
        if (this.r1 == null) {
            t22 t22Var = new t22(this, atbVar, getContext());
            this.r1 = t22Var;
            this.F1[3] = t22Var;
            t22Var.setupBlurredSearchField(this.K4);
            this.r1.setDelegate(new l02(this, (byte) 19));
            if (this.I0) {
                this.r1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.k1;
        if (eVar instanceof ov1) {
            TLRPC.Chat chat = ((ov1) eVar).e;
            t22 t22Var2 = this.r1;
            if ((chat == null || ae2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                i = -1;
            }
            t22Var2.setMaxSelectedFiles(i);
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
        atb atbVar = this.a;
        if (!z) {
            x82 x82Var = new x82(5, this, atbVar, getContext());
            this.U0 = x82Var;
            d1(x82Var);
        }
        if (this.q1 == null) {
            w32 w32Var = new w32(this, atbVar, getContext());
            this.q1 = w32Var;
            this.F1[2] = w32Var;
            w32Var.setupBlurredSearchField(this.K4);
            this.q1.setDelegate(new q12(this));
        }
        e eVar = this.k1;
        if (eVar instanceof ov1) {
            TLRPC.Chat chat = ((ov1) eVar).e;
            this.q1.setMultipleSelectionAllowed(chat == null || ae2.N(chat) || !chat.slowmode_enabled);
        }
        d1(this.q1);
    }

    public final boolean L() {
        e eVar = this.k1;
        return (eVar instanceof ov1) && ((ov1) eVar).V4();
    }

    public final void L0(boolean z) {
        boolean z2 = this.O2;
        atb atbVar = this.a;
        if (!z2 && z) {
            x82 x82Var = new x82(4, this, atbVar, getContext());
            this.U0 = x82Var;
            d1(x82Var);
        }
        boolean z3 = false;
        if (this.v1 == null) {
            p42 p42Var = new p42(this.O0 ? 2 : 0, this, atbVar, getContext());
            this.v1 = p42Var;
            this.F1[4] = p42Var;
            p42Var.setDelegate(new r12(this));
        }
        int i = 1;
        if (this.I0) {
            this.v1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.k1;
            if (eVar instanceof ov1) {
                TLRPC.Chat chat = ((ov1) eVar).e;
                p42 p42Var2 = this.v1;
                if ((chat == null || ae2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                    i = -1;
                }
                p42Var2.setMaxSelectedFiles(i);
            } else {
                this.v1.setMaxSelectedFiles(this.W2);
                p42 p42Var3 = this.v1;
                if (!this.O0 && !this.X0) {
                    z3 = true;
                }
                p42Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        p42 p42Var4 = this.v1;
        p42Var4.r0 = this.O0;
        if (z) {
            d1(p42Var4);
        }
    }

    public final boolean M(CharSequence charSequence) {
        e eVar = this.k1;
        if (!(eVar instanceof ov1)) {
            return false;
        }
        return ChatActivityEnterView.O(this.N2, ((ov1) eVar).a(), eVar, charSequence);
    }

    public final void M0() {
        if (this.E3 == null && r0() > this.T.e && !this.S0 && this.I1 == null && J(this.H1)) {
            int currentItemTop = this.H1.getCurrentItemTop();
            int o0 = o0(this.H1);
            if (currentItemTop == Integer.MAX_VALUE || currentItemTop <= o0) {
                return;
            }
            this.H1.getKeyboardList().B0(currentItemTop - o0, or7.Y3, q53.h);
        }
    }

    public final void N(int i) {
        int customActionBarColorKey;
        if (this.l3) {
            x12 x12Var = this.I1;
            if (x12Var == null) {
                x12Var = this.H1;
            }
            if ((x12Var instanceof e32) && (customActionBarColorKey = ((e32) x12Var).getCustomActionBarColorKey()) >= 0) {
                this.m3 = etb.v0(customActionBarColorKey, this.a);
            }
            i = this.m3;
        }
        d25 d25Var = this.J4;
        if (d25Var.b != i) {
            d25Var.a(i);
            o1();
            b12 b12Var = this.e1;
            if (b12Var != null) {
                b12Var.invalidate();
            }
        }
    }

    public final int N0() {
        int i = this.g0;
        int i2 = this.h0;
        if (i <= 0 || i2 <= 0) {
            Configuration configuration = getContext().getResources().getConfiguration();
            i = gl.M(configuration.screenWidthDp);
            i2 = gl.M(configuration.screenHeightDp);
        }
        return gl.M(Math.min(i, i2) >= gl.M(600.0f) ? 58.0f : i > i2 ? 48.0f : 56.0f);
    }

    public final void O() {
        e12 e12Var = this.C2;
        if (e12Var == null) {
            return;
        }
        int childCount = e12Var.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            e12Var.getChildAt(i2);
        }
        boolean z = this.h3;
        int i3 = z ? etb.Yg : etb.j5;
        qx0 qx0Var = this.v2;
        atb atbVar = this.a;
        cub.X(qx0Var, i3, atbVar);
        int v0 = etb.v0(z ? etb.Yg : etb.j5, atbVar);
        boolean z2 = (this.X3 && v0 == this.W3) ? false : true;
        this.X3 = true;
        this.W3 = v0;
        r7 r7Var = this.q2;
        if (z2) {
            r7Var.setIconColor(v0);
        }
        etb.A1(etb.v0(z ? etb.Zg : etb.I5, atbVar), r7Var.getBackground());
        int i4 = etb.E8;
        r7Var.O(etb.v0(i4, atbVar), false);
        r7Var.O(etb.v0(i4, atbVar), true);
        r7Var.I(etb.v0(etb.G8, atbVar));
        r7 r7Var2 = this.s2;
        if (r7Var2 != null && z2) {
            r7Var2.setIconColor(v0);
        }
        r7 r7Var3 = this.u2;
        if (r7Var3 != null) {
            if (z2) {
                r7Var3.setIconColor(v0);
            }
            etb.A1(etb.v0(z ? etb.Zg : etb.I5, atbVar), r7Var3.getBackground());
        }
        g12 g12Var = this.N1;
        atb atbVar2 = g12Var.M;
        mv3 mv3Var = g12Var.a;
        int i5 = g12Var.L;
        if (i5 == 0) {
            mv3Var.setHintTextColor(etb.v0(etb.H6, atbVar2));
            int i6 = etb.G6;
            mv3Var.setCursorColor(etb.v0(i6, atbVar2));
            mv3Var.setTextColor(etb.v0(i6, atbVar2));
        } else if (i5 == 2 || i5 == 3) {
            mv3Var.setHintTextColor(-1929379841);
            mv3Var.setTextColor(-1);
            mv3Var.setCursorColor(-1);
            mv3Var.setHandlesColor(-1);
            mv3Var.setHighlightColor(822083583);
            mv3Var.E = -1;
        } else {
            mv3Var.setHintTextColor(etb.v0(etb.t5, atbVar2));
            mv3Var.setTextColor(etb.v0(etb.j5, atbVar2));
        }
        g12Var.c.setColorFilter(new PorterDuffColorFilter(etb.v0(etb.Oe, atbVar2), PorterDuff.Mode.MULTIPLY));
        nv3 nv3Var = g12Var.d;
        if (nv3Var != null) {
            nv3Var.updateColors();
        }
        cub.l(e12Var, 21, etb.A5, atbVar);
        int i7 = z ? etb.Yg : etb.j5;
        a aVar = this.g2;
        cub.l(aVar, 1, i7, atbVar);
        cub.l(aVar, 3, z ? etb.Zg : etb.I5, atbVar);
        cub.l(aVar, 5, z ? etb.Yg : etb.j5, atbVar);
        v1();
        int p0 = p0();
        etb.A1(p0, this.r);
        this.f4 = p0;
        N(p0);
        this.d.invalidate();
        while (true) {
            x12[] x12VarArr = this.F1;
            if (i >= x12VarArr.length) {
                H();
                return;
            }
            x12 x12Var = x12VarArr[i];
            if (x12Var != null) {
                x12Var.i();
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r2.getSelectedItemsCount() > 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (z77.c3(r0.k) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(boolean z) {
        boolean z2;
        e eVar = this.k1;
        if (eVar == null || !(eVar instanceof ov1)) {
            return;
        }
        ov1 ov1Var = (ov1) eVar;
        tv3 tv3Var = this.h1 ? this.Y1 : this.N1;
        String obj = tv3Var != null ? tv3Var.getText().toString() : null;
        if (this.L2 == null) {
            x12 x12Var = this.H1;
            z2 = true;
            if (x12Var != null) {
            }
            if (v54.g(this.N2).e(obj, ov1Var.w8) <= 0) {
                z77 z77Var = ov1Var.F5;
                if (z77Var != null) {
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
        s12 s12Var = this.d;
        if (s12Var != null) {
            s12Var.setVisibility(4);
        }
        Object obj = this.z2;
        if (obj != null) {
            this.z2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof uua) {
                ((uua) obj).d();
            }
        }
        K();
        x12 x12Var = this.j4;
        this.j4 = null;
        if (x12Var != null) {
            x12Var.A(false);
        }
        S();
        lqa lqaVar = this.h2;
        if (lqaVar != null) {
            lqaVar.w(false);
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
            e32 e32Var = (e32) longSparseArray.valueAt(i);
            if (e32Var != null) {
                ArrayList arrayList = this.n3;
                if (!arrayList.contains(e32Var)) {
                    arrayList.add(e32Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        V();
        int i2 = 1;
        while (true) {
            x12[] x12VarArr = this.F1;
            if (i2 >= x12VarArr.length) {
                break;
            }
            x12 x12Var2 = x12VarArr[i2];
            if (x12Var2 != null) {
                x12Var2.w();
                this.d.removeView(x12VarArr[i2]);
                x12VarArr[i2] = null;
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
            WeakHashMap weakHashMap = pmc.a;
            fmc.c(fragmentView);
        }
    }

    public final void Q() {
        xr4.d(this.O1, psb.C(this.v0.e, this.w0.e, wqe.a(this.x0.e), this.V2 ? 0.0f : 1.0f));
    }

    public final void Q0() {
        s12 s12Var;
        K();
        this.L3 = false;
        if (g0() != null) {
            G(0);
        }
        f22 f22Var = this.o3;
        f22Var.a = 0;
        f22Var.b = 0;
        f22Var.c = 0;
        f22Var.d = 0;
        f22Var.e = 0;
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            this.A3 = null;
            valueAnimator.cancel();
        }
        this.z3 = j1(this.H1);
        x12 x12Var = this.u3;
        if (x12Var != null) {
            this.u3 = null;
            x12Var.H();
        }
        this.v3 = false;
        x12 x12Var2 = this.H1;
        if (x12Var2 != null) {
            x12Var2.F();
        }
        x12 x12Var3 = this.I1;
        if (x12Var3 != null && x12Var3 != this.H1) {
            x12Var3.F();
        }
        this.q3 = false;
        this.r3 = false;
        if (this.s3 && (s12Var = this.d) != null) {
            s12Var.removeCallbacks(this.t3);
        }
        this.s3 = false;
        g12 g12Var = this.N1;
        if (g12Var != null && this.G4 != null) {
            l1();
        }
        if (g12Var != null) {
            g12Var.s(false);
            g12Var.e();
        }
        j12 j12Var = this.Y1;
        if (j12Var != null) {
            j12Var.s(false);
            j12Var.e();
        }
    }

    public final void R() {
        l12 l12Var = this.R1;
        d12 d12Var = this.Q1;
        c12 c12Var = this.X1;
        if (c12Var == null || c12Var.getVisibility() != 0 || c12Var.getAlpha() == 0.0f) {
            d12Var.setTranslationY(0.0f);
            l12Var.setAlpha(1.0f);
            return;
        }
        float f = this.s0.e;
        float abs = Math.abs(gl.S1(-1.0f, 1.0f, f));
        l12Var.setAlpha(abs * abs * abs * abs);
        d12Var.setTranslationY(gl.S1(0.0f, ((c12Var.getTranslationY() + c12Var.getTop()) - d12Var.getTop()) + gl.M(8.0f), q53.j.getInterpolation(f)));
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.M2) {
            return false;
        }
        e eVar = this.k1;
        if (eVar instanceof ov1) {
            ov1 ov1Var = (ov1) eVar;
            TLRPC.Chat chat = ov1Var.e;
            if (ov1Var.i() != null || ((ae2.T(chat) && chat.megagroup) || !ae2.T(chat))) {
                fg7.s1(this.N2).X3.edit().putBoolean("silent_" + ov1Var.a(), !z).commit();
            }
        }
        if (M(j0().getText())) {
            return true;
        }
        C();
        if (this.x0.f) {
            this.M2 = true;
            this.d3.z0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long k0 = k0();
        x12 x12Var = this.H1;
        return ij.Y(this.N2, k0, f0() + (x12Var != null ? x12Var.getSelectedItemsCount() : 1), new vhc() { // from class: w02
            @Override // vhc
            public final void a(Object obj) {
                j22 j22Var = j22.this;
                j22Var.M2 = true;
                j22Var.d3.z0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    public final void S() {
        a aVar = this.g2;
        if (aVar.o0) {
            aVar.r(true);
        }
        lqa lqaVar = this.h2;
        if (lqaVar == null || !lqaVar.N) {
            return;
        }
        lqaVar.x(true);
    }

    public final void S0(boolean z) {
        e eVar;
        View view = this.P3;
        dl1 dl1Var = this.O3;
        if (view != null) {
            view.removeOnLayoutChangeListener(dl1Var);
            this.P3 = null;
        }
        if (!z || (eVar = this.k1) == null || eVar.getFragmentView() == null) {
            return;
        }
        View fragmentView = eVar.getFragmentView();
        this.P3 = fragmentView;
        fragmentView.addOnLayoutChangeListener(dl1Var);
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
        c12 c12Var;
        ?? r5;
        f12 f12Var;
        if (this.d == null || this.H1 == null || this.c4) {
            return;
        }
        ky kyVar = this.f3;
        kyVar.K = 0;
        RectF rectF = kyVar.A;
        RectF rectF2 = kyVar.y;
        int[] iArr = kyVar.b;
        float[] fArr = kyVar.k;
        kyVar.C = N0();
        gy gyVar = this.b;
        kyVar.a(gyVar.getWidth());
        kyVar.c = gyVar.getHeight();
        kyVar.d = this.d.getWidth();
        kyVar.e = this.d.getHeight();
        boolean z2 = this.l1;
        kyVar.f = z2 ? 0 : this.T.c;
        kyVar.g = this.T.e;
        int i2 = this.w;
        kyVar.h = i2;
        kyVar.i = this.d.getWidth() - i2;
        kyVar.j = q0();
        for (int i3 = 0; i3 < 2; i3++) {
            fArr[i3] = (kyVar.f + iArr[i3]) - kyVar.j;
        }
        x12 x12Var = this.I1;
        boolean z3 = x12Var != null && ((this.H1 instanceof c72) || (x12Var instanceof c72));
        kyVar.r = z3;
        kyVar.s = z3 ? this.i1 : 0.0f;
        d52 d52Var = this.i2;
        kyVar.l = d52Var != null ? d52Var.d : 0.0f;
        kyVar.a(this.g4);
        if (kyVar.m) {
            float f3 = kyVar.p;
            f = (gl.M(78.0f) * kyVar.o) + nf4.A(fArr[1], f3, kyVar.n, f3);
        } else if (kyVar.r) {
            float f4 = fArr[0];
            f = nf4.A(fArr[1], f4, kyVar.s, f4);
        } else {
            f = fArr[0];
        }
        float max = Math.max(f, 0.0f);
        float f5 = kyVar.l;
        kyVar.u = nf4.A(0.0f, max, f5, max) - kyVar.t;
        kyVar.v = 1.0f - f5;
        int i4 = this.f4;
        kyVar.w = i4;
        kyVar.x = Color.alpha(i4) == 255 && !z2;
        int M = gl.M(7.0f);
        rectF2.setEmpty();
        kyVar.z = 0.0f;
        c12 c12Var2 = this.X1;
        if (c12Var2 == null || c12Var2.getVisibility() != 0 || c12Var2.getAlpha() <= 0.0f) {
            i = 0;
            z = 1;
            f2 = 1.0f;
        } else {
            float s0 = s0(kyVar) + c12Var2.getTop();
            float f6 = M;
            i = 0;
            f2 = 1.0f;
            z = 1;
            rectF2.set(c12Var2.getX() + f6, s0 + f6, (c12Var2.getX() + c12Var2.getWidth()) - f6, (s0 + c12Var2.getHeight()) - f6);
            kyVar.z = c12Var2.getAlpha();
        }
        rectF.setEmpty();
        kyVar.B = 0.0f;
        d12 d12Var = this.B2;
        if (d12Var != null) {
            c12Var = c12Var2;
            A(kyVar, d12Var, d12Var.getY(), M, M, d12Var.getAlpha());
        } else {
            c12Var = c12Var2;
        }
        d12 d12Var2 = this.M1;
        if (d12Var2 != null && (f12Var = this.L1) != null && f12Var.getAlpha() > 0.0f) {
            A(kyVar, d12Var2, d12Var2.getY(), M + f12Var.getTop() + ((int) this.Z2), 0, d12Var2.getAlpha() * f12Var.getAlpha());
        }
        d12 d12Var3 = this.Q1;
        if (d12Var3 != null) {
            float f7 = (c12Var == null || c12Var.getVisibility() != 0 || c12Var.getAlpha() == 0.0f) ? 0.0f : this.s0.e;
            if (f7 < f2) {
                A(kyVar, d12Var3, d12Var3.getTop(), 0, 0, (f2 - f7) * d12Var3.getAlpha());
            }
        }
        hn hnVar = this.I2;
        if (hnVar != null) {
            int i5 = i;
            A(kyVar, hnVar, hnVar.getY(), i5 == true ? 1 : 0, i, hnVar.getAlpha());
            r5 = i5;
        } else {
            r5 = i;
        }
        kyVar.a((int) this.a0);
        kyVar.D = Math.max(kyVar.f, kyVar.u - gl.M(f2));
        x12 x12Var2 = this.I1;
        if (x12Var2 == null || d52Var == null || d52Var.d != 0.0f) {
            x12Var2 = this.H1;
        }
        float f8 = this.H1.k() ? 0.0f : f2;
        x12 x12Var3 = this.I1;
        if (x12Var3 != null) {
            f8 = nf4.A(x12Var3.k() ? 0.0f : f2, f8, kyVar.m ? kyVar.n : kyVar.r ? kyVar.s : f2, f8);
        }
        float M2 = gl.M(6.0f) + N0() + kyVar.f;
        if (!rectF2.isEmpty()) {
            M2 = nf4.A(rectF2.bottom + gl.M(5.33f), M2, kyVar.z, M2);
        }
        kyVar.E = M2;
        kyVar.F = (x12Var2.l() || d52Var == null || !d52Var.h || !d52Var.g) ? 0.0f : d52Var.d;
        kyVar.G = rectF.isEmpty() ? kyVar.e : rectF.top - gl.M(9.0f);
        kyVar.H = kyVar.B * f8;
        x12 x12Var4 = this.H1;
        x12 x12Var5 = this.I1;
        kyVar.a(iArr[r5]);
        kyVar.a(iArr[z]);
        kyVar.a(kyVar.c);
        kyVar.a(kyVar.d);
        kyVar.a(kyVar.e);
        kyVar.a(kyVar.f);
        kyVar.a(kyVar.g);
        kyVar.a(kyVar.h);
        kyVar.a(kyVar.i);
        kyVar.a(kyVar.j);
        kyVar.a(fArr[r5]);
        kyVar.a(fArr[z]);
        kyVar.a(kyVar.l);
        kyVar.a(kyVar.m ? f2 : 0.0f);
        kyVar.a(kyVar.n);
        kyVar.a(kyVar.o);
        kyVar.a(kyVar.p);
        kyVar.a(kyVar.q);
        kyVar.a(kyVar.r ? f2 : 0.0f);
        kyVar.a(kyVar.s);
        kyVar.a(kyVar.t);
        kyVar.a(kyVar.u);
        kyVar.a(kyVar.v);
        kyVar.a(kyVar.w >>> 16);
        kyVar.a(kyVar.w & 65535);
        kyVar.a(kyVar.x ? f2 : 0.0f);
        kyVar.a(rectF2.left);
        kyVar.a(rectF2.top);
        kyVar.a(rectF2.right);
        kyVar.a(rectF2.bottom);
        kyVar.a(kyVar.z);
        kyVar.a(rectF.left);
        kyVar.a(rectF.top);
        kyVar.a(rectF.right);
        kyVar.a(rectF.bottom);
        kyVar.a(kyVar.B);
        kyVar.a(kyVar.C);
        kyVar.a(kyVar.D);
        kyVar.a(kyVar.E);
        kyVar.a(kyVar.F);
        kyVar.a(kyVar.G);
        kyVar.a(kyVar.H);
        boolean z4 = (x12Var4 == kyVar.M && x12Var5 == kyVar.N && kyVar.K == kyVar.L) ? r5 : z;
        if (!z4) {
            int i6 = r5;
            while (true) {
                if (i6 >= kyVar.K) {
                    break;
                }
                if (Float.compare(kyVar.I[i6], kyVar.J[i6]) != 0) {
                    z4 = z;
                    break;
                }
                i6++;
            }
        }
        float[] fArr2 = kyVar.J;
        kyVar.J = kyVar.I;
        kyVar.I = fArr2;
        kyVar.L = kyVar.K;
        kyVar.M = x12Var4;
        kyVar.N = x12Var5;
        if (z4) {
            kyVar.a++;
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
        tv3 j0 = j0();
        this.h1 = z;
        tv3 j02 = j0();
        final byte b = 1;
        final boolean z3 = this.M1.getTag() != null;
        x12 x12Var = this.H1;
        final boolean z4 = this.h1 && (x12Var == this.p1 || x12Var == this.w1);
        c12 c12Var = this.X1;
        f12 f12Var = this.L1;
        if (z2) {
            c12Var.setVisibility(z3 ? 0 : 8);
            ViewPropertyAnimator duration = c12Var.animate().alpha((z4 && z3) ? 1.0f : 0.0f).setDuration(320L);
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).setUpdateListener(new m02(this, (byte) 4)).withEndAction(new Runnable(this) { // from class: n02
                public final /* synthetic */ j22 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    j22 j22Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                j22Var.L1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                j22Var.X1.setVisibility(8);
                            }
                            j22Var.w1();
                            break;
                    }
                }
            }).start();
            f12Var.setVisibility(0);
            f12Var.animate().translationY((z4 || !z3) ? f12Var.getMeasuredHeight() : 0.0f).alpha((z4 || !z3) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(q53Var).setUpdateListener(new m02(this, r3)).withEndAction(new Runnable(this) { // from class: n02
                public final /* synthetic */ j22 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = r4;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    j22 j22Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                j22Var.L1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                j22Var.X1.setVisibility(8);
                            }
                            j22Var.w1();
                            break;
                    }
                }
            }).start();
        } else {
            c12Var.setVisibility((z4 && z3) ? 0 : 8);
            c12Var.setAlpha((z4 && z3) ? 1.0f : 0.0f);
            w1();
            f12Var.setAlpha((z4 || !z3) ? 0.0f : 1.0f);
            f12Var.setTranslationY((z4 || !z3) ? f12Var.getMeasuredHeight() : 0.0f);
            f12Var.setVisibility((z4 || !z3) ? (byte) 8 : (byte) 0);
        }
        if (j0 != j02) {
            j0.m(true);
            j02.setText(gm.cloneSpans(j0.getText()));
            j02.getEditText().setAllowTextEntitiesIntersection(j0.getEditText().getAllowTextEntitiesIntersection());
            if (j0.getEditText().isFocused()) {
                j02.getEditText().requestFocus();
                j02.getEditText().setSelection(j0.getEditText().getSelectionStart(), j0.getEditText().getSelectionEnd());
            }
        }
        gl.d3(new gr0(this, b));
    }

    public final void U() {
        zb1 zb1Var = new zb1(this, getContext(), this.a1, LaunchActivity.Q(), this.a, (byte) 1);
        this.G4 = zb1Var;
        zb1Var.p(new l25(this));
        s12 s12Var = this.d;
        s12Var.addView(this.G4, s12Var.indexOfChild(this.M1), vxe.e(-1, -1, 83));
        zb1 zb1Var2 = this.G4;
        zb1Var2.getAdapter().c = false;
        zb1Var2.getAdapter().d = false;
        zb1Var2.getAdapter().e = false;
        e eVar = this.k1;
        if (eVar instanceof ov1) {
            zb1Var2.getAdapter().n0 = false;
            ov1 ov1Var = (ov1) eVar;
            v47 adapter = zb1Var2.getAdapter();
            ov1Var.i();
            TLRPC.Chat chat = ov1Var.e;
            adapter.getClass();
            adapter.m0 = chat;
            zb1Var2.getAdapter().V(ov1Var.s8);
            zb1Var2.getAdapter().f0 = ov1Var.e != null;
        } else {
            zb1Var2.getAdapter().n0 = true;
            zb1Var2.getAdapter().V(null);
            zb1Var2.getAdapter().f0 = false;
        }
        zb1Var2.getAdapter().g0 = false;
        l1();
    }

    public final void U0(int i, z77 z77Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (z77Var != null && (chatAttachAlertPhotoLayout = this.p1) != null) {
            chatAttachAlertPhotoLayout.o0();
        }
        if (this.L2 == z77Var && this.K2 == i) {
            return;
        }
        this.L2 = z77Var;
        if (z77Var != null && z77Var.z2()) {
            i = this.L2.I3() ? 2 : this.L2.U2() ? 1 : 0;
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
            e32 e32Var = (e32) arrayList.get(size);
            if ((e32Var != this.H1 || this.N) && e32Var != this.I1) {
                arrayList.remove(size);
                e32Var.w();
                ViewParent parent = e32Var.getParent();
                s12 s12Var = this.d;
                if (parent == s12Var) {
                    s12Var.removeView(e32Var);
                }
            }
        }
    }

    public final void V0(float f) {
        int i;
        float translationY = this.d.getTranslationY() - this.E1;
        this.E1 = this.d.getHeight() * f;
        this.d.setTranslationY(translationY);
        c52 c52Var = this.C1;
        if (c52Var != null) {
            c52Var.setSendTransitionProgress(f);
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
        s12 s12Var;
        qm0 qm0Var = this.h4;
        if (qm0Var.f == z) {
            z94 z94Var = qm0Var.h;
            if (z94Var != null && z94Var.h) {
                return;
            }
            if (qm0Var.e == (z ? 1.0f : 0.0f)) {
                return;
            }
        }
        boolean z3 = z2 && (s12Var = this.d) != null && s12Var.isAttachedToWindow();
        this.i4 = !z3;
        try {
            qm0Var.a(z, z3);
        } finally {
            this.i4 = false;
        }
    }

    public final void X() {
        hd hdVar = this.E4;
        if (hdVar != null) {
            this.E4 = null;
            hdVar.dismiss();
        }
        b82 b82Var = this.s1;
        if (b82Var != null) {
            hd hdVar2 = b82Var.x1;
            if (hdVar2 != null) {
                b82Var.x1 = null;
                hdVar2.dismiss();
            }
            r41 r41Var = b82Var.w1;
            if (r41Var != null && r41Var.isShowing()) {
                r41Var.X();
                r41Var.C0();
            }
        }
        b82 b82Var2 = this.t1;
        if (b82Var2 != null) {
            hd hdVar3 = b82Var2.x1;
            if (hdVar3 != null) {
                b82Var2.x1 = null;
                hdVar3.dismiss();
            }
            r41 r41Var2 = b82Var2.w1;
            if (r41Var2 != null && r41Var2.isShowing()) {
                r41Var2.X();
                r41Var2.C0();
            }
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0() && PhotoViewer.r0().b2 == this) {
            PhotoViewer.r0().A(false, true);
        }
        dy1 dy1Var = this.m1;
        if (dy1Var != null) {
            this.m1 = null;
            dy1Var.f(false);
        }
        yx0 yx0Var = this.n1;
        if (yx0Var != null) {
            this.n1 = null;
            if (yx0Var.isShowing()) {
                yx0Var.dismiss();
            }
        }
        this.F4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.p0(false);
        }
        g12 g12Var = this.N1;
        if (g12Var != null) {
            gl.u1(g12Var.getEditText());
        }
        j12 j12Var = this.Y1;
        if (j12Var != null) {
            gl.u1(j12Var.getEditText());
        }
        d0();
        if (this.C4 != null) {
            this.C4 = null;
            P0();
        } else {
            p1 p1Var = this.O;
            if (p1Var != null) {
                gl.r(p1Var);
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
            s12 s12Var = this.d;
            byte b = 0;
            animatorSet.playTogether(ObjectAnimator.ofFloat(s12Var, (Property<s12, Float>) View.TRANSLATION_Y, gl.M(10.0f) + (s12Var != null ? s12Var.getMeasuredHeight() : 0)), ObjectAnimator.ofInt(this.f, rn.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(q53.g);
            this.y.addListener(new dy(this, b));
            or7.e().k(or7.j1, 512);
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
            j22 j22Var = chatAttachAlertPhotoLayout.d;
            chatAttachAlertPhotoLayout.v1 = (j22Var.Z1 == 0 || j22Var.G0) ? false : true;
        }
    }

    public final void Z(x12 x12Var) {
        c72 c72Var = this.w1;
        if (x12Var == c72Var) {
            c72Var.f0 = false;
            ViewPropertyAnimator viewPropertyAnimator = c72Var.d0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                c72Var.d0 = null;
            }
            c72Var.O.setAlpha(0.0f);
            c72Var.V = null;
            b72 b72Var = c72Var.M;
            ArrayList arrayList = b72Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((a72) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    z62 z62Var = (z62) arrayList2.get(i2);
                    lua luaVar = z62Var.s;
                    if (luaVar != null) {
                        luaVar.b(z62Var.O.z);
                        z62Var.s = null;
                    }
                }
            }
            arrayList.clear();
            b72Var.c.clear();
            b72Var.h = new ArrayList();
            b72Var.d = new HashMap();
            b72Var.requestLayout();
            c72Var.f0();
        }
        x12Var.setVisibility(8);
        if (x12Var != this.p1) {
            ViewParent parent = x12Var.getParent();
            s12 s12Var = this.d;
            if (parent == s12Var) {
                s12Var.removeView(x12Var);
            }
        }
        x12Var.B();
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
            if ((eVar instanceof ov1) && !((ov1) eVar).y()) {
                z2 = true;
                if (this.A4 == z2) {
                    if (z2) {
                        fg7.s1(this.N2).Q1().b();
                    }
                    this.A4 = z2;
                    ImageView imageView = this.C0;
                    imageView.setVisibility(0);
                    ImageView imageView2 = this.E0;
                    imageView2.setVisibility(0);
                    ViewPropertyAnimator scaleY = imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f);
                    q53 q53Var = q53.h;
                    scaleY.setInterpolator(q53Var).setDuration(420L).withEndAction(new t02(this, z2, b2)).start();
                    imageView2.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(q53Var).setDuration(420L).withEndAction(new t02(this, z2, b)).start();
                    if (z2) {
                        gc gcVar = this.D0;
                        Objects.requireNonNull(gcVar);
                        imageView.postDelayed(new fc(gcVar, (byte) 1), 220L);
                        gc gcVar2 = this.F0;
                        Objects.requireNonNull(gcVar2);
                        imageView2.postDelayed(new fc(gcVar2, (byte) 1), 220L);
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

    @Override // tx0
    public final void a() {
        this.H1.K();
        if (this.h2 != null) {
            n0();
        }
        gl.h2(ue6.M0(2131754917, "AccDescrAttachButton"));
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
        r7 r7Var = this.w2;
        if (r7Var != null) {
            this.v2.setTranslationY(0.0f);
            r7Var.setVisibility(8);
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
        if (longSparseArray.get(j) != null && Objects.equals(str, ((e32) longSparseArray.get(j)).getStartCommand())) {
            e32 e32Var = (e32) longSparseArray.get(j);
            if (e32Var.S) {
                e32Var.S = false;
            }
            z3 = true;
            if (longSparseArray.get(j) != null) {
                ((e32) longSparseArray.get(j)).U.setSwipeOffsetAnimationDisallowed(z3);
                e1((x12) longSparseArray.get(j), -j, z2);
                if (z) {
                    e32 e32Var2 = (e32) longSparseArray.get(j);
                    TLRPC.User X1 = fg7.s1(e32Var2.Q).X1(Long.valueOf(e32Var2.L));
                    ArrayList<TLRPC.TL_attachMenuBot> arrayList = nv6.d0(e32Var2.Q).b.bots;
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
                        if (tL_attachMenuBot.bot_id == e32Var2.L) {
                            break;
                        }
                    }
                    if (tL_attachMenuBot != null) {
                        gl.e3(new sy1(e32Var2, tL_attachMenuBot.show_in_side_menu ? tL_attachMenuBot.show_in_attach_menu ? ue6.a0("BotAttachMenuShortcatAddedAttachAndSide", null, 2131753123, X1.first_name) : ue6.a0("BotAttachMenuShortcatAddedSide", null, 2131753122, X1.first_name) : ue6.a0("BotAttachMenuShortcatAddedAttach", null, 2131753124, X1.first_name), (byte) 11), 200L);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        e eVar = this.k1;
        if (eVar instanceof ov1) {
            e32 e32Var3 = new e32(this, this.a, getContext());
            e32 e32Var4 = (e32) longSparseArray.get(j);
            if (e32Var4 != null) {
                ArrayList arrayList2 = this.n3;
                if (!arrayList2.contains(e32Var4)) {
                    arrayList2.add(e32Var4);
                }
            }
            longSparseArray.put(j, e32Var3);
            ((e32) longSparseArray.get(j)).setDelegate(new i12(this, e32Var3, str, j));
            ov1 ov1Var = (ov1) eVar;
            z77 replyingMessageObject = ov1Var.a0.getReplyingMessageObject();
            e32 e32Var5 = (e32) longSparseArray.get(j);
            long a = ov1Var.a();
            int i2 = replyingMessageObject != null ? replyingMessageObject.k.id : 0;
            long j7 = ov1Var.j7();
            ax0 ax0Var = e32Var5.J;
            int i3 = this.N2;
            e32Var5.Q = i3;
            e32Var5.M = a;
            e32Var5.L = j;
            e32Var5.O = i2;
            e32Var5.P = j7;
            e32Var5.R = str;
            a8 a8Var = e32Var5.a0;
            if (a8Var != null) {
                nv6.d0(i3);
                a8Var.setVisibility(0);
            }
            z3 = true;
            ax0Var.setBotUser(fg7.s1(i3).X1(Long.valueOf(j)));
            ax0Var.p(i3, j);
            TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
            tL_messages_requestWebView.peer = fg7.s1(i3).j1(a);
            tL_messages_requestWebView.bot = fg7.s1(i3).o1(j);
            tL_messages_requestWebView.silent = false;
            tL_messages_requestWebView.platform = "android";
            if (a < 0 && (N0 = fg7.s1(i3).N0(-a)) != null && (peer = N0.default_send_as) != null) {
                tL_messages_requestWebView.send_as = fg7.s1(i3).m1(peer);
                tL_messages_requestWebView.flags |= TLObject.FLAG_13;
            }
            if (str != null) {
                tL_messages_requestWebView.start_param = str;
                tL_messages_requestWebView.flags |= 8;
            }
            if (i2 != 0) {
                oca.B(i3);
                TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                tL_inputReplyToMessage.reply_to_msg_id = i2;
                tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                if (j7 != 0) {
                    tL_inputReplyToMessage.monoforum_peer_id = fg7.s1(i3).j1(j7);
                    tL_messages_requestWebView.reply_to.flags |= 32;
                }
                tL_messages_requestWebView.flags |= 1;
            } else if (j7 != 0) {
                TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                tL_inputReplyToMonoForum.monoforum_peer_id = fg7.s1(i3).j1(j7);
                tL_messages_requestWebView.flags |= 1;
            }
            JSONObject u = ix0.u(e32Var5.c, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_messages_requestWebView.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_messages_requestWebView.flags |= 4;
            }
            ConnectionsManager.getInstance(i3).sendRequest(tL_messages_requestWebView, new w22(e32Var5, i3, b));
            or7.f(i3).b(e32Var5, or7.z1);
            if (longSparseArray.get(j) != null) {
            }
        }
        z3 = true;
        if (longSparseArray.get(j) != null) {
        }
    }

    @Override // tx0
    public final boolean b() {
        return true;
    }

    public final void b0(c cVar) {
        String M0 = ue6.M0(2131752079, null);
        qx0 qx0Var = this.v2;
        qx0Var.setText(M0);
        this.b2 = false;
        this.B2.setVisibility(8);
        this.Z1 = (byte) 1;
        this.G0 = true;
        this.H0 = true;
        this.o1 = false;
        this.K0 = cVar;
        r7 r7Var = this.w2;
        if (r7Var != null) {
            qx0Var.setTranslationY(-gl.M(8.0f));
            r7Var.setVisibility(0);
            r7Var.setClickable(true);
            r7Var.setAlpha(1.0f);
            r7Var.setScaleX(1.0f);
            r7Var.setScaleY(1.0f);
        }
    }

    public final void b1(e eVar) {
        if ((eVar instanceof ov1) && ae2.V(((ov1) eVar).e)) {
            new p31(this.y2, this.a).f(fg7.s1(this.N2).l4.q1.f(), new sy1(this, eVar, (byte) 5)).j();
        }
    }

    @Override // jy
    public final void c() {
        d0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            uua uuaVar = this.R3;
            if (uuaVar != null) {
                uuaVar.d();
            }
            AnimatorSet animatorSet2 = this.S3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.y = null;
            this.E = (byte) 0;
        }
    }

    public final void c0(e22 e22Var, boolean z) {
        boolean z2;
        boolean z3 = this.Z1 != 0 || this.c2 || this.G0 || this.O0;
        byte b = 3;
        byte b2 = 2;
        if (z) {
            e22Var.c = ue6.M0(2131753943, null);
            e22Var.d = new gr0(this, b2);
            e22Var.e = (byte) 3;
        } else if (this.x2 || z3) {
            qx0 qx0Var = this.v2;
            e22Var.c = qx0Var != null ? qx0Var.getText() : null;
            if (this.N0 && this.Z1 != 2 && this.x2 && !z3) {
                e22Var.d = new gr0(this, b);
                e22Var.e = (byte) 2;
            }
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        boolean z4 = (z || chatAttachAlertPhotoLayout == null) ? false : true;
        e22Var.g = ((z4 || z) && this.x2 && this.Z1 == 0 && !this.c2) || (z4 && !this.G0 && !this.c2 && (!(this.Z1 == 0 && this.x2) && (this.P2 || this.Q2)));
        if (z4 && this.x2 && this.o1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.u0()) {
                z2 = true;
                e22Var.h = z2;
                e22Var.i = (z4 || !this.H0 || this.w2 == null) ? false : true;
            }
        }
        z2 = false;
        e22Var.h = z2;
        e22Var.i = (z4 || !this.H0 || this.w2 == null) ? false : true;
    }

    public final boolean c1(boolean z, boolean z2) {
        g12 g12Var;
        float f;
        int i;
        x12 x12Var;
        this.t0.a(z, true);
        d12 d12Var = this.M1;
        if (z == (d12Var.getTag() != null)) {
            return false;
        }
        AnimatorSet animatorSet = this.V1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        d12Var.setTag(z ? 1 : null);
        g12 g12Var2 = this.N1;
        if (g12Var2.getEditText().isFocused()) {
            j(g12Var2.getEditText());
        }
        g12Var2.m(true);
        this.Y1.m(true);
        d52 d52Var = this.i2;
        d12 d12Var2 = this.B2;
        d12 d12Var3 = this.Q1;
        if (z) {
            if (!this.O0) {
                d12Var.setVisibility(0);
            }
            d12Var3.setVisibility(0);
        } else if (this.b2 && !d52Var.f) {
            d12Var2.setVisibility(0);
        }
        x12 x12Var2 = this.H1;
        boolean z3 = (x12Var2 == this.p1 || x12Var2 == this.w1) && this.h1;
        c12 c12Var = this.X1;
        f12 f12Var = this.L1;
        l12 l12Var = this.R1;
        if (z2) {
            this.V1 = new AnimatorSet();
            if (z3) {
                c12Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(d12Var, (Property<d12, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(f12Var, (Property<f12, Float>) property, (!z || z3) ? 0.0f : 1.0f));
            if (!z || z3) {
                g12Var = g12Var2;
            } else {
                f12Var.setVisibility(0);
                g12Var = g12Var2;
                arrayList.add(ObjectAnimator.ofFloat(f12Var, (Property<f12, Float>) View.TRANSLATION_Y, 0.0f));
            }
            arrayList.add(ObjectAnimator.ofFloat(c12Var, (Property<c12, Float>) property, (z && z3) ? 1.0f : 0.0f));
            Property property2 = View.SCALE_X;
            arrayList.add(ObjectAnimator.ofFloat(d12Var3, (Property<d12, Float>) property2, z ? 1.0f : 0.2f));
            Property property3 = View.SCALE_Y;
            arrayList.add(ObjectAnimator.ofFloat(d12Var3, (Property<d12, Float>) property3, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(d12Var3, (Property<d12, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(l12Var, (Property<l12, Float>) property2, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(l12Var, (Property<l12, Float>) property3, z ? 1.0f : 0.2f));
            if (d52Var.f) {
                arrayList.add(ObjectAnimator.ofFloat(d12Var, (Property<d12, Float>) View.TRANSLATION_Y, z ? 0.0f : gl.M(48.0f)));
            } else if (this.b2) {
                arrayList.add(ObjectAnimator.ofFloat(d12Var2, (Property<d12, Float>) View.TRANSLATION_Y, z ? gl.M(36.0f) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(d12Var2, (Property<d12, Float>) property, z ? 0.0f : 1.0f));
            }
            byte b = 3;
            if (z3) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new m02(this, b));
                arrayList.add(ofFloat);
            }
            this.V1.playTogether(arrayList);
            this.V1.setInterpolator(new DecelerateInterpolator());
            this.V1.setDuration(180L);
            this.V1.addListener(new y5(this, z, z3, b));
            this.V1.start();
            i = 0;
        } else {
            g12Var = g12Var2;
            d12Var.setAlpha(z ? 1.0f : 0.0f);
            f12Var.setAlpha((z && z3) ? 1.0f : 0.0f);
            if (!z || z3) {
                f = 0.0f;
                i = 0;
            } else {
                i = 0;
                f12Var.setVisibility(0);
                f = 0.0f;
                f12Var.setTranslationY(0.0f);
            }
            d12Var3.setScaleX(z ? 1.0f : 0.2f);
            d12Var3.setScaleY(z ? 1.0f : 0.2f);
            d12Var3.setAlpha(z ? 1.0f : f);
            c12Var.setVisibility((z && z3) ? i : 8);
            c12Var.setAlpha((z && z3) ? 1.0f : f);
            l12Var.setScaleX(z ? 1.0f : 0.2f);
            l12Var.setScaleY(z ? 1.0f : 0.2f);
            if (d52Var.f) {
                d12Var.setTranslationY(z ? f : gl.M(48.0f));
            } else if (this.b2 && ((x12Var = this.H1) == null || x12Var.X())) {
                d12Var2.setTranslationY(z ? gl.M(84.0f) : f);
            }
            if (!z) {
                d12Var.setVisibility(4);
                d12Var3.setVisibility(4);
            }
            if (z3) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.H1.getSelectedItemsCount());
        }
        l12Var.g(i, z2);
        l12Var.i(f0() + this.H1.getSelectedItemsCount(), this.L2 != null ? 0L : fg7.s1(this.N2).M1(k0()), true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) g12Var.getLayoutParams();
        int max = Math.max(gl.M(48.0f), l12Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            g12Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override // jy
    public void d() {
        d22 d22Var = this.d3;
        if (d22Var == null || this.B4) {
            this.C4 = null;
            P0();
        } else {
            p1 p1Var = new p1(this, (byte) 16);
            this.C4 = p1Var;
            d22Var.p(p1Var);
        }
    }

    public final void d0() {
        x12 x12Var;
        if (this.E == 1) {
            ky kyVar = this.f3;
            float f = kyVar.t;
            uua uuaVar = this.R3;
            if (uuaVar != null) {
                this.R3 = null;
                uuaVar.d();
            }
            AnimatorSet animatorSet = this.S3;
            if (animatorSet != null) {
                this.S3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            p12 p12Var = this.Q3;
            p12Var.getClass();
            p12Var.a(this, valueOf);
            this.E = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            co1 co1Var = this.T3;
            this.T3 = null;
            if (co1Var != null) {
                co1Var.run();
            }
            this.B2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.U3;
            if (valueAnimator != null) {
                this.U3 = null;
                valueAnimator.cancel();
            }
            if (f <= 0.0f || (x12Var = this.H1) == null) {
                kyVar.t = 0.0f;
                x12 x12Var2 = this.H1;
                if (x12Var2 != null) {
                    x12Var2.setTranslationY(0.0f);
                    return;
                }
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
            ofFloat.addUpdateListener(new kk(this, x12Var, (byte) 7));
            ofFloat.addListener(new v5(this, x12Var, (byte) 14));
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(q53.f);
            this.U3 = ofFloat;
            ofFloat.start();
        }
    }

    public final void d1(x12 x12Var) {
        long j = this.f2;
        x82 x82Var = this.U0;
        if (x12Var == x82Var) {
            j = x82Var.L;
        } else if (x12Var == this.p1) {
            j = 1;
        } else if (x12Var == this.r1) {
            j = 3;
        } else if (x12Var == this.v1) {
            j = 4;
        } else if (x12Var == this.q1) {
            j = 5;
        } else if (x12Var == this.u1) {
            j = 6;
        } else if (x12Var == this.s1) {
            j = 9;
        } else if (x12Var == this.x1) {
            j = 10;
        } else if (x12Var == this.y1) {
            j = 11;
        } else if (x12Var == this.t1) {
            j = 12;
        } else if (x12Var == this.z1) {
            j = 14;
        } else if (x12Var == this.A1) {
            j = 13;
        } else if (x12Var == this.B1) {
            j = 16;
        } else if (x12Var == this.C1) {
            j = 17;
        }
        e1(x12Var, j, true);
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != or7.T0 && i != or7.Z4 && i != or7.F1) {
            if (i == or7.i5) {
                this.L0 = fg7.s1(dgc.t0).H0();
            }
        } else {
            c22 c22Var = this.E2;
            if (c22Var != null) {
                c22Var.f();
            }
        }
    }

    @Override // jy, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        j12 j12Var;
        g12 g12Var;
        if (this.H1.x() || this.N) {
            return;
        }
        x12 x12Var = this.H1;
        c52 c52Var = this.C1;
        byte b = 0;
        boolean z = (x12Var != c52Var || c52Var == null || c52Var.W || c52Var.a1 == null) ? false : true;
        this.D1 = z;
        if (!z && (g12Var = this.N1) != null) {
            j(g12Var.getEditText());
        }
        if (!this.D1 && (j12Var = this.Y1) != null) {
            j(j12Var.getEditText());
        }
        e eVar = this.k1;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        boolean z2 = this.F4;
        byte b2 = 14;
        atb atbVar = this.a;
        if (z2 || eVar == null || this.H1.getSelectedItemsCount() <= 0 || this.G0) {
            int i = 0;
            while (true) {
                x12[] x12VarArr = this.F1;
                if (i >= x12VarArr.length) {
                    break;
                }
                x12 x12Var2 = x12VarArr[i];
                if (x12Var2 != null && this.H1 != x12Var2) {
                    x12Var2.x();
                }
                i++;
            }
            gl.p3(this, yn2.o(etb.v0(etb.a7, atbVar), 0), true, new l02(this, b2));
            if (eVar != null) {
                gl.m3(this, eVar.isLightStatusBar());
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
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, eVar.getParentActivity());
        String M0 = ue6.M0(2131751356, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131751357, null);
        alertDialog$Builder.j(ue6.M0(2131751363, null), new l02(this, b));
        byte b3 = 3;
        alertDialog$Builder.g(ue6.M0(2131752562, null), new l02(this, b3));
        hdVar.setOnCancelListener(new os0(this, b3));
        hdVar.O = new o1(this, b2);
        this.E4 = hdVar;
        hdVar.show();
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            cub.X(textView, etb.q7, atbVar);
        }
    }

    public final void e0(EditTextBoldCursor editTextBoldCursor, boolean z, int i) {
        if (this.N) {
            return;
        }
        if (!editTextBoldCursor.isFocusable() || !editTextBoldCursor.isShown()) {
            if (i > 0) {
                gl.e3(new dt1((Object) this, (Object) editTextBoldCursor, z, i, (byte) 1), 50L);
                return;
            } else {
                this.A2 = false;
                return;
            }
        }
        u(true, false);
        editTextBoldCursor.requestFocus();
        if (z) {
            gl.d3(new sy1(this, editTextBoldCursor, (byte) 6));
        }
    }

    public final void e1(x12 x12Var, long j, boolean z) {
        p62 p62Var;
        p62 p62Var2;
        int i;
        j22 j22Var = this;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (j22Var.z2 == null && j22Var.I1 == null && j22Var.V1 == null) {
            x12 x12Var2 = j22Var.H1;
            if (x12Var2 == x12Var) {
                x12Var2.V();
                return;
            }
            b82 b82Var = j22Var.t1;
            e eVar = j22Var.k1;
            if (x12Var == b82Var && !dgc.h(j22Var.N2).p()) {
                new op8(eVar, 39, false).show();
                return;
            }
            j22Var.w0.a(j == 1, z);
            j22Var.y0.h(Long.valueOf(j), z);
            j22Var.H2 = false;
            j22Var.F2 = false;
            j22Var.J2 = 0.0f;
            j22Var.I2.setVisibility(8);
            RadialProgressView radialProgressView = j22Var.G2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            d12 d12Var = j22Var.B2;
            d12Var.setAlpha(1.0f);
            d12Var.setTranslationY(j22Var.J2);
            int i2 = 0;
            while (true) {
                LongSparseArray longSparseArray = j22Var.G1;
                if (i2 >= longSparseArray.size()) {
                    break;
                }
                ((e32) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
                i2++;
            }
            j22Var.f2 = j;
            e12 e12Var = j22Var.C2;
            int childCount = e12Var.getChildCount();
            int i3 = 0;
            while (i3 < childCount) {
                View childAt = e12Var.getChildAt(i3);
                float f2 = f;
                if (childAt instanceof z12) {
                    ((z12) childAt).b(true);
                } else if (childAt instanceof y12) {
                    ((y12) childAt).a(true);
                }
                i3++;
                f = f2;
            }
            float f3 = f;
            j22Var.I1 = x12Var;
            lqa lqaVar = j22Var.h2;
            if (lqaVar != null) {
                lqaVar.w(false);
            }
            d52 d52Var = j22Var.i2;
            if (d52Var.d == f3) {
                j22Var.p1(j22Var.I1);
            }
            boolean z2 = j22Var.I1.q() != 0;
            if (d52Var.g != z2) {
                d52Var.g = z2;
                d52Var.a();
            }
            j22Var.S();
            j22Var.H1.C();
            x12 x12Var3 = j22Var.I1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
            if (x12Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            j22Var.I1.T(j22Var.H1);
            j22Var.I1.setVisibility(0);
            j22Var.B(j22Var.I1);
            j22Var.K();
            if (x12Var.getParent() != null) {
                j22Var.d.removeView(j22Var.I1);
            }
            int indexOfChild = j22Var.d.indexOfChild(j22Var.H1);
            if (j22Var.I1.getParent() != j22Var.d) {
                O0(j22Var.I1);
                s12 s12Var = j22Var.d;
                x12 x12Var4 = j22Var.I1;
                if (x12Var4 != j22Var.u1) {
                    indexOfChild++;
                }
                s12Var.addView(x12Var4, indexOfChild, vxe.c(-1.0f, -1));
            }
            gr0 gr0Var = new gr0(j22Var, (byte) 7);
            x12 x12Var5 = j22Var.H1;
            boolean z3 = x12Var5 instanceof c72;
            p12 p12Var = j22Var.j1;
            if (z3 || (j22Var.I1 instanceof c72)) {
                int max = Math.max(j22Var.I1.getWidth(), j22Var.H1.getWidth());
                x12 x12Var6 = j22Var.I1;
                if (x12Var6 instanceof c72) {
                    x12Var6.setTranslationX(max);
                    x12 x12Var7 = j22Var.H1;
                    if ((x12Var7 instanceof ChatAttachAlertPhotoLayout) && (p62Var2 = ((ChatAttachAlertPhotoLayout) x12Var7).e0) != null) {
                        p62Var2.setVisibility(4);
                    }
                } else {
                    j22Var.H1.setTranslationX(-max);
                    x12 x12Var8 = j22Var.I1;
                    if (x12Var8 == chatAttachAlertPhotoLayout && (p62Var = ((ChatAttachAlertPhotoLayout) x12Var8).e0) != null) {
                        p62Var.setVisibility(0);
                    }
                }
                j22Var.I1.setAlpha(1.0f);
                j22Var.H1.setAlpha(1.0f);
                x12 x12Var9 = j22Var.H1;
                if (z) {
                    p12Var.getClass();
                    p12Var.a(x12Var9, valueOf);
                    j22Var.d.getViewTreeObserver().addOnPreDrawListener(new gg1(j22Var, x12Var, gr0Var, (byte) 1));
                } else {
                    x12Var9.E(1.0f);
                    j22Var.I1.E(1.0f);
                    j22Var.H1.t();
                    j22Var.I1.t();
                    j22Var.d.invalidate();
                    x12 x12Var10 = j22Var.H1;
                    Float valueOf2 = Float.valueOf(1.0f);
                    p12Var.getClass();
                    p12Var.a(x12Var10, valueOf2);
                    gr0Var.run();
                }
            } else if (z) {
                AnimatorSet animatorSet = j22Var.p2;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    j22Var.p2 = null;
                }
                j22Var.S0 = false;
                if (d52Var.f) {
                    d52Var.f = false;
                    j22Var.u0.a(false, true);
                    if (j22Var.b2 && j22Var.M1.getTag() == null) {
                        d12Var.setVisibility(0);
                    }
                    if (eVar != null) {
                        gl.m3(j22Var, eVar.isLightStatusBar());
                    }
                }
                j22Var.T();
                ky kyVar = j22Var.f3;
                kyVar.p = Math.max(kyVar.k[0], f3);
                kyVar.q = kyVar.u;
                kyVar.n = f3;
                kyVar.o = f3;
                kyVar.m = true;
                j22Var.I1.setAlpha(f3);
                x12 x12Var11 = j22Var.H1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat(j22Var.H1, p12Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(d52Var, d52.i, d52Var.d, 0.0f));
                animatorSet2.setDuration(180L);
                animatorSet2.setInterpolator(q53.f);
                j22Var = this;
                animatorSet2.addListener(new o12(j22Var, kyVar, gr0Var, x12Var11, (byte) 0));
                j22Var.z2 = animatorSet2;
                x12 x12Var12 = j22Var.H1;
                p12Var.getClass();
                p12Var.a(x12Var12, valueOf);
                animatorSet2.start();
            } else {
                x12Var5.setAlpha(f3);
                gr0Var.run();
                j22Var.u1();
                j22Var.d.invalidate();
            }
            a aVar = j22Var.g2;
            if (aVar != null) {
                boolean z4 = x12Var instanceof e32;
                e32 e32Var = z4 ? (e32) x12Var : null;
                if (e32Var == null || !e32Var.i0) {
                    i = 0;
                    if (j22Var.l3) {
                        j22Var.l3 = false;
                        j22Var.b1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        j22Var.v1();
                        j22Var.B0();
                    }
                } else {
                    int customActionBarColorKey = e32Var.getCustomActionBarColorKey();
                    atb atbVar = j22Var.a;
                    int v0 = customActionBarColorKey >= 0 ? etb.v0(customActionBarColorKey, atbVar) : e32Var.getCustomActionBarBackground();
                    boolean z5 = e32Var.l0;
                    j22Var.b1 = z5;
                    j22Var.m3 = v0;
                    j22Var.l3 = true;
                    dw0 dw0Var = new dw0();
                    dw0Var.c(dw0Var.a, z5 ? v0 : 0, atbVar);
                    dw0Var.c(dw0Var.b, z5 ? v0 : 0, atbVar);
                    aVar.updateColors();
                    dw0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (lqaVar != null) {
                        int a = dw0Var.a(etb.G6);
                        lqaVar.setTitleColor(a);
                        i = 0;
                        lqaVar.d0(a, false);
                        lqaVar.c0(dw0Var.a(etb.u8), false);
                        lqaVar.h0();
                    } else {
                        i = 0;
                    }
                    j22Var.N(v0);
                }
                aVar.setForcedMenuWidth((j == 1 || j == 6 || j == 17 || z4) ? gl.M(46.0f) : j == 4 ? gl.M(84.0f) : i);
            }
        }
    }

    public final int f0() {
        d87 d87Var;
        b87 b87Var;
        e eVar = this.k1;
        if (!(eVar instanceof ov1) || (d87Var = ((ov1) eVar).x5) == null || (b87Var = d87Var.b) == null) {
            return 0;
        }
        return b87Var.g.size();
    }

    public final void f1(boolean z, Boolean bool) {
        j22 j22Var;
        if (this.s1 == null) {
            j22Var = this;
            b82 b82Var = new b82(j22Var, getContext(), false, this.a, bool);
            j22Var.s1 = b82Var;
            j22Var.F1[1] = b82Var;
            b82Var.setDelegate(new l02(j22Var, (byte) 18));
        } else {
            j22Var = this;
        }
        j22Var.e1(j22Var.s1, 9L, z);
    }

    @Override // jy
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
        d12 d12Var;
        d12 d12Var2;
        d12 d12Var3;
        hn hnVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.p3;
        if (viewArr != null || (d12Var = this.M1) == null || (d12Var2 = this.Q1) == null || (d12Var3 = this.B2) == null || (hnVar = this.I2) == null || (radialProgressView = this.G2) == null) {
            return viewArr;
        }
        View[] viewArr2 = {d12Var, d12Var2, d12Var3, hnVar, radialProgressView};
        this.p3 = viewArr2;
        return viewArr2;
    }

    public final void g1(int i) {
        f22 f22Var = this.o3;
        int i2 = f22Var.c - i;
        if (i2 > 0) {
            x12 x12Var = this.H1;
            RecyclerView keyboardList = x12Var != null ? x12Var.getKeyboardList() : null;
            if (keyboardList != null && keyboardList.isShown() && keyboardList.getLayoutManager() != null) {
                i2 = Math.min(i2, Math.max(0, keyboardList.canScrollVertically(1) ? (keyboardList.computeVerticalScrollRange() - keyboardList.computeVerticalScrollOffset()) - keyboardList.computeVerticalScrollExtent() : 0));
            }
            if (i2 > 0) {
                f22Var.c -= i2;
                this.d.requestLayout();
            }
        }
    }

    @Override // jy
    public final ArrayList h() {
        ArrayList<eub> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            x12[] x12VarArr = this.F1;
            if (i >= x12VarArr.length) {
                arrayList.add(new eub(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.i5));
                return arrayList;
            }
            x12 x12Var = x12VarArr[i];
            if (x12Var != null && (themeDescriptions = x12Var.getThemeDescriptions()) != null) {
                arrayList.addAll(themeDescriptions);
            }
            i++;
        }
    }

    public final TLRPC.Chat h0() {
        e eVar = this.k1;
        return eVar instanceof ov1 ? ((ov1) eVar).e : fg7.s1(this.N2).M0(Long.valueOf(-this.a1));
    }

    public final void h1(boolean z) {
        this.v3 = false;
        x12 x12Var = this.u3;
        if (x12Var != null) {
            this.u3 = null;
            x12Var.H();
        }
        x12 x12Var2 = this.H1;
        if (x12Var2 == null) {
            return;
        }
        this.u3 = x12Var2;
        f22 f22Var = this.o3;
        int i = f22Var.a;
        int i2 = this.b0;
        if (i2 < 0) {
            i2 = this.T.g;
        }
        this.w3 = Math.max(i, Math.max(0, i2 - this.T.e));
        this.x3 = f22Var.a;
        this.y3 = z;
        if ((this.H1 instanceof e32) && !this.H2) {
            this.B2.setVisibility(z ? 8 : 0);
        }
        this.u3.I(z);
    }

    public final float i0() {
        return r3.getMeasuredHeight() - ((1.0f - this.M1.getAlpha()) * (r3.getMeasuredHeight() - gl.M(84.0f)));
    }

    public final void i1() {
        x12 x12Var;
        int i;
        if (this.N1 == null || this.Y1 == null || (x12Var = this.H1) == null) {
            return;
        }
        if (x12Var.getOwnEmojiPanelView() != null) {
            i = this.H1.p() ? this.H1.getOwnEmojiPadding() : 0;
        } else {
            tv3 j0 = j0();
            int emojiPadding = j0.e ? j0.getEmojiPadding() : 0;
            if (j0.N) {
                this.q3 = true;
            }
            i = emojiPadding;
        }
        ay ayVar = this.H;
        if (i <= 0) {
            if (ayVar.w == 0 || this.r3) {
                return;
            }
            this.r3 = true;
            ayVar.i(this.q3 && !this.G);
            return;
        }
        this.q3 = false;
        if (ayVar.w != i || ayVar.s == 1 || this.r3) {
            this.r3 = false;
            ayVar.g(i);
            t0(r0());
        }
    }

    public final tv3 j0() {
        x12 x12Var;
        return (this.h1 && ((x12Var = this.H1) == this.p1 || x12Var == this.w1)) ? this.Y1 : this.N1;
    }

    public final long k0() {
        e eVar = this.k1;
        return eVar instanceof ov1 ? ((ov1) eVar).a() : this.a1;
    }

    public final void k1(boolean z, boolean z2) {
        x12 x12Var;
        this.u0.a(z, z2);
        d52 d52Var = this.i2;
        if (z != d52Var.f) {
            d52Var.f = z;
            AnimatorSet animatorSet = this.p2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.p2 = null;
            }
            d12 d12Var = this.B2;
            if (!z && this.b2 && this.M1.getTag() == null) {
                d12Var.setVisibility(0);
            }
            e eVar = this.k1;
            if (eVar != null) {
                if (z) {
                    gl.m3(this, yn2.h(etb.v0(this.h3 ? etb.kh : etb.h5, this.a)) > 0.699999988079071d);
                } else {
                    gl.m3(this, eVar.isLightStatusBar());
                }
            }
            if (!z2) {
                if (z && this.b2 && ((x12Var = this.H1) == null || x12Var.X())) {
                    d12Var.setVisibility(4);
                }
                d52Var.b(z ? 1.0f : 0.0f);
                return;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.p2 = animatorSet2;
            animatorSet2.setDuration((long) (Math.abs((z ? 1.0f : 0.0f) - d52Var.d) * 180.0f));
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(d52Var, d52.i, z ? 1.0f : 0.0f));
            this.p2.playTogether(arrayList);
            this.p2.addListener(new y7((byte) 15, (Object) this, z));
            this.p2.setInterpolator(q53.g);
            this.p2.setDuration(220L);
            this.p2.start();
        }
    }

    public final int l0() {
        c12 c12Var;
        int N0 = N0() + gl.M(7.0f);
        return (!this.h1 || (c12Var = this.X1) == null || c12Var.getVisibility() != 0 || c12Var.getAlpha() <= 0.0f) ? N0 : gl.V1(c12Var.getAlpha(), N0, c12Var.getMeasuredHeight() + gl.M(11.0f) + gl.M(1.0f) + m0());
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.P1;
        g12 g12Var = this.N1;
        g12Var.getLocationOnScreen(iArr);
        if (this.G4 != null) {
            x12 x12Var = this.H1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if ((x12Var == chatAttachAlertPhotoLayout || x12Var == this.w1) && this.h1) {
                c12 c12Var = this.X1;
                alpha = (c12Var.getAlpha() * c12Var.getMeasuredHeight()) + (c12Var.getY() - this.G4.getTop());
            } else {
                alpha = (-g12Var.getHeight()) - this.o3.a;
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
        return (gl.M(6.0f) + (gl.M(23.0f) + ((N0() / 2) - gl.M(1.0f)))) - gl.M(11.0f);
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
            l12 l12Var = this.R1;
            if (selectedItemsCount == 0) {
                l12Var.g(0, i != 0);
                c1(false, i != 0);
            } else {
                if (c1(true, i != 0) || i == 0) {
                    l12Var.g(selectedItemsCount, i != 0);
                    l12Var.a();
                } else {
                    l12Var.g(selectedItemsCount, true);
                    l12Var.a();
                }
            }
            this.H1.P(selectedItemsCount);
            P(i != 0);
            if (this.H1 == this.p1 && ((this.k1 instanceof ov1) || this.Z1 != 0 || this.c2)) {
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
            z77 z77Var = this.L2;
            long M1 = (z77Var == null || z77Var.o5()) ? fg7.s1(this.N2).M1(k0()) : 0L;
            x12 x12Var = this.H1;
            l12Var.i(f0() + (x12Var != null ? x12Var.getSelectedItemsCount() : 0), M1, true);
            g12 g12Var = this.N1;
            if (g12Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) g12Var.getLayoutParams();
                int max = Math.max(gl.M(48.0f), l12Var.l());
                if (marginLayoutParams.rightMargin != max) {
                    marginLayoutParams.rightMargin = max;
                    g12Var.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public final uqa n0() {
        if (this.d == null) {
            return null;
        }
        if (this.k2 == null) {
            uqa uqaVar = new uqa(getContext());
            this.k2 = uqaVar;
            this.d.addView(uqaVar, vxe.c(-1.0f, -1));
        }
        return this.k2;
    }

    public final void n1(float f) {
        int i = 0;
        while (i < 2) {
            tv3 tv3Var = i == 0 ? this.N1 : this.Y1;
            w34 emojiView = tv3Var != null ? tv3Var.getEmojiView() : null;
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

    public final int o0(x12 x12Var) {
        int q0 = (q0() + x12Var.getButtonsHideOffset()) - gl.M(13.0f);
        return x12Var == this.p1 ? Math.min(q0, l0()) : q0;
    }

    public final void o1() {
        p15 p15Var = this.d1;
        if (p15Var != null) {
            p15Var.updateColors();
            p15Var.invalidateSelf();
        }
        p15 p15Var2 = this.c1;
        if (p15Var2 != null) {
            p15Var2.updateColors();
            p15Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g1;
            if (i >= arrayList.size()) {
                return;
            }
            ((p15) arrayList.get(i)).updateColors();
            ((p15) arrayList.get(i)).invalidateSelf();
            i++;
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        lqa lqaVar;
        if (this.T0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
                return;
            }
            return;
        }
        if (this.j2 && (lqaVar = this.h2) != null && lqaVar.S()) {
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

    @Override // jy, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.k1;
        if (eVar != null) {
            gl.m3(this, eVar.isLightStatusBar());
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
        atb atbVar = this.a;
        if (z) {
            return etb.v0(etb.kh, atbVar);
        }
        boolean b = atbVar != null ? atbVar.b() : etb.I.o();
        Iterator it = this.y0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            ca6 ca6Var = (ca6) it.next();
            long longValue = ((Long) ca6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += ca6Var.c();
            }
        }
        return yn2.f(bze.a(f, 0.0f, 1.0f), etb.v0(etb.h5, atbVar), etb.v0(b ? etb.a7 : etb.i5, atbVar));
    }

    public final void p1(x12 x12Var) {
        lqa lqaVar;
        boolean z = x12Var == null || x12Var.a0();
        d52 d52Var = this.i2;
        if (d52Var != null && d52Var.h != z) {
            d52Var.h = z;
            d52Var.a();
        }
        if (this.j2 != z) {
            this.j2 = z;
            if (!z && (lqaVar = this.h2) != null) {
                lqaVar.w(false);
            }
            this.g2.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b4  */
    @Override // jy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        float c;
        s12 s12Var;
        float a;
        int i;
        int i2;
        if (this.d == null || g0() == null || this.H1 == null) {
            return;
        }
        ay ayVar = this.H;
        z94 z94Var = ayVar.a;
        hic hicVar = ayVar.d;
        float f = (z94Var.h && ayVar.s != 1 && this.T.g == 0) ? hicVar.d.a : ayVar.w;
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
            c = hicVar.d.a;
        } else {
            if (ayVar.E != null && ayVar.H > 0) {
                float f3 = this.T.g;
                float f4 = ayVar.G;
                if (f3 < f4) {
                    c = Math.max(f4, Math.min(ayVar.w, hicVar.d.a));
                }
            }
            c = ayVar.c();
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
        f22 f22Var = this.o3;
        boolean z2 = f22Var.e == 0 && max3 > 0;
        f22Var.e = max3;
        x12 x12Var = this.H1;
        RecyclerView keyboardList = (max3 <= 0 || !J(x12Var)) ? null : x12Var.getKeyboardList();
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
        if (z2 && this.E3 == null && !this.S0 && this.I1 == null && this.z2 == null && J(x12Var)) {
            int currentItemTop = x12Var.getCurrentItemTop();
            int o0 = o0(x12Var);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                RecyclerView keyboardList2 = x12Var.getKeyboardList();
                keyboardList2.G0();
                this.E3 = keyboardList2;
                this.F3 = currentItemTop;
                this.G3 = o0;
                this.H3 = Math.max(1, max3 - max2);
                this.I3 = max2;
                this.D3 = false;
                t1();
                if (!k() && !ayVar.a.h && Math.abs(this.a0 - r0()) < 1.0f) {
                    int i4 = this.G3;
                    if (currentItemTop <= i4) {
                        this.E3 = null;
                    } else {
                        this.D3 = true;
                        keyboardList2.B0(currentItemTop - i4, or7.Y3, q53.h);
                    }
                    if (this.u3 != null) {
                        if (!this.y3 || (i = this.w3) <= (i2 = this.x3)) {
                            int i5 = this.w3;
                            a = i5 > 0 ? bze.a(max2 / i5, 0.0f, 1.0f) : x0() ? 1.0f : 0.0f;
                        } else {
                            a = bze.a((max2 - i2) / (i - i2), 0.0f, 1.0f);
                        }
                        x12 x12Var2 = this.u3;
                        int i6 = this.b0;
                        if (i6 < 0) {
                            i6 = this.T.g;
                        }
                        x12Var2.G(a, Math.max(0, i6 - this.T.e) - f22Var.a);
                    }
                    int r0 = r0();
                    t0(r0);
                    if (this.v3 && (s12Var = this.d) != null && !s12Var.isLayoutRequested()) {
                        this.d.requestLayout();
                    }
                    if (!k() || Math.abs(c - r0) >= 1.0f) {
                    }
                    t0(r0);
                    if (ayVar.w == 0) {
                        boolean z3 = this.r3;
                        tv3 tv3Var = this.Y1;
                        tv3 tv3Var2 = this.N1;
                        if (z3) {
                            if (tv3Var2 != null) {
                                tv3Var2.e();
                            }
                            if (tv3Var != null) {
                                tv3Var.e();
                            }
                        }
                        int i7 = 0;
                        while (i7 < 2) {
                            tv3 tv3Var3 = i7 == 0 ? tv3Var2 : tv3Var;
                            if (tv3Var3 != null && tv3Var3.getEmojiView() != null && tv3Var3.getEmojiView().getVisibility() != 8 && !tv3Var3.e && !tv3Var3.N) {
                                tv3Var3.k();
                                tv3Var3.getEmojiView().setTranslationY(0.0f);
                            }
                            i7++;
                        }
                    }
                    g1(r0);
                    if (this.G) {
                        int i8 = f22Var.d;
                        int i9 = this.T.g;
                        if (i8 != i9) {
                            f22Var.d = i9;
                            this.d.requestLayout();
                            if ((this.H1 instanceof e32) && !this.H2) {
                                int i10 = 0;
                                while (true) {
                                    LongSparseArray longSparseArray = this.G1;
                                    if (i10 >= longSparseArray.size()) {
                                        break;
                                    }
                                    ((e32) longSparseArray.valueAt(i10)).setMeasureOffsetY(gl.M(84.0f));
                                    i10++;
                                }
                            }
                            x12 x12Var3 = this.H1;
                            if (x12Var3 != null) {
                                View findFocus = x12Var3.findFocus();
                                if (findFocus instanceof EditText) {
                                    findFocus.requestRectangleOnScreen(new Rect(0, 0, findFocus.getWidth(), findFocus.getHeight()), false);
                                }
                            }
                        }
                    }
                    x12 x12Var4 = this.u3;
                    if (x12Var4 != null) {
                        this.u3 = null;
                        x12Var4.H();
                        this.d.requestLayout();
                        return;
                    }
                    return;
                }
            }
        }
        RecyclerView recyclerView2 = this.E3;
        if (recyclerView2 != null && !this.D3) {
            if (x12Var != null && x12Var.getKeyboardList() == recyclerView2 && this.I1 == null && recyclerView2.H) {
                int currentItemTop2 = x12Var.getCurrentItemTop();
                if (currentItemTop2 != Integer.MAX_VALUE) {
                    if (max3 == 0) {
                        int i11 = this.G3;
                        if (currentItemTop2 <= i11) {
                            this.E3 = null;
                        } else {
                            this.D3 = true;
                            recyclerView2.B0(currentItemTop2 - i11, or7.Y3, q53.h);
                        }
                    } else {
                        float a2 = bze.a((max2 - this.I3) / this.H3, 0.0f, 1.0f);
                        int round = Math.round(gl.V1(a2, this.F3, this.G3));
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
        c12 c12Var = this.X1;
        return r0 + (c12Var != null ? (int) (c12Var.getAlpha() * c12Var.getMeasuredHeight()) : 0);
    }

    public final void q1(x12 x12Var, int i) {
        int currentItemTop;
        x12 x12Var2;
        if (x12Var == null || (currentItemTop = x12Var.getCurrentItemTop()) == Integer.MAX_VALUE) {
            return;
        }
        boolean z = false;
        if (x12Var == this.H1) {
            this.Y3 = currentItemTop;
            RecyclerView recyclerView = this.E3;
            if (recyclerView != null && (currentItemTop <= this.G3 || (this.D3 && recyclerView.getScrollState() == 0))) {
                this.E3 = null;
                this.D3 = false;
            }
            t1();
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) x12Var.getLayoutParams();
        int A = m00.A(11.0f, layoutParams == null ? 0 : layoutParams.topMargin, currentItemTop);
        x12 x12Var3 = this.H1;
        char c = x12Var3 == x12Var ? (char) 0 : (char) 1;
        if ((x12Var3 instanceof c72) || (this.I1 instanceof c72)) {
            Object obj = this.z2;
            if ((obj instanceof uua) && ((uua) obj).f) {
                z = true;
            }
        }
        int[] iArr = this.f3.b;
        if (iArr[c] != A || z) {
            iArr[c] = A;
            this.d.invalidate();
        }
        if (i == 0 || x12Var != (x12Var2 = this.H1)) {
            return;
        }
        RecyclerView keyboardList = x12Var2 != null ? x12Var2.getKeyboardList() : null;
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
        zk7 zk7Var;
        if (this.p1 == null || (zk7Var = this.r2) == null) {
            return;
        }
        boolean z2 = !ChatAttachAlertPhotoLayout.h0();
        zk7Var.e = z2;
        if (!z) {
            zk7Var.f.a(z2);
        }
        zk7Var.invalidateSelf();
        F(true);
    }

    public final float s0(ky kyVar) {
        float N0 = N0() - ((r0 - gl.M(46.0f)) / 2.0f);
        return Math.max(N0, (kyVar.u - this.X1.getTop()) + gl.S1(gl.V1(this.g4, gl.M(13.0f), m0()) + gl.M(9.0f), N0 - gl.M(1.0f), this.g4));
    }

    public final void s1(boolean z) {
        x12 x12Var = this.p1;
        if (!z) {
            d1(x12Var);
            return;
        }
        if (this.N0) {
            if (this.w1 == null) {
                Context context = getContext();
                atb atbVar = this.z0;
                if (atbVar == null) {
                    atbVar = this.a;
                }
                c72 c72Var = new c72(this, atbVar, context);
                c72Var.P = 0.0f;
                c72Var.Q = 0.0f;
                c72Var.R = 0.0f;
                c72Var.S = 0.0f;
                c72Var.T = 0.0f;
                c72Var.U = 0.0f;
                c72Var.V = null;
                c72Var.W = false;
                c72Var.b0 = 0.0f;
                c72Var.f0 = false;
                c72Var.h0 = TLObject.FLAG_31;
                c72Var.i0 = false;
                j22 j22Var = c72Var.d;
                c72Var.j0 = !j22Var.o();
                c72Var.J = atbVar;
                c72Var.n = true;
                c72Var.setWillNotDraw(false);
                TextView textView = new TextView(context);
                c72Var.O = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = etb.j5;
                atb atbVar2 = c72Var.c;
                cub.X(textView, i, atbVar2);
                textView.setText(ue6.M0(2131753943, null));
                textView.setTypeface(gl.o());
                textView.setCompoundDrawablePadding(gl.M(4.0f));
                textView.setPadding(0, 0, gl.M(10.0f), 0);
                textView.setAlpha(0.0f);
                eu euVar = new eu(c72Var, context, atbVar2, (byte) 10);
                c72Var.K = euVar;
                euVar.setAdapter(new ir(c72Var, (byte) 3));
                a86 a86Var = new a86(1, false);
                c72Var.L = a86Var;
                euVar.setLayoutManager(a86Var);
                euVar.setClipChildren(false);
                euVar.setClipToPadding(false);
                euVar.setOverScrollMode(2);
                euVar.setVerticalScrollBarEnabled(false);
                b72 b72Var = new b72(c72Var, context);
                c72Var.M = b72Var;
                b72Var.setClipToPadding(true);
                b72Var.setClipChildren(true);
                c72Var.addView(euVar, vxe.c(-1.0f, -1));
                c72Var.setBlur3Capture(euVar);
                c72Var.e0 = j22Var.p1;
                b72Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = c72Var.e0;
                b72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                b72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                b72Var.c();
                UndoView undoView = new UndoView(context, null, false, j22Var.z0);
                c72Var.N = undoView;
                undoView.setEnterOffsetMargin(gl.M(32.0f));
                c72Var.addView(undoView, vxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                c72Var.c0 = context.getResources().getDrawable(R.drawable.play_mini_video);
                this.w1 = c72Var;
                c72Var.bringToFront();
            }
            x12 x12Var2 = this.H1;
            c72 c72Var2 = this.w1;
            if (x12Var2 != c72Var2) {
                x12Var = c72Var2;
            }
            d1(x12Var);
        }
    }

    @Override // jy, android.app.Dialog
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

    public final void t0(int i) {
        f22 f22Var = this.o3;
        if (i > f22Var.c) {
            f22Var.c = i;
            s12 s12Var = this.d;
            if (s12Var != null) {
                s12Var.requestLayout();
            }
        }
    }

    public final void t1() {
        boolean z;
        x12 x12Var = this.H1;
        if (x12Var == null || this.i2 == null || this.Y3 == Integer.MAX_VALUE || this.f3.m) {
            return;
        }
        x12 x12Var2 = this.I1;
        if (x12Var2 == null || !((x12Var instanceof c72) || (x12Var2 instanceof c72))) {
            this.Z3 = q0();
            if (this.E3 == null) {
                if (nm9.f(13.0f, q0(), this.Y3) > this.H1.getButtonsHideOffset()) {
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
        tv3 j0;
        this.L3 = true;
        K();
        s12 s12Var = this.d;
        View findFocus = s12Var != null ? s12Var.findFocus() : null;
        if (findFocus != null && this.G) {
            j(findFocus);
        }
        x12 x12Var = this.H1;
        if ((x12Var == null || !x12Var.m()) && (j0 = j0()) != null && j0.e) {
            j0.m(true);
        }
    }

    public final void u1() {
        c12 c12Var = this.X1;
        if (c12Var == null) {
            return;
        }
        c12Var.setTranslationY(s0(this.f3));
        if (this.h1) {
            l1();
        }
        R();
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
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
            l12 l12Var = this.R1;
            if (l12Var != null) {
                l12Var.setEphemeralFactor(f);
                l12Var.setSameWidthFactor(f);
                return;
            }
            return;
        }
        if (i == 6) {
            this.g4 = f;
            d52 d52Var = this.i2;
            if (d52Var != null && d52Var.e != f) {
                d52Var.e = f;
                d52Var.a();
            }
            s12 s12Var = this.d;
            if (s12Var != null) {
                s12Var.invalidate();
            }
        }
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
        j22 j22Var;
        j44 j44Var;
        p62 p62Var;
        hv4 hv4Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        x12 x12Var;
        x12 x12Var2;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2;
        boolean isShowing = isShowing();
        d52 d52Var = this.i2;
        d12 d12Var = this.B2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = this.p1;
        if (!isShowing) {
            Object obj = this.z2;
            if (obj != null) {
                this.z2 = null;
                if (obj instanceof Animator) {
                    ((Animator) obj).cancel();
                } else if (obj instanceof uua) {
                    ((uua) obj).d();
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
                uua uuaVar = this.R3;
                if (uuaVar != null) {
                    this.R3 = null;
                    uuaVar.d();
                }
                AnimatorSet animatorSet2 = this.S3;
                if (animatorSet2 != null) {
                    this.S3 = null;
                    animatorSet2.cancel();
                }
                x12 x12Var3 = this.I1;
                if (x12Var3 != null) {
                    this.I1 = null;
                    x12 x12Var4 = this.H1;
                    if (x12Var3 == chatAttachAlertPhotoLayout3) {
                        if (x12Var4 != null && x12Var4 != chatAttachAlertPhotoLayout3) {
                            Z(x12Var4);
                        }
                        this.H1 = chatAttachAlertPhotoLayout3;
                        this.s4 = true;
                    } else if (x12Var3 != x12Var4) {
                        Z(x12Var3);
                        if (this.H1 == chatAttachAlertPhotoLayout3) {
                            this.s4 = true;
                        }
                    }
                }
                x12 x12Var5 = this.H1;
                c72 c72Var = this.w1;
                if (x12Var5 == c72Var && c72Var != null) {
                    Z(c72Var);
                    this.H1 = chatAttachAlertPhotoLayout3;
                    this.s4 = true;
                }
                this.i1 = 0.0f;
                x12[] x12VarArr = {chatAttachAlertPhotoLayout3, this.w1};
                for (int i = 0; i < 2; i++) {
                    x12 x12Var6 = x12VarArr[i];
                    if (x12Var6 != null) {
                        x12Var6.setTranslationX(0.0f);
                        x12Var6.setTranslationY(0.0f);
                        x12Var6.setAlpha(1.0f);
                    }
                }
                S();
                lqa lqaVar = this.h2;
                if (lqaVar != null) {
                    lqaVar.w(false);
                }
                if (d52Var != null) {
                    d52Var.f = false;
                    d52Var.b(0.0f);
                    if (d52Var.e != 0.0f) {
                        d52Var.e = 0.0f;
                        d52Var.a();
                    }
                }
                this.u0.a(false, false);
                this.g4 = 0.0f;
                x12 x12Var7 = this.j4;
                this.j4 = null;
                if (x12Var7 != null) {
                    x12Var7.A(false);
                }
                this.k4 = null;
                this.l4 = null;
                this.m4 = (byte) 0;
                this.n4 = 0;
                if (this.b2 && d12Var != null) {
                    d12Var.setVisibility(0);
                }
                this.S0 = false;
                this.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                this.Z3 = TLObject.FLAG_31;
                ky kyVar = this.f3;
                kyVar.m = false;
                kyVar.r = false;
                kyVar.n = 0.0f;
                kyVar.o = 0.0f;
                kyVar.s = 0.0f;
                kyVar.t = 0.0f;
                int[] iArr = kyVar.b;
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
        d12Var.setAlpha(1.0f);
        d12Var.setTranslationY(0.0f);
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.G1;
            if (i2 >= longSparseArray.size()) {
                break;
            }
            ((e32) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
            i2++;
        }
        byte b = this.Z1;
        e eVar = this.k1;
        if (b != 2) {
            if (eVar instanceof ov1) {
                ov1 ov1Var = (ov1) eVar;
                chat = ov1Var.e;
                user = ov1Var.i();
            } else {
                long j = this.a1;
                int i3 = this.N2;
                if (j >= 0) {
                    user = fg7.s1(i3).X1(Long.valueOf(this.a1));
                    chat = null;
                } else if (j < 0) {
                    chat = fg7.s1(i3).M0(Long.valueOf(-this.a1));
                    user = null;
                }
            }
            z = eVar instanceof ov1;
            if ((z && this.Z1 != 2) || chat != null || user != null) {
                if (chat != null) {
                    this.P2 = ae2.p(chat);
                    this.Q2 = ae2.u(chat);
                    this.R2 = ae2.o(chat);
                    this.S2 = ae2.r(chat);
                    this.T2 = !ae2.V(chat) && ae2.r(chat);
                    this.U2 = ae2.q(chat);
                    this.O2 = ae2.l(chat);
                } else {
                    this.S2 = rgc.v(user) || rgc.D(user);
                    this.T2 = !z || ((ov1) eVar).h == null;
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
            g12 g12Var = this.N1;
            if (z || this.Z1 == 2) {
                g12Var.setVisibility(this.X0 ? 0 : 4);
            }
            boolean z3 = this.Q2;
            boolean z4 = this.P2;
            boolean z5 = this.O2;
            j22Var = chatAttachAlertPhotoLayout3.d;
            j44Var = chatAttachAlertPhotoLayout3.T;
            boolean z6 = !z3 || z4;
            chatAttachAlertPhotoLayout3.H0 = z6;
            chatAttachAlertPhotoLayout3.I0 = z3;
            chatAttachAlertPhotoLayout3.J0 = z4;
            chatAttachAlertPhotoLayout3.L0 = z5;
            p62Var = chatAttachAlertPhotoLayout3.e0;
            if (p62Var != null) {
                p62Var.setAlpha(z6 ? 1.0f : 0.2f);
                chatAttachAlertPhotoLayout3.e0.setEnabled(chatAttachAlertPhotoLayout3.H0);
            }
            chatAttachAlertPhotoLayout3.i1 = nw4.a().d;
            chatAttachAlertPhotoLayout3.j1 = null;
            gl.r(chatAttachAlertPhotoLayout3.k1);
            if (!((j22Var.k1 instanceof ov1) && j22Var.h0() == null) && j22Var.Z1 == 0) {
                jw4 jw4Var = chatAttachAlertPhotoLayout3.i1;
                chatAttachAlertPhotoLayout3.g1 = jw4Var != null ? jw4Var.e : null;
                if (chatAttachAlertPhotoLayout3.H0) {
                    j44Var.setText(ue6.M0(2131747901, null));
                    j44Var.a(0, 0, 0);
                } else {
                    TLRPC.Chat h0 = j22Var.h0();
                    j44Var.a(R.raw.media_forbidden, or7.f2, or7.f2);
                    if (ae2.P(7, h0)) {
                        j44Var.setText(ue6.M0(2131749306, null));
                    } else if (gl.C1(h0.banned_rights)) {
                        j44Var.setText(ue6.a0("AttachMediaRestrictedForever", null, 2131753940, new Object[0]));
                    } else {
                        j44Var.setText(ue6.a0("AttachMediaRestricted", null, 2131753941, ue6.v(h0.banned_rights.until_date)));
                    }
                }
            } else {
                jw4 jw4Var2 = chatAttachAlertPhotoLayout3.i1;
                chatAttachAlertPhotoLayout3.g1 = jw4Var2 == null ? null : chatAttachAlertPhotoLayout3.J0() ? jw4Var2.e : jw4Var2.f;
            }
            chatAttachAlertPhotoLayout3.b1 = chatAttachAlertPhotoLayout3.w0();
            chatAttachAlertPhotoLayout3.o0();
            if (!PhotoViewer.r0().V0()) {
                ((SparseArray) ChatAttachAlertPhotoLayout.O1.b).clear();
            }
            chatAttachAlertPhotoLayout3.R0(false);
            chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.O.setText(ue6.M0(2131752195, null));
            chatAttachAlertPhotoLayout3.d.F(true);
            hv4Var = chatAttachAlertPhotoLayout3.g1;
            chatAttachAlertPhotoLayout3.f1 = hv4Var;
            if (hv4Var == null || chatAttachAlertPhotoLayout3.i1 != null) {
                chatAttachAlertPhotoLayout3.m1 = false;
                if (j44Var != null) {
                    j44Var.c();
                }
            }
            chatAttachAlertPhotoLayout3.N0();
            g12Var.m(true);
            this.Y1.m(true);
            this.A2 = false;
            u(false, false);
            if (!this.P0 || this.Q0) {
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                if (this.u1 == null) {
                    p52 p52Var = new p52(this, getContext(), this.a, (this.I0 || this.Q0 || this.V2) ? false : true);
                    this.u1 = p52Var;
                    this.F1[5] = p52Var;
                    n52 n52Var = this.v4;
                    if (n52Var != null) {
                        p52Var.setDelegate(n52Var);
                    } else {
                        p52Var.setDelegate(new l02(this, (byte) 12));
                    }
                }
                this.f2 = 5L;
                x12Var = this.u1;
            } else if (this.O0) {
                L0(false);
                x12Var = this.v1;
                this.f2 = 4L;
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            } else {
                z77 z77Var = this.L2;
                if (z77Var != null) {
                    int i4 = this.K2;
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    if (i4 == -1) {
                        this.b2 = true;
                        if (z77Var.I3()) {
                            J0(false);
                            x12Var = this.r1;
                            this.f2 = 3L;
                        } else if (this.L2.U2()) {
                            L0(false);
                            x12Var = this.v1;
                            this.f2 = 4L;
                        } else {
                            this.f2 = 1L;
                        }
                    } else {
                        if (i4 == 2) {
                            J0(false);
                            x12Var = this.r1;
                            this.f2 = 3L;
                        } else if (i4 == 1) {
                            L0(false);
                            x12Var = this.v1;
                            this.f2 = 4L;
                        } else {
                            this.f2 = 1L;
                            x12Var = chatAttachAlertPhotoLayout;
                        }
                        this.b2 = false;
                    }
                } else {
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    this.b2 = this.Z1 == 0 && !this.c2;
                    this.f2 = 1L;
                }
                x12Var = chatAttachAlertPhotoLayout;
            }
            d12Var.setVisibility(this.b2 ? 0 : 8);
            if (this.H1 == x12Var || this.s4) {
                S();
                x12Var2 = this.H1;
                if (x12Var2 != x12Var) {
                    this.d.removeView(x12Var2);
                    this.H1.C();
                    this.H1.setVisibility(8);
                    this.H1.B();
                }
                this.s4 = false;
                this.H1 = x12Var;
                this.J = true;
                if (x12Var.getParent() == null) {
                    O0(this.H1);
                    this.d.addView(this.H1, 0, vxe.c(-1.0f, -1));
                }
                x12Var.setAlpha(1.0f);
                x12Var.setVisibility(0);
                x12Var.T(null);
                x12Var.U();
                p1(x12Var);
                z2 = x12Var.q() != 0;
                if (d52Var.g != z2) {
                    d52Var.g = z2;
                    d52Var.a();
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
        z = eVar instanceof ov1;
        if (z) {
            if (chat != null) {
            }
            if (this.H0) {
            }
            if (this.V2) {
            }
            g12 g12Var2 = this.N1;
            if (z) {
            }
            g12Var2.setVisibility(this.X0 ? 0 : 4);
            boolean z32 = this.Q2;
            boolean z42 = this.P2;
            boolean z52 = this.O2;
            j22Var = chatAttachAlertPhotoLayout3.d;
            j44Var = chatAttachAlertPhotoLayout3.T;
            if (z32) {
            }
            chatAttachAlertPhotoLayout3.H0 = z6;
            chatAttachAlertPhotoLayout3.I0 = z32;
            chatAttachAlertPhotoLayout3.J0 = z42;
            chatAttachAlertPhotoLayout3.L0 = z52;
            p62Var = chatAttachAlertPhotoLayout3.e0;
            if (p62Var != null) {
            }
            chatAttachAlertPhotoLayout3.i1 = nw4.a().d;
            chatAttachAlertPhotoLayout3.j1 = null;
            gl.r(chatAttachAlertPhotoLayout3.k1);
            if (j22Var.k1 instanceof ov1) {
            }
            jw4 jw4Var3 = chatAttachAlertPhotoLayout3.i1;
            chatAttachAlertPhotoLayout3.g1 = jw4Var3 != null ? jw4Var3.e : null;
            if (chatAttachAlertPhotoLayout3.H0) {
            }
            chatAttachAlertPhotoLayout3.b1 = chatAttachAlertPhotoLayout3.w0();
            chatAttachAlertPhotoLayout3.o0();
            if (!PhotoViewer.r0().V0()) {
            }
            chatAttachAlertPhotoLayout3.R0(false);
            chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.O.setText(ue6.M0(2131752195, null));
            chatAttachAlertPhotoLayout3.d.F(true);
            hv4Var = chatAttachAlertPhotoLayout3.g1;
            chatAttachAlertPhotoLayout3.f1 = hv4Var;
            if (hv4Var == null) {
            }
            chatAttachAlertPhotoLayout3.m1 = false;
            if (j44Var != null) {
            }
            chatAttachAlertPhotoLayout3.N0();
            g12Var2.m(true);
            this.Y1.m(true);
            this.A2 = false;
            u(false, false);
            if (this.P0) {
            }
            chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            if (this.u1 == null) {
            }
            this.f2 = 5L;
            x12Var = this.u1;
            d12Var.setVisibility(this.b2 ? 0 : 8);
            if (this.H1 == x12Var) {
            }
            S();
            x12Var2 = this.H1;
            if (x12Var2 != x12Var) {
            }
            this.s4 = false;
            this.H1 = x12Var;
            this.J = true;
            if (x12Var.getParent() == null) {
            }
            x12Var.setAlpha(1.0f);
            x12Var.setVisibility(0);
            x12Var.T(null);
            x12Var.U();
            p1(x12Var);
            if (x12Var.q() != 0) {
            }
            if (d52Var.g != z2) {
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
        g12 g12Var22 = this.N1;
        if (z) {
        }
        g12Var22.setVisibility(this.X0 ? 0 : 4);
        boolean z322 = this.Q2;
        boolean z422 = this.P2;
        boolean z522 = this.O2;
        j22Var = chatAttachAlertPhotoLayout3.d;
        j44Var = chatAttachAlertPhotoLayout3.T;
        if (z322) {
        }
        chatAttachAlertPhotoLayout3.H0 = z6;
        chatAttachAlertPhotoLayout3.I0 = z322;
        chatAttachAlertPhotoLayout3.J0 = z422;
        chatAttachAlertPhotoLayout3.L0 = z522;
        p62Var = chatAttachAlertPhotoLayout3.e0;
        if (p62Var != null) {
        }
        chatAttachAlertPhotoLayout3.i1 = nw4.a().d;
        chatAttachAlertPhotoLayout3.j1 = null;
        gl.r(chatAttachAlertPhotoLayout3.k1);
        if (j22Var.k1 instanceof ov1) {
        }
        jw4 jw4Var32 = chatAttachAlertPhotoLayout3.i1;
        chatAttachAlertPhotoLayout3.g1 = jw4Var32 != null ? jw4Var32.e : null;
        if (chatAttachAlertPhotoLayout3.H0) {
        }
        chatAttachAlertPhotoLayout3.b1 = chatAttachAlertPhotoLayout3.w0();
        chatAttachAlertPhotoLayout3.o0();
        if (!PhotoViewer.r0().V0()) {
        }
        chatAttachAlertPhotoLayout3.R0(false);
        chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.O.setText(ue6.M0(2131752195, null));
        chatAttachAlertPhotoLayout3.d.F(true);
        hv4Var = chatAttachAlertPhotoLayout3.g1;
        chatAttachAlertPhotoLayout3.f1 = hv4Var;
        if (hv4Var == null) {
        }
        chatAttachAlertPhotoLayout3.m1 = false;
        if (j44Var != null) {
        }
        chatAttachAlertPhotoLayout3.N0();
        g12Var22.m(true);
        this.Y1.m(true);
        this.A2 = false;
        u(false, false);
        if (this.P0) {
        }
        chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
        if (this.u1 == null) {
        }
        this.f2 = 5L;
        x12Var = this.u1;
        d12Var.setVisibility(this.b2 ? 0 : 8);
        if (this.H1 == x12Var) {
        }
        S();
        x12Var2 = this.H1;
        if (x12Var2 != x12Var) {
        }
        this.s4 = false;
        this.H1 = x12Var;
        this.J = true;
        if (x12Var.getParent() == null) {
        }
        x12Var.setAlpha(1.0f);
        x12Var.setVisibility(0);
        x12Var.T(null);
        x12Var.U();
        p1(x12Var);
        if (x12Var.q() != 0) {
        }
        if (d52Var.g != z2) {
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
        lqa lqaVar = this.h2;
        if (lqaVar == null) {
            return;
        }
        boolean z = this.h3;
        int i = z ? etb.Yg : etb.j5;
        atb atbVar = this.a;
        int v0 = etb.v0(i, atbVar);
        lqaVar.setTitleColor(v0);
        lqaVar.d0(v0, false);
        lqaVar.c0(etb.v0(z ? etb.Zg : etb.I5, atbVar), false);
        lqaVar.updateColors();
    }

    public final boolean w0() {
        if (!this.h1) {
            return false;
        }
        x12 x12Var = this.H1;
        return x12Var == this.p1 || x12Var == this.w1;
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
        return i > gl.M(20.0f);
    }

    public final boolean y0(View view) {
        x12 x12Var = this.H1;
        return r0() > this.T.e && this.I1 == null && J(x12Var) && x12Var.getKeyboardList() == view;
    }

    public j22(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
