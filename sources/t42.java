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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class t42 extends m00 implements a38, yz0, ag4 {
    public final bp0 A0;
    public r52 A1;
    public boolean A2;
    public int A3;
    public boolean A4;
    public final is9 B0;
    public ta2 B1;
    public final c42 B2;
    public boolean B3;
    public File B4;
    public px1 C0;
    public a72 C1;
    public Object C2;
    public float C3;
    public double[] C4;
    public final ip D0;
    public a72 D1;
    public boolean D2;
    public ValueAnimator D3;
    public boolean D4;
    public final ip E0;
    public ib2 E1;
    public final n32 E2;
    public int E3;
    public boolean E4;
    public final ImageView F0;
    public m72 F1;
    public final o32 F2;
    public int F3;
    public o1 F4;
    public final ud G0;
    public boolean G1;
    public final xh6 G2;
    public boolean G3;
    public boolean G4;
    public final ImageView H0;
    public float H1;
    public final m42 H2;
    public RecyclerView H3;
    public df H4;
    public final ud I0;
    public final h42[] I1;
    public boolean I2;
    public int I3;
    public boolean I4;
    public boolean J0;
    public final LongSparseArray J1;
    public final RadialProgressView J2;
    public int J3;
    public je1 J4;
    public boolean K0;
    public h42 K1;
    public boolean K2;
    public int K3;
    public final t95 K4;
    public boolean L0;
    public h42 L1;
    public final ip L2;
    public int L3;
    public final wa5 L4;
    public int M0;
    public final eo0 M1;
    public float M2;
    public RecyclerView M3;
    public final bb5 M4;
    public d N0;
    public final eo0 N1;
    public int N2;
    public final x N3;
    public final go0 N4;
    public int O0;
    public final p32 O1;
    public vh7 O2;
    public boolean O3;
    public final sd0 O4;
    public int P0;
    public final n32 P1;
    public boolean P2;
    public final int[] P3;
    public int P4;
    public boolean Q0;
    public final q32 Q1;
    public final int Q2;
    public final int[] Q3;
    public boolean R0;
    public final ImageView R1;
    public boolean R2;
    public final pn1 R3;
    public boolean S0;
    public final int[] S1;
    public boolean S2;
    public View S3;
    public boolean T0;
    public final n32 T1;
    public boolean T2;
    public final z32 T3;
    public c06 U0;
    public final v32 U1;
    public boolean U2;
    public z8b U3;
    public boolean V0;
    public final TextPaint V1;
    public boolean V2;
    public AnimatorSet V3;
    public final vf8 W0;
    public final RectF W1;
    public boolean W2;
    public dr1 W3;
    public jb2 X0;
    public final Paint X1;
    public boolean X2;
    public ValueAnimator X3;
    public e06 Y0;
    public AnimatorSet Y1;
    public boolean Y2;
    public int Y3;
    public boolean Z0;
    public long Z1;
    public int Z2;
    public int Z3;
    public boolean a1;
    public final m32 a2;
    public boolean a3;
    public boolean a4;
    public p62 b1;
    public final t32 b2;
    public boolean b3;
    public int b4;
    public a52 c1;
    public byte c2;
    public float c3;
    public int c4;
    public long d1;
    public pi0 d2;
    public float d3;
    public final gc d4;
    public boolean e1;
    public boolean e2;
    public ValueAnimator e3;
    public final a00 e4;
    public final ka5 f1;
    public boolean f2;
    public int f3;
    public boolean f4;
    public final ka5 g1;
    public boolean g2;
    public n42 g3;
    public final Paint g4;
    public final l32 h1;
    public final float h2;
    public ba2 h3;
    public final ArrayList h4;
    public final Rect i1;
    public long i2;
    public final n00 i3;
    public int i4;
    public final ArrayList j1;
    public final a j2;
    public boolean j3;
    public float j4;
    public boolean k1;
    public final n4b k2;
    public final boolean k3;
    public final bp0 k4;
    public float l1;
    public final n72 l2;
    public boolean l3;
    public boolean l4;
    public final z32 m1;
    public boolean m2;
    public final ArrayList m3;
    public h42 m4;
    public final e n1;
    public w4b n2;
    public final Rect n3;
    public CharSequence n4;
    public final boolean o1;
    public final u4b o2;
    public boolean o3;
    public Runnable o4;
    public m02 p1;
    public final u4b p2;
    public int p3;
    public byte p4;
    public d01 q1;
    public final u4b q2;
    public final ArrayList q3;
    public int q4;
    public boolean r1;
    public final u4b r2;
    public final p42 r3;
    public final RectF r4;
    public final ChatAttachAlertPhotoLayout s1;
    public AnimatorSet s2;
    public View[] s3;
    public final RectF s4;
    public g62 t1;
    public final t7 t2;
    public boolean t3;
    public boolean t4;
    public d52 u1;
    public final bv7 u2;
    public boolean u3;
    public float u4;
    public final bp0 v0;
    public oa2 v1;
    public final t7 v2;
    public boolean v3;
    public boolean v4;
    public final bp0 w0;
    public oa2 w1;
    public ns5 w2;
    public final pt0 w3;
    public boolean w4;
    public final bp0 x0;
    public a82 x1;
    public final t7 x2;
    public h42 x3;
    public boolean x4;
    public final bp0 y0;
    public z62 y1;
    public final vz0 y2;
    public boolean y3;
    public y72 y4;
    public final bp0 z0;
    public o92 z1;
    public final t7 z2;
    public int z3;
    public boolean z4;

    public t42(Context context, e eVar, boolean z, boolean z2, boolean z3, final krd krdVar) {
        super(context, krdVar);
        go0 go0Var;
        go0 go0Var2;
        wa5 wa5Var;
        fb5 fb5Var;
        fb5 fb5Var2;
        t95 t95Var;
        int i;
        d93 d93Var = d93.h;
        this.v0 = new bp0(0, this, d93Var, 380L, false);
        this.w0 = new bp0(1, this, d93Var, 380L, false);
        this.x0 = new bp0(2, this, d93Var, 380L, false);
        this.y0 = new bp0(3, this, d93Var, 380L, false);
        this.z0 = new bp0(4, this, d93Var, 380L, true);
        this.A0 = new bp0(5, this, d93Var, 320L, false);
        is9 is9Var = new is9(new w22(this, (byte) 1), d93Var, 380L);
        this.B0 = is9Var;
        this.Q0 = false;
        this.R0 = false;
        this.S0 = false;
        this.T0 = false;
        this.i1 = new Rect();
        this.j1 = new ArrayList();
        this.l1 = 0.0f;
        this.m1 = new z32(this, (byte) 0);
        this.r1 = false;
        h42[] h42VarArr = new h42[14];
        this.I1 = h42VarArr;
        this.J1 = new LongSparseArray();
        this.S1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.V1 = textPaint;
        this.W1 = new RectF();
        this.X1 = new Paint(1);
        this.g2 = true;
        this.h2 = 1.0f;
        g4a g4aVar = new g4a((Object) this, (byte) 21);
        this.m2 = true;
        this.I2 = false;
        this.K2 = false;
        int i2 = mfe.w0;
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
        this.f3 = an.M(85.0f);
        this.i3 = new n00();
        new Paint(1);
        this.l3 = false;
        ArrayList arrayList = new ArrayList();
        this.m3 = arrayList;
        Rect rect = new Rect();
        this.n3 = rect;
        this.q3 = new ArrayList();
        this.r3 = new p42();
        this.w3 = new pt0(this, (byte) 4);
        this.C3 = 1.0f;
        mgf mgfVar = new mgf((Object) this, (byte) 18);
        this.N3 = new x(this, (byte) 17);
        this.P3 = new int[2];
        this.Q3 = new int[2];
        this.R3 = new pn1(this, (byte) 3);
        this.T3 = new z32(this, (byte) 1);
        this.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.c4 = TLObject.FLAG_31;
        this.d4 = new gc(this, (byte) 5);
        this.g4 = new Paint();
        this.h4 = new ArrayList();
        this.k4 = new bp0(6, this, d93.f, 180L, false);
        this.r4 = new RectF();
        this.s4 = new RectF();
        this.u4 = Float.NaN;
        this.w4 = true;
        this.x4 = false;
        this.G4 = false;
        this.I4 = false;
        bb5 bb5Var = new bb5();
        this.M4 = bb5Var;
        bb5Var.a(ord.u0(ord.X5, this.a));
        this.e.G.add(new ca5(bb5Var, new w22(this, (byte) 10)));
        if (Build.VERSION.SDK_INT < 31 || !pxa.f()) {
            this.K4 = null;
            wa5 wa5Var2 = db5.a;
            this.L4 = wa5Var2;
            go0Var = new go0(bb5Var, bb5Var, bb5Var);
            this.N4 = go0Var;
            go0Var2 = new go0(bb5Var, bb5Var, bb5Var);
            wa5Var = wa5Var2;
            fb5Var = null;
            fb5Var2 = null;
            t95Var = null;
        } else {
            t95 t95Var2 = new t95();
            this.K4 = t95Var2;
            fb5 fb5Var3 = new fb5(bb5Var);
            fb5Var3.f = bb5Var;
            fb5Var3.h = t95Var2.d(2);
            fb5Var = new fb5(null);
            fb5Var.f = bb5Var;
            fb5Var.h = t95Var2.d(3);
            wa5 d = t95Var2.d(1);
            this.L4 = d;
            go0Var = new go0(fb5Var3, fb5Var, bb5Var);
            this.N4 = go0Var;
            go0Var.k = true;
            int M = il6.e(262144) ? an.M(8.0f) : an.M(48.0f);
            go0Var.d = M;
            go0Var.e = M;
            go0Var2 = new go0(fb5Var, fb5Var, bb5Var);
            t95Var = t95Var2;
            go0Var2.k = true;
            int M2 = an.M(48.0f);
            go0Var2.d = M2;
            go0Var2.e = M2;
            wa5Var = d;
            fb5Var2 = fb5Var3;
        }
        this.O4 = new sd0(this, (byte) 4);
        this.e4 = new a00(this.s, this.r);
        this.i4 = ord.u0(ord.b5, this.a);
        this.k3 = z;
        this.o1 = (eVar instanceof rx1) && eVar.isInBubbleMode();
        this.I = new OvershootInterpolator(0.7f);
        this.n1 = eVar;
        this.x = this;
        e38.f(i2).b(this, e38.V0);
        e38.f(i2).b(this, e38.f5);
        e38.f(i2).b(this, e38.o5);
        e38.f(i2).b(this, e38.H1);
        arrayList.add(rect);
        c42 c42Var = new c42(this, context);
        this.B2 = c42Var;
        c42Var.setDelegate(new d42(this));
        this.d = c42Var;
        c42Var.addOnAttachStateChangeListener(new ke(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        c42 c42Var2 = this.d;
        int i3 = this.w;
        c42Var2.setPadding(i3, 0, i3, 0);
        a aVar = new a(context, krdVar);
        this.j2 = aVar;
        aVar.g1 = true;
        aVar.setForcedMenuWidth(an.M(46.0f));
        aVar.setBackButtonDrawable(new yf0(false));
        int i4 = ord.d5;
        qsd.l(aVar, 1, i4, krdVar);
        fb5 fb5Var4 = fb5Var;
        int i5 = ord.C5;
        qsd.l(aVar, 3, i5, krdVar);
        qsd.l(aVar, 5, i4, krdVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new e42(this, (byte) 0));
        n4b n4bVar = new n4b(context, krdVar);
        this.k2 = n4bVar;
        go0 go0Var3 = go0Var;
        n4bVar.setBackButtonDrawable(new yf0(false));
        n4bVar.setTitleGlass(true);
        n4bVar.setAlpha(0.0f);
        n4bVar.setVisibility(4);
        n4bVar.setMenuOverlayProvider(new pi0(this, (byte) 1));
        this.l2 = new n72(aVar, n4bVar, g4aVar);
        n4bVar.setActionBarMenuOnItemClick(new e42(this, (byte) 1));
        u4b a = n4bVar.E().a(-100, R.drawable.ic_ab_other);
        this.o2 = a;
        a.setContentDescription(qo6.M0(2131754834, null));
        a.Y(false, false);
        t4b menu = n4bVar.getMenu();
        bv7 bv7Var = new bv7();
        this.u2 = bv7Var;
        menu.getClass();
        u4b b = menu.b(-101, 0, null, bv7Var, an.M(48.0f), null);
        this.p2 = b;
        b.setContentDescription(qo6.M0(2131754834, null));
        b.Y(false, false);
        u4b a2 = n4bVar.getMenu().a(-102, R.drawable.outline_header_search);
        this.q2 = a2;
        a2.setContentDescription(qo6.M0(2131745398, null));
        a2.Y(false, false);
        u4b a3 = n4bVar.getMenu().a(-103, R.drawable.ic_ab_other);
        this.r2 = a3;
        a3.setContentDescription(qo6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        fb5 fb5Var5 = fb5Var2;
        wa5 wa5Var3 = wa5Var;
        go0 go0Var4 = go0Var2;
        t7 t7Var = new t7(context, null, 0, ord.u0(i4, this.a), false, krdVar);
        this.t2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(R.drawable.ic_ab_other);
        t7Var.setContentDescription(qo6.M0(2131754834, null));
        t7Var.setVisibility(4);
        t7Var.setAlpha(0.0f);
        t7Var.setScaleX(0.6f);
        t7Var.setScaleY(0.6f);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new w22(this, (byte) 11));
        t7Var.setAdditionalYOffset(an.M(72.0f));
        t7Var.setTranslationX(an.M(1.0f));
        e4a d0 = ord.d0(ord.u0(i5, this.a), 6, -1);
        msd M3 = qsd.M(i5);
        t7Var.setBackground(d0);
        qsd.j(t7Var, d0, null, M3, krdVar);
        t7 t7Var2 = new t7(context, null, 0, ord.u0(i4, this.a), false, krdVar);
        this.v2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(new bv7());
        t7Var2.setContentDescription(qo6.M0(2131754834, null));
        t7Var2.setVisibility(8);
        t7Var2.setAlpha(0.0f);
        t7Var2.setScaleX(0.6f);
        t7Var2.setScaleY(0.6f);
        t7Var2.setAdditionalYOffset(an.M(72.0f));
        t7Var2.setTranslationX(-an.M(3.0f));
        e4a d02 = ord.d0(ord.u0(i5, this.a), 6, -1);
        msd M4 = qsd.M(i5);
        t7Var2.setBackground(d02);
        qsd.j(t7Var2, d02, null, M4, krdVar);
        final byte b2 = 4;
        t7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: a32
            public final /* synthetic */ t42 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n52 n52Var;
                byte b3 = b2;
                t42 t42Var = this.b;
                switch (b3) {
                    case 0:
                        long j = t42Var.i2;
                        if (j < 0 && (n52Var = (n52) t42Var.J1.get(-j)) != null) {
                            hy0 webViewContainer = n52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = t42Var.k1;
                        if (!z4) {
                            t42Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = t42Var.k1;
                        if (z5) {
                            t42Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        t42Var.H0();
                        break;
                    default:
                        if (t42Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var.s1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof t17) {
                                        t17 t17Var = (t17) entry.getValue();
                                        if (t17Var.d()) {
                                            t17Var.O = Boolean.valueOf(j0);
                                            for (int i6 = 0; i6 < chatAttachAlertPhotoLayout.T.getChildCount(); i6++) {
                                                View childAt = chatAttachAlertPhotoLayout.T.getChildAt(i6);
                                                if (childAt instanceof uo8) {
                                                    uo8 uo8Var = (uo8) childAt;
                                                    if (uo8Var.getPhotoEntry() == t17Var) {
                                                        uo8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                pxa.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout.X0();
                            }
                            t42Var.r1(true);
                            u4b u4bVar = t42Var.p2;
                            n4b n4bVar2 = t42Var.k2;
                            ns5 ns5Var = t42Var.w2;
                            if (ns5Var != null) {
                                ns5Var.f(true);
                            }
                            ns5 ns5Var2 = new ns5(t42Var.getContext(), 1);
                            t42Var.w2 = ns5Var2;
                            ns5Var2.v(an.X2(qo6.M0(!j0 ? 2131748471 : 2131748472, null)));
                            t42Var.w2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                            t42Var.w2.q(1.0f, -((t42Var.d.getWidth() - ((u4bVar.getWidth() / 2.0f) + (u4bVar.getX() + (n4bVar2.getMenu().getTranslationX() + n4bVar2.getMenu().getX())))) - an.M(14.0f)));
                            t42Var.w2.setTranslationY(((n4bVar2.getTranslationY() + t42Var.i3.f) + t42Var.N0()) - an.M(54.0f));
                            ns5 ns5Var3 = t42Var.w2;
                            ns5Var3.u0 = new v02(t42Var, ns5Var2, (byte) 5);
                            t42Var.d.addView(ns5Var3, tzg.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            t42Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        if (eVar != null) {
            t7 t7Var3 = new t7(context, null, 0, ord.u0(i4, this.a), false, krdVar);
            this.x2 = t7Var3;
            t7Var3.setLongClickEnabled(false);
            t7Var3.setIcon(R.drawable.outline_header_search);
            t7Var3.setContentDescription(qo6.M0(2131745398, null));
            t7Var3.setVisibility(4);
            t7Var3.setAlpha(0.0f);
            t7Var3.setTranslationX(-an.M(42.0f));
            e4a d03 = ord.d0(ord.u0(i5, this.a), 6, -1);
            msd M5 = qsd.M(i5);
            t7Var3.setBackground(d03);
            qsd.j(t7Var3, d03, null, M5, krdVar);
            t7Var3.setOnClickListener(new x6((byte) 2, this, z2));
        }
        t7 t7Var4 = new t7(context, null, 0, ord.u0(i4, this.a), false, krdVar);
        this.z2 = t7Var4;
        t7Var4.setLongClickEnabled(false);
        t7Var4.setIcon(R.drawable.ic_ab_other);
        t7Var4.setContentDescription(qo6.M0(2131754834, null));
        t7Var4.setVisibility(8);
        e4a d04 = ord.d0(ord.u0(i5, this.a), 3, -1);
        msd M6 = qsd.M(i5);
        t7Var4.setBackground(d04);
        qsd.j(t7Var4, d04, null, M6, krdVar);
        final byte b3 = 0;
        t7Var4.e(1, R.drawable.msg_addbot, qo6.M0(2131744330, null)).setOnClickListener(new View.OnClickListener(this) { // from class: z22
            public final /* synthetic */ t42 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                krd krdVar2 = krdVar;
                final t42 t42Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c = 1;
                char c2 = 1;
                switch (b4) {
                    case 0:
                        t42Var.k2.x(true);
                        PhotoViewer s0 = PhotoViewer.s0();
                        e eVar2 = t42Var.n1;
                        s0.U1(null, eVar2, krdVar2);
                        PhotoViewer.s0().V1(t42Var);
                        PhotoViewer s02 = PhotoViewer.s0();
                        int i6 = t42Var.Z2;
                        boolean z4 = t42Var.a3;
                        s02.h = i6;
                        s02.n = z4;
                        if (!t42Var.g3.I()) {
                            an.x1(eVar2.getFragmentView().findFocus());
                            t42Var.j(t42Var.b.findFocus());
                        }
                        File w = urb.w(t42Var.Q2, "webp");
                        Point point = an.q;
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
                            mk4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        t17 t17Var = new t17(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(t17Var);
                        PhotoViewer.s0().p1(arrayList2, 0, 11, false, new k32(t42Var, t17Var), eVar2 instanceof rx1 ? (rx1) eVar2 : null);
                        if (t42Var.K0) {
                            PhotoViewer.s0().V(null, null, true, t42Var.N0);
                            break;
                        }
                        break;
                    case 1:
                        q32 q32Var = t42Var.Q1;
                        if (q32Var != null) {
                            kq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(t42Var.getContext(), krdVar2);
                            a1Var.l1(q32Var.getText());
                            final char c3 = c2 == true ? 1 : 0;
                            a1Var.d2 = new qhe() { // from class: b32
                                @Override // qhe
                                public final void a(Object obj) {
                                    byte b5 = c3;
                                    t42 t42Var2 = t42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b5) {
                                        case 0:
                                            t32 t32Var = t42Var2.b2;
                                            t32Var.setText(charSequence);
                                            t32Var.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            q32 q32Var2 = t42Var2.Q1;
                                            q32Var2.setText(charSequence);
                                            q32Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var.j1(t42Var.d1, t42Var.O2 != null, new c32(t42Var, c == true ? 1 : 0));
                            a1Var.show();
                            break;
                        }
                        break;
                    default:
                        t32 t32Var = t42Var.b2;
                        if (t32Var != null) {
                            kq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(t42Var.getContext(), krdVar2);
                            a1Var2.l1(t32Var.getText());
                            final Object[] objArr3 = objArr2 == true ? 1 : 0;
                            a1Var2.d2 = new qhe() { // from class: b32
                                @Override // qhe
                                public final void a(Object obj) {
                                    byte b5 = objArr3;
                                    t42 t42Var2 = t42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b5) {
                                        case 0:
                                            t32 t32Var2 = t42Var2.b2;
                                            t32Var2.setText(charSequence);
                                            t32Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            q32 q32Var2 = t42Var2.Q1;
                                            q32Var2.setText(charSequence);
                                            q32Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var2.j1(t42Var.d1, t42Var.O2 != null, new c32(t42Var, objArr == true ? 1 : 0));
                            a1Var2.show();
                            break;
                        }
                        break;
                }
            }
        });
        t7Var4.setMenuYOffset(an.M(-12.0f));
        t7Var4.setAdditionalXOffset(an.M(12.0f));
        vz0 vz0Var = new vz0((byte) 2, context, this);
        this.y2 = vz0Var;
        vz0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, krdVar);
        this.s1 = chatAttachAlertPhotoLayout;
        h42VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.K1 = chatAttachAlertPhotoLayout;
        this.i2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, tzg.c(-1.0f, -1));
        l32 l32Var = new l32(this, context, (byte) 0);
        this.h1 = l32Var;
        this.d.addView(l32Var, tzg.g());
        m32 m32Var = new m32(context);
        this.a2 = m32Var;
        this.d.addView(m32Var, tzg.e(-1, -2, 55));
        this.d.addView(aVar, tzg.c(-2.0f, -1));
        this.d.addView(n4bVar, tzg.c(-2.0f, -1));
        n32 n32Var = new n32(this, context, (byte) 0);
        this.E2 = n32Var;
        o32 o32Var = new o32(this, context);
        this.F2 = o32Var;
        o32Var.setClipChildren(true);
        o32Var.setClipToPadding(false);
        m42 m42Var = new m42(this, context);
        this.H2 = m42Var;
        o32Var.setAdapter(m42Var);
        xh6 xh6Var = new xh6(0, false);
        this.G2 = xh6Var;
        o32Var.setLayoutManager(xh6Var);
        o32Var.setVerticalScrollBarEnabled(false);
        o32Var.setHorizontalScrollBarEnabled(false);
        o32Var.setItemAnimator(null);
        o32Var.setLayoutAnimation(null);
        qsd.l(o32Var, 21, ord.u5, krdVar);
        o32Var.C2 = true;
        o32Var.setOverScrollMode(2);
        ea5 ea5Var = this.e;
        go0Var3.j = ea5Var;
        go0Var4.j = ea5Var;
        ka5 a4 = wi0.a(ea5Var, wa5Var3, bb5Var, l32Var);
        this.f1 = a4;
        ka5 c = wi0.c(this.e, wa5Var3, bb5Var, l32Var, an.M(72.0f), an.M(96.0f), an.M(80.0f));
        this.g1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        eo0 c2 = go0Var3.c(n32Var, r1g.g(krdVar), false);
        c2.s(an.M(28.0f));
        c2.r(an.M(7.0f));
        n32Var.setBackground(c2);
        o32Var.setPadding(an.M(11.0f), an.M(11.0f), an.M(11.0f), an.M(11.0f));
        o32Var.setClipToOutline(true);
        int M7 = an.M(11.0f);
        float M8 = an.M(28.0f);
        sk skVar = joe.a;
        o32Var.setOutlineProvider(new hoe(M7, M8));
        o32Var.setImportantForAccessibility(1);
        n32Var.addView(o32Var, tzg.g());
        this.d.addView(n32Var, tzg.e(-1, 70, 81));
        o32Var.setOnItemClickListener(new k0(this, krdVar, (byte) 8));
        o32Var.setOnItemLongClickListener(new w22(this, (byte) 2));
        final byte b4 = 0;
        ip ipVar = new ip(context, true, false, true);
        this.L2 = ipVar;
        ipVar.setVisibility(8);
        ipVar.setAlpha(0.0f);
        ipVar.setGravity(17);
        ipVar.setTypeface(an.o());
        int M9 = an.M(16.0f);
        ipVar.setPadding(M9, 0, M9, 0);
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setOnClickListener(new View.OnClickListener(this) { // from class: a32
            public final /* synthetic */ t42 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n52 n52Var;
                byte b32 = b4;
                t42 t42Var = this.b;
                switch (b32) {
                    case 0:
                        long j = t42Var.i2;
                        if (j < 0 && (n52Var = (n52) t42Var.J1.get(-j)) != null) {
                            hy0 webViewContainer = n52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = t42Var.k1;
                        if (!z4) {
                            t42Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = t42Var.k1;
                        if (z5) {
                            t42Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        t42Var.H0();
                        break;
                    default:
                        if (t42Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = t42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof t17) {
                                        t17 t17Var = (t17) entry.getValue();
                                        if (t17Var.d()) {
                                            t17Var.O = Boolean.valueOf(j0);
                                            for (int i6 = 0; i6 < chatAttachAlertPhotoLayout2.T.getChildCount(); i6++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i6);
                                                if (childAt instanceof uo8) {
                                                    uo8 uo8Var = (uo8) childAt;
                                                    if (uo8Var.getPhotoEntry() == t17Var) {
                                                        uo8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                pxa.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            t42Var.r1(true);
                            u4b u4bVar = t42Var.p2;
                            n4b n4bVar2 = t42Var.k2;
                            ns5 ns5Var = t42Var.w2;
                            if (ns5Var != null) {
                                ns5Var.f(true);
                            }
                            ns5 ns5Var2 = new ns5(t42Var.getContext(), 1);
                            t42Var.w2 = ns5Var2;
                            ns5Var2.v(an.X2(qo6.M0(!j0 ? 2131748471 : 2131748472, null)));
                            t42Var.w2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                            t42Var.w2.q(1.0f, -((t42Var.d.getWidth() - ((u4bVar.getWidth() / 2.0f) + (u4bVar.getX() + (n4bVar2.getMenu().getTranslationX() + n4bVar2.getMenu().getX())))) - an.M(14.0f)));
                            t42Var.w2.setTranslationY(((n4bVar2.getTranslationY() + t42Var.i3.f) + t42Var.N0()) - an.M(54.0f));
                            ns5 ns5Var3 = t42Var.w2;
                            ns5Var3.u0 = new v02(t42Var, ns5Var2, (byte) 5);
                            t42Var.d.addView(ns5Var3, tzg.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            t42Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        this.d.addView(ipVar, tzg.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.J2 = radialProgressView;
        radialProgressView.setSize(an.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, tzg.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.R1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i6 = ord.t6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qsd.s(imageView, i6, krdVar, mode);
        imageView.setImageResource(R.drawable.menu_link_above);
        imageView.setVisibility(8);
        final byte b5 = 1;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: a32
            public final /* synthetic */ t42 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n52 n52Var;
                byte b32 = b5;
                t42 t42Var = this.b;
                switch (b32) {
                    case 0:
                        long j = t42Var.i2;
                        if (j < 0 && (n52Var = (n52) t42Var.J1.get(-j)) != null) {
                            hy0 webViewContainer = n52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = t42Var.k1;
                        if (!z4) {
                            t42Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = t42Var.k1;
                        if (z5) {
                            t42Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        t42Var.H0();
                        break;
                    default:
                        if (t42Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = t42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof t17) {
                                        t17 t17Var = (t17) entry.getValue();
                                        if (t17Var.d()) {
                                            t17Var.O = Boolean.valueOf(j0);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.T.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i62);
                                                if (childAt instanceof uo8) {
                                                    uo8 uo8Var = (uo8) childAt;
                                                    if (uo8Var.getPhotoEntry() == t17Var) {
                                                        uo8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                pxa.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            t42Var.r1(true);
                            u4b u4bVar = t42Var.p2;
                            n4b n4bVar2 = t42Var.k2;
                            ns5 ns5Var = t42Var.w2;
                            if (ns5Var != null) {
                                ns5Var.f(true);
                            }
                            ns5 ns5Var2 = new ns5(t42Var.getContext(), 1);
                            t42Var.w2 = ns5Var2;
                            ns5Var2.v(an.X2(qo6.M0(!j0 ? 2131748471 : 2131748472, null)));
                            t42Var.w2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                            t42Var.w2.q(1.0f, -((t42Var.d.getWidth() - ((u4bVar.getWidth() / 2.0f) + (u4bVar.getX() + (n4bVar2.getMenu().getTranslationX() + n4bVar2.getMenu().getX())))) - an.M(14.0f)));
                            t42Var.w2.setTranslationY(((n4bVar2.getTranslationY() + t42Var.i3.f) + t42Var.N0()) - an.M(54.0f));
                            ns5 ns5Var3 = t42Var.w2;
                            ns5Var3.u0 = new v02(t42Var, ns5Var2, (byte) 5);
                            t42Var.d.addView(ns5Var3, tzg.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            t42Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        n32 n32Var2 = new n32(this, context, b5);
        this.P1 = n32Var2;
        p32 p32Var = new p32(this, context);
        this.O1 = p32Var;
        n32Var2.addView(p32Var, tzg.e(-1, -1, e38.D1));
        eo0 c3 = go0Var4.c(c42Var, r1g.o(krdVar), false);
        this.M1 = c3;
        c3.X = true;
        c3.t(an.M(29.0f), an.M(29.0f), 0.0f, 0.0f);
        c3.v(an.M(32.0f));
        c3.V.g = 0.4f;
        c3.o();
        eo0 c4 = go0Var3.c(p32Var, r1g.o(krdVar), false);
        this.N1 = c4;
        c4.s(an.M(22.0f));
        c4.r(an.M(7.0f));
        p32Var.setPadding(an.M(7.0f), an.M(5.0f), an.M(7.0f), an.M(5.0f));
        n32Var2.setWillNotDraw(false);
        n32Var2.setVisibility(4);
        n32Var2.setAlpha(0.0f);
        this.d.addView(n32Var2, tzg.e(-1, -2, 83));
        n32Var2.setOnTouchListener(new s8((byte) 28));
        ip ipVar2 = new ip(context, false, false, false);
        this.D0 = ipVar2;
        ipVar2.setAllowCancel(true);
        ipVar2.setScaleProperty(0.6f);
        ipVar2.setVisibility(8);
        ipVar2.setTextSize(an.M(15.0f));
        int i7 = ord.s6;
        qsd.U(ipVar2, i7, krdVar);
        ipVar2.setTypeface(an.o());
        ipVar2.setGravity(17);
        p32Var.addView(ipVar2, tzg.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.F0 = imageView2;
        ud udVar = new ud(context);
        this.G0 = udVar;
        imageView2.setImageDrawable(udVar);
        imageView2.setScaleType(scaleType);
        int i8 = ord.Fl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        qsd.s(imageView2, i8, krdVar, mode2);
        int i9 = ord.c6;
        e4a d05 = ord.d0(ord.u0(i9, this.a), 1, an.M(16.0f));
        msd M10 = qsd.M(i9);
        imageView2.setBackground(d05);
        qsd.j(imageView2, d05, null, M10, krdVar);
        p32Var.addView(imageView2, tzg.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(qo6.M0(2131755003, null));
        m6h.a(imageView2);
        final byte b6 = 1;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: z22
            public final /* synthetic */ t42 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                krd krdVar2 = krdVar;
                final t42 t42Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c5 = 1;
                char c22 = 1;
                switch (b42) {
                    case 0:
                        t42Var.k2.x(true);
                        PhotoViewer s0 = PhotoViewer.s0();
                        e eVar2 = t42Var.n1;
                        s0.U1(null, eVar2, krdVar2);
                        PhotoViewer.s0().V1(t42Var);
                        PhotoViewer s02 = PhotoViewer.s0();
                        int i62 = t42Var.Z2;
                        boolean z4 = t42Var.a3;
                        s02.h = i62;
                        s02.n = z4;
                        if (!t42Var.g3.I()) {
                            an.x1(eVar2.getFragmentView().findFocus());
                            t42Var.j(t42Var.b.findFocus());
                        }
                        File w = urb.w(t42Var.Q2, "webp");
                        Point point = an.q;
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
                            mk4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        t17 t17Var = new t17(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(t17Var);
                        PhotoViewer.s0().p1(arrayList2, 0, 11, false, new k32(t42Var, t17Var), eVar2 instanceof rx1 ? (rx1) eVar2 : null);
                        if (t42Var.K0) {
                            PhotoViewer.s0().V(null, null, true, t42Var.N0);
                            break;
                        }
                        break;
                    case 1:
                        q32 q32Var = t42Var.Q1;
                        if (q32Var != null) {
                            kq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(t42Var.getContext(), krdVar2);
                            a1Var.l1(q32Var.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            a1Var.d2 = new qhe() { // from class: b32
                                @Override // qhe
                                public final void a(Object obj) {
                                    byte b52 = c32;
                                    t42 t42Var2 = t42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            t32 t32Var2 = t42Var2.b2;
                                            t32Var2.setText(charSequence);
                                            t32Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            q32 q32Var2 = t42Var2.Q1;
                                            q32Var2.setText(charSequence);
                                            q32Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var.j1(t42Var.d1, t42Var.O2 != null, new c32(t42Var, c5 == true ? 1 : 0));
                            a1Var.show();
                            break;
                        }
                        break;
                    default:
                        t32 t32Var = t42Var.b2;
                        if (t32Var != null) {
                            kq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(t42Var.getContext(), krdVar2);
                            a1Var2.l1(t32Var.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            a1Var2.d2 = new qhe() { // from class: b32
                                @Override // qhe
                                public final void a(Object obj) {
                                    byte b52 = objArr3;
                                    t42 t42Var2 = t42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            t32 t32Var2 = t42Var2.b2;
                                            t32Var2.setText(charSequence);
                                            t32Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            q32 q32Var2 = t42Var2.Q1;
                                            q32Var2.setText(charSequence);
                                            q32Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var2.j1(t42Var.d1, t42Var.O2 != null, new c32(t42Var, objArr == true ? 1 : 0));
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
        this.O0 = kq7.w1(mfe.w0).J0();
        q32 q32Var = new q32(this, context, c42Var, krdVar);
        this.Q1 = q32Var;
        q32Var.N = true;
        q32Var.setKeyboardHost(mgfVar);
        q32Var.setHint(qo6.M0(2131754447, "AddCaption"));
        q32Var.v();
        q32Var.getEditText().setLayoutParams(tzg.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        q32Var.getEditText().addTextChangedListener(new r32(this, (byte) 0));
        p32Var.addView(q32Var, tzg.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        p32Var.setClipChildren(false);
        n32Var2.setClipChildren(false);
        q32Var.setClipChildren(false);
        m32Var.setPadding(an.M(10.0f), an.M(2.0f), an.M(10.0f), an.M(10.0f));
        m32Var.setWillNotDraw(false);
        t32 t32Var = new t32(this, context, c42Var, krdVar);
        this.b2 = t32Var;
        t32Var.N = true;
        t32Var.setKeyboardHost(mgfVar);
        t32Var.getEditText().addTextChangedListener(new u32(this, eVar));
        t32Var.getEditText().setPadding(0, an.M(9.0f), 0, an.M(9.0f));
        t32Var.getEditText().setLayoutParams(tzg.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        t32Var.getEditText().setTextSize(1, 17.0f);
        t32Var.getEmojiButton().setLayoutParams(tzg.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        t32Var.setHint(qo6.M0(2131754447, "AddCaption"));
        m32Var.addView(t32Var, tzg.e(-1, -2, e38.D1));
        m32Var.setAlpha(0.0f);
        m32Var.setVisibility(8);
        q32Var.addView(imageView, tzg.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        eo0 c5 = go0Var3.c(m32Var, r1g.o(krdVar), false);
        c5.s(an.M(22.0f));
        c5.r(an.M(7.0f));
        m32Var.setBackground(c5);
        m32Var.setPadding(an.M(11.0f), an.M(9.0f), an.M(11.0f), an.M(9.0f));
        ip ipVar3 = new ip(context, false, false, false);
        this.E0 = ipVar3;
        ipVar3.setScaleProperty(0.6f);
        ipVar3.setVisibility(8);
        ipVar3.setTextSize(an.M(15.0f));
        qsd.U(ipVar3, i7, krdVar);
        ipVar3.setTypeface(an.o());
        ipVar3.setGravity(17);
        ipVar3.setAllowCancel(true);
        m32Var.addView(ipVar3, tzg.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_link_below);
        qsd.s(imageView3, ord.Ie, krdVar, mode);
        t32Var.addView(imageView3, tzg.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        final byte b7 = 2;
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: a32
            public final /* synthetic */ t42 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n52 n52Var;
                byte b32 = b7;
                t42 t42Var = this.b;
                switch (b32) {
                    case 0:
                        long j = t42Var.i2;
                        if (j < 0 && (n52Var = (n52) t42Var.J1.get(-j)) != null) {
                            hy0 webViewContainer = n52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = t42Var.k1;
                        if (!z4) {
                            t42Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = t42Var.k1;
                        if (z5) {
                            t42Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        t42Var.H0();
                        break;
                    default:
                        if (t42Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = t42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof t17) {
                                        t17 t17Var = (t17) entry.getValue();
                                        if (t17Var.d()) {
                                            t17Var.O = Boolean.valueOf(j0);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.T.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i62);
                                                if (childAt instanceof uo8) {
                                                    uo8 uo8Var = (uo8) childAt;
                                                    if (uo8Var.getPhotoEntry() == t17Var) {
                                                        uo8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                pxa.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            t42Var.r1(true);
                            u4b u4bVar = t42Var.p2;
                            n4b n4bVar2 = t42Var.k2;
                            ns5 ns5Var = t42Var.w2;
                            if (ns5Var != null) {
                                ns5Var.f(true);
                            }
                            ns5 ns5Var2 = new ns5(t42Var.getContext(), 1);
                            t42Var.w2 = ns5Var2;
                            ns5Var2.v(an.X2(qo6.M0(!j0 ? 2131748471 : 2131748472, null)));
                            t42Var.w2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                            t42Var.w2.q(1.0f, -((t42Var.d.getWidth() - ((u4bVar.getWidth() / 2.0f) + (u4bVar.getX() + (n4bVar2.getMenu().getTranslationX() + n4bVar2.getMenu().getX())))) - an.M(14.0f)));
                            t42Var.w2.setTranslationY(((n4bVar2.getTranslationY() + t42Var.i3.f) + t42Var.N0()) - an.M(54.0f));
                            ns5 ns5Var3 = t42Var.w2;
                            ns5Var3.u0 = new v02(t42Var, ns5Var2, (byte) 5);
                            t42Var.d.addView(ns5Var3, tzg.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            t42Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.H0 = imageView4;
        ud udVar2 = new ud(context);
        this.I0 = udVar2;
        imageView4.setImageDrawable(udVar2);
        imageView4.setScaleType(scaleType);
        qsd.s(imageView4, i8, krdVar, mode2);
        e4a d06 = ord.d0(ord.u0(i9, this.a), 1, an.M(16.0f));
        msd M11 = qsd.M(i9);
        imageView4.setBackground(d06);
        qsd.j(imageView4, d06, null, M11, krdVar);
        m32Var.addView(imageView4, tzg.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(qo6.M0(2131755003, null));
        m6h.a(imageView4);
        final byte b8 = 2;
        imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: z22
            public final /* synthetic */ t42 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b8;
                krd krdVar2 = krdVar;
                final t42 t42Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c52 = 1;
                char c22 = 1;
                switch (b42) {
                    case 0:
                        t42Var.k2.x(true);
                        PhotoViewer s0 = PhotoViewer.s0();
                        e eVar2 = t42Var.n1;
                        s0.U1(null, eVar2, krdVar2);
                        PhotoViewer.s0().V1(t42Var);
                        PhotoViewer s02 = PhotoViewer.s0();
                        int i62 = t42Var.Z2;
                        boolean z4 = t42Var.a3;
                        s02.h = i62;
                        s02.n = z4;
                        if (!t42Var.g3.I()) {
                            an.x1(eVar2.getFragmentView().findFocus());
                            t42Var.j(t42Var.b.findFocus());
                        }
                        File w = urb.w(t42Var.Q2, "webp");
                        Point point = an.q;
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
                            mk4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        t17 t17Var = new t17(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(t17Var);
                        PhotoViewer.s0().p1(arrayList2, 0, 11, false, new k32(t42Var, t17Var), eVar2 instanceof rx1 ? (rx1) eVar2 : null);
                        if (t42Var.K0) {
                            PhotoViewer.s0().V(null, null, true, t42Var.N0);
                            break;
                        }
                        break;
                    case 1:
                        q32 q32Var2 = t42Var.Q1;
                        if (q32Var2 != null) {
                            kq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(t42Var.getContext(), krdVar2);
                            a1Var.l1(q32Var2.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            a1Var.d2 = new qhe() { // from class: b32
                                @Override // qhe
                                public final void a(Object obj) {
                                    byte b52 = c32;
                                    t42 t42Var2 = t42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            t32 t32Var2 = t42Var2.b2;
                                            t32Var2.setText(charSequence);
                                            t32Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            q32 q32Var22 = t42Var2.Q1;
                                            q32Var22.setText(charSequence);
                                            q32Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var.j1(t42Var.d1, t42Var.O2 != null, new c32(t42Var, c52 == true ? 1 : 0));
                            a1Var.show();
                            break;
                        }
                        break;
                    default:
                        t32 t32Var2 = t42Var.b2;
                        if (t32Var2 != null) {
                            kq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(t42Var.getContext(), krdVar2);
                            a1Var2.l1(t32Var2.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            a1Var2.d2 = new qhe() { // from class: b32
                                @Override // qhe
                                public final void a(Object obj) {
                                    byte b52 = objArr3;
                                    t42 t42Var2 = t42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            t32 t32Var22 = t42Var2.b2;
                                            t32Var22.setText(charSequence);
                                            t32Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            q32 q32Var22 = t42Var2.Q1;
                                            q32Var22.setText(charSequence);
                                            q32Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var2.j1(t42Var.d1, t42Var.O2 != null, new c32(t42Var, objArr == true ? 1 : 0));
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
        n32 n32Var3 = new n32(this, context, b8);
        this.T1 = n32Var3;
        n32Var3.setFocusable(true);
        n32Var3.setFocusableInTouchMode(true);
        n32Var3.setVisibility(4);
        n32Var3.setScaleX(0.2f);
        n32Var3.setScaleY(0.2f);
        n32Var3.setAlpha(0.0f);
        n32Var3.setClipChildren(false);
        n32Var3.setClipToPadding(false);
        this.d.addView(n32Var3, tzg.e(e38.u1, 50, 85));
        v32 v32Var = new v32(this, krdVar, context);
        this.U1 = v32Var;
        v32Var.setImportantForAccessibility(2);
        n32Var3.addView(v32Var, tzg.e(-1, -1, e38.D1));
        v32Var.setTranslationX(this.w);
        int M12 = an.M(52.0f);
        int M13 = an.M(38.0f);
        v32Var.O = M12;
        v32Var.P = M13;
        float M14 = an.M(7.0f);
        float M15 = an.M(6.0f);
        v32Var.S = M14;
        v32Var.T = M15;
        v32Var.w0 = true;
        final byte b9 = 3;
        v32Var.setOnClickListener(new View.OnClickListener(this) { // from class: a32
            public final /* synthetic */ t42 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n52 n52Var;
                byte b32 = b9;
                t42 t42Var = this.b;
                switch (b32) {
                    case 0:
                        long j = t42Var.i2;
                        if (j < 0 && (n52Var = (n52) t42Var.J1.get(-j)) != null) {
                            hy0 webViewContainer = n52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = t42Var.k1;
                        if (!z4) {
                            t42Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = t42Var.k1;
                        if (z5) {
                            t42Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        t42Var.H0();
                        break;
                    default:
                        if (t42Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = t42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof t17) {
                                        t17 t17Var = (t17) entry.getValue();
                                        if (t17Var.d()) {
                                            t17Var.O = Boolean.valueOf(j0);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.T.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i62);
                                                if (childAt instanceof uo8) {
                                                    uo8 uo8Var = (uo8) childAt;
                                                    if (uo8Var.getPhotoEntry() == t17Var) {
                                                        uo8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                pxa.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            t42Var.r1(true);
                            u4b u4bVar = t42Var.p2;
                            n4b n4bVar2 = t42Var.k2;
                            ns5 ns5Var = t42Var.w2;
                            if (ns5Var != null) {
                                ns5Var.f(true);
                            }
                            ns5 ns5Var2 = new ns5(t42Var.getContext(), 1);
                            t42Var.w2 = ns5Var2;
                            ns5Var2.v(an.X2(qo6.M0(!j0 ? 2131748471 : 2131748472, null)));
                            t42Var.w2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                            t42Var.w2.q(1.0f, -((t42Var.d.getWidth() - ((u4bVar.getWidth() / 2.0f) + (u4bVar.getX() + (n4bVar2.getMenu().getTranslationX() + n4bVar2.getMenu().getX())))) - an.M(14.0f)));
                            t42Var.w2.setTranslationY(((n4bVar2.getTranslationY() + t42Var.i3.f) + t42Var.N0()) - an.M(54.0f));
                            ns5 ns5Var3 = t42Var.w2;
                            ns5Var3.u0 = new v02(t42Var, ns5Var2, (byte) 5);
                            t42Var.d.addView(ns5Var3, tzg.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            t42Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        v32Var.setOnLongClickListener(new wo1(this, context, krdVar, eVar, (byte) 1));
        textPaint.setTextSize(an.M(12.0f));
        textPaint.setTypeface(an.o());
        l32 l32Var2 = new l32(this, context, (byte) 1);
        l32Var2.setAlpha(0.0f);
        l32Var2.setScaleX(0.2f);
        l32Var2.setScaleY(0.2f);
        if (z) {
            M();
        }
        vf8 vf8Var = new vf8(context);
        this.W0 = vf8Var;
        this.d.addView(vf8Var, tzg.c(-1.0f, -1));
        jo0 jo0Var = new jo0(krdVar);
        jo0Var.e = new w22(this, (byte) 4);
        jo0Var.c = new w22(this, (byte) 5);
        jo0Var.d = new w22(this, (byte) 6);
        jo0Var.b = new w22(this, (byte) 7);
        float O = an.O(3.3333333f);
        float O2 = an.O(0.6666667f);
        jo0Var.n = O;
        jo0Var.r = O2;
        float O3 = an.O(1.0f);
        float O4 = an.O(0.6666667f);
        jo0Var.f = O3;
        jo0Var.h = O4;
        aVar.U(go0Var3, jo0Var, false);
        n4bVar.d0 = go0Var3;
        n4bVar.e0 = jo0Var;
        n4bVar.C();
        n4bVar.setMenuGlassColorProvider(r1g.m(krdVar));
        chatAttachAlertPhotoLayout.T.getFastScroll().a(go0Var3, jo0Var);
        if (fb5Var5 != null && fb5Var4 != null) {
            cb5 cb5Var = new cb5(fb5Var5, fb5Var4);
            go0 go0Var5 = new go0(cb5Var, fb5Var4, bb5Var);
            go0Var5.k = true;
            int M16 = an.M(48.0f);
            go0Var5.d = M16;
            go0Var5.e = M16;
            go0Var5.j = this.e;
            n4bVar.E0 = go0Var5;
            n4bVar.F0 = cb5Var;
        }
        is9Var.c(1L, false);
        this.e.i(this.d);
        ea5 ea5Var2 = this.e;
        ea5Var2.a = new w22(this, (byte) 8);
        if (t95Var != null) {
            ea5Var2.p = new w22(this, (byte) 9);
            hs hsVar = ea5Var2.q;
            if (hsVar == null) {
                hsVar = new hs();
                hsVar.c = new float[64];
                hsVar.d = new float[64];
                i = -1;
                hsVar.b = -1;
                ea5Var2.q = hsVar;
            } else {
                i = -1;
            }
            hsVar.b = i;
        }
    }

    public static boolean H(h42 h42Var) {
        return (h42Var == null || h42Var.getImeMode() != 0 || h42Var.getKeyboardList() == null) ? false : true;
    }

    public static void O0(h42 h42Var) {
        if (h42Var != null) {
            int i = qsd.b;
            Object tag = h42Var.getTag(R.id.theme_generation);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            h42Var.setTag(R.id.theme_generation, Integer.valueOf(i));
            try {
                qsd.c0(h42Var, true);
                h42Var.i();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    public static float j1(h42 h42Var) {
        return (h42Var == null || h42Var.Z()) ? 1.0f : 0.0f;
    }

    public static void z(n00 n00Var, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() != 0 || f2 <= 0.0f) {
            return;
        }
        float f3 = i + f;
        float height = (f + view.getHeight()) - i2;
        boolean isEmpty = n00Var.A.isEmpty();
        RectF rectF = n00Var.A;
        if (isEmpty) {
            rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
        } else {
            rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
        }
        n00Var.B = Math.max(n00Var.B, f2);
    }

    public static boolean z0(TLRPC.User user) {
        return (user == null || zfe.D(user) || zfe.v(user) || zfe.z(user) || zfe.C(user.id) || zfe.B(user) || zfe.u(user) || user.id == 489000 || kq7.O2(user)) ? false : true;
    }

    public final void A(h42 h42Var) {
        float j1 = j1(h42Var);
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
        ofFloat.addUpdateListener(new x22(this, (byte) 2));
        ofFloat.addListener(new g00(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(d93.h);
        this.D3 = ofFloat;
        ofFloat.start();
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        n42 n42Var = this.g3;
        if (n42Var == null || this.D2) {
            return;
        }
        boolean I = n42Var.I();
        this.D2 = true;
        an.i3(new pn7((Object) this, (Object) editTextBoldCursor, z, (byte) 12), I ? 200L : 0L);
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
        ord.B1(p0, drawable);
        this.i4 = p0;
        L(p0);
        D(true);
        this.d.invalidate();
    }

    public final void C(n00 n00Var) {
        n4b n4bVar = this.k2;
        if (n4bVar != null) {
            n4bVar.setTranslationY(n00Var.D - n00Var.f);
            View backButton = n4bVar.getBackButton();
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = n00Var.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                int i = n00Var.l > 0.0f ? 0 : 4;
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            n4bVar.setForceSkipTouches(n00Var.l < 0.5f);
            if (n4bVar.getDoneButton() != null) {
                n4bVar.b0(1.0f - n00Var.l, m0() - an.M(7.0f), an.M(7.0f));
            }
        }
    }

    public final void C0() {
        int i = 0;
        while (true) {
            h42[] h42VarArr = this.I1;
            if (i >= h42VarArr.length) {
                break;
            }
            h42 h42Var = h42VarArr[i];
            if (h42Var != null) {
                h42Var.w();
            }
            i++;
        }
        int i2 = this.Q2;
        e38.f(i2).n(this, e38.V0);
        e38.f(i2).n(this, e38.f5);
        e38.f(i2).n(this, e38.o5);
        e38.f(i2).n(this, e38.H1);
        this.Z0 = true;
        q32 q32Var = this.Q1;
        if (q32Var != null) {
            q32Var.q();
        }
        t32 t32Var = this.b2;
        if (t32Var != null) {
            t32Var.q();
        }
    }

    public final void D(boolean z) {
        h42 h42Var;
        CharSequence charSequence;
        o92 o92Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        n4b n4bVar = this.k2;
        if (n4bVar != null) {
            m4b m4bVar = n4bVar.c;
            n72 n72Var = this.l2;
            if (n72Var == null || (h42Var = this.K1) == null) {
                return;
            }
            h42 h42Var2 = this.L1;
            h42 h42Var3 = (h42Var2 == null || n72Var.d != 0.0f) ? h42Var : h42Var2;
            o42 headerSpec = h42Var3.getHeaderSpec();
            h42 h42Var4 = this.m4;
            boolean z2 = h42Var3 != h42Var4 && (h42Var4 == null || (o92Var = this.z1) == null || !((h42Var3 == (chatAttachAlertPhotoLayout = this.s1) && h42Var4 == o92Var) || (h42Var3 == o92Var && h42Var4 == chatAttachAlertPhotoLayout)));
            if (n72Var.d == 0.0f && this.j4 > 0.0f && (headerSpec.c == null || z2 || !h42Var3.a0())) {
                W0(false, z);
                if (this.j4 > 0.0f) {
                    return;
                }
            }
            h42 h42Var5 = this.m4;
            if (h42Var5 != h42Var3) {
                this.m4 = h42Var3;
                if (h42Var5 != null) {
                    h42Var5.A(false);
                }
                h42Var3.A(true);
            }
            boolean z3 = n72Var.d >= 0.5f;
            if (z3 || (charSequence = headerSpec.c) == null) {
                charSequence = headerSpec.a;
            }
            boolean z4 = (z3 || headerSpec.c == null) ? false : true;
            Runnable runnable = z4 ? headerSpec.d : headerSpec.b;
            byte b = runnable == null ? (byte) 0 : z4 ? headerSpec.e : (byte) 1;
            if (!TextUtils.equals(charSequence, this.n4)) {
                this.n4 = charSequence;
                if (!z || n4bVar.getAlpha() <= 0.0f) {
                    n4bVar.setTitle(charSequence);
                } else {
                    boolean z5 = !z3;
                    if (n4bVar.N()) {
                        m4bVar.n = b;
                        m4bVar.f(charSequence, z5, 150L, d93.h);
                        m4bVar.a(0);
                    } else {
                        n4bVar.setTitle(charSequence);
                        n4bVar.g0(b, m4bVar.h);
                    }
                    this.p4 = b;
                }
            }
            if (runnable != this.o4 || b != this.p4) {
                this.o4 = runnable;
                this.p4 = b;
                n4bVar.g0(b, runnable);
            }
            int i = headerSpec.f;
            if (i == 0) {
                i = R.drawable.ic_ab_back;
            }
            int i2 = this.q4;
            if (i != i2) {
                if (i2 == 0 || !z) {
                    n4bVar.setBackButtonImage(i);
                } else {
                    n4bVar.setBackButtonImageAnimated(i);
                }
                this.q4 = i;
            }
            this.o2.Y(headerSpec.g, z);
            this.p2.Y(headerSpec.h, z);
            this.q2.Y(false, z);
            this.r2.Y(headerSpec.i, z);
            if (headerSpec.j) {
                if (n4bVar.getDoneButton() == null) {
                    n4bVar.D(40, qo6.M0(2131751676, null), p4b.b, o4b.b);
                    n4bVar.b0(1.0f - this.i3.l, m0() - an.M(7.0f), an.M(7.0f));
                }
                n4bVar.getDoneButton().a(headerSpec.k, z);
            } else {
                q4b q4bVar = n4bVar.n;
                if (q4bVar != null) {
                    n4bVar.removeView(q4bVar);
                    n4bVar.n = null;
                    n4bVar.t();
                    n4bVar.requestLayout();
                }
            }
            W0(headerSpec.c != null && h42Var3.a0(), z);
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
            p42 p42Var = this.r3;
            if (i == p42Var.a && round == p42Var.b) {
                return;
            }
            int length = g0.length;
            for (int i2 = 0; i2 < length; i2++) {
                View view = g0[i2];
                n32 n32Var = this.E2;
                view.offsetTopAndBottom((view == n32Var ? p42Var.b : p42Var.a) - (view == n32Var ? round : i));
            }
            p42Var.a = i;
            p42Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void E0(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r = tL_attachMenuBot != null ? tL_attachMenuBot.short_name : zfe.r(user);
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = q57.e0(this.Q2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = qo6.a0("BotRemoveFromMenu", null, 2131752945, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = qo6.M0(2131752944, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        if (tL_attachMenuBot == null) {
            a0 = qo6.a0("BotRemoveInlineFromMenu", null, 2131752943, r);
        }
        dfVar.X = an.X2(a0);
        alertDialog$Builder.j(qo6.M0(2131747396, "OK"), new dg((Object) this, (Object) tL_attachMenuBot, (Object) user, (byte) 20));
        g19.z("Cancel", 2131752532, alertDialog$Builder, null);
    }

    public final void F() {
        an.t3(this, 0, false, null);
        an.n3(this, ((double) an.B(p0())) > 0.721d);
    }

    public final void F0() {
        int i = 0;
        while (true) {
            h42[] h42VarArr = this.I1;
            if (i >= h42VarArr.length) {
                this.j3 = true;
                return;
            }
            h42 h42Var = h42VarArr[i];
            if (h42Var != null) {
                h42Var.K();
            }
            i++;
        }
    }

    public final void G() {
        ka5 ka5Var;
        q82 q82Var;
        int i;
        n00 n00Var = this.i3;
        n4b n4bVar = this.k2;
        if (n4bVar != null) {
            n4bVar.setRowHeight(n00Var.C);
        }
        l32 l32Var = this.h1;
        if (l32Var != null && (ka5Var = this.f1) != null) {
            int left = l32Var.getLeft();
            int top = l32Var.getTop();
            int i2 = n00Var.h;
            int max = (int) Math.max(n00Var.u, 0.0f);
            int i3 = n00Var.i;
            int ceil = (int) Math.ceil(n00Var.E);
            Rect rect = this.i1;
            rect.set(i2, max, i3, ceil);
            int i4 = -left;
            int i5 = -top;
            rect.offset(i4, i5);
            ka5Var.setBounds(rect);
            ka5Var.setAlpha((int) (n00Var.F * 255.0f));
            rect.set(n00Var.h, (int) Math.floor(n00Var.G), n00Var.i, n00Var.e);
            rect.offset(i4, i5);
            ka5 ka5Var2 = this.g1;
            ka5Var2.setBounds(rect);
            ka5Var2.setAlpha((int) (n00Var.H * 255.0f));
            l32Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if (chatAttachAlertPhotoLayout != null && (q82Var = chatAttachAlertPhotoLayout.T) != null && q82Var.getFastScroll() != null && q82Var.getFastScroll().l0 != (i = ((int) (n00Var.E - n00Var.f)) + chatAttachAlertPhotoLayout.S1)) {
                q82Var.getFastScroll().l0 = i;
                if (q82Var.h1 != null && q82Var.getMeasuredHeight() != 0) {
                    q82Var.r1();
                    q82Var.q1(q82Var.getTop());
                    q82Var.h1.invalidate();
                }
            }
        }
        C(n00Var);
        m32 m32Var = this.a2;
        if (m32Var != null && m32Var.getVisibility() == 0) {
            u1();
        }
        if (n00Var.m && this.L1 != null) {
            h42 h42Var = this.K1;
            float f = n00Var.u - n00Var.q;
            if (h42Var.getTranslationY() != f) {
                h42Var.setTranslationY(f);
                h42Var.u();
            }
            h42 h42Var2 = this.L1;
            float f2 = n00Var.u - n00Var.k[1];
            if (h42Var2.getTranslationY() != f2) {
                h42Var2.setTranslationY(f2);
                h42Var2.u();
            }
        }
        int i6 = 0;
        while (i6 < 2) {
            h42 h42Var3 = i6 == 0 ? this.K1 : this.L1;
            if (h42Var3 != null) {
                h42Var3.R(n00Var);
            }
            i6++;
        }
        this.d.invalidate();
    }

    public final void G0() {
        int i = 0;
        this.j3 = false;
        while (true) {
            h42[] h42VarArr = this.I1;
            if (i >= h42VarArr.length) {
                break;
            }
            h42 h42Var = h42VarArr[i];
            if (h42Var != null) {
                h42Var.M();
            }
            i++;
        }
        if (isShowing()) {
            this.g3.I();
        }
        m42 m42Var = this.H2;
        if (m42Var != null) {
            m42Var.f();
        }
    }

    public final void H0() {
        vh7 vh7Var = this.O2;
        e eVar = this.n1;
        int i = this.Q2;
        if (vh7Var != null && vh7Var.D5() && !yg2.z(i, 24, vh7.E0(this.O2.k)) && (eVar instanceof rx1)) {
            rx1 rx1Var = (rx1) eVar;
            kk7 kk7Var = rx1Var.D5;
            if (kk7Var == null) {
                kk7Var = kk7.b(this.O2.k.suggested_post);
            }
            if (!sgb.R(i, kk7Var.a)) {
                rx1Var.Lc(kk7Var);
                return;
            }
        }
        if (this.O0 - this.P0 < 0) {
            an.E3(this.D0);
            an.E3(this.E0);
            try {
                this.U1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (kq7.w1(i).T3() || kq7.w1(i).r4.y1.f() <= this.P0) {
                return;
            }
            b1(eVar);
            return;
        }
        if (this.O2 == null && (eVar instanceof rx1)) {
            rx1 rx1Var2 = (rx1) eVar;
            if (rx1Var2.f8()) {
                mgf I = dl.I(getContext(), rx1Var2.a(), new w22(this, (byte) 13), this.a);
                this.q1 = I != null ? (d01) I.b : null;
                return;
            }
        }
        h42 h42Var = this.K1;
        if (h42Var == this.s1 || h42Var == this.z1) {
            R0(true, 0, 0, this.Z1, w0());
        } else {
            if (h42Var.W(true, 0, 0, this.Z1, w0())) {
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
        if (i == 6 && an.L1(eVar)) {
            if (this.x1 == null) {
                a82 a82Var = new a82(this, getContext(), this.a, (this.L0 || this.Y2) ? false : true);
                this.x1 = a82Var;
                this.I1[5] = a82Var;
                y72 y72Var = this.y4;
                if (y72Var != null) {
                    a82Var.setDelegate(y72Var);
                } else if (eVar instanceof rx1) {
                    a82Var.setDelegate(new w22(this, (byte) 20));
                }
            }
            d1(this.x1);
        }
    }

    public final boolean J() {
        e eVar = this.n1;
        return (eVar instanceof rx1) && ((rx1) eVar).c5();
    }

    public final void J0(boolean z) {
        boolean z2 = this.U2;
        krd krdVar = this.a;
        if (!z2 && z) {
            jb2 jb2Var = new jb2(3, this, krdVar, getContext());
            this.X0 = jb2Var;
            d1(jb2Var);
        }
        int i = 1;
        if (this.u1 == null) {
            d52 d52Var = new d52(this, krdVar, getContext());
            this.u1 = d52Var;
            this.I1[3] = d52Var;
            d52Var.setupBlurredSearchField(this.N4);
            this.u1.setDelegate(new w22(this, (byte) 19));
            if (this.L0) {
                this.u1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.n1;
        if (eVar instanceof rx1) {
            TLRPC.Chat chat = ((rx1) eVar).e;
            d52 d52Var2 = this.u1;
            if ((chat == null || yg2.N(chat) || !chat.slowmode_enabled) && this.O2 == null) {
                i = -1;
            }
            d52Var2.setMaxSelectedFiles(i);
        }
        if (z) {
            d1(this.u1);
        }
    }

    public final boolean K(CharSequence charSequence) {
        e eVar = this.n1;
        if (!(eVar instanceof rx1)) {
            return false;
        }
        return ChatActivityEnterView.N(this.Q2, ((rx1) eVar).a(), eVar, charSequence);
    }

    public final void K0() {
        boolean z = this.X2;
        krd krdVar = this.a;
        if (!z) {
            jb2 jb2Var = new jb2(5, this, krdVar, getContext());
            this.X0 = jb2Var;
            d1(jb2Var);
        }
        if (this.t1 == null) {
            g62 g62Var = new g62(this, krdVar, getContext());
            this.t1 = g62Var;
            this.I1[2] = g62Var;
            g62Var.setupBlurredSearchField(this.N4);
            this.t1.setDelegate(new a42(this));
        }
        e eVar = this.n1;
        if (eVar instanceof rx1) {
            TLRPC.Chat chat = ((rx1) eVar).e;
            this.t1.setMultipleSelectionAllowed(chat == null || yg2.N(chat) || !chat.slowmode_enabled);
        }
        d1(this.t1);
    }

    public final void L(int i) {
        int customActionBarColorKey;
        if (this.o3) {
            h42 h42Var = this.L1;
            if (h42Var == null) {
                h42Var = this.K1;
            }
            if ((h42Var instanceof n52) && (customActionBarColorKey = ((n52) h42Var).getCustomActionBarColorKey()) >= 0) {
                this.p3 = ord.u0(customActionBarColorKey, this.a);
            }
            i = this.p3;
        }
        bb5 bb5Var = this.M4;
        if (bb5Var.b != i) {
            bb5Var.a(i);
            o1();
            l32 l32Var = this.h1;
            if (l32Var != null) {
                l32Var.invalidate();
            }
        }
    }

    public final void L0(boolean z) {
        boolean z2 = this.R2;
        krd krdVar = this.a;
        if (!z2 && z) {
            jb2 jb2Var = new jb2(4, this, krdVar, getContext());
            this.X0 = jb2Var;
            d1(jb2Var);
        }
        boolean z3 = false;
        if (this.y1 == null) {
            z62 z62Var = new z62(this.R0 ? 2 : 0, this, krdVar, getContext());
            this.y1 = z62Var;
            this.I1[4] = z62Var;
            z62Var.setDelegate(new b42(this));
        }
        int i = 1;
        if (this.L0) {
            this.y1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.n1;
            if (eVar instanceof rx1) {
                TLRPC.Chat chat = ((rx1) eVar).e;
                z62 z62Var2 = this.y1;
                if ((chat == null || yg2.N(chat) || !chat.slowmode_enabled) && this.O2 == null) {
                    i = -1;
                }
                z62Var2.setMaxSelectedFiles(i);
            } else {
                this.y1.setMaxSelectedFiles(this.Z2);
                z62 z62Var3 = this.y1;
                if (!this.R0 && !this.a1) {
                    z3 = true;
                }
                z62Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        z62 z62Var4 = this.y1;
        z62Var4.u0 = this.R0;
        if (z) {
            d1(z62Var4);
        }
    }

    public final void M() {
        o32 o32Var = this.F2;
        if (o32Var == null) {
            return;
        }
        int childCount = o32Var.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            o32Var.getChildAt(i2);
        }
        boolean z = this.k3;
        int i3 = z ? ord.Qg : ord.d5;
        vz0 vz0Var = this.y2;
        krd krdVar = this.a;
        qsd.X(vz0Var, i3, krdVar);
        int u0 = ord.u0(z ? ord.Qg : ord.d5, krdVar);
        boolean z2 = (this.a4 && u0 == this.Z3) ? false : true;
        this.a4 = true;
        this.Z3 = u0;
        t7 t7Var = this.t2;
        if (z2) {
            t7Var.setIconColor(u0);
        }
        ord.B1(ord.u0(z ? ord.Rg : ord.C5, krdVar), t7Var.getBackground());
        int i4 = ord.y8;
        t7Var.O(ord.u0(i4, krdVar), false);
        t7Var.O(ord.u0(i4, krdVar), true);
        t7Var.I(ord.u0(ord.A8, krdVar));
        t7 t7Var2 = this.v2;
        if (t7Var2 != null && z2) {
            t7Var2.setIconColor(u0);
        }
        t7 t7Var3 = this.x2;
        if (t7Var3 != null) {
            if (z2) {
                t7Var3.setIconColor(u0);
            }
            ord.B1(ord.u0(z ? ord.Rg : ord.C5, krdVar), t7Var3.getBackground());
        }
        q32 q32Var = this.Q1;
        krd krdVar2 = q32Var.P;
        v04 v04Var = q32Var.a;
        int i5 = q32Var.O;
        if (i5 == 0) {
            v04Var.setHintTextColor(ord.u0(ord.B6, krdVar2));
            int i6 = ord.A6;
            v04Var.setCursorColor(ord.u0(i6, krdVar2));
            v04Var.setTextColor(ord.u0(i6, krdVar2));
        } else if (i5 == 2 || i5 == 3) {
            v04Var.setHintTextColor(-1929379841);
            v04Var.setTextColor(-1);
            v04Var.setCursorColor(-1);
            v04Var.setHandlesColor(-1);
            v04Var.setHighlightColor(822083583);
            v04Var.H = -1;
        } else {
            v04Var.setHintTextColor(ord.u0(ord.n5, krdVar2));
            v04Var.setTextColor(ord.u0(ord.d5, krdVar2));
        }
        q32Var.c.setColorFilter(new PorterDuffColorFilter(ord.u0(ord.Ie, krdVar2), PorterDuff.Mode.MULTIPLY));
        w04 w04Var = q32Var.d;
        if (w04Var != null) {
            w04Var.updateColors();
        }
        qsd.l(o32Var, 21, ord.u5, krdVar);
        int i7 = z ? ord.Qg : ord.d5;
        a aVar = this.j2;
        qsd.l(aVar, 1, i7, krdVar);
        qsd.l(aVar, 3, z ? ord.Rg : ord.C5, krdVar);
        qsd.l(aVar, 5, z ? ord.Qg : ord.d5, krdVar);
        v1();
        int p0 = p0();
        ord.B1(p0, this.r);
        this.i4 = p0;
        L(p0);
        this.d.invalidate();
        while (true) {
            h42[] h42VarArr = this.I1;
            if (i >= h42VarArr.length) {
                F();
                return;
            }
            h42 h42Var = h42VarArr[i];
            if (h42Var != null) {
                h42Var.i();
            }
            i++;
        }
    }

    public final void M0() {
        if (this.H3 == null && r0() > this.W.e && !this.V0 && this.L1 == null && H(this.K1)) {
            int currentItemTop = this.K1.getCurrentItemTop();
            int o0 = o0(this.K1);
            if (currentItemTop == Integer.MAX_VALUE || currentItemTop <= o0) {
                return;
            }
            this.K1.getKeyboardList().D0(currentItemTop - o0, e38.Y3, d93.h);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r2.getSelectedItemsCount() > 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (vh7.o3(r0.k) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(boolean z) {
        boolean z2;
        e eVar = this.n1;
        if (eVar == null || !(eVar instanceof rx1)) {
            return;
        }
        rx1 rx1Var = (rx1) eVar;
        b14 b14Var = this.k1 ? this.b2 : this.Q1;
        String obj = b14Var != null ? b14Var.getText().toString() : null;
        if (this.O2 == null) {
            h42 h42Var = this.K1;
            z2 = true;
            if (h42Var != null) {
            }
            if (kb4.g(this.Q2).e(obj, rx1Var.C8) <= 0) {
                vh7 vh7Var = rx1Var.K5;
                if (vh7Var != null) {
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

    public final int N0() {
        int i = this.j0;
        int i2 = this.k0;
        if (i <= 0 || i2 <= 0) {
            Configuration configuration = getContext().getResources().getConfiguration();
            i = an.M(configuration.screenWidthDp);
            i2 = an.M(configuration.screenHeightDp);
        }
        return an.M(Math.min(i, i2) >= an.M(600.0f) ? 58.0f : i > i2 ? 48.0f : 56.0f);
    }

    public final void O() {
        qy4.d(this.R1, ayb.C(this.y0.e, this.z0.e, ttg.a(this.A0.e), this.Y2 ? 0.0f : 1.0f));
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 0) {
            Q();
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
            v32 v32Var = this.U1;
            if (v32Var != null) {
                v32Var.setEphemeralFactor(f);
                v32Var.setSameWidthFactor(f);
                return;
            }
            return;
        }
        if (i == 6) {
            this.j4 = f;
            n72 n72Var = this.l2;
            if (n72Var != null && n72Var.e != f) {
                n72Var.e = f;
                n72Var.a();
            }
            c42 c42Var = this.d;
            if (c42Var != null) {
                c42Var.invalidate();
            }
        }
    }

    public final void P0() {
        LongSparseArray longSparseArray;
        c42 c42Var = this.d;
        if (c42Var != null) {
            c42Var.setVisibility(4);
        }
        Object obj = this.C2;
        if (obj != null) {
            this.C2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof z8b) {
                ((z8b) obj).d();
            }
        }
        I();
        h42 h42Var = this.m4;
        this.m4 = null;
        if (h42Var != null) {
            h42Var.A(false);
        }
        R();
        n4b n4bVar = this.k2;
        if (n4bVar != null) {
            n4bVar.x(false);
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
            n52 n52Var = (n52) longSparseArray.valueAt(i);
            if (n52Var != null) {
                ArrayList arrayList = this.q3;
                if (!arrayList.contains(n52Var)) {
                    arrayList.add(n52Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        U();
        int i2 = 1;
        while (true) {
            h42[] h42VarArr = this.I1;
            if (i2 >= h42VarArr.length) {
                break;
            }
            h42 h42Var2 = h42VarArr[i2];
            if (h42Var2 != null) {
                h42Var2.w();
                this.d.removeView(h42VarArr[i2]);
                h42VarArr[i2] = null;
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
            WeakHashMap weakHashMap = sne.a;
            ine.c(fragmentView);
        }
    }

    public final void Q() {
        v32 v32Var = this.U1;
        n32 n32Var = this.T1;
        m32 m32Var = this.a2;
        if (m32Var == null || m32Var.getVisibility() != 0 || m32Var.getAlpha() == 0.0f) {
            n32Var.setTranslationY(0.0f);
            v32Var.setAlpha(1.0f);
            return;
        }
        float f = this.v0.e;
        float abs = Math.abs(an.V1(-1.0f, 1.0f, f));
        v32Var.setAlpha(abs * abs * abs * abs);
        n32Var.setTranslationY(an.V1(0.0f, ((m32Var.getTranslationY() + m32Var.getTop()) - n32Var.getTop()) + an.M(8.0f), d93.j.getInterpolation(f)));
    }

    public final void Q0() {
        c42 c42Var;
        I();
        this.O3 = false;
        if (g0() != null) {
            E(0);
        }
        p42 p42Var = this.r3;
        p42Var.a = 0;
        p42Var.b = 0;
        p42Var.c = 0;
        p42Var.d = 0;
        p42Var.e = 0;
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            this.D3 = null;
            valueAnimator.cancel();
        }
        this.C3 = j1(this.K1);
        h42 h42Var = this.x3;
        if (h42Var != null) {
            this.x3 = null;
            h42Var.G();
        }
        this.y3 = false;
        h42 h42Var2 = this.K1;
        if (h42Var2 != null) {
            h42Var2.E();
        }
        h42 h42Var3 = this.L1;
        if (h42Var3 != null && h42Var3 != this.K1) {
            h42Var3.E();
        }
        this.t3 = false;
        this.u3 = false;
        if (this.v3 && (c42Var = this.d) != null) {
            c42Var.removeCallbacks(this.w3);
        }
        this.v3 = false;
        q32 q32Var = this.Q1;
        if (q32Var != null && this.J4 != null) {
            l1();
        }
        if (q32Var != null) {
            q32Var.s(false);
            q32Var.e();
        }
        t32 t32Var = this.b2;
        if (t32Var != null) {
            t32Var.s(false);
            t32Var.e();
        }
    }

    public final void R() {
        a aVar = this.j2;
        if (aVar.r0) {
            aVar.t(true);
        }
        n4b n4bVar = this.k2;
        if (n4bVar == null || !n4bVar.Q) {
            return;
        }
        n4bVar.y(true);
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.P2) {
            return false;
        }
        e eVar = this.n1;
        if (eVar instanceof rx1) {
            rx1 rx1Var = (rx1) eVar;
            TLRPC.Chat chat = rx1Var.e;
            if (rx1Var.j() != null || ((yg2.T(chat) && chat.megagroup) || !yg2.T(chat))) {
                kq7.w1(this.Q2).c4.edit().putBoolean("silent_" + rx1Var.a(), !z).commit();
            }
        }
        if (K(j0().getText())) {
            return true;
        }
        B();
        if (this.A0.f) {
            this.P2 = true;
            this.g3.J0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long k0 = k0();
        h42 h42Var = this.K1;
        return dl.Y(this.Q2, k0, f0() + (h42Var != null ? h42Var.getSelectedItemsCount() : 1), new qhe() { // from class: g32
            @Override // qhe
            public final void a(Object obj) {
                t42 t42Var = t42.this;
                t42Var.P2 = true;
                t42Var.g3.J0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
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
        m32 m32Var;
        ?? r5;
        p32 p32Var;
        if (this.d == null || this.K1 == null || this.f4) {
            return;
        }
        n00 n00Var = this.i3;
        n00Var.K = 0;
        RectF rectF = n00Var.A;
        RectF rectF2 = n00Var.y;
        int[] iArr = n00Var.b;
        float[] fArr = n00Var.k;
        n00Var.C = N0();
        j00 j00Var = this.b;
        n00Var.a(j00Var.getWidth());
        n00Var.c = j00Var.getHeight();
        n00Var.d = this.d.getWidth();
        n00Var.e = this.d.getHeight();
        boolean z2 = this.o1;
        n00Var.f = z2 ? 0 : this.W.c;
        n00Var.g = this.W.e;
        int i2 = this.w;
        n00Var.h = i2;
        n00Var.i = this.d.getWidth() - i2;
        n00Var.j = q0();
        for (int i3 = 0; i3 < 2; i3++) {
            fArr[i3] = (n00Var.f + iArr[i3]) - n00Var.j;
        }
        h42 h42Var = this.L1;
        boolean z3 = h42Var != null && ((this.K1 instanceof o92) || (h42Var instanceof o92));
        n00Var.r = z3;
        n00Var.s = z3 ? this.l1 : 0.0f;
        n72 n72Var = this.l2;
        n00Var.l = n72Var != null ? n72Var.d : 0.0f;
        n00Var.a(this.j4);
        if (n00Var.m) {
            float f3 = n00Var.p;
            f = (an.M(78.0f) * n00Var.o) + kl4.z(fArr[1], f3, n00Var.n, f3);
        } else if (n00Var.r) {
            float f4 = fArr[0];
            f = kl4.z(fArr[1], f4, n00Var.s, f4);
        } else {
            f = fArr[0];
        }
        float max = Math.max(f, 0.0f);
        float f5 = n00Var.l;
        n00Var.u = kl4.z(0.0f, max, f5, max) - n00Var.t;
        n00Var.v = 1.0f - f5;
        int i4 = this.i4;
        n00Var.w = i4;
        n00Var.x = Color.alpha(i4) == 255 && !z2;
        int M = an.M(7.0f);
        rectF2.setEmpty();
        n00Var.z = 0.0f;
        m32 m32Var2 = this.a2;
        if (m32Var2 == null || m32Var2.getVisibility() != 0 || m32Var2.getAlpha() <= 0.0f) {
            i = 0;
            z = 1;
            f2 = 1.0f;
        } else {
            float s0 = s0(n00Var) + m32Var2.getTop();
            float f6 = M;
            i = 0;
            f2 = 1.0f;
            z = 1;
            rectF2.set(m32Var2.getX() + f6, s0 + f6, (m32Var2.getX() + m32Var2.getWidth()) - f6, (s0 + m32Var2.getHeight()) - f6);
            n00Var.z = m32Var2.getAlpha();
        }
        rectF.setEmpty();
        n00Var.B = 0.0f;
        n32 n32Var = this.E2;
        if (n32Var != null) {
            m32Var = m32Var2;
            z(n00Var, n32Var, n32Var.getY(), M, M, n32Var.getAlpha());
        } else {
            m32Var = m32Var2;
        }
        n32 n32Var2 = this.P1;
        if (n32Var2 != null && (p32Var = this.O1) != null && p32Var.getAlpha() > 0.0f) {
            z(n00Var, n32Var2, n32Var2.getY(), M + p32Var.getTop() + ((int) this.c3), 0, n32Var2.getAlpha() * p32Var.getAlpha());
        }
        n32 n32Var3 = this.T1;
        if (n32Var3 != null) {
            float f7 = (m32Var == null || m32Var.getVisibility() != 0 || m32Var.getAlpha() == 0.0f) ? 0.0f : this.v0.e;
            if (f7 < f2) {
                z(n00Var, n32Var3, n32Var3.getTop(), 0, 0, (f2 - f7) * n32Var3.getAlpha());
            }
        }
        ip ipVar = this.L2;
        if (ipVar != null) {
            int i5 = i;
            z(n00Var, ipVar, ipVar.getY(), i5 == true ? 1 : 0, i, ipVar.getAlpha());
            r5 = i5;
        } else {
            r5 = i;
        }
        n00Var.a((int) this.d0);
        n00Var.D = Math.max(n00Var.f, n00Var.u - an.M(f2));
        h42 h42Var2 = this.L1;
        if (h42Var2 == null || n72Var == null || n72Var.d != 0.0f) {
            h42Var2 = this.K1;
        }
        float f8 = this.K1.k() ? 0.0f : f2;
        h42 h42Var3 = this.L1;
        if (h42Var3 != null) {
            f8 = kl4.z(h42Var3.k() ? 0.0f : f2, f8, n00Var.m ? n00Var.n : n00Var.r ? n00Var.s : f2, f8);
        }
        float M2 = an.M(6.0f) + N0() + n00Var.f;
        if (!rectF2.isEmpty()) {
            M2 = kl4.z(rectF2.bottom + an.M(5.33f), M2, n00Var.z, M2);
        }
        n00Var.E = M2;
        n00Var.F = (h42Var2.l() || n72Var == null || !n72Var.h || !n72Var.g) ? 0.0f : n72Var.d;
        n00Var.G = rectF.isEmpty() ? n00Var.e : rectF.top - an.M(9.0f);
        n00Var.H = n00Var.B * f8;
        h42 h42Var4 = this.K1;
        h42 h42Var5 = this.L1;
        n00Var.a(iArr[r5]);
        n00Var.a(iArr[z]);
        n00Var.a(n00Var.c);
        n00Var.a(n00Var.d);
        n00Var.a(n00Var.e);
        n00Var.a(n00Var.f);
        n00Var.a(n00Var.g);
        n00Var.a(n00Var.h);
        n00Var.a(n00Var.i);
        n00Var.a(n00Var.j);
        n00Var.a(fArr[r5]);
        n00Var.a(fArr[z]);
        n00Var.a(n00Var.l);
        n00Var.a(n00Var.m ? f2 : 0.0f);
        n00Var.a(n00Var.n);
        n00Var.a(n00Var.o);
        n00Var.a(n00Var.p);
        n00Var.a(n00Var.q);
        n00Var.a(n00Var.r ? f2 : 0.0f);
        n00Var.a(n00Var.s);
        n00Var.a(n00Var.t);
        n00Var.a(n00Var.u);
        n00Var.a(n00Var.v);
        n00Var.a(n00Var.w >>> 16);
        n00Var.a(n00Var.w & 65535);
        n00Var.a(n00Var.x ? f2 : 0.0f);
        n00Var.a(rectF2.left);
        n00Var.a(rectF2.top);
        n00Var.a(rectF2.right);
        n00Var.a(rectF2.bottom);
        n00Var.a(n00Var.z);
        n00Var.a(rectF.left);
        n00Var.a(rectF.top);
        n00Var.a(rectF.right);
        n00Var.a(rectF.bottom);
        n00Var.a(n00Var.B);
        n00Var.a(n00Var.C);
        n00Var.a(n00Var.D);
        n00Var.a(n00Var.E);
        n00Var.a(n00Var.F);
        n00Var.a(n00Var.G);
        n00Var.a(n00Var.H);
        boolean z4 = (h42Var4 == n00Var.M && h42Var5 == n00Var.N && n00Var.K == n00Var.L) ? r5 : z;
        if (!z4) {
            int i6 = r5;
            while (true) {
                if (i6 >= n00Var.K) {
                    break;
                }
                if (Float.compare(n00Var.I[i6], n00Var.J[i6]) != 0) {
                    z4 = z;
                    break;
                }
                i6++;
            }
        }
        float[] fArr2 = n00Var.J;
        n00Var.J = n00Var.I;
        n00Var.I = fArr2;
        n00Var.L = n00Var.K;
        n00Var.M = h42Var4;
        n00Var.N = h42Var5;
        if (z4) {
            n00Var.a++;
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
        pn1 pn1Var = this.R3;
        if (view != null) {
            view.removeOnLayoutChangeListener(pn1Var);
            this.S3 = null;
        }
        if (!z || (eVar = this.n1) == null || eVar.getFragmentView() == null) {
            return;
        }
        View fragmentView = eVar.getFragmentView();
        this.S3 = fragmentView;
        fragmentView.addOnLayoutChangeListener(pn1Var);
    }

    public final void T() {
        je1 je1Var = new je1(this, getContext(), this.d1, LaunchActivity.R(), this.a, (byte) 1);
        this.J4 = je1Var;
        je1Var.p(new kb5(this));
        c42 c42Var = this.d;
        c42Var.addView(this.J4, c42Var.indexOfChild(this.P1), tzg.e(-1, -1, 83));
        je1 je1Var2 = this.J4;
        je1Var2.getAdapter().c = false;
        je1Var2.getAdapter().d = false;
        je1Var2.getAdapter().e = false;
        e eVar = this.n1;
        if (eVar instanceof rx1) {
            je1Var2.getAdapter().q0 = false;
            rx1 rx1Var = (rx1) eVar;
            ue7 adapter = je1Var2.getAdapter();
            rx1Var.j();
            TLRPC.Chat chat = rx1Var.e;
            adapter.getClass();
            adapter.p0 = chat;
            je1Var2.getAdapter().V(rx1Var.y8);
            je1Var2.getAdapter().i0 = rx1Var.e != null;
        } else {
            je1Var2.getAdapter().q0 = true;
            je1Var2.getAdapter().V(null);
            je1Var2.getAdapter().i0 = false;
        }
        je1Var2.getAdapter().j0 = false;
        l1();
    }

    public final void T0(boolean z, boolean z2) {
        this.v0.a(z, z2);
        b14 j0 = j0();
        this.k1 = z;
        b14 j02 = j0();
        final byte b = 1;
        final boolean z3 = this.P1.getTag() != null;
        h42 h42Var = this.K1;
        final boolean z4 = this.k1 && (h42Var == this.s1 || h42Var == this.z1);
        m32 m32Var = this.a2;
        p32 p32Var = this.O1;
        if (z2) {
            m32Var.setVisibility(z3 ? 0 : 8);
            ViewPropertyAnimator duration = m32Var.animate().alpha((z4 && z3) ? 1.0f : 0.0f).setDuration(320L);
            d93 d93Var = d93.h;
            duration.setInterpolator(d93Var).setUpdateListener(new x22(this, (byte) 4)).withEndAction(new Runnable(this) { // from class: y22
                public final /* synthetic */ t42 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    t42 t42Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                t42Var.O1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                t42Var.a2.setVisibility(8);
                            }
                            t42Var.w1();
                            break;
                    }
                }
            }).start();
            p32Var.setVisibility(0);
            p32Var.animate().translationY((z4 || !z3) ? p32Var.getMeasuredHeight() : 0.0f).alpha((z4 || !z3) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(d93Var).setUpdateListener(new x22(this, r3)).withEndAction(new Runnable(this) { // from class: y22
                public final /* synthetic */ t42 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = r4;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    t42 t42Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                t42Var.O1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                t42Var.a2.setVisibility(8);
                            }
                            t42Var.w1();
                            break;
                    }
                }
            }).start();
        } else {
            m32Var.setVisibility((z4 && z3) ? 0 : 8);
            m32Var.setAlpha((z4 && z3) ? 1.0f : 0.0f);
            w1();
            p32Var.setAlpha((z4 || !z3) ? 0.0f : 1.0f);
            p32Var.setTranslationY((z4 || !z3) ? p32Var.getMeasuredHeight() : 0.0f);
            p32Var.setVisibility((z4 || !z3) ? (byte) 8 : (byte) 0);
        }
        if (j0 != j02) {
            j0.m(true);
            j02.setText(ao.cloneSpans(j0.getText()));
            j02.getEditText().setAllowTextEntitiesIntersection(j0.getEditText().getAllowTextEntitiesIntersection());
            if (j0.getEditText().isFocused()) {
                j02.getEditText().requestFocus();
                j02.getEditText().setSelection(j0.getEditText().getSelectionStart(), j0.getEditText().getSelectionEnd());
            }
        }
        an.h3(new pt0(this, b));
    }

    public final void U() {
        ArrayList arrayList = this.q3;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            n52 n52Var = (n52) arrayList.get(size);
            if ((n52Var != this.K1 || this.Q) && n52Var != this.L1) {
                arrayList.remove(size);
                n52Var.w();
                ViewParent parent = n52Var.getParent();
                c42 c42Var = this.d;
                if (parent == c42Var) {
                    c42Var.removeView(n52Var);
                }
            }
        }
    }

    public final void U0(int i, vh7 vh7Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (vh7Var != null && (chatAttachAlertPhotoLayout = this.s1) != null) {
            chatAttachAlertPhotoLayout.q0();
        }
        if (this.O2 == vh7Var && this.N2 == i) {
            return;
        }
        this.O2 = vh7Var;
        if (vh7Var != null && vh7Var.J2()) {
            i = this.O2.U3() ? 2 : this.O2.g3() ? 1 : 0;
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
        m72 m72Var = this.F1;
        if (m72Var != null) {
            m72Var.setSendTransitionProgress(f);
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
        df dfVar = this.H4;
        if (dfVar != null) {
            this.H4 = null;
            dfVar.dismiss();
        }
        oa2 oa2Var = this.v1;
        if (oa2Var != null) {
            df dfVar2 = oa2Var.A1;
            if (dfVar2 != null) {
                oa2Var.A1 = null;
                dfVar2.dismiss();
            }
            z61 z61Var = oa2Var.z1;
            if (z61Var != null && z61Var.isShowing()) {
                z61Var.W();
                z61Var.C0();
            }
        }
        oa2 oa2Var2 = this.w1;
        if (oa2Var2 != null) {
            df dfVar3 = oa2Var2.A1;
            if (dfVar3 != null) {
                oa2Var2.A1 = null;
                dfVar3.dismiss();
            }
            z61 z61Var2 = oa2Var2.z1;
            if (z61Var2 != null && z61Var2.isShowing()) {
                z61Var2.W();
                z61Var2.C0();
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0() && PhotoViewer.s0().e2 == this) {
            PhotoViewer.s0().B(false, true);
        }
        m02 m02Var = this.p1;
        if (m02Var != null) {
            this.p1 = null;
            m02Var.f(false);
        }
        d01 d01Var = this.q1;
        if (d01Var != null) {
            this.q1 = null;
            if (d01Var.isShowing()) {
                d01Var.dismiss();
            }
        }
        this.I4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.r0(false);
        }
        q32 q32Var = this.Q1;
        if (q32Var != null) {
            an.x1(q32Var.getEditText());
        }
        t32 t32Var = this.b2;
        if (t32Var != null) {
            an.x1(t32Var.getEditText());
        }
        c0();
        if (this.F4 != null) {
            this.F4 = null;
            P0();
        } else {
            o1 o1Var = this.R;
            if (o1Var != null) {
                an.r(o1Var);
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
        c42 c42Var;
        bp0 bp0Var = this.k4;
        if (bp0Var.f == z) {
            bg4 bg4Var = bp0Var.h;
            if (bg4Var != null && bg4Var.h) {
                return;
            }
            if (bp0Var.e == (z ? 1.0f : 0.0f)) {
                return;
            }
        }
        boolean z3 = z2 && (c42Var = this.d) != null && c42Var.isAttachedToWindow();
        this.l4 = !z3;
        try {
            bp0Var.a(z, z3);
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
            c42 c42Var = this.d;
            byte b = 0;
            animatorSet.playTogether(ObjectAnimator.ofFloat(c42Var, (Property<c42, Float>) View.TRANSLATION_Y, an.M(10.0f) + (c42Var != null ? c42Var.getMeasuredHeight() : 0)), ObjectAnimator.ofInt(this.f, sp.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(d93.g);
            this.y.addListener(new g00(this, b));
            e38.e().k(e38.l1, 512);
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

    public final void Y(h42 h42Var) {
        o92 o92Var = this.z1;
        if (h42Var == o92Var) {
            o92Var.i0 = false;
            ViewPropertyAnimator viewPropertyAnimator = o92Var.g0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                o92Var.g0 = null;
            }
            o92Var.R.setAlpha(0.0f);
            o92Var.b0 = null;
            n92 n92Var = o92Var.P;
            ArrayList arrayList = n92Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((m92) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    l92 l92Var = (l92) arrayList2.get(i2);
                    q8b q8bVar = l92Var.s;
                    if (q8bVar != null) {
                        q8bVar.b(l92Var.O.z);
                        l92Var.s = null;
                    }
                }
            }
            arrayList.clear();
            n92Var.c.clear();
            n92Var.h = new ArrayList();
            n92Var.d = new HashMap();
            n92Var.requestLayout();
            o92Var.g0();
        }
        h42Var.setVisibility(8);
        if (h42Var != this.s1) {
            ViewParent parent = h42Var.getParent();
            c42 c42Var = this.d;
            if (parent == c42Var) {
                c42Var.removeView(h42Var);
            }
        }
        h42Var.B();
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
            t42 t42Var = chatAttachAlertPhotoLayout.d;
            chatAttachAlertPhotoLayout.E1 = (t42Var.c2 == 0 || t42Var.J0) ? false : true;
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
            if ((eVar instanceof rx1) && !((rx1) eVar).B()) {
                z2 = true;
                if (this.D4 == z2) {
                    if (z2) {
                        kq7.w1(this.Q2).U1().b();
                    }
                    this.D4 = z2;
                    ImageView imageView = this.F0;
                    imageView.setVisibility(0);
                    ImageView imageView2 = this.H0;
                    imageView2.setVisibility(0);
                    ViewPropertyAnimator scaleY = imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f);
                    d93 d93Var = d93.h;
                    scaleY.setInterpolator(d93Var).setDuration(420L).withEndAction(new d32(this, z2, b2)).start();
                    imageView2.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(d93Var).setDuration(420L).withEndAction(new d32(this, z2, b)).start();
                    if (z2) {
                        ud udVar = this.G0;
                        Objects.requireNonNull(udVar);
                        imageView.postDelayed(new td(udVar, (byte) 1), 220L);
                        ud udVar2 = this.I0;
                        Objects.requireNonNull(udVar2);
                        imageView2.postDelayed(new td(udVar2, (byte) 1), 220L);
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

    @Override // yz0
    public final void a() {
        this.K1.J();
        if (this.k2 != null) {
            n0();
        }
        an.k2(qo6.M0(2131754917, "AccDescrAttachButton"));
        if (this.T2 || this.S2) {
            return;
        }
        J();
    }

    public final void a0(d dVar) {
        String M0 = qo6.M0(2131752045, null);
        vz0 vz0Var = this.y2;
        vz0Var.setText(M0);
        this.e2 = false;
        this.E2.setVisibility(8);
        this.c2 = (byte) 1;
        this.J0 = true;
        this.K0 = true;
        this.r1 = false;
        this.N0 = dVar;
        t7 t7Var = this.z2;
        if (t7Var != null) {
            vz0Var.setTranslationY(-an.M(8.0f));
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
        LongSparseArray longSparseArray = this.J1;
        byte b = 0;
        if (longSparseArray.get(j) != null && Objects.equals(str, ((n52) longSparseArray.get(j)).getStartCommand())) {
            n52 n52Var = (n52) longSparseArray.get(j);
            if (n52Var.V) {
                n52Var.V = false;
            }
            if (longSparseArray.get(j) == null) {
                ((n52) longSparseArray.get(j)).a0.setSwipeOffsetAnimationDisallowed(true);
                e1((h42) longSparseArray.get(j), -j, z2);
                if (z) {
                    n52 n52Var2 = (n52) longSparseArray.get(j);
                    TLRPC.User b2 = kq7.w1(n52Var2.T).b2(Long.valueOf(n52Var2.O));
                    ArrayList<TLRPC.TL_attachMenuBot> arrayList = q57.e0(n52Var2.T).b.bots;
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
                        if (tL_attachMenuBot.bot_id == n52Var2.O) {
                            break;
                        }
                    }
                    if (tL_attachMenuBot != null) {
                        an.i3(new v02(n52Var2, tL_attachMenuBot.show_in_side_menu ? tL_attachMenuBot.show_in_attach_menu ? qo6.a0("BotAttachMenuShortcatAddedAttachAndSide", null, 2131753093, b2.first_name) : qo6.a0("BotAttachMenuShortcatAddedSide", null, 2131753092, b2.first_name) : qo6.a0("BotAttachMenuShortcatAddedAttach", null, 2131753094, b2.first_name), (byte) 12), 200L);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        e eVar = this.n1;
        if (eVar instanceof rx1) {
            n52 n52Var3 = new n52(this, this.a, getContext());
            n52 n52Var4 = (n52) longSparseArray.get(j);
            if (n52Var4 != null) {
                ArrayList arrayList2 = this.q3;
                if (!arrayList2.contains(n52Var4)) {
                    arrayList2.add(n52Var4);
                }
            }
            longSparseArray.put(j, n52Var3);
            ((n52) longSparseArray.get(j)).setDelegate(new s32(this, n52Var3, str, j));
            rx1 rx1Var = (rx1) eVar;
            vh7 replyingMessageObject = rx1Var.e0.getReplyingMessageObject();
            n52 n52Var5 = (n52) longSparseArray.get(j);
            long a = rx1Var.a();
            int i2 = replyingMessageObject != null ? replyingMessageObject.k.id : 0;
            long t7 = rx1Var.t7();
            fz0 fz0Var = n52Var5.M;
            int i3 = this.Q2;
            n52Var5.T = i3;
            n52Var5.P = a;
            n52Var5.O = j;
            n52Var5.R = i2;
            n52Var5.S = t7;
            n52Var5.U = str;
            c8 c8Var = n52Var5.d0;
            if (c8Var != null) {
                q57.e0(i3);
                c8Var.setVisibility(0);
            }
            fz0Var.setBotUser(kq7.w1(i3).b2(Long.valueOf(j)));
            fz0Var.p(i3, j);
            kad kadVar = new kad();
            kadVar.peer = kq7.w1(i3).n1(a);
            kadVar.bot = kq7.w1(i3).s1(j);
            kadVar.silent = false;
            kadVar.platform = "android";
            if (a < 0) {
                j2 = 0;
                TLRPC.ChatFull P0 = kq7.w1(i3).P0(-a);
                if (P0 != null && (peer = P0.default_send_as) != null) {
                    kadVar.send_as = kq7.w1(i3).q1(peer);
                }
            } else {
                j2 = 0;
            }
            if (str != null) {
                kadVar.start_param = str;
            }
            if (i2 != 0) {
                wpa.B(i3);
                TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                tL_inputReplyToMessage.reply_to_msg_id = i2;
                kadVar.reply_to = tL_inputReplyToMessage;
                if (t7 != j2) {
                    tL_inputReplyToMessage.monoforum_peer_id = kq7.w1(i3).n1(t7);
                    kadVar.reply_to.flags |= 32;
                }
            } else if (t7 != j2) {
                TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                kadVar.reply_to = tL_inputReplyToMonoForum;
                tL_inputReplyToMonoForum.monoforum_peer_id = kq7.w1(i3).n1(t7);
            }
            JSONObject u = nz0.u(n52Var5.c, false);
            if (u != null) {
                l2c l2cVar = new l2c();
                kadVar.theme_params = l2cVar;
                l2cVar.data = u.toString();
            }
            ConnectionsManager.getInstance(i3).sendRequest(kadVar, new g52(n52Var5, i3, b));
            e38.f(i3).b(n52Var5, e38.B1);
        }
        if (longSparseArray.get(j) == null) {
        }
    }

    @Override // yz0
    public final boolean b() {
        return true;
    }

    public final void b0(o42 o42Var, boolean z) {
        boolean z2;
        boolean z3 = this.c2 != 0 || this.f2 || this.J0 || this.R0;
        byte b = 3;
        byte b2 = 2;
        if (z) {
            o42Var.c = qo6.M0(2131753911, null);
            o42Var.d = new pt0(this, b2);
            o42Var.e = (byte) 3;
        } else if (this.A2 || z3) {
            vz0 vz0Var = this.y2;
            o42Var.c = vz0Var != null ? vz0Var.getText() : null;
            if (this.Q0 && this.c2 != 2 && this.A2 && !z3) {
                o42Var.d = new pt0(this, b);
                o42Var.e = (byte) 2;
            }
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        boolean z4 = (z || chatAttachAlertPhotoLayout == null) ? false : true;
        o42Var.g = ((z4 || z) && this.A2 && this.c2 == 0 && !this.f2) || (z4 && !this.J0 && !this.f2 && (!(this.c2 == 0 && this.A2) && (this.S2 || this.T2)));
        if (z4 && this.A2 && this.r1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.z0()) {
                z2 = true;
                o42Var.h = z2;
                o42Var.i = (z4 || !this.K0 || this.z2 == null) ? false : true;
            }
        }
        z2 = false;
        o42Var.h = z2;
        o42Var.i = (z4 || !this.K0 || this.z2 == null) ? false : true;
    }

    public final void b1(e eVar) {
        if ((eVar instanceof rx1) && yg2.V(((rx1) eVar).e)) {
            new x51(this.B2, this.a).f(kq7.w1(this.Q2).r4.y1.f(), new v02(this, eVar, (byte) 6)).j();
        }
    }

    @Override // m00
    public final void c() {
        c0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            z8b z8bVar = this.U3;
            if (z8bVar != null) {
                z8bVar.d();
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
        h42 h42Var;
        if (this.H == 1) {
            n00 n00Var = this.i3;
            float f = n00Var.t;
            z8b z8bVar = this.U3;
            if (z8bVar != null) {
                this.U3 = null;
                z8bVar.d();
            }
            AnimatorSet animatorSet = this.V3;
            if (animatorSet != null) {
                this.V3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            z32 z32Var = this.T3;
            z32Var.getClass();
            z32Var.a(this, valueOf);
            this.H = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            dr1 dr1Var = this.W3;
            this.W3 = null;
            if (dr1Var != null) {
                dr1Var.run();
            }
            this.E2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.X3;
            if (valueAnimator != null) {
                this.X3 = null;
                valueAnimator.cancel();
            }
            if (f <= 0.0f || (h42Var = this.K1) == null) {
                n00Var.t = 0.0f;
                h42 h42Var2 = this.K1;
                if (h42Var2 != null) {
                    h42Var2.setTranslationY(0.0f);
                    return;
                }
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
            ofFloat.addUpdateListener(new em(this, h42Var, (byte) 7));
            ofFloat.addListener(new v5((Object) this, (Object) h42Var, (byte) 15));
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(d93.f);
            this.X3 = ofFloat;
            ofFloat.start();
        }
    }

    public final boolean c1(boolean z, boolean z2) {
        q32 q32Var;
        float f;
        int i;
        h42 h42Var;
        this.w0.a(z, true);
        n32 n32Var = this.P1;
        if (z == (n32Var.getTag() != null)) {
            return false;
        }
        AnimatorSet animatorSet = this.Y1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        n32Var.setTag(z ? 1 : null);
        q32 q32Var2 = this.Q1;
        if (q32Var2.getEditText().isFocused()) {
            j(q32Var2.getEditText());
        }
        q32Var2.m(true);
        this.b2.m(true);
        n72 n72Var = this.l2;
        n32 n32Var2 = this.E2;
        n32 n32Var3 = this.T1;
        if (z) {
            if (!this.R0) {
                n32Var.setVisibility(0);
            }
            n32Var3.setVisibility(0);
        } else if (this.e2 && !n72Var.f) {
            n32Var2.setVisibility(0);
        }
        h42 h42Var2 = this.K1;
        boolean z3 = (h42Var2 == this.s1 || h42Var2 == this.z1) && this.k1;
        m32 m32Var = this.a2;
        p32 p32Var = this.O1;
        v32 v32Var = this.U1;
        if (z2) {
            this.Y1 = new AnimatorSet();
            if (z3) {
                m32Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(n32Var, (Property<n32, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(p32Var, (Property<p32, Float>) property, (!z || z3) ? 0.0f : 1.0f));
            if (!z || z3) {
                q32Var = q32Var2;
            } else {
                p32Var.setVisibility(0);
                q32Var = q32Var2;
                arrayList.add(ObjectAnimator.ofFloat(p32Var, (Property<p32, Float>) View.TRANSLATION_Y, 0.0f));
            }
            arrayList.add(ObjectAnimator.ofFloat(m32Var, (Property<m32, Float>) property, (z && z3) ? 1.0f : 0.0f));
            Property property2 = View.SCALE_X;
            arrayList.add(ObjectAnimator.ofFloat(n32Var3, (Property<n32, Float>) property2, z ? 1.0f : 0.2f));
            Property property3 = View.SCALE_Y;
            arrayList.add(ObjectAnimator.ofFloat(n32Var3, (Property<n32, Float>) property3, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(n32Var3, (Property<n32, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(v32Var, (Property<v32, Float>) property2, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(v32Var, (Property<v32, Float>) property3, z ? 1.0f : 0.2f));
            if (n72Var.f) {
                arrayList.add(ObjectAnimator.ofFloat(n32Var, (Property<n32, Float>) View.TRANSLATION_Y, z ? 0.0f : an.M(48.0f)));
            } else if (this.e2) {
                arrayList.add(ObjectAnimator.ofFloat(n32Var2, (Property<n32, Float>) View.TRANSLATION_Y, z ? an.M(36.0f) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(n32Var2, (Property<n32, Float>) property, z ? 0.0f : 1.0f));
            }
            byte b = 3;
            if (z3) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new x22(this, b));
                arrayList.add(ofFloat);
            }
            this.Y1.playTogether(arrayList);
            this.Y1.setInterpolator(new DecelerateInterpolator());
            this.Y1.setDuration(180L);
            this.Y1.addListener(new y5(this, z, z3, b));
            this.Y1.start();
            i = 0;
        } else {
            q32Var = q32Var2;
            n32Var.setAlpha(z ? 1.0f : 0.0f);
            p32Var.setAlpha((z && z3) ? 1.0f : 0.0f);
            if (!z || z3) {
                f = 0.0f;
                i = 0;
            } else {
                i = 0;
                p32Var.setVisibility(0);
                f = 0.0f;
                p32Var.setTranslationY(0.0f);
            }
            n32Var3.setScaleX(z ? 1.0f : 0.2f);
            n32Var3.setScaleY(z ? 1.0f : 0.2f);
            n32Var3.setAlpha(z ? 1.0f : f);
            m32Var.setVisibility((z && z3) ? i : 8);
            m32Var.setAlpha((z && z3) ? 1.0f : f);
            v32Var.setScaleX(z ? 1.0f : 0.2f);
            v32Var.setScaleY(z ? 1.0f : 0.2f);
            if (n72Var.f) {
                n32Var.setTranslationY(z ? f : an.M(48.0f));
            } else if (this.e2 && ((h42Var = this.K1) == null || h42Var.X())) {
                n32Var2.setTranslationY(z ? an.M(84.0f) : f);
            }
            if (!z) {
                n32Var.setVisibility(4);
                n32Var3.setVisibility(4);
            }
            if (z3) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.K1.getSelectedItemsCount());
        }
        v32Var.g(i, z2);
        v32Var.i(f0() + this.K1.getSelectedItemsCount(), this.O2 != null ? 0L : kq7.w1(this.Q2).Q1(k0()), true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) q32Var.getLayoutParams();
        int max = Math.max(an.M(48.0f), v32Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            q32Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override // m00
    public void d() {
        n42 n42Var = this.g3;
        if (n42Var == null || this.E4) {
            this.F4 = null;
            P0();
        } else {
            o1 o1Var = new o1(this, (byte) 16);
            this.F4 = o1Var;
            n42Var.s(o1Var);
        }
    }

    public final void d0(EditTextBoldCursor editTextBoldCursor, boolean z, int i) {
        if (this.Q) {
            return;
        }
        if (!editTextBoldCursor.isFocusable() || !editTextBoldCursor.isShown()) {
            if (i > 0) {
                an.i3(new fv1((Object) this, (Object) editTextBoldCursor, z, i, (byte) 1), 50L);
                return;
            } else {
                this.D2 = false;
                return;
            }
        }
        u(true, false);
        editTextBoldCursor.requestFocus();
        if (z) {
            an.h3(new v02(this, editTextBoldCursor, (byte) 7));
        }
    }

    public final void d1(h42 h42Var) {
        long j = this.i2;
        jb2 jb2Var = this.X0;
        if (h42Var == jb2Var) {
            j = jb2Var.O;
        } else if (h42Var == this.s1) {
            j = 1;
        } else if (h42Var == this.u1) {
            j = 3;
        } else if (h42Var == this.y1) {
            j = 4;
        } else if (h42Var == this.t1) {
            j = 5;
        } else if (h42Var == this.x1) {
            j = 6;
        } else if (h42Var == this.v1) {
            j = 9;
        } else if (h42Var == this.A1) {
            j = 10;
        } else if (h42Var == this.B1) {
            j = 11;
        } else if (h42Var == this.w1) {
            j = 12;
        } else if (h42Var == this.C1) {
            j = 14;
        } else if (h42Var == this.D1) {
            j = 13;
        } else if (h42Var == this.E1) {
            j = 16;
        } else if (h42Var == this.F1) {
            j = 17;
        }
        e1(h42Var, j, true);
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != e38.V0 && i != e38.f5 && i != e38.H1) {
            if (i == e38.o5) {
                this.O0 = kq7.w1(mfe.w0).J0();
            }
        } else {
            m42 m42Var = this.H2;
            if (m42Var != null) {
                m42Var.f();
            }
        }
    }

    @Override // m00, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        t32 t32Var;
        q32 q32Var;
        if (this.K1.x() || this.Q) {
            return;
        }
        h42 h42Var = this.K1;
        m72 m72Var = this.F1;
        byte b = 0;
        boolean z = (h42Var != m72Var || m72Var == null || m72Var.c0 || m72Var.d1 == null) ? false : true;
        this.G1 = z;
        if (!z && (q32Var = this.Q1) != null) {
            j(q32Var.getEditText());
        }
        if (!this.G1 && (t32Var = this.b2) != null) {
            j(t32Var.getEditText());
        }
        e eVar = this.n1;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        boolean z2 = this.I4;
        byte b2 = 14;
        krd krdVar = this.a;
        if (z2 || eVar == null || this.K1.getSelectedItemsCount() <= 0 || this.J0) {
            int i = 0;
            while (true) {
                h42[] h42VarArr = this.I1;
                if (i >= h42VarArr.length) {
                    break;
                }
                h42 h42Var2 = h42VarArr[i];
                if (h42Var2 != null && this.K1 != h42Var2) {
                    h42Var2.x();
                }
                i++;
            }
            an.t3(this, gr2.p(ord.u0(ord.U6, krdVar), 0), true, new w22(this, b2));
            if (eVar != null) {
                an.q3(this, eVar.isLightStatusBar());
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
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, eVar.getParentActivity());
        String M0 = qo6.M0(2131751322, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131751323, null);
        alertDialog$Builder.j(qo6.M0(2131751329, null), new w22(this, b));
        byte b3 = 3;
        alertDialog$Builder.g(qo6.M0(2131752532, null), new w22(this, b3));
        dfVar.setOnCancelListener(new tu0(this, b3));
        dfVar.R = new n1(this, b2);
        this.H4 = dfVar;
        dfVar.show();
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, krdVar);
        }
    }

    @Override // ag4
    public final void e0(float f, int i) {
        if (i == 6 && f == 0.0f && !this.l4) {
            D(true);
        }
    }

    public final void e1(h42 h42Var, long j, boolean z) {
        b92 b92Var;
        b92 b92Var2;
        int i;
        t42 t42Var = this;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (t42Var.C2 == null && t42Var.L1 == null && t42Var.Y1 == null) {
            h42 h42Var2 = t42Var.K1;
            if (h42Var2 == h42Var) {
                h42Var2.V();
                return;
            }
            oa2 oa2Var = t42Var.w1;
            e eVar = t42Var.n1;
            if (h42Var == oa2Var && !mfe.h(t42Var.Q2).p()) {
                new w19(eVar, 39, false).show();
                return;
            }
            t42Var.z0.a(j == 1, z);
            t42Var.B0.c(Long.valueOf(j), z);
            t42Var.K2 = false;
            t42Var.I2 = false;
            t42Var.M2 = 0.0f;
            t42Var.L2.setVisibility(8);
            RadialProgressView radialProgressView = t42Var.J2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            n32 n32Var = t42Var.E2;
            n32Var.setAlpha(1.0f);
            n32Var.setTranslationY(t42Var.M2);
            int i2 = 0;
            while (true) {
                LongSparseArray longSparseArray = t42Var.J1;
                if (i2 >= longSparseArray.size()) {
                    break;
                }
                ((n52) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
                i2++;
            }
            t42Var.i2 = j;
            o32 o32Var = t42Var.F2;
            int childCount = o32Var.getChildCount();
            int i3 = 0;
            while (i3 < childCount) {
                View childAt = o32Var.getChildAt(i3);
                float f2 = f;
                if (childAt instanceof j42) {
                    ((j42) childAt).b(true);
                } else if (childAt instanceof i42) {
                    ((i42) childAt).a(true);
                }
                i3++;
                f = f2;
            }
            float f3 = f;
            t42Var.L1 = h42Var;
            n4b n4bVar = t42Var.k2;
            if (n4bVar != null) {
                n4bVar.x(false);
            }
            n72 n72Var = t42Var.l2;
            if (n72Var.d == f3) {
                t42Var.p1(t42Var.L1);
            }
            boolean z2 = t42Var.L1.r() != 0;
            if (n72Var.g != z2) {
                n72Var.g = z2;
                n72Var.a();
            }
            t42Var.R();
            t42Var.K1.C();
            h42 h42Var3 = t42Var.L1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var.s1;
            if (h42Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            t42Var.L1.T(t42Var.K1);
            t42Var.L1.setVisibility(0);
            t42Var.A(t42Var.L1);
            t42Var.I();
            if (h42Var.getParent() != null) {
                t42Var.d.removeView(t42Var.L1);
            }
            int indexOfChild = t42Var.d.indexOfChild(t42Var.K1);
            if (t42Var.L1.getParent() != t42Var.d) {
                O0(t42Var.L1);
                c42 c42Var = t42Var.d;
                h42 h42Var4 = t42Var.L1;
                if (h42Var4 != t42Var.x1) {
                    indexOfChild++;
                }
                c42Var.addView(h42Var4, indexOfChild, tzg.c(-1.0f, -1));
            }
            pt0 pt0Var = new pt0(t42Var, (byte) 7);
            h42 h42Var5 = t42Var.K1;
            boolean z3 = h42Var5 instanceof o92;
            z32 z32Var = t42Var.m1;
            if (z3 || (t42Var.L1 instanceof o92)) {
                int max = Math.max(t42Var.L1.getWidth(), t42Var.K1.getWidth());
                h42 h42Var6 = t42Var.L1;
                if (h42Var6 instanceof o92) {
                    h42Var6.setTranslationX(max);
                    h42 h42Var7 = t42Var.K1;
                    if ((h42Var7 instanceof ChatAttachAlertPhotoLayout) && (b92Var2 = ((ChatAttachAlertPhotoLayout) h42Var7).h0) != null) {
                        b92Var2.setVisibility(4);
                    }
                } else {
                    t42Var.K1.setTranslationX(-max);
                    h42 h42Var8 = t42Var.L1;
                    if (h42Var8 == chatAttachAlertPhotoLayout && (b92Var = ((ChatAttachAlertPhotoLayout) h42Var8).h0) != null) {
                        b92Var.setVisibility(0);
                    }
                }
                t42Var.L1.setAlpha(1.0f);
                t42Var.K1.setAlpha(1.0f);
                h42 h42Var9 = t42Var.K1;
                if (z) {
                    z32Var.getClass();
                    z32Var.a(h42Var9, valueOf);
                    t42Var.d.getViewTreeObserver().addOnPreDrawListener(new qi1(t42Var, h42Var, pt0Var, (byte) 1));
                } else {
                    h42Var9.D(1.0f);
                    t42Var.L1.D(1.0f);
                    t42Var.K1.u();
                    t42Var.L1.u();
                    t42Var.d.invalidate();
                    h42 h42Var10 = t42Var.K1;
                    Float valueOf2 = Float.valueOf(1.0f);
                    z32Var.getClass();
                    z32Var.a(h42Var10, valueOf2);
                    pt0Var.run();
                }
            } else if (z) {
                AnimatorSet animatorSet = t42Var.s2;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    t42Var.s2 = null;
                }
                t42Var.V0 = false;
                if (n72Var.f) {
                    n72Var.f = false;
                    t42Var.x0.a(false, true);
                    if (t42Var.e2 && t42Var.P1.getTag() == null) {
                        n32Var.setVisibility(0);
                    }
                    if (eVar != null) {
                        an.q3(t42Var, eVar.isLightStatusBar());
                    }
                }
                t42Var.S();
                n00 n00Var = t42Var.i3;
                n00Var.p = Math.max(n00Var.k[0], f3);
                n00Var.q = n00Var.u;
                n00Var.n = f3;
                n00Var.o = f3;
                n00Var.m = true;
                t42Var.L1.setAlpha(f3);
                h42 h42Var11 = t42Var.K1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat(t42Var.K1, z32Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(n72Var, n72.i, n72Var.d, 0.0f));
                animatorSet2.setDuration(180L);
                animatorSet2.setInterpolator(d93.f);
                t42Var = this;
                animatorSet2.addListener(new y32(t42Var, n00Var, pt0Var, h42Var11, (byte) 0));
                t42Var.C2 = animatorSet2;
                h42 h42Var12 = t42Var.K1;
                z32Var.getClass();
                z32Var.a(h42Var12, valueOf);
                animatorSet2.start();
            } else {
                h42Var5.setAlpha(f3);
                pt0Var.run();
                t42Var.u1();
                t42Var.d.invalidate();
            }
            a aVar = t42Var.j2;
            if (aVar != null) {
                boolean z4 = h42Var instanceof n52;
                n52 n52Var = z4 ? (n52) h42Var : null;
                if (n52Var == null || !n52Var.l0) {
                    i = 0;
                    if (t42Var.o3) {
                        t42Var.o3 = false;
                        t42Var.e1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        t42Var.v1();
                        t42Var.B0();
                    }
                } else {
                    int customActionBarColorKey = n52Var.getCustomActionBarColorKey();
                    krd krdVar = t42Var.a;
                    int u0 = customActionBarColorKey >= 0 ? ord.u0(customActionBarColorKey, krdVar) : n52Var.getCustomActionBarBackground();
                    boolean z5 = n52Var.o0;
                    t42Var.e1 = z5;
                    t42Var.p3 = u0;
                    t42Var.o3 = true;
                    iy0 iy0Var = new iy0();
                    iy0Var.c(iy0Var.a, z5 ? u0 : 0, krdVar);
                    iy0Var.c(iy0Var.b, z5 ? u0 : 0, krdVar);
                    aVar.updateColors();
                    iy0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (n4bVar != null) {
                        int a = iy0Var.a(ord.A6);
                        n4bVar.setTitleColor(a);
                        i = 0;
                        n4bVar.d0(a, false);
                        n4bVar.c0(iy0Var.a(ord.o8), false);
                        n4bVar.i0();
                    } else {
                        i = 0;
                    }
                    t42Var.L(u0);
                }
                aVar.setForcedMenuWidth((j == 1 || j == 6 || j == 17 || z4) ? an.M(46.0f) : j == 4 ? an.M(84.0f) : i);
            }
        }
    }

    public final int f0() {
        zh7 zh7Var;
        xh7 xh7Var;
        e eVar = this.n1;
        if (!(eVar instanceof rx1) || (zh7Var = ((rx1) eVar).C5) == null || (xh7Var = zh7Var.b) == null) {
            return 0;
        }
        return xh7Var.g.size();
    }

    public final void f1(boolean z, Boolean bool) {
        t42 t42Var;
        if (this.v1 == null) {
            t42Var = this;
            oa2 oa2Var = new oa2(t42Var, getContext(), false, this.a, bool);
            t42Var.v1 = oa2Var;
            t42Var.I1[1] = oa2Var;
            oa2Var.setDelegate(new w22(t42Var, (byte) 18));
        } else {
            t42Var = this;
        }
        t42Var.e1(t42Var.v1, 9L, z);
    }

    @Override // m00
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
        n32 n32Var;
        n32 n32Var2;
        n32 n32Var3;
        ip ipVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.s3;
        if (viewArr != null || (n32Var = this.P1) == null || (n32Var2 = this.T1) == null || (n32Var3 = this.E2) == null || (ipVar = this.L2) == null || (radialProgressView = this.J2) == null) {
            return viewArr;
        }
        View[] viewArr2 = {n32Var, n32Var2, n32Var3, ipVar, radialProgressView};
        this.s3 = viewArr2;
        return viewArr2;
    }

    public final void g1(int i) {
        p42 p42Var = this.r3;
        int i2 = p42Var.c - i;
        if (i2 > 0) {
            h42 h42Var = this.K1;
            RecyclerView keyboardList = h42Var != null ? h42Var.getKeyboardList() : null;
            if (keyboardList != null && keyboardList.isShown() && keyboardList.getLayoutManager() != null) {
                i2 = Math.min(i2, Math.max(0, keyboardList.canScrollVertically(1) ? (keyboardList.computeVerticalScrollRange() - keyboardList.computeVerticalScrollOffset()) - keyboardList.computeVerticalScrollExtent() : 0));
            }
            if (i2 > 0) {
                p42Var.c -= i2;
                this.d.requestLayout();
            }
        }
    }

    @Override // m00
    public final ArrayList h() {
        ArrayList<ssd> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            h42[] h42VarArr = this.I1;
            if (i >= h42VarArr.length) {
                arrayList.add(new ssd(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.c5));
                return arrayList;
            }
            h42 h42Var = h42VarArr[i];
            if (h42Var != null && (themeDescriptions = h42Var.getThemeDescriptions()) != null) {
                arrayList.addAll(themeDescriptions);
            }
            i++;
        }
    }

    public final TLRPC.Chat h0() {
        e eVar = this.n1;
        return eVar instanceof rx1 ? ((rx1) eVar).e : kq7.w1(this.Q2).O0(Long.valueOf(-this.d1));
    }

    public final void h1(boolean z) {
        this.y3 = false;
        h42 h42Var = this.x3;
        if (h42Var != null) {
            this.x3 = null;
            h42Var.G();
        }
        h42 h42Var2 = this.K1;
        if (h42Var2 == null) {
            return;
        }
        this.x3 = h42Var2;
        p42 p42Var = this.r3;
        int i = p42Var.a;
        int i2 = this.e0;
        if (i2 < 0) {
            i2 = this.W.g;
        }
        this.z3 = Math.max(i, Math.max(0, i2 - this.W.e));
        this.A3 = p42Var.a;
        this.B3 = z;
        if ((this.K1 instanceof n52) && !this.K2) {
            this.E2.setVisibility(z ? 8 : 0);
        }
        this.x3.H(z);
    }

    public final float i0() {
        return r3.getMeasuredHeight() - ((1.0f - this.P1.getAlpha()) * (r3.getMeasuredHeight() - an.M(84.0f)));
    }

    public final void i1() {
        h42 h42Var;
        int i;
        if (this.Q1 == null || this.b2 == null || (h42Var = this.K1) == null) {
            return;
        }
        if (h42Var.getOwnEmojiPanelView() != null) {
            i = this.K1.q() ? this.K1.getOwnEmojiPadding() : 0;
        } else {
            b14 j0 = j0();
            int emojiPadding = j0.e ? j0.getEmojiPadding() : 0;
            if (j0.Q) {
                this.t3 = true;
            }
            i = emojiPadding;
        }
        d00 d00Var = this.K;
        if (i <= 0) {
            if (d00Var.w == 0 || this.u3) {
                return;
            }
            this.u3 = true;
            d00Var.i(this.t3 && !this.J);
            return;
        }
        this.t3 = false;
        if (d00Var.w != i || d00Var.s == 1 || this.u3) {
            this.u3 = false;
            d00Var.g(i);
            t0(r0());
        }
    }

    public final b14 j0() {
        h42 h42Var;
        return (this.k1 && ((h42Var = this.K1) == this.s1 || h42Var == this.z1)) ? this.b2 : this.Q1;
    }

    public final long k0() {
        e eVar = this.n1;
        return eVar instanceof rx1 ? ((rx1) eVar).a() : this.d1;
    }

    public final void k1(boolean z, boolean z2) {
        h42 h42Var;
        this.x0.a(z, z2);
        n72 n72Var = this.l2;
        if (z != n72Var.f) {
            n72Var.f = z;
            AnimatorSet animatorSet = this.s2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.s2 = null;
            }
            n32 n32Var = this.E2;
            if (!z && this.e2 && this.P1.getTag() == null) {
                n32Var.setVisibility(0);
            }
            e eVar = this.n1;
            if (eVar != null) {
                if (z) {
                    an.q3(this, gr2.h(ord.u0(this.k3 ? ord.ch : ord.b5, this.a)) > 0.699999988079071d);
                } else {
                    an.q3(this, eVar.isLightStatusBar());
                }
            }
            if (!z2) {
                if (z && this.e2 && ((h42Var = this.K1) == null || h42Var.X())) {
                    n32Var.setVisibility(4);
                }
                n72Var.b(z ? 1.0f : 0.0f);
                return;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.s2 = animatorSet2;
            animatorSet2.setDuration((long) (Math.abs((z ? 1.0f : 0.0f) - n72Var.d) * 180.0f));
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(n72Var, n72.i, z ? 1.0f : 0.0f));
            this.s2.playTogether(arrayList);
            this.s2.addListener(new a8((byte) 14, (Object) this, z));
            this.s2.setInterpolator(d93.g);
            this.s2.setDuration(220L);
            this.s2.start();
        }
    }

    public final int l0() {
        m32 m32Var;
        int N0 = N0() + an.M(7.0f);
        return (!this.k1 || (m32Var = this.a2) == null || m32Var.getVisibility() != 0 || m32Var.getAlpha() <= 0.0f) ? N0 : an.Y1(m32Var.getAlpha(), N0, m32Var.getMeasuredHeight() + an.M(11.0f) + an.M(1.0f) + m0());
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.S1;
        q32 q32Var = this.Q1;
        q32Var.getLocationOnScreen(iArr);
        if (this.J4 != null) {
            h42 h42Var = this.K1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if ((h42Var == chatAttachAlertPhotoLayout || h42Var == this.z1) && this.k1) {
                m32 m32Var = this.a2;
                alpha = (m32Var.getAlpha() * m32Var.getMeasuredHeight()) + (m32Var.getY() - this.J4.getTop());
            } else {
                alpha = (-q32Var.getHeight()) - this.r3.a;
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
        return (an.M(6.0f) + (an.M(23.0f) + ((N0() / 2) - an.M(1.0f)))) - an.M(11.0f);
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
            v32 v32Var = this.U1;
            if (selectedItemsCount == 0) {
                v32Var.g(0, i != 0);
                c1(false, i != 0);
            } else {
                if (c1(true, i != 0) || i == 0) {
                    v32Var.g(selectedItemsCount, i != 0);
                    v32Var.a();
                } else {
                    v32Var.g(selectedItemsCount, true);
                    v32Var.a();
                }
            }
            this.K1.N(selectedItemsCount);
            N(i != 0);
            if (this.K1 == this.s1 && ((this.n1 instanceof rx1) || this.c2 != 0 || this.f2)) {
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
            vh7 vh7Var = this.O2;
            long Q1 = (vh7Var == null || vh7Var.D5()) ? kq7.w1(this.Q2).Q1(k0()) : 0L;
            h42 h42Var = this.K1;
            v32Var.i(f0() + (h42Var != null ? h42Var.getSelectedItemsCount() : 0), Q1, true);
            q32 q32Var = this.Q1;
            if (q32Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) q32Var.getLayoutParams();
                int max = Math.max(an.M(48.0f), v32Var.l());
                if (marginLayoutParams.rightMargin != max) {
                    marginLayoutParams.rightMargin = max;
                    q32Var.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public final w4b n0() {
        if (this.d == null) {
            return null;
        }
        if (this.n2 == null) {
            w4b w4bVar = new w4b(getContext());
            this.n2 = w4bVar;
            this.d.addView(w4bVar, tzg.c(-1.0f, -1));
        }
        return this.n2;
    }

    public final void n1(float f) {
        int i = 0;
        while (i < 2) {
            b14 b14Var = i == 0 ? this.Q1 : this.b2;
            j94 emojiView = b14Var != null ? b14Var.getEmojiView() : null;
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

    public final int o0(h42 h42Var) {
        int q0 = (q0() + h42Var.getButtonsHideOffset()) - an.M(13.0f);
        return h42Var == this.s1 ? Math.min(q0, l0()) : q0;
    }

    public final void o1() {
        ka5 ka5Var = this.g1;
        if (ka5Var != null) {
            ka5Var.updateColors();
            ka5Var.invalidateSelf();
        }
        ka5 ka5Var2 = this.f1;
        if (ka5Var2 != null) {
            ka5Var2.updateColors();
            ka5Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j1;
            if (i >= arrayList.size()) {
                return;
            }
            ((ka5) arrayList.get(i)).updateColors();
            ((ka5) arrayList.get(i)).invalidateSelf();
            i++;
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        n4b n4bVar;
        if (this.W0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
                return;
            }
            return;
        }
        if (this.m2 && (n4bVar = this.k2) != null && n4bVar.S()) {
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

    @Override // m00, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.n1;
        if (eVar != null) {
            an.q3(this, eVar.isLightStatusBar());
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
        boolean z = this.k3;
        krd krdVar = this.a;
        if (z) {
            return ord.u0(ord.ch, krdVar);
        }
        boolean a = krdVar != null ? krdVar.a() : ord.I.o();
        Iterator it = this.B0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            yj6 yj6Var = (yj6) it.next();
            long longValue = ((Long) yj6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += yj6Var.c();
            }
        }
        return gr2.f(x0h.a(f, 0.0f, 1.0f), ord.u0(ord.b5, krdVar), ord.u0(a ? ord.U6 : ord.c5, krdVar));
    }

    public final void p1(h42 h42Var) {
        n4b n4bVar;
        boolean z = h42Var == null || h42Var.a0();
        n72 n72Var = this.l2;
        if (n72Var != null && n72Var.h != z) {
            n72Var.h = z;
            n72Var.a();
        }
        if (this.m2 != z) {
            this.m2 = z;
            if (!z && (n4bVar = this.k2) != null) {
                n4bVar.x(false);
            }
            this.j2.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b4  */
    @Override // m00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        float c;
        c42 c42Var;
        float a;
        int i;
        int i2;
        if (this.d == null || g0() == null || this.K1 == null) {
            return;
        }
        d00 d00Var = this.K;
        bg4 bg4Var = d00Var.a;
        cie cieVar = d00Var.d;
        float f = (bg4Var.h && d00Var.s != 1 && this.W.g == 0) ? cieVar.d.a : d00Var.w;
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
            c = cieVar.d.a;
        } else {
            if (d00Var.H != null && d00Var.K > 0) {
                float f3 = this.W.g;
                float f4 = d00Var.J;
                if (f3 < f4) {
                    c = Math.max(f4, Math.min(d00Var.w, cieVar.d.a));
                }
            }
            c = d00Var.c();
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
        p42 p42Var = this.r3;
        boolean z2 = p42Var.e == 0 && max3 > 0;
        p42Var.e = max3;
        h42 h42Var = this.K1;
        RecyclerView keyboardList = (max3 <= 0 || !H(h42Var)) ? null : h42Var.getKeyboardList();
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
        if (z2 && this.H3 == null && !this.V0 && this.L1 == null && this.C2 == null && H(h42Var)) {
            int currentItemTop = h42Var.getCurrentItemTop();
            int o0 = o0(h42Var);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                RecyclerView keyboardList2 = h42Var.getKeyboardList();
                keyboardList2.I0();
                this.H3 = keyboardList2;
                this.I3 = currentItemTop;
                this.J3 = o0;
                this.K3 = Math.max(1, max3 - max2);
                this.L3 = max2;
                this.G3 = false;
                t1();
                if (!k() && !d00Var.a.h && Math.abs(this.d0 - r0()) < 1.0f) {
                    int i4 = this.J3;
                    if (currentItemTop <= i4) {
                        this.H3 = null;
                    } else {
                        this.G3 = true;
                        keyboardList2.D0(currentItemTop - i4, e38.Y3, d93.h);
                    }
                    if (this.x3 != null) {
                        if (!this.B3 || (i = this.z3) <= (i2 = this.A3)) {
                            int i5 = this.z3;
                            a = i5 > 0 ? x0h.a(max2 / i5, 0.0f, 1.0f) : x0() ? 1.0f : 0.0f;
                        } else {
                            a = x0h.a((max2 - i2) / (i - i2), 0.0f, 1.0f);
                        }
                        h42 h42Var2 = this.x3;
                        int i6 = this.e0;
                        if (i6 < 0) {
                            i6 = this.W.g;
                        }
                        h42Var2.F(a, Math.max(0, i6 - this.W.e) - p42Var.a);
                    }
                    int r0 = r0();
                    t0(r0);
                    if (this.y3 && (c42Var = this.d) != null && !c42Var.isLayoutRequested()) {
                        this.d.requestLayout();
                    }
                    if (!k() || Math.abs(c - r0) >= 1.0f) {
                    }
                    t0(r0);
                    if (d00Var.w == 0) {
                        boolean z3 = this.u3;
                        b14 b14Var = this.b2;
                        b14 b14Var2 = this.Q1;
                        if (z3) {
                            if (b14Var2 != null) {
                                b14Var2.e();
                            }
                            if (b14Var != null) {
                                b14Var.e();
                            }
                        }
                        int i7 = 0;
                        while (i7 < 2) {
                            b14 b14Var3 = i7 == 0 ? b14Var2 : b14Var;
                            if (b14Var3 != null && b14Var3.getEmojiView() != null && b14Var3.getEmojiView().getVisibility() != 8 && !b14Var3.e && !b14Var3.Q) {
                                b14Var3.k();
                                b14Var3.getEmojiView().setTranslationY(0.0f);
                            }
                            i7++;
                        }
                    }
                    g1(r0);
                    if (this.J) {
                        int i8 = p42Var.d;
                        int i9 = this.W.g;
                        if (i8 != i9) {
                            p42Var.d = i9;
                            this.d.requestLayout();
                            if ((this.K1 instanceof n52) && !this.K2) {
                                int i10 = 0;
                                while (true) {
                                    LongSparseArray longSparseArray = this.J1;
                                    if (i10 >= longSparseArray.size()) {
                                        break;
                                    }
                                    ((n52) longSparseArray.valueAt(i10)).setMeasureOffsetY(an.M(84.0f));
                                    i10++;
                                }
                            }
                            h42 h42Var3 = this.K1;
                            if (h42Var3 != null) {
                                View findFocus = h42Var3.findFocus();
                                if (findFocus instanceof EditText) {
                                    findFocus.requestRectangleOnScreen(new Rect(0, 0, findFocus.getWidth(), findFocus.getHeight()), false);
                                }
                            }
                        }
                    }
                    h42 h42Var4 = this.x3;
                    if (h42Var4 != null) {
                        this.x3 = null;
                        h42Var4.G();
                        this.d.requestLayout();
                        return;
                    }
                    return;
                }
            }
        }
        RecyclerView recyclerView2 = this.H3;
        if (recyclerView2 != null && !this.G3) {
            if (h42Var != null && h42Var.getKeyboardList() == recyclerView2 && this.L1 == null && recyclerView2.K) {
                int currentItemTop2 = h42Var.getCurrentItemTop();
                if (currentItemTop2 != Integer.MAX_VALUE) {
                    if (max3 == 0) {
                        int i11 = this.J3;
                        if (currentItemTop2 <= i11) {
                            this.H3 = null;
                        } else {
                            this.G3 = true;
                            recyclerView2.D0(currentItemTop2 - i11, e38.Y3, d93.h);
                        }
                    } else {
                        float a2 = x0h.a((max2 - this.L3) / this.K3, 0.0f, 1.0f);
                        int round = Math.round(an.Y1(a2, this.I3, this.J3));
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
        m32 m32Var = this.a2;
        return r0 + (m32Var != null ? (int) (m32Var.getAlpha() * m32Var.getMeasuredHeight()) : 0);
    }

    public final void q1(h42 h42Var, int i) {
        int currentItemTop;
        h42 h42Var2;
        if (h42Var == null || (currentItemTop = h42Var.getCurrentItemTop()) == Integer.MAX_VALUE) {
            return;
        }
        boolean z = false;
        if (h42Var == this.K1) {
            this.b4 = currentItemTop;
            RecyclerView recyclerView = this.H3;
            if (recyclerView != null && (currentItemTop <= this.J3 || (this.G3 && recyclerView.getScrollState() == 0))) {
                this.H3 = null;
                this.G3 = false;
            }
            t1();
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) h42Var.getLayoutParams();
        int h = xr1.h(11.0f, layoutParams == null ? 0 : layoutParams.topMargin, currentItemTop);
        h42 h42Var3 = this.K1;
        char c = h42Var3 == h42Var ? (char) 0 : (char) 1;
        if ((h42Var3 instanceof o92) || (this.L1 instanceof o92)) {
            Object obj = this.C2;
            if ((obj instanceof z8b) && ((z8b) obj).f) {
                z = true;
            }
        }
        int[] iArr = this.i3.b;
        if (iArr[c] != h || z) {
            iArr[c] = h;
            this.d.invalidate();
        }
        if (i == 0 || h42Var != (h42Var2 = this.K1)) {
            return;
        }
        RecyclerView keyboardList = h42Var2 != null ? h42Var2.getKeyboardList() : null;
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
        bv7 bv7Var;
        if (this.s1 == null || (bv7Var = this.u2) == null) {
            return;
        }
        boolean z2 = !ChatAttachAlertPhotoLayout.j0();
        bv7Var.e = z2;
        if (!z) {
            bv7Var.f.a(z2);
        }
        bv7Var.invalidateSelf();
        D(true);
    }

    public final float s0(n00 n00Var) {
        float N0 = N0() - ((r0 - an.M(46.0f)) / 2.0f);
        return Math.max(N0, (n00Var.u - this.a2.getTop()) + an.V1(an.Y1(this.j4, an.M(13.0f), m0()) + an.M(9.0f), N0 - an.M(1.0f), this.j4));
    }

    public final void s1(boolean z) {
        h42 h42Var = this.s1;
        if (!z) {
            d1(h42Var);
            return;
        }
        if (this.Q0) {
            if (this.z1 == null) {
                Context context = getContext();
                krd krdVar = this.C0;
                if (krdVar == null) {
                    krdVar = this.a;
                }
                o92 o92Var = new o92(this, krdVar, context);
                o92Var.S = 0.0f;
                o92Var.T = 0.0f;
                o92Var.U = 0.0f;
                o92Var.V = 0.0f;
                o92Var.W = 0.0f;
                o92Var.a0 = 0.0f;
                o92Var.b0 = null;
                o92Var.c0 = false;
                o92Var.e0 = 0.0f;
                o92Var.i0 = false;
                o92Var.k0 = TLObject.FLAG_31;
                o92Var.l0 = false;
                t42 t42Var = o92Var.d;
                o92Var.m0 = !t42Var.o();
                o92Var.M = krdVar;
                o92Var.n = true;
                o92Var.setWillNotDraw(false);
                TextView textView = new TextView(context);
                o92Var.R = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = ord.d5;
                krd krdVar2 = o92Var.c;
                qsd.X(textView, i, krdVar2);
                textView.setText(qo6.M0(2131753911, null));
                textView.setTypeface(an.o());
                textView.setCompoundDrawablePadding(an.M(4.0f));
                textView.setPadding(0, 0, an.M(10.0f), 0);
                textView.setAlpha(0.0f);
                cw cwVar = new cw(o92Var, context, krdVar2, (byte) 10);
                o92Var.N = cwVar;
                cwVar.setAdapter(new jt(o92Var, (byte) 3));
                xh6 xh6Var = new xh6(1, false);
                o92Var.O = xh6Var;
                cwVar.setLayoutManager(xh6Var);
                cwVar.setClipChildren(false);
                cwVar.setClipToPadding(false);
                cwVar.setOverScrollMode(2);
                cwVar.setVerticalScrollBarEnabled(false);
                n92 n92Var = new n92(o92Var, context);
                o92Var.P = n92Var;
                n92Var.setClipToPadding(true);
                n92Var.setClipChildren(true);
                o92Var.addView(cwVar, tzg.c(-1.0f, -1));
                o92Var.setBlur3Capture(cwVar);
                o92Var.h0 = t42Var.s1;
                n92Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o92Var.h0;
                n92Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                n92Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                n92Var.c();
                UndoView undoView = new UndoView(context, null, false, t42Var.C0);
                o92Var.Q = undoView;
                undoView.setEnterOffsetMargin(an.M(32.0f));
                o92Var.addView(undoView, tzg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                o92Var.f0 = context.getResources().getDrawable(R.drawable.play_mini_video);
                this.z1 = o92Var;
                o92Var.bringToFront();
            }
            h42 h42Var2 = this.K1;
            o92 o92Var2 = this.z1;
            if (h42Var2 != o92Var2) {
                h42Var = o92Var2;
            }
            d1(h42Var);
        }
    }

    @Override // m00, android.app.Dialog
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
        p42 p42Var = this.r3;
        if (i > p42Var.c) {
            p42Var.c = i;
            c42 c42Var = this.d;
            if (c42Var != null) {
                c42Var.requestLayout();
            }
        }
    }

    public final void t1() {
        boolean z;
        h42 h42Var = this.K1;
        if (h42Var == null || this.l2 == null || this.b4 == Integer.MAX_VALUE || this.i3.m) {
            return;
        }
        h42 h42Var2 = this.L1;
        if (h42Var2 == null || !((h42Var instanceof o92) || (h42Var2 instanceof o92))) {
            this.c4 = q0();
            if (this.H3 == null) {
                if (de9.f(13.0f, q0(), this.b4) > this.K1.getButtonsHideOffset()) {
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
        b14 j0;
        this.O3 = true;
        I();
        c42 c42Var = this.d;
        View findFocus = c42Var != null ? c42Var.findFocus() : null;
        if (findFocus != null && this.J) {
            j(findFocus);
        }
        h42 h42Var = this.K1;
        if ((h42Var == null || !h42Var.m()) && (j0 = j0()) != null && j0.e) {
            j0.m(true);
        }
    }

    public final void u1() {
        m32 m32Var = this.a2;
        if (m32Var == null) {
            return;
        }
        m32Var.setTranslationY(s0(this.i3));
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
        t42 t42Var;
        w94 w94Var;
        b92 b92Var;
        l25 l25Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        h42 h42Var;
        h42 h42Var2;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2;
        boolean isShowing = isShowing();
        n72 n72Var = this.l2;
        n32 n32Var = this.E2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = this.s1;
        if (!isShowing) {
            Object obj = this.C2;
            if (obj != null) {
                this.C2 = null;
                if (obj instanceof Animator) {
                    ((Animator) obj).cancel();
                } else if (obj instanceof z8b) {
                    ((z8b) obj).d();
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
                z8b z8bVar = this.U3;
                if (z8bVar != null) {
                    this.U3 = null;
                    z8bVar.d();
                }
                AnimatorSet animatorSet2 = this.V3;
                if (animatorSet2 != null) {
                    this.V3 = null;
                    animatorSet2.cancel();
                }
                h42 h42Var3 = this.L1;
                if (h42Var3 != null) {
                    this.L1 = null;
                    h42 h42Var4 = this.K1;
                    if (h42Var3 == chatAttachAlertPhotoLayout3) {
                        if (h42Var4 != null && h42Var4 != chatAttachAlertPhotoLayout3) {
                            Y(h42Var4);
                        }
                        this.K1 = chatAttachAlertPhotoLayout3;
                        this.v4 = true;
                    } else if (h42Var3 != h42Var4) {
                        Y(h42Var3);
                        if (this.K1 == chatAttachAlertPhotoLayout3) {
                            this.v4 = true;
                        }
                    }
                }
                h42 h42Var5 = this.K1;
                o92 o92Var = this.z1;
                if (h42Var5 == o92Var && o92Var != null) {
                    Y(o92Var);
                    this.K1 = chatAttachAlertPhotoLayout3;
                    this.v4 = true;
                }
                this.l1 = 0.0f;
                h42[] h42VarArr = {chatAttachAlertPhotoLayout3, this.z1};
                for (int i = 0; i < 2; i++) {
                    h42 h42Var6 = h42VarArr[i];
                    if (h42Var6 != null) {
                        h42Var6.setTranslationX(0.0f);
                        h42Var6.setTranslationY(0.0f);
                        h42Var6.setAlpha(1.0f);
                    }
                }
                R();
                n4b n4bVar = this.k2;
                if (n4bVar != null) {
                    n4bVar.x(false);
                }
                if (n72Var != null) {
                    n72Var.f = false;
                    n72Var.b(0.0f);
                    if (n72Var.e != 0.0f) {
                        n72Var.e = 0.0f;
                        n72Var.a();
                    }
                }
                this.x0.a(false, false);
                this.j4 = 0.0f;
                h42 h42Var7 = this.m4;
                this.m4 = null;
                if (h42Var7 != null) {
                    h42Var7.A(false);
                }
                this.n4 = null;
                this.o4 = null;
                this.p4 = (byte) 0;
                this.q4 = 0;
                if (this.e2 && n32Var != null) {
                    n32Var.setVisibility(0);
                }
                this.V0 = false;
                this.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                this.c4 = TLObject.FLAG_31;
                n00 n00Var = this.i3;
                n00Var.m = false;
                n00Var.r = false;
                n00Var.n = 0.0f;
                n00Var.o = 0.0f;
                n00Var.s = 0.0f;
                n00Var.t = 0.0f;
                int[] iArr = n00Var.b;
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
        n32Var.setAlpha(1.0f);
        n32Var.setTranslationY(0.0f);
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.J1;
            if (i2 >= longSparseArray.size()) {
                break;
            }
            ((n52) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
            i2++;
        }
        byte b = this.c2;
        e eVar = this.n1;
        if (b != 2) {
            if (eVar instanceof rx1) {
                rx1 rx1Var = (rx1) eVar;
                chat = rx1Var.e;
                user = rx1Var.j();
            } else {
                long j = this.d1;
                int i3 = this.Q2;
                if (j >= 0) {
                    user = kq7.w1(i3).b2(Long.valueOf(this.d1));
                    chat = null;
                } else if (j < 0) {
                    chat = kq7.w1(i3).O0(Long.valueOf(-this.d1));
                    user = null;
                }
            }
            z = eVar instanceof rx1;
            if ((z && this.c2 != 2) || chat != null || user != null) {
                if (chat != null) {
                    this.S2 = yg2.p(chat);
                    this.T2 = yg2.u(chat);
                    this.U2 = yg2.o(chat);
                    this.V2 = yg2.r(chat);
                    this.W2 = !yg2.V(chat) && yg2.r(chat);
                    this.X2 = yg2.q(chat);
                    this.R2 = yg2.l(chat);
                } else {
                    this.V2 = zfe.v(user) || zfe.D(user);
                    this.W2 = !z || ((rx1) eVar).h == null;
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
            q32 q32Var = this.Q1;
            if (z || this.c2 == 2) {
                q32Var.setVisibility(this.a1 ? 0 : 4);
            }
            boolean z3 = this.T2;
            boolean z4 = this.S2;
            boolean z5 = this.R2;
            t42Var = chatAttachAlertPhotoLayout3.d;
            w94Var = chatAttachAlertPhotoLayout3.W;
            boolean z6 = !z3 || z4;
            chatAttachAlertPhotoLayout3.K0 = z6;
            chatAttachAlertPhotoLayout3.L0 = z3;
            chatAttachAlertPhotoLayout3.M0 = z4;
            chatAttachAlertPhotoLayout3.O0 = z5;
            b92Var = chatAttachAlertPhotoLayout3.h0;
            if (b92Var != null) {
                b92Var.setAlpha(z6 ? 1.0f : 0.2f);
                chatAttachAlertPhotoLayout3.h0.setEnabled(chatAttachAlertPhotoLayout3.K0);
            }
            chatAttachAlertPhotoLayout3.r1 = s35.a().d;
            chatAttachAlertPhotoLayout3.s1 = null;
            an.r(chatAttachAlertPhotoLayout3.t1);
            if (!((t42Var.n1 instanceof rx1) && t42Var.h0() == null) && t42Var.c2 == 0) {
                o35 o35Var = chatAttachAlertPhotoLayout3.r1;
                chatAttachAlertPhotoLayout3.p1 = o35Var != null ? o35Var.e : null;
                if (chatAttachAlertPhotoLayout3.K0) {
                    w94Var.setText(qo6.M0(2131747749, null));
                    w94Var.a(0, 0, 0);
                } else {
                    TLRPC.Chat h0 = t42Var.h0();
                    w94Var.a(R.raw.media_forbidden, e38.f2, e38.f2);
                    if (yg2.P(7, h0)) {
                        w94Var.setText(qo6.M0(2131749202, null));
                    } else if (an.F1(h0.banned_rights)) {
                        w94Var.setText(qo6.a0("AttachMediaRestrictedForever", null, 2131753908, new Object[0]));
                    } else {
                        w94Var.setText(qo6.a0("AttachMediaRestricted", null, 2131753909, qo6.v(h0.banned_rights.until_date)));
                    }
                }
            } else {
                o35 o35Var2 = chatAttachAlertPhotoLayout3.r1;
                chatAttachAlertPhotoLayout3.p1 = o35Var2 == null ? null : chatAttachAlertPhotoLayout3.P0() ? o35Var2.e : o35Var2.f;
            }
            chatAttachAlertPhotoLayout3.k1 = chatAttachAlertPhotoLayout3.B0();
            chatAttachAlertPhotoLayout3.q0();
            if (!PhotoViewer.s0().W0()) {
                ChatAttachAlertPhotoLayout.Y1.a.clear();
            }
            chatAttachAlertPhotoLayout3.a1(false);
            chatAttachAlertPhotoLayout3.O.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.U.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.setText(qo6.M0(2131752162, null));
            chatAttachAlertPhotoLayout3.d.D(true);
            l25Var = chatAttachAlertPhotoLayout3.p1;
            chatAttachAlertPhotoLayout3.o1 = l25Var;
            if (l25Var == null || chatAttachAlertPhotoLayout3.r1 != null) {
                chatAttachAlertPhotoLayout3.v1 = false;
                if (w94Var != null) {
                    w94Var.c();
                }
            }
            chatAttachAlertPhotoLayout3.U0();
            q32Var.m(true);
            this.b2.m(true);
            this.D2 = false;
            u(false, false);
            if (!this.S0 || this.T0) {
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                if (this.x1 == null) {
                    a82 a82Var = new a82(this, getContext(), this.a, (this.L0 || this.T0 || this.Y2) ? false : true);
                    this.x1 = a82Var;
                    this.I1[5] = a82Var;
                    y72 y72Var = this.y4;
                    if (y72Var != null) {
                        a82Var.setDelegate(y72Var);
                    } else {
                        a82Var.setDelegate(new w22(this, (byte) 12));
                    }
                }
                this.i2 = 5L;
                h42Var = this.x1;
            } else if (this.R0) {
                L0(false);
                h42Var = this.y1;
                this.i2 = 4L;
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            } else {
                vh7 vh7Var = this.O2;
                if (vh7Var != null) {
                    int i4 = this.N2;
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    if (i4 == -1) {
                        this.e2 = true;
                        if (vh7Var.U3()) {
                            J0(false);
                            h42Var = this.u1;
                            this.i2 = 3L;
                        } else if (this.O2.g3()) {
                            L0(false);
                            h42Var = this.y1;
                            this.i2 = 4L;
                        } else {
                            this.i2 = 1L;
                        }
                    } else {
                        if (i4 == 2) {
                            J0(false);
                            h42Var = this.u1;
                            this.i2 = 3L;
                        } else if (i4 == 1) {
                            L0(false);
                            h42Var = this.y1;
                            this.i2 = 4L;
                        } else {
                            this.i2 = 1L;
                            h42Var = chatAttachAlertPhotoLayout;
                        }
                        this.e2 = false;
                    }
                } else {
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    this.e2 = this.c2 == 0 && !this.f2;
                    this.i2 = 1L;
                }
                h42Var = chatAttachAlertPhotoLayout;
            }
            n32Var.setVisibility(this.e2 ? 0 : 8);
            if (this.K1 == h42Var || this.v4) {
                R();
                h42Var2 = this.K1;
                if (h42Var2 != h42Var) {
                    this.d.removeView(h42Var2);
                    this.K1.C();
                    this.K1.setVisibility(8);
                    this.K1.B();
                }
                this.v4 = false;
                this.K1 = h42Var;
                this.M = true;
                if (h42Var.getParent() == null) {
                    O0(this.K1);
                    this.d.addView(this.K1, 0, tzg.c(-1.0f, -1));
                }
                h42Var.setAlpha(1.0f);
                h42Var.setVisibility(0);
                h42Var.T(null);
                h42Var.U();
                p1(h42Var);
                z2 = h42Var.r() != 0;
                if (n72Var.g != z2) {
                    n72Var.g = z2;
                    n72Var.a();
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
        user = null;
        chat = null;
        z = eVar instanceof rx1;
        if (z) {
            if (chat != null) {
            }
            if (this.K0) {
            }
            if (this.Y2) {
            }
            q32 q32Var2 = this.Q1;
            if (z) {
            }
            q32Var2.setVisibility(this.a1 ? 0 : 4);
            boolean z32 = this.T2;
            boolean z42 = this.S2;
            boolean z52 = this.R2;
            t42Var = chatAttachAlertPhotoLayout3.d;
            w94Var = chatAttachAlertPhotoLayout3.W;
            if (z32) {
            }
            chatAttachAlertPhotoLayout3.K0 = z6;
            chatAttachAlertPhotoLayout3.L0 = z32;
            chatAttachAlertPhotoLayout3.M0 = z42;
            chatAttachAlertPhotoLayout3.O0 = z52;
            b92Var = chatAttachAlertPhotoLayout3.h0;
            if (b92Var != null) {
            }
            chatAttachAlertPhotoLayout3.r1 = s35.a().d;
            chatAttachAlertPhotoLayout3.s1 = null;
            an.r(chatAttachAlertPhotoLayout3.t1);
            if (t42Var.n1 instanceof rx1) {
            }
            o35 o35Var3 = chatAttachAlertPhotoLayout3.r1;
            chatAttachAlertPhotoLayout3.p1 = o35Var3 != null ? o35Var3.e : null;
            if (chatAttachAlertPhotoLayout3.K0) {
            }
            chatAttachAlertPhotoLayout3.k1 = chatAttachAlertPhotoLayout3.B0();
            chatAttachAlertPhotoLayout3.q0();
            if (!PhotoViewer.s0().W0()) {
            }
            chatAttachAlertPhotoLayout3.a1(false);
            chatAttachAlertPhotoLayout3.O.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.U.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.setText(qo6.M0(2131752162, null));
            chatAttachAlertPhotoLayout3.d.D(true);
            l25Var = chatAttachAlertPhotoLayout3.p1;
            chatAttachAlertPhotoLayout3.o1 = l25Var;
            if (l25Var == null) {
            }
            chatAttachAlertPhotoLayout3.v1 = false;
            if (w94Var != null) {
            }
            chatAttachAlertPhotoLayout3.U0();
            q32Var2.m(true);
            this.b2.m(true);
            this.D2 = false;
            u(false, false);
            if (this.S0) {
            }
            chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            if (this.x1 == null) {
            }
            this.i2 = 5L;
            h42Var = this.x1;
            n32Var.setVisibility(this.e2 ? 0 : 8);
            if (this.K1 == h42Var) {
            }
            R();
            h42Var2 = this.K1;
            if (h42Var2 != h42Var) {
            }
            this.v4 = false;
            this.K1 = h42Var;
            this.M = true;
            if (h42Var.getParent() == null) {
            }
            h42Var.setAlpha(1.0f);
            h42Var.setVisibility(0);
            h42Var.T(null);
            h42Var.U();
            p1(h42Var);
            if (h42Var.r() != 0) {
            }
            if (n72Var.g != z2) {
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
        if (chat != null) {
        }
        if (this.K0) {
        }
        if (this.Y2) {
        }
        q32 q32Var22 = this.Q1;
        if (z) {
        }
        q32Var22.setVisibility(this.a1 ? 0 : 4);
        boolean z322 = this.T2;
        boolean z422 = this.S2;
        boolean z522 = this.R2;
        t42Var = chatAttachAlertPhotoLayout3.d;
        w94Var = chatAttachAlertPhotoLayout3.W;
        if (z322) {
        }
        chatAttachAlertPhotoLayout3.K0 = z6;
        chatAttachAlertPhotoLayout3.L0 = z322;
        chatAttachAlertPhotoLayout3.M0 = z422;
        chatAttachAlertPhotoLayout3.O0 = z522;
        b92Var = chatAttachAlertPhotoLayout3.h0;
        if (b92Var != null) {
        }
        chatAttachAlertPhotoLayout3.r1 = s35.a().d;
        chatAttachAlertPhotoLayout3.s1 = null;
        an.r(chatAttachAlertPhotoLayout3.t1);
        if (t42Var.n1 instanceof rx1) {
        }
        o35 o35Var32 = chatAttachAlertPhotoLayout3.r1;
        chatAttachAlertPhotoLayout3.p1 = o35Var32 != null ? o35Var32.e : null;
        if (chatAttachAlertPhotoLayout3.K0) {
        }
        chatAttachAlertPhotoLayout3.k1 = chatAttachAlertPhotoLayout3.B0();
        chatAttachAlertPhotoLayout3.q0();
        if (!PhotoViewer.s0().W0()) {
        }
        chatAttachAlertPhotoLayout3.a1(false);
        chatAttachAlertPhotoLayout3.O.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.U.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.R.setText(qo6.M0(2131752162, null));
        chatAttachAlertPhotoLayout3.d.D(true);
        l25Var = chatAttachAlertPhotoLayout3.p1;
        chatAttachAlertPhotoLayout3.o1 = l25Var;
        if (l25Var == null) {
        }
        chatAttachAlertPhotoLayout3.v1 = false;
        if (w94Var != null) {
        }
        chatAttachAlertPhotoLayout3.U0();
        q32Var22.m(true);
        this.b2.m(true);
        this.D2 = false;
        u(false, false);
        if (this.S0) {
        }
        chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
        if (this.x1 == null) {
        }
        this.i2 = 5L;
        h42Var = this.x1;
        n32Var.setVisibility(this.e2 ? 0 : 8);
        if (this.K1 == h42Var) {
        }
        R();
        h42Var2 = this.K1;
        if (h42Var2 != h42Var) {
        }
        this.v4 = false;
        this.K1 = h42Var;
        this.M = true;
        if (h42Var.getParent() == null) {
        }
        h42Var.setAlpha(1.0f);
        h42Var.setVisibility(0);
        h42Var.T(null);
        h42Var.U();
        p1(h42Var);
        if (h42Var.r() != 0) {
        }
        if (n72Var.g != z2) {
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
        n4b n4bVar = this.k2;
        if (n4bVar == null) {
            return;
        }
        boolean z = this.k3;
        int i = z ? ord.Qg : ord.d5;
        krd krdVar = this.a;
        int u0 = ord.u0(i, krdVar);
        n4bVar.setTitleColor(u0);
        n4bVar.d0(u0, false);
        n4bVar.c0(ord.u0(z ? ord.Rg : ord.C5, krdVar), false);
        n4bVar.updateColors();
    }

    public final boolean w0() {
        if (!this.k1) {
            return false;
        }
        h42 h42Var = this.K1;
        return h42Var == this.s1 || h42Var == this.z1;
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
        return i > an.M(20.0f);
    }

    public final boolean y0(View view) {
        h42 h42Var = this.K1;
        return r0() > this.W.e && this.L1 == null && H(h42Var) && h42Var.getKeyboardList() == view;
    }

    public t42(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
