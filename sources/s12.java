// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.Property;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class s12 extends nx0 implements hq7, ix0, d94 {
    public static final /* synthetic */ int G4 = 0;
    public boolean A1;
    public final p02 A2;
    public boolean A3;
    public boolean A4;
    public boolean B1;
    public final u02 B2;
    public final in B3;
    public ob1 B4;
    public int C1;
    public final ImageView C2;
    public float C3;
    public final gr3 C4;
    public c D1;
    public final int[] D2;
    public int D3;
    public final g15 D4;
    public int E1;
    public final p02 E2;
    public a77 E3;
    public final ll0 E4;
    public int F1;
    public final z02 F2;
    public boolean F3;
    public final mr0 F4;
    public boolean G1;
    public final TextPaint G2;
    public final int G3;
    public boolean H1;
    public final RectF H2;
    public boolean H3;
    public boolean I1;
    public final Paint I2;
    public boolean I3;
    public boolean J1;
    public AnimatorSet J2;
    public boolean J3;
    public aq5 K1;
    public long K2;
    public boolean K3;
    public boolean L1;
    public final q02 L2;
    public boolean L3;
    public final k28 M1;
    public final w02 M2;
    public boolean M3;
    public d82 N1;
    public byte N2;
    public boolean N3;
    public cq5 O1;
    public yf0 O2;
    public boolean O3;
    public boolean P1;
    public boolean P2;
    public int P3;
    public boolean Q1;
    public boolean Q2;
    public boolean Q3;
    public p32 R1;
    public boolean R2;
    public boolean R3;
    public z12 S1;
    public final float S2;
    public float S3;
    public long T1;
    public long T2;
    public float T3;
    public boolean U1;
    public final x10 U2;
    public ValueAnimator U3;
    public final rl0 V1;
    public AnimatorSet V2;
    public int V3;
    public boolean W1;
    public AnimatorSet W2;
    public q12 W3;
    public float X1;
    public final r7 X2;
    public v62 X3;
    public final d12 Y1;
    public final yj7 Y2;
    public final int[] Y3;
    public final e Z1;
    public final r7 Z2;
    public int Z3;
    public final boolean a2;
    public ni5 a3;
    public float a4;
    public rx1 b2;
    public final r7 b3;
    public float b4;
    public boolean c2;
    public final t8 c3;
    public boolean c4;
    public final ChatAttachAlertPhotoLayout d2;
    public float d3;
    public float d4;
    public g32 e2;
    public float e3;
    public final boolean e4;
    public c22 f2;
    public final p02 f3;
    public boolean f4;
    public h72 g2;
    public final TextView g3;
    public final ArrayList g4;
    public h72 h2;
    public final r7 h3;
    public final Rect h4;
    public x42 i2;
    public final LinearLayout i3;
    public float i4;
    public z32 j2;
    public final ImageView j3;
    public boolean j4;
    public j62 k2;
    public final LinearLayout k3;
    public int k4;
    public final fm0 l1;
    public r22 l2;
    public final TextView l3;
    public final d12 l4;
    public final fm0 m1;
    public m72 m2;
    public float m3;
    public pta m4;
    public final fm0 n1;
    public a42 n2;
    public boolean n3;
    public AnimatorSet n4;
    public final fm0 o1;
    public a42 o2;
    public final f12 o3;
    public int o4;
    public final fm0 p1;
    public c82 p2;
    public boolean p3;
    public int p4;
    public final fm0 q1;
    public m42 q2;
    public Object q3;
    public boolean q4;
    public final me9 r1;
    public boolean r2;
    public boolean r3;
    public boolean r4;
    public av1 s1;
    public float s2;
    public final mz1 s3;
    public boolean s4;
    public final in t1;
    public final k12[] t2;
    public final s02 t3;
    public w42 t4;
    public final in u1;
    public final LongSparseArray u2;
    public final p02 u3;
    public boolean u4;
    public final ImageView v1;
    public k12 v2;
    public final r02 v3;
    public boolean v4;
    public final hc w1;
    public k12 w2;
    public final e76 w3;
    public File w4;
    public final ImageView x1;
    public final jl0 x2;
    public final p12 x3;
    public double[] x4;
    public final hc y1;
    public final jl0 y2;
    public boolean y3;
    public boolean y4;
    public boolean z1;
    public final t02 z2;
    public final RadialProgressView z3;
    public boolean z4;

    public s12(Context context, e eVar, boolean z, boolean z2, boolean z3, final trb trbVar) {
        super(1, trbVar, context, false);
        ll0 ll0Var;
        ll0 ll0Var2;
        r7 r7Var;
        t8 t8Var;
        float f;
        int i;
        v43 v43Var = v43.h;
        this.l1 = new fm0(0, this, v43Var, 380L, false);
        this.m1 = new fm0(1, this, v43Var, 380L, false);
        this.n1 = new fm0(2, this, v43Var, 380L, false);
        this.o1 = new fm0(3, this, v43Var, 380L, false);
        this.p1 = new fm0(4, this, v43Var, 380L, true);
        this.q1 = new fm0(5, this, v43Var, 320L, false);
        me9 me9Var = new me9(new a02(this, (byte) 1), v43Var, 380L);
        this.r1 = me9Var;
        this.G1 = false;
        this.H1 = false;
        this.I1 = false;
        this.J1 = false;
        this.X1 = 0.0f;
        this.Y1 = new d12(this, (byte) 0);
        this.c2 = false;
        k12[] k12VarArr = new k12[12];
        this.t2 = k12VarArr;
        this.u2 = new LongSparseArray();
        this.D2 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.G2 = textPaint;
        this.H2 = new RectF();
        this.I2 = new Paint(1);
        this.R2 = true;
        this.S2 = 1.0f;
        this.y3 = false;
        this.A3 = false;
        int i2 = wec.t0;
        this.G3 = i2;
        this.H3 = true;
        this.I3 = true;
        this.J3 = true;
        this.K3 = true;
        this.L3 = true;
        this.M3 = true;
        this.N3 = true;
        this.P3 = -1;
        this.Q3 = true;
        this.V3 = hl.M(85.0f);
        this.Y3 = new int[2];
        new Paint(1);
        this.f4 = false;
        ArrayList arrayList = new ArrayList();
        this.g4 = arrayList;
        Rect rect = new Rect();
        this.h4 = rect;
        this.l4 = new d12(this, (byte) 1);
        this.r4 = true;
        this.s4 = false;
        this.z4 = false;
        this.A4 = false;
        this.y = true;
        g15 g15Var = new g15();
        this.D4 = g15Var;
        g15Var.a(xrb.v0(xrb.d6, this.J0));
        this.X0.E.add(new l05(g15Var, new a02(this, (byte) 3)));
        if (Build.VERSION.SDK_INT < 31 || !qia.f()) {
            this.C4 = null;
            ll0Var = new ll0(g15Var, g15Var, g15Var);
            this.E4 = ll0Var;
            ll0Var2 = new ll0(g15Var, g15Var, g15Var);
        } else {
            gr3 gr3Var = new gr3(false);
            this.C4 = gr3Var;
            this.X0.a(gr3Var);
            j15 j15Var = new j15(g15Var);
            j15Var.f = g15Var;
            j15Var.d = gr3Var;
            j15Var.e = -2;
            j15 j15Var2 = new j15(null);
            j15Var2.f = g15Var;
            j15Var2.d = gr3Var;
            j15Var2.e = -3;
            ll0Var = new ll0(j15Var, j15Var, j15Var);
            this.E4 = ll0Var;
            ll0Var.k = true;
            int M = oa6.e(262144) ? hl.M(8.0f) : hl.M(48.0f);
            ll0Var.d = M;
            ll0Var.e = M;
            ll0Var2 = new ll0(j15Var2, j15Var2, j15Var2);
            ll0Var2.k = true;
            int M2 = hl.M(48.0f);
            ll0Var2.d = M2;
            ll0Var2.e = M2;
        }
        ll0 ll0Var3 = ll0Var;
        ll0 ll0Var4 = new ll0(g15Var, g15Var, g15Var);
        this.F4 = new mr0(this, (byte) 3);
        this.e4 = z;
        this.a2 = (eVar instanceof cv1) && eVar.isInBubbleMode();
        this.l0 = new OvershootInterpolator(0.7f);
        this.Z1 = eVar;
        this.G = true;
        this.z0 = this;
        lq7.f(i2).b(this, lq7.T0);
        lq7.f(i2).b(this, lq7.Z4);
        lq7.f(i2).b(this, lq7.i5);
        lq7.f(i2).b(this, lq7.F1);
        arrayList.add(rect);
        f12 f12Var = new f12(this, context);
        this.o3 = f12Var;
        f12Var.setDelegate(new g12(this));
        this.b = f12Var;
        f12Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        ViewGroup viewGroup = this.b;
        int i3 = this.u0;
        viewGroup.setPadding(i3, 0, i3, 0);
        x10 x10Var = new x10(this, context, trbVar, (byte) 1);
        this.U2 = x10Var;
        x10Var.d1 = true;
        x10Var.setForcedMenuWidth(hl.M(46.0f));
        x10Var.setBackButtonDrawable(new gd0(false));
        int i4 = xrb.j5;
        vsb.l(x10Var, 1, i4, trbVar);
        int i5 = xrb.I5;
        vsb.l(x10Var, 3, i5, trbVar);
        vsb.l(x10Var, 5, i4, trbVar);
        x10Var.setOccupyStatusBar(true);
        x10Var.setAlpha(0.0f);
        x10Var.setActionBarMenuOnItemClick(new r8(this, (byte) 23));
        ll0 ll0Var5 = ll0Var2;
        r7 r7Var2 = new r7(context, null, 0, xrb.v0(i4, this.J0), false, trbVar);
        this.X2 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(R.drawable.ic_ab_other);
        r7Var2.setContentDescription(xd6.M0(2131754834, null));
        r7Var2.setVisibility(4);
        r7Var2.setAlpha(0.0f);
        r7Var2.setScaleX(0.6f);
        r7Var2.setScaleY(0.6f);
        r7Var2.setSubMenuOpenSide(2);
        r7Var2.setDelegate(new a02(this, (byte) 9));
        r7Var2.setAdditionalYOffset(hl.M(72.0f));
        r7Var2.setTranslationX(hl.M(1.0f));
        hf0 f0 = xrb.f0(xrb.v0(i5, this.J0), 6, -1);
        rsb M3 = vsb.M(i5);
        r7Var2.setBackground(f0);
        vsb.j(r7Var2, f0, null, M3, trbVar);
        final byte b = 5;
        r7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: d02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o22 o22Var;
                byte b2 = b;
                s12 s12Var = this.b;
                switch (b2) {
                    case 0:
                        s12Var.K1(s12Var.v2 != s12Var.k2);
                        break;
                    case 1:
                        long j = s12Var.T2;
                        if (j < 0 && (o22Var = (o22) s12Var.u2.get(-j)) != null) {
                            rv0 webViewContainer = o22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 2:
                        boolean z4 = s12Var.W1;
                        if (!z4) {
                            s12Var.r1(!z4, true);
                            break;
                        }
                        break;
                    case 3:
                        boolean z5 = s12Var.W1;
                        if (z5) {
                            s12Var.r1(!z5, true);
                            break;
                        }
                        break;
                    case 4:
                        s12Var.j1();
                        break;
                    case 5:
                        s12Var.X2.U(null, null);
                        break;
                    case 6:
                        if (s12Var.d2 != null) {
                            boolean T = ChatAttachAlertPhotoLayout.T();
                            boolean z6 = !T;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof uq6) {
                                        uq6 uq6Var = (uq6) entry.getValue();
                                        if (uq6Var.d()) {
                                            uq6Var.O = Boolean.valueOf(T);
                                            for (int i6 = 0; i6 < chatAttachAlertPhotoLayout.F.getChildCount(); i6++) {
                                                View childAt = chatAttachAlertPhotoLayout.F.getChildAt(i6);
                                                if (childAt instanceof ib8) {
                                                    ib8 ib8Var = (ib8) childAt;
                                                    if (ib8Var.getPhotoEntry() == uq6Var) {
                                                        ib8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                qia.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout.z0();
                            }
                            s12Var.J1(true);
                            r7 r7Var3 = s12Var.Z2;
                            ni5 ni5Var = s12Var.a3;
                            if (ni5Var != null) {
                                ni5Var.f(true);
                            }
                            ni5 ni5Var2 = new ni5(s12Var.getContext(), 1);
                            s12Var.a3 = ni5Var2;
                            ni5Var2.u(hl.T2(xd6.M0(!T ? 2131748578 : 2131748579, null)));
                            s12Var.a3.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
                            s12Var.a3.p(1.0f, -((s12Var.b.getWidth() - ((r7Var3.getWidth() / 2.0f) + r7Var3.getX())) - hl.M(14.0f)));
                            s12Var.a3.setTranslationY(s12Var.X2.getTranslationY());
                            ni5 ni5Var3 = s12Var.a3;
                            ni5Var3.r0 = new gy1(s12Var, ni5Var2, (byte) 4);
                            s12Var.b.addView(ni5Var3, rwe.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.a3.w();
                            break;
                        }
                        break;
                    case 7:
                        k12 k12Var = s12Var.v2;
                        if (k12Var != null) {
                            k12Var.w(40);
                            break;
                        }
                        break;
                    default:
                        s12Var.h3.U(null, null);
                        break;
                }
            }
        });
        r7 r7Var3 = new r7(context, null, 0, xrb.v0(i4, this.J0), false, trbVar);
        this.Z2 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        yj7 yj7Var = new yj7();
        this.Y2 = yj7Var;
        r7Var3.setIcon(yj7Var);
        r7Var3.setContentDescription(xd6.M0(2131754834, null));
        r7Var3.setVisibility(8);
        r7Var3.setAlpha(0.0f);
        r7Var3.setScaleX(0.6f);
        r7Var3.setScaleY(0.6f);
        r7Var3.setAdditionalYOffset(hl.M(72.0f));
        r7Var3.setTranslationX(-hl.M(3.0f));
        final byte b2 = 6;
        hf0 f02 = xrb.f0(xrb.v0(i5, this.J0), 6, -1);
        rsb M4 = vsb.M(i5);
        r7Var3.setBackground(f02);
        vsb.j(r7Var3, f02, null, M4, trbVar);
        r7Var3.setOnClickListener(new View.OnClickListener(this) { // from class: d02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o22 o22Var;
                byte b22 = b2;
                s12 s12Var = this.b;
                switch (b22) {
                    case 0:
                        s12Var.K1(s12Var.v2 != s12Var.k2);
                        break;
                    case 1:
                        long j = s12Var.T2;
                        if (j < 0 && (o22Var = (o22) s12Var.u2.get(-j)) != null) {
                            rv0 webViewContainer = o22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 2:
                        boolean z4 = s12Var.W1;
                        if (!z4) {
                            s12Var.r1(!z4, true);
                            break;
                        }
                        break;
                    case 3:
                        boolean z5 = s12Var.W1;
                        if (z5) {
                            s12Var.r1(!z5, true);
                            break;
                        }
                        break;
                    case 4:
                        s12Var.j1();
                        break;
                    case 5:
                        s12Var.X2.U(null, null);
                        break;
                    case 6:
                        if (s12Var.d2 != null) {
                            boolean T = ChatAttachAlertPhotoLayout.T();
                            boolean z6 = !T;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof uq6) {
                                        uq6 uq6Var = (uq6) entry.getValue();
                                        if (uq6Var.d()) {
                                            uq6Var.O = Boolean.valueOf(T);
                                            for (int i6 = 0; i6 < chatAttachAlertPhotoLayout.F.getChildCount(); i6++) {
                                                View childAt = chatAttachAlertPhotoLayout.F.getChildAt(i6);
                                                if (childAt instanceof ib8) {
                                                    ib8 ib8Var = (ib8) childAt;
                                                    if (ib8Var.getPhotoEntry() == uq6Var) {
                                                        ib8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                qia.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout.z0();
                            }
                            s12Var.J1(true);
                            r7 r7Var32 = s12Var.Z2;
                            ni5 ni5Var = s12Var.a3;
                            if (ni5Var != null) {
                                ni5Var.f(true);
                            }
                            ni5 ni5Var2 = new ni5(s12Var.getContext(), 1);
                            s12Var.a3 = ni5Var2;
                            ni5Var2.u(hl.T2(xd6.M0(!T ? 2131748578 : 2131748579, null)));
                            s12Var.a3.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
                            s12Var.a3.p(1.0f, -((s12Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - hl.M(14.0f)));
                            s12Var.a3.setTranslationY(s12Var.X2.getTranslationY());
                            ni5 ni5Var3 = s12Var.a3;
                            ni5Var3.r0 = new gy1(s12Var, ni5Var2, (byte) 4);
                            s12Var.b.addView(ni5Var3, rwe.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.a3.w();
                            break;
                        }
                        break;
                    case 7:
                        k12 k12Var = s12Var.v2;
                        if (k12Var != null) {
                            k12Var.w(40);
                            break;
                        }
                        break;
                    default:
                        s12Var.h3.U(null, null);
                        break;
                }
            }
        });
        t8 t8Var2 = new t8(this, context);
        vsb.X(t8Var2, xrb.Ji, trbVar);
        t8Var2.setText(xd6.M0(2131751710, null));
        t8Var2.setTypeface(hl.o());
        t8Var2.setTextSize(1, 14.0f);
        t8Var2.setVisibility(4);
        t8Var2.setAlpha(0.0f);
        t8Var2.setGravity(17);
        t8Var2.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
        t8Var2.setTranslationX(-hl.M(12.0f));
        final byte b3 = 7;
        t8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: d02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o22 o22Var;
                byte b22 = b3;
                s12 s12Var = this.b;
                switch (b22) {
                    case 0:
                        s12Var.K1(s12Var.v2 != s12Var.k2);
                        break;
                    case 1:
                        long j = s12Var.T2;
                        if (j < 0 && (o22Var = (o22) s12Var.u2.get(-j)) != null) {
                            rv0 webViewContainer = o22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 2:
                        boolean z4 = s12Var.W1;
                        if (!z4) {
                            s12Var.r1(!z4, true);
                            break;
                        }
                        break;
                    case 3:
                        boolean z5 = s12Var.W1;
                        if (z5) {
                            s12Var.r1(!z5, true);
                            break;
                        }
                        break;
                    case 4:
                        s12Var.j1();
                        break;
                    case 5:
                        s12Var.X2.U(null, null);
                        break;
                    case 6:
                        if (s12Var.d2 != null) {
                            boolean T = ChatAttachAlertPhotoLayout.T();
                            boolean z6 = !T;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof uq6) {
                                        uq6 uq6Var = (uq6) entry.getValue();
                                        if (uq6Var.d()) {
                                            uq6Var.O = Boolean.valueOf(T);
                                            for (int i6 = 0; i6 < chatAttachAlertPhotoLayout.F.getChildCount(); i6++) {
                                                View childAt = chatAttachAlertPhotoLayout.F.getChildAt(i6);
                                                if (childAt instanceof ib8) {
                                                    ib8 ib8Var = (ib8) childAt;
                                                    if (ib8Var.getPhotoEntry() == uq6Var) {
                                                        ib8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                qia.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout.z0();
                            }
                            s12Var.J1(true);
                            r7 r7Var32 = s12Var.Z2;
                            ni5 ni5Var = s12Var.a3;
                            if (ni5Var != null) {
                                ni5Var.f(true);
                            }
                            ni5 ni5Var2 = new ni5(s12Var.getContext(), 1);
                            s12Var.a3 = ni5Var2;
                            ni5Var2.u(hl.T2(xd6.M0(!T ? 2131748578 : 2131748579, null)));
                            s12Var.a3.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
                            s12Var.a3.p(1.0f, -((s12Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - hl.M(14.0f)));
                            s12Var.a3.setTranslationY(s12Var.X2.getTranslationY());
                            ni5 ni5Var3 = s12Var.a3;
                            ni5Var3.r0 = new gy1(s12Var, ni5Var2, (byte) 4);
                            s12Var.b.addView(ni5Var3, rwe.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.a3.w();
                            break;
                        }
                        break;
                    case 7:
                        k12 k12Var = s12Var.v2;
                        if (k12Var != null) {
                            k12Var.w(40);
                            break;
                        }
                        break;
                    default:
                        s12Var.h3.U(null, null);
                        break;
                }
            }
        });
        c3f.a(t8Var2);
        this.c3 = t8Var2;
        H1();
        if (eVar != null) {
            r7Var = r7Var3;
            t8Var = t8Var2;
            f = 14.0f;
            r7 r7Var4 = new r7(context, null, 0, xrb.v0(i4, this.J0), false, trbVar);
            this.b3 = r7Var4;
            r7Var4.setLongClickEnabled(false);
            r7Var4.setIcon(R.drawable.outline_header_search);
            r7Var4.setContentDescription(xd6.M0(2131745556, null));
            r7Var4.setVisibility(4);
            r7Var4.setAlpha(0.0f);
            r7Var4.setTranslationX(-hl.M(42.0f));
            hf0 f03 = xrb.f0(xrb.v0(i5, this.J0), 6, -1);
            rsb M5 = vsb.M(i5);
            r7Var4.setBackground(f03);
            vsb.j(r7Var4, f03, null, M5, trbVar);
            r7Var4.setOnClickListener(new v6((byte) 2, this, z2));
        } else {
            r7Var = r7Var3;
            t8Var = t8Var2;
            f = 14.0f;
        }
        r7 r7Var5 = new r7(context, null, 0, xrb.v0(i4, this.J0), false, trbVar);
        this.h3 = r7Var5;
        r7Var5.setLongClickEnabled(false);
        r7Var5.setIcon(R.drawable.ic_ab_other);
        r7Var5.setContentDescription(xd6.M0(2131754834, null));
        final byte b4 = 8;
        r7Var5.setVisibility(8);
        hf0 f04 = xrb.f0(xrb.v0(i5, this.J0), 3, -1);
        rsb M6 = vsb.M(i5);
        r7Var5.setBackground(f04);
        vsb.j(r7Var5, f04, null, M6, trbVar);
        final byte b5 = 2;
        r7Var5.e(1, R.drawable.msg_addbot, xd6.M0(2131744526, null)).setOnClickListener(new View.OnClickListener(this) { // from class: f02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b6 = b5;
                trb trbVar2 = trbVar;
                final s12 s12Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c = 1;
                char c2 = 1;
                switch (b6) {
                    case 0:
                        u02 u02Var = s12Var.B2;
                        if (u02Var != null) {
                            ef7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(s12Var.getContext(), trbVar2);
                            b1Var.q1(u02Var.getText());
                            final Object[] objArr3 = objArr2 == true ? 1 : 0;
                            b1Var.e2 = new ngc() { // from class: g02
                                @Override // ngc
                                public final void a(Object obj) {
                                    byte b7 = objArr3;
                                    s12 s12Var2 = s12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b7) {
                                        case 0:
                                            u02 u02Var2 = s12Var2.B2;
                                            u02Var2.setText(charSequence);
                                            u02Var2.w(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            w02 w02Var = s12Var2.M2;
                                            w02Var.setText(charSequence);
                                            w02Var.w(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.o1(s12Var.T1, s12Var.E3 != null, new h02(s12Var, objArr == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    case 1:
                        w02 w02Var = s12Var.M2;
                        if (w02Var != null) {
                            ef7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(s12Var.getContext(), trbVar2);
                            b1Var2.q1(w02Var.getText());
                            final char c3 = c2 == true ? 1 : 0;
                            b1Var2.e2 = new ngc() { // from class: g02
                                @Override // ngc
                                public final void a(Object obj) {
                                    byte b7 = c3;
                                    s12 s12Var2 = s12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b7) {
                                        case 0:
                                            u02 u02Var2 = s12Var2.B2;
                                            u02Var2.setText(charSequence);
                                            u02Var2.w(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            w02 w02Var2 = s12Var2.M2;
                                            w02Var2.setText(charSequence);
                                            w02Var2.w(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.o1(s12Var.T1, s12Var.E3 != null, new h02(s12Var, c == true ? 1 : 0));
                            b1Var2.show();
                            break;
                        }
                        break;
                    default:
                        s12Var.h3.U(null, null);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = s12Var.Z1;
                        r0.T1(null, eVar2, trbVar2);
                        PhotoViewer.r0().U1(s12Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i6 = s12Var.P3;
                        boolean z4 = s12Var.Q3;
                        r02.h = i6;
                        r02.n = z4;
                        if (!s12Var.W3.J()) {
                            hl.u1(eVar2.getFragmentView().findFocus());
                            hl.u1(s12Var.c.findFocus());
                        }
                        File w = zbb.w(s12Var.G3, "webp");
                        Point point = hl.q;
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
                            ed4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        uq6 uq6Var = new uq6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(uq6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new j12(s12Var, uq6Var), eVar2 instanceof cv1 ? (cv1) eVar2 : null);
                        if (s12Var.A1) {
                            PhotoViewer.r0().U(null, null, true, s12Var.D1);
                            break;
                        }
                        break;
                }
            }
        });
        r7Var5.setMenuYOffset(hl.M(-12.0f));
        r7Var5.setAdditionalXOffset(hl.M(12.0f));
        r7Var5.setOnClickListener(new View.OnClickListener(this) { // from class: d02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o22 o22Var;
                byte b22 = b4;
                s12 s12Var = this.b;
                switch (b22) {
                    case 0:
                        s12Var.K1(s12Var.v2 != s12Var.k2);
                        break;
                    case 1:
                        long j = s12Var.T2;
                        if (j < 0 && (o22Var = (o22) s12Var.u2.get(-j)) != null) {
                            rv0 webViewContainer = o22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 2:
                        boolean z4 = s12Var.W1;
                        if (!z4) {
                            s12Var.r1(!z4, true);
                            break;
                        }
                        break;
                    case 3:
                        boolean z5 = s12Var.W1;
                        if (z5) {
                            s12Var.r1(!z5, true);
                            break;
                        }
                        break;
                    case 4:
                        s12Var.j1();
                        break;
                    case 5:
                        s12Var.X2.U(null, null);
                        break;
                    case 6:
                        if (s12Var.d2 != null) {
                            boolean T = ChatAttachAlertPhotoLayout.T();
                            boolean z6 = !T;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof uq6) {
                                        uq6 uq6Var = (uq6) entry.getValue();
                                        if (uq6Var.d()) {
                                            uq6Var.O = Boolean.valueOf(T);
                                            for (int i6 = 0; i6 < chatAttachAlertPhotoLayout.F.getChildCount(); i6++) {
                                                View childAt = chatAttachAlertPhotoLayout.F.getChildAt(i6);
                                                if (childAt instanceof ib8) {
                                                    ib8 ib8Var = (ib8) childAt;
                                                    if (ib8Var.getPhotoEntry() == uq6Var) {
                                                        ib8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                qia.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout.z0();
                            }
                            s12Var.J1(true);
                            r7 r7Var32 = s12Var.Z2;
                            ni5 ni5Var = s12Var.a3;
                            if (ni5Var != null) {
                                ni5Var.f(true);
                            }
                            ni5 ni5Var2 = new ni5(s12Var.getContext(), 1);
                            s12Var.a3 = ni5Var2;
                            ni5Var2.u(hl.T2(xd6.M0(!T ? 2131748578 : 2131748579, null)));
                            s12Var.a3.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
                            s12Var.a3.p(1.0f, -((s12Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - hl.M(14.0f)));
                            s12Var.a3.setTranslationY(s12Var.X2.getTranslationY());
                            ni5 ni5Var3 = s12Var.a3;
                            ni5Var3.r0 = new gy1(s12Var, ni5Var2, (byte) 4);
                            s12Var.b.addView(ni5Var3, rwe.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.a3.w();
                            break;
                        }
                        break;
                    case 7:
                        k12 k12Var = s12Var.v2;
                        if (k12Var != null) {
                            k12Var.w(40);
                            break;
                        }
                        break;
                    default:
                        s12Var.h3.U(null, null);
                        break;
                }
            }
        });
        final byte b6 = 0;
        p02 p02Var = new p02(this, context, b6);
        this.f3 = p02Var;
        p02Var.setOnClickListener(new View.OnClickListener(this) { // from class: d02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o22 o22Var;
                byte b22 = b6;
                s12 s12Var = this.b;
                switch (b22) {
                    case 0:
                        s12Var.K1(s12Var.v2 != s12Var.k2);
                        break;
                    case 1:
                        long j = s12Var.T2;
                        if (j < 0 && (o22Var = (o22) s12Var.u2.get(-j)) != null) {
                            rv0 webViewContainer = o22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 2:
                        boolean z4 = s12Var.W1;
                        if (!z4) {
                            s12Var.r1(!z4, true);
                            break;
                        }
                        break;
                    case 3:
                        boolean z5 = s12Var.W1;
                        if (z5) {
                            s12Var.r1(!z5, true);
                            break;
                        }
                        break;
                    case 4:
                        s12Var.j1();
                        break;
                    case 5:
                        s12Var.X2.U(null, null);
                        break;
                    case 6:
                        if (s12Var.d2 != null) {
                            boolean T = ChatAttachAlertPhotoLayout.T();
                            boolean z6 = !T;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof uq6) {
                                        uq6 uq6Var = (uq6) entry.getValue();
                                        if (uq6Var.d()) {
                                            uq6Var.O = Boolean.valueOf(T);
                                            for (int i6 = 0; i6 < chatAttachAlertPhotoLayout.F.getChildCount(); i6++) {
                                                View childAt = chatAttachAlertPhotoLayout.F.getChildAt(i6);
                                                if (childAt instanceof ib8) {
                                                    ib8 ib8Var = (ib8) childAt;
                                                    if (ib8Var.getPhotoEntry() == uq6Var) {
                                                        ib8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                qia.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout.z0();
                            }
                            s12Var.J1(true);
                            r7 r7Var32 = s12Var.Z2;
                            ni5 ni5Var = s12Var.a3;
                            if (ni5Var != null) {
                                ni5Var.f(true);
                            }
                            ni5 ni5Var2 = new ni5(s12Var.getContext(), 1);
                            s12Var.a3 = ni5Var2;
                            ni5Var2.u(hl.T2(xd6.M0(!T ? 2131748578 : 2131748579, null)));
                            s12Var.a3.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
                            s12Var.a3.p(1.0f, -((s12Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - hl.M(14.0f)));
                            s12Var.a3.setTranslationY(s12Var.X2.getTranslationY());
                            ni5 ni5Var3 = s12Var.a3;
                            ni5Var3.r0 = new gy1(s12Var, ni5Var2, (byte) 4);
                            s12Var.b.addView(ni5Var3, rwe.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.a3.w();
                            break;
                        }
                        break;
                    case 7:
                        k12 k12Var = s12Var.v2;
                        if (k12Var != null) {
                            k12Var.w(40);
                            break;
                        }
                        break;
                    default:
                        s12Var.h3.U(null, null);
                        break;
                }
            }
        });
        p02Var.setAlpha(0.0f);
        p02Var.setVisibility(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.i3 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.g3 = textView;
        se4.x(textView, i4, trbVar, 1, 16.0f);
        textView.setGravity(19);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView, rwe.r(-2, -2, 16));
        ImageView imageView = new ImageView(context);
        this.j3 = imageView;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.attach_arrow_right).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vsb.x(imageView, mutate, i4, trbVar, mode);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        linearLayout.addView(imageView, rwe.t(-2, -2, 16, 4, 1, 0, 0));
        linearLayout.setAlpha(1.0f);
        p02Var.addView(linearLayout, rwe.c(-1.0f, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.k3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        ImageView imageView2 = new ImageView(context);
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.attach_arrow_left).mutate();
        vsb.x(imageView2, mutate2, i4, trbVar, mode);
        imageView2.setImageDrawable(mutate2);
        linearLayout2.addView(imageView2, rwe.t(-2, -2, 16, 0, 1, 4, 0));
        TextView textView2 = new TextView(context);
        this.l3 = textView2;
        se4.x(textView2, i4, trbVar, 1, 16.0f);
        jl9.p(textView2, 19, "AttachMediaPreview", 2131753943);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.addView(textView2, rwe.r(-2, -2, 16));
        p02Var.addView(linearLayout2, rwe.c(-1.0f, -2));
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, trbVar);
        this.d2 = chatAttachAlertPhotoLayout;
        k12VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.v2 = chatAttachAlertPhotoLayout;
        this.T2 = 1L;
        this.b.addView(chatAttachAlertPhotoLayout, rwe.c(-1.0f, -1));
        mz1 mz1Var = new mz1(context);
        this.s3 = mz1Var;
        mz1Var.setup(ll0Var4);
        mz1Var.setFadeTopAlpha(0);
        mz1Var.setFadeHeightTop(hl.M(48.0f));
        mz1Var.setFadeHeightBottom(hl.M(48.0f));
        mz1Var.setFadeZoneTop(hl.M(5.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + hl.m);
        this.b.addView(mz1Var, rwe.g());
        this.b.addView(p02Var, rwe.d(-1, -2.0f, 51, 23.0f, 0.0f, 21.0f, 0.0f));
        q02 q02Var = new q02(context);
        this.L2 = q02Var;
        this.b.addView(q02Var, rwe.e(-1, -2, 55));
        this.b.addView(x10Var, rwe.c(-2.0f, -1));
        this.b.addView(r7Var2, rwe.e(48, 48, 53));
        this.b.addView(r7Var, rwe.d(48, 48.0f, 53, 0.0f, 0.0f, 48.0f, 0.0f));
        r7 r7Var6 = this.b3;
        if (r7Var6 != null) {
            this.b.addView(r7Var6, rwe.e(48, 48, 53));
        }
        p02Var.addView(r7Var5, rwe.d(32, 32.0f, 21, 0.0f, 0.0f, 0.0f, 8.0f));
        this.b.addView(t8Var, rwe.e(-2, 48, 53));
        p02 p02Var2 = new p02(this, context, (byte) 1);
        this.u3 = p02Var2;
        r02 r02Var = new r02(context, (byte) 0);
        this.v3 = r02Var;
        r02Var.setClipChildren(true);
        r02Var.setClipToPadding(false);
        p12 p12Var = new p12(this, context);
        this.x3 = p12Var;
        r02Var.setAdapter(p12Var);
        e76 e76Var = new e76(0, false);
        this.w3 = e76Var;
        r02Var.setLayoutManager(e76Var);
        r02Var.setVerticalScrollBarEnabled(false);
        r02Var.setHorizontalScrollBarEnabled(false);
        r02Var.setItemAnimator(null);
        r02Var.setLayoutAnimation(null);
        vsb.l(r02Var, 21, xrb.A5, trbVar);
        r02Var.z2 = true;
        r02Var.setOverScrollMode(2);
        n05 n05Var = this.X0;
        ll0Var3.j = n05Var;
        ll0Var5.j = n05Var;
        ll0Var4.j = n05Var;
        s02 s02Var = new s02(this, context, (byte) 0);
        this.t3 = s02Var;
        rl0 rl0Var = new rl0(ll0Var4.c(s02Var, null, false));
        this.V1 = rl0Var;
        if (qia.f()) {
            oa6.e(262144);
        }
        rl0Var.b(hl.M(72.0f), true);
        this.b.addView(s02Var, rwe.g());
        jl0 c = ll0Var3.c(p02Var2, cyd.g(trbVar), false);
        c.s(hl.M(28.0f));
        c.r(hl.M(7.0f));
        p02Var2.setBackground(c);
        r02Var.setPadding(hl.M(11.0f), hl.M(11.0f), hl.M(11.0f), hl.M(11.0f));
        r02Var.setClipToOutline(true);
        int M7 = hl.M(11.0f);
        float M8 = hl.M(28.0f);
        yi yiVar = xlc.a;
        r02Var.setOutlineProvider(new vlc(M7, M8));
        r02Var.setImportantForAccessibility(1);
        p02Var2.addView(r02Var, rwe.g());
        this.b.addView(p02Var2, rwe.e(-1, 70, 81));
        r02Var.setOnItemClickListener(new l0(this, trbVar, (byte) 8));
        r02Var.setOnItemLongClickListener(new a02(this, (byte) 2));
        in inVar = new in(context, true, false, true);
        this.B3 = inVar;
        inVar.setVisibility(8);
        inVar.setAlpha(0.0f);
        inVar.setGravity(17);
        inVar.setTypeface(hl.o());
        int M9 = hl.M(16.0f);
        inVar.setPadding(M9, 0, M9, 0);
        inVar.setTextSize(hl.M(f));
        final byte b7 = 1;
        inVar.setOnClickListener(new View.OnClickListener(this) { // from class: d02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o22 o22Var;
                byte b22 = b7;
                s12 s12Var = this.b;
                switch (b22) {
                    case 0:
                        s12Var.K1(s12Var.v2 != s12Var.k2);
                        break;
                    case 1:
                        long j = s12Var.T2;
                        if (j < 0 && (o22Var = (o22) s12Var.u2.get(-j)) != null) {
                            rv0 webViewContainer = o22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 2:
                        boolean z4 = s12Var.W1;
                        if (!z4) {
                            s12Var.r1(!z4, true);
                            break;
                        }
                        break;
                    case 3:
                        boolean z5 = s12Var.W1;
                        if (z5) {
                            s12Var.r1(!z5, true);
                            break;
                        }
                        break;
                    case 4:
                        s12Var.j1();
                        break;
                    case 5:
                        s12Var.X2.U(null, null);
                        break;
                    case 6:
                        if (s12Var.d2 != null) {
                            boolean T = ChatAttachAlertPhotoLayout.T();
                            boolean z6 = !T;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = s12Var.d2;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof uq6) {
                                        uq6 uq6Var = (uq6) entry.getValue();
                                        if (uq6Var.d()) {
                                            uq6Var.O = Boolean.valueOf(T);
                                            for (int i6 = 0; i6 < chatAttachAlertPhotoLayout2.F.getChildCount(); i6++) {
                                                View childAt = chatAttachAlertPhotoLayout2.F.getChildAt(i6);
                                                if (childAt instanceof ib8) {
                                                    ib8 ib8Var = (ib8) childAt;
                                                    if (ib8Var.getPhotoEntry() == uq6Var) {
                                                        ib8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                qia.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.z0();
                            }
                            s12Var.J1(true);
                            r7 r7Var32 = s12Var.Z2;
                            ni5 ni5Var = s12Var.a3;
                            if (ni5Var != null) {
                                ni5Var.f(true);
                            }
                            ni5 ni5Var2 = new ni5(s12Var.getContext(), 1);
                            s12Var.a3 = ni5Var2;
                            ni5Var2.u(hl.T2(xd6.M0(!T ? 2131748578 : 2131748579, null)));
                            s12Var.a3.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
                            s12Var.a3.p(1.0f, -((s12Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - hl.M(14.0f)));
                            s12Var.a3.setTranslationY(s12Var.X2.getTranslationY());
                            ni5 ni5Var3 = s12Var.a3;
                            ni5Var3.r0 = new gy1(s12Var, ni5Var2, (byte) 4);
                            s12Var.b.addView(ni5Var3, rwe.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.a3.w();
                            break;
                        }
                        break;
                    case 7:
                        k12 k12Var = s12Var.v2;
                        if (k12Var != null) {
                            k12Var.w(40);
                            break;
                        }
                        break;
                    default:
                        s12Var.h3.U(null, null);
                        break;
                }
            }
        });
        this.b.addView(inVar, rwe.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.z3 = radialProgressView;
        radialProgressView.setSize(hl.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.b.addView(radialProgressView, rwe.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView3 = new ImageView(context);
        this.C2 = imageView3;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        int i6 = xrb.z6;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        vsb.s(imageView3, i6, trbVar, mode2);
        imageView3.setImageResource(R.drawable.menu_link_above);
        imageView3.setVisibility(8);
        final byte b8 = 2;
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: d02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o22 o22Var;
                byte b22 = b8;
                s12 s12Var = this.b;
                switch (b22) {
                    case 0:
                        s12Var.K1(s12Var.v2 != s12Var.k2);
                        break;
                    case 1:
                        long j = s12Var.T2;
                        if (j < 0 && (o22Var = (o22) s12Var.u2.get(-j)) != null) {
                            rv0 webViewContainer = o22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 2:
                        boolean z4 = s12Var.W1;
                        if (!z4) {
                            s12Var.r1(!z4, true);
                            break;
                        }
                        break;
                    case 3:
                        boolean z5 = s12Var.W1;
                        if (z5) {
                            s12Var.r1(!z5, true);
                            break;
                        }
                        break;
                    case 4:
                        s12Var.j1();
                        break;
                    case 5:
                        s12Var.X2.U(null, null);
                        break;
                    case 6:
                        if (s12Var.d2 != null) {
                            boolean T = ChatAttachAlertPhotoLayout.T();
                            boolean z6 = !T;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = s12Var.d2;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof uq6) {
                                        uq6 uq6Var = (uq6) entry.getValue();
                                        if (uq6Var.d()) {
                                            uq6Var.O = Boolean.valueOf(T);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.F.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.F.getChildAt(i62);
                                                if (childAt instanceof ib8) {
                                                    ib8 ib8Var = (ib8) childAt;
                                                    if (ib8Var.getPhotoEntry() == uq6Var) {
                                                        ib8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                qia.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.z0();
                            }
                            s12Var.J1(true);
                            r7 r7Var32 = s12Var.Z2;
                            ni5 ni5Var = s12Var.a3;
                            if (ni5Var != null) {
                                ni5Var.f(true);
                            }
                            ni5 ni5Var2 = new ni5(s12Var.getContext(), 1);
                            s12Var.a3 = ni5Var2;
                            ni5Var2.u(hl.T2(xd6.M0(!T ? 2131748578 : 2131748579, null)));
                            s12Var.a3.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
                            s12Var.a3.p(1.0f, -((s12Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - hl.M(14.0f)));
                            s12Var.a3.setTranslationY(s12Var.X2.getTranslationY());
                            ni5 ni5Var3 = s12Var.a3;
                            ni5Var3.r0 = new gy1(s12Var, ni5Var2, (byte) 4);
                            s12Var.b.addView(ni5Var3, rwe.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.a3.w();
                            break;
                        }
                        break;
                    case 7:
                        k12 k12Var = s12Var.v2;
                        if (k12Var != null) {
                            k12Var.w(40);
                            break;
                        }
                        break;
                    default:
                        s12Var.h3.U(null, null);
                        break;
                }
            }
        });
        p02 p02Var3 = new p02(this, context, b8);
        this.A2 = p02Var3;
        t02 t02Var = new t02(this, context);
        this.z2 = t02Var;
        p02Var3.addView(t02Var, rwe.e(-1, -1, lq7.D1));
        jl0 c2 = ll0Var5.c(f12Var, cyd.n(trbVar), false);
        this.x2 = c2;
        c2.U = true;
        c2.t(hl.M(29.0f), hl.M(29.0f), 0.0f, 0.0f);
        c2.v(hl.M(32.0f));
        c2.S.g = 0.4f;
        c2.o();
        jl0 c3 = ll0Var3.c(t02Var, cyd.n(trbVar), false);
        this.y2 = c3;
        c3.s(hl.M(22.0f));
        c3.r(hl.M(7.0f));
        t02Var.setPadding(hl.M(7.0f), hl.M(5.0f), hl.M(7.0f), hl.M(5.0f));
        p02Var3.setWillNotDraw(false);
        p02Var3.setVisibility(4);
        p02Var3.setAlpha(0.0f);
        this.b.addView(p02Var3, rwe.e(-1, -2, 83));
        p02Var3.setOnTouchListener(new e02((byte) 0));
        in inVar2 = new in(context, false, false, false);
        this.t1 = inVar2;
        inVar2.setAllowCancel(true);
        inVar2.setScaleProperty(0.6f);
        inVar2.setVisibility(8);
        inVar2.setTextSize(hl.M(15.0f));
        int i7 = xrb.y6;
        vsb.U(inVar2, i7, trbVar);
        inVar2.setTypeface(hl.o());
        inVar2.setGravity(17);
        t02Var.addView(inVar2, rwe.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView4 = new ImageView(context);
        this.v1 = imageView4;
        hc hcVar = new hc(context);
        this.w1 = hcVar;
        imageView4.setImageDrawable(hcVar);
        imageView4.setScaleType(scaleType);
        int i8 = xrb.Nl;
        vsb.s(imageView4, i8, trbVar, mode);
        int i9 = xrb.i6;
        hf0 f05 = xrb.f0(xrb.v0(i9, this.J0), 1, hl.M(16.0f));
        rsb M10 = vsb.M(i9);
        imageView4.setBackground(f05);
        vsb.j(imageView4, f05, null, M10, trbVar);
        t02Var.addView(imageView4, rwe.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(xd6.M0(2131755003, null));
        c3f.a(imageView4);
        final byte b9 = 0;
        imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: f02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b62 = b9;
                trb trbVar2 = trbVar;
                final s12 s12Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c4 = 1;
                char c22 = 1;
                switch (b62) {
                    case 0:
                        u02 u02Var = s12Var.B2;
                        if (u02Var != null) {
                            ef7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(s12Var.getContext(), trbVar2);
                            b1Var.q1(u02Var.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            b1Var.e2 = new ngc() { // from class: g02
                                @Override // ngc
                                public final void a(Object obj) {
                                    byte b72 = objArr3;
                                    s12 s12Var2 = s12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b72) {
                                        case 0:
                                            u02 u02Var2 = s12Var2.B2;
                                            u02Var2.setText(charSequence);
                                            u02Var2.w(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            w02 w02Var2 = s12Var2.M2;
                                            w02Var2.setText(charSequence);
                                            w02Var2.w(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.o1(s12Var.T1, s12Var.E3 != null, new h02(s12Var, objArr == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    case 1:
                        w02 w02Var = s12Var.M2;
                        if (w02Var != null) {
                            ef7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(s12Var.getContext(), trbVar2);
                            b1Var2.q1(w02Var.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            b1Var2.e2 = new ngc() { // from class: g02
                                @Override // ngc
                                public final void a(Object obj) {
                                    byte b72 = c32;
                                    s12 s12Var2 = s12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b72) {
                                        case 0:
                                            u02 u02Var2 = s12Var2.B2;
                                            u02Var2.setText(charSequence);
                                            u02Var2.w(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            w02 w02Var2 = s12Var2.M2;
                                            w02Var2.setText(charSequence);
                                            w02Var2.w(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.o1(s12Var.T1, s12Var.E3 != null, new h02(s12Var, c4 == true ? 1 : 0));
                            b1Var2.show();
                            break;
                        }
                        break;
                    default:
                        s12Var.h3.U(null, null);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = s12Var.Z1;
                        r0.T1(null, eVar2, trbVar2);
                        PhotoViewer.r0().U1(s12Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i62 = s12Var.P3;
                        boolean z4 = s12Var.Q3;
                        r02.h = i62;
                        r02.n = z4;
                        if (!s12Var.W3.J()) {
                            hl.u1(eVar2.getFragmentView().findFocus());
                            hl.u1(s12Var.c.findFocus());
                        }
                        File w = zbb.w(s12Var.G3, "webp");
                        Point point = hl.q;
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
                            ed4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        uq6 uq6Var = new uq6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(uq6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new j12(s12Var, uq6Var), eVar2 instanceof cv1 ? (cv1) eVar2 : null);
                        if (s12Var.A1) {
                            PhotoViewer.r0().U(null, null, true, s12Var.D1);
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
        this.E1 = ef7.s1(wec.t0).H0();
        u02 u02Var = new u02(this, context, f12Var, trbVar);
        this.B2 = u02Var;
        u02Var.K = true;
        u02Var.setHint(xd6.M0(2131754447, "AddCaption"));
        u02Var.s();
        u02Var.getEditText().setLayoutParams(rwe.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        u02Var.getEditText().addTextChangedListener(new v02(this, (byte) 0));
        t02Var.addView(u02Var, rwe.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        t02Var.setClipChildren(false);
        p02Var3.setClipChildren(false);
        u02Var.setClipChildren(false);
        q02Var.setPadding(hl.M(10.0f), hl.M(2.0f), hl.M(10.0f), hl.M(10.0f));
        q02Var.setWillNotDraw(false);
        w02 w02Var = new w02(this, context, f12Var, trbVar);
        this.M2 = w02Var;
        w02Var.K = true;
        w02Var.getEditText().addTextChangedListener(new y02(this, eVar));
        w02Var.getEditText().setPadding(0, hl.M(9.0f), 0, hl.M(9.0f));
        w02Var.getEditText().setLayoutParams(rwe.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        w02Var.getEditText().setTextSize(1, 17.0f);
        w02Var.getEmojiButton().setLayoutParams(rwe.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        w02Var.setHint(xd6.M0(2131754447, "AddCaption"));
        q02Var.addView(w02Var, rwe.e(-1, -2, lq7.D1));
        q02Var.setAlpha(0.0f);
        q02Var.setVisibility(8);
        u02Var.addView(imageView3, rwe.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        jl0 c4 = ll0Var3.c(q02Var, cyd.n(trbVar), false);
        c4.s(hl.M(22.0f));
        c4.r(hl.M(7.0f));
        q02Var.setBackground(c4);
        q02Var.setPadding(hl.M(11.0f), hl.M(9.0f), hl.M(11.0f), hl.M(9.0f));
        in inVar3 = new in(context, false, false, false);
        this.u1 = inVar3;
        inVar3.setScaleProperty(0.6f);
        inVar3.setVisibility(8);
        inVar3.setTextSize(hl.M(15.0f));
        vsb.U(inVar3, i7, trbVar);
        inVar3.setTypeface(hl.o());
        inVar3.setGravity(17);
        inVar3.setAllowCancel(true);
        q02Var.addView(inVar3, rwe.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView5 = new ImageView(context);
        imageView5.setScaleType(scaleType);
        imageView5.setImageResource(R.drawable.menu_link_below);
        vsb.s(imageView5, xrb.Oe, trbVar, mode2);
        w02Var.addView(imageView5, rwe.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        final byte b10 = 3;
        imageView5.setOnClickListener(new View.OnClickListener(this) { // from class: d02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o22 o22Var;
                byte b22 = b10;
                s12 s12Var = this.b;
                switch (b22) {
                    case 0:
                        s12Var.K1(s12Var.v2 != s12Var.k2);
                        break;
                    case 1:
                        long j = s12Var.T2;
                        if (j < 0 && (o22Var = (o22) s12Var.u2.get(-j)) != null) {
                            rv0 webViewContainer = o22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 2:
                        boolean z4 = s12Var.W1;
                        if (!z4) {
                            s12Var.r1(!z4, true);
                            break;
                        }
                        break;
                    case 3:
                        boolean z5 = s12Var.W1;
                        if (z5) {
                            s12Var.r1(!z5, true);
                            break;
                        }
                        break;
                    case 4:
                        s12Var.j1();
                        break;
                    case 5:
                        s12Var.X2.U(null, null);
                        break;
                    case 6:
                        if (s12Var.d2 != null) {
                            boolean T = ChatAttachAlertPhotoLayout.T();
                            boolean z6 = !T;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = s12Var.d2;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof uq6) {
                                        uq6 uq6Var = (uq6) entry.getValue();
                                        if (uq6Var.d()) {
                                            uq6Var.O = Boolean.valueOf(T);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.F.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.F.getChildAt(i62);
                                                if (childAt instanceof ib8) {
                                                    ib8 ib8Var = (ib8) childAt;
                                                    if (ib8Var.getPhotoEntry() == uq6Var) {
                                                        ib8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                qia.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.z0();
                            }
                            s12Var.J1(true);
                            r7 r7Var32 = s12Var.Z2;
                            ni5 ni5Var = s12Var.a3;
                            if (ni5Var != null) {
                                ni5Var.f(true);
                            }
                            ni5 ni5Var2 = new ni5(s12Var.getContext(), 1);
                            s12Var.a3 = ni5Var2;
                            ni5Var2.u(hl.T2(xd6.M0(!T ? 2131748578 : 2131748579, null)));
                            s12Var.a3.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
                            s12Var.a3.p(1.0f, -((s12Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - hl.M(14.0f)));
                            s12Var.a3.setTranslationY(s12Var.X2.getTranslationY());
                            ni5 ni5Var3 = s12Var.a3;
                            ni5Var3.r0 = new gy1(s12Var, ni5Var2, (byte) 4);
                            s12Var.b.addView(ni5Var3, rwe.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.a3.w();
                            break;
                        }
                        break;
                    case 7:
                        k12 k12Var = s12Var.v2;
                        if (k12Var != null) {
                            k12Var.w(40);
                            break;
                        }
                        break;
                    default:
                        s12Var.h3.U(null, null);
                        break;
                }
            }
        });
        ImageView imageView6 = new ImageView(context);
        this.x1 = imageView6;
        hc hcVar2 = new hc(context);
        this.y1 = hcVar2;
        imageView6.setImageDrawable(hcVar2);
        imageView6.setScaleType(scaleType);
        vsb.s(imageView6, i8, trbVar, mode);
        hf0 f06 = xrb.f0(xrb.v0(i9, this.J0), 1, hl.M(16.0f));
        rsb M11 = vsb.M(i9);
        imageView6.setBackground(f06);
        vsb.j(imageView6, f06, null, M11, trbVar);
        q02Var.addView(imageView6, rwe.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView6.setContentDescription(xd6.M0(2131755003, null));
        c3f.a(imageView6);
        final byte b11 = 1;
        imageView6.setOnClickListener(new View.OnClickListener(this) { // from class: f02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b62 = b11;
                trb trbVar2 = trbVar;
                final s12 s12Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c42 = 1;
                char c22 = 1;
                switch (b62) {
                    case 0:
                        u02 u02Var2 = s12Var.B2;
                        if (u02Var2 != null) {
                            ef7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(s12Var.getContext(), trbVar2);
                            b1Var.q1(u02Var2.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            b1Var.e2 = new ngc() { // from class: g02
                                @Override // ngc
                                public final void a(Object obj) {
                                    byte b72 = objArr3;
                                    s12 s12Var2 = s12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b72) {
                                        case 0:
                                            u02 u02Var22 = s12Var2.B2;
                                            u02Var22.setText(charSequence);
                                            u02Var22.w(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            w02 w02Var2 = s12Var2.M2;
                                            w02Var2.setText(charSequence);
                                            w02Var2.w(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.o1(s12Var.T1, s12Var.E3 != null, new h02(s12Var, objArr == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    case 1:
                        w02 w02Var2 = s12Var.M2;
                        if (w02Var2 != null) {
                            ef7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(s12Var.getContext(), trbVar2);
                            b1Var2.q1(w02Var2.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            b1Var2.e2 = new ngc() { // from class: g02
                                @Override // ngc
                                public final void a(Object obj) {
                                    byte b72 = c32;
                                    s12 s12Var2 = s12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b72) {
                                        case 0:
                                            u02 u02Var22 = s12Var2.B2;
                                            u02Var22.setText(charSequence);
                                            u02Var22.w(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            w02 w02Var22 = s12Var2.M2;
                                            w02Var22.setText(charSequence);
                                            w02Var22.w(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.o1(s12Var.T1, s12Var.E3 != null, new h02(s12Var, c42 == true ? 1 : 0));
                            b1Var2.show();
                            break;
                        }
                        break;
                    default:
                        s12Var.h3.U(null, null);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = s12Var.Z1;
                        r0.T1(null, eVar2, trbVar2);
                        PhotoViewer.r0().U1(s12Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i62 = s12Var.P3;
                        boolean z4 = s12Var.Q3;
                        r02.h = i62;
                        r02.n = z4;
                        if (!s12Var.W3.J()) {
                            hl.u1(eVar2.getFragmentView().findFocus());
                            hl.u1(s12Var.c.findFocus());
                        }
                        File w = zbb.w(s12Var.G3, "webp");
                        Point point = hl.q;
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
                            ed4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        uq6 uq6Var = new uq6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(uq6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new j12(s12Var, uq6Var), eVar2 instanceof cv1 ? (cv1) eVar2 : null);
                        if (s12Var.A1) {
                            PhotoViewer.r0().U(null, null, true, s12Var.D1);
                            break;
                        }
                        break;
                }
            }
        });
        imageView6.setVisibility(8);
        imageView6.setAlpha(0.0f);
        imageView6.setScaleX(0.6f);
        imageView6.setScaleY(0.6f);
        p02 p02Var4 = new p02(this, context, (byte) 3);
        this.E2 = p02Var4;
        p02Var4.setFocusable(true);
        p02Var4.setFocusableInTouchMode(true);
        p02Var4.setVisibility(4);
        p02Var4.setScaleX(0.2f);
        p02Var4.setScaleY(0.2f);
        p02Var4.setAlpha(0.0f);
        p02Var4.setClipChildren(false);
        p02Var4.setClipToPadding(false);
        this.b.addView(p02Var4, rwe.e(lq7.u1, 50, 85));
        z02 z02Var = new z02(this, trbVar, context);
        this.F2 = z02Var;
        z02Var.setImportantForAccessibility(2);
        p02Var4.addView(z02Var, rwe.e(-1, -1, lq7.D1));
        z02Var.setTranslationX(this.u0);
        int M12 = hl.M(52.0f);
        int M13 = hl.M(38.0f);
        z02Var.L = M12;
        z02Var.M = M13;
        float M14 = hl.M(7.0f);
        float M15 = hl.M(6.0f);
        z02Var.P = M14;
        z02Var.Q = M15;
        z02Var.t0 = true;
        final byte b12 = 4;
        z02Var.setOnClickListener(new View.OnClickListener(this) { // from class: d02
            public final /* synthetic */ s12 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o22 o22Var;
                byte b22 = b12;
                s12 s12Var = this.b;
                switch (b22) {
                    case 0:
                        s12Var.K1(s12Var.v2 != s12Var.k2);
                        break;
                    case 1:
                        long j = s12Var.T2;
                        if (j < 0 && (o22Var = (o22) s12Var.u2.get(-j)) != null) {
                            rv0 webViewContainer = o22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 2:
                        boolean z4 = s12Var.W1;
                        if (!z4) {
                            s12Var.r1(!z4, true);
                            break;
                        }
                        break;
                    case 3:
                        boolean z5 = s12Var.W1;
                        if (z5) {
                            s12Var.r1(!z5, true);
                            break;
                        }
                        break;
                    case 4:
                        s12Var.j1();
                        break;
                    case 5:
                        s12Var.X2.U(null, null);
                        break;
                    case 6:
                        if (s12Var.d2 != null) {
                            boolean T = ChatAttachAlertPhotoLayout.T();
                            boolean z6 = !T;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = s12Var.d2;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof uq6) {
                                        uq6 uq6Var = (uq6) entry.getValue();
                                        if (uq6Var.d()) {
                                            uq6Var.O = Boolean.valueOf(T);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.F.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.F.getChildAt(i62);
                                                if (childAt instanceof ib8) {
                                                    ib8 ib8Var = (ib8) childAt;
                                                    if (ib8Var.getPhotoEntry() == uq6Var) {
                                                        ib8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                qia.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.z0();
                            }
                            s12Var.J1(true);
                            r7 r7Var32 = s12Var.Z2;
                            ni5 ni5Var = s12Var.a3;
                            if (ni5Var != null) {
                                ni5Var.f(true);
                            }
                            ni5 ni5Var2 = new ni5(s12Var.getContext(), 1);
                            s12Var.a3 = ni5Var2;
                            ni5Var2.u(hl.T2(xd6.M0(!T ? 2131748578 : 2131748579, null)));
                            s12Var.a3.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
                            s12Var.a3.p(1.0f, -((s12Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - hl.M(14.0f)));
                            s12Var.a3.setTranslationY(s12Var.X2.getTranslationY());
                            ni5 ni5Var3 = s12Var.a3;
                            ni5Var3.r0 = new gy1(s12Var, ni5Var2, (byte) 4);
                            s12Var.b.addView(ni5Var3, rwe.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.a3.w();
                            break;
                        }
                        break;
                    case 7:
                        k12 k12Var = s12Var.v2;
                        if (k12Var != null) {
                            k12Var.w(40);
                            break;
                        }
                        break;
                    default:
                        s12Var.h3.U(null, null);
                        break;
                }
            }
        });
        z02Var.setOnLongClickListener(new cm1(this, context, trbVar, eVar, (byte) 1));
        textPaint.setTextSize(hl.M(12.0f));
        textPaint.setTypeface(hl.o());
        s02 s02Var2 = new s02(this, context, (byte) 1);
        s02Var2.setAlpha(0.0f);
        s02Var2.setScaleX(0.2f);
        s02Var2.setScaleY(0.2f);
        if (z) {
            I0();
            i = -1;
            this.G0 = -1;
        } else {
            i = -1;
        }
        chatAttachAlertPhotoLayout.F.getFastScroll().a(ll0Var3, cyd.n(trbVar));
        k28 k28Var = new k28(context);
        this.M1 = k28Var;
        this.b.addView(k28Var, rwe.c(-1.0f, i));
        ol0 ol0Var = new ol0(trbVar);
        ol0Var.e = new a02(this, (byte) 4);
        ol0Var.c = new a02(this, (byte) 5);
        ol0Var.d = new a02(this, (byte) 6);
        ol0Var.b = new a02(this, (byte) 7);
        float O = hl.O(3.3333333f);
        float O2 = hl.O(0.6666667f);
        ol0Var.n = O;
        ol0Var.r = O2;
        float O3 = hl.O(1.0f);
        float O4 = hl.O(0.6666667f);
        ol0Var.f = O3;
        ol0Var.h = O4;
        x10Var.P(ll0Var3, ol0Var, false);
        me9Var.h(1L, false);
        this.X0.i(this.b);
        n05 n05Var2 = this.X0;
        n05Var2.a = new a02(this, (byte) 8);
        n05Var2.d = new y05(hl.M(48.0f));
    }

    public static boolean c1(TLRPC.User user) {
        return (user == null || jfc.D(user) || jfc.v(user) || jfc.z(user) || jfc.C(user.id) || jfc.B(user) || jfc.u(user) || user.id == 489000 || ef7.K2(user)) ? false : true;
    }

    public static void o1(k12 k12Var) {
        if (k12Var != null) {
            int i = vsb.b;
            Object tag = k12Var.getTag(R.id.theme_generation);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            k12Var.setTag(R.id.theme_generation, Integer.valueOf(i));
            try {
                vsb.c0(k12Var, true);
                k12Var.d();
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    public final boolean A1(boolean z, boolean z2) {
        float f;
        int i;
        k12 k12Var;
        x10 x10Var;
        this.m1.a(z, true);
        p02 p02Var = this.A2;
        if (z == (p02Var.getTag() != null)) {
            return false;
        }
        AnimatorSet animatorSet = this.J2;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        p02Var.setTag(z ? 1 : null);
        u02 u02Var = this.B2;
        if (u02Var.getEditText().isFocused()) {
            hl.u1(u02Var.getEditText());
        }
        u02Var.k(true);
        this.M2.k(true);
        p02 p02Var2 = this.u3;
        p02 p02Var3 = this.E2;
        if (z) {
            if (!this.H1) {
                p02Var.setVisibility(0);
            }
            p02Var3.setVisibility(0);
        } else if (this.P2) {
            p02Var2.setVisibility(0);
        }
        k12 k12Var2 = this.v2;
        boolean z3 = (k12Var2 == this.d2 || k12Var2 == this.k2) && this.W1;
        x10 x10Var2 = this.U2;
        q02 q02Var = this.L2;
        t02 t02Var = this.z2;
        z02 z02Var = this.F2;
        if (z2) {
            this.J2 = new AnimatorSet();
            if (z3) {
                q02Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(p02Var, (Property<p02, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(t02Var, (Property<t02, Float>) property, (!z || z3) ? 0.0f : 1.0f));
            if (!z || z3) {
                x10Var = x10Var2;
            } else {
                t02Var.setVisibility(0);
                x10Var = x10Var2;
                arrayList.add(ObjectAnimator.ofFloat(t02Var, (Property<t02, Float>) View.TRANSLATION_Y, 0.0f));
            }
            arrayList.add(ObjectAnimator.ofFloat(q02Var, (Property<q02, Float>) property, (z && z3) ? 1.0f : 0.0f));
            Property property2 = View.SCALE_X;
            arrayList.add(ObjectAnimator.ofFloat(p02Var3, (Property<p02, Float>) property2, z ? 1.0f : 0.2f));
            Property property3 = View.SCALE_Y;
            arrayList.add(ObjectAnimator.ofFloat(p02Var3, (Property<p02, Float>) property3, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(p02Var3, (Property<p02, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(z02Var, (Property<z02, Float>) property2, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(z02Var, (Property<z02, Float>) property3, z ? 1.0f : 0.2f));
            if (x10Var.getTag() != null) {
                arrayList.add(ObjectAnimator.ofFloat(p02Var, (Property<p02, Float>) View.TRANSLATION_Y, z ? 0.0f : hl.M(48.0f)));
            } else if (this.P2) {
                arrayList.add(ObjectAnimator.ofFloat(p02Var2, (Property<p02, Float>) View.TRANSLATION_Y, z ? hl.M(36.0f) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(p02Var2, (Property<p02, Float>) property, z ? 0.0f : 1.0f));
            }
            if (z3) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new b02(this, (byte) 5));
                arrayList.add(ofFloat);
            }
            this.J2.playTogether(arrayList);
            this.J2.setInterpolator(new DecelerateInterpolator());
            this.J2.setDuration(180L);
            this.J2.addListener(new y5(this, z, z3, (byte) 3));
            this.J2.start();
            i = 0;
        } else {
            p02Var.setAlpha(z ? 1.0f : 0.0f);
            t02Var.setAlpha((z && z3) ? 1.0f : 0.0f);
            if (!z || z3) {
                f = 0.0f;
                i = 0;
            } else {
                i = 0;
                t02Var.setVisibility(0);
                f = 0.0f;
                t02Var.setTranslationY(0.0f);
            }
            p02Var3.setScaleX(z ? 1.0f : 0.2f);
            p02Var3.setScaleY(z ? 1.0f : 0.2f);
            p02Var3.setAlpha(z ? 1.0f : f);
            q02Var.setVisibility((z && z3) ? i : 8);
            q02Var.setAlpha((z && z3) ? 1.0f : f);
            z02Var.setScaleX(z ? 1.0f : 0.2f);
            z02Var.setScaleY(z ? 1.0f : 0.2f);
            if (x10Var2.getTag() != null) {
                p02Var.setTranslationY(z ? f : hl.M(48.0f));
            } else if (this.P2 && ((k12Var = this.v2) == null || k12Var.M())) {
                p02Var2.setTranslationY(z ? hl.M(84.0f) : f);
            }
            if (!z) {
                p02Var.setVisibility(4);
                p02Var3.setVisibility(4);
            }
            if (z3) {
                M1();
            }
        }
        if (z) {
            i = Math.max(1, this.v2.getSelectedItemsCount());
        }
        z02Var.g(i, z2);
        z02Var.i(S0() + this.v2.getSelectedItemsCount(), this.E3 != null ? 0L : ef7.s1(this.G3).M1(W0()), true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) u02Var.getLayoutParams();
        int max = Math.max(hl.M(48.0f), z02Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            u02Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        int i2;
        if (i == 0) {
            O0();
            K0();
            return;
        }
        int i3 = 1;
        if (i == 2) {
            K0();
            h72 h72Var = this.g2;
            if (h72Var != null) {
                if (this.w2 == h72Var) {
                    i2 = 1;
                } else if (this.v2 == h72Var) {
                    i2 = 0;
                }
                L1(i2);
            }
            h72 h72Var2 = this.h2;
            if (h72Var2 != null) {
                if (this.w2 != h72Var2) {
                    if (this.v2 != h72Var2) {
                        return;
                    } else {
                        i3 = 0;
                    }
                }
                L1(i3);
                return;
            }
            return;
        }
        if (i == 1) {
            K0();
            return;
        }
        if (i == 3) {
            N0();
            return;
        }
        if (i == 4) {
            N0();
            return;
        }
        if (i == 5) {
            N0();
            z02 z02Var = this.F2;
            if (z02Var != null) {
                z02Var.setEphemeralFactor(f);
                z02Var.setSameWidthFactor(f);
            }
        }
    }

    @Override // nx0
    public final boolean B0() {
        k12 k12Var = this.v2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
        return k12Var == chatAttachAlertPhotoLayout && chatAttachAlertPhotoLayout.p1;
    }

    public final void B1(k12 k12Var) {
        long j = this.T2;
        d82 d82Var = this.N1;
        if (k12Var == d82Var) {
            j = d82Var.s;
        } else if (k12Var == this.d2) {
            j = 1;
        } else if (k12Var == this.f2) {
            j = 3;
        } else if (k12Var == this.j2) {
            j = 4;
        } else if (k12Var == this.e2) {
            j = 5;
        } else if (k12Var == this.i2) {
            j = 6;
        } else if (k12Var == this.g2) {
            j = 9;
        } else if (k12Var == this.l2) {
            j = 10;
        } else if (k12Var == this.m2) {
            j = 11;
        } else if (k12Var == this.h2) {
            j = 12;
        } else if (k12Var == this.n2) {
            j = 14;
        } else if (k12Var == this.o2) {
            j = 13;
        } else if (k12Var == this.p2) {
            j = 16;
        } else if (k12Var == this.q2) {
            j = 17;
        }
        C1(k12Var, j, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C1(k12 k12Var, long j, boolean z) {
        x52 x52Var;
        x52 x52Var2;
        r02 r02Var;
        if (this.q3 == null && this.J2 == null) {
            k12 k12Var2 = this.v2;
            if (k12Var2 == k12Var) {
                k12Var2.J();
                return;
            }
            int i = 0;
            if (k12Var == this.h2 && !wec.h(this.G3).p()) {
                new io8(this.Z1, 39, false).show();
                return;
            }
            this.p1.a(j == 1, z);
            this.r1.h(Long.valueOf(j), z);
            this.A3 = false;
            this.y3 = false;
            this.C3 = 0.0f;
            this.B3.setVisibility(8);
            RadialProgressView radialProgressView = this.z3;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            p02 p02Var = this.u3;
            p02Var.setAlpha(1.0f);
            p02Var.setTranslationY(this.C3);
            int i2 = 0;
            while (true) {
                LongSparseArray longSparseArray = this.u2;
                if (i2 >= longSparseArray.size()) {
                    break;
                }
                ((o22) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
                i2++;
            }
            this.T2 = j;
            r02 r02Var2 = this.v3;
            int childCount = r02Var2.getChildCount();
            int i3 = 0;
            while (i3 < childCount) {
                View childAt = r02Var2.getChildAt(i3);
                if (childAt instanceof m12) {
                    m12 m12Var = (m12) childAt;
                    r02Var = r02Var2;
                    m12Var.a.f(((long) m12Var.b) == m12Var.c.T2, true);
                } else {
                    r02Var = r02Var2;
                    if (childAt instanceof l12) {
                        ((l12) childAt).a(true);
                    }
                }
                i3++;
                r02Var2 = r02Var;
            }
            int firstOffset = (this.v2.getFirstOffset() - hl.M(11.0f)) - this.Y3[0];
            this.w2 = k12Var;
            L0(k12Var);
            int i4 = this.w2.j() != 0 ? 0 : 4;
            x10 x10Var = this.U2;
            x10Var.setVisibility(i4);
            if (x10Var.o0) {
                x10Var.o(true);
            }
            this.v2.u();
            k12 k12Var3 = this.w2;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
            if (k12Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            this.w2.H(this.v2);
            this.w2.setVisibility(0);
            if (k12Var.getParent() != null) {
                this.b.removeView(this.w2);
            }
            int indexOfChild = this.b.indexOfChild(this.v2);
            if (this.w2.getParent() != this.b) {
                o1(this.w2);
                ViewGroup viewGroup = this.b;
                k12 k12Var4 = this.w2;
                if (k12Var4 != this.i2) {
                    indexOfChild++;
                }
                viewGroup.addView(k12Var4, indexOfChild, rwe.c(-1.0f, -1));
            }
            vq0 vq0Var = new vq0(this, (byte) 6);
            k12 k12Var5 = this.v2;
            boolean z2 = k12Var5 instanceof j62;
            d12 d12Var = this.Y1;
            if (z2 || (this.w2 instanceof j62)) {
                int max = Math.max(this.w2.getWidth(), this.v2.getWidth());
                k12 k12Var6 = this.w2;
                if (k12Var6 instanceof j62) {
                    k12Var6.setTranslationX(max);
                    k12 k12Var7 = this.v2;
                    if ((k12Var7 instanceof ChatAttachAlertPhotoLayout) && (x52Var2 = ((ChatAttachAlertPhotoLayout) k12Var7).Q) != null) {
                        x52Var2.setVisibility(4);
                    }
                } else {
                    this.v2.setTranslationX(-max);
                    k12 k12Var8 = this.w2;
                    if (k12Var8 == chatAttachAlertPhotoLayout && (x52Var = ((ChatAttachAlertPhotoLayout) k12Var8).Q) != null) {
                        x52Var.setVisibility(0);
                    }
                }
                this.w2.setAlpha(1.0f);
                this.v2.setAlpha(1.0f);
                if (z) {
                    k12 k12Var9 = this.v2;
                    d12Var.getClass();
                    d12Var.b(k12Var9, 0.0f);
                    hl.d3(new qn1(this, k12Var, vq0Var, (byte) 15));
                } else {
                    Object[] objArr = this.w2.getCurrentItemTop() <= k12Var.getButtonsHideOffset();
                    this.v2.v(1.0f);
                    this.w2.v(1.0f);
                    this.v2.m(this.i4);
                    this.w2.m(this.i4);
                    this.b.invalidate();
                    this.X0.g();
                    k12 k12Var10 = this.v2;
                    d12Var.getClass();
                    d12Var.b(k12Var10, 1.0f);
                    x10Var.setTag(objArr != false ? 1 : null);
                    vq0Var.run();
                }
            } else if (z) {
                AnimatorSet animatorSet = new AnimatorSet();
                this.w2.setAlpha(0.0f);
                this.w2.setTranslationY(hl.M(78.0f));
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.v2, (Property<k12, Float>) View.TRANSLATION_Y, hl.M(78.0f) + firstOffset), ObjectAnimator.ofFloat(this.v2, d12Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(x10Var, (Property<x10, Float>) View.ALPHA, x10Var.getAlpha(), 0.0f));
                animatorSet.setDuration(180L);
                animatorSet.setInterpolator(v43.f);
                animatorSet.addListener(new a12(this, firstOffset, vq0Var, null == true ? 1 : 0));
                this.q3 = animatorSet;
                k12 k12Var11 = this.v2;
                d12Var.getClass();
                d12Var.b(k12Var11, 0.0f);
                animatorSet.start();
            } else {
                k12Var5.setAlpha(0.0f);
                vq0Var.run();
                L1(0);
                this.b.invalidate();
            }
            if (this.j4 && !(k12Var instanceof o22)) {
                this.j4 = false;
                x10Var.updateColors();
                x10Var.invalidate();
                e1();
            }
            if (j == 1 || j == 6 || j == 17 || (k12Var instanceof o22)) {
                i = hl.M(46.0f);
            } else if (j == 4) {
                i = hl.M(84.0f);
            }
            x10Var.setForcedMenuWidth(i);
        }
    }

    @Override // nx0
    public final boolean D() {
        return false;
    }

    public final void D1(boolean z, Boolean bool) {
        s12 s12Var;
        if (this.g2 == null) {
            s12Var = this;
            h72 h72Var = new h72(s12Var, getContext(), false, this.J0, bool);
            s12Var.g2 = h72Var;
            s12Var.t2[1] = h72Var;
            h72Var.setDelegate(new a02(s12Var, (byte) 16));
        } else {
            s12Var = this;
        }
        s12Var.C1(s12Var.g2, 9L, z);
    }

    @Override // nx0
    public final boolean E() {
        return this.v2.b();
    }

    public final void E1(boolean z, boolean z2) {
        Integer num;
        k12 k12Var;
        this.n1.a(z, z2);
        x10 x10Var = this.U2;
        Object tag = x10Var.getTag();
        if (z) {
            if (tag != null) {
                return;
            } else {
                num = 1;
            }
        } else if (tag == null) {
            return;
        } else {
            num = null;
        }
        x10Var.setTag(num);
        AnimatorSet animatorSet = this.V2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.V2 = null;
        }
        boolean z3 = (this.z1 || this.Q2 || (this.N2 == 0 && this.n3) || this.v2 != this.d2 || (!this.I3 && !this.J3)) ? false : true;
        if (this.v2 == this.N1) {
            z3 = false;
        }
        p02 p02Var = this.u3;
        r7 r7Var = this.X2;
        if (z) {
            if (z3) {
                r7Var.setVisibility(0);
                r7Var.setClickable(true);
            }
        } else if (this.P2 && this.A2.getTag() == null) {
            p02Var.setVisibility(0);
        }
        e eVar = this.Z1;
        if (eVar != null) {
            if (z) {
                hl.m3(this, fn2.h(xrb.v0(this.e4 ? xrb.kh : xrb.h5, this.J0)) > 0.699999988079071d);
            } else {
                hl.m3(this, eVar.isLightStatusBar());
            }
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.V2 = animatorSet2;
            animatorSet2.setDuration((long) (Math.abs((z ? 1.0f : 0.0f) - x10Var.getAlpha()) * 180.0f));
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x10Var, (Property<x10, Float>) property, z ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new b02(this, (byte) 2));
            arrayList.add(ofFloat);
            if (z3) {
                arrayList.add(ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property, z ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
                arrayList.add(ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
            }
            this.V2.playTogether(arrayList);
            this.V2.addListener(new y7((byte) 15, (Object) this, z));
            this.V2.setInterpolator(v43.h);
            this.V2.setDuration(380L);
            this.V2.start();
            return;
        }
        if (z && this.P2 && ((k12Var = this.v2) == null || k12Var.M())) {
            p02Var.setVisibility(4);
        }
        x10Var.setAlpha(z ? 1.0f : 0.0f);
        if (z3) {
            r7Var.setAlpha(z ? 1.0f : 0.0f);
            r7Var.setScaleX(z ? 1.0f : 0.6f);
            r7Var.setScaleY(z ? 1.0f : 0.6f);
        }
        if (z) {
            return;
        }
        r7 r7Var2 = this.b3;
        if (r7Var2 != null) {
            r7Var2.setVisibility(4);
        }
        if (this.N2 == 0 && this.n3) {
            return;
        }
        r7Var.setVisibility(4);
    }

    public final void F0() {
        if (V0().a.length() <= 0) {
            return;
        }
        this.v2.a(V0().getText());
    }

    public final void F1() {
        float alpha;
        int[] iArr = this.D2;
        u02 u02Var = this.B2;
        u02Var.getLocationOnScreen(iArr);
        if (this.B4 != null) {
            k12 k12Var = this.v2;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
            if ((k12Var == chatAttachAlertPhotoLayout || k12Var == this.k2) && this.W1) {
                q02 q02Var = this.L2;
                alpha = (q02Var.getAlpha() * q02Var.getMeasuredHeight()) + (q02Var.getY() - this.B4.getTop());
            } else {
                alpha = -u02Var.getHeight();
            }
            if (Math.abs(this.B4.getTranslationY() - alpha) > 0.5f) {
                this.B4.setTranslationY(alpha);
                this.B4.invalidate();
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.W();
                }
            }
        }
        O0();
    }

    @Override // nx0
    public final void G() {
        AnimatorSet animatorSet = this.A0;
        if (animatorSet != null) {
            animatorSet.cancel();
            pta ptaVar = this.m4;
            if (ptaVar != null) {
                ptaVar.d();
            }
            AnimatorSet animatorSet2 = this.n4;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.A0 = null;
            this.B0 = (byte) 0;
        }
    }

    public final boolean G0() {
        e eVar = this.Z1;
        return (eVar instanceof cv1) && ((cv1) eVar).U4();
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x0071, code lost:
    
        if (r14.n3 == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        if (r14.Q2 == false) goto L145;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G1(int i) {
        e eVar;
        boolean z;
        boolean z2;
        boolean z3;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        if (this.q3 == null) {
            int selectedItemsCount = this.v2.getSelectedItemsCount();
            z02 z02Var = this.F2;
            if (selectedItemsCount == 0) {
                z02Var.g(0, i != 0);
                A1(false, i != 0);
            } else {
                if (A1(true, i != 0) || i == 0) {
                    z02Var.g(selectedItemsCount, i != 0);
                    z02Var.a();
                } else {
                    z02Var.g(selectedItemsCount, true);
                    z02Var.a();
                }
            }
            this.v2.E(selectedItemsCount);
            J0(i != 0);
            if (this.v2 == this.d2 && (((z = (eVar = this.Z1) instanceof cv1)) || this.N2 != 0 || this.Q2)) {
                if (selectedItemsCount == 0) {
                    if (!this.n3) {
                        if (this.N2 == 0) {
                        }
                    }
                    this.n3 = (selectedItemsCount == 0 && this.N2 == 0 && !this.Q2) ? false : true;
                    AnimatorSet animatorSet = this.W2;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.W2 = null;
                    }
                    byte b = this.N2;
                    x10 x10Var = this.U2;
                    r7 r7Var = this.b3;
                    if (b != 0 && r7Var != null && x10Var.getTag() != null && z) {
                        cv1 cv1Var = (cv1) eVar;
                        if (!gd2.T(cv1Var.e) || (tL_chatBannedRights = cv1Var.e.banned_rights) == null || !tL_chatBannedRights.send_gifs) {
                            z2 = true;
                            z3 = this.n3;
                            p02 p02Var = this.f3;
                            r7 r7Var2 = this.X2;
                            if (!z3) {
                                if (this.N2 == 0 && !this.Q2) {
                                    r7Var2.setVisibility(0);
                                    r7Var2.setClickable(true);
                                }
                                p02Var.setVisibility(0);
                            } else if (x10Var.getTag() != null && r7Var != null) {
                                r7Var.setVisibility(0);
                            }
                            if (i != 0) {
                                if (x10Var.getTag() == null && this.N2 == 0 && !this.Q2) {
                                    r7Var2.setAlpha(this.n3 ? 1.0f : 0.0f);
                                    r7Var2.setScaleX(this.n3 ? 1.0f : 0.6f);
                                    r7Var2.setScaleY(this.n3 ? 1.0f : 0.6f);
                                }
                                p02Var.setAlpha(this.n3 ? 1.0f : 0.0f);
                                if (z2) {
                                    r7Var.setAlpha(this.n3 ? 0.0f : 1.0f);
                                }
                                if (this.n3 && r7Var != null) {
                                    r7Var.setVisibility(4);
                                }
                            } else {
                                this.W2 = new AnimatorSet();
                                ArrayList arrayList = new ArrayList();
                                if (x10Var.getTag() == null && this.N2 == 0 && !this.Q2) {
                                    arrayList.add(ObjectAnimator.ofFloat(r7Var2, (Property<r7, Float>) View.ALPHA, this.n3 ? 1.0f : 0.0f));
                                    arrayList.add(ObjectAnimator.ofFloat(r7Var2, (Property<r7, Float>) View.SCALE_X, this.n3 ? 1.0f : 0.6f));
                                    arrayList.add(ObjectAnimator.ofFloat(r7Var2, (Property<r7, Float>) View.SCALE_Y, this.n3 ? 1.0f : 0.6f));
                                }
                                Property property = View.ALPHA;
                                arrayList.add(ObjectAnimator.ofFloat(p02Var, (Property<p02, Float>) property, this.n3 ? 1.0f : 0.0f));
                                if (z2) {
                                    arrayList.add(ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property, this.n3 ? 0.0f : 1.0f));
                                }
                                this.W2.playTogether(arrayList);
                                this.W2.addListener(new lb1((Object) this, (byte) 13));
                                this.W2.setDuration(180L);
                                this.W2.start();
                            }
                        }
                    }
                    z2 = false;
                    z3 = this.n3;
                    p02 p02Var2 = this.f3;
                    r7 r7Var22 = this.X2;
                    if (!z3) {
                    }
                    if (i != 0) {
                    }
                }
            }
            J1(i != 0);
            a77 a77Var = this.E3;
            long M1 = (a77Var == null || a77Var.o5()) ? ef7.s1(this.G3).M1(W0()) : 0L;
            k12 k12Var = this.v2;
            z02Var.i(S0() + (k12Var != null ? k12Var.getSelectedItemsCount() : 0), M1, true);
            u02 u02Var = this.B2;
            if (u02Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) u02Var.getLayoutParams();
                int max = Math.max(hl.M(48.0f), z02Var.l());
                if (marginLayoutParams.rightMargin != max) {
                    marginLayoutParams.rightMargin = max;
                    u02Var.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    @Override // nx0
    public void H() {
        q12 q12Var = this.W3;
        if (q12Var != null) {
            q12Var.b1(new vq0(this, (byte) 4));
        } else {
            p1();
        }
    }

    public final boolean H0(CharSequence charSequence) {
        e eVar = this.Z1;
        if (!(eVar instanceof cv1)) {
            return false;
        }
        return ChatActivityEnterView.N(this.G3, ((cv1) eVar).a(), eVar, charSequence);
    }

    public final void H1() {
        float f;
        k12 k12Var = this.v2;
        boolean i = k12Var == null ? false : k12Var.i();
        t8 t8Var = this.c3;
        t8Var.setEnabled(i);
        k12 k12Var2 = this.v2;
        if (k12Var2 != null) {
            f = ((k12Var2.i() ? 1.0f : 0.5f) * (this.w2 == null ? 1.0f : this.X1)) + 0.0f;
        } else {
            f = 0.0f;
        }
        k12 k12Var3 = this.w2;
        if (k12Var3 != null) {
            f = se4.A(1.0f, this.X1, k12Var3.i() ? 1.0f : 0.5f, f);
        }
        this.d3 = f;
        if (t8Var != null) {
            float f2 = f * this.e3;
            t8Var.setAlpha(f2);
            t8Var.setVisibility(f2 <= 0.0f ? 4 : 0);
        }
    }

    @Override // nx0
    public final void I(int i) {
        super.I(i);
        this.v2.r(i);
    }

    public final void I0() {
        r02 r02Var = this.v3;
        if (r02Var == null) {
            return;
        }
        int childCount = r02Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            r02Var.getChildAt(i);
        }
        boolean z = this.e4;
        vsb.X(this.g3, z ? xrb.Yg : xrb.j5, this.J0);
        vsb.X(this.l3, z ? xrb.Yg : xrb.j5, this.J0);
        vsb.X(this.c3, xrb.Ji, this.J0);
        int v0 = xrb.v0(z ? xrb.Yg : xrb.j5, this.J0);
        boolean z2 = (this.q4 && v0 == this.p4) ? false : true;
        this.q4 = true;
        this.p4 = v0;
        r7 r7Var = this.X2;
        if (z2) {
            r7Var.setIconColor(v0);
        }
        xrb.A1(xrb.v0(z ? xrb.Zg : xrb.I5, this.J0), r7Var.getBackground());
        int i2 = xrb.E8;
        r7Var.O(xrb.v0(i2, this.J0), false);
        r7Var.O(xrb.v0(i2, this.J0), true);
        r7Var.I(xrb.v0(xrb.G8, this.J0));
        r7 r7Var2 = this.Z2;
        if (r7Var2 != null && z2) {
            r7Var2.setIconColor(v0);
        }
        r7 r7Var3 = this.b3;
        if (r7Var3 != null) {
            if (z2) {
                r7Var3.setIconColor(v0);
            }
            xrb.A1(xrb.v0(z ? xrb.Zg : xrb.I5, this.J0), r7Var3.getBackground());
        }
        u02 u02Var = this.B2;
        trb trbVar = u02Var.N;
        qu3 qu3Var = u02Var.a;
        int i3 = u02Var.M;
        if (i3 == 0) {
            qu3Var.setHintTextColor(xrb.v0(xrb.H6, trbVar));
            int i4 = xrb.G6;
            qu3Var.setCursorColor(xrb.v0(i4, trbVar));
            qu3Var.setTextColor(xrb.v0(i4, trbVar));
        } else if (i3 == 2 || i3 == 3) {
            qu3Var.setHintTextColor(-1929379841);
            qu3Var.setTextColor(-1);
            qu3Var.setCursorColor(-1);
            qu3Var.setHandlesColor(-1);
            qu3Var.setHighlightColor(822083583);
            qu3Var.E = -1;
        } else {
            qu3Var.setHintTextColor(xrb.v0(xrb.t5, trbVar));
            qu3Var.setTextColor(xrb.v0(xrb.j5, trbVar));
        }
        u02Var.c.setColorFilter(new PorterDuffColorFilter(xrb.v0(xrb.Oe, trbVar), PorterDuff.Mode.MULTIPLY));
        ru3 ru3Var = u02Var.d;
        if (ru3Var != null) {
            ru3Var.updateColors();
        }
        vsb.l(r02Var, 21, xrb.A5, this.J0);
        int i5 = z ? xrb.Yg : xrb.j5;
        trb trbVar2 = this.J0;
        x10 x10Var = this.U2;
        vsb.l(x10Var, 1, i5, trbVar2);
        vsb.l(x10Var, 3, z ? xrb.Zg : xrb.I5, this.J0);
        vsb.l(x10Var, 5, z ? xrb.Yg : xrb.j5, this.J0);
        int Z0 = Z0(false);
        xrb.A1(Z0, this.s0);
        g15 g15Var = this.D4;
        if (g15Var.b != Z0) {
            g15Var.a(Z0);
            mz1 mz1Var = this.s3;
            if (mz1Var != null) {
                mz1Var.invalidate();
            }
            s02 s02Var = this.t3;
            if (s02Var != null) {
                s02Var.invalidate();
            }
        }
        this.b.invalidate();
        int i6 = 0;
        while (true) {
            k12[] k12VarArr = this.t2;
            if (i6 >= k12VarArr.length) {
                break;
            }
            k12 k12Var = k12VarArr[i6];
            if (k12Var != null) {
                k12Var.d();
            }
            i6++;
        }
        if (Build.VERSION.SDK_INT < 30) {
            L(xrb.h5);
            return;
        }
        this.G0 = -1;
        this.H0 = xrb.v0(xrb.i5, this.J0);
        hl.p3(this, xrb.v0(xrb.h5, this.J0), false, null);
        hl.j3(this, ((double) hl.B(this.H0)) > 0.721d);
    }

    public final void I1(k12 k12Var, int i) {
        if (k12Var != null) {
            gr3 gr3Var = this.C4;
            if (gr3Var != null && Build.VERSION.SDK_INT >= 31) {
                gr3Var.f(0.0f, i);
            }
            int currentItemTop = k12Var.getCurrentItemTop();
            if (currentItemTop != Integer.MAX_VALUE) {
                boolean z = false;
                boolean z2 = k12Var == this.v2 && currentItemTop <= k12Var.getButtonsHideOffset();
                this.L1 = z2;
                if (k12Var == this.v2) {
                    E1(z2, true);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) k12Var.getLayoutParams();
                int A = b00.A(11.0f, layoutParams == null ? 0 : layoutParams.topMargin, currentItemTop);
                k12 k12Var2 = this.v2;
                int i2 = k12Var2 == k12Var ? 0 : 1;
                if ((k12Var2 instanceof j62) || (this.w2 instanceof j62)) {
                    Object obj = this.q3;
                    if ((obj instanceof pta) && ((pta) obj).f) {
                        z = true;
                    }
                }
                int[] iArr = this.Y3;
                int i3 = iArr[i2];
                if (i3 == A && !z) {
                    if (i != 0) {
                        this.Z3 = i3;
                    }
                } else {
                    this.Z3 = i3;
                    iArr[i2] = A;
                    L1(i2);
                    this.b.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r2.getSelectedItemsCount() > 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (a77.c3(r0.k) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0(boolean z) {
        boolean z2;
        e eVar = this.Z1;
        if (eVar == null || !(eVar instanceof cv1)) {
            return;
        }
        cv1 cv1Var = (cv1) eVar;
        vu3 vu3Var = this.W1 ? this.M2 : this.B2;
        String obj = vu3Var != null ? vu3Var.getText().toString() : null;
        if (this.E3 == null) {
            k12 k12Var = this.v2;
            z2 = true;
            if (k12Var != null) {
            }
            if (a54.g(this.G3).e(obj, cv1Var.w8) <= 0) {
                a77 a77Var = cv1Var.F5;
                if (a77Var != null) {
                }
            }
            this.q1.a(z2, z);
            if (z2 || !b1()) {
            }
            r1(false, z);
            return;
        }
        z2 = false;
        this.q1.a(z2, z);
        if (z2) {
        }
    }

    public final void J1(boolean z) {
        yj7 yj7Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
        if (chatAttachAlertPhotoLayout == null || (yj7Var = this.Y2) == null) {
            return;
        }
        boolean z2 = this.n3 && this.c2 && this.v2 == chatAttachAlertPhotoLayout && ChatAttachAlertPhotoLayout.f0();
        boolean z3 = !ChatAttachAlertPhotoLayout.T();
        yj7Var.e = z3;
        if (!z) {
            yj7Var.f.a(z3);
        }
        yj7Var.invalidateSelf();
        r7 r7Var = this.Z2;
        if (z && this.n3) {
            r7Var.setVisibility(0);
            r7Var.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setDuration(320L).setInterpolator(v43.h).withEndAction(new k02(this, z2, r4)).start();
        } else {
            r7Var.setVisibility(z2 ? (byte) 0 : (byte) 8);
            r7Var.setAlpha(z2 ? 1.0f : 0.0f);
            r7Var.setScaleX(z2 ? 1.0f : 0.6f);
            r7Var.setScaleY(z2 ? 1.0f : 0.6f);
        }
    }

    public final void K0() {
        float f = this.m1.e;
        this.t3.setTranslationY(hl.M(48.0f) * Math.min(Math.min(1.0f, 1.0f - ((1.0f - f) * (1.0f - this.n1.e))), 1.0f - ((1.0f - this.l1.e) * f)));
    }

    public final void K1(boolean z) {
        k12 k12Var = this.d2;
        if (!z) {
            B1(k12Var);
            return;
        }
        if (this.G1) {
            if (this.k2 == null) {
                Context context = getContext();
                trb trbVar = this.s1;
                if (trbVar == null) {
                    trbVar = this.J0;
                }
                j62 j62Var = new j62(this, trbVar, context);
                j62Var.E = 0.0f;
                j62Var.F = 0.0f;
                j62Var.G = 0.0f;
                j62Var.H = 0.0f;
                j62Var.I = 0.0f;
                j62Var.J = 0.0f;
                j62Var.K = null;
                j62Var.L = false;
                j62Var.N = 0.0f;
                j62Var.R = false;
                j62Var.T = false;
                Point point = hl.q;
                j62Var.U = point.y > point.x;
                j62Var.n = trbVar;
                j62Var.f = true;
                j62Var.setWillNotDraw(false);
                s12 s12Var = j62Var.b;
                r6 t = s12Var.U2.t();
                TextView textView = new TextView(context);
                j62Var.y = textView;
                trb trbVar2 = j62Var.a;
                s52 s52Var = new s52(j62Var, context, t, trbVar2, (byte) 1);
                s12Var.U2.addView(s52Var, 0, rwe.d(-2, -1.0f, 51, hl.P1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                vsb.X(textView, xrb.j5, trbVar2);
                textView.setText(xd6.M0(2131753943, null));
                textView.setTypeface(hl.o());
                textView.setCompoundDrawablePadding(hl.M(4.0f));
                textView.setPadding(0, 0, hl.M(10.0f), 0);
                textView.setAlpha(0.0f);
                s52Var.addView(textView, rwe.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
                fu fuVar = new fu(j62Var, context, trbVar2, (byte) 10);
                j62Var.r = fuVar;
                fuVar.setAdapter(new jr(j62Var, (byte) 3));
                e76 e76Var = new e76(1, false);
                j62Var.s = e76Var;
                fuVar.setLayoutManager(e76Var);
                fuVar.setClipChildren(false);
                fuVar.setClipToPadding(false);
                fuVar.setOverScrollMode(2);
                fuVar.setVerticalScrollBarEnabled(false);
                i62 i62Var = new i62(j62Var, context);
                j62Var.w = i62Var;
                i62Var.setClipToPadding(true);
                i62Var.setClipChildren(true);
                j62Var.addView(fuVar, rwe.c(-1.0f, -1));
                j62Var.Q = s12Var.d2;
                i62Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j62Var.Q;
                i62Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                i62Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                i62Var.c();
                UndoView undoView = new UndoView(context, null, false, s12Var.s1);
                j62Var.x = undoView;
                undoView.setEnterOffsetMargin(hl.M(32.0f));
                j62Var.addView(undoView, rwe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                j62Var.O = context.getResources().getDrawable(R.drawable.play_mini_video);
                this.k2 = j62Var;
                j62Var.bringToFront();
            }
            k12 k12Var2 = this.v2;
            j62 j62Var2 = this.k2;
            if (k12Var2 != j62Var2) {
                k12Var = j62Var2;
            }
            B1(k12Var);
        }
    }

    public final void L0(k12 k12Var) {
        boolean e = k12Var.e();
        mz1 mz1Var = this.s3;
        if (mz1Var != null) {
            mz1Var.setFadeHeightBottom(e ? 0 : hl.M(48.0f));
        }
        s02 s02Var = this.t3;
        if (s02Var != null) {
            s02Var.setVisibility(e ? 4 : 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L1(int i) {
        int i2;
        float f;
        float f2;
        float f3;
        float f4;
        t8 t8Var;
        float max;
        int i3;
        k12 k12Var;
        float f5 = this.n1.e;
        k12 k12Var2 = i == 0 ? this.v2 : this.w2;
        if (k12Var2 == null || k12Var2.getVisibility() != 0) {
            return;
        }
        int Y0 = Y0(i);
        if (k12Var2 == this.g2 || k12Var2 == this.h2) {
            Typeface typeface = hl.a;
        } else {
            Typeface typeface2 = hl.a;
        }
        org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
        if (hl.P1()) {
            i2 = 16;
        } else {
            Point point = hl.q;
            i2 = point.x > point.y ? 6 : 12;
        }
        float alpha = this.U2.getAlpha();
        p02 p02Var = this.f3;
        float M = alpha != 0.0f ? 0.0f : hl.M((1.0f - p02Var.getAlpha()) * 26.0f);
        boolean z = this.n3;
        r7 r7Var = this.X2;
        q02 q02Var = this.L2;
        if (z && this.N2 == 0 && !this.Q2) {
            r7Var.setTranslationY(Math.max((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - hl.M(3.0f)) - hl.M(i2 + 37), ((Y0 - hl.M((i2 * f5) + 37.0f)) + M) - (q02Var.getAlpha() * q02Var.getMeasuredHeight())) + this.i4);
        } else {
            r7Var.setTranslationY(((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - hl.M(3.0f)) - hl.M(i2 + 37)) + this.i4);
        }
        r7 r7Var2 = this.Z2;
        if (r7Var2 != null) {
            r7Var2.setTranslationY(r7Var.getTranslationY());
        }
        ni5 ni5Var = this.a3;
        if (ni5Var != null) {
            ni5Var.setTranslationY(r7Var.getTranslationY());
        }
        float min = (this.z1 && this.p3 && (k12Var = this.w2) != null) ? this.v2 != null ? Math.min(k12Var.getTranslationY(), this.v2.getTranslationY()) : k12Var.getTranslationY() : 0.0f;
        r7 r7Var3 = this.b3;
        if (r7Var3 != null) {
            r7Var3.setTranslationY(((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - hl.M(4.0f)) - hl.M(i2 + 37)) + this.i4);
        }
        float M2 = ((((Y0 - hl.M((i2 * f5) + 25.0f)) + M) + this.i4) + min) - (q02Var.getAlpha() * q02Var.getMeasuredHeight());
        this.m3 = M2;
        p02Var.setTranslationY(Math.max(this.i4, M2));
        q02Var.setTranslationY(Math.max(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.i4, (p02Var.getAlpha() * hl.M(26.0f)) + this.m3 + hl.M(8.0f)));
        if (this.W1) {
            F1();
        }
        O0();
        int i4 = 59;
        if (this.g2 != null) {
            if (hl.P1()) {
                i3 = 63;
            } else {
                Point point2 = hl.q;
                i3 = point2.x > point2.y ? 53 : 59;
            }
            h72 h72Var = this.g2;
            if (h72Var == this.w2) {
                f2 = (h72Var.getTranslationY() + Y0(1)) - hl.M(((i3 * f5) + 7.0f) - ((1.0f - f5) * 12.0f));
                f = this.X1;
            } else if (h72Var == this.v2) {
                f2 = (h72Var.getTranslationY() + Y0(0)) - hl.M(((i3 * f5) + 7.0f) - ((1.0f - f5) * 12.0f));
                f = this.w2 == null ? 1.0f : 1.0f - this.X1;
            }
            if (this.h2 != null) {
                if (hl.P1()) {
                    i4 = 63;
                } else {
                    Point point3 = hl.q;
                    if (point3.x > point3.y) {
                        i4 = 53;
                    }
                }
                h72 h72Var2 = this.h2;
                if (h72Var2 == this.w2) {
                    f4 = (h72Var2.getTranslationY() + Y0(1)) - hl.M(((i4 * f5) + 7.0f) - ((1.0f - f5) * 12.0f));
                    f3 = this.X1;
                } else if (h72Var2 == this.v2) {
                    f4 = (h72Var2.getTranslationY() + Y0(0)) - hl.M(((i4 * f5) + 7.0f) - ((1.0f - f5) * 12.0f));
                    f3 = this.w2 == null ? 1.0f : 1.0f - this.X1;
                }
                t8Var = this.c3;
                if (t8Var != null) {
                    int measuredWidth = xd6.a0 ? (this.b.getMeasuredWidth() - t8Var.getMeasuredWidth()) - hl.M(62.0f) : 0;
                    if (f <= 0.0f) {
                        f2 = 0.0f;
                    } else if (f3 > 0.0f) {
                        max = hl.S1(f2, f4, f3);
                        t8Var.setTranslationY(Math.max(0.0f, max) + this.i4);
                        t8Var.setTranslationX(-((measuredWidth * (1.0f - f5)) + hl.M((7.0f * r6) + 12.0f)));
                    }
                    if (f3 <= 0.0f) {
                        f4 = 0.0f;
                    }
                    max = Math.max(f2, f4);
                    t8Var.setTranslationY(Math.max(0.0f, max) + this.i4);
                    t8Var.setTranslationX(-((measuredWidth * (1.0f - f5)) + hl.M((7.0f * r6) + 12.0f)));
                }
                float max2 = Math.max(f3, f);
                this.e3 = max2;
                if (t8Var != null) {
                    float f6 = this.d3 * max2;
                    t8Var.setAlpha(f6);
                    t8Var.setVisibility(f6 <= 0.0f ? 4 : 0);
                    return;
                }
                return;
            }
            f3 = 0.0f;
            f4 = 0.0f;
            t8Var = this.c3;
            if (t8Var != null) {
            }
            float max22 = Math.max(f3, f);
            this.e3 = max22;
            if (t8Var != null) {
            }
        }
        f = 0.0f;
        f2 = 0.0f;
        if (this.h2 != null) {
        }
        f3 = 0.0f;
        f4 = 0.0f;
        t8Var = this.c3;
        if (t8Var != null) {
        }
        float max222 = Math.max(f3, f);
        this.e3 = max222;
        if (t8Var != null) {
        }
    }

    public final void M0() {
        x10 x10Var;
        mz1 mz1Var = this.s3;
        if (mz1Var == null || (x10Var = this.U2) == null) {
            return;
        }
        k12 k12Var = this.w2;
        if (k12Var == null) {
            k12Var = this.v2;
        }
        int i = 0;
        boolean z = k12Var != null && k12Var.f();
        trb trbVar = this.J0;
        boolean a = trbVar != null ? trbVar.a() : xrb.I.o();
        if (!z && x10Var.getVisibility() == 0) {
            i = (int) (x10Var.getAlpha() * (a ? lq7.d4 : lq7.p2));
        }
        mz1Var.setFadeTopAlpha(i);
    }

    public final void M1() {
        int i = 0;
        L1(0);
        this.o3.invalidate();
        q02 q02Var = this.L2;
        q02Var.invalidate();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
        if (chatAttachAlertPhotoLayout != null) {
            n52 n52Var = chatAttachAlertPhotoLayout.F;
            chatAttachAlertPhotoLayout.W();
            if (n52Var != null && n52Var.getFastScroll() != null) {
                y99 fastScroll = n52Var.getFastScroll();
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + chatAttachAlertPhotoLayout.w1;
                if (this.W1) {
                    i = (int) (q02Var.getAlpha() * q02Var.getMeasuredHeight());
                }
                fastScroll.i0 = currentActionBarHeight + i;
                n52Var.getFastScroll().invalidate();
            }
        }
        F1();
        O0();
    }

    public final void N0() {
        br4.d(this.C2, irb.C(this.o1.e, this.p1.e, ope.a(this.q1.e), this.O3 ? 0.0f : 1.0f));
    }

    public final void O0() {
        z02 z02Var = this.F2;
        p02 p02Var = this.E2;
        q02 q02Var = this.L2;
        if (q02Var == null || q02Var.getVisibility() != 0 || q02Var.getAlpha() == 0.0f) {
            p02Var.setTranslationY(this.d4);
            z02Var.setAlpha(1.0f);
            return;
        }
        float f = this.l1.e;
        float abs = Math.abs(hl.S1(-1.0f, 1.0f, f));
        z02Var.setAlpha(abs * abs * abs * abs);
        p02Var.setTranslationY(hl.S1(this.d4, ((q02Var.getTranslationY() + q02Var.getTop()) - p02Var.getTop()) + hl.M(8.0f), v43.j.getInterpolation(f)));
    }

    public final void P0() {
        ob1 ob1Var = new ob1(this, getContext(), this.T1, LaunchActivity.Q(), this.J0, (byte) 1);
        this.B4 = ob1Var;
        ob1Var.p(new pdd((Object) this, (byte) 19));
        ViewGroup viewGroup = this.b;
        viewGroup.addView(this.B4, viewGroup.indexOfChild(this.A2), rwe.e(-1, -1, 83));
        ob1 ob1Var2 = this.B4;
        ob1Var2.getAdapter().c = false;
        ob1Var2.getAdapter().d = false;
        ob1Var2.getAdapter().e = false;
        e eVar = this.Z1;
        if (eVar instanceof cv1) {
            ob1Var2.getAdapter().n0 = false;
            cv1 cv1Var = (cv1) eVar;
            x37 adapter = ob1Var2.getAdapter();
            cv1Var.i();
            TLRPC.Chat chat = cv1Var.e;
            adapter.getClass();
            adapter.m0 = chat;
            ob1Var2.getAdapter().V(cv1Var.s8);
            ob1Var2.getAdapter().f0 = cv1Var.e != null;
        } else {
            ob1Var2.getAdapter().n0 = true;
            ob1Var2.getAdapter().V(null);
            ob1Var2.getAdapter().f0 = false;
        }
        ob1Var2.getAdapter().g0 = false;
        F1();
    }

    public final void Q0(int i) {
        this.P2 = true;
        this.u3.setVisibility(0);
        this.B1 = true;
        this.C1 = i;
        this.N2 = (byte) 0;
        this.z1 = false;
        this.A1 = false;
        this.D1 = null;
        r7 r7Var = this.h3;
        if (r7Var != null) {
            this.g3.setTranslationY(0.0f);
            r7Var.setVisibility(8);
        }
    }

    public final void R0(c cVar) {
        String M0 = xd6.M0(2131752079, null);
        TextView textView = this.g3;
        textView.setText(M0);
        this.P2 = false;
        this.u3.setVisibility(8);
        this.N2 = (byte) 1;
        this.z1 = true;
        this.A1 = true;
        this.c2 = false;
        this.D1 = cVar;
        r7 r7Var = this.h3;
        if (r7Var != null) {
            textView.setTranslationY(-hl.M(8.0f));
            r7Var.setVisibility(0);
            r7Var.setClickable(true);
            r7Var.setAlpha(1.0f);
            r7Var.setScaleX(1.0f);
            r7Var.setScaleY(1.0f);
        }
    }

    @Override // nx0
    public final ArrayList S() {
        ArrayList<xsb> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            k12[] k12VarArr = this.t2;
            if (i >= k12VarArr.length) {
                arrayList.add(new xsb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.i5));
                return arrayList;
            }
            k12 k12Var = k12VarArr[i];
            if (k12Var != null && (themeDescriptions = k12Var.getThemeDescriptions()) != null) {
                arrayList.addAll(themeDescriptions);
            }
            i++;
        }
    }

    public final int S0() {
        e77 e77Var;
        c77 c77Var;
        e eVar = this.Z1;
        if (!(eVar instanceof cv1) || (e77Var = ((cv1) eVar).x5) == null || (c77Var = e77Var.b) == null) {
            return 0;
        }
        return c77Var.g.size();
    }

    public final TLRPC.Chat T0() {
        e eVar = this.Z1;
        return eVar instanceof cv1 ? ((cv1) eVar).e : ef7.s1(this.G3).M0(Long.valueOf(-this.T1));
    }

    public final float U0() {
        return r3.getMeasuredHeight() - ((1.0f - this.A2.getAlpha()) * (r3.getMeasuredHeight() - hl.M(84.0f)));
    }

    public final vu3 V0() {
        k12 k12Var;
        return (this.W1 && ((k12Var = this.v2) == this.d2 || k12Var == this.k2)) ? this.M2 : this.B2;
    }

    public final long W0() {
        e eVar = this.Z1;
        return eVar instanceof cv1 ? ((cv1) eVar).a() : this.T1;
    }

    public final int X0() {
        k12 k12Var = this.v2;
        h72 h72Var = this.g2;
        if (k12Var == h72Var && h72Var.F != null) {
            return h72Var.getEmojiPadding();
        }
        h72 h72Var2 = this.h2;
        return (k12Var != h72Var2 || h72Var2.F == null) ? this.W1 ? this.M2.getEmojiPadding() : this.B2.getEmojiPadding() : h72Var2.getEmojiPadding();
    }

    public final int Y0(int i) {
        k12 k12Var = this.w2;
        int[] iArr = this.Y3;
        if (k12Var == null || !((this.v2 instanceof j62) || (k12Var instanceof j62))) {
            return iArr[i];
        }
        return hl.V1(this.X1, iArr[0], iArr[1]);
    }

    public final int Z0(boolean z) {
        x10 x10Var;
        if (this.e4) {
            return xrb.v0(xrb.kh, this.J0);
        }
        trb trbVar = this.J0;
        boolean a = trbVar != null ? trbVar.a() : xrb.I.o();
        Iterator it = this.r1.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            e96 e96Var = (e96) it.next();
            long longValue = ((Long) e96Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += e96Var.c();
            }
        }
        float a2 = xxe.a(f, 0.0f, 1.0f);
        if (z && (x10Var = this.U2) != null && x10Var.getVisibility() == 0) {
            a2 *= 1.0f - x10Var.getAlpha();
        }
        return fn2.f(a2, xrb.v0(xrb.h5, this.J0), xrb.v0(a ? xrb.a7 : xrb.i5, this.J0));
    }

    @Override // nx0, ag0
    public final void a(boolean z) {
        if (z) {
            this.A4 = z;
        }
        dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0120 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1() {
        TLRPC.User user;
        TLRPC.Chat chat;
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        s12 s12Var;
        n34 n34Var;
        x52 x52Var;
        lu4 lu4Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2;
        k12 k12Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3;
        this.K2 = 0L;
        this.F2.setEffect(0L);
        this.A3 = false;
        this.y3 = false;
        this.C3 = 0.0f;
        this.B3.setVisibility(8);
        RadialProgressView radialProgressView = this.z3;
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        p02 p02Var = this.u3;
        p02Var.setAlpha(1.0f);
        p02Var.setTranslationY(0.0f);
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.u2;
            if (i >= longSparseArray.size()) {
                break;
            }
            ((o22) longSparseArray.valueAt(i)).setMeasureOffsetY(0);
            i++;
        }
        byte b = this.N2;
        e eVar = this.Z1;
        if (b != 2) {
            if (eVar instanceof cv1) {
                cv1 cv1Var = (cv1) eVar;
                chat = cv1Var.e;
                user = cv1Var.i();
            } else {
                long j = this.T1;
                int i2 = this.G3;
                if (j >= 0) {
                    user = ef7.s1(i2).X1(Long.valueOf(this.T1));
                    chat = null;
                } else if (j < 0) {
                    chat = ef7.s1(i2).M0(Long.valueOf(-this.T1));
                    user = null;
                }
            }
            z = eVar instanceof cv1;
            if ((z && this.N2 != 2) || chat != null || user != null) {
                if (chat != null) {
                    this.I3 = gd2.p(chat);
                    this.J3 = gd2.u(chat);
                    this.K3 = gd2.o(chat);
                    this.L3 = gd2.r(chat);
                    this.M3 = !gd2.V(chat) && gd2.r(chat);
                    this.N3 = gd2.q(chat);
                    this.H3 = gd2.l(chat);
                } else {
                    this.L3 = jfc.v(user) || jfc.D(user);
                    this.M3 = !z || ((cv1) eVar).h == null;
                }
            }
            if (this.A1) {
                this.I3 = true;
                this.J3 = true;
            }
            if (this.O3) {
                this.L3 = false;
                this.M3 = false;
            }
            u02 u02Var = this.B2;
            if (z || this.N2 == 2) {
                u02Var.setVisibility(this.Q1 ? 0 : 4);
            }
            boolean z2 = this.J3;
            boolean z3 = this.I3;
            boolean z4 = this.H3;
            chatAttachAlertPhotoLayout = this.d2;
            s12Var = chatAttachAlertPhotoLayout.b;
            n34Var = chatAttachAlertPhotoLayout.I;
            boolean z5 = !z2 || z3;
            chatAttachAlertPhotoLayout.w0 = z5;
            chatAttachAlertPhotoLayout.x0 = z2;
            chatAttachAlertPhotoLayout.y0 = z3;
            chatAttachAlertPhotoLayout.A0 = z4;
            x52Var = chatAttachAlertPhotoLayout.Q;
            if (x52Var != null) {
                x52Var.setAlpha(z5 ? 1.0f : 0.2f);
                chatAttachAlertPhotoLayout.Q.setEnabled(chatAttachAlertPhotoLayout.w0);
            }
            chatAttachAlertPhotoLayout.X0 = rv4.a().d;
            chatAttachAlertPhotoLayout.Y0 = null;
            hl.r(chatAttachAlertPhotoLayout.Z0);
            if (!((s12Var.Z1 instanceof cv1) && s12Var.T0() == null) && s12Var.N2 == 0) {
                nv4 nv4Var = chatAttachAlertPhotoLayout.X0;
                chatAttachAlertPhotoLayout.V0 = nv4Var != null ? nv4Var.e : null;
                if (chatAttachAlertPhotoLayout.w0) {
                    n34Var.setText(xd6.M0(2131747903, null));
                    n34Var.a(0, 0, 0);
                } else {
                    TLRPC.Chat T0 = s12Var.T0();
                    n34Var.a(R.raw.media_forbidden, lq7.f2, lq7.f2);
                    if (gd2.P(7, T0)) {
                        n34Var.setText(xd6.M0(2131749306, null));
                    } else if (hl.C1(T0.banned_rights)) {
                        n34Var.setText(xd6.a0("AttachMediaRestrictedForever", null, 2131753940, new Object[0]));
                    } else {
                        n34Var.setText(xd6.a0("AttachMediaRestricted", null, 2131753941, xd6.v(T0.banned_rights.until_date)));
                    }
                }
            } else {
                nv4 nv4Var2 = chatAttachAlertPhotoLayout.X0;
                chatAttachAlertPhotoLayout.V0 = nv4Var2 == null ? null : chatAttachAlertPhotoLayout.u0() ? nv4Var2.e : nv4Var2.f;
            }
            chatAttachAlertPhotoLayout.Q0 = chatAttachAlertPhotoLayout.h0();
            chatAttachAlertPhotoLayout.b0();
            if (!PhotoViewer.r0().V0()) {
                ((SparseArray) ChatAttachAlertPhotoLayout.C1.b).clear();
            }
            chatAttachAlertPhotoLayout.C0(false);
            chatAttachAlertPhotoLayout.s.g1(0, 1000000);
            chatAttachAlertPhotoLayout.G.g1(0, 1000000);
            chatAttachAlertPhotoLayout.y.setText(xd6.M0(2131752195, null));
            lu4Var = chatAttachAlertPhotoLayout.V0;
            chatAttachAlertPhotoLayout.U0 = lu4Var;
            if (lu4Var == null || chatAttachAlertPhotoLayout.X0 != null) {
                chatAttachAlertPhotoLayout.c1 = false;
                if (n34Var != null) {
                    n34Var.c();
                }
            }
            chatAttachAlertPhotoLayout.y0();
            u02Var.k(true);
            this.M2.k(true);
            this.r3 = false;
            w0(false);
            if (!this.I1 || this.J1) {
                chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
                if (this.i2 == null) {
                    x42 x42Var = new x42(this, getContext(), this.J0, (this.B1 || this.J1 || this.O3) ? false : true);
                    this.i2 = x42Var;
                    this.t2[5] = x42Var;
                    w42 w42Var = this.t4;
                    if (w42Var != null) {
                        x42Var.setDelegate(w42Var);
                    } else {
                        x42Var.setDelegate(new a02(this, (byte) 11));
                    }
                }
                this.T2 = 5L;
                k12Var = this.i2;
            } else if (this.H1) {
                n1(false);
                k12Var = this.j2;
                this.T2 = 4L;
                chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
            } else {
                a77 a77Var = this.E3;
                if (a77Var != null) {
                    int i3 = this.D3;
                    chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
                    if (i3 == -1) {
                        this.P2 = true;
                        if (a77Var.I3()) {
                            l1(false);
                            k12Var = this.f2;
                            this.T2 = 3L;
                        } else if (this.E3.U2()) {
                            n1(false);
                            k12Var = this.j2;
                            this.T2 = 4L;
                        } else {
                            this.T2 = 1L;
                        }
                    } else {
                        if (i3 == 2) {
                            l1(false);
                            k12Var = this.f2;
                            this.T2 = 3L;
                        } else if (i3 == 1) {
                            n1(false);
                            k12Var = this.j2;
                            this.T2 = 4L;
                        } else {
                            this.T2 = 1L;
                            k12Var = chatAttachAlertPhotoLayout2;
                        }
                        this.P2 = false;
                    }
                } else {
                    chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
                    this.P2 = this.N2 == 0 && !this.Q2;
                    this.T2 = 1L;
                }
                k12Var = chatAttachAlertPhotoLayout2;
            }
            p02Var.setVisibility(this.P2 ? 0 : 8);
            if (this.v2 != k12Var) {
                x10 x10Var = this.U2;
                if (x10Var.o0) {
                    x10Var.o(true);
                }
                this.b.removeView(this.v2);
                this.v2.u();
                this.v2.setVisibility(8);
                this.v2.t();
                this.v2 = k12Var;
                this.r0 = true;
                if (k12Var.getParent() == null) {
                    o1(this.v2);
                    this.b.addView(this.v2, 0, rwe.c(-1.0f, -1));
                }
                k12Var.setAlpha(1.0f);
                k12Var.setVisibility(0);
                k12Var.H(null);
                k12Var.I();
                L0(k12Var);
                x10Var.setVisibility(k12Var.j() != 0 ? 0 : 4);
                r1(this.W1, false);
                H1();
            }
            chatAttachAlertPhotoLayout3 = chatAttachAlertPhotoLayout2;
            if (this.v2 != chatAttachAlertPhotoLayout3) {
                chatAttachAlertPhotoLayout3.setCheckCameraWhenShown(true);
            }
            G1(0);
            this.x3.f();
            V0().setText("");
            this.w3.g1(0, 1000000);
        }
        user = null;
        chat = null;
        z = eVar instanceof cv1;
        if (z) {
            if (chat != null) {
            }
            if (this.A1) {
            }
            if (this.O3) {
            }
            u02 u02Var2 = this.B2;
            if (z) {
            }
            u02Var2.setVisibility(this.Q1 ? 0 : 4);
            boolean z22 = this.J3;
            boolean z32 = this.I3;
            boolean z42 = this.H3;
            chatAttachAlertPhotoLayout = this.d2;
            s12Var = chatAttachAlertPhotoLayout.b;
            n34Var = chatAttachAlertPhotoLayout.I;
            if (z22) {
            }
            chatAttachAlertPhotoLayout.w0 = z5;
            chatAttachAlertPhotoLayout.x0 = z22;
            chatAttachAlertPhotoLayout.y0 = z32;
            chatAttachAlertPhotoLayout.A0 = z42;
            x52Var = chatAttachAlertPhotoLayout.Q;
            if (x52Var != null) {
            }
            chatAttachAlertPhotoLayout.X0 = rv4.a().d;
            chatAttachAlertPhotoLayout.Y0 = null;
            hl.r(chatAttachAlertPhotoLayout.Z0);
            if (s12Var.Z1 instanceof cv1) {
            }
            nv4 nv4Var3 = chatAttachAlertPhotoLayout.X0;
            chatAttachAlertPhotoLayout.V0 = nv4Var3 != null ? nv4Var3.e : null;
            if (chatAttachAlertPhotoLayout.w0) {
            }
            chatAttachAlertPhotoLayout.Q0 = chatAttachAlertPhotoLayout.h0();
            chatAttachAlertPhotoLayout.b0();
            if (!PhotoViewer.r0().V0()) {
            }
            chatAttachAlertPhotoLayout.C0(false);
            chatAttachAlertPhotoLayout.s.g1(0, 1000000);
            chatAttachAlertPhotoLayout.G.g1(0, 1000000);
            chatAttachAlertPhotoLayout.y.setText(xd6.M0(2131752195, null));
            lu4Var = chatAttachAlertPhotoLayout.V0;
            chatAttachAlertPhotoLayout.U0 = lu4Var;
            if (lu4Var == null) {
            }
            chatAttachAlertPhotoLayout.c1 = false;
            if (n34Var != null) {
            }
            chatAttachAlertPhotoLayout.y0();
            u02Var2.k(true);
            this.M2.k(true);
            this.r3 = false;
            w0(false);
            if (this.I1) {
            }
            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
            if (this.i2 == null) {
            }
            this.T2 = 5L;
            k12Var = this.i2;
            p02Var.setVisibility(this.P2 ? 0 : 8);
            if (this.v2 != k12Var) {
            }
            chatAttachAlertPhotoLayout3 = chatAttachAlertPhotoLayout2;
            if (this.v2 != chatAttachAlertPhotoLayout3) {
            }
            G1(0);
            this.x3.f();
            V0().setText("");
            this.w3.g1(0, 1000000);
        }
        if (chat != null) {
        }
        if (this.A1) {
        }
        if (this.O3) {
        }
        u02 u02Var22 = this.B2;
        if (z) {
        }
        u02Var22.setVisibility(this.Q1 ? 0 : 4);
        boolean z222 = this.J3;
        boolean z322 = this.I3;
        boolean z422 = this.H3;
        chatAttachAlertPhotoLayout = this.d2;
        s12Var = chatAttachAlertPhotoLayout.b;
        n34Var = chatAttachAlertPhotoLayout.I;
        if (z222) {
        }
        chatAttachAlertPhotoLayout.w0 = z5;
        chatAttachAlertPhotoLayout.x0 = z222;
        chatAttachAlertPhotoLayout.y0 = z322;
        chatAttachAlertPhotoLayout.A0 = z422;
        x52Var = chatAttachAlertPhotoLayout.Q;
        if (x52Var != null) {
        }
        chatAttachAlertPhotoLayout.X0 = rv4.a().d;
        chatAttachAlertPhotoLayout.Y0 = null;
        hl.r(chatAttachAlertPhotoLayout.Z0);
        if (s12Var.Z1 instanceof cv1) {
        }
        nv4 nv4Var32 = chatAttachAlertPhotoLayout.X0;
        chatAttachAlertPhotoLayout.V0 = nv4Var32 != null ? nv4Var32.e : null;
        if (chatAttachAlertPhotoLayout.w0) {
        }
        chatAttachAlertPhotoLayout.Q0 = chatAttachAlertPhotoLayout.h0();
        chatAttachAlertPhotoLayout.b0();
        if (!PhotoViewer.r0().V0()) {
        }
        chatAttachAlertPhotoLayout.C0(false);
        chatAttachAlertPhotoLayout.s.g1(0, 1000000);
        chatAttachAlertPhotoLayout.G.g1(0, 1000000);
        chatAttachAlertPhotoLayout.y.setText(xd6.M0(2131752195, null));
        lu4Var = chatAttachAlertPhotoLayout.V0;
        chatAttachAlertPhotoLayout.U0 = lu4Var;
        if (lu4Var == null) {
        }
        chatAttachAlertPhotoLayout.c1 = false;
        if (n34Var != null) {
        }
        chatAttachAlertPhotoLayout.y0();
        u02Var22.k(true);
        this.M2.k(true);
        this.r3 = false;
        w0(false);
        if (this.I1) {
        }
        chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
        if (this.i2 == null) {
        }
        this.T2 = 5L;
        k12Var = this.i2;
        p02Var.setVisibility(this.P2 ? 0 : 8);
        if (this.v2 != k12Var) {
        }
        chatAttachAlertPhotoLayout3 = chatAttachAlertPhotoLayout2;
        if (this.v2 != chatAttachAlertPhotoLayout3) {
        }
        G1(0);
        this.x3.f();
        V0().setText("");
        this.w3.g1(0, 1000000);
    }

    public final boolean b1() {
        if (!this.W1) {
            return false;
        }
        k12 k12Var = this.v2;
        return k12Var == this.d2 || k12Var == this.k2;
    }

    @Override // nx0
    public final boolean d0(MotionEvent motionEvent) {
        return this.v2.o(motionEvent);
    }

    public final void d1(EditTextBoldCursor editTextBoldCursor, boolean z) {
        q12 q12Var = this.W3;
        if (q12Var == null || this.r3) {
            return;
        }
        boolean J = q12Var.J();
        this.r3 = true;
        hl.e3(new jc7((Object) this, (Object) editTextBoldCursor, z, (byte) 11), J ? 200L : 0L);
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != lq7.T0 && i != lq7.Z4 && i != lq7.F1) {
            if (i == lq7.i5) {
                this.E1 = ef7.s1(wec.t0).H0();
            }
        } else {
            p12 p12Var = this.x3;
            if (p12Var != null) {
                p12Var.f();
            }
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        w02 w02Var;
        u02 u02Var;
        if (this.v2.q() || this.J) {
            return;
        }
        k12 k12Var = this.v2;
        m42 m42Var = this.q2;
        byte b = 0;
        boolean z = (k12Var != m42Var || m42Var == null || m42Var.L || m42Var.Q0 == null) ? false : true;
        this.r2 = z;
        if (!z && (u02Var = this.B2) != null) {
            hl.u1(u02Var.getEditText());
        }
        if (!this.r2 && (w02Var = this.M2) != null) {
            hl.u1(w02Var.getEditText());
        }
        this.u2.clear();
        e eVar = this.Z1;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        if (this.A4 || eVar == null || this.v2.getSelectedItemsCount() <= 0 || this.z1) {
            int i = 0;
            while (true) {
                k12[] k12VarArr = this.t2;
                if (i >= k12VarArr.length) {
                    break;
                }
                k12 k12Var2 = k12VarArr[i];
                if (k12Var2 != null && this.v2 != k12Var2) {
                    k12Var2.q();
                }
                i++;
            }
            hl.p3(this, fn2.o(xrb.v0(xrb.a7, this.J0), 0), true, new a02(this, (byte) 10));
            if (eVar != null) {
                hl.m3(this, eVar.isLightStatusBar());
            }
            this.f4 = false;
            super.dismiss();
            this.A4 = false;
            return;
        }
        if (this.z4) {
            return;
        }
        this.z4 = true;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, eVar.getParentActivity());
        String M0 = xd6.M0(2131751356, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131751357, null);
        alertDialog$Builder.j(xd6.M0(2131751363, null), new a02(this, b));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        idVar.setOnCancelListener(new cs0(this, (byte) 3));
        idVar.O = new o1(this, (byte) 14);
        idVar.show();
        TextView textView = (TextView) idVar.c(-1);
        if (textView != null) {
            vsb.X(textView, xrb.q7, this.J0);
        }
    }

    public final void e1() {
        if (this.s0 == null || this.b == null) {
            return;
        }
        int Z0 = Z0(false);
        xrb.A1(Z0, this.s0);
        g15 g15Var = this.D4;
        if (g15Var.b != Z0) {
            g15Var.a(Z0);
            mz1 mz1Var = this.s3;
            if (mz1Var != null) {
                mz1Var.invalidate();
            }
            s02 s02Var = this.t3;
            if (s02Var != null) {
                s02Var.invalidate();
            }
        }
        H1();
        this.b.invalidate();
    }

    public final void f1() {
        int i = 0;
        while (true) {
            k12[] k12VarArr = this.t2;
            if (i >= k12VarArr.length) {
                break;
            }
            k12 k12Var = k12VarArr[i];
            if (k12Var != null) {
                k12Var.p();
            }
            i++;
        }
        int i2 = this.G3;
        lq7.f(i2).n(this, lq7.T0);
        lq7.f(i2).n(this, lq7.Z4);
        lq7.f(i2).n(this, lq7.i5);
        lq7.f(i2).n(this, lq7.F1);
        this.P1 = true;
        u02 u02Var = this.B2;
        if (u02Var != null) {
            u02Var.o();
        }
        w02 w02Var = this.M2;
        if (w02Var != null) {
            w02Var.o();
        }
    }

    public final void g1(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r = tL_attachMenuBot != null ? tL_attachMenuBot.short_name : jfc.r(user);
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = qu6.d0(this.G3).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = xd6.a0("BotRemoveFromMenu", null, 2131752975, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = xd6.M0(2131752974, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        if (tL_attachMenuBot == null) {
            a0 = xd6.a0("BotRemoveInlineFromMenu", null, 2131752973, r);
        }
        idVar.U = hl.T2(a0);
        alertDialog$Builder.j(xd6.M0(2131747550, "OK"), new ie((Object) this, (Object) tL_attachMenuBot, (Object) user, (byte) 20));
        tn8.y("Cancel", 2131752562, alertDialog$Builder, null);
    }

    @Override // nx0
    public final boolean h0() {
        TL_wallet.walletTransaction wallettransaction;
        final m42 m42Var = this.q2;
        final byte b = 0;
        if (m42Var != null && this.v2 == m42Var) {
            final vq0 vq0Var = new vq0(this, (byte) 2);
            int i = m42Var.n;
            jyc jycVar = m42Var.S;
            s12 s12Var = m42Var.b;
            final byte b2 = 1;
            AnimatorSet animatorSet = null;
            if (!m42Var.L && (wallettransaction = m42Var.Q0) != null && m42Var.R0 == null && m42Var.S0 == null) {
                if (m42Var.T0) {
                    zuc zucVar = new zuc();
                    zucVar.setCurrentAccount(i);
                    e eVar = s12Var.Z1;
                    if (eVar != null && eVar.presentFragment(zucVar, false, true)) {
                        xyc xycVar = new xyc(s12Var.c, s12Var.b, jycVar.getDiamondView(), zucVar, m42Var.Q0, new Runnable() { // from class: d42
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b;
                                vq0 vq0Var2 = vq0Var;
                                m42 m42Var2 = m42Var;
                                switch (b3) {
                                    case 0:
                                        if (!m42Var2.L) {
                                            vq0Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!m42Var2.L) {
                                            vq0Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, s12Var);
                        m42Var.S0 = xycVar;
                        animatorSet = xycVar.m;
                    }
                } else if (wallettransaction.localMessageId != 0) {
                    ewc diamondView = jycVar.getDiamondView();
                    if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f) {
                        e eVar2 = s12Var.Z1;
                        if (eVar2 instanceof cv1) {
                            cv1 cv1Var = (cv1) eVar2;
                            if (cv1Var.getCurrentAccount() == i && cv1Var.a() == m42Var.r.id && cv1Var.g4 == 0 && cv1Var.getFragmentView() != null && cv1Var.getFragmentView().isAttachedToWindow()) {
                                tvc tvcVar = new tvc(s12Var.c, s12Var.b, jycVar.getDiamondView(), cv1Var, m42Var.Q0, new Runnable() { // from class: d42
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        vq0 vq0Var2 = vq0Var;
                                        m42 m42Var2 = m42Var;
                                        switch (b3) {
                                            case 0:
                                                if (!m42Var2.L) {
                                                    vq0Var2.run();
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (!m42Var2.L) {
                                                    vq0Var2.run();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                }, s12Var);
                                m42Var.R0 = tvcVar;
                                animatorSet = tvcVar.m;
                            }
                        }
                    }
                }
            }
            if (animatorSet != null) {
                this.A0 = animatorSet;
                this.B0 = (byte) 2;
                return true;
            }
        }
        return false;
    }

    public final void h1() {
        int i = 0;
        while (true) {
            k12[] k12VarArr = this.t2;
            if (i >= k12VarArr.length) {
                this.c4 = true;
                return;
            }
            k12 k12Var = k12VarArr[i];
            if (k12Var != null) {
                k12Var.A();
            }
            i++;
        }
    }

    @Override // nx0
    public final boolean i0(View view, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
        g8d g8dVar = chatAttachAlertPhotoLayout.m0;
        zc zcVar = chatAttachAlertPhotoLayout.k0;
        n52 n52Var = chatAttachAlertPhotoLayout.r;
        TextView textView = chatAttachAlertPhotoLayout.q0;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        boolean z = i5 < i6;
        int i7 = hl.n;
        if (view == zcVar) {
            if (z) {
                if (n52Var.getVisibility() == 0) {
                    zcVar.layout(0, uv6.y(222.0f, i4, i7), i5, uv6.y(96.0f, i4, i7));
                    return true;
                }
                zcVar.layout(0, uv6.y(126.0f, i4, i7), i5, i4 - i7);
                return true;
            }
            if (n52Var.getVisibility() == 0) {
                zcVar.layout(uv6.y(222.0f, i3, i7), 0, i3 - hl.M(96.0f), i6 - i7);
                return true;
            }
            zcVar.layout(uv6.y(126.0f, i3, i7), 0, i3, i6 - i7);
            return true;
        }
        if (view == g8dVar) {
            if (z) {
                if (n52Var.getVisibility() == 0) {
                    g8dVar.layout(0, uv6.y(310.0f, i4, i7), i5, uv6.y(260.0f, i4, i7));
                    return true;
                }
                g8dVar.layout(0, uv6.y(176.0f, i4, i7), i5, uv6.y(126.0f, i4, i7));
                return true;
            }
            if (n52Var.getVisibility() == 0) {
                g8dVar.layout(uv6.y(310.0f, i3, i7), 0, i3 - hl.M(260.0f), i6 - i7);
                return true;
            }
            g8dVar.layout(uv6.y(176.0f, i3, i7), 0, i3 - hl.M(126.0f), i6 - i7);
            return true;
        }
        if (view != textView) {
            if (view != n52Var) {
                return false;
            }
            if (z) {
                int y = uv6.y(88.0f, i6, i7);
                view.layout(0, y, view.getMeasuredWidth(), view.getMeasuredHeight() + y);
                return true;
            }
            int M2 = (i + i5) - hl.M(88.0f);
            view.layout(M2, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight());
            return true;
        }
        if (z) {
            M = (i5 - textView.getMeasuredWidth()) / 2;
            int M3 = i4 - hl.M(167.0f);
            textView.setRotation(0.0f);
            if (n52Var.getVisibility() == 0) {
                M3 -= hl.M(96.0f);
            }
            measuredWidth = M3 - i7;
        } else {
            M = i3 - hl.M(167.0f);
            measuredWidth = (textView.getMeasuredWidth() / 2) + (i6 / 2);
            textView.setRotation(-90.0f);
            if (n52Var.getVisibility() == 0) {
                M -= hl.M(96.0f);
            }
        }
        textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
        return true;
    }

    public final void i1() {
        int i = 0;
        this.c4 = false;
        while (true) {
            k12[] k12VarArr = this.t2;
            if (i >= k12VarArr.length) {
                break;
            }
            k12 k12Var = k12VarArr[i];
            if (k12Var != null) {
                k12Var.D();
            }
            i++;
        }
        if (isShowing()) {
            this.W3.J();
        }
        p12 p12Var = this.x3;
        if (p12Var != null) {
            p12Var.f();
        }
    }

    @Override // nx0
    public final boolean j0(View view, int i, int i2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
        b62 b62Var = chatAttachAlertPhotoLayout.w;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        n52 n52Var = chatAttachAlertPhotoLayout.r;
        zr zrVar = chatAttachAlertPhotoLayout.s;
        boolean z = i < i2;
        if (view != chatAttachAlertPhotoLayout.Q) {
            zc zcVar = chatAttachAlertPhotoLayout.k0;
            if (view == zcVar) {
                if (z) {
                    zcVar.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(126.0f), TLObject.FLAG_30));
                    return true;
                }
                zcVar.measure(View.MeasureSpec.makeMeasureSpec(hl.M(126.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_30));
                return true;
            }
            g8d g8dVar = chatAttachAlertPhotoLayout.m0;
            if (view == g8dVar) {
                if (z) {
                    g8dVar.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), TLObject.FLAG_30));
                    return true;
                }
                g8dVar.measure(View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_30));
                return true;
            }
            if (view == n52Var) {
                chatAttachAlertPhotoLayout.K0 = true;
                if (z) {
                    n52Var.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(80.0f), TLObject.FLAG_30));
                    if (zrVar.o) {
                        n52Var.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
                        zrVar.i1(0);
                        b62Var.f();
                    }
                } else {
                    n52Var.measure(View.MeasureSpec.makeMeasureSpec(hl.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_30));
                    if (!zrVar.o) {
                        n52Var.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
                        zrVar.i1(1);
                        b62Var.f();
                    }
                }
                chatAttachAlertPhotoLayout.K0 = false;
                return true;
            }
        } else if (chatAttachAlertPhotoLayout.c0 && !chatAttachAlertPhotoLayout.e0) {
            chatAttachAlertPhotoLayout.Q.measure(View.MeasureSpec.makeMeasureSpec((s12Var.h != null ? (int) (r11.getSystemWindowInsetRight() * 1.0f) : 0) + s12Var.Q() + i, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_30));
            return true;
        }
        return false;
    }

    public final void j1() {
        a77 a77Var = this.E3;
        e eVar = this.Z1;
        int i = this.G3;
        if (a77Var != null && a77Var.o5() && !gd2.z(i, 24, a77.B0(this.E3.k)) && (eVar instanceof cv1)) {
            cv1 cv1Var = (cv1) eVar;
            k97 k97Var = cv1Var.y5;
            if (k97Var == null) {
                k97Var = k97.b(this.E3.k.suggested_post);
            }
            if (!e1b.R(i, k97Var.a)) {
                cv1Var.vc(k97Var);
                return;
            }
        }
        if (this.E1 - this.F1 < 0) {
            hl.A3(this.t1);
            hl.A3(this.u1);
            try {
                this.F2.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (ef7.s1(i).M3() || ef7.s1(i).l4.q1.f() <= this.F1) {
                return;
            }
            z1(eVar);
            return;
        }
        if (this.E3 == null && (eVar instanceof cv1)) {
            cv1 cv1Var2 = (cv1) eVar;
            if (cv1Var2.V7()) {
                jj.J(getContext(), cv1Var2.a(), new a02(this, (byte) 14), this.J0);
                return;
            }
        }
        k12 k12Var = this.v2;
        if (k12Var == this.d2 || k12Var == this.k2) {
            q1(true, 0, 0, this.K2, b1());
        } else {
            if (k12Var.L(true, 0, 0, this.K2, b1())) {
                return;
            }
            this.A4 = true;
            dismiss();
        }
    }

    @Override // nx0
    public final boolean k0() {
        this.d2.setTranslationX(0.0f);
        this.k3.setAlpha(0.0f);
        this.i3.setAlpha(1.0f);
        this.b.setTranslationY(this.b.getMeasuredHeight());
        AnimatorSet animatorSet = new AnimatorSet();
        this.n4 = animatorSet;
        d12 d12Var = this.l4;
        byte b = 1;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, d12Var, 0.0f, 400.0f));
        this.n4.setDuration(400L);
        this.n4.setStartDelay(20L);
        d12Var.getClass();
        d12Var.b(this, 0.0f);
        this.n4.start();
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.D0, 1.0f);
        this.C0 = ofFloat;
        ofFloat.addUpdateListener(new b02(this, (byte) 3));
        pta ptaVar = this.m4;
        if (ptaVar != null) {
            ptaVar.d();
        }
        pta ptaVar2 = new pta((Object) this.b, (wl4) pta.p, 0.0f);
        this.m4 = ptaVar2;
        a77 a77Var = this.E3;
        qta qtaVar = ptaVar2.m;
        if (a77Var != null) {
            qtaVar.a(0.75f);
            this.m4.m.b(350.0f);
        } else {
            qtaVar.a(0.75f);
            this.m4.m.b(350.0f);
        }
        this.m4.h();
        if (this.K) {
            this.c.setLayerType(2, null);
        }
        this.B0 = (byte) 1;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.A0 = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofInt(this.Z, sn.d, this.p0 ? this.q0 : 0));
        this.A0.setDuration(400L);
        this.A0.setStartDelay(20L);
        this.A0.setInterpolator(this.l0);
        pn pnVar = new pn((int[]) null);
        byte b2 = 14;
        qn1 qn1Var = new qn1(this, pnVar, this.z0, b2);
        this.m4.a(new y11(this, qn1Var, b));
        this.A0.addListener(new v5(this, qn1Var, b2));
        pnVar.d();
        lq7.e().k(lq7.j1, 512);
        this.A0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        v1(0.0f);
        ofFloat2.addUpdateListener(new b02(this, (byte) 4));
        ofFloat2.setStartDelay(25L);
        ofFloat2.setDuration(200L);
        ofFloat2.setInterpolator(v43.f);
        ofFloat2.start();
        return true;
    }

    public final void k1(int i) {
        e eVar = this.Z1;
        if (i == 3) {
            if (this.K3 || !G0()) {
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
                l1(true);
                return;
            }
            return;
        }
        if (i == 6 && hl.I1(eVar)) {
            if (this.i2 == null) {
                x42 x42Var = new x42(this, getContext(), this.J0, (this.B1 || this.O3) ? false : true);
                this.i2 = x42Var;
                this.t2[5] = x42Var;
                w42 w42Var = this.t4;
                if (w42Var != null) {
                    x42Var.setDelegate(w42Var);
                } else if (eVar instanceof cv1) {
                    x42Var.setDelegate(new a02(this, (byte) 18));
                }
            }
            B1(this.i2);
        }
    }

    public final void l1(boolean z) {
        if (!this.K3 && z) {
            d82 d82Var = new d82(3, this, this.J0, getContext());
            this.N1 = d82Var;
            B1(d82Var);
        }
        int i = 1;
        if (this.f2 == null) {
            c22 c22Var = new c22(this, this.J0, getContext());
            this.f2 = c22Var;
            this.t2[3] = c22Var;
            c22Var.setupBlurredSearchField(this.E4);
            this.f2.setDelegate(new a02(this, (byte) 17));
            if (this.B1) {
                this.f2.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.Z1;
        if (eVar instanceof cv1) {
            TLRPC.Chat chat = ((cv1) eVar).e;
            c22 c22Var2 = this.f2;
            if ((chat == null || gd2.N(chat) || !chat.slowmode_enabled) && this.E3 == null) {
                i = -1;
            }
            c22Var2.setMaxSelectedFiles(i);
        }
        if (z) {
            B1(this.f2);
        }
    }

    @Override // nx0
    public final void m0() {
        if (this.v2.s()) {
            dismiss();
        }
    }

    public final void m1() {
        if (!this.N3) {
            d82 d82Var = new d82(5, this, this.J0, getContext());
            this.N1 = d82Var;
            B1(d82Var);
        }
        if (this.e2 == null) {
            g32 g32Var = new g32(this, this.J0, getContext());
            this.e2 = g32Var;
            this.t2[2] = g32Var;
            g32Var.setupBlurredSearchField(this.E4);
            this.e2.setDelegate(new b12(this));
        }
        e eVar = this.Z1;
        if (eVar instanceof cv1) {
            TLRPC.Chat chat = ((cv1) eVar).e;
            this.e2.setMultipleSelectionAllowed(chat == null || gd2.N(chat) || !chat.slowmode_enabled);
        }
        B1(this.e2);
    }

    public final void n1(boolean z) {
        if (!this.H3 && z) {
            d82 d82Var = new d82(4, this, this.J0, getContext());
            this.N1 = d82Var;
            B1(d82Var);
        }
        boolean z2 = false;
        if (this.j2 == null) {
            z32 z32Var = new z32(this.H1 ? 2 : 0, this, this.J0, getContext());
            this.j2 = z32Var;
            this.t2[4] = z32Var;
            z32Var.setDelegate(new c12(this));
        }
        int i = 1;
        if (this.B1) {
            this.j2.setMaxSelectedFiles(1);
        } else {
            e eVar = this.Z1;
            if (eVar instanceof cv1) {
                TLRPC.Chat chat = ((cv1) eVar).e;
                z32 z32Var2 = this.j2;
                if ((chat == null || gd2.N(chat) || !chat.slowmode_enabled) && this.E3 == null) {
                    i = -1;
                }
                z32Var2.setMaxSelectedFiles(i);
            } else {
                this.j2.setMaxSelectedFiles(this.P3);
                z32 z32Var3 = this.j2;
                if (!this.H1 && !this.Q1) {
                    z2 = true;
                }
                z32Var3.setCanSelectOnlyImageFiles(z2);
            }
        }
        z32 z32Var4 = this.j2;
        z32Var4.e0 = this.H1;
        if (z) {
            B1(z32Var4);
        }
    }

    @Override // nx0, android.app.Dialog
    public final void onBackPressed() {
        if (this.M1.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
                return;
            }
            return;
        }
        x10 x10Var = this.U2;
        if (x10Var.o0) {
            x10Var.o(true);
            return;
        }
        if (this.v2.k()) {
            return;
        }
        if (V0() == null || !V0().e) {
            super.onBackPressed();
        } else {
            V0().k(true);
        }
    }

    @Override // nx0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.Z1;
        if (eVar != null) {
            hl.m3(this, eVar.isLightStatusBar());
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.v2.G(i)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // nx0, android.app.Dialog
    public final void onStart() {
        super.onStart();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).A0.add(this.M1);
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
            ((LaunchActivity) context).A0.remove(this.M1);
        }
    }

    public final void p1() {
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewGroup.setVisibility(4);
        }
        x10 x10Var = this.U2;
        int i = 1;
        if (x10Var.o0) {
            x10Var.o(true);
        }
        this.e2 = null;
        this.m2 = null;
        this.f2 = null;
        this.g2 = null;
        this.h2 = null;
        this.i2 = null;
        this.j2 = null;
        this.q2 = null;
        while (true) {
            k12[] k12VarArr = this.t2;
            if (i >= k12VarArr.length) {
                break;
            }
            k12 k12Var = k12VarArr[i];
            if (k12Var != null) {
                k12Var.p();
                this.b.removeView(k12VarArr[i]);
                k12VarArr[i] = null;
            }
            i++;
        }
        E1(false, false);
        super.H();
        if (this.r2) {
            this.r2 = false;
            this.s2 = 0.0f;
            e eVar = this.Z1;
            if (eVar == null || eVar.getFragmentView() == null) {
                return;
            }
            View fragmentView = eVar.getFragmentView();
            WeakHashMap weakHashMap = hlc.a;
            xkc.c(fragmentView);
        }
    }

    @Override // nx0
    public final void q0() {
        super.q0();
        try {
            I0();
            rl0 rl0Var = this.V1;
            if (rl0Var != null) {
                rl0Var.updateColors();
            }
            int v0 = xrb.v0(xrb.j5, this.J0);
            r7 r7Var = this.h3;
            if (r7Var == null || v0 == this.o4) {
                return;
            }
            this.o4 = v0;
            r7Var.setIconColor(v0);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final boolean q1(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.F3) {
            return false;
        }
        e eVar = this.Z1;
        if (eVar instanceof cv1) {
            cv1 cv1Var = (cv1) eVar;
            TLRPC.Chat chat = cv1Var.e;
            if (cv1Var.i() != null || ((gd2.T(chat) && chat.megagroup) || !gd2.T(chat))) {
                ef7.s1(this.G3).X3.edit().putBoolean("silent_" + cv1Var.a(), !z).commit();
            }
        }
        if (H0(V0().getText())) {
            return true;
        }
        F0();
        if (this.q1.f) {
            this.F3 = true;
            this.W3.H0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long W0 = W0();
        k12 k12Var = this.v2;
        return jj.Y(this.G3, W0, S0() + (k12Var != null ? k12Var.getSelectedItemsCount() : 1), new ngc() { // from class: m02
            @Override // ngc
            public final void a(Object obj) {
                s12 s12Var = s12.this;
                s12Var.F3 = true;
                s12Var.W3.H0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    public final void r1(boolean z, boolean z2) {
        this.l1.a(z, z2);
        vu3 V0 = V0();
        this.W1 = z;
        vu3 V02 = V0();
        final byte b = 1;
        final boolean z3 = this.A2.getTag() != null;
        k12 k12Var = this.v2;
        final boolean z4 = this.W1 && (k12Var == this.d2 || k12Var == this.k2);
        q02 q02Var = this.L2;
        t02 t02Var = this.z2;
        if (z2) {
            q02Var.setVisibility(z3 ? 0 : 8);
            ViewPropertyAnimator duration = q02Var.animate().alpha((z4 && z3) ? 1.0f : 0.0f).setDuration(320L);
            v43 v43Var = v43.h;
            duration.setInterpolator(v43Var).setUpdateListener(new b02(this, r3)).withEndAction(new Runnable(this) { // from class: c02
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
                            if (!z6 || !z5) {
                                s12Var.L2.setVisibility(8);
                            }
                            s12Var.M1();
                            break;
                        default:
                            if (z6 || !z5) {
                                s12Var.z2.setVisibility(8);
                                break;
                            }
                    }
                }
            }).start();
            t02Var.setVisibility(0);
            t02Var.animate().translationY((z4 || !z3) ? t02Var.getMeasuredHeight() : 0.0f).alpha((z4 || !z3) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(v43Var).setUpdateListener(new b02(this, b)).withEndAction(new Runnable(this) { // from class: c02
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
                            if (!z6 || !z5) {
                                s12Var.L2.setVisibility(8);
                            }
                            s12Var.M1();
                            break;
                        default:
                            if (z6 || !z5) {
                                s12Var.z2.setVisibility(8);
                                break;
                            }
                    }
                }
            }).start();
        } else {
            q02Var.setVisibility((z4 && z3) ? 0 : 8);
            q02Var.setAlpha((z4 && z3) ? 1.0f : 0.0f);
            M1();
            t02Var.setAlpha((z4 || !z3) ? 0.0f : 1.0f);
            t02Var.setTranslationY((z4 || !z3) ? t02Var.getMeasuredHeight() : 0.0f);
            t02Var.setVisibility((z4 || !z3) ? (byte) 8 : (byte) 0);
        }
        if (V0 != V02) {
            V0.k(true);
            V02.setText(hm.cloneSpans(V0.getText()));
            V02.getEditText().setAllowTextEntitiesIntersection(V0.getEditText().getAllowTextEntitiesIntersection());
            if (V0.getEditText().isFocused()) {
                V02.getEditText().requestFocus();
                V02.getEditText().setSelection(V0.getEditText().getSelectionStart(), V0.getEditText().getSelectionEnd());
            }
        }
        hl.d3(new vq0(this, b));
    }

    @Override // nx0
    public final void s0(boolean z) {
        this.r0 = true;
    }

    public final void s1(int i, a77 a77Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (a77Var != null && (chatAttachAlertPhotoLayout = this.d2) != null) {
            chatAttachAlertPhotoLayout.b0();
        }
        if (this.E3 == a77Var && this.D3 == i) {
            return;
        }
        this.E3 = a77Var;
        if (a77Var != null && a77Var.z2()) {
            i = this.E3.I3() ? 2 : this.E3.U2() ? 1 : 0;
        }
        this.D3 = i;
        if (this.E3 != null) {
            this.P3 = 1;
            this.Q3 = false;
        } else {
            this.P3 = -1;
            this.Q3 = true;
        }
        this.x3.f();
        G1(0);
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        super.show();
        this.F3 = false;
        e eVar = this.Z1;
        if (eVar instanceof cv1) {
            this.i0 = ((cv1) eVar).W7();
        }
        H1();
        this.p3 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.G0 = -1;
            int o = fn2.o(xrb.v0(xrb.a7, this.J0), 0);
            this.H0 = o;
            hl.p3(this, o, false, null);
            hl.j3(this, ((double) hl.B(this.H0)) > 0.721d);
        }
        if (this.j4) {
            this.j4 = false;
            x10 x10Var = this.U2;
            x10Var.updateColors();
            x10Var.invalidate();
            e1();
        }
    }

    public final void t1(float f) {
        int i;
        float translationY = this.b.getTranslationY() - this.s2;
        this.s2 = this.b.getHeight() * f;
        this.b.setTranslationY(translationY);
        m42 m42Var = this.q2;
        if (m42Var != null) {
            m42Var.setSendTransitionProgress(f);
        }
        if (this.p0) {
            i = Math.round((1.0f - f) * this.q0);
        } else {
            i = 0;
        }
        this.Z.setAlpha(i);
        this.D0 = 1.0f - f;
        this.c.invalidate();
    }

    public final void u1(int i, boolean z) {
        if (this.E3 != null) {
            return;
        }
        this.P3 = i;
        this.Q3 = z;
    }

    public final void v1(float f) {
        int o = fn2.o(xrb.v0(xrb.a7, this.J0), Math.min(lq7.d4, Math.max(0, (int) (f * 255.0f))));
        this.H0 = o;
        hl.p3(this, o, false, null);
        hl.j3(this, ((double) hl.B(this.H0)) > 0.721d);
        this.c.invalidate();
    }

    @Override // nx0
    public final void w() {
        this.v2.x();
        hl.h2(xd6.M0(2131754917, "AccDescrAttachButton"));
        this.p3 = true;
        if (this.J3 || this.I3) {
            return;
        }
        G0();
    }

    public final void w1(String str) {
        this.N2 = (byte) 1;
        this.z1 = true;
        this.P2 = false;
        this.J3 = false;
        this.u3.setVisibility(8);
        this.g3.setText(str);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
        if (chatAttachAlertPhotoLayout != null) {
            s12 s12Var = chatAttachAlertPhotoLayout.b;
            chatAttachAlertPhotoLayout.l1 = (s12Var.N2 == 0 || s12Var.z1) ? false : true;
        }
    }

    @Override // ix0
    public final boolean x() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x1(boolean z) {
        boolean z2;
        byte b = 1;
        if (z) {
            e eVar = this.Z1;
            if ((eVar instanceof cv1) && !((cv1) eVar).x()) {
                z2 = true;
                if (this.y4 == z2) {
                    if (z2) {
                        ef7.s1(this.G3).Q1().b();
                    }
                    this.y4 = z2;
                    ImageView imageView = this.v1;
                    imageView.setVisibility(0);
                    ImageView imageView2 = this.x1;
                    imageView2.setVisibility(0);
                    ViewPropertyAnimator scaleY = imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f);
                    v43 v43Var = v43.h;
                    scaleY.setInterpolator(v43Var).setDuration(420L).withEndAction(new k02(this, z2, b)).start();
                    imageView2.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(v43Var).setDuration(420L).withEndAction(new k02(this, z2, (byte) 2)).start();
                    if (z2) {
                        hc hcVar = this.w1;
                        Objects.requireNonNull(hcVar);
                        imageView.postDelayed(new gc(hcVar, (byte) 1), 220L);
                        hc hcVar2 = this.y1;
                        Objects.requireNonNull(hcVar2);
                        imageView2.postDelayed(new gc(hcVar2, (byte) 1), 220L);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z2 = false;
        if (this.y4 == z2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y1(long j, String str, boolean z, boolean z2) {
        TLRPC.ChatFull N0;
        TLRPC.Peer peer;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        LongSparseArray longSparseArray = this.u2;
        byte b = 1;
        if (longSparseArray.get(j) != null && Objects.equals(str, ((o22) longSparseArray.get(j)).getStartCommand())) {
            o22 o22Var = (o22) longSparseArray.get(j);
            if (o22Var.I) {
                o22Var.I = false;
            }
            if (longSparseArray.get(j) == null) {
                ((o22) longSparseArray.get(j)).K.setSwipeOffsetAnimationDisallowed(true);
                C1((k12) longSparseArray.get(j), -j, z2);
                if (z) {
                    o22 o22Var2 = (o22) longSparseArray.get(j);
                    TLRPC.User X1 = ef7.s1(o22Var2.G).X1(Long.valueOf(o22Var2.w));
                    ArrayList<TLRPC.TL_attachMenuBot> arrayList = qu6.d0(o22Var2.G).b.bots;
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
                        if (tL_attachMenuBot.bot_id == o22Var2.w) {
                            break;
                        }
                    }
                    if (tL_attachMenuBot != null) {
                        hl.e3(new gy1(o22Var2, tL_attachMenuBot.show_in_side_menu ? tL_attachMenuBot.show_in_attach_menu ? xd6.a0("BotAttachMenuShortcatAddedAttachAndSide", null, 2131753123, X1.first_name) : xd6.a0("BotAttachMenuShortcatAddedSide", null, 2131753122, X1.first_name) : xd6.a0("BotAttachMenuShortcatAddedAttach", null, 2131753124, X1.first_name), (byte) 11), 200L);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        e eVar = this.Z1;
        if (eVar instanceof cv1) {
            Context context = getContext();
            trb trbVar = this.J0;
            o22 o22Var3 = new o22(this, trbVar, context);
            o22Var3.V = new d22(o22Var3, (byte) 2);
            r7 a = o22Var3.b.U2.t().a(0, R.drawable.ic_ab_other);
            o22Var3.L = a;
            a.e(R.id.menu_open_bot, R.drawable.msg_bot, xd6.M0(2131752885, null));
            a8 e = a.e(R.id.menu_settings, R.drawable.msg_settings, xd6.M0(2131752870, null));
            o22Var3.M = e;
            e.setVisibility(8);
            a.e(R.id.menu_reload_page, R.drawable.msg_retry, xd6.M0(2131752884, null));
            a8 e2 = a.e(R.id.menu_add_to_home_screen_bot, R.drawable.msg_home, xd6.M0(2131754383, null));
            o22Var3.N = e2;
            e2.setVisibility(8);
            a.e(R.id.menu_tos_bot, R.drawable.menu_intro, xd6.M0(2131752867, null));
            a.e(R.id.menu_report_bot, R.drawable.msg_report, xd6.M0(2131752883, null));
            a.e(R.id.menu_delete_bot, R.drawable.msg_delete, xd6.M0(2131752888, null));
            pw0 pw0Var = new pw0(o22Var3, context, trbVar, xrb.v0(xrb.h5, o22Var3.a), (byte) 1);
            o22Var3.n = pw0Var;
            ow0 ow0Var = new ow0(b, context, o22Var3);
            o22Var3.K = ow0Var;
            ow0Var.addView(pw0Var, rwe.c(-1.0f, -1));
            ow0Var.setScrollListener(new d22(o22Var3, (byte) 3));
            ow0Var.setScrollEndListener(new d22(o22Var3, (byte) 4));
            ow0Var.setDelegate(new f22(o22Var3));
            ow0Var.setIsKeyboardVisible(new f22(o22Var3));
            o22Var3.addView(ow0Var, rwe.c(-1.0f, -1));
            i22 i22Var = new i22(context, trbVar);
            o22Var3.J = i22Var;
            o22Var3.addView(i22Var, rwe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 84.0f));
            pw0Var.setWebViewProgressListener(new gw(o22Var3, (byte) 5));
            lq7.e().b(o22Var3, lq7.q4);
            longSparseArray.put(j, o22Var3);
            ((o22) longSparseArray.get(j)).setDelegate(new x02(this, o22Var3, str, j));
            cv1 cv1Var = (cv1) eVar;
            a77 replyingMessageObject = cv1Var.a0.getReplyingMessageObject();
            o22 o22Var4 = (o22) longSparseArray.get(j);
            long a2 = cv1Var.a();
            int i2 = replyingMessageObject != null ? replyingMessageObject.k.id : 0;
            long i7 = cv1Var.i7();
            pw0 pw0Var2 = o22Var4.n;
            int i3 = this.G3;
            o22Var4.G = i3;
            o22Var4.x = a2;
            o22Var4.w = j;
            o22Var4.E = i2;
            o22Var4.F = i7;
            o22Var4.H = str;
            a8 a8Var = o22Var4.N;
            if (a8Var != null) {
                qu6.d0(i3);
                a8Var.setVisibility(0);
            }
            pw0Var2.setBotUser(ef7.s1(i3).X1(Long.valueOf(j)));
            pw0Var2.p(i3, j);
            TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
            tL_messages_requestWebView.peer = ef7.s1(i3).j1(a2);
            tL_messages_requestWebView.bot = ef7.s1(i3).o1(j);
            tL_messages_requestWebView.silent = false;
            tL_messages_requestWebView.platform = "android";
            if (a2 < 0 && (N0 = ef7.s1(i3).N0(-a2)) != null && (peer = N0.default_send_as) != null) {
                tL_messages_requestWebView.send_as = ef7.s1(i3).m1(peer);
                tL_messages_requestWebView.flags |= TLObject.FLAG_13;
            }
            if (str != null) {
                tL_messages_requestWebView.start_param = str;
                tL_messages_requestWebView.flags |= 8;
            }
            if (i2 != 0) {
                kba.B(i3);
                TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                tL_inputReplyToMessage.reply_to_msg_id = i2;
                tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                if (i7 != 0) {
                    tL_inputReplyToMessage.monoforum_peer_id = ef7.s1(i3).j1(i7);
                    tL_messages_requestWebView.reply_to.flags |= 32;
                }
                tL_messages_requestWebView.flags |= 1;
            } else if (i7 != 0) {
                TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                tL_inputReplyToMonoForum.monoforum_peer_id = ef7.s1(i3).j1(i7);
                tL_messages_requestWebView.flags |= 1;
            }
            JSONObject u = xw0.u(o22Var4.a, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_messages_requestWebView.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_messages_requestWebView.flags |= 4;
            }
            ConnectionsManager.getInstance(i3).sendRequest(tL_messages_requestWebView, new g22(o22Var4, i3, (byte) 0));
            lq7.f(i3).b(o22Var4, lq7.z1);
        }
        if (longSparseArray.get(j) == null) {
        }
    }

    public final void z1(e eVar) {
        if ((eVar instanceof cv1) && gd2.V(((cv1) eVar).e)) {
            new e31(this.o3, this.J0).f(ef7.s1(this.G3).l4.q1.f(), new gy1(this, eVar, (byte) 5)).j();
        }
    }

    @Override // d94
    public final void X(float f, int i) {
    }

    public s12(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
