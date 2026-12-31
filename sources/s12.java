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
import android.util.SparseIntArray;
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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class s12 extends tz implements ss7, ny0, ka4 {
    public final zn0 A0;
    public q22 A1;
    public boolean A2;
    public int A3;
    public boolean A4;
    public final lf9 B0;
    public n72 B1;
    public final c12 B2;
    public boolean B3;
    public File B4;
    public uu1 C0;
    public z32 C1;
    public Object C2;
    public float C3;
    public double[] C4;
    public final xo D0;
    public z32 D1;
    public boolean D2;
    public ValueAnimator D3;
    public boolean D4;
    public final xo E0;
    public b82 E1;
    public final p02 E2;
    public int E3;
    public boolean E4;
    public final ImageView F0;
    public j42 F1;
    public final q02 F2;
    public int F3;
    public o1 F4;
    public final sd G0;
    public boolean G1;
    public final l86 G2;
    public boolean G3;
    public boolean G4;
    public final ImageView H0;
    public float H1;
    public final l12 H2;
    public RecyclerView H3;
    public bf H4;
    public final sd I0;
    public final g12[] I1;
    public boolean I2;
    public int I3;
    public boolean I4;
    public boolean J0;
    public final LongSparseArray J1;
    public final RadialProgressView J2;
    public int J3;
    public mc1 J4;
    public boolean K0;
    public g12 K1;
    public boolean K2;
    public int K3;
    public final y25 K4;
    public boolean L0;
    public g12 L1;
    public final xo L2;
    public int L3;
    public final b45 L4;
    public int M0;
    public final cn0 M1;
    public float M2;
    public RecyclerView M3;
    public final g45 M4;
    public d N0;
    public final cn0 N1;
    public int N2;
    public final x N3;
    public final en0 N4;
    public int O0;
    public final r02 O1;
    public z77 O2;
    public boolean O3;
    public final xc0 O4;
    public int P0;
    public final p02 P1;
    public boolean P2;
    public final int[] P3;
    public int P4;
    public boolean Q0;
    public final s02 Q1;
    public final int Q2;
    public final int[] Q3;
    public boolean R0;
    public final ImageView R1;
    public boolean R2;
    public final ml1 R3;
    public boolean S0;
    public final int[] S1;
    public boolean S2;
    public View S3;
    public boolean T0;
    public final p02 T1;
    public boolean T2;
    public final a12 T3;
    public fr5 U0;
    public final w02 U1;
    public boolean U2;
    public ata U3;
    public boolean V0;
    public final TextPaint V1;
    public boolean V2;
    public AnimatorSet V3;
    public final g58 W0;
    public final RectF W1;
    public boolean W2;
    public qo1 W3;
    public c82 X0;
    public final Paint X1;
    public boolean X2;
    public ValueAnimator X3;
    public hr5 Y0;
    public AnimatorSet Y1;
    public boolean Y2;
    public int Y3;
    public boolean Z0;
    public long Z1;
    public int Z2;
    public int Z3;
    public boolean a1;
    public final o02 a2;
    public boolean a3;
    public boolean a4;
    public o32 b1;
    public final u02 b2;
    public boolean b3;
    public int b4;
    public z12 c1;
    public byte c2;
    public float c3;
    public int c4;
    public long d1;
    public qh0 d2;
    public float d3;
    public final gc d4;
    public boolean e1;
    public boolean e2;
    public ValueAnimator e3;
    public final hz e4;
    public final p35 f1;
    public boolean f2;
    public int f3;
    public boolean f4;
    public final p35 g1;
    public boolean g2;
    public m12 g3;
    public final Paint g4;
    public final n02 h1;
    public final float h2;
    public w62 h3;
    public final ArrayList h4;
    public final Rect i1;
    public long i2;
    public final uz i3;
    public int i4;
    public final ArrayList j1;
    public final a j2;
    public boolean j3;
    public float j4;
    public boolean k1;
    public final poa k2;
    public final boolean k3;
    public final zn0 k4;
    public float l1;
    public final k42 l2;
    public boolean l3;
    public boolean l4;
    public final a12 m1;
    public boolean m2;
    public final ArrayList m3;
    public g12 m4;
    public final e n1;
    public yoa n2;
    public final Rect n3;
    public CharSequence n4;
    public final boolean o1;
    public final woa o2;
    public boolean o3;
    public Runnable o4;
    public rx1 p1;
    public final woa p2;
    public int p3;
    public byte p4;
    public sy0 q1;
    public final woa q2;
    public final ArrayList q3;
    public int q4;
    public boolean r1;
    public final woa r2;
    public final o12 r3;
    public final RectF r4;
    public final ChatAttachAlertPhotoLayout s1;
    public AnimatorSet s2;
    public View[] s3;
    public final RectF s4;
    public f32 t1;
    public final t7 t2;
    public boolean t3;
    public boolean t4;
    public c22 u1;
    public final xk7 u2;
    public boolean u3;
    public float u4;
    public final zn0 v0;
    public i72 v1;
    public final t7 v2;
    public boolean v3;
    public boolean v4;
    public final zn0 w0;
    public i72 w1;
    public wj5 w2;
    public final is0 w3;
    public boolean w4;
    public final zn0 x0;
    public x42 x1;
    public final t7 x2;
    public g12 x3;
    public boolean x4;
    public final zn0 y0;
    public y32 y1;
    public final ky0 y2;
    public boolean y3;
    public v42 y4;
    public final zn0 z0;
    public k62 z1;
    public final t7 z2;
    public int z3;
    public boolean z4;

    public s12(Context context, e eVar, boolean z, boolean z2, boolean z3, final wue wueVar) {
        super(context, wueVar);
        en0 en0Var;
        en0 en0Var2;
        b45 b45Var;
        k45 k45Var;
        k45 k45Var2;
        y25 y25Var;
        int i;
        t43 t43Var = t43.h;
        this.v0 = new zn0(0, this, t43Var, 380L, false);
        this.w0 = new zn0(1, this, t43Var, 380L, false);
        this.x0 = new zn0(2, this, t43Var, 380L, false);
        this.y0 = new zn0(3, this, t43Var, 380L, false);
        this.z0 = new zn0(4, this, t43Var, 380L, true);
        this.A0 = new zn0(5, this, t43Var, 320L, false);
        lf9 lf9Var = new lf9(new yz1(this, (byte) 1), t43Var, 380L);
        this.B0 = lf9Var;
        this.Q0 = false;
        this.R0 = false;
        this.S0 = false;
        this.T0 = false;
        this.i1 = new Rect();
        this.j1 = new ArrayList();
        this.l1 = 0.0f;
        this.m1 = new a12(this, (byte) 0);
        this.r1 = false;
        g12[] g12VarArr = new g12[14];
        this.I1 = g12VarArr;
        this.J1 = new LongSparseArray();
        this.S1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.V1 = textPaint;
        this.W1 = new RectF();
        this.X1 = new Paint(1);
        this.g2 = true;
        this.h2 = 1.0f;
        dig digVar = new dig(this);
        this.m2 = true;
        this.I2 = false;
        this.K2 = false;
        int i2 = zhf.w0;
        this.Q2 = i2;
        this.R2 = true;
        this.S2 = true;
        this.T2 = true;
        this.U2 = true;
        this.V2 = true;
        this.W2 = true;
        this.X2 = true;
        this.Z2 = -1;
        this.a3 = true;
        this.f3 = pm.M(85.0f);
        this.i3 = new uz();
        new Paint(1);
        this.l3 = false;
        ArrayList arrayList = new ArrayList();
        this.m3 = arrayList;
        Rect rect = new Rect();
        this.n3 = rect;
        this.q3 = new ArrayList();
        this.r3 = new o12();
        this.w3 = new is0(this, (byte) 4);
        this.C3 = 1.0f;
        jt2 jt2Var = new jt2((Object) this, (byte) 20);
        this.N3 = new x(this, (byte) 17);
        this.P3 = new int[2];
        this.Q3 = new int[2];
        this.R3 = new ml1(this, (byte) 3);
        this.T3 = new a12(this, (byte) 1);
        this.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.c4 = TLObject.FLAG_31;
        this.d4 = new gc(this, (byte) 5);
        this.g4 = new Paint();
        this.h4 = new ArrayList();
        this.k4 = new zn0(6, this, t43.f, 180L, false);
        this.r4 = new RectF();
        this.s4 = new RectF();
        this.u4 = Float.NaN;
        this.w4 = true;
        this.x4 = false;
        this.G4 = false;
        this.I4 = false;
        g45 g45Var = new g45();
        this.M4 = g45Var;
        g45Var.a(ave.u0(ave.X5, this.a));
        this.e.G.add(new h35(g45Var, new yz1(this, (byte) 10)));
        if (Build.VERSION.SDK_INT < 31 || !oia.f()) {
            this.K4 = null;
            b45 b45Var2 = i45.a;
            this.L4 = b45Var2;
            en0Var = new en0(g45Var, g45Var, g45Var);
            this.N4 = en0Var;
            en0Var2 = new en0(g45Var, g45Var, g45Var);
            b45Var = b45Var2;
            k45Var = null;
            k45Var2 = null;
            y25Var = null;
        } else {
            y25 y25Var2 = new y25();
            this.K4 = y25Var2;
            k45 k45Var3 = new k45(g45Var);
            k45Var3.f = g45Var;
            k45Var3.h = y25Var2.d(2);
            k45Var = new k45(null);
            k45Var.f = g45Var;
            k45Var.h = y25Var2.d(3);
            b45 d = y25Var2.d(1);
            this.L4 = d;
            en0Var = new en0(k45Var3, k45Var, g45Var);
            this.N4 = en0Var;
            en0Var.k = true;
            int M = a3i.e(262144) ? pm.M(8.0f) : pm.M(48.0f);
            en0Var.d = M;
            en0Var.e = M;
            en0Var2 = new en0(k45Var, k45Var, g45Var);
            y25Var = y25Var2;
            en0Var2.k = true;
            int M2 = pm.M(48.0f);
            en0Var2.d = M2;
            en0Var2.e = M2;
            b45Var = d;
            k45Var2 = k45Var3;
        }
        this.O4 = new xc0(this, (byte) 4);
        this.e4 = new hz(this.s, this.r);
        this.i4 = ave.u0(ave.b5, this.a);
        this.k3 = z;
        this.o1 = (eVar instanceof wu1) && eVar.isInBubbleMode();
        this.I = new OvershootInterpolator(0.7f);
        this.n1 = eVar;
        this.x = this;
        ws7.f(i2).b(this, ws7.V0);
        ws7.f(i2).b(this, ws7.f5);
        ws7.f(i2).b(this, ws7.o5);
        ws7.f(i2).b(this, ws7.H1);
        arrayList.add(rect);
        c12 c12Var = new c12(this, context);
        this.B2 = c12Var;
        c12Var.setDelegate(new d12(this));
        this.d = c12Var;
        c12Var.addOnAttachStateChangeListener(new ie(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        c12 c12Var2 = this.d;
        int i3 = this.w;
        c12Var2.setPadding(i3, 0, i3, 0);
        a aVar = new a(context, wueVar);
        this.j2 = aVar;
        aVar.g1 = true;
        aVar.setForcedMenuWidth(pm.M(46.0f));
        aVar.setBackButtonDrawable(new ze0(false));
        int i4 = ave.d5;
        bwe.l(aVar, 1, i4, wueVar);
        k45 k45Var4 = k45Var;
        int i5 = ave.C5;
        bwe.l(aVar, 3, i5, wueVar);
        bwe.l(aVar, 5, i4, wueVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new e12(this, (byte) 0));
        poa poaVar = new poa(context, wueVar);
        this.k2 = poaVar;
        en0 en0Var3 = en0Var;
        poaVar.setBackButtonDrawable(new ze0(false));
        poaVar.setTitleGlass(true);
        poaVar.setAlpha(0.0f);
        poaVar.setVisibility(4);
        poaVar.setMenuOverlayProvider(new qh0(this, (byte) 1));
        this.l2 = new k42(aVar, poaVar, digVar);
        poaVar.setActionBarMenuOnItemClick(new e12(this, (byte) 1));
        woa a = poaVar.E().a(-100, R.drawable.ic_ab_other);
        this.o2 = a;
        a.setContentDescription(rf6.M0(2131754834, null));
        a.Z(false, false);
        voa menu = poaVar.getMenu();
        xk7 xk7Var = new xk7();
        this.u2 = xk7Var;
        menu.getClass();
        woa b = menu.b(-101, 0, null, xk7Var, pm.M(48.0f), null);
        this.p2 = b;
        b.setContentDescription(rf6.M0(2131754834, null));
        b.Z(false, false);
        woa a2 = poaVar.getMenu().a(-102, R.drawable.outline_header_search);
        this.q2 = a2;
        a2.setContentDescription(rf6.M0(2131745365, null));
        a2.Z(false, false);
        woa a3 = poaVar.getMenu().a(-103, R.drawable.ic_ab_other);
        this.r2 = a3;
        a3.setContentDescription(rf6.M0(2131754834, null));
        a3.Z(false, false);
        v1();
        k45 k45Var5 = k45Var2;
        b45 b45Var3 = b45Var;
        en0 en0Var4 = en0Var2;
        t7 t7Var = new t7(context, null, 0, ave.u0(i4, this.a), false, wueVar);
        this.t2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(R.drawable.ic_ab_other);
        t7Var.setContentDescription(rf6.M0(2131754834, null));
        t7Var.setVisibility(4);
        t7Var.setAlpha(0.0f);
        t7Var.setScaleX(0.6f);
        t7Var.setScaleY(0.6f);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new yz1(this, (byte) 11));
        t7Var.setAdditionalYOffset(pm.M(72.0f));
        t7Var.setTranslationX(pm.M(1.0f));
        rq9 d0 = ave.d0(ave.u0(i5, this.a), 6, -1);
        xve M3 = bwe.M(i5);
        t7Var.setBackground(d0);
        bwe.j(t7Var, d0, null, M3, wueVar);
        t7 t7Var2 = new t7(context, null, 0, ave.u0(i4, this.a), false, wueVar);
        this.v2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(new xk7());
        t7Var2.setContentDescription(rf6.M0(2131754834, null));
        t7Var2.setVisibility(8);
        t7Var2.setAlpha(0.0f);
        t7Var2.setScaleX(0.6f);
        t7Var2.setScaleY(0.6f);
        t7Var2.setAdditionalYOffset(pm.M(72.0f));
        t7Var2.setTranslationX(-pm.M(3.0f));
        rq9 d02 = ave.d0(ave.u0(i5, this.a), 6, -1);
        xve M4 = bwe.M(i5);
        t7Var2.setBackground(d02);
        bwe.j(t7Var2, d02, null, M4, wueVar);
        final byte b2 = 4;
        t7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: c02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m22 m22Var;
                byte b3 = b2;
                s12 s12Var = this.b;
                switch (b3) {
                    case 0:
                        long j = s12Var.i2;
                        if (j < 0 && (m22Var = (m22) s12Var.J1.get(-j)) != null) {
                            ww0 webViewContainer = m22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = s12Var.k1;
                        if (!z4) {
                            s12Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = s12Var.k1;
                        if (z5) {
                            s12Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        s12Var.H0();
                        break;
                    default:
                        if (s12Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z6 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.s1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ds6) {
                                        ds6 ds6Var = (ds6) entry.getValue();
                                        if (ds6Var.d()) {
                                            ds6Var.O = Boolean.valueOf(i0);
                                            for (int i6 = 0; i6 < chatAttachAlertPhotoLayout.T.getChildCount(); i6++) {
                                                View childAt = chatAttachAlertPhotoLayout.T.getChildAt(i6);
                                                if (childAt instanceof id8) {
                                                    id8 id8Var = (id8) childAt;
                                                    if (id8Var.getPhotoEntry() == ds6Var) {
                                                        id8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                oia.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout.X0();
                            }
                            s12Var.r1(true);
                            woa woaVar = s12Var.p2;
                            poa poaVar2 = s12Var.k2;
                            wj5 wj5Var = s12Var.w2;
                            if (wj5Var != null) {
                                wj5Var.f(true);
                            }
                            wj5 wj5Var2 = new wj5(s12Var.getContext(), 1);
                            s12Var.w2 = wj5Var2;
                            wj5Var2.v(pm.X2(rf6.M0(!i0 ? 2131748468 : 2131748469, null)));
                            s12Var.w2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                            s12Var.w2.q(1.0f, -((s12Var.d.getWidth() - ((woaVar.getWidth() / 2.0f) + (woaVar.getX() + (poaVar2.getMenu().getTranslationX() + poaVar2.getMenu().getX())))) - pm.M(14.0f)));
                            s12Var.w2.setTranslationY(((poaVar2.getTranslationY() + s12Var.i3.f) + s12Var.N0()) - pm.M(54.0f));
                            wj5 wj5Var3 = s12Var.w2;
                            wj5Var3.u0 = new ay1(s12Var, wj5Var2, (byte) 5);
                            s12Var.d.addView(wj5Var3, g2i.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        if (eVar != null) {
            t7 t7Var3 = new t7(context, null, 0, ave.u0(i4, this.a), false, wueVar);
            this.x2 = t7Var3;
            t7Var3.setLongClickEnabled(false);
            t7Var3.setIcon(R.drawable.outline_header_search);
            t7Var3.setContentDescription(rf6.M0(2131745365, null));
            t7Var3.setVisibility(4);
            t7Var3.setAlpha(0.0f);
            t7Var3.setTranslationX(-pm.M(42.0f));
            rq9 d03 = ave.d0(ave.u0(i5, this.a), 6, -1);
            xve M5 = bwe.M(i5);
            t7Var3.setBackground(d03);
            bwe.j(t7Var3, d03, null, M5, wueVar);
            t7Var3.setOnClickListener(new y6(this, z2, (byte) 2));
        }
        t7 t7Var4 = new t7(context, null, 0, ave.u0(i4, this.a), false, wueVar);
        this.z2 = t7Var4;
        t7Var4.setLongClickEnabled(false);
        t7Var4.setIcon(R.drawable.ic_ab_other);
        t7Var4.setContentDescription(rf6.M0(2131754834, null));
        t7Var4.setVisibility(8);
        rq9 d04 = ave.d0(ave.u0(i5, this.a), 3, -1);
        xve M6 = bwe.M(i5);
        t7Var4.setBackground(d04);
        bwe.j(t7Var4, d04, null, M6, wueVar);
        final byte b3 = 0;
        t7Var4.e(1, R.drawable.msg_addbot, rf6.M0(2131744295, null)).setOnClickListener(new View.OnClickListener(this) { // from class: b02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                wue wueVar2 = wueVar;
                final s12 s12Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c = 1;
                char c2 = 1;
                switch (b4) {
                    case 0:
                        s12Var.k2.x(true);
                        PhotoViewer q0 = PhotoViewer.q0();
                        e eVar2 = s12Var.n1;
                        q0.U1(null, eVar2, wueVar2);
                        PhotoViewer.q0().V1(s12Var);
                        PhotoViewer q02 = PhotoViewer.q0();
                        int i6 = s12Var.Z2;
                        boolean z4 = s12Var.a3;
                        q02.h = i6;
                        q02.n = z4;
                        if (!s12Var.g3.Z()) {
                            pm.x1(eVar2.getFragmentView().findFocus());
                            s12Var.j(s12Var.b.findFocus());
                        }
                        File w = bbb.w(s12Var.Q2, "webp");
                        Point point = pm.q;
                        int i7 = point.x;
                        int i8 = point.y;
                        if (i7 > 1080 || i8 > 1080) {
                            float min = Math.min(i7, i8) / 1080.0f;
                            i7 = (int) (i7 * min);
                            i8 = (int) (i8 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            qe4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ds6 ds6Var = new ds6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ds6Var);
                        PhotoViewer.q0().p1(arrayList2, 0, 11, false, new m02(s12Var, ds6Var), eVar2 instanceof wu1 ? (wu1) eVar2 : null);
                        if (s12Var.K0) {
                            PhotoViewer.q0().U(null, null, true, s12Var.N0);
                            break;
                        }
                        break;
                    case 1:
                        s02 s02Var = s12Var.Q1;
                        if (s02Var != null) {
                            gg7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(s12Var.getContext(), wueVar2);
                            a1Var.l1(s02Var.getText());
                            final char c3 = c2 == true ? 1 : 0;
                            a1Var.d2 = new yjf() { // from class: d02
                                @Override // yjf
                                public final void a(Object obj) {
                                    byte b5 = c3;
                                    s12 s12Var2 = s12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b5) {
                                        case 0:
                                            u02 u02Var = s12Var2.b2;
                                            u02Var.setText(charSequence);
                                            u02Var.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            s02 s02Var2 = s12Var2.Q1;
                                            s02Var2.setText(charSequence);
                                            s02Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var.j1(s12Var.d1, s12Var.O2 != null, new e02(s12Var, c == true ? 1 : 0));
                            a1Var.show();
                            break;
                        }
                        break;
                    default:
                        u02 u02Var = s12Var.b2;
                        if (u02Var != null) {
                            gg7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(s12Var.getContext(), wueVar2);
                            a1Var2.l1(u02Var.getText());
                            final Object[] objArr3 = objArr2 == true ? 1 : 0;
                            a1Var2.d2 = new yjf() { // from class: d02
                                @Override // yjf
                                public final void a(Object obj) {
                                    byte b5 = objArr3;
                                    s12 s12Var2 = s12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b5) {
                                        case 0:
                                            u02 u02Var2 = s12Var2.b2;
                                            u02Var2.setText(charSequence);
                                            u02Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            s02 s02Var2 = s12Var2.Q1;
                                            s02Var2.setText(charSequence);
                                            s02Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var2.j1(s12Var.d1, s12Var.O2 != null, new e02(s12Var, objArr == true ? 1 : 0));
                            a1Var2.show();
                            break;
                        }
                        break;
                }
            }
        });
        t7Var4.setMenuYOffset(pm.M(-12.0f));
        t7Var4.setAdditionalXOffset(pm.M(12.0f));
        ky0 ky0Var = new ky0((byte) 2, context, this);
        this.y2 = ky0Var;
        ky0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, wueVar);
        this.s1 = chatAttachAlertPhotoLayout;
        g12VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.K1 = chatAttachAlertPhotoLayout;
        this.i2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, g2i.c(-1.0f, -1));
        n02 n02Var = new n02(this, context, (byte) 0);
        this.h1 = n02Var;
        this.d.addView(n02Var, g2i.g());
        o02 o02Var = new o02(context);
        this.a2 = o02Var;
        this.d.addView(o02Var, g2i.e(-1, -2, 55));
        this.d.addView(aVar, g2i.c(-2.0f, -1));
        this.d.addView(poaVar, g2i.c(-2.0f, -1));
        p02 p02Var = new p02(this, context, (byte) 0);
        this.E2 = p02Var;
        q02 q02Var = new q02(this, context);
        this.F2 = q02Var;
        q02Var.setClipChildren(true);
        q02Var.setClipToPadding(false);
        l12 l12Var = new l12(this, context);
        this.H2 = l12Var;
        q02Var.setAdapter(l12Var);
        l86 l86Var = new l86(0, false);
        this.G2 = l86Var;
        q02Var.setLayoutManager(l86Var);
        q02Var.setVerticalScrollBarEnabled(false);
        q02Var.setHorizontalScrollBarEnabled(false);
        q02Var.setItemAnimator(null);
        q02Var.setLayoutAnimation(null);
        bwe.l(q02Var, 21, ave.u5, wueVar);
        q02Var.C2 = true;
        q02Var.setOverScrollMode(2);
        j35 j35Var = this.e;
        en0Var3.j = j35Var;
        en0Var4.j = j35Var;
        p35 a4 = xh0.a(j35Var, b45Var3, g45Var, n02Var);
        this.f1 = a4;
        p35 c = xh0.c(this.e, b45Var3, g45Var, n02Var, pm.M(72.0f), pm.M(96.0f), pm.M(80.0f));
        this.g1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        cn0 c2 = en0Var3.c(p02Var, u3h.g(wueVar), false);
        c2.s(pm.M(28.0f));
        c2.r(pm.M(7.0f));
        p02Var.setBackground(c2);
        q02Var.setPadding(pm.M(11.0f), pm.M(11.0f), pm.M(11.0f), pm.M(11.0f));
        q02Var.setClipToOutline(true);
        int M7 = pm.M(11.0f);
        float M8 = pm.M(28.0f);
        jk jkVar = yqf.a;
        q02Var.setOutlineProvider(new wqf(M7, M8));
        q02Var.setImportantForAccessibility(1);
        p02Var.addView(q02Var, g2i.g());
        this.d.addView(p02Var, g2i.e(-1, 70, 81));
        q02Var.setOnItemClickListener(new k0(this, wueVar, (byte) 8));
        q02Var.setOnItemLongClickListener(new yz1(this, (byte) 2));
        final byte b4 = 0;
        xo xoVar = new xo(context, true, false, true);
        this.L2 = xoVar;
        xoVar.setVisibility(8);
        xoVar.setAlpha(0.0f);
        xoVar.setGravity(17);
        xoVar.setTypeface(pm.o());
        int M9 = pm.M(16.0f);
        xoVar.setPadding(M9, 0, M9, 0);
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setOnClickListener(new View.OnClickListener(this) { // from class: c02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m22 m22Var;
                byte b32 = b4;
                s12 s12Var = this.b;
                switch (b32) {
                    case 0:
                        long j = s12Var.i2;
                        if (j < 0 && (m22Var = (m22) s12Var.J1.get(-j)) != null) {
                            ww0 webViewContainer = m22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = s12Var.k1;
                        if (!z4) {
                            s12Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = s12Var.k1;
                        if (z5) {
                            s12Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        s12Var.H0();
                        break;
                    default:
                        if (s12Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z6 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = s12Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ds6) {
                                        ds6 ds6Var = (ds6) entry.getValue();
                                        if (ds6Var.d()) {
                                            ds6Var.O = Boolean.valueOf(i0);
                                            for (int i6 = 0; i6 < chatAttachAlertPhotoLayout2.T.getChildCount(); i6++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i6);
                                                if (childAt instanceof id8) {
                                                    id8 id8Var = (id8) childAt;
                                                    if (id8Var.getPhotoEntry() == ds6Var) {
                                                        id8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                oia.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            s12Var.r1(true);
                            woa woaVar = s12Var.p2;
                            poa poaVar2 = s12Var.k2;
                            wj5 wj5Var = s12Var.w2;
                            if (wj5Var != null) {
                                wj5Var.f(true);
                            }
                            wj5 wj5Var2 = new wj5(s12Var.getContext(), 1);
                            s12Var.w2 = wj5Var2;
                            wj5Var2.v(pm.X2(rf6.M0(!i0 ? 2131748468 : 2131748469, null)));
                            s12Var.w2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                            s12Var.w2.q(1.0f, -((s12Var.d.getWidth() - ((woaVar.getWidth() / 2.0f) + (woaVar.getX() + (poaVar2.getMenu().getTranslationX() + poaVar2.getMenu().getX())))) - pm.M(14.0f)));
                            s12Var.w2.setTranslationY(((poaVar2.getTranslationY() + s12Var.i3.f) + s12Var.N0()) - pm.M(54.0f));
                            wj5 wj5Var3 = s12Var.w2;
                            wj5Var3.u0 = new ay1(s12Var, wj5Var2, (byte) 5);
                            s12Var.d.addView(wj5Var3, g2i.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        this.d.addView(xoVar, g2i.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.J2 = radialProgressView;
        radialProgressView.setSize(pm.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, g2i.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.R1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i6 = ave.t6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.s(imageView, i6, wueVar, mode);
        imageView.setImageResource(R.drawable.menu_link_above);
        imageView.setVisibility(8);
        final byte b5 = 1;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: c02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m22 m22Var;
                byte b32 = b5;
                s12 s12Var = this.b;
                switch (b32) {
                    case 0:
                        long j = s12Var.i2;
                        if (j < 0 && (m22Var = (m22) s12Var.J1.get(-j)) != null) {
                            ww0 webViewContainer = m22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = s12Var.k1;
                        if (!z4) {
                            s12Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = s12Var.k1;
                        if (z5) {
                            s12Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        s12Var.H0();
                        break;
                    default:
                        if (s12Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z6 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = s12Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ds6) {
                                        ds6 ds6Var = (ds6) entry.getValue();
                                        if (ds6Var.d()) {
                                            ds6Var.O = Boolean.valueOf(i0);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.T.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i62);
                                                if (childAt instanceof id8) {
                                                    id8 id8Var = (id8) childAt;
                                                    if (id8Var.getPhotoEntry() == ds6Var) {
                                                        id8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                oia.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            s12Var.r1(true);
                            woa woaVar = s12Var.p2;
                            poa poaVar2 = s12Var.k2;
                            wj5 wj5Var = s12Var.w2;
                            if (wj5Var != null) {
                                wj5Var.f(true);
                            }
                            wj5 wj5Var2 = new wj5(s12Var.getContext(), 1);
                            s12Var.w2 = wj5Var2;
                            wj5Var2.v(pm.X2(rf6.M0(!i0 ? 2131748468 : 2131748469, null)));
                            s12Var.w2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                            s12Var.w2.q(1.0f, -((s12Var.d.getWidth() - ((woaVar.getWidth() / 2.0f) + (woaVar.getX() + (poaVar2.getMenu().getTranslationX() + poaVar2.getMenu().getX())))) - pm.M(14.0f)));
                            s12Var.w2.setTranslationY(((poaVar2.getTranslationY() + s12Var.i3.f) + s12Var.N0()) - pm.M(54.0f));
                            wj5 wj5Var3 = s12Var.w2;
                            wj5Var3.u0 = new ay1(s12Var, wj5Var2, (byte) 5);
                            s12Var.d.addView(wj5Var3, g2i.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        p02 p02Var2 = new p02(this, context, b5);
        this.P1 = p02Var2;
        r02 r02Var = new r02(this, context);
        this.O1 = r02Var;
        p02Var2.addView(r02Var, g2i.e(-1, -1, ws7.D1));
        cn0 c3 = en0Var4.c(c12Var, u3h.o(wueVar), false);
        this.M1 = c3;
        c3.X = true;
        c3.t(pm.M(29.0f), pm.M(29.0f), 0.0f, 0.0f);
        c3.v(pm.M(32.0f));
        c3.V.g = 0.4f;
        c3.o();
        cn0 c4 = en0Var3.c(r02Var, u3h.o(wueVar), false);
        this.N1 = c4;
        c4.s(pm.M(22.0f));
        c4.r(pm.M(7.0f));
        r02Var.setPadding(pm.M(7.0f), pm.M(5.0f), pm.M(7.0f), pm.M(5.0f));
        p02Var2.setWillNotDraw(false);
        p02Var2.setVisibility(4);
        p02Var2.setAlpha(0.0f);
        this.d.addView(p02Var2, g2i.e(-1, -2, 83));
        p02Var2.setOnTouchListener(new s8((byte) 28));
        xo xoVar2 = new xo(context, false, false, false);
        this.D0 = xoVar2;
        xoVar2.setAllowCancel(true);
        xoVar2.setScaleProperty(0.6f);
        xoVar2.setVisibility(8);
        xoVar2.setTextSize(pm.M(15.0f));
        int i7 = ave.s6;
        bwe.U(xoVar2, i7, wueVar);
        xoVar2.setTypeface(pm.o());
        xoVar2.setGravity(17);
        r02Var.addView(xoVar2, g2i.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.F0 = imageView2;
        sd sdVar = new sd(context);
        this.G0 = sdVar;
        imageView2.setImageDrawable(sdVar);
        imageView2.setScaleType(scaleType);
        int i8 = ave.Fl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        bwe.s(imageView2, i8, wueVar, mode2);
        int i9 = ave.c6;
        rq9 d05 = ave.d0(ave.u0(i9, this.a), 1, pm.M(16.0f));
        xve M10 = bwe.M(i9);
        imageView2.setBackground(d05);
        bwe.j(imageView2, d05, null, M10, wueVar);
        r02Var.addView(imageView2, g2i.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(rf6.M0(2131755003, null));
        u8i.a(imageView2);
        final byte b6 = 1;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: b02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                wue wueVar2 = wueVar;
                final s12 s12Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c5 = 1;
                char c22 = 1;
                switch (b42) {
                    case 0:
                        s12Var.k2.x(true);
                        PhotoViewer q0 = PhotoViewer.q0();
                        e eVar2 = s12Var.n1;
                        q0.U1(null, eVar2, wueVar2);
                        PhotoViewer.q0().V1(s12Var);
                        PhotoViewer q02 = PhotoViewer.q0();
                        int i62 = s12Var.Z2;
                        boolean z4 = s12Var.a3;
                        q02.h = i62;
                        q02.n = z4;
                        if (!s12Var.g3.Z()) {
                            pm.x1(eVar2.getFragmentView().findFocus());
                            s12Var.j(s12Var.b.findFocus());
                        }
                        File w = bbb.w(s12Var.Q2, "webp");
                        Point point = pm.q;
                        int i72 = point.x;
                        int i82 = point.y;
                        if (i72 > 1080 || i82 > 1080) {
                            float min = Math.min(i72, i82) / 1080.0f;
                            i72 = (int) (i72 * min);
                            i82 = (int) (i82 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i72, i82, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            qe4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ds6 ds6Var = new ds6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ds6Var);
                        PhotoViewer.q0().p1(arrayList2, 0, 11, false, new m02(s12Var, ds6Var), eVar2 instanceof wu1 ? (wu1) eVar2 : null);
                        if (s12Var.K0) {
                            PhotoViewer.q0().U(null, null, true, s12Var.N0);
                            break;
                        }
                        break;
                    case 1:
                        s02 s02Var = s12Var.Q1;
                        if (s02Var != null) {
                            gg7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(s12Var.getContext(), wueVar2);
                            a1Var.l1(s02Var.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            a1Var.d2 = new yjf() { // from class: d02
                                @Override // yjf
                                public final void a(Object obj) {
                                    byte b52 = c32;
                                    s12 s12Var2 = s12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            u02 u02Var2 = s12Var2.b2;
                                            u02Var2.setText(charSequence);
                                            u02Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            s02 s02Var2 = s12Var2.Q1;
                                            s02Var2.setText(charSequence);
                                            s02Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var.j1(s12Var.d1, s12Var.O2 != null, new e02(s12Var, c5 == true ? 1 : 0));
                            a1Var.show();
                            break;
                        }
                        break;
                    default:
                        u02 u02Var = s12Var.b2;
                        if (u02Var != null) {
                            gg7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(s12Var.getContext(), wueVar2);
                            a1Var2.l1(u02Var.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            a1Var2.d2 = new yjf() { // from class: d02
                                @Override // yjf
                                public final void a(Object obj) {
                                    byte b52 = objArr3;
                                    s12 s12Var2 = s12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            u02 u02Var2 = s12Var2.b2;
                                            u02Var2.setText(charSequence);
                                            u02Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            s02 s02Var2 = s12Var2.Q1;
                                            s02Var2.setText(charSequence);
                                            s02Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var2.j1(s12Var.d1, s12Var.O2 != null, new e02(s12Var, objArr == true ? 1 : 0));
                            a1Var2.show();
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
        this.O0 = gg7.w1(zhf.w0).J0();
        s02 s02Var = new s02(this, context, c12Var, wueVar);
        this.Q1 = s02Var;
        s02Var.N = true;
        s02Var.setKeyboardHost(jt2Var);
        s02Var.setHint(rf6.M0(2131754447, "AddCaption"));
        s02Var.v();
        s02Var.getEditText().setLayoutParams(g2i.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        s02Var.getEditText().addTextChangedListener(new t02(this, (byte) 0));
        r02Var.addView(s02Var, g2i.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        r02Var.setClipChildren(false);
        p02Var2.setClipChildren(false);
        s02Var.setClipChildren(false);
        o02Var.setPadding(pm.M(10.0f), pm.M(2.0f), pm.M(10.0f), pm.M(10.0f));
        o02Var.setWillNotDraw(false);
        u02 u02Var = new u02(this, context, c12Var, wueVar);
        this.b2 = u02Var;
        u02Var.N = true;
        u02Var.setKeyboardHost(jt2Var);
        u02Var.getEditText().addTextChangedListener(new v02(this, eVar));
        u02Var.getEditText().setPadding(0, pm.M(9.0f), 0, pm.M(9.0f));
        u02Var.getEditText().setLayoutParams(g2i.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        u02Var.getEditText().setTextSize(1, 17.0f);
        u02Var.getEmojiButton().setLayoutParams(g2i.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        u02Var.setHint(rf6.M0(2131754447, "AddCaption"));
        o02Var.addView(u02Var, g2i.e(-1, -2, ws7.D1));
        o02Var.setAlpha(0.0f);
        o02Var.setVisibility(8);
        s02Var.addView(imageView, g2i.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        cn0 c5 = en0Var3.c(o02Var, u3h.o(wueVar), false);
        c5.s(pm.M(22.0f));
        c5.r(pm.M(7.0f));
        o02Var.setBackground(c5);
        o02Var.setPadding(pm.M(11.0f), pm.M(9.0f), pm.M(11.0f), pm.M(9.0f));
        xo xoVar3 = new xo(context, false, false, false);
        this.E0 = xoVar3;
        xoVar3.setScaleProperty(0.6f);
        xoVar3.setVisibility(8);
        xoVar3.setTextSize(pm.M(15.0f));
        bwe.U(xoVar3, i7, wueVar);
        xoVar3.setTypeface(pm.o());
        xoVar3.setGravity(17);
        xoVar3.setAllowCancel(true);
        o02Var.addView(xoVar3, g2i.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_link_below);
        bwe.s(imageView3, ave.Ie, wueVar, mode);
        u02Var.addView(imageView3, g2i.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        final byte b7 = 2;
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: c02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m22 m22Var;
                byte b32 = b7;
                s12 s12Var = this.b;
                switch (b32) {
                    case 0:
                        long j = s12Var.i2;
                        if (j < 0 && (m22Var = (m22) s12Var.J1.get(-j)) != null) {
                            ww0 webViewContainer = m22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = s12Var.k1;
                        if (!z4) {
                            s12Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = s12Var.k1;
                        if (z5) {
                            s12Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        s12Var.H0();
                        break;
                    default:
                        if (s12Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z6 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = s12Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ds6) {
                                        ds6 ds6Var = (ds6) entry.getValue();
                                        if (ds6Var.d()) {
                                            ds6Var.O = Boolean.valueOf(i0);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.T.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i62);
                                                if (childAt instanceof id8) {
                                                    id8 id8Var = (id8) childAt;
                                                    if (id8Var.getPhotoEntry() == ds6Var) {
                                                        id8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                oia.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            s12Var.r1(true);
                            woa woaVar = s12Var.p2;
                            poa poaVar2 = s12Var.k2;
                            wj5 wj5Var = s12Var.w2;
                            if (wj5Var != null) {
                                wj5Var.f(true);
                            }
                            wj5 wj5Var2 = new wj5(s12Var.getContext(), 1);
                            s12Var.w2 = wj5Var2;
                            wj5Var2.v(pm.X2(rf6.M0(!i0 ? 2131748468 : 2131748469, null)));
                            s12Var.w2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                            s12Var.w2.q(1.0f, -((s12Var.d.getWidth() - ((woaVar.getWidth() / 2.0f) + (woaVar.getX() + (poaVar2.getMenu().getTranslationX() + poaVar2.getMenu().getX())))) - pm.M(14.0f)));
                            s12Var.w2.setTranslationY(((poaVar2.getTranslationY() + s12Var.i3.f) + s12Var.N0()) - pm.M(54.0f));
                            wj5 wj5Var3 = s12Var.w2;
                            wj5Var3.u0 = new ay1(s12Var, wj5Var2, (byte) 5);
                            s12Var.d.addView(wj5Var3, g2i.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.H0 = imageView4;
        sd sdVar2 = new sd(context);
        this.I0 = sdVar2;
        imageView4.setImageDrawable(sdVar2);
        imageView4.setScaleType(scaleType);
        bwe.s(imageView4, i8, wueVar, mode2);
        rq9 d06 = ave.d0(ave.u0(i9, this.a), 1, pm.M(16.0f));
        xve M11 = bwe.M(i9);
        imageView4.setBackground(d06);
        bwe.j(imageView4, d06, null, M11, wueVar);
        o02Var.addView(imageView4, g2i.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(rf6.M0(2131755003, null));
        u8i.a(imageView4);
        final byte b8 = 2;
        imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: b02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b8;
                wue wueVar2 = wueVar;
                final s12 s12Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c52 = 1;
                char c22 = 1;
                switch (b42) {
                    case 0:
                        s12Var.k2.x(true);
                        PhotoViewer q0 = PhotoViewer.q0();
                        e eVar2 = s12Var.n1;
                        q0.U1(null, eVar2, wueVar2);
                        PhotoViewer.q0().V1(s12Var);
                        PhotoViewer q02 = PhotoViewer.q0();
                        int i62 = s12Var.Z2;
                        boolean z4 = s12Var.a3;
                        q02.h = i62;
                        q02.n = z4;
                        if (!s12Var.g3.Z()) {
                            pm.x1(eVar2.getFragmentView().findFocus());
                            s12Var.j(s12Var.b.findFocus());
                        }
                        File w = bbb.w(s12Var.Q2, "webp");
                        Point point = pm.q;
                        int i72 = point.x;
                        int i82 = point.y;
                        if (i72 > 1080 || i82 > 1080) {
                            float min = Math.min(i72, i82) / 1080.0f;
                            i72 = (int) (i72 * min);
                            i82 = (int) (i82 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i72, i82, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            qe4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ds6 ds6Var = new ds6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ds6Var);
                        PhotoViewer.q0().p1(arrayList2, 0, 11, false, new m02(s12Var, ds6Var), eVar2 instanceof wu1 ? (wu1) eVar2 : null);
                        if (s12Var.K0) {
                            PhotoViewer.q0().U(null, null, true, s12Var.N0);
                            break;
                        }
                        break;
                    case 1:
                        s02 s02Var2 = s12Var.Q1;
                        if (s02Var2 != null) {
                            gg7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(s12Var.getContext(), wueVar2);
                            a1Var.l1(s02Var2.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            a1Var.d2 = new yjf() { // from class: d02
                                @Override // yjf
                                public final void a(Object obj) {
                                    byte b52 = c32;
                                    s12 s12Var2 = s12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            u02 u02Var2 = s12Var2.b2;
                                            u02Var2.setText(charSequence);
                                            u02Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            s02 s02Var22 = s12Var2.Q1;
                                            s02Var22.setText(charSequence);
                                            s02Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var.j1(s12Var.d1, s12Var.O2 != null, new e02(s12Var, c52 == true ? 1 : 0));
                            a1Var.show();
                            break;
                        }
                        break;
                    default:
                        u02 u02Var2 = s12Var.b2;
                        if (u02Var2 != null) {
                            gg7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(s12Var.getContext(), wueVar2);
                            a1Var2.l1(u02Var2.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            a1Var2.d2 = new yjf() { // from class: d02
                                @Override // yjf
                                public final void a(Object obj) {
                                    byte b52 = objArr3;
                                    s12 s12Var2 = s12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            u02 u02Var22 = s12Var2.b2;
                                            u02Var22.setText(charSequence);
                                            u02Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            s02 s02Var22 = s12Var2.Q1;
                                            s02Var22.setText(charSequence);
                                            s02Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var2.j1(s12Var.d1, s12Var.O2 != null, new e02(s12Var, objArr == true ? 1 : 0));
                            a1Var2.show();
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
        p02 p02Var3 = new p02(this, context, b8);
        this.T1 = p02Var3;
        p02Var3.setFocusable(true);
        p02Var3.setFocusableInTouchMode(true);
        p02Var3.setVisibility(4);
        p02Var3.setScaleX(0.2f);
        p02Var3.setScaleY(0.2f);
        p02Var3.setAlpha(0.0f);
        p02Var3.setClipChildren(false);
        p02Var3.setClipToPadding(false);
        this.d.addView(p02Var3, g2i.e(ws7.u1, 50, 85));
        w02 w02Var = new w02(this, wueVar, context);
        this.U1 = w02Var;
        w02Var.setImportantForAccessibility(2);
        p02Var3.addView(w02Var, g2i.e(-1, -1, ws7.D1));
        w02Var.setTranslationX(this.w);
        int M12 = pm.M(52.0f);
        int M13 = pm.M(38.0f);
        w02Var.O = M12;
        w02Var.P = M13;
        float M14 = pm.M(7.0f);
        float M15 = pm.M(6.0f);
        w02Var.S = M14;
        w02Var.T = M15;
        w02Var.w0 = true;
        final byte b9 = 3;
        w02Var.setOnClickListener(new View.OnClickListener(this) { // from class: c02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m22 m22Var;
                byte b32 = b9;
                s12 s12Var = this.b;
                switch (b32) {
                    case 0:
                        long j = s12Var.i2;
                        if (j < 0 && (m22Var = (m22) s12Var.J1.get(-j)) != null) {
                            ww0 webViewContainer = m22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = s12Var.k1;
                        if (!z4) {
                            s12Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = s12Var.k1;
                        if (z5) {
                            s12Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        s12Var.H0();
                        break;
                    default:
                        if (s12Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z6 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = s12Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ds6) {
                                        ds6 ds6Var = (ds6) entry.getValue();
                                        if (ds6Var.d()) {
                                            ds6Var.O = Boolean.valueOf(i0);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.T.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i62);
                                                if (childAt instanceof id8) {
                                                    id8 id8Var = (id8) childAt;
                                                    if (id8Var.getPhotoEntry() == ds6Var) {
                                                        id8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                oia.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            s12Var.r1(true);
                            woa woaVar = s12Var.p2;
                            poa poaVar2 = s12Var.k2;
                            wj5 wj5Var = s12Var.w2;
                            if (wj5Var != null) {
                                wj5Var.f(true);
                            }
                            wj5 wj5Var2 = new wj5(s12Var.getContext(), 1);
                            s12Var.w2 = wj5Var2;
                            wj5Var2.v(pm.X2(rf6.M0(!i0 ? 2131748468 : 2131748469, null)));
                            s12Var.w2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                            s12Var.w2.q(1.0f, -((s12Var.d.getWidth() - ((woaVar.getWidth() / 2.0f) + (woaVar.getX() + (poaVar2.getMenu().getTranslationX() + poaVar2.getMenu().getX())))) - pm.M(14.0f)));
                            s12Var.w2.setTranslationY(((poaVar2.getTranslationY() + s12Var.i3.f) + s12Var.N0()) - pm.M(54.0f));
                            wj5 wj5Var3 = s12Var.w2;
                            wj5Var3.u0 = new ay1(s12Var, wj5Var2, (byte) 5);
                            s12Var.d.addView(wj5Var3, g2i.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        w02Var.setOnLongClickListener(new tm1(this, context, wueVar, eVar, (byte) 1));
        textPaint.setTextSize(pm.M(12.0f));
        textPaint.setTypeface(pm.o());
        n02 n02Var2 = new n02(this, context, (byte) 1);
        n02Var2.setAlpha(0.0f);
        n02Var2.setScaleX(0.2f);
        n02Var2.setScaleY(0.2f);
        if (z) {
            M();
        }
        g58 g58Var = new g58(context);
        this.W0 = g58Var;
        this.d.addView(g58Var, g2i.c(-1.0f, -1));
        hn0 hn0Var = new hn0(wueVar);
        hn0Var.e = new yz1(this, (byte) 4);
        hn0Var.c = new yz1(this, (byte) 5);
        hn0Var.d = new yz1(this, (byte) 6);
        hn0Var.b = new yz1(this, (byte) 7);
        float O = pm.O(3.3333333f);
        float O2 = pm.O(0.6666667f);
        hn0Var.n = O;
        hn0Var.r = O2;
        float O3 = pm.O(1.0f);
        float O4 = pm.O(0.6666667f);
        hn0Var.f = O3;
        hn0Var.h = O4;
        aVar.U(en0Var3, hn0Var, false);
        poaVar.d0 = en0Var3;
        poaVar.e0 = hn0Var;
        poaVar.C();
        poaVar.setMenuGlassColorProvider(u3h.m(wueVar));
        chatAttachAlertPhotoLayout.T.getFastScroll().a(en0Var3, hn0Var);
        if (k45Var5 != null && k45Var4 != null) {
            h45 h45Var = new h45(k45Var5, k45Var4);
            en0 en0Var5 = new en0(h45Var, k45Var4, g45Var);
            en0Var5.k = true;
            int M16 = pm.M(48.0f);
            en0Var5.d = M16;
            en0Var5.e = M16;
            en0Var5.j = this.e;
            poaVar.E0 = en0Var5;
            poaVar.F0 = h45Var;
        }
        lf9Var.c(1L, false);
        this.e.i(this.d);
        j35 j35Var2 = this.e;
        j35Var2.a = new yz1(this, (byte) 8);
        if (y25Var != null) {
            j35Var2.p = new yz1(this, (byte) 9);
            wr wrVar = j35Var2.q;
            if (wrVar == null) {
                wrVar = new wr();
                wrVar.c = new float[64];
                wrVar.d = new float[64];
                i = -1;
                wrVar.b = -1;
                j35Var2.q = wrVar;
            } else {
                i = -1;
            }
            wrVar.b = i;
        }
    }

    public static boolean H(g12 g12Var) {
        return (g12Var == null || g12Var.getImeMode() != 0 || g12Var.getKeyboardList() == null) ? false : true;
    }

    public static void O0(g12 g12Var) {
        if (g12Var != null) {
            int i = bwe.b;
            Object tag = g12Var.getTag(R.id.theme_generation);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            g12Var.setTag(R.id.theme_generation, Integer.valueOf(i));
            try {
                bwe.c0(g12Var, true);
                g12Var.i();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public static float j1(g12 g12Var) {
        return (g12Var == null || g12Var.Z()) ? 1.0f : 0.0f;
    }

    public static boolean y0(s8d s8dVar) {
        return (s8dVar == null || iif.D(s8dVar) || iif.v(s8dVar) || iif.z(s8dVar) || iif.C(s8dVar.id) || iif.B(s8dVar) || iif.u(s8dVar) || s8dVar.id == 489000 || gg7.O2(s8dVar)) ? false : true;
    }

    public static void z(uz uzVar, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() != 0 || f2 <= 0.0f) {
            return;
        }
        float f3 = i + f;
        float height = (f + view.getHeight()) - i2;
        boolean isEmpty = uzVar.A.isEmpty();
        RectF rectF = uzVar.A;
        if (isEmpty) {
            rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
        } else {
            rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
        }
        uzVar.B = Math.max(uzVar.B, f2);
    }

    public final void A(g12 g12Var) {
        float j1 = j1(g12Var);
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            this.D3 = null;
            valueAnimator.cancel();
        }
        float f = this.C3;
        if (f == j1) {
            return;
        }
        if (this.r3.a == 0) {
            this.C3 = j1;
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, j1);
        ofFloat.addUpdateListener(new zz1(this, (byte) 2));
        ofFloat.addListener(new nz(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(t43.h);
        this.D3 = ofFloat;
        ofFloat.start();
    }

    public final void A0() {
        Drawable drawable = this.r;
        if (drawable == null || this.d == null) {
            return;
        }
        int o0 = o0();
        ave.B1(o0, drawable);
        this.i4 = o0;
        L(o0);
        D(true);
        this.d.invalidate();
    }

    public final void B() {
        if (i0().a.length() <= 0) {
            return;
        }
        this.K1.c(i0().getText());
    }

    public final void B0() {
        int i = 0;
        while (true) {
            g12[] g12VarArr = this.I1;
            if (i >= g12VarArr.length) {
                break;
            }
            g12 g12Var = g12VarArr[i];
            if (g12Var != null) {
                g12Var.w();
            }
            i++;
        }
        int i2 = this.Q2;
        ws7.f(i2).n(this, ws7.V0);
        ws7.f(i2).n(this, ws7.f5);
        ws7.f(i2).n(this, ws7.o5);
        ws7.f(i2).n(this, ws7.H1);
        this.Z0 = true;
        s02 s02Var = this.Q1;
        if (s02Var != null) {
            s02Var.q();
        }
        u02 u02Var = this.b2;
        if (u02Var != null) {
            u02Var.q();
        }
    }

    public final void C(uz uzVar) {
        poa poaVar = this.k2;
        if (poaVar != null) {
            poaVar.setTranslationY(uzVar.D - uzVar.f);
            View backButton = poaVar.getBackButton();
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = uzVar.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                int i = uzVar.l > 0.0f ? 0 : 4;
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            poaVar.setForceSkipTouches(uzVar.l < 0.5f);
            if (poaVar.getDoneButton() != null) {
                poaVar.b0(1.0f - uzVar.l, l0() - pm.M(7.0f), pm.M(7.0f));
            }
        }
    }

    public final void C0() {
        if (this.Q || this.d == null || this.K1 == null) {
            return;
        }
        M0();
    }

    public final void D(boolean z) {
        g12 g12Var;
        CharSequence charSequence;
        k62 k62Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        poa poaVar = this.k2;
        if (poaVar != null) {
            ooa ooaVar = poaVar.c;
            k42 k42Var = this.l2;
            if (k42Var == null || (g12Var = this.K1) == null) {
                return;
            }
            g12 g12Var2 = this.L1;
            g12 g12Var3 = (g12Var2 == null || k42Var.d != 0.0f) ? g12Var : g12Var2;
            n12 headerSpec = g12Var3.getHeaderSpec();
            g12 g12Var4 = this.m4;
            boolean z2 = g12Var3 != g12Var4 && (g12Var4 == null || (k62Var = this.z1) == null || !((g12Var3 == (chatAttachAlertPhotoLayout = this.s1) && g12Var4 == k62Var) || (g12Var3 == k62Var && g12Var4 == chatAttachAlertPhotoLayout)));
            if (k42Var.d == 0.0f && this.j4 > 0.0f && (headerSpec.c == null || z2 || !g12Var3.a0())) {
                W0(false, z);
                if (this.j4 > 0.0f) {
                    return;
                }
            }
            g12 g12Var5 = this.m4;
            if (g12Var5 != g12Var3) {
                this.m4 = g12Var3;
                if (g12Var5 != null) {
                    g12Var5.A(false);
                }
                g12Var3.A(true);
            }
            boolean z3 = k42Var.d >= 0.5f;
            if (z3 || (charSequence = headerSpec.c) == null) {
                charSequence = headerSpec.a;
            }
            boolean z4 = (z3 || headerSpec.c == null) ? false : true;
            Runnable runnable = z4 ? headerSpec.d : headerSpec.b;
            byte b = runnable == null ? (byte) 0 : z4 ? headerSpec.e : (byte) 1;
            if (!TextUtils.equals(charSequence, this.n4)) {
                this.n4 = charSequence;
                if (!z || poaVar.getAlpha() <= 0.0f) {
                    poaVar.setTitle(charSequence);
                } else {
                    boolean z5 = !z3;
                    if (poaVar.N()) {
                        ooaVar.n = b;
                        ooaVar.f(charSequence, z5, 150L, t43.h);
                        ooaVar.a(0);
                    } else {
                        poaVar.setTitle(charSequence);
                        poaVar.f0(b, ooaVar.h);
                    }
                    this.p4 = b;
                }
            }
            if (runnable != this.o4 || b != this.p4) {
                this.o4 = runnable;
                this.p4 = b;
                poaVar.f0(b, runnable);
            }
            int i = headerSpec.f;
            if (i == 0) {
                i = R.drawable.ic_ab_back;
            }
            int i2 = this.q4;
            if (i != i2) {
                if (i2 == 0 || !z) {
                    poaVar.setBackButtonImage(i);
                } else {
                    poaVar.setBackButtonImageAnimated(i);
                }
                this.q4 = i;
            }
            this.o2.Z(headerSpec.g, z);
            this.p2.Z(headerSpec.h, z);
            this.q2.Z(false, z);
            this.r2.Z(headerSpec.i, z);
            if (headerSpec.j) {
                if (poaVar.getDoneButton() == null) {
                    poaVar.D(40, rf6.M0(2131751676, null), roa.b, qoa.b);
                    poaVar.b0(1.0f - this.i3.l, l0() - pm.M(7.0f), pm.M(7.0f));
                }
                poaVar.getDoneButton().a(headerSpec.k, z);
            } else {
                soa soaVar = poaVar.n;
                if (soaVar != null) {
                    poaVar.removeView(soaVar);
                    poaVar.n = null;
                    poaVar.t();
                    poaVar.requestLayout();
                }
            }
            W0(headerSpec.c != null && g12Var3.a0(), z);
        }
    }

    public final void D0(mkb mkbVar, s8d s8dVar) {
        String r = mkbVar != null ? mkbVar.short_name : iif.r(s8dVar);
        ArrayList<mkb> arrayList = cw6.e0(this.Q2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            mkb mkbVar2 = arrayList.get(i);
            i++;
            if (mkbVar2.bot_id == s8dVar.id) {
                break;
            }
        }
        String a0 = rf6.a0("BotRemoveFromMenu", null, 2131752945, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = rf6.M0(2131752944, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        if (mkbVar == null) {
            a0 = rf6.a0("BotRemoveInlineFromMenu", null, 2131752943, r);
        }
        bfVar.X = pm.X2(a0);
        alertDialog$Builder.j(rf6.M0(2131747363, "OK"), new cg((Object) this, (Object) mkbVar, (Object) s8dVar, (byte) 20));
        qp8.z("Cancel", 2131752532, alertDialog$Builder, null);
    }

    public final void E(int i) {
        View[] f0 = f0();
        if (f0 != null) {
            if (i == 0 && this.D3 == null) {
                this.C3 = j1(this.K1);
            }
            int round = Math.round(i * this.C3);
            o12 o12Var = this.r3;
            if (i == o12Var.a && round == o12Var.b) {
                return;
            }
            int length = f0.length;
            for (int i2 = 0; i2 < length; i2++) {
                View view = f0[i2];
                p02 p02Var = this.E2;
                view.offsetTopAndBottom((view == p02Var ? o12Var.b : o12Var.a) - (view == p02Var ? round : i));
            }
            o12Var.a = i;
            o12Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void E0() {
        int i = 0;
        while (true) {
            g12[] g12VarArr = this.I1;
            if (i >= g12VarArr.length) {
                this.j3 = true;
                return;
            }
            g12 g12Var = g12VarArr[i];
            if (g12Var != null) {
                g12Var.K();
            }
            i++;
        }
    }

    public final void F() {
        pm.t3(this, 0, false, null);
        pm.n3(this, ((double) pm.B(o0())) > 0.721d);
    }

    public final void F0() {
        int i = 0;
        this.j3 = false;
        while (true) {
            g12[] g12VarArr = this.I1;
            if (i >= g12VarArr.length) {
                break;
            }
            g12 g12Var = g12VarArr[i];
            if (g12Var != null) {
                g12Var.M();
            }
            i++;
        }
        if (isShowing()) {
            this.g3.Z();
        }
        l12 l12Var = this.H2;
        if (l12Var != null) {
            l12Var.f();
        }
    }

    public final void G() {
        p35 p35Var;
        n52 n52Var;
        int i;
        uz uzVar = this.i3;
        poa poaVar = this.k2;
        if (poaVar != null) {
            poaVar.setRowHeight(uzVar.C);
        }
        n02 n02Var = this.h1;
        if (n02Var != null && (p35Var = this.f1) != null) {
            int left = n02Var.getLeft();
            int top = n02Var.getTop();
            int i2 = uzVar.h;
            int max = (int) Math.max(uzVar.u, 0.0f);
            int i3 = uzVar.i;
            int ceil = (int) Math.ceil(uzVar.E);
            Rect rect = this.i1;
            rect.set(i2, max, i3, ceil);
            int i4 = -left;
            int i5 = -top;
            rect.offset(i4, i5);
            p35Var.setBounds(rect);
            p35Var.setAlpha((int) (uzVar.F * 255.0f));
            rect.set(uzVar.h, (int) Math.floor(uzVar.G), uzVar.i, uzVar.e);
            rect.offset(i4, i5);
            p35 p35Var2 = this.g1;
            p35Var2.setBounds(rect);
            p35Var2.setAlpha((int) (uzVar.H * 255.0f));
            n02Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if (chatAttachAlertPhotoLayout != null && (n52Var = chatAttachAlertPhotoLayout.T) != null && n52Var.getFastScroll() != null && n52Var.getFastScroll().l0 != (i = ((int) (uzVar.E - uzVar.f)) + chatAttachAlertPhotoLayout.S1)) {
                n52Var.getFastScroll().l0 = i;
                if (n52Var.h1 != null && n52Var.getMeasuredHeight() != 0) {
                    n52Var.r1();
                    n52Var.q1(n52Var.getTop());
                    n52Var.h1.invalidate();
                }
            }
        }
        C(uzVar);
        o02 o02Var = this.a2;
        if (o02Var != null && o02Var.getVisibility() == 0) {
            u1();
        }
        if (uzVar.m && this.L1 != null) {
            g12 g12Var = this.K1;
            float f = uzVar.u - uzVar.q;
            if (g12Var.getTranslationY() != f) {
                g12Var.setTranslationY(f);
                g12Var.u();
            }
            g12 g12Var2 = this.L1;
            float f2 = uzVar.u - uzVar.k[1];
            if (g12Var2.getTranslationY() != f2) {
                g12Var2.setTranslationY(f2);
                g12Var2.u();
            }
        }
        int i6 = 0;
        while (i6 < 2) {
            g12 g12Var3 = i6 == 0 ? this.K1 : this.L1;
            if (g12Var3 != null) {
                g12Var3.R(uzVar);
            }
            i6++;
        }
        this.d.invalidate();
    }

    @Override // ka4
    public final void G0(float f, int i) {
        if (i == 6 && f == 0.0f && !this.l4) {
            D(true);
        }
    }

    public final void H0() {
        z77 z77Var = this.O2;
        e eVar = this.n1;
        int i = this.Q2;
        if (z77Var != null && z77Var.F5() && !gd2.z(i, 24, z77.E0(this.O2.k)) && (eVar instanceof wu1)) {
            wu1 wu1Var = (wu1) eVar;
            ha7 ha7Var = wu1Var.D5;
            if (ha7Var == null) {
                ha7Var = ha7.b(this.O2.k.suggested_post);
            }
            if (!l0b.R(i, ha7Var.a)) {
                wu1Var.Nc(ha7Var);
                return;
            }
        }
        if (this.O0 - this.P0 < 0) {
            pm.E3(this.D0);
            pm.E3(this.E0);
            try {
                this.U1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (gg7.w1(i).R3() || gg7.w1(i).r4.z1.f() <= this.P0) {
                return;
            }
            b1(eVar);
            return;
        }
        if (this.O2 == null && (eVar instanceof wu1)) {
            wu1 wu1Var2 = (wu1) eVar;
            if (wu1Var2.f8()) {
                jt2 I = sk.I(getContext(), wu1Var2.a(), new yz1(this, (byte) 13), this.a);
                this.q1 = I != null ? (sy0) I.b : null;
                return;
            }
        }
        g12 g12Var = this.K1;
        if (g12Var == this.s1 || g12Var == this.z1) {
            R0(true, 0, 0, this.Z1, v0());
        } else {
            if (g12Var.W(true, 0, 0, this.Z1, v0())) {
                return;
            }
            this.I4 = true;
            dismiss();
        }
    }

    public final void I() {
        this.H3 = null;
        this.G3 = false;
        RecyclerView recyclerView = this.M3;
        if (recyclerView == null) {
            return;
        }
        if (recyclerView != null) {
            recyclerView.w0(this.N3);
        }
        this.M3 = null;
    }

    public final void I0(int i) {
        e eVar = this.n1;
        if (i == 3) {
            if (this.U2 || !J()) {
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
        if (i == 6 && pm.L1(eVar)) {
            if (this.x1 == null) {
                x42 x42Var = new x42(this, getContext(), this.a, (this.L0 || this.Y2) ? false : true);
                this.x1 = x42Var;
                this.I1[5] = x42Var;
                v42 v42Var = this.y4;
                if (v42Var != null) {
                    x42Var.setDelegate(v42Var);
                } else if (eVar instanceof wu1) {
                    x42Var.setDelegate(new yz1(this, (byte) 20));
                }
            }
            d1(this.x1);
        }
    }

    public final boolean J() {
        e eVar = this.n1;
        return (eVar instanceof wu1) && ((wu1) eVar).c5();
    }

    public final void J0(boolean z) {
        boolean z2 = this.U2;
        wue wueVar = this.a;
        if (!z2 && z) {
            c82 c82Var = new c82(3, this, wueVar, getContext());
            this.X0 = c82Var;
            d1(c82Var);
        }
        int i = 1;
        if (this.u1 == null) {
            c22 c22Var = new c22(this, wueVar, getContext());
            this.u1 = c22Var;
            this.I1[3] = c22Var;
            c22Var.setupBlurredSearchField(this.N4);
            this.u1.setDelegate(new yz1(this, (byte) 19));
            if (this.L0) {
                this.u1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.n1;
        if (eVar instanceof wu1) {
            iqb iqbVar = ((wu1) eVar).e;
            c22 c22Var2 = this.u1;
            if ((iqbVar == null || gd2.N(iqbVar) || !iqbVar.slowmode_enabled) && this.O2 == null) {
                i = -1;
            }
            c22Var2.setMaxSelectedFiles(i);
        }
        if (z) {
            d1(this.u1);
        }
    }

    public final boolean K(CharSequence charSequence) {
        e eVar = this.n1;
        if (!(eVar instanceof wu1)) {
            return false;
        }
        return ChatActivityEnterView.N(this.Q2, ((wu1) eVar).a(), eVar, charSequence);
    }

    public final void K0() {
        boolean z = this.X2;
        wue wueVar = this.a;
        if (!z) {
            c82 c82Var = new c82(5, this, wueVar, getContext());
            this.X0 = c82Var;
            d1(c82Var);
        }
        if (this.t1 == null) {
            f32 f32Var = new f32(this, wueVar, getContext());
            this.t1 = f32Var;
            this.I1[2] = f32Var;
            f32Var.setupBlurredSearchField(this.N4);
            this.t1.setDelegate(new tm6(this, (byte) 17));
        }
        e eVar = this.n1;
        if (eVar instanceof wu1) {
            iqb iqbVar = ((wu1) eVar).e;
            this.t1.setMultipleSelectionAllowed(iqbVar == null || gd2.N(iqbVar) || !iqbVar.slowmode_enabled);
        }
        d1(this.t1);
    }

    public final void L(int i) {
        int customActionBarColorKey;
        if (this.o3) {
            g12 g12Var = this.L1;
            if (g12Var == null) {
                g12Var = this.K1;
            }
            if ((g12Var instanceof m22) && (customActionBarColorKey = ((m22) g12Var).getCustomActionBarColorKey()) >= 0) {
                this.p3 = ave.u0(customActionBarColorKey, this.a);
            }
            i = this.p3;
        }
        g45 g45Var = this.M4;
        if (g45Var.b != i) {
            g45Var.a(i);
            o1();
            n02 n02Var = this.h1;
            if (n02Var != null) {
                n02Var.invalidate();
            }
        }
    }

    public final void L0(boolean z) {
        boolean z2 = this.R2;
        wue wueVar = this.a;
        if (!z2 && z) {
            c82 c82Var = new c82(4, this, wueVar, getContext());
            this.X0 = c82Var;
            d1(c82Var);
        }
        boolean z3 = false;
        z3 = false;
        if (this.y1 == null) {
            y32 y32Var = new y32(this.R0 ? 2 : 0, this, wueVar, getContext());
            this.y1 = y32Var;
            this.I1[4] = y32Var;
            y32Var.setDelegate(new b12(this, z3 ? (byte) 1 : (byte) 0));
        }
        int i = 1;
        if (this.L0) {
            this.y1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.n1;
            if (eVar instanceof wu1) {
                iqb iqbVar = ((wu1) eVar).e;
                y32 y32Var2 = this.y1;
                if ((iqbVar == null || gd2.N(iqbVar) || !iqbVar.slowmode_enabled) && this.O2 == null) {
                    i = -1;
                }
                y32Var2.setMaxSelectedFiles(i);
            } else {
                this.y1.setMaxSelectedFiles(this.Z2);
                y32 y32Var3 = this.y1;
                if (!this.R0 && !this.a1) {
                    z3 = true;
                }
                y32Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        y32 y32Var4 = this.y1;
        y32Var4.u0 = this.R0;
        if (z) {
            d1(y32Var4);
        }
    }

    public final void M() {
        q02 q02Var = this.F2;
        if (q02Var == null) {
            return;
        }
        int childCount = q02Var.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            q02Var.getChildAt(i2);
        }
        boolean z = this.k3;
        int i3 = z ? ave.Qg : ave.d5;
        ky0 ky0Var = this.y2;
        wue wueVar = this.a;
        bwe.X(ky0Var, i3, wueVar);
        int u0 = ave.u0(z ? ave.Qg : ave.d5, wueVar);
        boolean z2 = (this.a4 && u0 == this.Z3) ? false : true;
        this.a4 = true;
        this.Z3 = u0;
        t7 t7Var = this.t2;
        if (z2) {
            t7Var.setIconColor(u0);
        }
        ave.B1(ave.u0(z ? ave.Rg : ave.C5, wueVar), t7Var.getBackground());
        int i4 = ave.y8;
        t7Var.P(ave.u0(i4, wueVar), false);
        t7Var.P(ave.u0(i4, wueVar), true);
        t7Var.J(ave.u0(ave.A8, wueVar));
        t7 t7Var2 = this.v2;
        if (t7Var2 != null && z2) {
            t7Var2.setIconColor(u0);
        }
        t7 t7Var3 = this.x2;
        if (t7Var3 != null) {
            if (z2) {
                t7Var3.setIconColor(u0);
            }
            ave.B1(ave.u0(z ? ave.Rg : ave.C5, wueVar), t7Var3.getBackground());
        }
        s02 s02Var = this.Q1;
        wue wueVar2 = s02Var.P;
        dw3 dw3Var = s02Var.a;
        int i5 = s02Var.O;
        if (i5 == 0) {
            dw3Var.setHintTextColor(ave.u0(ave.B6, wueVar2));
            int i6 = ave.A6;
            dw3Var.setCursorColor(ave.u0(i6, wueVar2));
            dw3Var.setTextColor(ave.u0(i6, wueVar2));
        } else if (i5 == 2 || i5 == 3) {
            dw3Var.setHintTextColor(-1929379841);
            dw3Var.setTextColor(-1);
            dw3Var.setCursorColor(-1);
            dw3Var.setHandlesColor(-1);
            dw3Var.setHighlightColor(822083583);
            dw3Var.H = -1;
        } else {
            dw3Var.setHintTextColor(ave.u0(ave.n5, wueVar2));
            dw3Var.setTextColor(ave.u0(ave.d5, wueVar2));
        }
        s02Var.c.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.Ie, wueVar2), PorterDuff.Mode.MULTIPLY));
        ew3 ew3Var = s02Var.d;
        if (ew3Var != null) {
            ew3Var.updateColors();
        }
        bwe.l(q02Var, 21, ave.u5, wueVar);
        int i7 = z ? ave.Qg : ave.d5;
        a aVar = this.j2;
        bwe.l(aVar, 1, i7, wueVar);
        bwe.l(aVar, 3, z ? ave.Rg : ave.C5, wueVar);
        bwe.l(aVar, 5, z ? ave.Qg : ave.d5, wueVar);
        v1();
        int o0 = o0();
        ave.B1(o0, this.r);
        this.i4 = o0;
        L(o0);
        this.d.invalidate();
        while (true) {
            g12[] g12VarArr = this.I1;
            if (i >= g12VarArr.length) {
                F();
                return;
            }
            g12 g12Var = g12VarArr[i];
            if (g12Var != null) {
                g12Var.i();
            }
            i++;
        }
    }

    public final void M0() {
        if (this.H3 == null && q0() > this.W.e && !this.V0 && this.L1 == null && H(this.K1)) {
            int currentItemTop = this.K1.getCurrentItemTop();
            int n0 = n0(this.K1);
            if (currentItemTop == Integer.MAX_VALUE || currentItemTop <= n0) {
                return;
            }
            this.K1.getKeyboardList().D0(currentItemTop - n0, ws7.Y3, t43.h);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r2.getSelectedItemsCount() > 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (z77.q3(r0.k) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(boolean z) {
        boolean z2;
        e eVar = this.n1;
        if (eVar == null || !(eVar instanceof wu1)) {
            return;
        }
        wu1 wu1Var = (wu1) eVar;
        jw3 jw3Var = this.k1 ? this.b2 : this.Q1;
        String obj = jw3Var != null ? jw3Var.getText().toString() : null;
        if (this.O2 == null) {
            g12 g12Var = this.K1;
            z2 = true;
            if (g12Var != null) {
            }
            if (u54.g(this.Q2).e(obj, wu1Var.C8) <= 0) {
                z77 z77Var = wu1Var.K5;
                if (z77Var != null) {
                }
            }
            this.A0.a(z2, z);
            if (z2 || !v0()) {
            }
            T0(false, z);
            return;
        }
        z2 = false;
        this.A0.a(z2, z);
        if (z2) {
        }
    }

    public final int N0() {
        int i = this.j0;
        int i2 = this.k0;
        if (i <= 0 || i2 <= 0) {
            Configuration configuration = getContext().getResources().getConfiguration();
            i = pm.M(configuration.screenWidthDp);
            i2 = pm.M(configuration.screenHeightDp);
        }
        return pm.M(Math.min(i, i2) >= pm.M(600.0f) ? 58.0f : i > i2 ? 48.0f : 56.0f);
    }

    public final void O() {
        ds4.d(this.R1, loa.C(this.y0.e, this.z0.e, qwh.a(this.A0.e), this.Y2 ? 0.0f : 1.0f));
    }

    public final void P() {
        w02 w02Var = this.U1;
        p02 p02Var = this.T1;
        o02 o02Var = this.a2;
        if (o02Var == null || o02Var.getVisibility() != 0 || o02Var.getAlpha() == 0.0f) {
            p02Var.setTranslationY(0.0f);
            w02Var.setAlpha(1.0f);
            return;
        }
        float f = this.v0.e;
        float abs = Math.abs(pm.V1(-1.0f, 1.0f, f));
        w02Var.setAlpha(abs * abs * abs * abs);
        p02Var.setTranslationY(pm.V1(0.0f, ((o02Var.getTranslationY() + o02Var.getTop()) - p02Var.getTop()) + pm.M(8.0f), t43.j.getInterpolation(f)));
    }

    public final void P0() {
        LongSparseArray longSparseArray;
        c12 c12Var = this.d;
        if (c12Var != null) {
            c12Var.setVisibility(4);
        }
        Object obj = this.C2;
        if (obj != null) {
            this.C2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof ata) {
                ((ata) obj).d();
            }
        }
        I();
        g12 g12Var = this.m4;
        this.m4 = null;
        if (g12Var != null) {
            g12Var.A(false);
        }
        R();
        poa poaVar = this.k2;
        if (poaVar != null) {
            poaVar.x(false);
        }
        this.t1 = null;
        this.B1 = null;
        this.u1 = null;
        this.v1 = null;
        this.w1 = null;
        this.x1 = null;
        this.y1 = null;
        this.F1 = null;
        this.D1 = null;
        this.C1 = null;
        this.E1 = null;
        this.A1 = null;
        int i = 0;
        while (true) {
            longSparseArray = this.J1;
            if (i >= longSparseArray.size()) {
                break;
            }
            m22 m22Var = (m22) longSparseArray.valueAt(i);
            if (m22Var != null) {
                ArrayList arrayList = this.q3;
                if (!arrayList.contains(m22Var)) {
                    arrayList.add(m22Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        U();
        int i2 = 1;
        while (true) {
            g12[] g12VarArr = this.I1;
            if (i2 >= g12VarArr.length) {
                break;
            }
            g12 g12Var2 = g12VarArr[i2];
            if (g12Var2 != null) {
                g12Var2.w();
                this.d.removeView(g12VarArr[i2]);
                g12VarArr[i2] = null;
            }
            i2++;
        }
        k1(false, false);
        super.d();
        if (this.G1) {
            this.G1 = false;
            this.H1 = 0.0f;
            e eVar = this.n1;
            if (eVar == null || eVar.getFragmentView() == null) {
                return;
            }
            View fragmentView = eVar.getFragmentView();
            WeakHashMap weakHashMap = fqf.a;
            vpf.c(fragmentView);
        }
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 0) {
            P();
            return;
        }
        if (i == 3) {
            O();
            return;
        }
        if (i == 4) {
            O();
            return;
        }
        if (i == 5) {
            O();
            w02 w02Var = this.U1;
            if (w02Var != null) {
                w02Var.setEphemeralFactor(f);
                w02Var.setSameWidthFactor(f);
                return;
            }
            return;
        }
        if (i == 6) {
            this.j4 = f;
            k42 k42Var = this.l2;
            if (k42Var != null && k42Var.e != f) {
                k42Var.e = f;
                k42Var.a();
            }
            c12 c12Var = this.d;
            if (c12Var != null) {
                c12Var.invalidate();
            }
        }
    }

    public final void Q0() {
        c12 c12Var;
        I();
        this.O3 = false;
        if (f0() != null) {
            E(0);
        }
        o12 o12Var = this.r3;
        o12Var.a = 0;
        o12Var.b = 0;
        o12Var.c = 0;
        o12Var.d = 0;
        o12Var.e = 0;
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            this.D3 = null;
            valueAnimator.cancel();
        }
        this.C3 = j1(this.K1);
        g12 g12Var = this.x3;
        if (g12Var != null) {
            this.x3 = null;
            g12Var.G();
        }
        this.y3 = false;
        g12 g12Var2 = this.K1;
        if (g12Var2 != null) {
            g12Var2.E();
        }
        g12 g12Var3 = this.L1;
        if (g12Var3 != null && g12Var3 != this.K1) {
            g12Var3.E();
        }
        this.t3 = false;
        this.u3 = false;
        if (this.v3 && (c12Var = this.d) != null) {
            c12Var.removeCallbacks(this.w3);
        }
        this.v3 = false;
        s02 s02Var = this.Q1;
        if (s02Var != null && this.J4 != null) {
            l1();
        }
        if (s02Var != null) {
            s02Var.s(false);
            s02Var.e();
        }
        u02 u02Var = this.b2;
        if (u02Var != null) {
            u02Var.s(false);
            u02Var.e();
        }
    }

    public final void R() {
        a aVar = this.j2;
        if (aVar.r0) {
            aVar.t(true);
        }
        poa poaVar = this.k2;
        if (poaVar == null || !poaVar.Q) {
            return;
        }
        poaVar.y(true);
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.P2) {
            return false;
        }
        e eVar = this.n1;
        if (eVar instanceof wu1) {
            wu1 wu1Var = (wu1) eVar;
            iqb iqbVar = wu1Var.e;
            if (wu1Var.h() != null || ((gd2.T(iqbVar) && iqbVar.megagroup) || !gd2.T(iqbVar))) {
                gg7.w1(this.Q2).c4.edit().putBoolean("silent_" + wu1Var.a(), !z).commit();
            }
        }
        if (K(i0().getText())) {
            return true;
        }
        B();
        if (this.A0.f) {
            this.P2 = true;
            this.g3.l1(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long j0 = j0();
        g12 g12Var = this.K1;
        return sk.Y(this.Q2, j0, e0() + (g12Var != null ? g12Var.getSelectedItemsCount() : 1), new yjf() { // from class: i02
            @Override // yjf
            public final void a(Object obj) {
                s12 s12Var = s12.this;
                s12Var.P2 = true;
                s12Var.g3.l1(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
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
        o02 o02Var;
        ?? r5;
        r02 r02Var;
        if (this.d == null || this.K1 == null || this.f4) {
            return;
        }
        uz uzVar = this.i3;
        uzVar.K = 0;
        RectF rectF = uzVar.A;
        RectF rectF2 = uzVar.y;
        int[] iArr = uzVar.b;
        float[] fArr = uzVar.k;
        uzVar.C = N0();
        qz qzVar = this.b;
        uzVar.a(qzVar.getWidth());
        uzVar.c = qzVar.getHeight();
        uzVar.d = this.d.getWidth();
        uzVar.e = this.d.getHeight();
        boolean z2 = this.o1;
        uzVar.f = z2 ? 0 : this.W.c;
        uzVar.g = this.W.e;
        int i2 = this.w;
        uzVar.h = i2;
        uzVar.i = this.d.getWidth() - i2;
        uzVar.j = p0();
        for (int i3 = 0; i3 < 2; i3++) {
            fArr[i3] = (uzVar.f + iArr[i3]) - uzVar.j;
        }
        g12 g12Var = this.L1;
        boolean z3 = g12Var != null && ((this.K1 instanceof k62) || (g12Var instanceof k62));
        uzVar.r = z3;
        uzVar.s = z3 ? this.l1 : 0.0f;
        k42 k42Var = this.l2;
        uzVar.l = k42Var != null ? k42Var.d : 0.0f;
        uzVar.a(this.j4);
        if (uzVar.m) {
            float f3 = uzVar.p;
            f = (pm.M(78.0f) * uzVar.o) + of4.A(fArr[1], f3, uzVar.n, f3);
        } else if (uzVar.r) {
            float f4 = fArr[0];
            f = of4.A(fArr[1], f4, uzVar.s, f4);
        } else {
            f = fArr[0];
        }
        float max = Math.max(f, 0.0f);
        float f5 = uzVar.l;
        uzVar.u = of4.A(0.0f, max, f5, max) - uzVar.t;
        uzVar.v = 1.0f - f5;
        int i4 = this.i4;
        uzVar.w = i4;
        uzVar.x = Color.alpha(i4) == 255 && !z2;
        int M = pm.M(7.0f);
        rectF2.setEmpty();
        uzVar.z = 0.0f;
        o02 o02Var2 = this.a2;
        if (o02Var2 == null || o02Var2.getVisibility() != 0 || o02Var2.getAlpha() <= 0.0f) {
            i = 0;
            z = 1;
            f2 = 1.0f;
        } else {
            float r0 = r0(uzVar) + o02Var2.getTop();
            float f6 = M;
            i = 0;
            f2 = 1.0f;
            z = 1;
            rectF2.set(o02Var2.getX() + f6, r0 + f6, (o02Var2.getX() + o02Var2.getWidth()) - f6, (r0 + o02Var2.getHeight()) - f6);
            uzVar.z = o02Var2.getAlpha();
        }
        rectF.setEmpty();
        uzVar.B = 0.0f;
        p02 p02Var = this.E2;
        if (p02Var != null) {
            o02Var = o02Var2;
            z(uzVar, p02Var, p02Var.getY(), M, M, p02Var.getAlpha());
        } else {
            o02Var = o02Var2;
        }
        p02 p02Var2 = this.P1;
        if (p02Var2 != null && (r02Var = this.O1) != null && r02Var.getAlpha() > 0.0f) {
            z(uzVar, p02Var2, p02Var2.getY(), M + r02Var.getTop() + ((int) this.c3), 0, p02Var2.getAlpha() * r02Var.getAlpha());
        }
        p02 p02Var3 = this.T1;
        if (p02Var3 != null) {
            float f7 = (o02Var == null || o02Var.getVisibility() != 0 || o02Var.getAlpha() == 0.0f) ? 0.0f : this.v0.e;
            if (f7 < f2) {
                z(uzVar, p02Var3, p02Var3.getTop(), 0, 0, (f2 - f7) * p02Var3.getAlpha());
            }
        }
        xo xoVar = this.L2;
        if (xoVar != null) {
            int i5 = i;
            z(uzVar, xoVar, xoVar.getY(), i5 == true ? 1 : 0, i, xoVar.getAlpha());
            r5 = i5;
        } else {
            r5 = i;
        }
        uzVar.a((int) this.d0);
        uzVar.D = Math.max(uzVar.f, uzVar.u - pm.M(f2));
        g12 g12Var2 = this.L1;
        if (g12Var2 == null || k42Var == null || k42Var.d != 0.0f) {
            g12Var2 = this.K1;
        }
        float f8 = this.K1.k() ? 0.0f : f2;
        g12 g12Var3 = this.L1;
        if (g12Var3 != null) {
            f8 = of4.A(g12Var3.k() ? 0.0f : f2, f8, uzVar.m ? uzVar.n : uzVar.r ? uzVar.s : f2, f8);
        }
        float M2 = pm.M(6.0f) + N0() + uzVar.f;
        if (!rectF2.isEmpty()) {
            M2 = of4.A(rectF2.bottom + pm.M(5.33f), M2, uzVar.z, M2);
        }
        uzVar.E = M2;
        uzVar.F = (g12Var2.l() || k42Var == null || !k42Var.h || !k42Var.g) ? 0.0f : k42Var.d;
        uzVar.G = rectF.isEmpty() ? uzVar.e : rectF.top - pm.M(9.0f);
        uzVar.H = uzVar.B * f8;
        g12 g12Var4 = this.K1;
        g12 g12Var5 = this.L1;
        uzVar.a(iArr[r5]);
        uzVar.a(iArr[z]);
        uzVar.a(uzVar.c);
        uzVar.a(uzVar.d);
        uzVar.a(uzVar.e);
        uzVar.a(uzVar.f);
        uzVar.a(uzVar.g);
        uzVar.a(uzVar.h);
        uzVar.a(uzVar.i);
        uzVar.a(uzVar.j);
        uzVar.a(fArr[r5]);
        uzVar.a(fArr[z]);
        uzVar.a(uzVar.l);
        uzVar.a(uzVar.m ? f2 : 0.0f);
        uzVar.a(uzVar.n);
        uzVar.a(uzVar.o);
        uzVar.a(uzVar.p);
        uzVar.a(uzVar.q);
        uzVar.a(uzVar.r ? f2 : 0.0f);
        uzVar.a(uzVar.s);
        uzVar.a(uzVar.t);
        uzVar.a(uzVar.u);
        uzVar.a(uzVar.v);
        uzVar.a(uzVar.w >>> 16);
        uzVar.a(uzVar.w & 65535);
        uzVar.a(uzVar.x ? f2 : 0.0f);
        uzVar.a(rectF2.left);
        uzVar.a(rectF2.top);
        uzVar.a(rectF2.right);
        uzVar.a(rectF2.bottom);
        uzVar.a(uzVar.z);
        uzVar.a(rectF.left);
        uzVar.a(rectF.top);
        uzVar.a(rectF.right);
        uzVar.a(rectF.bottom);
        uzVar.a(uzVar.B);
        uzVar.a(uzVar.C);
        uzVar.a(uzVar.D);
        uzVar.a(uzVar.E);
        uzVar.a(uzVar.F);
        uzVar.a(uzVar.G);
        uzVar.a(uzVar.H);
        boolean z4 = (g12Var4 == uzVar.M && g12Var5 == uzVar.N && uzVar.K == uzVar.L) ? r5 : z;
        if (!z4) {
            int i6 = r5;
            while (true) {
                if (i6 >= uzVar.K) {
                    break;
                }
                if (Float.compare(uzVar.I[i6], uzVar.J[i6]) != 0) {
                    z4 = z;
                    break;
                }
                i6++;
            }
        }
        float[] fArr2 = uzVar.J;
        uzVar.J = uzVar.I;
        uzVar.I = fArr2;
        uzVar.L = uzVar.K;
        uzVar.M = g12Var4;
        uzVar.N = g12Var5;
        if (z4) {
            uzVar.a++;
            this.f4 = z;
            try {
                G();
            } finally {
                this.f4 = r5;
            }
        }
    }

    public final void S0(boolean z) {
        e eVar;
        View view = this.S3;
        ml1 ml1Var = this.R3;
        if (view != null) {
            view.removeOnLayoutChangeListener(ml1Var);
            this.S3 = null;
        }
        if (!z || (eVar = this.n1) == null || eVar.getFragmentView() == null) {
            return;
        }
        View fragmentView = eVar.getFragmentView();
        this.S3 = fragmentView;
        fragmentView.addOnLayoutChangeListener(ml1Var);
    }

    public final void T() {
        mc1 mc1Var = new mc1(this, getContext(), this.d1, LaunchActivity.R(), this.a, (byte) 1);
        this.J4 = mc1Var;
        mc1Var.p(new tq9((Object) this, (byte) 19));
        c12 c12Var = this.d;
        c12Var.addView(this.J4, c12Var.indexOfChild(this.P1), g2i.e(-1, -1, 83));
        mc1 mc1Var2 = this.J4;
        mc1Var2.getAdapter().c = false;
        mc1Var2.getAdapter().d = false;
        mc1Var2.getAdapter().e = false;
        e eVar = this.n1;
        if (eVar instanceof wu1) {
            mc1Var2.getAdapter().q0 = false;
            wu1 wu1Var = (wu1) eVar;
            d57 adapter = mc1Var2.getAdapter();
            wu1Var.h();
            iqb iqbVar = wu1Var.e;
            adapter.getClass();
            adapter.p0 = iqbVar;
            mc1Var2.getAdapter().V(wu1Var.y8);
            mc1Var2.getAdapter().i0 = wu1Var.e != null;
        } else {
            mc1Var2.getAdapter().q0 = true;
            mc1Var2.getAdapter().V(null);
            mc1Var2.getAdapter().i0 = false;
        }
        mc1Var2.getAdapter().j0 = false;
        l1();
    }

    public final void T0(boolean z, boolean z2) {
        this.v0.a(z, z2);
        jw3 i0 = i0();
        this.k1 = z;
        jw3 i02 = i0();
        final byte b = 1;
        final boolean z3 = this.P1.getTag() != null;
        g12 g12Var = this.K1;
        final boolean z4 = this.k1 && (g12Var == this.s1 || g12Var == this.z1);
        o02 o02Var = this.a2;
        r02 r02Var = this.O1;
        if (z2) {
            o02Var.setVisibility(z3 ? 0 : 8);
            ViewPropertyAnimator duration = o02Var.animate().alpha((z4 && z3) ? 1.0f : 0.0f).setDuration(320L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).setUpdateListener(new zz1(this, (byte) 4)).withEndAction(new Runnable(this) { // from class: a02
                public final /* synthetic */ s12 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    s12 s12Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                s12Var.O1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                s12Var.a2.setVisibility(8);
                            }
                            s12Var.w1();
                            break;
                    }
                }
            }).start();
            r02Var.setVisibility(0);
            r02Var.animate().translationY((z4 || !z3) ? r02Var.getMeasuredHeight() : 0.0f).alpha((z4 || !z3) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(t43Var).setUpdateListener(new zz1(this, r3)).withEndAction(new Runnable(this) { // from class: a02
                public final /* synthetic */ s12 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = r4;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    s12 s12Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                s12Var.O1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                s12Var.a2.setVisibility(8);
                            }
                            s12Var.w1();
                            break;
                    }
                }
            }).start();
        } else {
            o02Var.setVisibility((z4 && z3) ? 0 : 8);
            o02Var.setAlpha((z4 && z3) ? 1.0f : 0.0f);
            w1();
            r02Var.setAlpha((z4 || !z3) ? 0.0f : 1.0f);
            r02Var.setTranslationY((z4 || !z3) ? r02Var.getMeasuredHeight() : 0.0f);
            r02Var.setVisibility((z4 || !z3) ? (byte) 8 : (byte) 0);
        }
        if (i0 != i02) {
            i0.m(true);
            i02.setText(pn.cloneSpans(i0.getText()));
            i02.getEditText().setAllowTextEntitiesIntersection(i0.getEditText().getAllowTextEntitiesIntersection());
            if (i0.getEditText().isFocused()) {
                i02.getEditText().requestFocus();
                i02.getEditText().setSelection(i0.getEditText().getSelectionStart(), i0.getEditText().getSelectionEnd());
            }
        }
        pm.h3(new is0(this, b));
    }

    public final void U() {
        ArrayList arrayList = this.q3;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            m22 m22Var = (m22) arrayList.get(size);
            if ((m22Var != this.K1 || this.Q) && m22Var != this.L1) {
                arrayList.remove(size);
                m22Var.w();
                ViewParent parent = m22Var.getParent();
                c12 c12Var = this.d;
                if (parent == c12Var) {
                    c12Var.removeView(m22Var);
                }
            }
        }
    }

    public final void U0(int i, z77 z77Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (z77Var != null && (chatAttachAlertPhotoLayout = this.s1) != null) {
            chatAttachAlertPhotoLayout.p0();
        }
        if (this.O2 == z77Var && this.N2 == i) {
            return;
        }
        this.O2 = z77Var;
        if (z77Var != null && z77Var.L2()) {
            i = this.O2.W3() ? 2 : this.O2.i3() ? 1 : 0;
        }
        this.N2 = i;
        if (this.O2 != null) {
            this.Z2 = 1;
            this.a3 = false;
        } else {
            this.Z2 = -1;
            this.a3 = true;
        }
        this.H2.f();
        m1(0);
    }

    public final void V(boolean z) {
        this.I4 = true;
        dismiss();
    }

    public final void V0(float f) {
        int i;
        float translationY = this.d.getTranslationY() - this.H1;
        this.H1 = this.d.getHeight() * f;
        this.d.setTranslationY(translationY);
        j42 j42Var = this.F1;
        if (j42Var != null) {
            j42Var.setSendTransitionProgress(f);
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
        bf bfVar = this.H4;
        if (bfVar != null) {
            this.H4 = null;
            bfVar.dismiss();
        }
        i72 i72Var = this.v1;
        if (i72Var != null) {
            bf bfVar2 = i72Var.A1;
            if (bfVar2 != null) {
                i72Var.A1 = null;
                bfVar2.dismiss();
            }
            l51 l51Var = i72Var.z1;
            if (l51Var != null && l51Var.isShowing()) {
                l51Var.W();
                l51Var.B0();
            }
        }
        i72 i72Var2 = this.w1;
        if (i72Var2 != null) {
            bf bfVar3 = i72Var2.A1;
            if (bfVar3 != null) {
                i72Var2.A1 = null;
                bfVar3.dismiss();
            }
            l51 l51Var2 = i72Var2.z1;
            if (l51Var2 != null && l51Var2.isShowing()) {
                l51Var2.W();
                l51Var2.B0();
            }
        }
        if (PhotoViewer.B0() && PhotoViewer.q0().W0() && PhotoViewer.q0().e2 == this) {
            PhotoViewer.q0().A(false, true);
        }
        rx1 rx1Var = this.p1;
        if (rx1Var != null) {
            this.p1 = null;
            rx1Var.f(false);
        }
        sy0 sy0Var = this.q1;
        if (sy0Var != null) {
            this.q1 = null;
            if (sy0Var.isShowing()) {
                sy0Var.dismiss();
            }
        }
        this.I4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.q0(false);
        }
        s02 s02Var = this.Q1;
        if (s02Var != null) {
            pm.x1(s02Var.getEditText());
        }
        u02 u02Var = this.b2;
        if (u02Var != null) {
            pm.x1(u02Var.getEditText());
        }
        c0();
        if (this.F4 != null) {
            this.F4 = null;
            P0();
        } else {
            o1 o1Var = this.R;
            if (o1Var != null) {
                pm.r(o1Var);
                this.R = null;
            }
            this.S = false;
            c();
            if (!this.Q) {
                this.Q = true;
                DialogInterface.OnDismissListener onDismissListener = this.U;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(this);
                }
                p();
            }
            this.E4 = true;
            try {
                d();
            } finally {
                this.E4 = false;
            }
        }
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.z0(true);
        }
    }

    public final void W0(boolean z, boolean z2) {
        c12 c12Var;
        zn0 zn0Var = this.k4;
        if (zn0Var.f == z) {
            la4 la4Var = zn0Var.h;
            if (la4Var != null && la4Var.h) {
                return;
            }
            if (zn0Var.e == (z ? 1.0f : 0.0f)) {
                return;
            }
        }
        boolean z3 = z2 && (c12Var = this.d) != null && c12Var.isAttachedToWindow();
        this.l4 = !z3;
        try {
            zn0Var.a(z, z3);
        } finally {
            this.l4 = false;
        }
    }

    public final void X(int i) {
        if (!this.Q) {
            this.Q = true;
            c();
            this.H = (byte) 2;
            AnimatorSet animatorSet = new AnimatorSet();
            this.y = animatorSet;
            c12 c12Var = this.d;
            byte b = 0;
            animatorSet.playTogether(ObjectAnimator.ofFloat(c12Var, (Property<c12, Float>) View.TRANSLATION_Y, pm.M(10.0f) + (c12Var != null ? c12Var.getMeasuredHeight() : 0)), ObjectAnimator.ofInt(this.f, hp.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(t43.g);
            this.y.addListener(new nz(this, b));
            ws7.e().k(ws7.l1, 512);
            this.y.start();
        }
        this.K1.y(i);
    }

    public final void X0(int i, boolean z) {
        if (this.O2 != null) {
            return;
        }
        this.Z2 = i;
        this.a3 = z;
    }

    public final void Y(g12 g12Var) {
        k62 k62Var = this.z1;
        if (g12Var == k62Var) {
            k62Var.i0 = false;
            ViewPropertyAnimator viewPropertyAnimator = k62Var.g0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                k62Var.g0 = null;
            }
            k62Var.R.setAlpha(0.0f);
            k62Var.b0 = null;
            j62 j62Var = k62Var.P;
            ArrayList arrayList = j62Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((i62) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    h62 h62Var = (h62) arrayList2.get(i2);
                    rsa rsaVar = h62Var.s;
                    if (rsaVar != null) {
                        rsaVar.b(h62Var.O.z);
                        h62Var.s = null;
                    }
                }
            }
            arrayList.clear();
            j62Var.c.clear();
            j62Var.h = new ArrayList();
            j62Var.d = new HashMap();
            j62Var.requestLayout();
            k62Var.f0();
        }
        g12Var.setVisibility(8);
        if (g12Var != this.s1) {
            ViewParent parent = g12Var.getParent();
            c12 c12Var = this.d;
            if (parent == c12Var) {
                c12Var.removeView(g12Var);
            }
        }
        g12Var.B();
    }

    public final void Y0(String str) {
        this.c2 = (byte) 1;
        this.J0 = true;
        this.e2 = false;
        this.T2 = false;
        this.E2.setVisibility(8);
        this.y2.setText(str);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            s12 s12Var = chatAttachAlertPhotoLayout.d;
            chatAttachAlertPhotoLayout.E1 = (s12Var.c2 == 0 || s12Var.J0) ? false : true;
        }
    }

    public final void Z(int i) {
        this.e2 = true;
        this.E2.setVisibility(0);
        this.L0 = true;
        this.M0 = i;
        this.c2 = (byte) 0;
        this.J0 = false;
        this.K0 = false;
        this.N0 = null;
        t7 t7Var = this.z2;
        if (t7Var != null) {
            this.y2.setTranslationY(0.0f);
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
            e eVar = this.n1;
            if ((eVar instanceof wu1) && !((wu1) eVar).B()) {
                z2 = true;
                if (this.D4 == z2) {
                    if (z2) {
                        gg7.w1(this.Q2).U1().b();
                    }
                    this.D4 = z2;
                    ImageView imageView = this.F0;
                    imageView.setVisibility(0);
                    ImageView imageView2 = this.H0;
                    imageView2.setVisibility(0);
                    ViewPropertyAnimator scaleY = imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f);
                    t43 t43Var = t43.h;
                    scaleY.setInterpolator(t43Var).setDuration(420L).withEndAction(new f02(this, z2, b2)).start();
                    imageView2.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(t43Var).setDuration(420L).withEndAction(new f02(this, z2, b)).start();
                    if (z2) {
                        sd sdVar = this.G0;
                        Objects.requireNonNull(sdVar);
                        imageView.postDelayed(new rd(sdVar, (byte) 1), 220L);
                        sd sdVar2 = this.I0;
                        Objects.requireNonNull(sdVar2);
                        imageView2.postDelayed(new rd(sdVar2, (byte) 1), 220L);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z2 = false;
        if (this.D4 == z2) {
        }
    }

    @Override // ny0
    public final void a() {
        this.K1.J();
        if (this.k2 != null) {
            m0();
        }
        pm.k2(rf6.M0(2131754917, "AccDescrAttachButton"));
        if (this.T2 || this.S2) {
            return;
        }
        J();
    }

    public final void a0(d dVar) {
        String M0 = rf6.M0(2131752045, null);
        ky0 ky0Var = this.y2;
        ky0Var.setText(M0);
        this.e2 = false;
        this.E2.setVisibility(8);
        this.c2 = (byte) 1;
        this.J0 = true;
        this.K0 = true;
        this.r1 = false;
        this.N0 = dVar;
        t7 t7Var = this.z2;
        if (t7Var != null) {
            ky0Var.setTranslationY(-pm.M(8.0f));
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
        bnc bncVar;
        mkb mkbVar;
        LongSparseArray longSparseArray = this.J1;
        byte b = 0;
        if (longSparseArray.get(j) != null && Objects.equals(str, ((m22) longSparseArray.get(j)).getStartCommand())) {
            m22 m22Var = (m22) longSparseArray.get(j);
            if (m22Var.V) {
                m22Var.V = false;
            }
            if (longSparseArray.get(j) == null) {
                ((m22) longSparseArray.get(j)).a0.setSwipeOffsetAnimationDisallowed(true);
                e1((g12) longSparseArray.get(j), -j, z2);
                if (z) {
                    m22 m22Var2 = (m22) longSparseArray.get(j);
                    s8d b2 = gg7.w1(m22Var2.T).b2(Long.valueOf(m22Var2.O));
                    ArrayList<mkb> arrayList = cw6.e0(m22Var2.T).b.bots;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            mkbVar = null;
                            break;
                        }
                        mkb mkbVar2 = arrayList.get(i);
                        i++;
                        mkbVar = mkbVar2;
                        if (mkbVar.bot_id == m22Var2.O) {
                            break;
                        }
                    }
                    if (mkbVar != null) {
                        pm.i3(new ay1(m22Var2, mkbVar.show_in_side_menu ? mkbVar.show_in_attach_menu ? rf6.a0("BotAttachMenuShortcatAddedAttachAndSide", null, 2131753093, b2.first_name) : rf6.a0("BotAttachMenuShortcatAddedSide", null, 2131753092, b2.first_name) : rf6.a0("BotAttachMenuShortcatAddedAttach", null, 2131753094, b2.first_name), (byte) 12), 200L);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        e eVar = this.n1;
        if (eVar instanceof wu1) {
            m22 m22Var3 = new m22(this, this.a, getContext());
            m22 m22Var4 = (m22) longSparseArray.get(j);
            if (m22Var4 != null) {
                ArrayList arrayList2 = this.q3;
                if (!arrayList2.contains(m22Var4)) {
                    arrayList2.add(m22Var4);
                }
            }
            longSparseArray.put(j, m22Var3);
            ((m22) longSparseArray.get(j)).setDelegate(new x80(this, m22Var3, str, j));
            wu1 wu1Var = (wu1) eVar;
            z77 replyingMessageObject = wu1Var.e0.getReplyingMessageObject();
            m22 m22Var5 = (m22) longSparseArray.get(j);
            long a = wu1Var.a();
            int i2 = replyingMessageObject != null ? replyingMessageObject.k.id : 0;
            long t7 = wu1Var.t7();
            ux0 ux0Var = m22Var5.M;
            int i3 = this.Q2;
            m22Var5.T = i3;
            m22Var5.P = a;
            m22Var5.O = j;
            m22Var5.R = i2;
            m22Var5.S = t7;
            m22Var5.U = str;
            c8 c8Var = m22Var5.d0;
            if (c8Var != null) {
                cw6.e0(i3);
                c8Var.setVisibility(0);
            }
            ux0Var.setBotUser(gg7.w1(i3).b2(Long.valueOf(j)));
            ux0Var.p(i3, j);
            gee geeVar = new gee();
            geeVar.peer = gg7.w1(i3).n1(a);
            geeVar.bot = gg7.w1(i3).s1(j);
            geeVar.silent = false;
            geeVar.platform = "android";
            if (a < 0) {
                j2 = 0;
                lqb P0 = gg7.w1(i3).P0(-a);
                if (P0 != null && (bncVar = P0.default_send_as) != null) {
                    geeVar.send_as = gg7.w1(i3).p1(bncVar);
                }
            } else {
                j2 = 0;
            }
            if (str != null) {
                geeVar.start_param = str;
            }
            if (i2 != 0) {
                hba.B(i3);
                n5c n5cVar = new n5c();
                n5cVar.reply_to_msg_id = i2;
                geeVar.reply_to = n5cVar;
                if (t7 != j2) {
                    n5cVar.monoforum_peer_id = gg7.w1(i3).n1(t7);
                    geeVar.reply_to.flags |= 32;
                }
            } else if (t7 != j2) {
                t5c t5cVar = new t5c();
                geeVar.reply_to = t5cVar;
                t5cVar.monoforum_peer_id = gg7.w1(i3).n1(t7);
            }
            JSONObject u = cy0.u(m22Var5.c, false);
            if (u != null) {
                nub nubVar = new nub();
                geeVar.theme_params = nubVar;
                nubVar.data = u.toString();
            }
            ConnectionsManager.getInstance(i3).sendRequest(geeVar, new f22(m22Var5, i3, b));
            ws7.f(i3).b(m22Var5, ws7.B1);
        }
        if (longSparseArray.get(j) == null) {
        }
    }

    @Override // ny0
    public final boolean b() {
        return true;
    }

    public final void b0(n12 n12Var, boolean z) {
        boolean z2;
        boolean z3 = this.c2 != 0 || this.f2 || this.J0 || this.R0;
        byte b = 3;
        byte b2 = 2;
        if (z) {
            n12Var.c = rf6.M0(2131753911, null);
            n12Var.d = new is0(this, b2);
            n12Var.e = (byte) 3;
        } else if (this.A2 || z3) {
            ky0 ky0Var = this.y2;
            n12Var.c = ky0Var != null ? ky0Var.getText() : null;
            if (this.Q0 && this.c2 != 2 && this.A2 && !z3) {
                n12Var.d = new is0(this, b);
                n12Var.e = (byte) 2;
            }
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        boolean z4 = (z || chatAttachAlertPhotoLayout == null) ? false : true;
        n12Var.g = ((z4 || z) && this.A2 && this.c2 == 0 && !this.f2) || (z4 && !this.J0 && !this.f2 && (!(this.c2 == 0 && this.A2) && (this.S2 || this.T2)));
        if (z4 && this.A2 && this.r1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.y0()) {
                z2 = true;
                n12Var.h = z2;
                n12Var.i = (z4 || !this.K0 || this.z2 == null) ? false : true;
            }
        }
        z2 = false;
        n12Var.h = z2;
        n12Var.i = (z4 || !this.K0 || this.z2 == null) ? false : true;
    }

    public final void b1(e eVar) {
        if ((eVar instanceof wu1) && gd2.V(((wu1) eVar).e)) {
            new j41(this.B2, this.a).f(gg7.w1(this.Q2).r4.z1.f(), new ay1(this, eVar, (byte) 6)).j();
        }
    }

    @Override // tz
    public final void c() {
        c0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            ata ataVar = this.U3;
            if (ataVar != null) {
                ataVar.d();
            }
            AnimatorSet animatorSet2 = this.V3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.y = null;
            this.H = (byte) 0;
        }
    }

    public final void c0() {
        g12 g12Var;
        if (this.H == 1) {
            uz uzVar = this.i3;
            float f = uzVar.t;
            ata ataVar = this.U3;
            if (ataVar != null) {
                this.U3 = null;
                ataVar.d();
            }
            AnimatorSet animatorSet = this.V3;
            if (animatorSet != null) {
                this.V3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            a12 a12Var = this.T3;
            a12Var.getClass();
            a12Var.a(this, valueOf);
            this.H = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            qo1 qo1Var = this.W3;
            this.W3 = null;
            if (qo1Var != null) {
                qo1Var.run();
            }
            this.E2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.X3;
            if (valueAnimator != null) {
                this.X3 = null;
                valueAnimator.cancel();
            }
            if (f <= 0.0f || (g12Var = this.K1) == null) {
                uzVar.t = 0.0f;
                g12 g12Var2 = this.K1;
                if (g12Var2 != null) {
                    g12Var2.setTranslationY(0.0f);
                    return;
                }
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
            ofFloat.addUpdateListener(new tl(this, g12Var, (byte) 7));
            ofFloat.addListener(new w5((Object) this, (Object) g12Var, (byte) 15));
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(t43.f);
            this.X3 = ofFloat;
            ofFloat.start();
        }
    }

    public final boolean c1(boolean z, boolean z2) {
        s02 s02Var;
        float f;
        int i;
        g12 g12Var;
        this.w0.a(z, true);
        p02 p02Var = this.P1;
        if (z == (p02Var.getTag() != null)) {
            return false;
        }
        AnimatorSet animatorSet = this.Y1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        p02Var.setTag(z ? 1 : null);
        s02 s02Var2 = this.Q1;
        if (s02Var2.getEditText().isFocused()) {
            j(s02Var2.getEditText());
        }
        s02Var2.m(true);
        this.b2.m(true);
        k42 k42Var = this.l2;
        p02 p02Var2 = this.E2;
        p02 p02Var3 = this.T1;
        if (z) {
            if (!this.R0) {
                p02Var.setVisibility(0);
            }
            p02Var3.setVisibility(0);
        } else if (this.e2 && !k42Var.f) {
            p02Var2.setVisibility(0);
        }
        g12 g12Var2 = this.K1;
        boolean z3 = (g12Var2 == this.s1 || g12Var2 == this.z1) && this.k1;
        o02 o02Var = this.a2;
        r02 r02Var = this.O1;
        w02 w02Var = this.U1;
        if (z2) {
            this.Y1 = new AnimatorSet();
            if (z3) {
                o02Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(p02Var, (Property<p02, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(r02Var, (Property<r02, Float>) property, (!z || z3) ? 0.0f : 1.0f));
            if (!z || z3) {
                s02Var = s02Var2;
            } else {
                r02Var.setVisibility(0);
                s02Var = s02Var2;
                arrayList.add(ObjectAnimator.ofFloat(r02Var, (Property<r02, Float>) View.TRANSLATION_Y, 0.0f));
            }
            arrayList.add(ObjectAnimator.ofFloat(o02Var, (Property<o02, Float>) property, (z && z3) ? 1.0f : 0.0f));
            Property property2 = View.SCALE_X;
            arrayList.add(ObjectAnimator.ofFloat(p02Var3, (Property<p02, Float>) property2, z ? 1.0f : 0.2f));
            Property property3 = View.SCALE_Y;
            arrayList.add(ObjectAnimator.ofFloat(p02Var3, (Property<p02, Float>) property3, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(p02Var3, (Property<p02, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(w02Var, (Property<w02, Float>) property2, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(w02Var, (Property<w02, Float>) property3, z ? 1.0f : 0.2f));
            if (k42Var.f) {
                arrayList.add(ObjectAnimator.ofFloat(p02Var, (Property<p02, Float>) View.TRANSLATION_Y, z ? 0.0f : pm.M(48.0f)));
            } else if (this.e2) {
                arrayList.add(ObjectAnimator.ofFloat(p02Var2, (Property<p02, Float>) View.TRANSLATION_Y, z ? pm.M(36.0f) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(p02Var2, (Property<p02, Float>) property, z ? 0.0f : 1.0f));
            }
            byte b = 3;
            if (z3) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new zz1(this, b));
                arrayList.add(ofFloat);
            }
            this.Y1.playTogether(arrayList);
            this.Y1.setInterpolator(new DecelerateInterpolator());
            this.Y1.setDuration(180L);
            this.Y1.addListener(new z5(this, z, z3, b));
            this.Y1.start();
            i = 0;
        } else {
            s02Var = s02Var2;
            p02Var.setAlpha(z ? 1.0f : 0.0f);
            r02Var.setAlpha((z && z3) ? 1.0f : 0.0f);
            if (!z || z3) {
                f = 0.0f;
                i = 0;
            } else {
                i = 0;
                r02Var.setVisibility(0);
                f = 0.0f;
                r02Var.setTranslationY(0.0f);
            }
            p02Var3.setScaleX(z ? 1.0f : 0.2f);
            p02Var3.setScaleY(z ? 1.0f : 0.2f);
            p02Var3.setAlpha(z ? 1.0f : f);
            o02Var.setVisibility((z && z3) ? i : 8);
            o02Var.setAlpha((z && z3) ? 1.0f : f);
            w02Var.setScaleX(z ? 1.0f : 0.2f);
            w02Var.setScaleY(z ? 1.0f : 0.2f);
            if (k42Var.f) {
                p02Var.setTranslationY(z ? f : pm.M(48.0f));
            } else if (this.e2 && ((g12Var = this.K1) == null || g12Var.X())) {
                p02Var2.setTranslationY(z ? pm.M(84.0f) : f);
            }
            if (!z) {
                p02Var.setVisibility(4);
                p02Var3.setVisibility(4);
            }
            if (z3) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.K1.getSelectedItemsCount());
        }
        w02Var.g(i, z2);
        w02Var.i(e0() + this.K1.getSelectedItemsCount(), this.O2 != null ? 0L : gg7.w1(this.Q2).Q1(j0()), true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) s02Var.getLayoutParams();
        int max = Math.max(pm.M(48.0f), w02Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            s02Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override // tz
    public void d() {
        m12 m12Var = this.g3;
        if (m12Var == null || this.E4) {
            this.F4 = null;
            P0();
        } else {
            o1 o1Var = new o1(this, (byte) 17);
            this.F4 = o1Var;
            m12Var.x(o1Var);
        }
    }

    public final void d0(EditTextBoldCursor editTextBoldCursor, boolean z, int i) {
        if (this.Q) {
            return;
        }
        if (!editTextBoldCursor.isFocusable() || !editTextBoldCursor.isShown()) {
            if (i > 0) {
                pm.i3(new vs1((Object) this, (Object) editTextBoldCursor, z, i, (byte) 1), 50L);
                return;
            } else {
                this.D2 = false;
                return;
            }
        }
        u(true, false);
        editTextBoldCursor.requestFocus();
        if (z) {
            pm.h3(new ay1(this, editTextBoldCursor, (byte) 7));
        }
    }

    public final void d1(g12 g12Var) {
        long j = this.i2;
        c82 c82Var = this.X0;
        if (g12Var == c82Var) {
            j = c82Var.O;
        } else if (g12Var == this.s1) {
            j = 1;
        } else if (g12Var == this.u1) {
            j = 3;
        } else if (g12Var == this.y1) {
            j = 4;
        } else if (g12Var == this.t1) {
            j = 5;
        } else if (g12Var == this.x1) {
            j = 6;
        } else if (g12Var == this.v1) {
            j = 9;
        } else if (g12Var == this.A1) {
            j = 10;
        } else if (g12Var == this.B1) {
            j = 11;
        } else if (g12Var == this.w1) {
            j = 12;
        } else if (g12Var == this.C1) {
            j = 14;
        } else if (g12Var == this.D1) {
            j = 13;
        } else if (g12Var == this.E1) {
            j = 16;
        } else if (g12Var == this.F1) {
            j = 17;
        }
        e1(g12Var, j, true);
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ws7.V0 && i != ws7.f5 && i != ws7.H1) {
            if (i == ws7.o5) {
                this.O0 = gg7.w1(zhf.w0).J0();
            }
        } else {
            l12 l12Var = this.H2;
            if (l12Var != null) {
                l12Var.f();
            }
        }
    }

    @Override // tz, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        u02 u02Var;
        s02 s02Var;
        if (this.K1.x() || this.Q) {
            return;
        }
        g12 g12Var = this.K1;
        j42 j42Var = this.F1;
        byte b = 0;
        boolean z = (g12Var != j42Var || j42Var == null || j42Var.c0 || j42Var.d1 == null) ? false : true;
        this.G1 = z;
        if (!z && (s02Var = this.Q1) != null) {
            j(s02Var.getEditText());
        }
        if (!this.G1 && (u02Var = this.b2) != null) {
            j(u02Var.getEditText());
        }
        e eVar = this.n1;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        boolean z2 = this.I4;
        byte b2 = 14;
        wue wueVar = this.a;
        if (z2 || eVar == null || this.K1.getSelectedItemsCount() <= 0 || this.J0) {
            int i = 0;
            while (true) {
                g12[] g12VarArr = this.I1;
                if (i >= g12VarArr.length) {
                    break;
                }
                g12 g12Var2 = g12VarArr[i];
                if (g12Var2 != null && this.K1 != g12Var2) {
                    g12Var2.x();
                }
                i++;
            }
            pm.t3(this, en2.p(ave.u0(ave.U6, wueVar), 0), true, new yz1(this, b2));
            if (eVar != null) {
                pm.q3(this, eVar.isLightStatusBar());
            }
            this.l3 = false;
            super.dismiss();
            this.I4 = false;
            return;
        }
        if (this.G4) {
            return;
        }
        this.G4 = true;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, eVar.getParentActivity());
        String M0 = rf6.M0(2131751322, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131751323, null);
        alertDialog$Builder.j(rf6.M0(2131751329, null), new yz1(this, b));
        byte b3 = 3;
        alertDialog$Builder.g(rf6.M0(2131752532, null), new yz1(this, b3));
        bfVar.setOnCancelListener(new kt0(this, b3));
        bfVar.R = new n1(this, b2);
        this.H4 = bfVar;
        bfVar.show();
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            bwe.X(textView, ave.k7, wueVar);
        }
    }

    public final int e0() {
        d87 d87Var;
        b87 b87Var;
        e eVar = this.n1;
        if (!(eVar instanceof wu1) || (d87Var = ((wu1) eVar).C5) == null || (b87Var = d87Var.b) == null) {
            return 0;
        }
        return b87Var.g.size();
    }

    public final void e1(g12 g12Var, long j, boolean z) {
        x52 x52Var;
        x52 x52Var2;
        int i;
        s12 s12Var = this;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (s12Var.C2 == null && s12Var.L1 == null && s12Var.Y1 == null) {
            g12 g12Var2 = s12Var.K1;
            if (g12Var2 == g12Var) {
                g12Var2.V();
                return;
            }
            i72 i72Var = s12Var.w1;
            e eVar = s12Var.n1;
            if (g12Var == i72Var && !zhf.h(s12Var.Q2).p()) {
                new gq8(eVar, 39, false).show();
                return;
            }
            s12Var.z0.a(j == 1, z);
            s12Var.B0.c(Long.valueOf(j), z);
            s12Var.K2 = false;
            s12Var.I2 = false;
            s12Var.M2 = 0.0f;
            s12Var.L2.setVisibility(8);
            RadialProgressView radialProgressView = s12Var.J2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            p02 p02Var = s12Var.E2;
            p02Var.setAlpha(1.0f);
            p02Var.setTranslationY(s12Var.M2);
            int i2 = 0;
            while (true) {
                LongSparseArray longSparseArray = s12Var.J1;
                if (i2 >= longSparseArray.size()) {
                    break;
                }
                ((m22) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
                i2++;
            }
            s12Var.i2 = j;
            q02 q02Var = s12Var.F2;
            int childCount = q02Var.getChildCount();
            int i3 = 0;
            while (i3 < childCount) {
                View childAt = q02Var.getChildAt(i3);
                float f2 = f;
                if (childAt instanceof i12) {
                    ((i12) childAt).b(true);
                } else if (childAt instanceof h12) {
                    ((h12) childAt).a(true);
                }
                i3++;
                f = f2;
            }
            float f3 = f;
            s12Var.L1 = g12Var;
            poa poaVar = s12Var.k2;
            if (poaVar != null) {
                poaVar.x(false);
            }
            k42 k42Var = s12Var.l2;
            if (k42Var.d == f3) {
                s12Var.p1(s12Var.L1);
            }
            boolean z2 = s12Var.L1.r() != 0;
            if (k42Var.g != z2) {
                k42Var.g = z2;
                k42Var.a();
            }
            s12Var.R();
            s12Var.K1.C();
            g12 g12Var3 = s12Var.L1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.s1;
            if (g12Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            s12Var.L1.T(s12Var.K1);
            s12Var.L1.setVisibility(0);
            s12Var.A(s12Var.L1);
            s12Var.I();
            if (g12Var.getParent() != null) {
                s12Var.d.removeView(s12Var.L1);
            }
            int indexOfChild = s12Var.d.indexOfChild(s12Var.K1);
            if (s12Var.L1.getParent() != s12Var.d) {
                O0(s12Var.L1);
                c12 c12Var = s12Var.d;
                g12 g12Var4 = s12Var.L1;
                if (g12Var4 != s12Var.x1) {
                    indexOfChild++;
                }
                c12Var.addView(g12Var4, indexOfChild, g2i.c(-1.0f, -1));
            }
            is0 is0Var = new is0(s12Var, (byte) 7);
            g12 g12Var5 = s12Var.K1;
            boolean z3 = g12Var5 instanceof k62;
            a12 a12Var = s12Var.m1;
            if (z3 || (s12Var.L1 instanceof k62)) {
                int max = Math.max(s12Var.L1.getWidth(), s12Var.K1.getWidth());
                g12 g12Var6 = s12Var.L1;
                if (g12Var6 instanceof k62) {
                    g12Var6.setTranslationX(max);
                    g12 g12Var7 = s12Var.K1;
                    if ((g12Var7 instanceof ChatAttachAlertPhotoLayout) && (x52Var2 = ((ChatAttachAlertPhotoLayout) g12Var7).h0) != null) {
                        x52Var2.setVisibility(4);
                    }
                } else {
                    s12Var.K1.setTranslationX(-max);
                    g12 g12Var8 = s12Var.L1;
                    if (g12Var8 == chatAttachAlertPhotoLayout && (x52Var = ((ChatAttachAlertPhotoLayout) g12Var8).h0) != null) {
                        x52Var.setVisibility(0);
                    }
                }
                s12Var.L1.setAlpha(1.0f);
                s12Var.K1.setAlpha(1.0f);
                g12 g12Var9 = s12Var.K1;
                if (z) {
                    a12Var.getClass();
                    a12Var.a(g12Var9, valueOf);
                    s12Var.d.getViewTreeObserver().addOnPreDrawListener(new sg1(s12Var, g12Var, is0Var, (byte) 1));
                } else {
                    g12Var9.D(1.0f);
                    s12Var.L1.D(1.0f);
                    s12Var.K1.u();
                    s12Var.L1.u();
                    s12Var.d.invalidate();
                    g12 g12Var10 = s12Var.K1;
                    Float valueOf2 = Float.valueOf(1.0f);
                    a12Var.getClass();
                    a12Var.a(g12Var10, valueOf2);
                    is0Var.run();
                }
            } else if (z) {
                AnimatorSet animatorSet = s12Var.s2;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    s12Var.s2 = null;
                }
                s12Var.V0 = false;
                if (k42Var.f) {
                    k42Var.f = false;
                    s12Var.x0.a(false, true);
                    if (s12Var.e2 && s12Var.P1.getTag() == null) {
                        p02Var.setVisibility(0);
                    }
                    if (eVar != null) {
                        pm.q3(s12Var, eVar.isLightStatusBar());
                    }
                }
                s12Var.S();
                uz uzVar = s12Var.i3;
                uzVar.p = Math.max(uzVar.k[0], f3);
                uzVar.q = uzVar.u;
                uzVar.n = f3;
                uzVar.o = f3;
                uzVar.m = true;
                s12Var.L1.setAlpha(f3);
                g12 g12Var11 = s12Var.K1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat(s12Var.K1, a12Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(k42Var, k42.i, k42Var.d, 0.0f));
                animatorSet2.setDuration(180L);
                animatorSet2.setInterpolator(t43.f);
                s12Var = this;
                animatorSet2.addListener(new z02(s12Var, uzVar, is0Var, g12Var11, (byte) 0));
                s12Var.C2 = animatorSet2;
                g12 g12Var12 = s12Var.K1;
                a12Var.getClass();
                a12Var.a(g12Var12, valueOf);
                animatorSet2.start();
            } else {
                g12Var5.setAlpha(f3);
                is0Var.run();
                s12Var.u1();
                s12Var.d.invalidate();
            }
            a aVar = s12Var.j2;
            if (aVar != null) {
                boolean z4 = g12Var instanceof m22;
                m22 m22Var = z4 ? (m22) g12Var : null;
                if (m22Var == null || !m22Var.l0) {
                    i = 0;
                    if (s12Var.o3) {
                        s12Var.o3 = false;
                        s12Var.e1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        s12Var.v1();
                        s12Var.A0();
                    }
                } else {
                    int customActionBarColorKey = m22Var.getCustomActionBarColorKey();
                    wue wueVar = s12Var.a;
                    int u0 = customActionBarColorKey >= 0 ? ave.u0(customActionBarColorKey, wueVar) : m22Var.getCustomActionBarBackground();
                    boolean z5 = m22Var.o0;
                    s12Var.e1 = z5;
                    s12Var.p3 = u0;
                    s12Var.o3 = true;
                    xw0 xw0Var = new xw0();
                    xw0Var.n((SparseIntArray) xw0Var.b, z5 ? u0 : 0, wueVar);
                    xw0Var.n((SparseIntArray) xw0Var.c, z5 ? u0 : 0, wueVar);
                    aVar.updateColors();
                    xw0Var.j(aVar, 1.0f);
                    aVar.invalidate();
                    if (poaVar != null) {
                        int b = xw0Var.b(ave.A6);
                        poaVar.setTitleColor(b);
                        i = 0;
                        poaVar.d0(b, false);
                        poaVar.c0(xw0Var.b(ave.o8), false);
                        poaVar.h0();
                    } else {
                        i = 0;
                    }
                    s12Var.L(u0);
                }
                aVar.setForcedMenuWidth((j == 1 || j == 6 || j == 17 || z4) ? pm.M(46.0f) : j == 4 ? pm.M(84.0f) : i);
            }
        }
    }

    public final View[] f0() {
        p02 p02Var;
        p02 p02Var2;
        p02 p02Var3;
        xo xoVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.s3;
        if (viewArr != null || (p02Var = this.P1) == null || (p02Var2 = this.T1) == null || (p02Var3 = this.E2) == null || (xoVar = this.L2) == null || (radialProgressView = this.J2) == null) {
            return viewArr;
        }
        View[] viewArr2 = {p02Var, p02Var2, p02Var3, xoVar, radialProgressView};
        this.s3 = viewArr2;
        return viewArr2;
    }

    public final void f1(boolean z, Boolean bool) {
        s12 s12Var;
        if (this.v1 == null) {
            s12Var = this;
            i72 i72Var = new i72(s12Var, getContext(), false, this.a, bool);
            s12Var.v1 = i72Var;
            s12Var.I1[1] = i72Var;
            i72Var.setDelegate(new yz1(s12Var, (byte) 18));
        } else {
            s12Var = this;
        }
        s12Var.e1(s12Var.v1, 9L, z);
    }

    @Override // tz
    public final boolean g(Rect rect) {
        e eVar = this.n1;
        View fragmentView = eVar != null ? eVar.getFragmentView() : null;
        if (fragmentView == null || !fragmentView.isAttachedToWindow() || fragmentView.getWidth() <= 0) {
            return false;
        }
        int[] iArr = this.P3;
        fragmentView.getLocationOnScreen(iArr);
        View view = this.b;
        if (view.getWidth() <= 0) {
            view = fragmentView.getRootView();
        }
        int[] iArr2 = this.Q3;
        view.getLocationOnScreen(iArr2);
        int i = iArr[0] - iArr2[0];
        rect.set(i, 0, fragmentView.getWidth() + i, view.getHeight());
        return true;
    }

    public final iqb g0() {
        e eVar = this.n1;
        return eVar instanceof wu1 ? ((wu1) eVar).e : gg7.w1(this.Q2).O0(Long.valueOf(-this.d1));
    }

    public final void g1(int i) {
        o12 o12Var = this.r3;
        int i2 = o12Var.c - i;
        if (i2 > 0) {
            g12 g12Var = this.K1;
            RecyclerView keyboardList = g12Var != null ? g12Var.getKeyboardList() : null;
            if (keyboardList != null && keyboardList.isShown() && keyboardList.getLayoutManager() != null) {
                i2 = Math.min(i2, Math.max(0, keyboardList.canScrollVertically(1) ? (keyboardList.computeVerticalScrollRange() - keyboardList.computeVerticalScrollOffset()) - keyboardList.computeVerticalScrollExtent() : 0));
            }
            if (i2 > 0) {
                o12Var.c -= i2;
                this.d.requestLayout();
            }
        }
    }

    @Override // tz
    public final ArrayList h() {
        ArrayList<dwe> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            g12[] g12VarArr = this.I1;
            if (i >= g12VarArr.length) {
                arrayList.add(new dwe(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.c5));
                return arrayList;
            }
            g12 g12Var = g12VarArr[i];
            if (g12Var != null && (themeDescriptions = g12Var.getThemeDescriptions()) != null) {
                arrayList.addAll(themeDescriptions);
            }
            i++;
        }
    }

    public final float h0() {
        return r3.getMeasuredHeight() - ((1.0f - this.P1.getAlpha()) * (r3.getMeasuredHeight() - pm.M(84.0f)));
    }

    public final void h1(boolean z) {
        this.y3 = false;
        g12 g12Var = this.x3;
        if (g12Var != null) {
            this.x3 = null;
            g12Var.G();
        }
        g12 g12Var2 = this.K1;
        if (g12Var2 == null) {
            return;
        }
        this.x3 = g12Var2;
        o12 o12Var = this.r3;
        int i = o12Var.a;
        int i2 = this.e0;
        if (i2 < 0) {
            i2 = this.W.g;
        }
        this.z3 = Math.max(i, Math.max(0, i2 - this.W.e));
        this.A3 = o12Var.a;
        this.B3 = z;
        if ((this.K1 instanceof m22) && !this.K2) {
            this.E2.setVisibility(z ? 8 : 0);
        }
        this.x3.H(z);
    }

    public final jw3 i0() {
        g12 g12Var;
        return (this.k1 && ((g12Var = this.K1) == this.s1 || g12Var == this.z1)) ? this.b2 : this.Q1;
    }

    public final void i1() {
        g12 g12Var;
        int i;
        if (this.Q1 == null || this.b2 == null || (g12Var = this.K1) == null) {
            return;
        }
        if (g12Var.getOwnEmojiPanelView() != null) {
            i = this.K1.q() ? this.K1.getOwnEmojiPadding() : 0;
        } else {
            jw3 i0 = i0();
            int emojiPadding = i0.e ? i0.getEmojiPadding() : 0;
            if (i0.Q) {
                this.t3 = true;
            }
            i = emojiPadding;
        }
        kz kzVar = this.K;
        if (i <= 0) {
            if (kzVar.w == 0 || this.u3) {
                return;
            }
            this.u3 = true;
            kzVar.i(this.t3 && !this.J);
            return;
        }
        this.t3 = false;
        if (kzVar.w != i || kzVar.s == 1 || this.u3) {
            this.u3 = false;
            kzVar.g(i);
            s0(q0());
        }
    }

    public final long j0() {
        e eVar = this.n1;
        return eVar instanceof wu1 ? ((wu1) eVar).a() : this.d1;
    }

    public final int k0() {
        o02 o02Var;
        int N0 = N0() + pm.M(7.0f);
        return (!this.k1 || (o02Var = this.a2) == null || o02Var.getVisibility() != 0 || o02Var.getAlpha() <= 0.0f) ? N0 : pm.Y1(o02Var.getAlpha(), N0, o02Var.getMeasuredHeight() + pm.M(11.0f) + pm.M(1.0f) + l0());
    }

    public final void k1(boolean z, boolean z2) {
        g12 g12Var;
        this.x0.a(z, z2);
        k42 k42Var = this.l2;
        if (z != k42Var.f) {
            k42Var.f = z;
            AnimatorSet animatorSet = this.s2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.s2 = null;
            }
            p02 p02Var = this.E2;
            if (!z && this.e2 && this.P1.getTag() == null) {
                p02Var.setVisibility(0);
            }
            e eVar = this.n1;
            if (eVar != null) {
                if (z) {
                    pm.q3(this, en2.h(ave.u0(this.k3 ? ave.ch : ave.b5, this.a)) > 0.699999988079071d);
                } else {
                    pm.q3(this, eVar.isLightStatusBar());
                }
            }
            if (!z2) {
                if (z && this.e2 && ((g12Var = this.K1) == null || g12Var.X())) {
                    p02Var.setVisibility(4);
                }
                k42Var.b(z ? 1.0f : 0.0f);
                return;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.s2 = animatorSet2;
            animatorSet2.setDuration((long) (Math.abs((z ? 1.0f : 0.0f) - k42Var.d) * 180.0f));
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(k42Var, k42.i, z ? 1.0f : 0.0f));
            this.s2.playTogether(arrayList);
            this.s2.addListener(new a8((Object) this, z, (byte) 14));
            this.s2.setInterpolator(t43.g);
            this.s2.setDuration(220L);
            this.s2.start();
        }
    }

    public final int l0() {
        return (pm.M(6.0f) + (pm.M(23.0f) + ((N0() / 2) - pm.M(1.0f)))) - pm.M(11.0f);
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.S1;
        s02 s02Var = this.Q1;
        s02Var.getLocationOnScreen(iArr);
        if (this.J4 != null) {
            g12 g12Var = this.K1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if ((g12Var == chatAttachAlertPhotoLayout || g12Var == this.z1) && this.k1) {
                o02 o02Var = this.a2;
                alpha = (o02Var.getAlpha() * o02Var.getMeasuredHeight()) + (o02Var.getY() - this.J4.getTop());
            } else {
                alpha = (-s02Var.getHeight()) - this.r3.a;
            }
            if (Math.abs(this.J4.getTranslationY() - alpha) > 0.5f) {
                this.J4.setTranslationY(alpha);
                this.J4.invalidate();
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.l0();
                }
            }
        }
        P();
    }

    public final yoa m0() {
        if (this.d == null) {
            return null;
        }
        if (this.n2 == null) {
            yoa yoaVar = new yoa(getContext());
            this.n2 = yoaVar;
            this.d.addView(yoaVar, g2i.c(-1.0f, -1));
        }
        return this.n2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        if (r6.f2 == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        if (r6.A2 == false) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1(int i) {
        if (this.C2 == null) {
            int selectedItemsCount = this.K1.getSelectedItemsCount();
            w02 w02Var = this.U1;
            if (selectedItemsCount == 0) {
                w02Var.g(0, i != 0);
                c1(false, i != 0);
            } else {
                if (c1(true, i != 0) || i == 0) {
                    w02Var.g(selectedItemsCount, i != 0);
                    w02Var.a();
                } else {
                    w02Var.g(selectedItemsCount, true);
                    w02Var.a();
                }
            }
            this.K1.N(selectedItemsCount);
            N(i != 0);
            if (this.K1 == this.s1 && ((this.n1 instanceof wu1) || this.c2 != 0 || this.f2)) {
                if (selectedItemsCount == 0) {
                    if (!this.A2) {
                        if (this.c2 == 0) {
                        }
                    }
                    this.A2 = (selectedItemsCount == 0 && this.c2 == 0 && !this.f2) ? false : true;
                }
            }
            D(true);
            r1(i != 0);
            z77 z77Var = this.O2;
            long Q1 = (z77Var == null || z77Var.F5()) ? gg7.w1(this.Q2).Q1(j0()) : 0L;
            g12 g12Var = this.K1;
            w02Var.i(e0() + (g12Var != null ? g12Var.getSelectedItemsCount() : 0), Q1, true);
            s02 s02Var = this.Q1;
            if (s02Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) s02Var.getLayoutParams();
                int max = Math.max(pm.M(48.0f), w02Var.l());
                if (marginLayoutParams.rightMargin != max) {
                    marginLayoutParams.rightMargin = max;
                    s02Var.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public final int n0(g12 g12Var) {
        int p0 = (p0() + g12Var.getButtonsHideOffset()) - pm.M(13.0f);
        return g12Var == this.s1 ? Math.min(p0, k0()) : p0;
    }

    public final void n1(float f) {
        int i = 0;
        while (i < 2) {
            jw3 jw3Var = i == 0 ? this.Q1 : this.b2;
            w34 emojiView = jw3Var != null ? jw3Var.getEmojiView() : null;
            if (emojiView != null && emojiView.getVisibility() == 0) {
                float top = f <= ((float) this.W.e) ? r2 - emojiView.getTop() : Math.max(0.0f, (this.d.getHeight() - f) - emojiView.getTop());
                if (emojiView.getTranslationY() != top) {
                    emojiView.setTranslationY(top);
                    this.d.invalidate();
                }
            }
            i++;
        }
    }

    public final int o0() {
        boolean z = this.k3;
        wue wueVar = this.a;
        if (z) {
            return ave.u0(ave.ch, wueVar);
        }
        boolean a = wueVar != null ? wueVar.a() : ave.I.o();
        Iterator it = this.B0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            ja6 ja6Var = (ja6) it.next();
            long longValue = ((Long) ja6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += ja6Var.c();
            }
        }
        return en2.f(o3i.a(f, 0.0f, 1.0f), ave.u0(ave.b5, wueVar), ave.u0(a ? ave.U6 : ave.c5, wueVar));
    }

    public final void o1() {
        p35 p35Var = this.g1;
        if (p35Var != null) {
            p35Var.updateColors();
            p35Var.invalidateSelf();
        }
        p35 p35Var2 = this.f1;
        if (p35Var2 != null) {
            p35Var2.updateColors();
            p35Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j1;
            if (i >= arrayList.size()) {
                return;
            }
            ((p35) arrayList.get(i)).updateColors();
            ((p35) arrayList.get(i)).invalidateSelf();
            i++;
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        poa poaVar;
        if (this.W0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
                return;
            }
            return;
        }
        if (this.m2 && (poaVar = this.k2) != null && poaVar.S()) {
            return;
        }
        a aVar = this.j2;
        if (aVar.r0) {
            aVar.t(true);
            return;
        }
        if (this.K1.s()) {
            return;
        }
        if (i0() == null || !i0().e) {
            super.onBackPressed();
        } else {
            i0().m(true);
        }
    }

    @Override // tz, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.n1;
        if (eVar != null) {
            pm.q3(this, eVar.isLightStatusBar());
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.K1.O(i)) {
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
            ((LaunchActivity) context).D0.add(this.W0);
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
            ((LaunchActivity) context).D0.remove(this.W0);
        }
    }

    public final int p0() {
        o02 o02Var = this.a2;
        return r0 + (o02Var != null ? (int) (o02Var.getAlpha() * o02Var.getMeasuredHeight()) : 0);
    }

    public final void p1(g12 g12Var) {
        poa poaVar;
        boolean z = g12Var == null || g12Var.a0();
        k42 k42Var = this.l2;
        if (k42Var != null && k42Var.h != z) {
            k42Var.h = z;
            k42Var.a();
        }
        if (this.m2 != z) {
            this.m2 = z;
            if (!z && (poaVar = this.k2) != null) {
                poaVar.x(false);
            }
            this.j2.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b4  */
    @Override // tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        float c;
        c12 c12Var;
        float a;
        int i;
        int i2;
        if (this.d == null || f0() == null || this.K1 == null) {
            return;
        }
        kz kzVar = this.K;
        la4 la4Var = kzVar.a;
        kkf kkfVar = kzVar.d;
        float f = (la4Var.h && kzVar.s != 1 && this.W.g == 0) ? kkfVar.d.a : kzVar.w;
        boolean z = this.Z;
        int i3 = this.e0;
        if (z) {
            if (i3 < 0) {
                i3 = this.W.g;
            }
            float max = Math.max(i3, f);
            float f2 = this.a0;
            c = ((max - f2) * this.b0) + f2;
        } else if (i3 >= 0) {
            c = Math.max(i3, f);
        } else if (Build.VERSION.SDK_INT < 30) {
            c = kkfVar.d.a;
        } else {
            if (kzVar.H != null && kzVar.K > 0) {
                float f3 = this.W.g;
                float f4 = kzVar.J;
                if (f3 < f4) {
                    c = Math.max(f4, Math.min(kzVar.w, kkfVar.d.a));
                }
            }
            c = kzVar.c();
        }
        this.d0 = c;
        int max2 = Math.max(0, Math.round(c) - this.W.e);
        E(max2);
        n1(c);
        l1();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null && this.K1 == chatAttachAlertPhotoLayout) {
            chatAttachAlertPhotoLayout.l0();
        }
        int max3 = Math.max(0, q0() - this.W.e);
        o12 o12Var = this.r3;
        boolean z2 = o12Var.e == 0 && max3 > 0;
        o12Var.e = max3;
        g12 g12Var = this.K1;
        RecyclerView keyboardList = (max3 <= 0 || !H(g12Var)) ? null : g12Var.getKeyboardList();
        RecyclerView recyclerView = this.M3;
        if (recyclerView != keyboardList) {
            x xVar = this.N3;
            if (recyclerView != null) {
                recyclerView.w0(xVar);
            }
            this.M3 = keyboardList;
            if (keyboardList != null) {
                keyboardList.l(xVar);
            }
        }
        if (z2 && this.H3 == null && !this.V0 && this.L1 == null && this.C2 == null && H(g12Var)) {
            int currentItemTop = g12Var.getCurrentItemTop();
            int n0 = n0(g12Var);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > n0) {
                RecyclerView keyboardList2 = g12Var.getKeyboardList();
                keyboardList2.I0();
                this.H3 = keyboardList2;
                this.I3 = currentItemTop;
                this.J3 = n0;
                this.K3 = Math.max(1, max3 - max2);
                this.L3 = max2;
                this.G3 = false;
                t1();
                if (!k() && !kzVar.a.h && Math.abs(this.d0 - q0()) < 1.0f) {
                    int i4 = this.J3;
                    if (currentItemTop <= i4) {
                        this.H3 = null;
                    } else {
                        this.G3 = true;
                        keyboardList2.D0(currentItemTop - i4, ws7.Y3, t43.h);
                    }
                    if (this.x3 != null) {
                        if (!this.B3 || (i = this.z3) <= (i2 = this.A3)) {
                            int i5 = this.z3;
                            a = i5 > 0 ? o3i.a(max2 / i5, 0.0f, 1.0f) : w0() ? 1.0f : 0.0f;
                        } else {
                            a = o3i.a((max2 - i2) / (i - i2), 0.0f, 1.0f);
                        }
                        g12 g12Var2 = this.x3;
                        int i6 = this.e0;
                        if (i6 < 0) {
                            i6 = this.W.g;
                        }
                        g12Var2.F(a, Math.max(0, i6 - this.W.e) - o12Var.a);
                    }
                    int q0 = q0();
                    s0(q0);
                    if (this.y3 && (c12Var = this.d) != null && !c12Var.isLayoutRequested()) {
                        this.d.requestLayout();
                    }
                    if (!k() || Math.abs(c - q0) >= 1.0f) {
                    }
                    s0(q0);
                    if (kzVar.w == 0) {
                        boolean z3 = this.u3;
                        jw3 jw3Var = this.b2;
                        jw3 jw3Var2 = this.Q1;
                        if (z3) {
                            if (jw3Var2 != null) {
                                jw3Var2.e();
                            }
                            if (jw3Var != null) {
                                jw3Var.e();
                            }
                        }
                        int i7 = 0;
                        while (i7 < 2) {
                            jw3 jw3Var3 = i7 == 0 ? jw3Var2 : jw3Var;
                            if (jw3Var3 != null && jw3Var3.getEmojiView() != null && jw3Var3.getEmojiView().getVisibility() != 8 && !jw3Var3.e && !jw3Var3.Q) {
                                jw3Var3.k();
                                jw3Var3.getEmojiView().setTranslationY(0.0f);
                            }
                            i7++;
                        }
                    }
                    g1(q0);
                    if (this.J) {
                        int i8 = o12Var.d;
                        int i9 = this.W.g;
                        if (i8 != i9) {
                            o12Var.d = i9;
                            this.d.requestLayout();
                            if ((this.K1 instanceof m22) && !this.K2) {
                                int i10 = 0;
                                while (true) {
                                    LongSparseArray longSparseArray = this.J1;
                                    if (i10 >= longSparseArray.size()) {
                                        break;
                                    }
                                    ((m22) longSparseArray.valueAt(i10)).setMeasureOffsetY(pm.M(84.0f));
                                    i10++;
                                }
                            }
                            g12 g12Var3 = this.K1;
                            if (g12Var3 != null) {
                                View findFocus = g12Var3.findFocus();
                                if (findFocus instanceof EditText) {
                                    findFocus.requestRectangleOnScreen(new Rect(0, 0, findFocus.getWidth(), findFocus.getHeight()), false);
                                }
                            }
                        }
                    }
                    g12 g12Var4 = this.x3;
                    if (g12Var4 != null) {
                        this.x3 = null;
                        g12Var4.G();
                        this.d.requestLayout();
                        return;
                    }
                    return;
                }
            }
        }
        RecyclerView recyclerView2 = this.H3;
        if (recyclerView2 != null && !this.G3) {
            if (g12Var != null && g12Var.getKeyboardList() == recyclerView2 && this.L1 == null && recyclerView2.K) {
                int currentItemTop2 = g12Var.getCurrentItemTop();
                if (currentItemTop2 != Integer.MAX_VALUE) {
                    if (max3 == 0) {
                        int i11 = this.J3;
                        if (currentItemTop2 <= i11) {
                            this.H3 = null;
                        } else {
                            this.G3 = true;
                            recyclerView2.D0(currentItemTop2 - i11, ws7.Y3, t43.h);
                        }
                    } else {
                        float a2 = o3i.a((max2 - this.L3) / this.K3, 0.0f, 1.0f);
                        int round = Math.round(pm.Y1(a2, this.I3, this.J3));
                        if (currentItemTop2 > round) {
                            recyclerView2.scrollBy(0, currentItemTop2 - round);
                        }
                        if (a2 >= 1.0f) {
                            this.H3 = null;
                        }
                    }
                }
            } else {
                this.H3 = null;
            }
        }
        if (this.x3 != null) {
        }
        int q02 = q0();
        s0(q02);
        if (this.y3) {
            this.d.requestLayout();
        }
        if (k()) {
        }
    }

    public final int q0() {
        int i = this.e0;
        if (i < 0) {
            i = this.W.g;
        }
        return Math.max(i, this.K.w);
    }

    public final void q1(g12 g12Var, int i) {
        int currentItemTop;
        g12 g12Var2;
        if (g12Var == null || (currentItemTop = g12Var.getCurrentItemTop()) == Integer.MAX_VALUE) {
            return;
        }
        boolean z = false;
        if (g12Var == this.K1) {
            this.b4 = currentItemTop;
            RecyclerView recyclerView = this.H3;
            if (recyclerView != null && (currentItemTop <= this.J3 || (this.G3 && recyclerView.getScrollState() == 0))) {
                this.H3 = null;
                this.G3 = false;
            }
            t1();
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) g12Var.getLayoutParams();
        int h = vp1.h(11.0f, layoutParams == null ? 0 : layoutParams.topMargin, currentItemTop);
        g12 g12Var3 = this.K1;
        char c = g12Var3 == g12Var ? (char) 0 : (char) 1;
        if ((g12Var3 instanceof k62) || (this.L1 instanceof k62)) {
            Object obj = this.C2;
            if ((obj instanceof ata) && ((ata) obj).f) {
                z = true;
            }
        }
        int[] iArr = this.i3.b;
        if (iArr[c] != h || z) {
            iArr[c] = h;
            this.d.invalidate();
        }
        if (i == 0 || g12Var != (g12Var2 = this.K1)) {
            return;
        }
        RecyclerView keyboardList = g12Var2 != null ? g12Var2.getKeyboardList() : null;
        if (keyboardList == null || keyboardList.getScrollState() == 0 || k() || this.r3.c <= q0()) {
            return;
        }
        g1(q0());
    }

    public final float r0(uz uzVar) {
        float N0 = N0() - ((r0 - pm.M(46.0f)) / 2.0f);
        return Math.max(N0, (uzVar.u - this.a2.getTop()) + pm.V1(pm.Y1(this.j4, pm.M(13.0f), l0()) + pm.M(9.0f), N0 - pm.M(1.0f), this.j4));
    }

    public final void r1(boolean z) {
        xk7 xk7Var;
        if (this.s1 == null || (xk7Var = this.u2) == null) {
            return;
        }
        boolean z2 = !ChatAttachAlertPhotoLayout.i0();
        xk7Var.e = z2;
        if (!z) {
            xk7Var.f.a(z2);
        }
        xk7Var.invalidateSelf();
        D(true);
    }

    public final void s0(int i) {
        o12 o12Var = this.r3;
        if (i > o12Var.c) {
            o12Var.c = i;
            c12 c12Var = this.d;
            if (c12Var != null) {
                c12Var.requestLayout();
            }
        }
    }

    public final void s1(boolean z) {
        g12 g12Var = this.s1;
        if (!z) {
            d1(g12Var);
            return;
        }
        if (this.Q0) {
            if (this.z1 == null) {
                Context context = getContext();
                wue wueVar = this.C0;
                if (wueVar == null) {
                    wueVar = this.a;
                }
                k62 k62Var = new k62(this, wueVar, context);
                k62Var.S = 0.0f;
                k62Var.T = 0.0f;
                k62Var.U = 0.0f;
                k62Var.V = 0.0f;
                k62Var.W = 0.0f;
                k62Var.a0 = 0.0f;
                k62Var.b0 = null;
                k62Var.c0 = false;
                k62Var.e0 = 0.0f;
                k62Var.i0 = false;
                k62Var.k0 = TLObject.FLAG_31;
                k62Var.l0 = false;
                s12 s12Var = k62Var.d;
                k62Var.m0 = !s12Var.o();
                k62Var.M = wueVar;
                k62Var.n = true;
                k62Var.setWillNotDraw(false);
                TextView textView = new TextView(context);
                k62Var.R = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = ave.d5;
                wue wueVar2 = k62Var.c;
                bwe.X(textView, i, wueVar2);
                textView.setText(rf6.M0(2131753911, null));
                textView.setTypeface(pm.o());
                textView.setCompoundDrawablePadding(pm.M(4.0f));
                textView.setPadding(0, 0, pm.M(10.0f), 0);
                textView.setAlpha(0.0f);
                pv pvVar = new pv(k62Var, context, wueVar2, (byte) 10);
                k62Var.N = pvVar;
                pvVar.setAdapter(new xs(k62Var, (byte) 4));
                l86 l86Var = new l86(1, false);
                k62Var.O = l86Var;
                pvVar.setLayoutManager(l86Var);
                pvVar.setClipChildren(false);
                pvVar.setClipToPadding(false);
                pvVar.setOverScrollMode(2);
                pvVar.setVerticalScrollBarEnabled(false);
                j62 j62Var = new j62(k62Var, context);
                k62Var.P = j62Var;
                j62Var.setClipToPadding(true);
                j62Var.setClipChildren(true);
                k62Var.addView(pvVar, g2i.c(-1.0f, -1));
                k62Var.setBlur3Capture(pvVar);
                k62Var.h0 = s12Var.s1;
                j62Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = k62Var.h0;
                j62Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                j62Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                j62Var.c();
                UndoView undoView = new UndoView(context, null, false, s12Var.C0);
                k62Var.Q = undoView;
                undoView.setEnterOffsetMargin(pm.M(32.0f));
                k62Var.addView(undoView, g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                k62Var.f0 = context.getResources().getDrawable(R.drawable.play_mini_video);
                this.z1 = k62Var;
                k62Var.bringToFront();
            }
            g12 g12Var2 = this.K1;
            k62 k62Var2 = this.z1;
            if (g12Var2 != k62Var2) {
                g12Var = k62Var2;
            }
            d1(g12Var);
        }
    }

    @Override // tz, android.app.Dialog
    public final void show() {
        super.show();
        this.P2 = false;
        D(true);
        F();
        if (this.o3) {
            this.o3 = false;
            this.e1 = false;
            a aVar = this.j2;
            aVar.updateColors();
            aVar.invalidate();
            v1();
            A0();
        }
    }

    public final void t0() {
        jw3 i0;
        this.O3 = true;
        I();
        c12 c12Var = this.d;
        View findFocus = c12Var != null ? c12Var.findFocus() : null;
        if (findFocus != null && this.J) {
            j(findFocus);
        }
        g12 g12Var = this.K1;
        if ((g12Var == null || !g12Var.m()) && (i0 = i0()) != null && i0.e) {
            i0.m(true);
        }
    }

    public final void t1() {
        boolean z;
        g12 g12Var = this.K1;
        if (g12Var == null || this.l2 == null || this.b4 == Integer.MAX_VALUE || this.i3.m) {
            return;
        }
        g12 g12Var2 = this.L1;
        if (g12Var2 == null || !((g12Var instanceof k62) || (g12Var2 instanceof k62))) {
            this.c4 = p0();
            if (this.H3 == null) {
                if (dd8.e(13.0f, p0(), this.b4) > this.K1.getButtonsHideOffset()) {
                    z = false;
                    this.V0 = z;
                    k1(z, true);
                }
            }
            z = true;
            this.V0 = z;
            k1(z, true);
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
    public final void u0() {
        s8d s8dVar;
        iqb iqbVar;
        boolean z;
        s12 s12Var;
        j44 j44Var;
        x52 x52Var;
        wv4 wv4Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        g12 g12Var;
        g12 g12Var2;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2;
        boolean isShowing = isShowing();
        k42 k42Var = this.l2;
        p02 p02Var = this.E2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = this.s1;
        if (!isShowing) {
            Object obj = this.C2;
            if (obj != null) {
                this.C2 = null;
                if (obj instanceof Animator) {
                    ((Animator) obj).cancel();
                } else if (obj instanceof ata) {
                    ((ata) obj).d();
                }
            }
            AnimatorSet animatorSet = this.s2;
            if (animatorSet != null) {
                this.s2 = null;
                animatorSet.cancel();
            }
            this.l4 = true;
            try {
                this.k4.a(false, false);
                this.l4 = false;
                ValueAnimator valueAnimator = this.D3;
                if (valueAnimator != null) {
                    this.D3 = null;
                    valueAnimator.cancel();
                }
                I();
                ata ataVar = this.U3;
                if (ataVar != null) {
                    this.U3 = null;
                    ataVar.d();
                }
                AnimatorSet animatorSet2 = this.V3;
                if (animatorSet2 != null) {
                    this.V3 = null;
                    animatorSet2.cancel();
                }
                g12 g12Var3 = this.L1;
                if (g12Var3 != null) {
                    this.L1 = null;
                    g12 g12Var4 = this.K1;
                    if (g12Var3 == chatAttachAlertPhotoLayout3) {
                        if (g12Var4 != null && g12Var4 != chatAttachAlertPhotoLayout3) {
                            Y(g12Var4);
                        }
                        this.K1 = chatAttachAlertPhotoLayout3;
                        this.v4 = true;
                    } else if (g12Var3 != g12Var4) {
                        Y(g12Var3);
                        if (this.K1 == chatAttachAlertPhotoLayout3) {
                            this.v4 = true;
                        }
                    }
                }
                g12 g12Var5 = this.K1;
                k62 k62Var = this.z1;
                if (g12Var5 == k62Var && k62Var != null) {
                    Y(k62Var);
                    this.K1 = chatAttachAlertPhotoLayout3;
                    this.v4 = true;
                }
                this.l1 = 0.0f;
                g12[] g12VarArr = {chatAttachAlertPhotoLayout3, this.z1};
                for (int i = 0; i < 2; i++) {
                    g12 g12Var6 = g12VarArr[i];
                    if (g12Var6 != null) {
                        g12Var6.setTranslationX(0.0f);
                        g12Var6.setTranslationY(0.0f);
                        g12Var6.setAlpha(1.0f);
                    }
                }
                R();
                poa poaVar = this.k2;
                if (poaVar != null) {
                    poaVar.x(false);
                }
                if (k42Var != null) {
                    k42Var.f = false;
                    k42Var.b(0.0f);
                    if (k42Var.e != 0.0f) {
                        k42Var.e = 0.0f;
                        k42Var.a();
                    }
                }
                this.x0.a(false, false);
                this.j4 = 0.0f;
                g12 g12Var7 = this.m4;
                this.m4 = null;
                if (g12Var7 != null) {
                    g12Var7.A(false);
                }
                this.n4 = null;
                this.o4 = null;
                this.p4 = (byte) 0;
                this.q4 = 0;
                if (this.e2 && p02Var != null) {
                    p02Var.setVisibility(0);
                }
                this.V0 = false;
                this.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                this.c4 = TLObject.FLAG_31;
                uz uzVar = this.i3;
                uzVar.m = false;
                uzVar.r = false;
                uzVar.n = 0.0f;
                uzVar.o = 0.0f;
                uzVar.s = 0.0f;
                uzVar.t = 0.0f;
                int[] iArr = uzVar.b;
                iArr[0] = 0;
                iArr[1] = 0;
                this.G4 = false;
                this.I4 = false;
                this.l3 = false;
                if (this.K1 == chatAttachAlertPhotoLayout3 && !this.v4) {
                    D(false);
                }
                Q0();
            } catch (Throwable th) {
                this.l4 = false;
                throw th;
            }
        }
        this.Z1 = 0L;
        this.U1.setEffect(0L);
        this.K2 = false;
        this.I2 = false;
        this.M2 = 0.0f;
        this.L2.setVisibility(8);
        RadialProgressView radialProgressView = this.J2;
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        p02Var.setAlpha(1.0f);
        p02Var.setTranslationY(0.0f);
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.J1;
            if (i2 >= longSparseArray.size()) {
                break;
            }
            ((m22) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
            i2++;
        }
        byte b = this.c2;
        e eVar = this.n1;
        if (b != 2) {
            if (eVar instanceof wu1) {
                wu1 wu1Var = (wu1) eVar;
                iqbVar = wu1Var.e;
                s8dVar = wu1Var.h();
            } else {
                long j = this.d1;
                int i3 = this.Q2;
                if (j >= 0) {
                    s8dVar = gg7.w1(i3).b2(Long.valueOf(this.d1));
                    iqbVar = null;
                } else if (j < 0) {
                    iqbVar = gg7.w1(i3).O0(Long.valueOf(-this.d1));
                    s8dVar = null;
                }
            }
            z = eVar instanceof wu1;
            if ((z && this.c2 != 2) || iqbVar != null || s8dVar != null) {
                if (iqbVar != null) {
                    this.S2 = gd2.p(iqbVar);
                    this.T2 = gd2.u(iqbVar);
                    this.U2 = gd2.o(iqbVar);
                    this.V2 = gd2.r(iqbVar);
                    this.W2 = !gd2.V(iqbVar) && gd2.r(iqbVar);
                    this.X2 = gd2.q(iqbVar);
                    this.R2 = gd2.l(iqbVar);
                } else {
                    this.V2 = iif.v(s8dVar) || iif.D(s8dVar);
                    this.W2 = !z || ((wu1) eVar).h == null;
                }
            }
            if (this.K0) {
                this.S2 = true;
                this.T2 = true;
            }
            if (this.Y2) {
                this.V2 = false;
                this.W2 = false;
            }
            s02 s02Var = this.Q1;
            if (z || this.c2 == 2) {
                s02Var.setVisibility(this.a1 ? 0 : 4);
            }
            boolean z3 = this.T2;
            boolean z4 = this.S2;
            boolean z5 = this.R2;
            s12Var = chatAttachAlertPhotoLayout3.d;
            j44Var = chatAttachAlertPhotoLayout3.W;
            boolean z6 = !z3 || z4;
            chatAttachAlertPhotoLayout3.K0 = z6;
            chatAttachAlertPhotoLayout3.L0 = z3;
            chatAttachAlertPhotoLayout3.M0 = z4;
            chatAttachAlertPhotoLayout3.O0 = z5;
            x52Var = chatAttachAlertPhotoLayout3.h0;
            if (x52Var != null) {
                x52Var.setAlpha(z6 ? 1.0f : 0.2f);
                chatAttachAlertPhotoLayout3.h0.setEnabled(chatAttachAlertPhotoLayout3.K0);
            }
            chatAttachAlertPhotoLayout3.r1 = cx4.a().d;
            chatAttachAlertPhotoLayout3.s1 = null;
            pm.r(chatAttachAlertPhotoLayout3.t1);
            if (!((s12Var.n1 instanceof wu1) && s12Var.g0() == null) && s12Var.c2 == 0) {
                yw4 yw4Var = chatAttachAlertPhotoLayout3.r1;
                chatAttachAlertPhotoLayout3.p1 = yw4Var != null ? yw4Var.e : null;
                if (chatAttachAlertPhotoLayout3.K0) {
                    j44Var.setText(rf6.M0(2131747716, null));
                    j44Var.a(0, 0, 0);
                } else {
                    iqb g0 = s12Var.g0();
                    j44Var.a(R.raw.media_forbidden, ws7.f2, ws7.f2);
                    if (gd2.P(7, g0)) {
                        j44Var.setText(rf6.M0(2131749202, null));
                    } else if (pm.F1(g0.banned_rights)) {
                        j44Var.setText(rf6.a0("AttachMediaRestrictedForever", null, 2131753908, new Object[0]));
                    } else {
                        j44Var.setText(rf6.a0("AttachMediaRestricted", null, 2131753909, rf6.v(g0.banned_rights.until_date)));
                    }
                }
            } else {
                yw4 yw4Var2 = chatAttachAlertPhotoLayout3.r1;
                chatAttachAlertPhotoLayout3.p1 = yw4Var2 == null ? null : chatAttachAlertPhotoLayout3.P0() ? yw4Var2.e : yw4Var2.f;
            }
            chatAttachAlertPhotoLayout3.k1 = chatAttachAlertPhotoLayout3.A0();
            chatAttachAlertPhotoLayout3.p0();
            if (!PhotoViewer.q0().W0()) {
                ((SparseArray) ChatAttachAlertPhotoLayout.Y1.b).clear();
            }
            chatAttachAlertPhotoLayout3.a1(false);
            chatAttachAlertPhotoLayout3.O.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.U.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.setText(rf6.M0(2131752162, null));
            chatAttachAlertPhotoLayout3.d.D(true);
            wv4Var = chatAttachAlertPhotoLayout3.p1;
            chatAttachAlertPhotoLayout3.o1 = wv4Var;
            if (wv4Var == null || chatAttachAlertPhotoLayout3.r1 != null) {
                chatAttachAlertPhotoLayout3.v1 = false;
                if (j44Var != null) {
                    j44Var.c();
                }
            }
            chatAttachAlertPhotoLayout3.U0();
            s02Var.m(true);
            this.b2.m(true);
            this.D2 = false;
            u(false, false);
            if (!this.S0 || this.T0) {
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                if (this.x1 == null) {
                    x42 x42Var = new x42(this, getContext(), this.a, (this.L0 || this.T0 || this.Y2) ? false : true);
                    this.x1 = x42Var;
                    this.I1[5] = x42Var;
                    v42 v42Var = this.y4;
                    if (v42Var != null) {
                        x42Var.setDelegate(v42Var);
                    } else {
                        x42Var.setDelegate(new yz1(this, (byte) 12));
                    }
                }
                this.i2 = 5L;
                g12Var = this.x1;
            } else if (this.R0) {
                L0(false);
                g12Var = this.y1;
                this.i2 = 4L;
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            } else {
                z77 z77Var = this.O2;
                if (z77Var != null) {
                    int i4 = this.N2;
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    if (i4 == -1) {
                        this.e2 = true;
                        if (z77Var.W3()) {
                            J0(false);
                            g12Var = this.u1;
                            this.i2 = 3L;
                        } else if (this.O2.i3()) {
                            L0(false);
                            g12Var = this.y1;
                            this.i2 = 4L;
                        } else {
                            this.i2 = 1L;
                        }
                    } else {
                        if (i4 == 2) {
                            J0(false);
                            g12Var = this.u1;
                            this.i2 = 3L;
                        } else if (i4 == 1) {
                            L0(false);
                            g12Var = this.y1;
                            this.i2 = 4L;
                        } else {
                            this.i2 = 1L;
                            g12Var = chatAttachAlertPhotoLayout;
                        }
                        this.e2 = false;
                    }
                } else {
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    this.e2 = this.c2 == 0 && !this.f2;
                    this.i2 = 1L;
                }
                g12Var = chatAttachAlertPhotoLayout;
            }
            p02Var.setVisibility(this.e2 ? 0 : 8);
            if (this.K1 == g12Var || this.v4) {
                R();
                g12Var2 = this.K1;
                if (g12Var2 != g12Var) {
                    this.d.removeView(g12Var2);
                    this.K1.C();
                    this.K1.setVisibility(8);
                    this.K1.B();
                }
                this.v4 = false;
                this.K1 = g12Var;
                this.M = true;
                if (g12Var.getParent() == null) {
                    O0(this.K1);
                    this.d.addView(this.K1, 0, g2i.c(-1.0f, -1));
                }
                g12Var.setAlpha(1.0f);
                g12Var.setVisibility(0);
                g12Var.T(null);
                g12Var.U();
                p1(g12Var);
                z2 = g12Var.r() != 0;
                if (k42Var.g != z2) {
                    k42Var.g = z2;
                    k42Var.a();
                }
                D(false);
                T0(this.k1, false);
                D(true);
            }
            this.C3 = j1(this.K1);
            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
            if (this.K1 != chatAttachAlertPhotoLayout2) {
                chatAttachAlertPhotoLayout2.setCheckCameraWhenShown(true);
            }
            m1(0);
            this.H2.f();
            i0().setText("");
            this.G2.g1(0, 1000000);
        }
        s8dVar = null;
        iqbVar = null;
        z = eVar instanceof wu1;
        if (z) {
            if (iqbVar != null) {
            }
            if (this.K0) {
            }
            if (this.Y2) {
            }
            s02 s02Var2 = this.Q1;
            if (z) {
            }
            s02Var2.setVisibility(this.a1 ? 0 : 4);
            boolean z32 = this.T2;
            boolean z42 = this.S2;
            boolean z52 = this.R2;
            s12Var = chatAttachAlertPhotoLayout3.d;
            j44Var = chatAttachAlertPhotoLayout3.W;
            if (z32) {
            }
            chatAttachAlertPhotoLayout3.K0 = z6;
            chatAttachAlertPhotoLayout3.L0 = z32;
            chatAttachAlertPhotoLayout3.M0 = z42;
            chatAttachAlertPhotoLayout3.O0 = z52;
            x52Var = chatAttachAlertPhotoLayout3.h0;
            if (x52Var != null) {
            }
            chatAttachAlertPhotoLayout3.r1 = cx4.a().d;
            chatAttachAlertPhotoLayout3.s1 = null;
            pm.r(chatAttachAlertPhotoLayout3.t1);
            if (s12Var.n1 instanceof wu1) {
            }
            yw4 yw4Var3 = chatAttachAlertPhotoLayout3.r1;
            chatAttachAlertPhotoLayout3.p1 = yw4Var3 != null ? yw4Var3.e : null;
            if (chatAttachAlertPhotoLayout3.K0) {
            }
            chatAttachAlertPhotoLayout3.k1 = chatAttachAlertPhotoLayout3.A0();
            chatAttachAlertPhotoLayout3.p0();
            if (!PhotoViewer.q0().W0()) {
            }
            chatAttachAlertPhotoLayout3.a1(false);
            chatAttachAlertPhotoLayout3.O.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.U.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.setText(rf6.M0(2131752162, null));
            chatAttachAlertPhotoLayout3.d.D(true);
            wv4Var = chatAttachAlertPhotoLayout3.p1;
            chatAttachAlertPhotoLayout3.o1 = wv4Var;
            if (wv4Var == null) {
            }
            chatAttachAlertPhotoLayout3.v1 = false;
            if (j44Var != null) {
            }
            chatAttachAlertPhotoLayout3.U0();
            s02Var2.m(true);
            this.b2.m(true);
            this.D2 = false;
            u(false, false);
            if (this.S0) {
            }
            chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            if (this.x1 == null) {
            }
            this.i2 = 5L;
            g12Var = this.x1;
            p02Var.setVisibility(this.e2 ? 0 : 8);
            if (this.K1 == g12Var) {
            }
            R();
            g12Var2 = this.K1;
            if (g12Var2 != g12Var) {
            }
            this.v4 = false;
            this.K1 = g12Var;
            this.M = true;
            if (g12Var.getParent() == null) {
            }
            g12Var.setAlpha(1.0f);
            g12Var.setVisibility(0);
            g12Var.T(null);
            g12Var.U();
            p1(g12Var);
            if (g12Var.r() != 0) {
            }
            if (k42Var.g != z2) {
            }
            D(false);
            T0(this.k1, false);
            D(true);
            this.C3 = j1(this.K1);
            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
            if (this.K1 != chatAttachAlertPhotoLayout2) {
            }
            m1(0);
            this.H2.f();
            i0().setText("");
            this.G2.g1(0, 1000000);
        }
        if (iqbVar != null) {
        }
        if (this.K0) {
        }
        if (this.Y2) {
        }
        s02 s02Var22 = this.Q1;
        if (z) {
        }
        s02Var22.setVisibility(this.a1 ? 0 : 4);
        boolean z322 = this.T2;
        boolean z422 = this.S2;
        boolean z522 = this.R2;
        s12Var = chatAttachAlertPhotoLayout3.d;
        j44Var = chatAttachAlertPhotoLayout3.W;
        if (z322) {
        }
        chatAttachAlertPhotoLayout3.K0 = z6;
        chatAttachAlertPhotoLayout3.L0 = z322;
        chatAttachAlertPhotoLayout3.M0 = z422;
        chatAttachAlertPhotoLayout3.O0 = z522;
        x52Var = chatAttachAlertPhotoLayout3.h0;
        if (x52Var != null) {
        }
        chatAttachAlertPhotoLayout3.r1 = cx4.a().d;
        chatAttachAlertPhotoLayout3.s1 = null;
        pm.r(chatAttachAlertPhotoLayout3.t1);
        if (s12Var.n1 instanceof wu1) {
        }
        yw4 yw4Var32 = chatAttachAlertPhotoLayout3.r1;
        chatAttachAlertPhotoLayout3.p1 = yw4Var32 != null ? yw4Var32.e : null;
        if (chatAttachAlertPhotoLayout3.K0) {
        }
        chatAttachAlertPhotoLayout3.k1 = chatAttachAlertPhotoLayout3.A0();
        chatAttachAlertPhotoLayout3.p0();
        if (!PhotoViewer.q0().W0()) {
        }
        chatAttachAlertPhotoLayout3.a1(false);
        chatAttachAlertPhotoLayout3.O.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.U.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.R.setText(rf6.M0(2131752162, null));
        chatAttachAlertPhotoLayout3.d.D(true);
        wv4Var = chatAttachAlertPhotoLayout3.p1;
        chatAttachAlertPhotoLayout3.o1 = wv4Var;
        if (wv4Var == null) {
        }
        chatAttachAlertPhotoLayout3.v1 = false;
        if (j44Var != null) {
        }
        chatAttachAlertPhotoLayout3.U0();
        s02Var22.m(true);
        this.b2.m(true);
        this.D2 = false;
        u(false, false);
        if (this.S0) {
        }
        chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
        if (this.x1 == null) {
        }
        this.i2 = 5L;
        g12Var = this.x1;
        p02Var.setVisibility(this.e2 ? 0 : 8);
        if (this.K1 == g12Var) {
        }
        R();
        g12Var2 = this.K1;
        if (g12Var2 != g12Var) {
        }
        this.v4 = false;
        this.K1 = g12Var;
        this.M = true;
        if (g12Var.getParent() == null) {
        }
        g12Var.setAlpha(1.0f);
        g12Var.setVisibility(0);
        g12Var.T(null);
        g12Var.U();
        p1(g12Var);
        if (g12Var.r() != 0) {
        }
        if (k42Var.g != z2) {
        }
        D(false);
        T0(this.k1, false);
        D(true);
        this.C3 = j1(this.K1);
        chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
        if (this.K1 != chatAttachAlertPhotoLayout2) {
        }
        m1(0);
        this.H2.f();
        i0().setText("");
        this.G2.g1(0, 1000000);
    }

    public final void u1() {
        o02 o02Var = this.a2;
        if (o02Var == null) {
            return;
        }
        o02Var.setTranslationY(r0(this.i3));
        if (this.k1) {
            l1();
        }
        P();
    }

    public final boolean v0() {
        if (!this.k1) {
            return false;
        }
        g12 g12Var = this.K1;
        return g12Var == this.s1 || g12Var == this.z1;
    }

    public final void v1() {
        poa poaVar = this.k2;
        if (poaVar == null) {
            return;
        }
        boolean z = this.k3;
        int i = z ? ave.Qg : ave.d5;
        wue wueVar = this.a;
        int u0 = ave.u0(i, wueVar);
        poaVar.setTitleColor(u0);
        poaVar.d0(u0, false);
        poaVar.c0(ave.u0(z ? ave.Rg : ave.C5, wueVar), false);
        poaVar.updateColors();
    }

    public final boolean w0() {
        int i = this.e0;
        if (i < 0) {
            i = this.W.g;
        }
        return i > pm.M(20.0f);
    }

    public final void w1() {
        u1();
        this.B2.invalidate();
        this.a2.invalidate();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.l0();
        }
        l1();
        P();
    }

    public final boolean x0(View view) {
        g12 g12Var = this.K1;
        return q0() > this.W.e && this.L1 == null && H(g12Var) && g12Var.getKeyboardList() == view;
    }

    public final void z0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        m12 m12Var = this.g3;
        if (m12Var == null || this.D2) {
            return;
        }
        boolean Z = m12Var.Z();
        this.D2 = true;
        pm.i3(new kd7((Object) this, (Object) editTextBoldCursor, z, (byte) 12), Z ? 200L : 0L);
    }

    public s12(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
