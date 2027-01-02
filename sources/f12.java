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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class f12 extends sz implements fq7, iy0, s84 {
    public final wn0 A0;
    public d22 A1;
    public boolean A2;
    public int A3;
    public boolean A4;
    public final sb9 B0;
    public x62 B1;
    public final p02 B2;
    public boolean B3;
    public File B4;
    public iu1 C0;
    public m32 C1;
    public Object C2;
    public float C3;
    public double[] C4;
    public final xo D0;
    public m32 D1;
    public boolean D2;
    public ValueAnimator D3;
    public boolean D4;
    public final xo E0;
    public k72 E1;
    public final c02 E2;
    public int E3;
    public boolean E4;
    public final ImageView F0;
    public w32 F1;
    public final d02 F2;
    public int F3;
    public o1 F4;
    public final sd G0;
    public boolean G1;
    public final h66 G2;
    public boolean G3;
    public boolean G4;
    public final ImageView H0;
    public float H1;
    public final y02 H2;
    public RecyclerView H3;
    public bf H4;
    public final sd I0;
    public final t02[] I1;
    public boolean I2;
    public int I3;
    public boolean I4;
    public boolean J0;
    public final LongSparseArray J1;
    public final RadialProgressView J2;
    public int J3;
    public gc1 J4;
    public boolean K0;
    public t02 K1;
    public boolean K2;
    public int K3;
    public final c15 K4;
    public boolean L0;
    public t02 L1;
    public final xo L2;
    public int L3;
    public final f25 L4;
    public int M0;
    public final zm0 M1;
    public float M2;
    public RecyclerView M3;
    public final k25 M4;
    public d N0;
    public final zm0 N1;
    public int N2;
    public final x N3;
    public final bn0 N4;
    public int O0;
    public final e02 O1;
    public n57 O2;
    public boolean O3;
    public final wc0 O4;
    public int P0;
    public final c02 P1;
    public boolean P2;
    public final int[] P3;
    public int P4;
    public boolean Q0;
    public final f02 Q1;
    public final int Q2;
    public final int[] Q3;
    public boolean R0;
    public final ImageView R1;
    public boolean R2;
    public final fl1 R3;
    public boolean S0;
    public final int[] S1;
    public boolean S2;
    public View S3;
    public boolean T0;
    public final c02 T1;
    public boolean T2;
    public final n02 T3;
    public hp5 U0;
    public final j02 U1;
    public boolean U2;
    public eoa U3;
    public boolean V0;
    public final TextPaint V1;
    public boolean V2;
    public AnimatorSet V3;
    public final q28 W0;
    public final RectF W1;
    public boolean W2;
    public jo1 W3;
    public l72 X0;
    public final Paint X1;
    public boolean X2;
    public ValueAnimator X3;
    public jp5 Y0;
    public AnimatorSet Y1;
    public boolean Y2;
    public int Y3;
    public boolean Z0;
    public long Z1;
    public int Z2;
    public int Z3;
    public boolean a1;
    public final b02 a2;
    public boolean a3;
    public boolean a4;
    public b32 b1;
    public final h02 b2;
    public boolean b3;
    public int b4;
    public m12 c1;
    public byte c2;
    public float c3;
    public int c4;
    public long d1;
    public ph0 d2;
    public float d3;
    public final gc d4;
    public boolean e1;
    public boolean e2;
    public ValueAnimator e3;
    public final gz e4;
    public final t15 f1;
    public boolean f2;
    public int f3;
    public boolean f4;
    public final t15 g1;
    public boolean g2;
    public z02 g3;
    public final Paint g4;
    public final a02 h1;
    public final float h2;
    public yg2 h3;
    public final ArrayList h4;
    public final Rect i1;
    public long i2;
    public final tz i3;
    public int i4;
    public final ArrayList j1;
    public final a j2;
    public boolean j3;
    public float j4;
    public boolean k1;
    public final sja k2;
    public final boolean k3;
    public final wn0 k4;
    public float l1;
    public final x32 l2;
    public boolean l3;
    public boolean l4;
    public final n02 m1;
    public boolean m2;
    public final ArrayList m3;
    public t02 m4;
    public final e n1;
    public bka n2;
    public final Rect n3;
    public CharSequence n4;
    public final boolean o1;
    public final zja o2;
    public boolean o3;
    public Runnable o4;
    public fx1 p1;
    public final zja p2;
    public int p3;
    public byte p4;
    public ny0 q1;
    public final zja q2;
    public final ArrayList q3;
    public int q4;
    public boolean r1;
    public final zja r2;
    public final b12 r3;
    public final RectF r4;
    public final ChatAttachAlertPhotoLayout s1;
    public AnimatorSet s2;
    public View[] s3;
    public final RectF s4;
    public s22 t1;
    public final t7 t2;
    public boolean t3;
    public boolean t4;
    public p12 u1;
    public final ii7 u2;
    public boolean u3;
    public float u4;
    public final wn0 v0;
    public s62 v1;
    public final t7 v2;
    public boolean v3;
    public boolean v4;
    public final wn0 w0;
    public s62 w1;
    public yh5 w2;
    public final fs0 w3;
    public boolean w4;
    public final wn0 x0;
    public k42 x1;
    public final t7 x2;
    public t02 x3;
    public boolean x4;
    public final wn0 y0;
    public l32 y1;
    public final fy0 y2;
    public boolean y3;
    public i42 y4;
    public final wn0 z0;
    public x52 z1;
    public final t7 z2;
    public int z3;
    public boolean z4;

    public f12(Context context, e eVar, boolean z, boolean z2, boolean z3, final ave aveVar) {
        super(context, aveVar);
        bn0 bn0Var;
        bn0 bn0Var2;
        f25 f25Var;
        o25 o25Var;
        o25 o25Var2;
        c15 c15Var;
        int i;
        q33 q33Var = q33.h;
        this.v0 = new wn0(0, this, q33Var, 380L, false);
        this.w0 = new wn0(1, this, q33Var, 380L, false);
        this.x0 = new wn0(2, this, q33Var, 380L, false);
        this.y0 = new wn0(3, this, q33Var, 380L, false);
        this.z0 = new wn0(4, this, q33Var, 380L, true);
        this.A0 = new wn0(5, this, q33Var, 320L, false);
        sb9 sb9Var = new sb9(new lz1(this, (byte) 1), q33Var, 380L);
        this.B0 = sb9Var;
        this.Q0 = false;
        this.R0 = false;
        this.S0 = false;
        this.T0 = false;
        this.i1 = new Rect();
        this.j1 = new ArrayList();
        this.l1 = 0.0f;
        this.m1 = new n02(this, (byte) 0);
        this.r1 = false;
        t02[] t02VarArr = new t02[14];
        this.I1 = t02VarArr;
        this.J1 = new LongSparseArray();
        this.S1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.V1 = textPaint;
        this.W1 = new RectF();
        this.X1 = new Paint(1);
        this.g2 = true;
        this.h2 = 1.0f;
        pk6 pk6Var = new pk6(this, (byte) 19);
        this.m2 = true;
        this.I2 = false;
        this.K2 = false;
        int i2 = yhf.w0;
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
        this.i3 = new tz();
        new Paint(1);
        this.l3 = false;
        ArrayList arrayList = new ArrayList();
        this.m3 = arrayList;
        Rect rect = new Rect();
        this.n3 = rect;
        this.q3 = new ArrayList();
        this.r3 = new b12();
        this.w3 = new fs0(this, (byte) 4);
        this.C3 = 1.0f;
        mm9 mm9Var = new mm9((Object) this, (byte) 20);
        this.N3 = new x(this, (byte) 17);
        this.P3 = new int[2];
        this.Q3 = new int[2];
        this.R3 = new fl1(this, (byte) 3);
        this.T3 = new n02(this, (byte) 1);
        this.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.c4 = TLObject.FLAG_31;
        this.d4 = new gc(this, (byte) 5);
        this.g4 = new Paint();
        this.h4 = new ArrayList();
        this.k4 = new wn0(6, this, q33.f, 180L, false);
        this.r4 = new RectF();
        this.s4 = new RectF();
        this.u4 = Float.NaN;
        this.w4 = true;
        this.x4 = false;
        this.G4 = false;
        this.I4 = false;
        k25 k25Var = new k25();
        this.M4 = k25Var;
        k25Var.a(eve.u0(eve.X5, this.a));
        this.e.G.add(new l15(k25Var, new lz1(this, (byte) 10)));
        if (Build.VERSION.SDK_INT < 31 || !yda.f()) {
            this.K4 = null;
            f25 f25Var2 = m25.a;
            this.L4 = f25Var2;
            bn0Var = new bn0(k25Var, k25Var, k25Var);
            this.N4 = bn0Var;
            bn0Var2 = new bn0(k25Var, k25Var, k25Var);
            f25Var = f25Var2;
            o25Var = null;
            o25Var2 = null;
            c15Var = null;
        } else {
            c15 c15Var2 = new c15();
            this.K4 = c15Var2;
            o25 o25Var3 = new o25(k25Var);
            o25Var3.f = k25Var;
            o25Var3.h = c15Var2.d(2);
            o25Var = new o25(null);
            o25Var.f = k25Var;
            o25Var.h = c15Var2.d(3);
            f25 d = c15Var2.d(1);
            this.L4 = d;
            bn0Var = new bn0(o25Var3, o25Var, k25Var);
            this.N4 = bn0Var;
            bn0Var.k = true;
            int M = a3i.e(262144) ? pm.M(8.0f) : pm.M(48.0f);
            bn0Var.d = M;
            bn0Var.e = M;
            bn0Var2 = new bn0(o25Var, o25Var, k25Var);
            c15Var = c15Var2;
            bn0Var2.k = true;
            int M2 = pm.M(48.0f);
            bn0Var2.d = M2;
            bn0Var2.e = M2;
            f25Var = d;
            o25Var2 = o25Var3;
        }
        this.O4 = new wc0(this, (byte) 4);
        this.e4 = new gz(this.s, this.r);
        this.i4 = eve.u0(eve.b5, this.a);
        this.k3 = z;
        this.o1 = (eVar instanceof ku1) && eVar.isInBubbleMode();
        this.I = new OvershootInterpolator(0.7f);
        this.n1 = eVar;
        this.x = this;
        jq7.f(i2).b(this, jq7.V0);
        jq7.f(i2).b(this, jq7.f5);
        jq7.f(i2).b(this, jq7.o5);
        jq7.f(i2).b(this, jq7.H1);
        arrayList.add(rect);
        p02 p02Var = new p02(this, context);
        this.B2 = p02Var;
        p02Var.setDelegate(new q02(this));
        this.d = p02Var;
        p02Var.addOnAttachStateChangeListener(new ie(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        p02 p02Var2 = this.d;
        int i3 = this.w;
        p02Var2.setPadding(i3, 0, i3, 0);
        a aVar = new a(context, aveVar);
        this.j2 = aVar;
        aVar.g1 = true;
        aVar.setForcedMenuWidth(pm.M(46.0f));
        aVar.setBackButtonDrawable(new ye0(false));
        int i4 = eve.d5;
        fwe.l(aVar, 1, i4, aveVar);
        o25 o25Var4 = o25Var;
        int i5 = eve.C5;
        fwe.l(aVar, 3, i5, aveVar);
        fwe.l(aVar, 5, i4, aveVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new r02(this, (byte) 0));
        sja sjaVar = new sja(context, aveVar);
        this.k2 = sjaVar;
        bn0 bn0Var3 = bn0Var;
        sjaVar.setBackButtonDrawable(new ye0(false));
        sjaVar.setTitleGlass(true);
        sjaVar.setAlpha(0.0f);
        sjaVar.setVisibility(4);
        sjaVar.setMenuOverlayProvider(new ph0(this, (byte) 1));
        this.l2 = new x32(aVar, sjaVar, pk6Var);
        sjaVar.setActionBarMenuOnItemClick(new r02(this, (byte) 1));
        zja a = sjaVar.E().a(-100, R.drawable.ic_ab_other);
        this.o2 = a;
        a.setContentDescription(md6.M0(2131754834, null));
        a.Z(false, false);
        yja menu = sjaVar.getMenu();
        ii7 ii7Var = new ii7();
        this.u2 = ii7Var;
        menu.getClass();
        zja b = menu.b(-101, 0, null, ii7Var, pm.M(48.0f), null);
        this.p2 = b;
        b.setContentDescription(md6.M0(2131754834, null));
        b.Z(false, false);
        zja a2 = sjaVar.getMenu().a(-102, R.drawable.outline_header_search);
        this.q2 = a2;
        a2.setContentDescription(md6.M0(2131745365, null));
        a2.Z(false, false);
        zja a3 = sjaVar.getMenu().a(-103, R.drawable.ic_ab_other);
        this.r2 = a3;
        a3.setContentDescription(md6.M0(2131754834, null));
        a3.Z(false, false);
        v1();
        o25 o25Var5 = o25Var2;
        f25 f25Var3 = f25Var;
        bn0 bn0Var4 = bn0Var2;
        t7 t7Var = new t7(context, null, 0, eve.u0(i4, this.a), false, aveVar);
        this.t2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(R.drawable.ic_ab_other);
        t7Var.setContentDescription(md6.M0(2131754834, null));
        t7Var.setVisibility(4);
        t7Var.setAlpha(0.0f);
        t7Var.setScaleX(0.6f);
        t7Var.setScaleY(0.6f);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new lz1(this, (byte) 11));
        t7Var.setAdditionalYOffset(pm.M(72.0f));
        t7Var.setTranslationX(pm.M(1.0f));
        km9 d0 = eve.d0(eve.u0(i5, this.a), 6, -1);
        bwe M3 = fwe.M(i5);
        t7Var.setBackground(d0);
        fwe.j(t7Var, d0, null, M3, aveVar);
        t7 t7Var2 = new t7(context, null, 0, eve.u0(i4, this.a), false, aveVar);
        this.v2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(new ii7());
        t7Var2.setContentDescription(md6.M0(2131754834, null));
        t7Var2.setVisibility(8);
        t7Var2.setAlpha(0.0f);
        t7Var2.setScaleX(0.6f);
        t7Var2.setScaleY(0.6f);
        t7Var2.setAdditionalYOffset(pm.M(72.0f));
        t7Var2.setTranslationX(-pm.M(3.0f));
        km9 d02 = eve.d0(eve.u0(i5, this.a), 6, -1);
        bwe M4 = fwe.M(i5);
        t7Var2.setBackground(d02);
        fwe.j(t7Var2, d02, null, M4, aveVar);
        final byte b2 = 4;
        t7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: pz1
            public final /* synthetic */ f12 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                z12 z12Var;
                byte b3 = b2;
                f12 f12Var = this.b;
                switch (b3) {
                    case 0:
                        long j = f12Var.i2;
                        if (j < 0 && (z12Var = (z12) f12Var.J1.get(-j)) != null) {
                            sw0 webViewContainer = z12Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = f12Var.k1;
                        if (!z4) {
                            f12Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = f12Var.k1;
                        if (z5) {
                            f12Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        f12Var.H0();
                        break;
                    default:
                        if (f12Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f12Var.s1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof vp6) {
                                        vp6 vp6Var = (vp6) entry.getValue();
                                        if (vp6Var.d()) {
                                            vp6Var.O = Boolean.valueOf(j0);
                                            for (int i6 = 0; i6 < chatAttachAlertPhotoLayout.T.getChildCount(); i6++) {
                                                View childAt = chatAttachAlertPhotoLayout.T.getChildAt(i6);
                                                if (childAt instanceof qa8) {
                                                    qa8 qa8Var = (qa8) childAt;
                                                    if (qa8Var.getPhotoEntry() == vp6Var) {
                                                        qa8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                yda.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout.X0();
                            }
                            f12Var.r1(true);
                            zja zjaVar = f12Var.p2;
                            sja sjaVar2 = f12Var.k2;
                            yh5 yh5Var = f12Var.w2;
                            if (yh5Var != null) {
                                yh5Var.f(true);
                            }
                            yh5 yh5Var2 = new yh5(f12Var.getContext(), 1);
                            f12Var.w2 = yh5Var2;
                            yh5Var2.v(pm.X2(md6.M0(!j0 ? 2131748468 : 2131748469, null)));
                            f12Var.w2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                            f12Var.w2.q(1.0f, -((f12Var.d.getWidth() - ((zjaVar.getWidth() / 2.0f) + (zjaVar.getX() + (sjaVar2.getMenu().getTranslationX() + sjaVar2.getMenu().getX())))) - pm.M(14.0f)));
                            f12Var.w2.setTranslationY(((sjaVar2.getTranslationY() + f12Var.i3.f) + f12Var.N0()) - pm.M(54.0f));
                            yh5 yh5Var3 = f12Var.w2;
                            yh5Var3.u0 = new nx1(f12Var, yh5Var2, (byte) 5);
                            f12Var.d.addView(yh5Var3, f2i.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            f12Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        if (eVar != null) {
            t7 t7Var3 = new t7(context, null, 0, eve.u0(i4, this.a), false, aveVar);
            this.x2 = t7Var3;
            t7Var3.setLongClickEnabled(false);
            t7Var3.setIcon(R.drawable.outline_header_search);
            t7Var3.setContentDescription(md6.M0(2131745365, null));
            t7Var3.setVisibility(4);
            t7Var3.setAlpha(0.0f);
            t7Var3.setTranslationX(-pm.M(42.0f));
            km9 d03 = eve.d0(eve.u0(i5, this.a), 6, -1);
            bwe M5 = fwe.M(i5);
            t7Var3.setBackground(d03);
            fwe.j(t7Var3, d03, null, M5, aveVar);
            t7Var3.setOnClickListener(new y6(this, z2, (byte) 2));
        }
        t7 t7Var4 = new t7(context, null, 0, eve.u0(i4, this.a), false, aveVar);
        this.z2 = t7Var4;
        t7Var4.setLongClickEnabled(false);
        t7Var4.setIcon(R.drawable.ic_ab_other);
        t7Var4.setContentDescription(md6.M0(2131754834, null));
        t7Var4.setVisibility(8);
        km9 d04 = eve.d0(eve.u0(i5, this.a), 3, -1);
        bwe M6 = fwe.M(i5);
        t7Var4.setBackground(d04);
        fwe.j(t7Var4, d04, null, M6, aveVar);
        final byte b3 = 0;
        t7Var4.e(1, R.drawable.msg_addbot, md6.M0(2131744260, null)).setOnClickListener(new View.OnClickListener(this) { // from class: oz1
            public final /* synthetic */ f12 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                ave aveVar2 = aveVar;
                final f12 f12Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c = 1;
                char c2 = 1;
                switch (b4) {
                    case 0:
                        f12Var.k2.x(true);
                        PhotoViewer s0 = PhotoViewer.s0();
                        e eVar2 = f12Var.n1;
                        s0.U1(null, eVar2, aveVar2);
                        PhotoViewer.s0().V1(f12Var);
                        PhotoViewer s02 = PhotoViewer.s0();
                        int i6 = f12Var.Z2;
                        boolean z4 = f12Var.a3;
                        s02.h = i6;
                        s02.n = z4;
                        if (!f12Var.g3.x0()) {
                            pm.x1(eVar2.getFragmentView().findFocus());
                            f12Var.j(f12Var.b.findFocus());
                        }
                        File w = s5b.w(f12Var.Q2, "webp");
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
                            xc4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        vp6 vp6Var = new vp6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(vp6Var);
                        PhotoViewer.s0().p1(arrayList2, 0, 11, false, new zz1(f12Var, vp6Var), eVar2 instanceof ku1 ? (ku1) eVar2 : null);
                        if (f12Var.K0) {
                            PhotoViewer.s0().V(null, null, true, f12Var.N0);
                            break;
                        }
                        break;
                    case 1:
                        f02 f02Var = f12Var.Q1;
                        if (f02Var != null) {
                            rd7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(f12Var.getContext(), aveVar2);
                            a1Var.l1(f02Var.getText());
                            final char c3 = c2 == true ? 1 : 0;
                            a1Var.d2 = new xjf() { // from class: qz1
                                @Override // xjf
                                public final void a(Object obj) {
                                    byte b5 = c3;
                                    f12 f12Var2 = f12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b5) {
                                        case 0:
                                            h02 h02Var = f12Var2.b2;
                                            h02Var.setText(charSequence);
                                            h02Var.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            f02 f02Var2 = f12Var2.Q1;
                                            f02Var2.setText(charSequence);
                                            f02Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var.j1(f12Var.d1, f12Var.O2 != null, new rz1(f12Var, c == true ? 1 : 0));
                            a1Var.show();
                            break;
                        }
                        break;
                    default:
                        h02 h02Var = f12Var.b2;
                        if (h02Var != null) {
                            rd7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(f12Var.getContext(), aveVar2);
                            a1Var2.l1(h02Var.getText());
                            final Object[] objArr3 = objArr2 == true ? 1 : 0;
                            a1Var2.d2 = new xjf() { // from class: qz1
                                @Override // xjf
                                public final void a(Object obj) {
                                    byte b5 = objArr3;
                                    f12 f12Var2 = f12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b5) {
                                        case 0:
                                            h02 h02Var2 = f12Var2.b2;
                                            h02Var2.setText(charSequence);
                                            h02Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            f02 f02Var2 = f12Var2.Q1;
                                            f02Var2.setText(charSequence);
                                            f02Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var2.j1(f12Var.d1, f12Var.O2 != null, new rz1(f12Var, objArr == true ? 1 : 0));
                            a1Var2.show();
                            break;
                        }
                        break;
                }
            }
        });
        t7Var4.setMenuYOffset(pm.M(-12.0f));
        t7Var4.setAdditionalXOffset(pm.M(12.0f));
        fy0 fy0Var = new fy0((byte) 2, context, this);
        this.y2 = fy0Var;
        fy0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, aveVar);
        this.s1 = chatAttachAlertPhotoLayout;
        t02VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.K1 = chatAttachAlertPhotoLayout;
        this.i2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, f2i.c(-1.0f, -1));
        a02 a02Var = new a02(this, context, (byte) 0);
        this.h1 = a02Var;
        this.d.addView(a02Var, f2i.g());
        b02 b02Var = new b02(context);
        this.a2 = b02Var;
        this.d.addView(b02Var, f2i.e(-1, -2, 55));
        this.d.addView(aVar, f2i.c(-2.0f, -1));
        this.d.addView(sjaVar, f2i.c(-2.0f, -1));
        c02 c02Var = new c02(this, context, (byte) 0);
        this.E2 = c02Var;
        d02 d02Var = new d02(this, context);
        this.F2 = d02Var;
        d02Var.setClipChildren(true);
        d02Var.setClipToPadding(false);
        y02 y02Var = new y02(this, context);
        this.H2 = y02Var;
        d02Var.setAdapter(y02Var);
        h66 h66Var = new h66(0, false);
        this.G2 = h66Var;
        d02Var.setLayoutManager(h66Var);
        d02Var.setVerticalScrollBarEnabled(false);
        d02Var.setHorizontalScrollBarEnabled(false);
        d02Var.setItemAnimator(null);
        d02Var.setLayoutAnimation(null);
        fwe.l(d02Var, 21, eve.u5, aveVar);
        d02Var.C2 = true;
        d02Var.setOverScrollMode(2);
        n15 n15Var = this.e;
        bn0Var3.j = n15Var;
        bn0Var4.j = n15Var;
        t15 a4 = wh0.a(n15Var, f25Var3, k25Var, a02Var);
        this.f1 = a4;
        t15 c = wh0.c(this.e, f25Var3, k25Var, a02Var, pm.M(72.0f), pm.M(96.0f), pm.M(80.0f));
        this.g1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        zm0 c2 = bn0Var3.c(c02Var, n3h.g(aveVar), false);
        c2.s(pm.M(28.0f));
        c2.r(pm.M(7.0f));
        c02Var.setBackground(c2);
        d02Var.setPadding(pm.M(11.0f), pm.M(11.0f), pm.M(11.0f), pm.M(11.0f));
        d02Var.setClipToOutline(true);
        int M7 = pm.M(11.0f);
        float M8 = pm.M(28.0f);
        jk jkVar = xqf.a;
        d02Var.setOutlineProvider(new vqf(M7, M8));
        d02Var.setImportantForAccessibility(1);
        c02Var.addView(d02Var, f2i.g());
        this.d.addView(c02Var, f2i.e(-1, 70, 81));
        d02Var.setOnItemClickListener(new k0(this, aveVar, (byte) 8));
        d02Var.setOnItemLongClickListener(new lz1(this, (byte) 2));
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
        xoVar.setOnClickListener(new View.OnClickListener(this) { // from class: pz1
            public final /* synthetic */ f12 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                z12 z12Var;
                byte b32 = b4;
                f12 f12Var = this.b;
                switch (b32) {
                    case 0:
                        long j = f12Var.i2;
                        if (j < 0 && (z12Var = (z12) f12Var.J1.get(-j)) != null) {
                            sw0 webViewContainer = z12Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = f12Var.k1;
                        if (!z4) {
                            f12Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = f12Var.k1;
                        if (z5) {
                            f12Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        f12Var.H0();
                        break;
                    default:
                        if (f12Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = f12Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof vp6) {
                                        vp6 vp6Var = (vp6) entry.getValue();
                                        if (vp6Var.d()) {
                                            vp6Var.O = Boolean.valueOf(j0);
                                            for (int i6 = 0; i6 < chatAttachAlertPhotoLayout2.T.getChildCount(); i6++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i6);
                                                if (childAt instanceof qa8) {
                                                    qa8 qa8Var = (qa8) childAt;
                                                    if (qa8Var.getPhotoEntry() == vp6Var) {
                                                        qa8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                yda.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            f12Var.r1(true);
                            zja zjaVar = f12Var.p2;
                            sja sjaVar2 = f12Var.k2;
                            yh5 yh5Var = f12Var.w2;
                            if (yh5Var != null) {
                                yh5Var.f(true);
                            }
                            yh5 yh5Var2 = new yh5(f12Var.getContext(), 1);
                            f12Var.w2 = yh5Var2;
                            yh5Var2.v(pm.X2(md6.M0(!j0 ? 2131748468 : 2131748469, null)));
                            f12Var.w2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                            f12Var.w2.q(1.0f, -((f12Var.d.getWidth() - ((zjaVar.getWidth() / 2.0f) + (zjaVar.getX() + (sjaVar2.getMenu().getTranslationX() + sjaVar2.getMenu().getX())))) - pm.M(14.0f)));
                            f12Var.w2.setTranslationY(((sjaVar2.getTranslationY() + f12Var.i3.f) + f12Var.N0()) - pm.M(54.0f));
                            yh5 yh5Var3 = f12Var.w2;
                            yh5Var3.u0 = new nx1(f12Var, yh5Var2, (byte) 5);
                            f12Var.d.addView(yh5Var3, f2i.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            f12Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        this.d.addView(xoVar, f2i.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.J2 = radialProgressView;
        radialProgressView.setSize(pm.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, f2i.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.R1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i6 = eve.t6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        fwe.s(imageView, i6, aveVar, mode);
        imageView.setImageResource(R.drawable.menu_link_above);
        imageView.setVisibility(8);
        final byte b5 = 1;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: pz1
            public final /* synthetic */ f12 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                z12 z12Var;
                byte b32 = b5;
                f12 f12Var = this.b;
                switch (b32) {
                    case 0:
                        long j = f12Var.i2;
                        if (j < 0 && (z12Var = (z12) f12Var.J1.get(-j)) != null) {
                            sw0 webViewContainer = z12Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = f12Var.k1;
                        if (!z4) {
                            f12Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = f12Var.k1;
                        if (z5) {
                            f12Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        f12Var.H0();
                        break;
                    default:
                        if (f12Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = f12Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof vp6) {
                                        vp6 vp6Var = (vp6) entry.getValue();
                                        if (vp6Var.d()) {
                                            vp6Var.O = Boolean.valueOf(j0);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.T.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i62);
                                                if (childAt instanceof qa8) {
                                                    qa8 qa8Var = (qa8) childAt;
                                                    if (qa8Var.getPhotoEntry() == vp6Var) {
                                                        qa8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                yda.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            f12Var.r1(true);
                            zja zjaVar = f12Var.p2;
                            sja sjaVar2 = f12Var.k2;
                            yh5 yh5Var = f12Var.w2;
                            if (yh5Var != null) {
                                yh5Var.f(true);
                            }
                            yh5 yh5Var2 = new yh5(f12Var.getContext(), 1);
                            f12Var.w2 = yh5Var2;
                            yh5Var2.v(pm.X2(md6.M0(!j0 ? 2131748468 : 2131748469, null)));
                            f12Var.w2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                            f12Var.w2.q(1.0f, -((f12Var.d.getWidth() - ((zjaVar.getWidth() / 2.0f) + (zjaVar.getX() + (sjaVar2.getMenu().getTranslationX() + sjaVar2.getMenu().getX())))) - pm.M(14.0f)));
                            f12Var.w2.setTranslationY(((sjaVar2.getTranslationY() + f12Var.i3.f) + f12Var.N0()) - pm.M(54.0f));
                            yh5 yh5Var3 = f12Var.w2;
                            yh5Var3.u0 = new nx1(f12Var, yh5Var2, (byte) 5);
                            f12Var.d.addView(yh5Var3, f2i.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            f12Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        c02 c02Var2 = new c02(this, context, b5);
        this.P1 = c02Var2;
        e02 e02Var = new e02(this, context);
        this.O1 = e02Var;
        c02Var2.addView(e02Var, f2i.e(-1, -1, jq7.D1));
        zm0 c3 = bn0Var4.c(p02Var, n3h.o(aveVar), false);
        this.M1 = c3;
        c3.X = true;
        c3.t(pm.M(29.0f), pm.M(29.0f), 0.0f, 0.0f);
        c3.v(pm.M(32.0f));
        c3.V.g = 0.4f;
        c3.o();
        zm0 c4 = bn0Var3.c(e02Var, n3h.o(aveVar), false);
        this.N1 = c4;
        c4.s(pm.M(22.0f));
        c4.r(pm.M(7.0f));
        e02Var.setPadding(pm.M(7.0f), pm.M(5.0f), pm.M(7.0f), pm.M(5.0f));
        c02Var2.setWillNotDraw(false);
        c02Var2.setVisibility(4);
        c02Var2.setAlpha(0.0f);
        this.d.addView(c02Var2, f2i.e(-1, -2, 83));
        c02Var2.setOnTouchListener(new s8((byte) 28));
        xo xoVar2 = new xo(context, false, false, false);
        this.D0 = xoVar2;
        xoVar2.setAllowCancel(true);
        xoVar2.setScaleProperty(0.6f);
        xoVar2.setVisibility(8);
        xoVar2.setTextSize(pm.M(15.0f));
        int i7 = eve.s6;
        fwe.U(xoVar2, i7, aveVar);
        xoVar2.setTypeface(pm.o());
        xoVar2.setGravity(17);
        e02Var.addView(xoVar2, f2i.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.F0 = imageView2;
        sd sdVar = new sd(context);
        this.G0 = sdVar;
        imageView2.setImageDrawable(sdVar);
        imageView2.setScaleType(scaleType);
        int i8 = eve.Fl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        fwe.s(imageView2, i8, aveVar, mode2);
        int i9 = eve.c6;
        km9 d05 = eve.d0(eve.u0(i9, this.a), 1, pm.M(16.0f));
        bwe M10 = fwe.M(i9);
        imageView2.setBackground(d05);
        fwe.j(imageView2, d05, null, M10, aveVar);
        e02Var.addView(imageView2, f2i.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(md6.M0(2131755003, null));
        bai.a(imageView2);
        final byte b6 = 1;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: oz1
            public final /* synthetic */ f12 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                ave aveVar2 = aveVar;
                final f12 f12Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c5 = 1;
                char c22 = 1;
                switch (b42) {
                    case 0:
                        f12Var.k2.x(true);
                        PhotoViewer s0 = PhotoViewer.s0();
                        e eVar2 = f12Var.n1;
                        s0.U1(null, eVar2, aveVar2);
                        PhotoViewer.s0().V1(f12Var);
                        PhotoViewer s02 = PhotoViewer.s0();
                        int i62 = f12Var.Z2;
                        boolean z4 = f12Var.a3;
                        s02.h = i62;
                        s02.n = z4;
                        if (!f12Var.g3.x0()) {
                            pm.x1(eVar2.getFragmentView().findFocus());
                            f12Var.j(f12Var.b.findFocus());
                        }
                        File w = s5b.w(f12Var.Q2, "webp");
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
                            xc4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        vp6 vp6Var = new vp6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(vp6Var);
                        PhotoViewer.s0().p1(arrayList2, 0, 11, false, new zz1(f12Var, vp6Var), eVar2 instanceof ku1 ? (ku1) eVar2 : null);
                        if (f12Var.K0) {
                            PhotoViewer.s0().V(null, null, true, f12Var.N0);
                            break;
                        }
                        break;
                    case 1:
                        f02 f02Var = f12Var.Q1;
                        if (f02Var != null) {
                            rd7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(f12Var.getContext(), aveVar2);
                            a1Var.l1(f02Var.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            a1Var.d2 = new xjf() { // from class: qz1
                                @Override // xjf
                                public final void a(Object obj) {
                                    byte b52 = c32;
                                    f12 f12Var2 = f12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            h02 h02Var2 = f12Var2.b2;
                                            h02Var2.setText(charSequence);
                                            h02Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            f02 f02Var2 = f12Var2.Q1;
                                            f02Var2.setText(charSequence);
                                            f02Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var.j1(f12Var.d1, f12Var.O2 != null, new rz1(f12Var, c5 == true ? 1 : 0));
                            a1Var.show();
                            break;
                        }
                        break;
                    default:
                        h02 h02Var = f12Var.b2;
                        if (h02Var != null) {
                            rd7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(f12Var.getContext(), aveVar2);
                            a1Var2.l1(h02Var.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            a1Var2.d2 = new xjf() { // from class: qz1
                                @Override // xjf
                                public final void a(Object obj) {
                                    byte b52 = objArr3;
                                    f12 f12Var2 = f12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            h02 h02Var2 = f12Var2.b2;
                                            h02Var2.setText(charSequence);
                                            h02Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            f02 f02Var2 = f12Var2.Q1;
                                            f02Var2.setText(charSequence);
                                            f02Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var2.j1(f12Var.d1, f12Var.O2 != null, new rz1(f12Var, objArr == true ? 1 : 0));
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
        this.O0 = rd7.w1(yhf.w0).J0();
        f02 f02Var = new f02(this, context, p02Var, aveVar, (byte) 0);
        this.Q1 = f02Var;
        f02Var.N = true;
        f02Var.setKeyboardHost(mm9Var);
        f02Var.setHint(md6.M0(2131754447, "AddCaption"));
        f02Var.v();
        f02Var.getEditText().setLayoutParams(f2i.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        f02Var.getEditText().addTextChangedListener(new g02(this, (byte) 0));
        e02Var.addView(f02Var, f2i.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        e02Var.setClipChildren(false);
        c02Var2.setClipChildren(false);
        f02Var.setClipChildren(false);
        b02Var.setPadding(pm.M(10.0f), pm.M(2.0f), pm.M(10.0f), pm.M(10.0f));
        b02Var.setWillNotDraw(false);
        h02 h02Var = new h02(this, context, p02Var, aveVar);
        this.b2 = h02Var;
        h02Var.N = true;
        h02Var.setKeyboardHost(mm9Var);
        h02Var.getEditText().addTextChangedListener(new i02(this, eVar));
        h02Var.getEditText().setPadding(0, pm.M(9.0f), 0, pm.M(9.0f));
        h02Var.getEditText().setLayoutParams(f2i.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        h02Var.getEditText().setTextSize(1, 17.0f);
        h02Var.getEmojiButton().setLayoutParams(f2i.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        h02Var.setHint(md6.M0(2131754447, "AddCaption"));
        b02Var.addView(h02Var, f2i.e(-1, -2, jq7.D1));
        b02Var.setAlpha(0.0f);
        b02Var.setVisibility(8);
        f02Var.addView(imageView, f2i.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        zm0 c5 = bn0Var3.c(b02Var, n3h.o(aveVar), false);
        c5.s(pm.M(22.0f));
        c5.r(pm.M(7.0f));
        b02Var.setBackground(c5);
        b02Var.setPadding(pm.M(11.0f), pm.M(9.0f), pm.M(11.0f), pm.M(9.0f));
        xo xoVar3 = new xo(context, false, false, false);
        this.E0 = xoVar3;
        xoVar3.setScaleProperty(0.6f);
        xoVar3.setVisibility(8);
        xoVar3.setTextSize(pm.M(15.0f));
        fwe.U(xoVar3, i7, aveVar);
        xoVar3.setTypeface(pm.o());
        xoVar3.setGravity(17);
        xoVar3.setAllowCancel(true);
        b02Var.addView(xoVar3, f2i.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_link_below);
        fwe.s(imageView3, eve.Ie, aveVar, mode);
        h02Var.addView(imageView3, f2i.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        final byte b7 = 2;
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: pz1
            public final /* synthetic */ f12 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                z12 z12Var;
                byte b32 = b7;
                f12 f12Var = this.b;
                switch (b32) {
                    case 0:
                        long j = f12Var.i2;
                        if (j < 0 && (z12Var = (z12) f12Var.J1.get(-j)) != null) {
                            sw0 webViewContainer = z12Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = f12Var.k1;
                        if (!z4) {
                            f12Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = f12Var.k1;
                        if (z5) {
                            f12Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        f12Var.H0();
                        break;
                    default:
                        if (f12Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = f12Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof vp6) {
                                        vp6 vp6Var = (vp6) entry.getValue();
                                        if (vp6Var.d()) {
                                            vp6Var.O = Boolean.valueOf(j0);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.T.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i62);
                                                if (childAt instanceof qa8) {
                                                    qa8 qa8Var = (qa8) childAt;
                                                    if (qa8Var.getPhotoEntry() == vp6Var) {
                                                        qa8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                yda.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            f12Var.r1(true);
                            zja zjaVar = f12Var.p2;
                            sja sjaVar2 = f12Var.k2;
                            yh5 yh5Var = f12Var.w2;
                            if (yh5Var != null) {
                                yh5Var.f(true);
                            }
                            yh5 yh5Var2 = new yh5(f12Var.getContext(), 1);
                            f12Var.w2 = yh5Var2;
                            yh5Var2.v(pm.X2(md6.M0(!j0 ? 2131748468 : 2131748469, null)));
                            f12Var.w2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                            f12Var.w2.q(1.0f, -((f12Var.d.getWidth() - ((zjaVar.getWidth() / 2.0f) + (zjaVar.getX() + (sjaVar2.getMenu().getTranslationX() + sjaVar2.getMenu().getX())))) - pm.M(14.0f)));
                            f12Var.w2.setTranslationY(((sjaVar2.getTranslationY() + f12Var.i3.f) + f12Var.N0()) - pm.M(54.0f));
                            yh5 yh5Var3 = f12Var.w2;
                            yh5Var3.u0 = new nx1(f12Var, yh5Var2, (byte) 5);
                            f12Var.d.addView(yh5Var3, f2i.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            f12Var.w2.y();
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
        fwe.s(imageView4, i8, aveVar, mode2);
        km9 d06 = eve.d0(eve.u0(i9, this.a), 1, pm.M(16.0f));
        bwe M11 = fwe.M(i9);
        imageView4.setBackground(d06);
        fwe.j(imageView4, d06, null, M11, aveVar);
        b02Var.addView(imageView4, f2i.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(md6.M0(2131755003, null));
        bai.a(imageView4);
        final byte b8 = 2;
        imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: oz1
            public final /* synthetic */ f12 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b8;
                ave aveVar2 = aveVar;
                final f12 f12Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c52 = 1;
                char c22 = 1;
                switch (b42) {
                    case 0:
                        f12Var.k2.x(true);
                        PhotoViewer s0 = PhotoViewer.s0();
                        e eVar2 = f12Var.n1;
                        s0.U1(null, eVar2, aveVar2);
                        PhotoViewer.s0().V1(f12Var);
                        PhotoViewer s02 = PhotoViewer.s0();
                        int i62 = f12Var.Z2;
                        boolean z4 = f12Var.a3;
                        s02.h = i62;
                        s02.n = z4;
                        if (!f12Var.g3.x0()) {
                            pm.x1(eVar2.getFragmentView().findFocus());
                            f12Var.j(f12Var.b.findFocus());
                        }
                        File w = s5b.w(f12Var.Q2, "webp");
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
                            xc4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        vp6 vp6Var = new vp6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(vp6Var);
                        PhotoViewer.s0().p1(arrayList2, 0, 11, false, new zz1(f12Var, vp6Var), eVar2 instanceof ku1 ? (ku1) eVar2 : null);
                        if (f12Var.K0) {
                            PhotoViewer.s0().V(null, null, true, f12Var.N0);
                            break;
                        }
                        break;
                    case 1:
                        f02 f02Var2 = f12Var.Q1;
                        if (f02Var2 != null) {
                            rd7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(f12Var.getContext(), aveVar2);
                            a1Var.l1(f02Var2.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            a1Var.d2 = new xjf() { // from class: qz1
                                @Override // xjf
                                public final void a(Object obj) {
                                    byte b52 = c32;
                                    f12 f12Var2 = f12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            h02 h02Var2 = f12Var2.b2;
                                            h02Var2.setText(charSequence);
                                            h02Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            f02 f02Var22 = f12Var2.Q1;
                                            f02Var22.setText(charSequence);
                                            f02Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var.j1(f12Var.d1, f12Var.O2 != null, new rz1(f12Var, c52 == true ? 1 : 0));
                            a1Var.show();
                            break;
                        }
                        break;
                    default:
                        h02 h02Var2 = f12Var.b2;
                        if (h02Var2 != null) {
                            rd7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(f12Var.getContext(), aveVar2);
                            a1Var2.l1(h02Var2.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            a1Var2.d2 = new xjf() { // from class: qz1
                                @Override // xjf
                                public final void a(Object obj) {
                                    byte b52 = objArr3;
                                    f12 f12Var2 = f12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            h02 h02Var22 = f12Var2.b2;
                                            h02Var22.setText(charSequence);
                                            h02Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            f02 f02Var22 = f12Var2.Q1;
                                            f02Var22.setText(charSequence);
                                            f02Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var2.j1(f12Var.d1, f12Var.O2 != null, new rz1(f12Var, objArr == true ? 1 : 0));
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
        c02 c02Var3 = new c02(this, context, b8);
        this.T1 = c02Var3;
        c02Var3.setFocusable(true);
        c02Var3.setFocusableInTouchMode(true);
        c02Var3.setVisibility(4);
        c02Var3.setScaleX(0.2f);
        c02Var3.setScaleY(0.2f);
        c02Var3.setAlpha(0.0f);
        c02Var3.setClipChildren(false);
        c02Var3.setClipToPadding(false);
        this.d.addView(c02Var3, f2i.e(jq7.u1, 50, 85));
        j02 j02Var = new j02(this, aveVar, context);
        this.U1 = j02Var;
        j02Var.setImportantForAccessibility(2);
        c02Var3.addView(j02Var, f2i.e(-1, -1, jq7.D1));
        j02Var.setTranslationX(this.w);
        int M12 = pm.M(52.0f);
        int M13 = pm.M(38.0f);
        j02Var.O = M12;
        j02Var.P = M13;
        float M14 = pm.M(7.0f);
        float M15 = pm.M(6.0f);
        j02Var.S = M14;
        j02Var.T = M15;
        j02Var.w0 = true;
        final byte b9 = 3;
        j02Var.setOnClickListener(new View.OnClickListener(this) { // from class: pz1
            public final /* synthetic */ f12 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                z12 z12Var;
                byte b32 = b9;
                f12 f12Var = this.b;
                switch (b32) {
                    case 0:
                        long j = f12Var.i2;
                        if (j < 0 && (z12Var = (z12) f12Var.J1.get(-j)) != null) {
                            sw0 webViewContainer = z12Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = f12Var.k1;
                        if (!z4) {
                            f12Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = f12Var.k1;
                        if (z5) {
                            f12Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        f12Var.H0();
                        break;
                    default:
                        if (f12Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = f12Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof vp6) {
                                        vp6 vp6Var = (vp6) entry.getValue();
                                        if (vp6Var.d()) {
                                            vp6Var.O = Boolean.valueOf(j0);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.T.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i62);
                                                if (childAt instanceof qa8) {
                                                    qa8 qa8Var = (qa8) childAt;
                                                    if (qa8Var.getPhotoEntry() == vp6Var) {
                                                        qa8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                yda.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            f12Var.r1(true);
                            zja zjaVar = f12Var.p2;
                            sja sjaVar2 = f12Var.k2;
                            yh5 yh5Var = f12Var.w2;
                            if (yh5Var != null) {
                                yh5Var.f(true);
                            }
                            yh5 yh5Var2 = new yh5(f12Var.getContext(), 1);
                            f12Var.w2 = yh5Var2;
                            yh5Var2.v(pm.X2(md6.M0(!j0 ? 2131748468 : 2131748469, null)));
                            f12Var.w2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                            f12Var.w2.q(1.0f, -((f12Var.d.getWidth() - ((zjaVar.getWidth() / 2.0f) + (zjaVar.getX() + (sjaVar2.getMenu().getTranslationX() + sjaVar2.getMenu().getX())))) - pm.M(14.0f)));
                            f12Var.w2.setTranslationY(((sjaVar2.getTranslationY() + f12Var.i3.f) + f12Var.N0()) - pm.M(54.0f));
                            yh5 yh5Var3 = f12Var.w2;
                            yh5Var3.u0 = new nx1(f12Var, yh5Var2, (byte) 5);
                            f12Var.d.addView(yh5Var3, f2i.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            f12Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        j02Var.setOnLongClickListener(new mm1(this, context, aveVar, eVar, (byte) 1));
        textPaint.setTextSize(pm.M(12.0f));
        textPaint.setTypeface(pm.o());
        a02 a02Var2 = new a02(this, context, (byte) 1);
        a02Var2.setAlpha(0.0f);
        a02Var2.setScaleX(0.2f);
        a02Var2.setScaleY(0.2f);
        if (z) {
            N();
        }
        q28 q28Var = new q28(context);
        this.W0 = q28Var;
        this.d.addView(q28Var, f2i.c(-1.0f, -1));
        en0 en0Var = new en0(aveVar);
        en0Var.e = new lz1(this, (byte) 4);
        en0Var.c = new lz1(this, (byte) 5);
        en0Var.d = new lz1(this, (byte) 6);
        en0Var.b = new lz1(this, (byte) 7);
        float O = pm.O(3.3333333f);
        float O2 = pm.O(0.6666667f);
        en0Var.n = O;
        en0Var.r = O2;
        float O3 = pm.O(1.0f);
        float O4 = pm.O(0.6666667f);
        en0Var.f = O3;
        en0Var.h = O4;
        aVar.U(bn0Var3, en0Var, false);
        sjaVar.d0 = bn0Var3;
        sjaVar.e0 = en0Var;
        sjaVar.C();
        sjaVar.setMenuGlassColorProvider(n3h.m(aveVar));
        chatAttachAlertPhotoLayout.T.getFastScroll().a(bn0Var3, en0Var);
        if (o25Var5 != null && o25Var4 != null) {
            l25 l25Var = new l25(o25Var5, o25Var4);
            bn0 bn0Var5 = new bn0(l25Var, o25Var4, k25Var);
            bn0Var5.k = true;
            int M16 = pm.M(48.0f);
            bn0Var5.d = M16;
            bn0Var5.e = M16;
            bn0Var5.j = this.e;
            sjaVar.E0 = bn0Var5;
            sjaVar.F0 = l25Var;
        }
        sb9Var.c(1L, false);
        this.e.i(this.d);
        n15 n15Var2 = this.e;
        n15Var2.a = new lz1(this, (byte) 8);
        if (c15Var != null) {
            n15Var2.p = new lz1(this, (byte) 9);
            wr wrVar = n15Var2.q;
            if (wrVar == null) {
                wrVar = new wr();
                wrVar.c = new float[64];
                wrVar.d = new float[64];
                i = -1;
                wrVar.b = -1;
                n15Var2.q = wrVar;
            } else {
                i = -1;
            }
            wrVar.b = i;
        }
    }

    public static boolean H(t02 t02Var) {
        return (t02Var == null || t02Var.getImeMode() != 0 || t02Var.getKeyboardList() == null) ? false : true;
    }

    public static void O0(t02 t02Var) {
        if (t02Var != null) {
            int i = fwe.b;
            Object tag = t02Var.getTag(R.id.theme_generation);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            t02Var.setTag(R.id.theme_generation, Integer.valueOf(i));
            try {
                fwe.c0(t02Var, true);
                t02Var.i();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    public static float j1(t02 t02Var) {
        return (t02Var == null || t02Var.Z()) ? 1.0f : 0.0f;
    }

    public static void z(tz tzVar, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() != 0 || f2 <= 0.0f) {
            return;
        }
        float f3 = i + f;
        float height = (f + view.getHeight()) - i2;
        boolean isEmpty = tzVar.A.isEmpty();
        RectF rectF = tzVar.A;
        if (isEmpty) {
            rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
        } else {
            rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
        }
        tzVar.B = Math.max(tzVar.B, f2);
    }

    public static boolean z0(w8d w8dVar) {
        return (w8dVar == null || hif.D(w8dVar) || hif.v(w8dVar) || hif.z(w8dVar) || hif.C(w8dVar.id) || hif.B(w8dVar) || hif.u(w8dVar) || w8dVar.id == 489000 || rd7.O2(w8dVar)) ? false : true;
    }

    public final void A(t02 t02Var) {
        float j1 = j1(t02Var);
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
        ofFloat.addUpdateListener(new mz1(this, (byte) 2));
        ofFloat.addListener(new mz(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(q33.h);
        this.D3 = ofFloat;
        ofFloat.start();
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        z02 z02Var = this.g3;
        if (z02Var == null || this.D2) {
            return;
        }
        boolean x0 = z02Var.x0();
        this.D2 = true;
        pm.i3(new xa7((Object) this, (Object) editTextBoldCursor, z, (byte) 12), x0 ? 200L : 0L);
    }

    public final void B() {
        if (j0().a.length() <= 0) {
            return;
        }
        this.K1.c(j0().getText());
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable == null || this.d == null) {
            return;
        }
        int p0 = p0();
        eve.B1(p0, drawable);
        this.i4 = p0;
        M(p0);
        D(true);
        this.d.invalidate();
    }

    public final void C(tz tzVar) {
        sja sjaVar = this.k2;
        if (sjaVar != null) {
            sjaVar.setTranslationY(tzVar.D - tzVar.f);
            View backButton = sjaVar.getBackButton();
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = tzVar.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                int i = tzVar.l > 0.0f ? 0 : 4;
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            sjaVar.setForceSkipTouches(tzVar.l < 0.5f);
            if (sjaVar.getDoneButton() != null) {
                sjaVar.b0(1.0f - tzVar.l, m0() - pm.M(7.0f), pm.M(7.0f));
            }
        }
    }

    public final void C0() {
        int i = 0;
        while (true) {
            t02[] t02VarArr = this.I1;
            if (i >= t02VarArr.length) {
                break;
            }
            t02 t02Var = t02VarArr[i];
            if (t02Var != null) {
                t02Var.w();
            }
            i++;
        }
        int i2 = this.Q2;
        jq7.f(i2).n(this, jq7.V0);
        jq7.f(i2).n(this, jq7.f5);
        jq7.f(i2).n(this, jq7.o5);
        jq7.f(i2).n(this, jq7.H1);
        this.Z0 = true;
        f02 f02Var = this.Q1;
        if (f02Var != null) {
            f02Var.q();
        }
        h02 h02Var = this.b2;
        if (h02Var != null) {
            h02Var.q();
        }
    }

    public final void D(boolean z) {
        t02 t02Var;
        CharSequence charSequence;
        x52 x52Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        sja sjaVar = this.k2;
        if (sjaVar != null) {
            rja rjaVar = sjaVar.c;
            x32 x32Var = this.l2;
            if (x32Var == null || (t02Var = this.K1) == null) {
                return;
            }
            t02 t02Var2 = this.L1;
            t02 t02Var3 = (t02Var2 == null || x32Var.d != 0.0f) ? t02Var : t02Var2;
            a12 headerSpec = t02Var3.getHeaderSpec();
            t02 t02Var4 = this.m4;
            boolean z2 = t02Var3 != t02Var4 && (t02Var4 == null || (x52Var = this.z1) == null || !((t02Var3 == (chatAttachAlertPhotoLayout = this.s1) && t02Var4 == x52Var) || (t02Var3 == x52Var && t02Var4 == chatAttachAlertPhotoLayout)));
            if (x32Var.d == 0.0f && this.j4 > 0.0f && (headerSpec.c == null || z2 || !t02Var3.a0())) {
                W0(false, z);
                if (this.j4 > 0.0f) {
                    return;
                }
            }
            t02 t02Var5 = this.m4;
            if (t02Var5 != t02Var3) {
                this.m4 = t02Var3;
                if (t02Var5 != null) {
                    t02Var5.A(false);
                }
                t02Var3.A(true);
            }
            boolean z3 = x32Var.d >= 0.5f;
            if (z3 || (charSequence = headerSpec.c) == null) {
                charSequence = headerSpec.a;
            }
            boolean z4 = (z3 || headerSpec.c == null) ? false : true;
            Runnable runnable = z4 ? headerSpec.d : headerSpec.b;
            byte b = runnable == null ? (byte) 0 : z4 ? headerSpec.e : (byte) 1;
            if (!TextUtils.equals(charSequence, this.n4)) {
                this.n4 = charSequence;
                if (!z || sjaVar.getAlpha() <= 0.0f) {
                    sjaVar.setTitle(charSequence);
                } else {
                    boolean z5 = !z3;
                    if (sjaVar.O()) {
                        rjaVar.n = b;
                        rjaVar.f(charSequence, z5, 150L, q33.h);
                        rjaVar.a(0);
                    } else {
                        sjaVar.setTitle(charSequence);
                        sjaVar.g0(b, rjaVar.h);
                    }
                    this.p4 = b;
                }
            }
            if (runnable != this.o4 || b != this.p4) {
                this.o4 = runnable;
                this.p4 = b;
                sjaVar.g0(b, runnable);
            }
            int i = headerSpec.f;
            if (i == 0) {
                i = R.drawable.ic_ab_back;
            }
            int i2 = this.q4;
            if (i != i2) {
                if (i2 == 0 || !z) {
                    sjaVar.setBackButtonImage(i);
                } else {
                    sjaVar.setBackButtonImageAnimated(i);
                }
                this.q4 = i;
            }
            this.o2.Z(headerSpec.g, z);
            this.p2.Z(headerSpec.h, z);
            this.q2.Z(false, z);
            this.r2.Z(headerSpec.i, z);
            if (headerSpec.j) {
                if (sjaVar.getDoneButton() == null) {
                    sjaVar.D(40, md6.M0(2131751676, null), uja.b, tja.b);
                    sjaVar.b0(1.0f - this.i3.l, m0() - pm.M(7.0f), pm.M(7.0f));
                }
                sjaVar.getDoneButton().a(headerSpec.k, z);
            } else {
                vja vjaVar = sjaVar.n;
                if (vjaVar != null) {
                    sjaVar.removeView(vjaVar);
                    sjaVar.n = null;
                    sjaVar.t();
                    sjaVar.requestLayout();
                }
            }
            W0(headerSpec.c != null && t02Var3.a0(), z);
        }
    }

    public final void D0() {
        if (this.Q || this.d == null || this.K1 == null) {
            return;
        }
        M0();
    }

    public final void E(int i) {
        View[] g0 = g0();
        if (g0 != null) {
            if (i == 0 && this.D3 == null) {
                this.C3 = j1(this.K1);
            }
            int round = Math.round(i * this.C3);
            b12 b12Var = this.r3;
            if (i == b12Var.a && round == b12Var.b) {
                return;
            }
            int length = g0.length;
            for (int i2 = 0; i2 < length; i2++) {
                View view = g0[i2];
                c02 c02Var = this.E2;
                view.offsetTopAndBottom((view == c02Var ? b12Var.b : b12Var.a) - (view == c02Var ? round : i));
            }
            b12Var.a = i;
            b12Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void E0(efb efbVar, w8d w8dVar) {
        String r = efbVar != null ? efbVar.short_name : hif.r(w8dVar);
        ArrayList<efb> arrayList = ut6.e0(this.Q2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            efb efbVar2 = arrayList.get(i);
            i++;
            if (efbVar2.bot_id == w8dVar.id) {
                break;
            }
        }
        String a0 = md6.a0("BotRemoveFromMenu", null, 2131752945, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = md6.M0(2131752944, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        if (efbVar == null) {
            a0 = md6.a0("BotRemoveInlineFromMenu", null, 2131752943, r);
        }
        bfVar.X = pm.X2(a0);
        alertDialog$Builder.j(md6.M0(2131747363, "OK"), new eg((Object) this, (Object) efbVar, (Object) w8dVar, (byte) 20));
        qm8.z("Cancel", 2131752532, alertDialog$Builder, null);
    }

    public final void F() {
        pm.t3(this, 0, false, null);
        pm.n3(this, ((double) pm.B(p0())) > 0.721d);
    }

    public final void F0() {
        int i = 0;
        while (true) {
            t02[] t02VarArr = this.I1;
            if (i >= t02VarArr.length) {
                this.j3 = true;
                return;
            }
            t02 t02Var = t02VarArr[i];
            if (t02Var != null) {
                t02Var.L();
            }
            i++;
        }
    }

    public final void G() {
        t15 t15Var;
        a52 a52Var;
        int i;
        tz tzVar = this.i3;
        sja sjaVar = this.k2;
        if (sjaVar != null) {
            sjaVar.setRowHeight(tzVar.C);
        }
        a02 a02Var = this.h1;
        if (a02Var != null && (t15Var = this.f1) != null) {
            int left = a02Var.getLeft();
            int top = a02Var.getTop();
            int i2 = tzVar.h;
            int max = (int) Math.max(tzVar.u, 0.0f);
            int i3 = tzVar.i;
            int ceil = (int) Math.ceil(tzVar.E);
            Rect rect = this.i1;
            rect.set(i2, max, i3, ceil);
            int i4 = -left;
            int i5 = -top;
            rect.offset(i4, i5);
            t15Var.setBounds(rect);
            t15Var.setAlpha((int) (tzVar.F * 255.0f));
            rect.set(tzVar.h, (int) Math.floor(tzVar.G), tzVar.i, tzVar.e);
            rect.offset(i4, i5);
            t15 t15Var2 = this.g1;
            t15Var2.setBounds(rect);
            t15Var2.setAlpha((int) (tzVar.H * 255.0f));
            a02Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if (chatAttachAlertPhotoLayout != null && (a52Var = chatAttachAlertPhotoLayout.T) != null && a52Var.getFastScroll() != null && a52Var.getFastScroll().l0 != (i = ((int) (tzVar.E - tzVar.f)) + chatAttachAlertPhotoLayout.S1)) {
                a52Var.getFastScroll().l0 = i;
                if (a52Var.h1 != null && a52Var.getMeasuredHeight() != 0) {
                    a52Var.r1();
                    a52Var.q1(a52Var.getTop());
                    a52Var.h1.invalidate();
                }
            }
        }
        C(tzVar);
        b02 b02Var = this.a2;
        if (b02Var != null && b02Var.getVisibility() == 0) {
            u1();
        }
        if (tzVar.m && this.L1 != null) {
            t02 t02Var = this.K1;
            float f = tzVar.u - tzVar.q;
            if (t02Var.getTranslationY() != f) {
                t02Var.setTranslationY(f);
                t02Var.u();
            }
            t02 t02Var2 = this.L1;
            float f2 = tzVar.u - tzVar.k[1];
            if (t02Var2.getTranslationY() != f2) {
                t02Var2.setTranslationY(f2);
                t02Var2.u();
            }
        }
        int i6 = 0;
        while (i6 < 2) {
            t02 t02Var3 = i6 == 0 ? this.K1 : this.L1;
            if (t02Var3 != null) {
                t02Var3.Q(tzVar);
            }
            i6++;
        }
        this.d.invalidate();
    }

    public final void G0() {
        int i = 0;
        this.j3 = false;
        while (true) {
            t02[] t02VarArr = this.I1;
            if (i >= t02VarArr.length) {
                break;
            }
            t02 t02Var = t02VarArr[i];
            if (t02Var != null) {
                t02Var.N();
            }
            i++;
        }
        if (isShowing()) {
            this.g3.x0();
        }
        y02 y02Var = this.H2;
        if (y02Var != null) {
            y02Var.f();
        }
    }

    public final void H0() {
        n57 n57Var = this.O2;
        e eVar = this.n1;
        int i = this.Q2;
        if (n57Var != null && n57Var.F5() && !lc2.z(i, 24, n57.E0(this.O2.k)) && (eVar instanceof ku1)) {
            ku1 ku1Var = (ku1) eVar;
            s77 s77Var = ku1Var.D5;
            if (s77Var == null) {
                s77Var = s77.b(this.O2.k.suggested_post);
            }
            if (!nva.R(i, s77Var.a)) {
                ku1Var.Nc(s77Var);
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
            if (rd7.w1(i).R3() || rd7.w1(i).r4.z1.f() <= this.P0) {
                return;
            }
            b1(eVar);
            return;
        }
        if (this.O2 == null && (eVar instanceof ku1)) {
            ku1 ku1Var2 = (ku1) eVar;
            if (ku1Var2.f8()) {
                t25 I = sk.I(getContext(), ku1Var2.a(), new lz1(this, (byte) 13), this.a);
                this.q1 = I != null ? (ny0) I.a : null;
                return;
            }
        }
        t02 t02Var = this.K1;
        if (t02Var == this.s1 || t02Var == this.z1) {
            R0(true, 0, 0, this.Z1, w0());
        } else {
            if (t02Var.W(true, 0, 0, this.Z1, w0())) {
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
                k42 k42Var = new k42(this, getContext(), this.a, (this.L0 || this.Y2) ? false : true);
                this.x1 = k42Var;
                this.I1[5] = k42Var;
                i42 i42Var = this.y4;
                if (i42Var != null) {
                    k42Var.setDelegate(i42Var);
                } else if (eVar instanceof ku1) {
                    k42Var.setDelegate(new lz1(this, (byte) 20));
                }
            }
            d1(this.x1);
        }
    }

    public final boolean J() {
        e eVar = this.n1;
        return (eVar instanceof ku1) && ((ku1) eVar).c5();
    }

    public final void J0(boolean z) {
        boolean z2 = this.U2;
        ave aveVar = this.a;
        if (!z2 && z) {
            l72 l72Var = new l72(3, this, aveVar, getContext());
            this.X0 = l72Var;
            d1(l72Var);
        }
        int i = 1;
        if (this.u1 == null) {
            p12 p12Var = new p12(this, aveVar, getContext());
            this.u1 = p12Var;
            this.I1[3] = p12Var;
            p12Var.setupBlurredSearchField(this.N4);
            this.u1.setDelegate(new lz1(this, (byte) 19));
            if (this.L0) {
                this.u1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.n1;
        if (eVar instanceof ku1) {
            jlb jlbVar = ((ku1) eVar).e;
            p12 p12Var2 = this.u1;
            if ((jlbVar == null || lc2.N(jlbVar) || !jlbVar.slowmode_enabled) && this.O2 == null) {
                i = -1;
            }
            p12Var2.setMaxSelectedFiles(i);
        }
        if (z) {
            d1(this.u1);
        }
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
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
            j02 j02Var = this.U1;
            if (j02Var != null) {
                j02Var.setEphemeralFactor(f);
                j02Var.setSameWidthFactor(f);
                return;
            }
            return;
        }
        if (i == 6) {
            this.j4 = f;
            x32 x32Var = this.l2;
            if (x32Var != null && x32Var.e != f) {
                x32Var.e = f;
                x32Var.a();
            }
            p02 p02Var = this.d;
            if (p02Var != null) {
                p02Var.invalidate();
            }
        }
    }

    public final void K0() {
        boolean z = this.X2;
        ave aveVar = this.a;
        if (!z) {
            l72 l72Var = new l72(5, this, aveVar, getContext());
            this.X0 = l72Var;
            d1(l72Var);
        }
        if (this.t1 == null) {
            s22 s22Var = new s22(this, aveVar, getContext());
            this.t1 = s22Var;
            this.I1[2] = s22Var;
            s22Var.setupBlurredSearchField(this.N4);
            this.t1.setDelegate(new t25(this));
        }
        e eVar = this.n1;
        if (eVar instanceof ku1) {
            jlb jlbVar = ((ku1) eVar).e;
            this.t1.setMultipleSelectionAllowed(jlbVar == null || lc2.N(jlbVar) || !jlbVar.slowmode_enabled);
        }
        d1(this.t1);
    }

    public final boolean L(CharSequence charSequence) {
        e eVar = this.n1;
        if (!(eVar instanceof ku1)) {
            return false;
        }
        return ChatActivityEnterView.O(this.Q2, ((ku1) eVar).a(), eVar, charSequence);
    }

    public final void L0(boolean z) {
        boolean z2 = this.R2;
        ave aveVar = this.a;
        if (!z2 && z) {
            l72 l72Var = new l72(4, this, aveVar, getContext());
            this.X0 = l72Var;
            d1(l72Var);
        }
        boolean z3 = false;
        z3 = false;
        if (this.y1 == null) {
            l32 l32Var = new l32(this.R0 ? 2 : 0, this, aveVar, getContext());
            this.y1 = l32Var;
            this.I1[4] = l32Var;
            l32Var.setDelegate(new o02(this, z3 ? (byte) 1 : (byte) 0));
        }
        int i = 1;
        if (this.L0) {
            this.y1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.n1;
            if (eVar instanceof ku1) {
                jlb jlbVar = ((ku1) eVar).e;
                l32 l32Var2 = this.y1;
                if ((jlbVar == null || lc2.N(jlbVar) || !jlbVar.slowmode_enabled) && this.O2 == null) {
                    i = -1;
                }
                l32Var2.setMaxSelectedFiles(i);
            } else {
                this.y1.setMaxSelectedFiles(this.Z2);
                l32 l32Var3 = this.y1;
                if (!this.R0 && !this.a1) {
                    z3 = true;
                }
                l32Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        l32 l32Var4 = this.y1;
        l32Var4.u0 = this.R0;
        if (z) {
            d1(l32Var4);
        }
    }

    public final void M(int i) {
        int customActionBarColorKey;
        if (this.o3) {
            t02 t02Var = this.L1;
            if (t02Var == null) {
                t02Var = this.K1;
            }
            if ((t02Var instanceof z12) && (customActionBarColorKey = ((z12) t02Var).getCustomActionBarColorKey()) >= 0) {
                this.p3 = eve.u0(customActionBarColorKey, this.a);
            }
            i = this.p3;
        }
        k25 k25Var = this.M4;
        if (k25Var.b != i) {
            k25Var.a(i);
            o1();
            a02 a02Var = this.h1;
            if (a02Var != null) {
                a02Var.invalidate();
            }
        }
    }

    public final void M0() {
        if (this.H3 == null && r0() > this.W.e && !this.V0 && this.L1 == null && H(this.K1)) {
            int currentItemTop = this.K1.getCurrentItemTop();
            int o0 = o0(this.K1);
            if (currentItemTop == Integer.MAX_VALUE || currentItemTop <= o0) {
                return;
            }
            this.K1.getKeyboardList().D0(currentItemTop - o0, jq7.Y3, q33.h);
        }
    }

    public final void N() {
        d02 d02Var = this.F2;
        if (d02Var == null) {
            return;
        }
        int childCount = d02Var.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            d02Var.getChildAt(i2);
        }
        boolean z = this.k3;
        int i3 = z ? eve.Qg : eve.d5;
        fy0 fy0Var = this.y2;
        ave aveVar = this.a;
        fwe.X(fy0Var, i3, aveVar);
        int u0 = eve.u0(z ? eve.Qg : eve.d5, aveVar);
        boolean z2 = (this.a4 && u0 == this.Z3) ? false : true;
        this.a4 = true;
        this.Z3 = u0;
        t7 t7Var = this.t2;
        if (z2) {
            t7Var.setIconColor(u0);
        }
        eve.B1(eve.u0(z ? eve.Rg : eve.C5, aveVar), t7Var.getBackground());
        int i4 = eve.y8;
        t7Var.P(eve.u0(i4, aveVar), false);
        t7Var.P(eve.u0(i4, aveVar), true);
        t7Var.J(eve.u0(eve.A8, aveVar));
        t7 t7Var2 = this.v2;
        if (t7Var2 != null && z2) {
            t7Var2.setIconColor(u0);
        }
        t7 t7Var3 = this.x2;
        if (t7Var3 != null) {
            if (z2) {
                t7Var3.setIconColor(u0);
            }
            eve.B1(eve.u0(z ? eve.Rg : eve.C5, aveVar), t7Var3.getBackground());
        }
        f02 f02Var = this.Q1;
        ave aveVar2 = f02Var.P;
        uu3 uu3Var = f02Var.a;
        int i5 = f02Var.O;
        if (i5 == 0) {
            uu3Var.setHintTextColor(eve.u0(eve.B6, aveVar2));
            int i6 = eve.A6;
            uu3Var.setCursorColor(eve.u0(i6, aveVar2));
            uu3Var.setTextColor(eve.u0(i6, aveVar2));
        } else if (i5 == 2 || i5 == 3) {
            uu3Var.setHintTextColor(-1929379841);
            uu3Var.setTextColor(-1);
            uu3Var.setCursorColor(-1);
            uu3Var.setHandlesColor(-1);
            uu3Var.setHighlightColor(822083583);
            uu3Var.H = -1;
        } else {
            uu3Var.setHintTextColor(eve.u0(eve.n5, aveVar2));
            uu3Var.setTextColor(eve.u0(eve.d5, aveVar2));
        }
        f02Var.c.setColorFilter(new PorterDuffColorFilter(eve.u0(eve.Ie, aveVar2), PorterDuff.Mode.MULTIPLY));
        vu3 vu3Var = f02Var.d;
        if (vu3Var != null) {
            vu3Var.updateColors();
        }
        fwe.l(d02Var, 21, eve.u5, aveVar);
        int i7 = z ? eve.Qg : eve.d5;
        a aVar = this.j2;
        fwe.l(aVar, 1, i7, aveVar);
        fwe.l(aVar, 3, z ? eve.Rg : eve.C5, aveVar);
        fwe.l(aVar, 5, z ? eve.Qg : eve.d5, aveVar);
        v1();
        int p0 = p0();
        eve.B1(p0, this.r);
        this.i4 = p0;
        M(p0);
        this.d.invalidate();
        while (true) {
            t02[] t02VarArr = this.I1;
            if (i >= t02VarArr.length) {
                F();
                return;
            }
            t02 t02Var = t02VarArr[i];
            if (t02Var != null) {
                t02Var.i();
            }
            i++;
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

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r2.getSelectedItemsCount() > 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (n57.q3(r0.k) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O(boolean z) {
        boolean z2;
        e eVar = this.n1;
        if (eVar == null || !(eVar instanceof ku1)) {
            return;
        }
        ku1 ku1Var = (ku1) eVar;
        zu3 zu3Var = this.k1 ? this.b2 : this.Q1;
        String obj = zu3Var != null ? zu3Var.getText().toString() : null;
        if (this.O2 == null) {
            t02 t02Var = this.K1;
            z2 = true;
            if (t02Var != null) {
            }
            if (d44.g(this.Q2).e(obj, ku1Var.C8) <= 0) {
                n57 n57Var = ku1Var.K5;
                if (n57Var != null) {
                }
            }
            this.A0.a(z2, z);
            if (z2 || !w0()) {
            }
            T0(false, z);
            return;
        }
        z2 = false;
        this.A0.a(z2, z);
        if (z2) {
        }
    }

    public final void P() {
        jq4.d(this.R1, dja.B(this.y0.e, this.z0.e, twh.a(this.A0.e), this.Y2 ? 0.0f : 1.0f));
    }

    public final void P0() {
        LongSparseArray longSparseArray;
        p02 p02Var = this.d;
        if (p02Var != null) {
            p02Var.setVisibility(4);
        }
        Object obj = this.C2;
        if (obj != null) {
            this.C2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof eoa) {
                ((eoa) obj).d();
            }
        }
        I();
        t02 t02Var = this.m4;
        this.m4 = null;
        if (t02Var != null) {
            t02Var.A(false);
        }
        R();
        sja sjaVar = this.k2;
        if (sjaVar != null) {
            sjaVar.x(false);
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
            z12 z12Var = (z12) longSparseArray.valueAt(i);
            if (z12Var != null) {
                ArrayList arrayList = this.q3;
                if (!arrayList.contains(z12Var)) {
                    arrayList.add(z12Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        U();
        int i2 = 1;
        while (true) {
            t02[] t02VarArr = this.I1;
            if (i2 >= t02VarArr.length) {
                break;
            }
            t02 t02Var2 = t02VarArr[i2];
            if (t02Var2 != null) {
                t02Var2.w();
                this.d.removeView(t02VarArr[i2]);
                t02VarArr[i2] = null;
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
            WeakHashMap weakHashMap = eqf.a;
            upf.c(fragmentView);
        }
    }

    public final void Q() {
        j02 j02Var = this.U1;
        c02 c02Var = this.T1;
        b02 b02Var = this.a2;
        if (b02Var == null || b02Var.getVisibility() != 0 || b02Var.getAlpha() == 0.0f) {
            c02Var.setTranslationY(0.0f);
            j02Var.setAlpha(1.0f);
            return;
        }
        float f = this.v0.e;
        float abs = Math.abs(pm.V1(-1.0f, 1.0f, f));
        j02Var.setAlpha(abs * abs * abs * abs);
        c02Var.setTranslationY(pm.V1(0.0f, ((b02Var.getTranslationY() + b02Var.getTop()) - c02Var.getTop()) + pm.M(8.0f), q33.j.getInterpolation(f)));
    }

    public final void Q0() {
        p02 p02Var;
        I();
        this.O3 = false;
        if (g0() != null) {
            E(0);
        }
        b12 b12Var = this.r3;
        b12Var.a = 0;
        b12Var.b = 0;
        b12Var.c = 0;
        b12Var.d = 0;
        b12Var.e = 0;
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            this.D3 = null;
            valueAnimator.cancel();
        }
        this.C3 = j1(this.K1);
        t02 t02Var = this.x3;
        if (t02Var != null) {
            this.x3 = null;
            t02Var.G();
        }
        this.y3 = false;
        t02 t02Var2 = this.K1;
        if (t02Var2 != null) {
            t02Var2.E();
        }
        t02 t02Var3 = this.L1;
        if (t02Var3 != null && t02Var3 != this.K1) {
            t02Var3.E();
        }
        this.t3 = false;
        this.u3 = false;
        if (this.v3 && (p02Var = this.d) != null) {
            p02Var.removeCallbacks(this.w3);
        }
        this.v3 = false;
        f02 f02Var = this.Q1;
        if (f02Var != null && this.J4 != null) {
            l1();
        }
        if (f02Var != null) {
            f02Var.s(false);
            f02Var.e();
        }
        h02 h02Var = this.b2;
        if (h02Var != null) {
            h02Var.s(false);
            h02Var.e();
        }
    }

    public final void R() {
        a aVar = this.j2;
        if (aVar.r0) {
            aVar.t(true);
        }
        sja sjaVar = this.k2;
        if (sjaVar == null || !sjaVar.Q) {
            return;
        }
        sjaVar.y(true);
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.P2) {
            return false;
        }
        e eVar = this.n1;
        if (eVar instanceof ku1) {
            ku1 ku1Var = (ku1) eVar;
            jlb jlbVar = ku1Var.e;
            if (ku1Var.l() != null || ((lc2.T(jlbVar) && jlbVar.megagroup) || !lc2.T(jlbVar))) {
                rd7.w1(this.Q2).c4.edit().putBoolean("silent_" + ku1Var.a(), !z).commit();
            }
        }
        if (L(j0().getText())) {
            return true;
        }
        B();
        if (this.A0.f) {
            this.P2 = true;
            this.g3.T1(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long k0 = k0();
        t02 t02Var = this.K1;
        return sk.Y(this.Q2, k0, e0() + (t02Var != null ? t02Var.getSelectedItemsCount() : 1), new xjf() { // from class: vz1
            @Override // xjf
            public final void a(Object obj) {
                f12 f12Var = f12.this;
                f12Var.P2 = true;
                f12Var.g3.T1(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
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
        b02 b02Var;
        ?? r5;
        e02 e02Var;
        if (this.d == null || this.K1 == null || this.f4) {
            return;
        }
        tz tzVar = this.i3;
        tzVar.K = 0;
        RectF rectF = tzVar.A;
        RectF rectF2 = tzVar.y;
        int[] iArr = tzVar.b;
        float[] fArr = tzVar.k;
        tzVar.C = N0();
        pz pzVar = this.b;
        tzVar.a(pzVar.getWidth());
        tzVar.c = pzVar.getHeight();
        tzVar.d = this.d.getWidth();
        tzVar.e = this.d.getHeight();
        boolean z2 = this.o1;
        tzVar.f = z2 ? 0 : this.W.c;
        tzVar.g = this.W.e;
        int i2 = this.w;
        tzVar.h = i2;
        tzVar.i = this.d.getWidth() - i2;
        tzVar.j = q0();
        for (int i3 = 0; i3 < 2; i3++) {
            fArr[i3] = (tzVar.f + iArr[i3]) - tzVar.j;
        }
        t02 t02Var = this.L1;
        boolean z3 = t02Var != null && ((this.K1 instanceof x52) || (t02Var instanceof x52));
        tzVar.r = z3;
        tzVar.s = z3 ? this.l1 : 0.0f;
        x32 x32Var = this.l2;
        tzVar.l = x32Var != null ? x32Var.d : 0.0f;
        tzVar.a(this.j4);
        if (tzVar.m) {
            float f3 = tzVar.p;
            f = (pm.M(78.0f) * tzVar.o) + vd4.A(fArr[1], f3, tzVar.n, f3);
        } else if (tzVar.r) {
            float f4 = fArr[0];
            f = vd4.A(fArr[1], f4, tzVar.s, f4);
        } else {
            f = fArr[0];
        }
        float max = Math.max(f, 0.0f);
        float f5 = tzVar.l;
        tzVar.u = vd4.A(0.0f, max, f5, max) - tzVar.t;
        tzVar.v = 1.0f - f5;
        int i4 = this.i4;
        tzVar.w = i4;
        tzVar.x = Color.alpha(i4) == 255 && !z2;
        int M = pm.M(7.0f);
        rectF2.setEmpty();
        tzVar.z = 0.0f;
        b02 b02Var2 = this.a2;
        if (b02Var2 == null || b02Var2.getVisibility() != 0 || b02Var2.getAlpha() <= 0.0f) {
            i = 0;
            z = 1;
            f2 = 1.0f;
        } else {
            float s0 = s0(tzVar) + b02Var2.getTop();
            float f6 = M;
            i = 0;
            f2 = 1.0f;
            z = 1;
            rectF2.set(b02Var2.getX() + f6, s0 + f6, (b02Var2.getX() + b02Var2.getWidth()) - f6, (s0 + b02Var2.getHeight()) - f6);
            tzVar.z = b02Var2.getAlpha();
        }
        rectF.setEmpty();
        tzVar.B = 0.0f;
        c02 c02Var = this.E2;
        if (c02Var != null) {
            b02Var = b02Var2;
            z(tzVar, c02Var, c02Var.getY(), M, M, c02Var.getAlpha());
        } else {
            b02Var = b02Var2;
        }
        c02 c02Var2 = this.P1;
        if (c02Var2 != null && (e02Var = this.O1) != null && e02Var.getAlpha() > 0.0f) {
            z(tzVar, c02Var2, c02Var2.getY(), M + e02Var.getTop() + ((int) this.c3), 0, c02Var2.getAlpha() * e02Var.getAlpha());
        }
        c02 c02Var3 = this.T1;
        if (c02Var3 != null) {
            float f7 = (b02Var == null || b02Var.getVisibility() != 0 || b02Var.getAlpha() == 0.0f) ? 0.0f : this.v0.e;
            if (f7 < f2) {
                z(tzVar, c02Var3, c02Var3.getTop(), 0, 0, (f2 - f7) * c02Var3.getAlpha());
            }
        }
        xo xoVar = this.L2;
        if (xoVar != null) {
            int i5 = i;
            z(tzVar, xoVar, xoVar.getY(), i5 == true ? 1 : 0, i, xoVar.getAlpha());
            r5 = i5;
        } else {
            r5 = i;
        }
        tzVar.a((int) this.d0);
        tzVar.D = Math.max(tzVar.f, tzVar.u - pm.M(f2));
        t02 t02Var2 = this.L1;
        if (t02Var2 == null || x32Var == null || x32Var.d != 0.0f) {
            t02Var2 = this.K1;
        }
        float f8 = this.K1.k() ? 0.0f : f2;
        t02 t02Var3 = this.L1;
        if (t02Var3 != null) {
            f8 = vd4.A(t02Var3.k() ? 0.0f : f2, f8, tzVar.m ? tzVar.n : tzVar.r ? tzVar.s : f2, f8);
        }
        float M2 = pm.M(6.0f) + N0() + tzVar.f;
        if (!rectF2.isEmpty()) {
            M2 = vd4.A(rectF2.bottom + pm.M(5.33f), M2, tzVar.z, M2);
        }
        tzVar.E = M2;
        tzVar.F = (t02Var2.l() || x32Var == null || !x32Var.h || !x32Var.g) ? 0.0f : x32Var.d;
        tzVar.G = rectF.isEmpty() ? tzVar.e : rectF.top - pm.M(9.0f);
        tzVar.H = tzVar.B * f8;
        t02 t02Var4 = this.K1;
        t02 t02Var5 = this.L1;
        tzVar.a(iArr[r5]);
        tzVar.a(iArr[z]);
        tzVar.a(tzVar.c);
        tzVar.a(tzVar.d);
        tzVar.a(tzVar.e);
        tzVar.a(tzVar.f);
        tzVar.a(tzVar.g);
        tzVar.a(tzVar.h);
        tzVar.a(tzVar.i);
        tzVar.a(tzVar.j);
        tzVar.a(fArr[r5]);
        tzVar.a(fArr[z]);
        tzVar.a(tzVar.l);
        tzVar.a(tzVar.m ? f2 : 0.0f);
        tzVar.a(tzVar.n);
        tzVar.a(tzVar.o);
        tzVar.a(tzVar.p);
        tzVar.a(tzVar.q);
        tzVar.a(tzVar.r ? f2 : 0.0f);
        tzVar.a(tzVar.s);
        tzVar.a(tzVar.t);
        tzVar.a(tzVar.u);
        tzVar.a(tzVar.v);
        tzVar.a(tzVar.w >>> 16);
        tzVar.a(tzVar.w & 65535);
        tzVar.a(tzVar.x ? f2 : 0.0f);
        tzVar.a(rectF2.left);
        tzVar.a(rectF2.top);
        tzVar.a(rectF2.right);
        tzVar.a(rectF2.bottom);
        tzVar.a(tzVar.z);
        tzVar.a(rectF.left);
        tzVar.a(rectF.top);
        tzVar.a(rectF.right);
        tzVar.a(rectF.bottom);
        tzVar.a(tzVar.B);
        tzVar.a(tzVar.C);
        tzVar.a(tzVar.D);
        tzVar.a(tzVar.E);
        tzVar.a(tzVar.F);
        tzVar.a(tzVar.G);
        tzVar.a(tzVar.H);
        boolean z4 = (t02Var4 == tzVar.M && t02Var5 == tzVar.N && tzVar.K == tzVar.L) ? r5 : z;
        if (!z4) {
            int i6 = r5;
            while (true) {
                if (i6 >= tzVar.K) {
                    break;
                }
                if (Float.compare(tzVar.I[i6], tzVar.J[i6]) != 0) {
                    z4 = z;
                    break;
                }
                i6++;
            }
        }
        float[] fArr2 = tzVar.J;
        tzVar.J = tzVar.I;
        tzVar.I = fArr2;
        tzVar.L = tzVar.K;
        tzVar.M = t02Var4;
        tzVar.N = t02Var5;
        if (z4) {
            tzVar.a++;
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
        fl1 fl1Var = this.R3;
        if (view != null) {
            view.removeOnLayoutChangeListener(fl1Var);
            this.S3 = null;
        }
        if (!z || (eVar = this.n1) == null || eVar.getFragmentView() == null) {
            return;
        }
        View fragmentView = eVar.getFragmentView();
        this.S3 = fragmentView;
        fragmentView.addOnLayoutChangeListener(fl1Var);
    }

    public final void T() {
        gc1 gc1Var = new gc1(this, getContext(), this.d1, LaunchActivity.R(), this.a, (byte) 1);
        this.J4 = gc1Var;
        gc1Var.p(new yhg(this, (byte) 17));
        p02 p02Var = this.d;
        p02Var.addView(this.J4, p02Var.indexOfChild(this.P1), f2i.e(-1, -1, 83));
        gc1 gc1Var2 = this.J4;
        gc1Var2.getAdapter().c = false;
        gc1Var2.getAdapter().d = false;
        gc1Var2.getAdapter().e = false;
        e eVar = this.n1;
        if (eVar instanceof ku1) {
            gc1Var2.getAdapter().q0 = false;
            ku1 ku1Var = (ku1) eVar;
            u27 adapter = gc1Var2.getAdapter();
            ku1Var.l();
            jlb jlbVar = ku1Var.e;
            adapter.getClass();
            adapter.p0 = jlbVar;
            gc1Var2.getAdapter().V(ku1Var.y8);
            gc1Var2.getAdapter().i0 = ku1Var.e != null;
        } else {
            gc1Var2.getAdapter().q0 = true;
            gc1Var2.getAdapter().V(null);
            gc1Var2.getAdapter().i0 = false;
        }
        gc1Var2.getAdapter().j0 = false;
        l1();
    }

    public final void T0(boolean z, boolean z2) {
        this.v0.a(z, z2);
        zu3 j0 = j0();
        this.k1 = z;
        zu3 j02 = j0();
        final byte b = 1;
        final boolean z3 = this.P1.getTag() != null;
        t02 t02Var = this.K1;
        final boolean z4 = this.k1 && (t02Var == this.s1 || t02Var == this.z1);
        b02 b02Var = this.a2;
        e02 e02Var = this.O1;
        if (z2) {
            b02Var.setVisibility(z3 ? 0 : 8);
            ViewPropertyAnimator duration = b02Var.animate().alpha((z4 && z3) ? 1.0f : 0.0f).setDuration(320L);
            q33 q33Var = q33.h;
            duration.setInterpolator(q33Var).setUpdateListener(new mz1(this, (byte) 4)).withEndAction(new Runnable(this) { // from class: nz1
                public final /* synthetic */ f12 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    f12 f12Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                f12Var.O1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                f12Var.a2.setVisibility(8);
                            }
                            f12Var.w1();
                            break;
                    }
                }
            }).start();
            e02Var.setVisibility(0);
            e02Var.animate().translationY((z4 || !z3) ? e02Var.getMeasuredHeight() : 0.0f).alpha((z4 || !z3) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(q33Var).setUpdateListener(new mz1(this, r3)).withEndAction(new Runnable(this) { // from class: nz1
                public final /* synthetic */ f12 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = r4;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    f12 f12Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                f12Var.O1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                f12Var.a2.setVisibility(8);
                            }
                            f12Var.w1();
                            break;
                    }
                }
            }).start();
        } else {
            b02Var.setVisibility((z4 && z3) ? 0 : 8);
            b02Var.setAlpha((z4 && z3) ? 1.0f : 0.0f);
            w1();
            e02Var.setAlpha((z4 || !z3) ? 0.0f : 1.0f);
            e02Var.setTranslationY((z4 || !z3) ? e02Var.getMeasuredHeight() : 0.0f);
            e02Var.setVisibility((z4 || !z3) ? (byte) 8 : (byte) 0);
        }
        if (j0 != j02) {
            j0.m(true);
            j02.setText(pn.cloneSpans(j0.getText()));
            j02.getEditText().setAllowTextEntitiesIntersection(j0.getEditText().getAllowTextEntitiesIntersection());
            if (j0.getEditText().isFocused()) {
                j02.getEditText().requestFocus();
                j02.getEditText().setSelection(j0.getEditText().getSelectionStart(), j0.getEditText().getSelectionEnd());
            }
        }
        pm.h3(new fs0(this, b));
    }

    public final void U() {
        ArrayList arrayList = this.q3;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            z12 z12Var = (z12) arrayList.get(size);
            if ((z12Var != this.K1 || this.Q) && z12Var != this.L1) {
                arrayList.remove(size);
                z12Var.w();
                ViewParent parent = z12Var.getParent();
                p02 p02Var = this.d;
                if (parent == p02Var) {
                    p02Var.removeView(z12Var);
                }
            }
        }
    }

    public final void U0(int i, n57 n57Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (n57Var != null && (chatAttachAlertPhotoLayout = this.s1) != null) {
            chatAttachAlertPhotoLayout.q0();
        }
        if (this.O2 == n57Var && this.N2 == i) {
            return;
        }
        this.O2 = n57Var;
        if (n57Var != null && n57Var.L2()) {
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
        w32 w32Var = this.F1;
        if (w32Var != null) {
            w32Var.setSendTransitionProgress(f);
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
        s62 s62Var = this.v1;
        if (s62Var != null) {
            bf bfVar2 = s62Var.A1;
            if (bfVar2 != null) {
                s62Var.A1 = null;
                bfVar2.dismiss();
            }
            f51 f51Var = s62Var.z1;
            if (f51Var != null && f51Var.isShowing()) {
                f51Var.W();
                f51Var.C0();
            }
        }
        s62 s62Var2 = this.w1;
        if (s62Var2 != null) {
            bf bfVar3 = s62Var2.A1;
            if (bfVar3 != null) {
                s62Var2.A1 = null;
                bfVar3.dismiss();
            }
            f51 f51Var2 = s62Var2.z1;
            if (f51Var2 != null && f51Var2.isShowing()) {
                f51Var2.W();
                f51Var2.C0();
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0() && PhotoViewer.s0().e2 == this) {
            PhotoViewer.s0().A(false, true);
        }
        fx1 fx1Var = this.p1;
        if (fx1Var != null) {
            this.p1 = null;
            fx1Var.f(false);
        }
        ny0 ny0Var = this.q1;
        if (ny0Var != null) {
            this.q1 = null;
            if (ny0Var.isShowing()) {
                ny0Var.dismiss();
            }
        }
        this.I4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.r0(false);
        }
        f02 f02Var = this.Q1;
        if (f02Var != null) {
            pm.x1(f02Var.getEditText());
        }
        h02 h02Var = this.b2;
        if (h02Var != null) {
            pm.x1(h02Var.getEditText());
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
            chatAttachAlertPhotoLayout.A0(true);
        }
    }

    public final void W0(boolean z, boolean z2) {
        p02 p02Var;
        wn0 wn0Var = this.k4;
        if (wn0Var.f == z) {
            t84 t84Var = wn0Var.h;
            if (t84Var != null && t84Var.h) {
                return;
            }
            if (wn0Var.e == (z ? 1.0f : 0.0f)) {
                return;
            }
        }
        boolean z3 = z2 && (p02Var = this.d) != null && p02Var.isAttachedToWindow();
        this.l4 = !z3;
        try {
            wn0Var.a(z, z3);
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
            p02 p02Var = this.d;
            byte b = 0;
            animatorSet.playTogether(ObjectAnimator.ofFloat(p02Var, (Property<p02, Float>) View.TRANSLATION_Y, pm.M(10.0f) + (p02Var != null ? p02Var.getMeasuredHeight() : 0)), ObjectAnimator.ofInt(this.f, hp.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(q33.g);
            this.y.addListener(new mz(this, b));
            jq7.e().k(jq7.l1, 512);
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

    public final void Y(t02 t02Var) {
        x52 x52Var = this.z1;
        if (t02Var == x52Var) {
            x52Var.i0 = false;
            ViewPropertyAnimator viewPropertyAnimator = x52Var.g0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                x52Var.g0 = null;
            }
            x52Var.R.setAlpha(0.0f);
            x52Var.b0 = null;
            w52 w52Var = x52Var.P;
            ArrayList arrayList = w52Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((v52) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    u52 u52Var = (u52) arrayList2.get(i2);
                    vna vnaVar = u52Var.s;
                    if (vnaVar != null) {
                        vnaVar.b(u52Var.O.z);
                        u52Var.s = null;
                    }
                }
            }
            arrayList.clear();
            w52Var.c.clear();
            w52Var.h = new ArrayList();
            w52Var.d = new HashMap();
            w52Var.requestLayout();
            x52Var.g0();
        }
        t02Var.setVisibility(8);
        if (t02Var != this.s1) {
            ViewParent parent = t02Var.getParent();
            p02 p02Var = this.d;
            if (parent == p02Var) {
                p02Var.removeView(t02Var);
            }
        }
        t02Var.B();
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
            f12 f12Var = chatAttachAlertPhotoLayout.d;
            chatAttachAlertPhotoLayout.E1 = (f12Var.c2 == 0 || f12Var.J0) ? false : true;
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
            if ((eVar instanceof ku1) && !((ku1) eVar).B()) {
                z2 = true;
                if (this.D4 == z2) {
                    if (z2) {
                        rd7.w1(this.Q2).U1().b();
                    }
                    this.D4 = z2;
                    ImageView imageView = this.F0;
                    imageView.setVisibility(0);
                    ImageView imageView2 = this.H0;
                    imageView2.setVisibility(0);
                    ViewPropertyAnimator scaleY = imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f);
                    q33 q33Var = q33.h;
                    scaleY.setInterpolator(q33Var).setDuration(420L).withEndAction(new sz1(this, z2, b2)).start();
                    imageView2.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(q33Var).setDuration(420L).withEndAction(new sz1(this, z2, b)).start();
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

    @Override // iy0
    public final void a() {
        this.K1.J();
        if (this.k2 != null) {
            n0();
        }
        pm.k2(md6.M0(2131754917, "AccDescrAttachButton"));
        if (this.T2 || this.S2) {
            return;
        }
        J();
    }

    public final void a0(d dVar) {
        String M0 = md6.M0(2131752045, null);
        fy0 fy0Var = this.y2;
        fy0Var.setText(M0);
        this.e2 = false;
        this.E2.setVisibility(8);
        this.c2 = (byte) 1;
        this.J0 = true;
        this.K0 = true;
        this.r1 = false;
        this.N0 = dVar;
        t7 t7Var = this.z2;
        if (t7Var != null) {
            fy0Var.setTranslationY(-pm.M(8.0f));
            t7Var.setVisibility(0);
            t7Var.setClickable(true);
            t7Var.setAlpha(1.0f);
            t7Var.setScaleX(1.0f);
            t7Var.setScaleY(1.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(long j, String str, boolean z, boolean z2) {
        long j2;
        ylc ylcVar;
        efb efbVar;
        LongSparseArray longSparseArray = this.J1;
        byte b = 0;
        if (longSparseArray.get(j) != null && Objects.equals(str, ((z12) longSparseArray.get(j)).getStartCommand())) {
            z12 z12Var = (z12) longSparseArray.get(j);
            if (z12Var.V) {
                z12Var.V = false;
            }
            if (longSparseArray.get(j) == null) {
                ((z12) longSparseArray.get(j)).a0.setSwipeOffsetAnimationDisallowed(true);
                e1((t02) longSparseArray.get(j), -j, z2);
                if (z) {
                    z12 z12Var2 = (z12) longSparseArray.get(j);
                    w8d b2 = rd7.w1(z12Var2.T).b2(Long.valueOf(z12Var2.O));
                    ArrayList<efb> arrayList = ut6.e0(z12Var2.T).b.bots;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            efbVar = null;
                            break;
                        }
                        efb efbVar2 = arrayList.get(i);
                        i++;
                        efbVar = efbVar2;
                        if (efbVar.bot_id == z12Var2.O) {
                            break;
                        }
                    }
                    if (efbVar != null) {
                        pm.i3(new nx1(z12Var2, efbVar.show_in_side_menu ? efbVar.show_in_attach_menu ? md6.a0("BotAttachMenuShortcatAddedAttachAndSide", null, 2131753093, b2.first_name) : md6.a0("BotAttachMenuShortcatAddedSide", null, 2131753092, b2.first_name) : md6.a0("BotAttachMenuShortcatAddedAttach", null, 2131753094, b2.first_name), (byte) 12), 200L);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        e eVar = this.n1;
        if (eVar instanceof ku1) {
            z12 z12Var3 = new z12(this, this.a, getContext());
            z12 z12Var4 = (z12) longSparseArray.get(j);
            if (z12Var4 != null) {
                ArrayList arrayList2 = this.q3;
                if (!arrayList2.contains(z12Var4)) {
                    arrayList2.add(z12Var4);
                }
            }
            longSparseArray.put(j, z12Var3);
            ((z12) longSparseArray.get(j)).setDelegate(new w80(this, z12Var3, str, j));
            ku1 ku1Var = (ku1) eVar;
            n57 replyingMessageObject = ku1Var.e0.getReplyingMessageObject();
            z12 z12Var5 = (z12) longSparseArray.get(j);
            long a = ku1Var.a();
            int i2 = replyingMessageObject != null ? replyingMessageObject.k.id : 0;
            long t7 = ku1Var.t7();
            qx0 qx0Var = z12Var5.M;
            int i3 = this.Q2;
            z12Var5.T = i3;
            z12Var5.P = a;
            z12Var5.O = j;
            z12Var5.R = i2;
            z12Var5.S = t7;
            z12Var5.U = str;
            c8 c8Var = z12Var5.d0;
            if (c8Var != null) {
                ut6.e0(i3);
                c8Var.setVisibility(0);
            }
            qx0Var.setBotUser(rd7.w1(i3).b2(Long.valueOf(j)));
            qx0Var.p(i3, j);
            mee meeVar = new mee();
            meeVar.peer = rd7.w1(i3).n1(a);
            meeVar.bot = rd7.w1(i3).s1(j);
            meeVar.silent = false;
            meeVar.platform = "android";
            if (a < 0) {
                j2 = 0;
                nlb P0 = rd7.w1(i3).P0(-a);
                if (P0 != null && (ylcVar = P0.default_send_as) != null) {
                    meeVar.send_as = rd7.w1(i3).p1(ylcVar);
                }
            } else {
                j2 = 0;
            }
            if (str != null) {
                meeVar.start_param = str;
            }
            if (i2 != 0) {
                u6a.B(i3);
                x3c x3cVar = new x3c();
                x3cVar.reply_to_msg_id = i2;
                meeVar.reply_to = x3cVar;
                if (t7 != j2) {
                    x3cVar.monoforum_peer_id = rd7.w1(i3).n1(t7);
                }
            } else if (t7 != j2) {
                d4c d4cVar = new d4c();
                meeVar.reply_to = d4cVar;
                d4cVar.monoforum_peer_id = rd7.w1(i3).n1(t7);
            }
            JSONObject u = xx0.u(z12Var5.c, false);
            if (u != null) {
                vpb vpbVar = new vpb();
                meeVar.theme_params = vpbVar;
                vpbVar.data = u.toString();
            }
            ConnectionsManager.getInstance(i3).sendRequest(meeVar, new s12(z12Var5, i3, b));
            jq7.f(i3).b(z12Var5, jq7.B1);
        }
        if (longSparseArray.get(j) == null) {
        }
    }

    @Override // iy0
    public final boolean b() {
        return true;
    }

    public final void b0(a12 a12Var, boolean z) {
        boolean z2;
        boolean z3 = this.c2 != 0 || this.f2 || this.J0 || this.R0;
        byte b = 3;
        byte b2 = 2;
        if (z) {
            a12Var.c = md6.M0(2131753911, null);
            a12Var.d = new fs0(this, b2);
            a12Var.e = (byte) 3;
        } else if (this.A2 || z3) {
            fy0 fy0Var = this.y2;
            a12Var.c = fy0Var != null ? fy0Var.getText() : null;
            if (this.Q0 && this.c2 != 2 && this.A2 && !z3) {
                a12Var.d = new fs0(this, b);
                a12Var.e = (byte) 2;
            }
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        boolean z4 = (z || chatAttachAlertPhotoLayout == null) ? false : true;
        a12Var.g = ((z4 || z) && this.A2 && this.c2 == 0 && !this.f2) || (z4 && !this.J0 && !this.f2 && (!(this.c2 == 0 && this.A2) && (this.S2 || this.T2)));
        if (z4 && this.A2 && this.r1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.z0()) {
                z2 = true;
                a12Var.h = z2;
                a12Var.i = (z4 || !this.K0 || this.z2 == null) ? false : true;
            }
        }
        z2 = false;
        a12Var.h = z2;
        a12Var.i = (z4 || !this.K0 || this.z2 == null) ? false : true;
    }

    public final void b1(e eVar) {
        if ((eVar instanceof ku1) && lc2.V(((ku1) eVar).e)) {
            new d41(this.B2, this.a).f(rd7.w1(this.Q2).r4.z1.f(), new nx1(this, eVar, (byte) 6)).j();
        }
    }

    @Override // sz
    public final void c() {
        c0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            eoa eoaVar = this.U3;
            if (eoaVar != null) {
                eoaVar.d();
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
        t02 t02Var;
        if (this.H == 1) {
            tz tzVar = this.i3;
            float f = tzVar.t;
            eoa eoaVar = this.U3;
            if (eoaVar != null) {
                this.U3 = null;
                eoaVar.d();
            }
            AnimatorSet animatorSet = this.V3;
            if (animatorSet != null) {
                this.V3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            n02 n02Var = this.T3;
            n02Var.getClass();
            n02Var.a(this, valueOf);
            this.H = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            jo1 jo1Var = this.W3;
            this.W3 = null;
            if (jo1Var != null) {
                jo1Var.run();
            }
            this.E2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.X3;
            if (valueAnimator != null) {
                this.X3 = null;
                valueAnimator.cancel();
            }
            if (f <= 0.0f || (t02Var = this.K1) == null) {
                tzVar.t = 0.0f;
                t02 t02Var2 = this.K1;
                if (t02Var2 != null) {
                    t02Var2.setTranslationY(0.0f);
                    return;
                }
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
            ofFloat.addUpdateListener(new tl(this, t02Var, (byte) 7));
            ofFloat.addListener(new w5((Object) this, (Object) t02Var, (byte) 15));
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(q33.f);
            this.X3 = ofFloat;
            ofFloat.start();
        }
    }

    public final boolean c1(boolean z, boolean z2) {
        f02 f02Var;
        float f;
        int i;
        t02 t02Var;
        this.w0.a(z, true);
        c02 c02Var = this.P1;
        if (z == (c02Var.getTag() != null)) {
            return false;
        }
        AnimatorSet animatorSet = this.Y1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        c02Var.setTag(z ? 1 : null);
        f02 f02Var2 = this.Q1;
        if (f02Var2.getEditText().isFocused()) {
            j(f02Var2.getEditText());
        }
        f02Var2.m(true);
        this.b2.m(true);
        x32 x32Var = this.l2;
        c02 c02Var2 = this.E2;
        c02 c02Var3 = this.T1;
        if (z) {
            if (!this.R0) {
                c02Var.setVisibility(0);
            }
            c02Var3.setVisibility(0);
        } else if (this.e2 && !x32Var.f) {
            c02Var2.setVisibility(0);
        }
        t02 t02Var2 = this.K1;
        boolean z3 = (t02Var2 == this.s1 || t02Var2 == this.z1) && this.k1;
        b02 b02Var = this.a2;
        e02 e02Var = this.O1;
        j02 j02Var = this.U1;
        if (z2) {
            this.Y1 = new AnimatorSet();
            if (z3) {
                b02Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(e02Var, (Property<e02, Float>) property, (!z || z3) ? 0.0f : 1.0f));
            if (!z || z3) {
                f02Var = f02Var2;
            } else {
                e02Var.setVisibility(0);
                f02Var = f02Var2;
                arrayList.add(ObjectAnimator.ofFloat(e02Var, (Property<e02, Float>) View.TRANSLATION_Y, 0.0f));
            }
            arrayList.add(ObjectAnimator.ofFloat(b02Var, (Property<b02, Float>) property, (z && z3) ? 1.0f : 0.0f));
            Property property2 = View.SCALE_X;
            arrayList.add(ObjectAnimator.ofFloat(c02Var3, (Property<c02, Float>) property2, z ? 1.0f : 0.2f));
            Property property3 = View.SCALE_Y;
            arrayList.add(ObjectAnimator.ofFloat(c02Var3, (Property<c02, Float>) property3, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(c02Var3, (Property<c02, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(j02Var, (Property<j02, Float>) property2, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(j02Var, (Property<j02, Float>) property3, z ? 1.0f : 0.2f));
            if (x32Var.f) {
                arrayList.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) View.TRANSLATION_Y, z ? 0.0f : pm.M(48.0f)));
            } else if (this.e2) {
                arrayList.add(ObjectAnimator.ofFloat(c02Var2, (Property<c02, Float>) View.TRANSLATION_Y, z ? pm.M(36.0f) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(c02Var2, (Property<c02, Float>) property, z ? 0.0f : 1.0f));
            }
            byte b = 3;
            if (z3) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new mz1(this, b));
                arrayList.add(ofFloat);
            }
            this.Y1.playTogether(arrayList);
            this.Y1.setInterpolator(new DecelerateInterpolator());
            this.Y1.setDuration(180L);
            this.Y1.addListener(new z5(this, z, z3, b));
            this.Y1.start();
            i = 0;
        } else {
            f02Var = f02Var2;
            c02Var.setAlpha(z ? 1.0f : 0.0f);
            e02Var.setAlpha((z && z3) ? 1.0f : 0.0f);
            if (!z || z3) {
                f = 0.0f;
                i = 0;
            } else {
                i = 0;
                e02Var.setVisibility(0);
                f = 0.0f;
                e02Var.setTranslationY(0.0f);
            }
            c02Var3.setScaleX(z ? 1.0f : 0.2f);
            c02Var3.setScaleY(z ? 1.0f : 0.2f);
            c02Var3.setAlpha(z ? 1.0f : f);
            b02Var.setVisibility((z && z3) ? i : 8);
            b02Var.setAlpha((z && z3) ? 1.0f : f);
            j02Var.setScaleX(z ? 1.0f : 0.2f);
            j02Var.setScaleY(z ? 1.0f : 0.2f);
            if (x32Var.f) {
                c02Var.setTranslationY(z ? f : pm.M(48.0f));
            } else if (this.e2 && ((t02Var = this.K1) == null || t02Var.X())) {
                c02Var2.setTranslationY(z ? pm.M(84.0f) : f);
            }
            if (!z) {
                c02Var.setVisibility(4);
                c02Var3.setVisibility(4);
            }
            if (z3) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.K1.getSelectedItemsCount());
        }
        j02Var.g(i, z2);
        j02Var.i(e0() + this.K1.getSelectedItemsCount(), this.O2 != null ? 0L : rd7.w1(this.Q2).Q1(k0()), true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) f02Var.getLayoutParams();
        int max = Math.max(pm.M(48.0f), j02Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            f02Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override // sz
    public void d() {
        z02 z02Var = this.g3;
        if (z02Var == null || this.E4) {
            this.F4 = null;
            P0();
        } else {
            o1 o1Var = new o1(this, (byte) 17);
            this.F4 = o1Var;
            z02Var.J(o1Var);
        }
    }

    public final void d0(EditTextBoldCursor editTextBoldCursor, boolean z, int i) {
        if (this.Q) {
            return;
        }
        if (!editTextBoldCursor.isFocusable() || !editTextBoldCursor.isShown()) {
            if (i > 0) {
                pm.i3(new ms1((Object) this, (Object) editTextBoldCursor, z, i, (byte) 1), 50L);
                return;
            } else {
                this.D2 = false;
                return;
            }
        }
        u(true, false);
        editTextBoldCursor.requestFocus();
        if (z) {
            pm.h3(new nx1(this, editTextBoldCursor, (byte) 7));
        }
    }

    public final void d1(t02 t02Var) {
        long j = this.i2;
        l72 l72Var = this.X0;
        if (t02Var == l72Var) {
            j = l72Var.O;
        } else if (t02Var == this.s1) {
            j = 1;
        } else if (t02Var == this.u1) {
            j = 3;
        } else if (t02Var == this.y1) {
            j = 4;
        } else if (t02Var == this.t1) {
            j = 5;
        } else if (t02Var == this.x1) {
            j = 6;
        } else if (t02Var == this.v1) {
            j = 9;
        } else if (t02Var == this.A1) {
            j = 10;
        } else if (t02Var == this.B1) {
            j = 11;
        } else if (t02Var == this.w1) {
            j = 12;
        } else if (t02Var == this.C1) {
            j = 14;
        } else if (t02Var == this.D1) {
            j = 13;
        } else if (t02Var == this.E1) {
            j = 16;
        } else if (t02Var == this.F1) {
            j = 17;
        }
        e1(t02Var, j, true);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != jq7.V0 && i != jq7.f5 && i != jq7.H1) {
            if (i == jq7.o5) {
                this.O0 = rd7.w1(yhf.w0).J0();
            }
        } else {
            y02 y02Var = this.H2;
            if (y02Var != null) {
                y02Var.f();
            }
        }
    }

    @Override // sz, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        h02 h02Var;
        f02 f02Var;
        if (this.K1.x() || this.Q) {
            return;
        }
        t02 t02Var = this.K1;
        w32 w32Var = this.F1;
        byte b = 0;
        boolean z = (t02Var != w32Var || w32Var == null || w32Var.c0 || w32Var.d1 == null) ? false : true;
        this.G1 = z;
        if (!z && (f02Var = this.Q1) != null) {
            j(f02Var.getEditText());
        }
        if (!this.G1 && (h02Var = this.b2) != null) {
            j(h02Var.getEditText());
        }
        e eVar = this.n1;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        boolean z2 = this.I4;
        byte b2 = 14;
        ave aveVar = this.a;
        if (z2 || eVar == null || this.K1.getSelectedItemsCount() <= 0 || this.J0) {
            int i = 0;
            while (true) {
                t02[] t02VarArr = this.I1;
                if (i >= t02VarArr.length) {
                    break;
                }
                t02 t02Var2 = t02VarArr[i];
                if (t02Var2 != null && this.K1 != t02Var2) {
                    t02Var2.x();
                }
                i++;
            }
            pm.t3(this, im2.p(eve.u0(eve.U6, aveVar), 0), true, new lz1(this, b2));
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
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, eVar.getParentActivity());
        String M0 = md6.M0(2131751322, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131751323, null);
        alertDialog$Builder.j(md6.M0(2131751329, null), new lz1(this, b));
        byte b3 = 3;
        alertDialog$Builder.g(md6.M0(2131752532, null), new lz1(this, b3));
        bfVar.setOnCancelListener(new ht0(this, b3));
        bfVar.R = new n1(this, b2);
        this.H4 = bfVar;
        bfVar.show();
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            fwe.X(textView, eve.k7, aveVar);
        }
    }

    public final int e0() {
        r57 r57Var;
        p57 p57Var;
        e eVar = this.n1;
        if (!(eVar instanceof ku1) || (r57Var = ((ku1) eVar).C5) == null || (p57Var = r57Var.b) == null) {
            return 0;
        }
        return p57Var.g.size();
    }

    public final void e1(t02 t02Var, long j, boolean z) {
        k52 k52Var;
        k52 k52Var2;
        int i;
        f12 f12Var = this;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (f12Var.C2 == null && f12Var.L1 == null && f12Var.Y1 == null) {
            t02 t02Var2 = f12Var.K1;
            if (t02Var2 == t02Var) {
                t02Var2.V();
                return;
            }
            s62 s62Var = f12Var.w1;
            e eVar = f12Var.n1;
            if (t02Var == s62Var && !yhf.h(f12Var.Q2).p()) {
                new gn8(eVar, 39, false).show();
                return;
            }
            f12Var.z0.a(j == 1, z);
            f12Var.B0.c(Long.valueOf(j), z);
            f12Var.K2 = false;
            f12Var.I2 = false;
            f12Var.M2 = 0.0f;
            f12Var.L2.setVisibility(8);
            RadialProgressView radialProgressView = f12Var.J2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            c02 c02Var = f12Var.E2;
            c02Var.setAlpha(1.0f);
            c02Var.setTranslationY(f12Var.M2);
            int i2 = 0;
            while (true) {
                LongSparseArray longSparseArray = f12Var.J1;
                if (i2 >= longSparseArray.size()) {
                    break;
                }
                ((z12) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
                i2++;
            }
            f12Var.i2 = j;
            d02 d02Var = f12Var.F2;
            int childCount = d02Var.getChildCount();
            int i3 = 0;
            while (i3 < childCount) {
                View childAt = d02Var.getChildAt(i3);
                float f2 = f;
                if (childAt instanceof v02) {
                    ((v02) childAt).b(true);
                } else if (childAt instanceof u02) {
                    ((u02) childAt).a(true);
                }
                i3++;
                f = f2;
            }
            float f3 = f;
            f12Var.L1 = t02Var;
            sja sjaVar = f12Var.k2;
            if (sjaVar != null) {
                sjaVar.x(false);
            }
            x32 x32Var = f12Var.l2;
            if (x32Var.d == f3) {
                f12Var.p1(f12Var.L1);
            }
            boolean z2 = f12Var.L1.r() != 0;
            if (x32Var.g != z2) {
                x32Var.g = z2;
                x32Var.a();
            }
            f12Var.R();
            f12Var.K1.C();
            t02 t02Var3 = f12Var.L1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f12Var.s1;
            if (t02Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            f12Var.L1.T(f12Var.K1);
            f12Var.L1.setVisibility(0);
            f12Var.A(f12Var.L1);
            f12Var.I();
            if (t02Var.getParent() != null) {
                f12Var.d.removeView(f12Var.L1);
            }
            int indexOfChild = f12Var.d.indexOfChild(f12Var.K1);
            if (f12Var.L1.getParent() != f12Var.d) {
                O0(f12Var.L1);
                p02 p02Var = f12Var.d;
                t02 t02Var4 = f12Var.L1;
                if (t02Var4 != f12Var.x1) {
                    indexOfChild++;
                }
                p02Var.addView(t02Var4, indexOfChild, f2i.c(-1.0f, -1));
            }
            fs0 fs0Var = new fs0(f12Var, (byte) 7);
            t02 t02Var5 = f12Var.K1;
            boolean z3 = t02Var5 instanceof x52;
            n02 n02Var = f12Var.m1;
            if (z3 || (f12Var.L1 instanceof x52)) {
                int max = Math.max(f12Var.L1.getWidth(), f12Var.K1.getWidth());
                t02 t02Var6 = f12Var.L1;
                if (t02Var6 instanceof x52) {
                    t02Var6.setTranslationX(max);
                    t02 t02Var7 = f12Var.K1;
                    if ((t02Var7 instanceof ChatAttachAlertPhotoLayout) && (k52Var2 = ((ChatAttachAlertPhotoLayout) t02Var7).h0) != null) {
                        k52Var2.setVisibility(4);
                    }
                } else {
                    f12Var.K1.setTranslationX(-max);
                    t02 t02Var8 = f12Var.L1;
                    if (t02Var8 == chatAttachAlertPhotoLayout && (k52Var = ((ChatAttachAlertPhotoLayout) t02Var8).h0) != null) {
                        k52Var.setVisibility(0);
                    }
                }
                f12Var.L1.setAlpha(1.0f);
                f12Var.K1.setAlpha(1.0f);
                t02 t02Var9 = f12Var.K1;
                if (z) {
                    n02Var.getClass();
                    n02Var.a(t02Var9, valueOf);
                    f12Var.d.getViewTreeObserver().addOnPreDrawListener(new mg1(f12Var, t02Var, fs0Var, (byte) 1));
                } else {
                    t02Var9.D(1.0f);
                    f12Var.L1.D(1.0f);
                    f12Var.K1.u();
                    f12Var.L1.u();
                    f12Var.d.invalidate();
                    t02 t02Var10 = f12Var.K1;
                    Float valueOf2 = Float.valueOf(1.0f);
                    n02Var.getClass();
                    n02Var.a(t02Var10, valueOf2);
                    fs0Var.run();
                }
            } else if (z) {
                AnimatorSet animatorSet = f12Var.s2;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    f12Var.s2 = null;
                }
                f12Var.V0 = false;
                if (x32Var.f) {
                    x32Var.f = false;
                    f12Var.x0.a(false, true);
                    if (f12Var.e2 && f12Var.P1.getTag() == null) {
                        c02Var.setVisibility(0);
                    }
                    if (eVar != null) {
                        pm.q3(f12Var, eVar.isLightStatusBar());
                    }
                }
                f12Var.S();
                tz tzVar = f12Var.i3;
                tzVar.p = Math.max(tzVar.k[0], f3);
                tzVar.q = tzVar.u;
                tzVar.n = f3;
                tzVar.o = f3;
                tzVar.m = true;
                f12Var.L1.setAlpha(f3);
                t02 t02Var11 = f12Var.K1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat(f12Var.K1, n02Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(x32Var, x32.i, x32Var.d, 0.0f));
                animatorSet2.setDuration(180L);
                animatorSet2.setInterpolator(q33.f);
                f12Var = this;
                animatorSet2.addListener(new m02(f12Var, tzVar, fs0Var, t02Var11, (byte) 0));
                f12Var.C2 = animatorSet2;
                t02 t02Var12 = f12Var.K1;
                n02Var.getClass();
                n02Var.a(t02Var12, valueOf);
                animatorSet2.start();
            } else {
                t02Var5.setAlpha(f3);
                fs0Var.run();
                f12Var.u1();
                f12Var.d.invalidate();
            }
            a aVar = f12Var.j2;
            if (aVar != null) {
                boolean z4 = t02Var instanceof z12;
                z12 z12Var = z4 ? (z12) t02Var : null;
                if (z12Var == null || !z12Var.l0) {
                    i = 0;
                    if (f12Var.o3) {
                        f12Var.o3 = false;
                        f12Var.e1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        f12Var.v1();
                        f12Var.B0();
                    }
                } else {
                    int customActionBarColorKey = z12Var.getCustomActionBarColorKey();
                    ave aveVar = f12Var.a;
                    int u0 = customActionBarColorKey >= 0 ? eve.u0(customActionBarColorKey, aveVar) : z12Var.getCustomActionBarBackground();
                    boolean z5 = z12Var.o0;
                    f12Var.e1 = z5;
                    f12Var.p3 = u0;
                    f12Var.o3 = true;
                    tw0 tw0Var = new tw0();
                    tw0Var.i((SparseIntArray) tw0Var.b, z5 ? u0 : 0, aveVar);
                    tw0Var.i((SparseIntArray) tw0Var.c, z5 ? u0 : 0, aveVar);
                    aVar.updateColors();
                    tw0Var.h(aVar, 1.0f);
                    aVar.invalidate();
                    if (sjaVar != null) {
                        int c = tw0Var.c(eve.A6);
                        sjaVar.setTitleColor(c);
                        i = 0;
                        sjaVar.d0(c, false);
                        sjaVar.c0(tw0Var.c(eve.o8), false);
                        sjaVar.i0();
                    } else {
                        i = 0;
                    }
                    f12Var.M(u0);
                }
                aVar.setForcedMenuWidth((j == 1 || j == 6 || j == 17 || z4) ? pm.M(46.0f) : j == 4 ? pm.M(84.0f) : i);
            }
        }
    }

    @Override // s84
    public final void f0(float f, int i) {
        if (i == 6 && f == 0.0f && !this.l4) {
            D(true);
        }
    }

    public final void f1(boolean z, Boolean bool) {
        f12 f12Var;
        if (this.v1 == null) {
            f12Var = this;
            s62 s62Var = new s62(f12Var, getContext(), false, this.a, bool);
            f12Var.v1 = s62Var;
            f12Var.I1[1] = s62Var;
            s62Var.setDelegate(new lz1(f12Var, (byte) 18));
        } else {
            f12Var = this;
        }
        f12Var.e1(f12Var.v1, 9L, z);
    }

    @Override // sz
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

    public final View[] g0() {
        c02 c02Var;
        c02 c02Var2;
        c02 c02Var3;
        xo xoVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.s3;
        if (viewArr != null || (c02Var = this.P1) == null || (c02Var2 = this.T1) == null || (c02Var3 = this.E2) == null || (xoVar = this.L2) == null || (radialProgressView = this.J2) == null) {
            return viewArr;
        }
        View[] viewArr2 = {c02Var, c02Var2, c02Var3, xoVar, radialProgressView};
        this.s3 = viewArr2;
        return viewArr2;
    }

    public final void g1(int i) {
        b12 b12Var = this.r3;
        int i2 = b12Var.c - i;
        if (i2 > 0) {
            t02 t02Var = this.K1;
            RecyclerView keyboardList = t02Var != null ? t02Var.getKeyboardList() : null;
            if (keyboardList != null && keyboardList.isShown() && keyboardList.getLayoutManager() != null) {
                i2 = Math.min(i2, Math.max(0, keyboardList.canScrollVertically(1) ? (keyboardList.computeVerticalScrollRange() - keyboardList.computeVerticalScrollOffset()) - keyboardList.computeVerticalScrollExtent() : 0));
            }
            if (i2 > 0) {
                b12Var.c -= i2;
                this.d.requestLayout();
            }
        }
    }

    @Override // sz
    public final ArrayList h() {
        ArrayList<hwe> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            t02[] t02VarArr = this.I1;
            if (i >= t02VarArr.length) {
                arrayList.add(new hwe(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.c5));
                return arrayList;
            }
            t02 t02Var = t02VarArr[i];
            if (t02Var != null && (themeDescriptions = t02Var.getThemeDescriptions()) != null) {
                arrayList.addAll(themeDescriptions);
            }
            i++;
        }
    }

    public final jlb h0() {
        e eVar = this.n1;
        return eVar instanceof ku1 ? ((ku1) eVar).e : rd7.w1(this.Q2).O0(Long.valueOf(-this.d1));
    }

    public final void h1(boolean z) {
        this.y3 = false;
        t02 t02Var = this.x3;
        if (t02Var != null) {
            this.x3 = null;
            t02Var.G();
        }
        t02 t02Var2 = this.K1;
        if (t02Var2 == null) {
            return;
        }
        this.x3 = t02Var2;
        b12 b12Var = this.r3;
        int i = b12Var.a;
        int i2 = this.e0;
        if (i2 < 0) {
            i2 = this.W.g;
        }
        this.z3 = Math.max(i, Math.max(0, i2 - this.W.e));
        this.A3 = b12Var.a;
        this.B3 = z;
        if ((this.K1 instanceof z12) && !this.K2) {
            this.E2.setVisibility(z ? 8 : 0);
        }
        this.x3.H(z);
    }

    public final float i0() {
        return r3.getMeasuredHeight() - ((1.0f - this.P1.getAlpha()) * (r3.getMeasuredHeight() - pm.M(84.0f)));
    }

    public final void i1() {
        t02 t02Var;
        int i;
        if (this.Q1 == null || this.b2 == null || (t02Var = this.K1) == null) {
            return;
        }
        if (t02Var.getOwnEmojiPanelView() != null) {
            i = this.K1.q() ? this.K1.getOwnEmojiPadding() : 0;
        } else {
            zu3 j0 = j0();
            int emojiPadding = j0.e ? j0.getEmojiPadding() : 0;
            if (j0.Q) {
                this.t3 = true;
            }
            i = emojiPadding;
        }
        jz jzVar = this.K;
        if (i <= 0) {
            if (jzVar.w == 0 || this.u3) {
                return;
            }
            this.u3 = true;
            jzVar.i(this.t3 && !this.J);
            return;
        }
        this.t3 = false;
        if (jzVar.w != i || jzVar.s == 1 || this.u3) {
            this.u3 = false;
            jzVar.g(i);
            t0(r0());
        }
    }

    public final zu3 j0() {
        t02 t02Var;
        return (this.k1 && ((t02Var = this.K1) == this.s1 || t02Var == this.z1)) ? this.b2 : this.Q1;
    }

    public final long k0() {
        e eVar = this.n1;
        return eVar instanceof ku1 ? ((ku1) eVar).a() : this.d1;
    }

    public final void k1(boolean z, boolean z2) {
        t02 t02Var;
        this.x0.a(z, z2);
        x32 x32Var = this.l2;
        if (z != x32Var.f) {
            x32Var.f = z;
            AnimatorSet animatorSet = this.s2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.s2 = null;
            }
            c02 c02Var = this.E2;
            if (!z && this.e2 && this.P1.getTag() == null) {
                c02Var.setVisibility(0);
            }
            e eVar = this.n1;
            if (eVar != null) {
                if (z) {
                    pm.q3(this, im2.h(eve.u0(this.k3 ? eve.ch : eve.b5, this.a)) > 0.699999988079071d);
                } else {
                    pm.q3(this, eVar.isLightStatusBar());
                }
            }
            if (!z2) {
                if (z && this.e2 && ((t02Var = this.K1) == null || t02Var.X())) {
                    c02Var.setVisibility(4);
                }
                x32Var.b(z ? 1.0f : 0.0f);
                return;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.s2 = animatorSet2;
            animatorSet2.setDuration((long) (Math.abs((z ? 1.0f : 0.0f) - x32Var.d) * 180.0f));
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(x32Var, x32.i, z ? 1.0f : 0.0f));
            this.s2.playTogether(arrayList);
            this.s2.addListener(new a8((Object) this, z, (byte) 14));
            this.s2.setInterpolator(q33.g);
            this.s2.setDuration(220L);
            this.s2.start();
        }
    }

    public final int l0() {
        b02 b02Var;
        int N0 = N0() + pm.M(7.0f);
        return (!this.k1 || (b02Var = this.a2) == null || b02Var.getVisibility() != 0 || b02Var.getAlpha() <= 0.0f) ? N0 : pm.Y1(b02Var.getAlpha(), N0, b02Var.getMeasuredHeight() + pm.M(11.0f) + pm.M(1.0f) + m0());
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.S1;
        f02 f02Var = this.Q1;
        f02Var.getLocationOnScreen(iArr);
        if (this.J4 != null) {
            t02 t02Var = this.K1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if ((t02Var == chatAttachAlertPhotoLayout || t02Var == this.z1) && this.k1) {
                b02 b02Var = this.a2;
                alpha = (b02Var.getAlpha() * b02Var.getMeasuredHeight()) + (b02Var.getY() - this.J4.getTop());
            } else {
                alpha = (-f02Var.getHeight()) - this.r3.a;
            }
            if (Math.abs(this.J4.getTranslationY() - alpha) > 0.5f) {
                this.J4.setTranslationY(alpha);
                this.J4.invalidate();
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.m0();
                }
            }
        }
        Q();
    }

    public final int m0() {
        return (pm.M(6.0f) + (pm.M(23.0f) + ((N0() / 2) - pm.M(1.0f)))) - pm.M(11.0f);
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
            j02 j02Var = this.U1;
            if (selectedItemsCount == 0) {
                j02Var.g(0, i != 0);
                c1(false, i != 0);
            } else {
                if (c1(true, i != 0) || i == 0) {
                    j02Var.g(selectedItemsCount, i != 0);
                    j02Var.a();
                } else {
                    j02Var.g(selectedItemsCount, true);
                    j02Var.a();
                }
            }
            this.K1.O(selectedItemsCount);
            O(i != 0);
            if (this.K1 == this.s1 && ((this.n1 instanceof ku1) || this.c2 != 0 || this.f2)) {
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
            n57 n57Var = this.O2;
            long Q1 = (n57Var == null || n57Var.F5()) ? rd7.w1(this.Q2).Q1(k0()) : 0L;
            t02 t02Var = this.K1;
            j02Var.i(e0() + (t02Var != null ? t02Var.getSelectedItemsCount() : 0), Q1, true);
            f02 f02Var = this.Q1;
            if (f02Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) f02Var.getLayoutParams();
                int max = Math.max(pm.M(48.0f), j02Var.l());
                if (marginLayoutParams.rightMargin != max) {
                    marginLayoutParams.rightMargin = max;
                    f02Var.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public final bka n0() {
        if (this.d == null) {
            return null;
        }
        if (this.n2 == null) {
            bka bkaVar = new bka(getContext());
            this.n2 = bkaVar;
            this.d.addView(bkaVar, f2i.c(-1.0f, -1));
        }
        return this.n2;
    }

    public final void n1(float f) {
        int i = 0;
        while (i < 2) {
            zu3 zu3Var = i == 0 ? this.Q1 : this.b2;
            d24 emojiView = zu3Var != null ? zu3Var.getEmojiView() : null;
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

    public final int o0(t02 t02Var) {
        int q0 = (q0() + t02Var.getButtonsHideOffset()) - pm.M(13.0f);
        return t02Var == this.s1 ? Math.min(q0, l0()) : q0;
    }

    public final void o1() {
        t15 t15Var = this.g1;
        if (t15Var != null) {
            t15Var.updateColors();
            t15Var.invalidateSelf();
        }
        t15 t15Var2 = this.f1;
        if (t15Var2 != null) {
            t15Var2.updateColors();
            t15Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j1;
            if (i >= arrayList.size()) {
                return;
            }
            ((t15) arrayList.get(i)).updateColors();
            ((t15) arrayList.get(i)).invalidateSelf();
            i++;
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        sja sjaVar;
        if (this.W0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
                return;
            }
            return;
        }
        if (this.m2 && (sjaVar = this.k2) != null && sjaVar.S()) {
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
        if (j0() == null || !j0().e) {
            super.onBackPressed();
        } else {
            j0().m(true);
        }
    }

    @Override // sz, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.n1;
        if (eVar != null) {
            pm.q3(this, eVar.isLightStatusBar());
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.K1.P(i)) {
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
        boolean z = this.k3;
        ave aveVar = this.a;
        if (z) {
            return eve.u0(eve.ch, aveVar);
        }
        boolean a = aveVar != null ? aveVar.a() : eve.I.o();
        Iterator it = this.B0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            g86 g86Var = (g86) it.next();
            long longValue = ((Long) g86Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += g86Var.c();
            }
        }
        return im2.f(s3i.a(f, 0.0f, 1.0f), eve.u0(eve.b5, aveVar), eve.u0(a ? eve.U6 : eve.c5, aveVar));
    }

    public final void p1(t02 t02Var) {
        sja sjaVar;
        boolean z = t02Var == null || t02Var.a0();
        x32 x32Var = this.l2;
        if (x32Var != null && x32Var.h != z) {
            x32Var.h = z;
            x32Var.a();
        }
        if (this.m2 != z) {
            this.m2 = z;
            if (!z && (sjaVar = this.k2) != null) {
                sjaVar.x(false);
            }
            this.j2.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b4  */
    @Override // sz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        float c;
        p02 p02Var;
        float a;
        int i;
        int i2;
        if (this.d == null || g0() == null || this.K1 == null) {
            return;
        }
        jz jzVar = this.K;
        t84 t84Var = jzVar.a;
        jkf jkfVar = jzVar.d;
        float f = (t84Var.h && jzVar.s != 1 && this.W.g == 0) ? jkfVar.d.a : jzVar.w;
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
            c = jkfVar.d.a;
        } else {
            if (jzVar.H != null && jzVar.K > 0) {
                float f3 = this.W.g;
                float f4 = jzVar.J;
                if (f3 < f4) {
                    c = Math.max(f4, Math.min(jzVar.w, jkfVar.d.a));
                }
            }
            c = jzVar.c();
        }
        this.d0 = c;
        int max2 = Math.max(0, Math.round(c) - this.W.e);
        E(max2);
        n1(c);
        l1();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null && this.K1 == chatAttachAlertPhotoLayout) {
            chatAttachAlertPhotoLayout.m0();
        }
        int max3 = Math.max(0, r0() - this.W.e);
        b12 b12Var = this.r3;
        boolean z2 = b12Var.e == 0 && max3 > 0;
        b12Var.e = max3;
        t02 t02Var = this.K1;
        RecyclerView keyboardList = (max3 <= 0 || !H(t02Var)) ? null : t02Var.getKeyboardList();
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
        if (z2 && this.H3 == null && !this.V0 && this.L1 == null && this.C2 == null && H(t02Var)) {
            int currentItemTop = t02Var.getCurrentItemTop();
            int o0 = o0(t02Var);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                RecyclerView keyboardList2 = t02Var.getKeyboardList();
                keyboardList2.I0();
                this.H3 = keyboardList2;
                this.I3 = currentItemTop;
                this.J3 = o0;
                this.K3 = Math.max(1, max3 - max2);
                this.L3 = max2;
                this.G3 = false;
                t1();
                if (!k() && !jzVar.a.h && Math.abs(this.d0 - r0()) < 1.0f) {
                    int i4 = this.J3;
                    if (currentItemTop <= i4) {
                        this.H3 = null;
                    } else {
                        this.G3 = true;
                        keyboardList2.D0(currentItemTop - i4, jq7.Y3, q33.h);
                    }
                    if (this.x3 != null) {
                        if (!this.B3 || (i = this.z3) <= (i2 = this.A3)) {
                            int i5 = this.z3;
                            a = i5 > 0 ? s3i.a(max2 / i5, 0.0f, 1.0f) : x0() ? 1.0f : 0.0f;
                        } else {
                            a = s3i.a((max2 - i2) / (i - i2), 0.0f, 1.0f);
                        }
                        t02 t02Var2 = this.x3;
                        int i6 = this.e0;
                        if (i6 < 0) {
                            i6 = this.W.g;
                        }
                        t02Var2.F(a, Math.max(0, i6 - this.W.e) - b12Var.a);
                    }
                    int r0 = r0();
                    t0(r0);
                    if (this.y3 && (p02Var = this.d) != null && !p02Var.isLayoutRequested()) {
                        this.d.requestLayout();
                    }
                    if (!k() || Math.abs(c - r0) >= 1.0f) {
                    }
                    t0(r0);
                    if (jzVar.w == 0) {
                        boolean z3 = this.u3;
                        zu3 zu3Var = this.b2;
                        zu3 zu3Var2 = this.Q1;
                        if (z3) {
                            if (zu3Var2 != null) {
                                zu3Var2.e();
                            }
                            if (zu3Var != null) {
                                zu3Var.e();
                            }
                        }
                        int i7 = 0;
                        while (i7 < 2) {
                            zu3 zu3Var3 = i7 == 0 ? zu3Var2 : zu3Var;
                            if (zu3Var3 != null && zu3Var3.getEmojiView() != null && zu3Var3.getEmojiView().getVisibility() != 8 && !zu3Var3.e && !zu3Var3.Q) {
                                zu3Var3.k();
                                zu3Var3.getEmojiView().setTranslationY(0.0f);
                            }
                            i7++;
                        }
                    }
                    g1(r0);
                    if (this.J) {
                        int i8 = b12Var.d;
                        int i9 = this.W.g;
                        if (i8 != i9) {
                            b12Var.d = i9;
                            this.d.requestLayout();
                            if ((this.K1 instanceof z12) && !this.K2) {
                                int i10 = 0;
                                while (true) {
                                    LongSparseArray longSparseArray = this.J1;
                                    if (i10 >= longSparseArray.size()) {
                                        break;
                                    }
                                    ((z12) longSparseArray.valueAt(i10)).setMeasureOffsetY(pm.M(84.0f));
                                    i10++;
                                }
                            }
                            t02 t02Var3 = this.K1;
                            if (t02Var3 != null) {
                                View findFocus = t02Var3.findFocus();
                                if (findFocus instanceof EditText) {
                                    findFocus.requestRectangleOnScreen(new Rect(0, 0, findFocus.getWidth(), findFocus.getHeight()), false);
                                }
                            }
                        }
                    }
                    t02 t02Var4 = this.x3;
                    if (t02Var4 != null) {
                        this.x3 = null;
                        t02Var4.G();
                        this.d.requestLayout();
                        return;
                    }
                    return;
                }
            }
        }
        RecyclerView recyclerView2 = this.H3;
        if (recyclerView2 != null && !this.G3) {
            if (t02Var != null && t02Var.getKeyboardList() == recyclerView2 && this.L1 == null && recyclerView2.K) {
                int currentItemTop2 = t02Var.getCurrentItemTop();
                if (currentItemTop2 != Integer.MAX_VALUE) {
                    if (max3 == 0) {
                        int i11 = this.J3;
                        if (currentItemTop2 <= i11) {
                            this.H3 = null;
                        } else {
                            this.G3 = true;
                            recyclerView2.D0(currentItemTop2 - i11, jq7.Y3, q33.h);
                        }
                    } else {
                        float a2 = s3i.a((max2 - this.L3) / this.K3, 0.0f, 1.0f);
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
        int r02 = r0();
        t0(r02);
        if (this.y3) {
            this.d.requestLayout();
        }
        if (k()) {
        }
    }

    public final int q0() {
        b02 b02Var = this.a2;
        return r0 + (b02Var != null ? (int) (b02Var.getAlpha() * b02Var.getMeasuredHeight()) : 0);
    }

    public final void q1(t02 t02Var, int i) {
        int currentItemTop;
        t02 t02Var2;
        if (t02Var == null || (currentItemTop = t02Var.getCurrentItemTop()) == Integer.MAX_VALUE) {
            return;
        }
        boolean z = false;
        if (t02Var == this.K1) {
            this.b4 = currentItemTop;
            RecyclerView recyclerView = this.H3;
            if (recyclerView != null && (currentItemTop <= this.J3 || (this.G3 && recyclerView.getScrollState() == 0))) {
                this.H3 = null;
                this.G3 = false;
            }
            t1();
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t02Var.getLayoutParams();
        int h = op1.h(11.0f, layoutParams == null ? 0 : layoutParams.topMargin, currentItemTop);
        t02 t02Var3 = this.K1;
        char c = t02Var3 == t02Var ? (char) 0 : (char) 1;
        if ((t02Var3 instanceof x52) || (this.L1 instanceof x52)) {
            Object obj = this.C2;
            if ((obj instanceof eoa) && ((eoa) obj).f) {
                z = true;
            }
        }
        int[] iArr = this.i3.b;
        if (iArr[c] != h || z) {
            iArr[c] = h;
            this.d.invalidate();
        }
        if (i == 0 || t02Var != (t02Var2 = this.K1)) {
            return;
        }
        RecyclerView keyboardList = t02Var2 != null ? t02Var2.getKeyboardList() : null;
        if (keyboardList == null || keyboardList.getScrollState() == 0 || k() || this.r3.c <= r0()) {
            return;
        }
        g1(r0());
    }

    public final int r0() {
        int i = this.e0;
        if (i < 0) {
            i = this.W.g;
        }
        return Math.max(i, this.K.w);
    }

    public final void r1(boolean z) {
        ii7 ii7Var;
        if (this.s1 == null || (ii7Var = this.u2) == null) {
            return;
        }
        boolean z2 = !ChatAttachAlertPhotoLayout.j0();
        ii7Var.e = z2;
        if (!z) {
            ii7Var.f.a(z2);
        }
        ii7Var.invalidateSelf();
        D(true);
    }

    public final float s0(tz tzVar) {
        float N0 = N0() - ((r0 - pm.M(46.0f)) / 2.0f);
        return Math.max(N0, (tzVar.u - this.a2.getTop()) + pm.V1(pm.Y1(this.j4, pm.M(13.0f), m0()) + pm.M(9.0f), N0 - pm.M(1.0f), this.j4));
    }

    public final void s1(boolean z) {
        t02 t02Var = this.s1;
        if (!z) {
            d1(t02Var);
            return;
        }
        if (this.Q0) {
            if (this.z1 == null) {
                Context context = getContext();
                ave aveVar = this.C0;
                if (aveVar == null) {
                    aveVar = this.a;
                }
                x52 x52Var = new x52(this, aveVar, context);
                x52Var.S = 0.0f;
                x52Var.T = 0.0f;
                x52Var.U = 0.0f;
                x52Var.V = 0.0f;
                x52Var.W = 0.0f;
                x52Var.a0 = 0.0f;
                x52Var.b0 = null;
                x52Var.c0 = false;
                x52Var.e0 = 0.0f;
                x52Var.i0 = false;
                x52Var.k0 = TLObject.FLAG_31;
                x52Var.l0 = false;
                f12 f12Var = x52Var.d;
                x52Var.m0 = !f12Var.o();
                x52Var.M = aveVar;
                x52Var.n = true;
                x52Var.setWillNotDraw(false);
                TextView textView = new TextView(context);
                x52Var.R = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = eve.d5;
                ave aveVar2 = x52Var.c;
                fwe.X(textView, i, aveVar2);
                textView.setText(md6.M0(2131753911, null));
                textView.setTypeface(pm.o());
                textView.setCompoundDrawablePadding(pm.M(4.0f));
                textView.setPadding(0, 0, pm.M(10.0f), 0);
                textView.setAlpha(0.0f);
                pv pvVar = new pv(x52Var, context, aveVar2, (byte) 10);
                x52Var.N = pvVar;
                pvVar.setAdapter(new xs(x52Var, (byte) 4));
                h66 h66Var = new h66(1, false);
                x52Var.O = h66Var;
                pvVar.setLayoutManager(h66Var);
                pvVar.setClipChildren(false);
                pvVar.setClipToPadding(false);
                pvVar.setOverScrollMode(2);
                pvVar.setVerticalScrollBarEnabled(false);
                w52 w52Var = new w52(x52Var, context);
                x52Var.P = w52Var;
                w52Var.setClipToPadding(true);
                w52Var.setClipChildren(true);
                x52Var.addView(pvVar, f2i.c(-1.0f, -1));
                x52Var.setBlur3Capture(pvVar);
                x52Var.h0 = f12Var.s1;
                w52Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x52Var.h0;
                w52Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                w52Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                w52Var.c();
                UndoView undoView = new UndoView(context, null, false, f12Var.C0);
                x52Var.Q = undoView;
                undoView.setEnterOffsetMargin(pm.M(32.0f));
                x52Var.addView(undoView, f2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                x52Var.f0 = context.getResources().getDrawable(R.drawable.play_mini_video);
                this.z1 = x52Var;
                x52Var.bringToFront();
            }
            t02 t02Var2 = this.K1;
            x52 x52Var2 = this.z1;
            if (t02Var2 != x52Var2) {
                t02Var = x52Var2;
            }
            d1(t02Var);
        }
    }

    @Override // sz, android.app.Dialog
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
            B0();
        }
    }

    public final void t0(int i) {
        b12 b12Var = this.r3;
        if (i > b12Var.c) {
            b12Var.c = i;
            p02 p02Var = this.d;
            if (p02Var != null) {
                p02Var.requestLayout();
            }
        }
    }

    public final void t1() {
        boolean z;
        t02 t02Var = this.K1;
        if (t02Var == null || this.l2 == null || this.b4 == Integer.MAX_VALUE || this.i3.m) {
            return;
        }
        t02 t02Var2 = this.L1;
        if (t02Var2 == null || !((t02Var instanceof x52) || (t02Var2 instanceof x52))) {
            this.c4 = q0();
            if (this.H3 == null) {
                if (s98.e(13.0f, q0(), this.b4) > this.K1.getButtonsHideOffset()) {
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

    public final void u0() {
        zu3 j0;
        this.O3 = true;
        I();
        p02 p02Var = this.d;
        View findFocus = p02Var != null ? p02Var.findFocus() : null;
        if (findFocus != null && this.J) {
            j(findFocus);
        }
        t02 t02Var = this.K1;
        if ((t02Var == null || !t02Var.m()) && (j0 = j0()) != null && j0.e) {
            j0.m(true);
        }
    }

    public final void u1() {
        b02 b02Var = this.a2;
        if (b02Var == null) {
            return;
        }
        b02Var.setTranslationY(s0(this.i3));
        if (this.k1) {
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
        w8d w8dVar;
        jlb jlbVar;
        boolean z;
        f12 f12Var;
        q24 q24Var;
        k52 k52Var;
        cu4 cu4Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        t02 t02Var;
        t02 t02Var2;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2;
        boolean isShowing = isShowing();
        x32 x32Var = this.l2;
        c02 c02Var = this.E2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = this.s1;
        if (!isShowing) {
            Object obj = this.C2;
            if (obj != null) {
                this.C2 = null;
                if (obj instanceof Animator) {
                    ((Animator) obj).cancel();
                } else if (obj instanceof eoa) {
                    ((eoa) obj).d();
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
                eoa eoaVar = this.U3;
                if (eoaVar != null) {
                    this.U3 = null;
                    eoaVar.d();
                }
                AnimatorSet animatorSet2 = this.V3;
                if (animatorSet2 != null) {
                    this.V3 = null;
                    animatorSet2.cancel();
                }
                t02 t02Var3 = this.L1;
                if (t02Var3 != null) {
                    this.L1 = null;
                    t02 t02Var4 = this.K1;
                    if (t02Var3 == chatAttachAlertPhotoLayout3) {
                        if (t02Var4 != null && t02Var4 != chatAttachAlertPhotoLayout3) {
                            Y(t02Var4);
                        }
                        this.K1 = chatAttachAlertPhotoLayout3;
                        this.v4 = true;
                    } else if (t02Var3 != t02Var4) {
                        Y(t02Var3);
                        if (this.K1 == chatAttachAlertPhotoLayout3) {
                            this.v4 = true;
                        }
                    }
                }
                t02 t02Var5 = this.K1;
                x52 x52Var = this.z1;
                if (t02Var5 == x52Var && x52Var != null) {
                    Y(x52Var);
                    this.K1 = chatAttachAlertPhotoLayout3;
                    this.v4 = true;
                }
                this.l1 = 0.0f;
                t02[] t02VarArr = {chatAttachAlertPhotoLayout3, this.z1};
                for (int i = 0; i < 2; i++) {
                    t02 t02Var6 = t02VarArr[i];
                    if (t02Var6 != null) {
                        t02Var6.setTranslationX(0.0f);
                        t02Var6.setTranslationY(0.0f);
                        t02Var6.setAlpha(1.0f);
                    }
                }
                R();
                sja sjaVar = this.k2;
                if (sjaVar != null) {
                    sjaVar.x(false);
                }
                if (x32Var != null) {
                    x32Var.f = false;
                    x32Var.b(0.0f);
                    if (x32Var.e != 0.0f) {
                        x32Var.e = 0.0f;
                        x32Var.a();
                    }
                }
                this.x0.a(false, false);
                this.j4 = 0.0f;
                t02 t02Var7 = this.m4;
                this.m4 = null;
                if (t02Var7 != null) {
                    t02Var7.A(false);
                }
                this.n4 = null;
                this.o4 = null;
                this.p4 = (byte) 0;
                this.q4 = 0;
                if (this.e2 && c02Var != null) {
                    c02Var.setVisibility(0);
                }
                this.V0 = false;
                this.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                this.c4 = TLObject.FLAG_31;
                tz tzVar = this.i3;
                tzVar.m = false;
                tzVar.r = false;
                tzVar.n = 0.0f;
                tzVar.o = 0.0f;
                tzVar.s = 0.0f;
                tzVar.t = 0.0f;
                int[] iArr = tzVar.b;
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
        c02Var.setAlpha(1.0f);
        c02Var.setTranslationY(0.0f);
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.J1;
            if (i2 >= longSparseArray.size()) {
                break;
            }
            ((z12) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
            i2++;
        }
        byte b = this.c2;
        e eVar = this.n1;
        if (b != 2) {
            if (eVar instanceof ku1) {
                ku1 ku1Var = (ku1) eVar;
                jlbVar = ku1Var.e;
                w8dVar = ku1Var.l();
            } else {
                long j = this.d1;
                int i3 = this.Q2;
                if (j >= 0) {
                    w8dVar = rd7.w1(i3).b2(Long.valueOf(this.d1));
                    jlbVar = null;
                } else if (j < 0) {
                    jlbVar = rd7.w1(i3).O0(Long.valueOf(-this.d1));
                    w8dVar = null;
                }
            }
            z = eVar instanceof ku1;
            if ((z && this.c2 != 2) || jlbVar != null || w8dVar != null) {
                if (jlbVar != null) {
                    this.S2 = lc2.p(jlbVar);
                    this.T2 = lc2.u(jlbVar);
                    this.U2 = lc2.o(jlbVar);
                    this.V2 = lc2.r(jlbVar);
                    this.W2 = !lc2.V(jlbVar) && lc2.r(jlbVar);
                    this.X2 = lc2.q(jlbVar);
                    this.R2 = lc2.l(jlbVar);
                } else {
                    this.V2 = hif.v(w8dVar) || hif.D(w8dVar);
                    this.W2 = !z || ((ku1) eVar).h == null;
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
            f02 f02Var = this.Q1;
            if (z || this.c2 == 2) {
                f02Var.setVisibility(this.a1 ? 0 : 4);
            }
            boolean z3 = this.T2;
            boolean z4 = this.S2;
            boolean z5 = this.R2;
            f12Var = chatAttachAlertPhotoLayout3.d;
            q24Var = chatAttachAlertPhotoLayout3.W;
            boolean z6 = !z3 || z4;
            chatAttachAlertPhotoLayout3.K0 = z6;
            chatAttachAlertPhotoLayout3.L0 = z3;
            chatAttachAlertPhotoLayout3.M0 = z4;
            chatAttachAlertPhotoLayout3.O0 = z5;
            k52Var = chatAttachAlertPhotoLayout3.h0;
            if (k52Var != null) {
                k52Var.setAlpha(z6 ? 1.0f : 0.2f);
                chatAttachAlertPhotoLayout3.h0.setEnabled(chatAttachAlertPhotoLayout3.K0);
            }
            chatAttachAlertPhotoLayout3.r1 = iv4.a().d;
            chatAttachAlertPhotoLayout3.s1 = null;
            pm.r(chatAttachAlertPhotoLayout3.t1);
            if (!((f12Var.n1 instanceof ku1) && f12Var.h0() == null) && f12Var.c2 == 0) {
                ev4 ev4Var = chatAttachAlertPhotoLayout3.r1;
                chatAttachAlertPhotoLayout3.p1 = ev4Var != null ? ev4Var.e : null;
                if (chatAttachAlertPhotoLayout3.K0) {
                    q24Var.setText(md6.M0(2131747716, null));
                    q24Var.a(0, 0, 0);
                } else {
                    jlb h0 = f12Var.h0();
                    q24Var.a(R.raw.media_forbidden, jq7.f2, jq7.f2);
                    if (lc2.P(7, h0)) {
                        q24Var.setText(md6.M0(2131749202, null));
                    } else if (pm.F1(h0.banned_rights)) {
                        q24Var.setText(md6.a0("AttachMediaRestrictedForever", null, 2131753908, new Object[0]));
                    } else {
                        q24Var.setText(md6.a0("AttachMediaRestricted", null, 2131753909, md6.v(h0.banned_rights.until_date)));
                    }
                }
            } else {
                ev4 ev4Var2 = chatAttachAlertPhotoLayout3.r1;
                chatAttachAlertPhotoLayout3.p1 = ev4Var2 == null ? null : chatAttachAlertPhotoLayout3.P0() ? ev4Var2.e : ev4Var2.f;
            }
            chatAttachAlertPhotoLayout3.k1 = chatAttachAlertPhotoLayout3.B0();
            chatAttachAlertPhotoLayout3.q0();
            if (!PhotoViewer.s0().W0()) {
                ((SparseArray) ChatAttachAlertPhotoLayout.Y1.a).clear();
            }
            chatAttachAlertPhotoLayout3.a1(false);
            chatAttachAlertPhotoLayout3.O.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.U.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.setText(md6.M0(2131752162, null));
            chatAttachAlertPhotoLayout3.d.D(true);
            cu4Var = chatAttachAlertPhotoLayout3.p1;
            chatAttachAlertPhotoLayout3.o1 = cu4Var;
            if (cu4Var == null || chatAttachAlertPhotoLayout3.r1 != null) {
                chatAttachAlertPhotoLayout3.v1 = false;
                if (q24Var != null) {
                    q24Var.c();
                }
            }
            chatAttachAlertPhotoLayout3.U0();
            f02Var.m(true);
            this.b2.m(true);
            this.D2 = false;
            u(false, false);
            if (!this.S0 || this.T0) {
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                if (this.x1 == null) {
                    k42 k42Var = new k42(this, getContext(), this.a, (this.L0 || this.T0 || this.Y2) ? false : true);
                    this.x1 = k42Var;
                    this.I1[5] = k42Var;
                    i42 i42Var = this.y4;
                    if (i42Var != null) {
                        k42Var.setDelegate(i42Var);
                    } else {
                        k42Var.setDelegate(new lz1(this, (byte) 12));
                    }
                }
                this.i2 = 5L;
                t02Var = this.x1;
            } else if (this.R0) {
                L0(false);
                t02Var = this.y1;
                this.i2 = 4L;
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            } else {
                n57 n57Var = this.O2;
                if (n57Var != null) {
                    int i4 = this.N2;
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    if (i4 == -1) {
                        this.e2 = true;
                        if (n57Var.W3()) {
                            J0(false);
                            t02Var = this.u1;
                            this.i2 = 3L;
                        } else if (this.O2.i3()) {
                            L0(false);
                            t02Var = this.y1;
                            this.i2 = 4L;
                        } else {
                            this.i2 = 1L;
                        }
                    } else {
                        if (i4 == 2) {
                            J0(false);
                            t02Var = this.u1;
                            this.i2 = 3L;
                        } else if (i4 == 1) {
                            L0(false);
                            t02Var = this.y1;
                            this.i2 = 4L;
                        } else {
                            this.i2 = 1L;
                            t02Var = chatAttachAlertPhotoLayout;
                        }
                        this.e2 = false;
                    }
                } else {
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    this.e2 = this.c2 == 0 && !this.f2;
                    this.i2 = 1L;
                }
                t02Var = chatAttachAlertPhotoLayout;
            }
            c02Var.setVisibility(this.e2 ? 0 : 8);
            if (this.K1 == t02Var || this.v4) {
                R();
                t02Var2 = this.K1;
                if (t02Var2 != t02Var) {
                    this.d.removeView(t02Var2);
                    this.K1.C();
                    this.K1.setVisibility(8);
                    this.K1.B();
                }
                this.v4 = false;
                this.K1 = t02Var;
                this.M = true;
                if (t02Var.getParent() == null) {
                    O0(this.K1);
                    this.d.addView(this.K1, 0, f2i.c(-1.0f, -1));
                }
                t02Var.setAlpha(1.0f);
                t02Var.setVisibility(0);
                t02Var.T(null);
                t02Var.U();
                p1(t02Var);
                z2 = t02Var.r() != 0;
                if (x32Var.g != z2) {
                    x32Var.g = z2;
                    x32Var.a();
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
            j0().setText("");
            this.G2.g1(0, 1000000);
        }
        w8dVar = null;
        jlbVar = null;
        z = eVar instanceof ku1;
        if (z) {
            if (jlbVar != null) {
            }
            if (this.K0) {
            }
            if (this.Y2) {
            }
            f02 f02Var2 = this.Q1;
            if (z) {
            }
            f02Var2.setVisibility(this.a1 ? 0 : 4);
            boolean z32 = this.T2;
            boolean z42 = this.S2;
            boolean z52 = this.R2;
            f12Var = chatAttachAlertPhotoLayout3.d;
            q24Var = chatAttachAlertPhotoLayout3.W;
            if (z32) {
            }
            chatAttachAlertPhotoLayout3.K0 = z6;
            chatAttachAlertPhotoLayout3.L0 = z32;
            chatAttachAlertPhotoLayout3.M0 = z42;
            chatAttachAlertPhotoLayout3.O0 = z52;
            k52Var = chatAttachAlertPhotoLayout3.h0;
            if (k52Var != null) {
            }
            chatAttachAlertPhotoLayout3.r1 = iv4.a().d;
            chatAttachAlertPhotoLayout3.s1 = null;
            pm.r(chatAttachAlertPhotoLayout3.t1);
            if (f12Var.n1 instanceof ku1) {
            }
            ev4 ev4Var3 = chatAttachAlertPhotoLayout3.r1;
            chatAttachAlertPhotoLayout3.p1 = ev4Var3 != null ? ev4Var3.e : null;
            if (chatAttachAlertPhotoLayout3.K0) {
            }
            chatAttachAlertPhotoLayout3.k1 = chatAttachAlertPhotoLayout3.B0();
            chatAttachAlertPhotoLayout3.q0();
            if (!PhotoViewer.s0().W0()) {
            }
            chatAttachAlertPhotoLayout3.a1(false);
            chatAttachAlertPhotoLayout3.O.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.U.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.setText(md6.M0(2131752162, null));
            chatAttachAlertPhotoLayout3.d.D(true);
            cu4Var = chatAttachAlertPhotoLayout3.p1;
            chatAttachAlertPhotoLayout3.o1 = cu4Var;
            if (cu4Var == null) {
            }
            chatAttachAlertPhotoLayout3.v1 = false;
            if (q24Var != null) {
            }
            chatAttachAlertPhotoLayout3.U0();
            f02Var2.m(true);
            this.b2.m(true);
            this.D2 = false;
            u(false, false);
            if (this.S0) {
            }
            chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            if (this.x1 == null) {
            }
            this.i2 = 5L;
            t02Var = this.x1;
            c02Var.setVisibility(this.e2 ? 0 : 8);
            if (this.K1 == t02Var) {
            }
            R();
            t02Var2 = this.K1;
            if (t02Var2 != t02Var) {
            }
            this.v4 = false;
            this.K1 = t02Var;
            this.M = true;
            if (t02Var.getParent() == null) {
            }
            t02Var.setAlpha(1.0f);
            t02Var.setVisibility(0);
            t02Var.T(null);
            t02Var.U();
            p1(t02Var);
            if (t02Var.r() != 0) {
            }
            if (x32Var.g != z2) {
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
            j0().setText("");
            this.G2.g1(0, 1000000);
        }
        if (jlbVar != null) {
        }
        if (this.K0) {
        }
        if (this.Y2) {
        }
        f02 f02Var22 = this.Q1;
        if (z) {
        }
        f02Var22.setVisibility(this.a1 ? 0 : 4);
        boolean z322 = this.T2;
        boolean z422 = this.S2;
        boolean z522 = this.R2;
        f12Var = chatAttachAlertPhotoLayout3.d;
        q24Var = chatAttachAlertPhotoLayout3.W;
        if (z322) {
        }
        chatAttachAlertPhotoLayout3.K0 = z6;
        chatAttachAlertPhotoLayout3.L0 = z322;
        chatAttachAlertPhotoLayout3.M0 = z422;
        chatAttachAlertPhotoLayout3.O0 = z522;
        k52Var = chatAttachAlertPhotoLayout3.h0;
        if (k52Var != null) {
        }
        chatAttachAlertPhotoLayout3.r1 = iv4.a().d;
        chatAttachAlertPhotoLayout3.s1 = null;
        pm.r(chatAttachAlertPhotoLayout3.t1);
        if (f12Var.n1 instanceof ku1) {
        }
        ev4 ev4Var32 = chatAttachAlertPhotoLayout3.r1;
        chatAttachAlertPhotoLayout3.p1 = ev4Var32 != null ? ev4Var32.e : null;
        if (chatAttachAlertPhotoLayout3.K0) {
        }
        chatAttachAlertPhotoLayout3.k1 = chatAttachAlertPhotoLayout3.B0();
        chatAttachAlertPhotoLayout3.q0();
        if (!PhotoViewer.s0().W0()) {
        }
        chatAttachAlertPhotoLayout3.a1(false);
        chatAttachAlertPhotoLayout3.O.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.U.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.R.setText(md6.M0(2131752162, null));
        chatAttachAlertPhotoLayout3.d.D(true);
        cu4Var = chatAttachAlertPhotoLayout3.p1;
        chatAttachAlertPhotoLayout3.o1 = cu4Var;
        if (cu4Var == null) {
        }
        chatAttachAlertPhotoLayout3.v1 = false;
        if (q24Var != null) {
        }
        chatAttachAlertPhotoLayout3.U0();
        f02Var22.m(true);
        this.b2.m(true);
        this.D2 = false;
        u(false, false);
        if (this.S0) {
        }
        chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
        if (this.x1 == null) {
        }
        this.i2 = 5L;
        t02Var = this.x1;
        c02Var.setVisibility(this.e2 ? 0 : 8);
        if (this.K1 == t02Var) {
        }
        R();
        t02Var2 = this.K1;
        if (t02Var2 != t02Var) {
        }
        this.v4 = false;
        this.K1 = t02Var;
        this.M = true;
        if (t02Var.getParent() == null) {
        }
        t02Var.setAlpha(1.0f);
        t02Var.setVisibility(0);
        t02Var.T(null);
        t02Var.U();
        p1(t02Var);
        if (t02Var.r() != 0) {
        }
        if (x32Var.g != z2) {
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
        j0().setText("");
        this.G2.g1(0, 1000000);
    }

    public final void v1() {
        sja sjaVar = this.k2;
        if (sjaVar == null) {
            return;
        }
        boolean z = this.k3;
        int i = z ? eve.Qg : eve.d5;
        ave aveVar = this.a;
        int u0 = eve.u0(i, aveVar);
        sjaVar.setTitleColor(u0);
        sjaVar.d0(u0, false);
        sjaVar.c0(eve.u0(z ? eve.Rg : eve.C5, aveVar), false);
        sjaVar.updateColors();
    }

    public final boolean w0() {
        if (!this.k1) {
            return false;
        }
        t02 t02Var = this.K1;
        return t02Var == this.s1 || t02Var == this.z1;
    }

    public final void w1() {
        u1();
        this.B2.invalidate();
        this.a2.invalidate();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.m0();
        }
        l1();
        Q();
    }

    public final boolean x0() {
        int i = this.e0;
        if (i < 0) {
            i = this.W.g;
        }
        return i > pm.M(20.0f);
    }

    public final boolean y0(View view) {
        t02 t02Var = this.K1;
        return r0() > this.W.e && this.L1 == null && H(t02Var) && t02Var.getKeyboardList() == view;
    }

    public f12(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
