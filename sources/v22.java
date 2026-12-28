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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class v22 extends xz implements uv7, yy0, kc4 {
    public final fo0 A0;
    public t32 A1;
    public boolean A2;
    public int A3;
    public boolean A4;
    public final ej9 B0;
    public t82 B1;
    public final f22 B2;
    public boolean B3;
    public File B4;
    public wv1 C0;
    public c52 C1;
    public Object C2;
    public float C3;
    public double[] C4;
    public final vo D0;
    public c52 D1;
    public boolean D2;
    public ValueAnimator D3;
    public boolean D4;
    public final vo E0;
    public h92 E1;
    public final s12 E2;
    public int E3;
    public boolean E4;
    public final ImageView F0;
    public m52 F1;
    public final t12 F2;
    public int F3;
    public o1 F4;
    public final qd G0;
    public boolean G1;
    public final tb6 G2;
    public boolean G3;
    public boolean G4;
    public final ImageView H0;
    public float H1;
    public final o22 H2;
    public RecyclerView H3;
    public ze H4;
    public final qd I0;
    public final j22[] I1;
    public boolean I2;
    public int I3;
    public boolean I4;
    public boolean J0;
    public final LongSparseArray J1;
    public final RadialProgressView J2;
    public int J3;
    public ad1 J4;
    public boolean K0;
    public j22 K1;
    public boolean K2;
    public int K3;
    public final r55 K4;
    public boolean L0;
    public j22 L1;
    public final vo L2;
    public int L3;
    public final u65 L4;
    public int M0;
    public final in0 M1;
    public float M2;
    public RecyclerView M3;
    public final z65 M4;
    public d N0;
    public final in0 N1;
    public int N2;
    public final x N3;
    public final kn0 N4;
    public int O0;
    public final u12 O1;
    public xa7 O2;
    public boolean O3;
    public final cd0 O4;
    public int P0;
    public final s12 P1;
    public boolean P2;
    public final int[] P3;
    public int P4;
    public boolean Q0;
    public final v12 Q1;
    public final int Q2;
    public final int[] Q3;
    public boolean R0;
    public final ImageView R1;
    public boolean R2;
    public final em1 R3;
    public boolean S0;
    public final int[] S1;
    public boolean S2;
    public View S3;
    public boolean T0;
    public final s12 T1;
    public boolean T2;
    public final d22 T3;
    public mu5 U0;
    public final z12 U1;
    public boolean U2;
    public xxa U3;
    public boolean V0;
    public final TextPaint V1;
    public boolean V2;
    public AnimatorSet V3;
    public final a88 W0;
    public final RectF W1;
    public boolean W2;
    public up1 W3;
    public i92 X0;
    public final Paint X1;
    public boolean X2;
    public ValueAnimator X3;
    public ou5 Y0;
    public AnimatorSet Y1;
    public boolean Y2;
    public int Y3;
    public boolean Z0;
    public long Z1;
    public int Z2;
    public int Z3;
    public boolean a1;
    public final r12 a2;
    public boolean a3;
    public boolean a4;
    public r42 b1;
    public final x12 b2;
    public boolean b3;
    public int b4;
    public c32 c1;
    public byte c2;
    public float c3;
    public int c4;
    public long d1;
    public wh0 d2;
    public float d3;
    public final ec d4;
    public boolean e1;
    public boolean e2;
    public ValueAnimator e3;
    public final lz e4;
    public final i65 f1;
    public boolean f2;
    public int f3;
    public boolean f4;
    public final i65 g1;
    public boolean g2;
    public p22 g3;
    public final Paint g4;
    public final q12 h1;
    public final float h2;
    public b82 h3;
    public final ArrayList h4;
    public final Rect i1;
    public long i2;
    public final yz i3;
    public int i4;
    public final ArrayList j1;
    public final a j2;
    public boolean j3;
    public float j4;
    public boolean k1;
    public final mta k2;
    public final boolean k3;
    public final fo0 k4;
    public float l1;
    public final n52 l2;
    public boolean l3;
    public boolean l4;
    public final d22 m1;
    public boolean m2;
    public final ArrayList m3;
    public j22 m4;
    public final e n1;
    public vta n2;
    public final Rect n3;
    public CharSequence n4;
    public final boolean o1;
    public final tta o2;
    public boolean o3;
    public Runnable o4;
    public ry1 p1;
    public final tta p2;
    public int p3;
    public byte p4;
    public dz0 q1;
    public final tta q2;
    public final ArrayList q3;
    public int q4;
    public boolean r1;
    public final tta r2;
    public final r22 r3;
    public final RectF r4;
    public final ChatAttachAlertPhotoLayout s1;
    public AnimatorSet s2;
    public View[] s3;
    public final RectF s4;
    public i42 t1;
    public final r7 t2;
    public boolean t3;
    public boolean t4;
    public f32 u1;
    public final yn7 u2;
    public boolean u3;
    public float u4;
    public final fo0 v0;
    public o82 v1;
    public final r7 v2;
    public boolean v3;
    public boolean v4;
    public final fo0 w0;
    public o82 w1;
    public ym5 w2;
    public final rs0 w3;
    public boolean w4;
    public final fo0 x0;
    public a62 x1;
    public final r7 x2;
    public j22 x3;
    public boolean x4;
    public final fo0 y0;
    public b52 y1;
    public final vy0 y2;
    public boolean y3;
    public y52 y4;
    public final fo0 z0;
    public o72 z1;
    public final r7 z2;
    public int z3;
    public boolean z4;

    public v22(Context context, e eVar, boolean z, boolean z2, boolean z3, final wie wieVar) {
        super(context, wieVar);
        kn0 kn0Var;
        kn0 kn0Var2;
        u65 u65Var;
        d75 d75Var;
        d75 d75Var2;
        r55 r55Var;
        int i;
        h63 h63Var = h63.h;
        this.v0 = new fo0(0, this, h63Var, 380L, false);
        this.w0 = new fo0(1, this, h63Var, 380L, false);
        this.x0 = new fo0(2, this, h63Var, 380L, false);
        this.y0 = new fo0(3, this, h63Var, 380L, false);
        this.z0 = new fo0(4, this, h63Var, 380L, true);
        this.A0 = new fo0(5, this, h63Var, 320L, false);
        ej9 ej9Var = new ej9(new b12(this, (byte) 1), h63Var, 380L);
        this.B0 = ej9Var;
        this.Q0 = false;
        this.R0 = false;
        this.S0 = false;
        this.T0 = false;
        this.i1 = new Rect();
        this.j1 = new ArrayList();
        this.l1 = 0.0f;
        this.m1 = new d22(this, (byte) 0);
        this.r1 = false;
        j22[] j22VarArr = new j22[14];
        this.I1 = j22VarArr;
        this.J1 = new LongSparseArray();
        this.S1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.V1 = textPaint;
        this.W1 = new RectF();
        this.X1 = new Paint(1);
        this.g2 = true;
        this.h2 = 1.0f;
        yu9 yu9Var = new yu9((Object) this, (byte) 20);
        this.m2 = true;
        this.I2 = false;
        this.K2 = false;
        int i2 = b6f.w0;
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
        this.f3 = nm.M(85.0f);
        this.i3 = new yz();
        new Paint(1);
        this.l3 = false;
        ArrayList arrayList = new ArrayList();
        this.m3 = arrayList;
        Rect rect = new Rect();
        this.n3 = rect;
        this.q3 = new ArrayList();
        this.r3 = new r22();
        this.w3 = new rs0(this, (byte) 4);
        this.C3 = 1.0f;
        pp6 pp6Var = new pp6(this, (byte) 19);
        this.N3 = new x(this, (byte) 17);
        this.P3 = new int[2];
        this.Q3 = new int[2];
        this.R3 = new em1(this, (byte) 3);
        this.T3 = new d22(this, (byte) 1);
        this.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.c4 = TLObject.FLAG_31;
        this.d4 = new ec(this, (byte) 5);
        this.g4 = new Paint();
        this.h4 = new ArrayList();
        this.k4 = new fo0(6, this, h63.f, 180L, false);
        this.r4 = new RectF();
        this.s4 = new RectF();
        this.u4 = Float.NaN;
        this.w4 = true;
        this.x4 = false;
        this.G4 = false;
        this.I4 = false;
        z65 z65Var = new z65();
        this.M4 = z65Var;
        z65Var.a(aje.u0(aje.X5, this.a));
        this.e.G.add(new a65(z65Var, new b12(this, (byte) 10)));
        if (Build.VERSION.SDK_INT < 31 || !fna.f()) {
            this.K4 = null;
            u65 u65Var2 = b75.a;
            this.L4 = u65Var2;
            kn0Var = new kn0(z65Var, z65Var, z65Var);
            this.N4 = kn0Var;
            kn0Var2 = new kn0(z65Var, z65Var, z65Var);
            u65Var = u65Var2;
            d75Var = null;
            d75Var2 = null;
            r55Var = null;
        } else {
            r55 r55Var2 = new r55();
            this.K4 = r55Var2;
            d75 d75Var3 = new d75(z65Var);
            d75Var3.f = z65Var;
            d75Var3.h = r55Var2.d(2);
            d75Var = new d75(null);
            d75Var.f = z65Var;
            d75Var.h = r55Var2.d(3);
            u65 d = r55Var2.d(1);
            this.L4 = d;
            kn0Var = new kn0(d75Var3, d75Var, z65Var);
            this.N4 = kn0Var;
            kn0Var.k = true;
            int M = crh.e(262144) ? nm.M(8.0f) : nm.M(48.0f);
            kn0Var.d = M;
            kn0Var.e = M;
            kn0Var2 = new kn0(d75Var, d75Var, z65Var);
            r55Var = r55Var2;
            kn0Var2.k = true;
            int M2 = nm.M(48.0f);
            kn0Var2.d = M2;
            kn0Var2.e = M2;
            u65Var = d;
            d75Var2 = d75Var3;
        }
        this.O4 = new cd0(this, (byte) 4);
        this.e4 = new lz(this.s, this.r);
        this.i4 = aje.u0(aje.b5, this.a);
        this.k3 = z;
        this.o1 = (eVar instanceof yv1) && eVar.isInBubbleMode();
        this.I = new OvershootInterpolator(0.7f);
        this.n1 = eVar;
        this.x = this;
        yv7.f(i2).b(this, yv7.V0);
        yv7.f(i2).b(this, yv7.f5);
        yv7.f(i2).b(this, yv7.o5);
        yv7.f(i2).b(this, yv7.H1);
        arrayList.add(rect);
        f22 f22Var = new f22(this, context);
        this.B2 = f22Var;
        f22Var.setDelegate(new g22(this));
        this.d = f22Var;
        f22Var.addOnAttachStateChangeListener(new ge(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        f22 f22Var2 = this.d;
        int i3 = this.w;
        f22Var2.setPadding(i3, 0, i3, 0);
        a aVar = new a(context, wieVar);
        this.j2 = aVar;
        aVar.g1 = true;
        aVar.setForcedMenuWidth(nm.M(46.0f));
        aVar.setBackButtonDrawable(new ff0(false));
        int i4 = aje.d5;
        cke.l(aVar, 1, i4, wieVar);
        d75 d75Var4 = d75Var;
        int i5 = aje.C5;
        cke.l(aVar, 3, i5, wieVar);
        cke.l(aVar, 5, i4, wieVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new h22(this, (byte) 0));
        mta mtaVar = new mta(context, wieVar);
        this.k2 = mtaVar;
        kn0 kn0Var3 = kn0Var;
        mtaVar.setBackButtonDrawable(new ff0(false));
        mtaVar.setTitleGlass(true);
        mtaVar.setAlpha(0.0f);
        mtaVar.setVisibility(4);
        mtaVar.setMenuOverlayProvider(new wh0(this, (byte) 1));
        this.l2 = new n52(aVar, mtaVar, yu9Var);
        mtaVar.setActionBarMenuOnItemClick(new h22(this, (byte) 1));
        tta a = mtaVar.E().a(-100, R.drawable.ic_ab_other);
        this.o2 = a;
        a.setContentDescription(ki6.M0(2131754834, null));
        a.Y(false, false);
        sta menu = mtaVar.getMenu();
        yn7 yn7Var = new yn7();
        this.u2 = yn7Var;
        menu.getClass();
        tta b = menu.b(-101, 0, null, yn7Var, nm.M(48.0f), null);
        this.p2 = b;
        b.setContentDescription(ki6.M0(2131754834, null));
        b.Y(false, false);
        tta a2 = mtaVar.getMenu().a(-102, R.drawable.outline_header_search);
        this.q2 = a2;
        a2.setContentDescription(ki6.M0(2131745398, null));
        a2.Y(false, false);
        tta a3 = mtaVar.getMenu().a(-103, R.drawable.ic_ab_other);
        this.r2 = a3;
        a3.setContentDescription(ki6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        d75 d75Var5 = d75Var2;
        u65 u65Var3 = u65Var;
        kn0 kn0Var4 = kn0Var2;
        r7 r7Var = new r7(context, null, 0, aje.u0(i4, this.a), false, wieVar);
        this.t2 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(R.drawable.ic_ab_other);
        r7Var.setContentDescription(ki6.M0(2131754834, null));
        r7Var.setVisibility(4);
        r7Var.setAlpha(0.0f);
        r7Var.setScaleX(0.6f);
        r7Var.setScaleY(0.6f);
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new b12(this, (byte) 11));
        r7Var.setAdditionalYOffset(nm.M(72.0f));
        r7Var.setTranslationX(nm.M(1.0f));
        wu9 d0 = aje.d0(aje.u0(i5, this.a), 6, -1);
        yje M3 = cke.M(i5);
        r7Var.setBackground(d0);
        cke.j(r7Var, d0, null, M3, wieVar);
        r7 r7Var2 = new r7(context, null, 0, aje.u0(i4, this.a), false, wieVar);
        this.v2 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(new yn7());
        r7Var2.setContentDescription(ki6.M0(2131754834, null));
        r7Var2.setVisibility(8);
        r7Var2.setAlpha(0.0f);
        r7Var2.setScaleX(0.6f);
        r7Var2.setScaleY(0.6f);
        r7Var2.setAdditionalYOffset(nm.M(72.0f));
        r7Var2.setTranslationX(-nm.M(3.0f));
        wu9 d02 = aje.d0(aje.u0(i5, this.a), 6, -1);
        yje M4 = cke.M(i5);
        r7Var2.setBackground(d02);
        cke.j(r7Var2, d02, null, M4, wieVar);
        final byte b2 = 4;
        r7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: f12
            public final /* synthetic */ v22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p32 p32Var;
                byte b3 = b2;
                v22 v22Var = this.b;
                switch (b3) {
                    case 0:
                        long j = v22Var.i2;
                        if (j < 0 && (p32Var = (p32) v22Var.J1.get(-j)) != null) {
                            hx0 webViewContainer = p32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = v22Var.k1;
                        if (!z4) {
                            v22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = v22Var.k1;
                        if (z5) {
                            v22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        v22Var.H0();
                        break;
                    default:
                        if (v22Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v22Var.s1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof uu6) {
                                        uu6 uu6Var = (uu6) entry.getValue();
                                        if (uu6Var.d()) {
                                            uu6Var.O = Boolean.valueOf(j0);
                                            for (int i6 = 0; i6 < chatAttachAlertPhotoLayout.T.getChildCount(); i6++) {
                                                View childAt = chatAttachAlertPhotoLayout.T.getChildAt(i6);
                                                if (childAt instanceof lg8) {
                                                    lg8 lg8Var = (lg8) childAt;
                                                    if (lg8Var.getPhotoEntry() == uu6Var) {
                                                        lg8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                fna.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout.X0();
                            }
                            v22Var.r1(true);
                            tta ttaVar = v22Var.p2;
                            mta mtaVar2 = v22Var.k2;
                            ym5 ym5Var = v22Var.w2;
                            if (ym5Var != null) {
                                ym5Var.f(true);
                            }
                            ym5 ym5Var2 = new ym5(v22Var.getContext(), 1);
                            v22Var.w2 = ym5Var2;
                            ym5Var2.v(nm.X2(ki6.M0(!j0 ? 2131748471 : 2131748472, null)));
                            v22Var.w2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                            v22Var.w2.q(1.0f, -((v22Var.d.getWidth() - ((ttaVar.getWidth() / 2.0f) + (ttaVar.getX() + (mtaVar2.getMenu().getTranslationX() + mtaVar2.getMenu().getX())))) - nm.M(14.0f)));
                            v22Var.w2.setTranslationY(((mtaVar2.getTranslationY() + v22Var.i3.f) + v22Var.N0()) - nm.M(54.0f));
                            ym5 ym5Var3 = v22Var.w2;
                            ym5Var3.u0 = new az1(v22Var, ym5Var2, (byte) 5);
                            v22Var.d.addView(ym5Var3, nqh.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            v22Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        if (eVar != null) {
            r7 r7Var3 = new r7(context, null, 0, aje.u0(i4, this.a), false, wieVar);
            this.x2 = r7Var3;
            r7Var3.setLongClickEnabled(false);
            r7Var3.setIcon(R.drawable.outline_header_search);
            r7Var3.setContentDescription(ki6.M0(2131745398, null));
            r7Var3.setVisibility(4);
            r7Var3.setAlpha(0.0f);
            r7Var3.setTranslationX(-nm.M(42.0f));
            wu9 d03 = aje.d0(aje.u0(i5, this.a), 6, -1);
            yje M5 = cke.M(i5);
            r7Var3.setBackground(d03);
            cke.j(r7Var3, d03, null, M5, wieVar);
            r7Var3.setOnClickListener(new w6(this, z2, (byte) 2));
        }
        r7 r7Var4 = new r7(context, null, 0, aje.u0(i4, this.a), false, wieVar);
        this.z2 = r7Var4;
        r7Var4.setLongClickEnabled(false);
        r7Var4.setIcon(R.drawable.ic_ab_other);
        r7Var4.setContentDescription(ki6.M0(2131754834, null));
        r7Var4.setVisibility(8);
        wu9 d04 = aje.d0(aje.u0(i5, this.a), 3, -1);
        yje M6 = cke.M(i5);
        r7Var4.setBackground(d04);
        cke.j(r7Var4, d04, null, M6, wieVar);
        final byte b3 = 0;
        r7Var4.e(1, R.drawable.msg_addbot, ki6.M0(2131744330, null)).setOnClickListener(new View.OnClickListener(this) { // from class: e12
            public final /* synthetic */ v22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                wie wieVar2 = wieVar;
                final v22 v22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c = 1;
                char c2 = 1;
                switch (b4) {
                    case 0:
                        v22Var.k2.x(true);
                        PhotoViewer s0 = PhotoViewer.s0();
                        e eVar2 = v22Var.n1;
                        s0.U1(null, eVar2, wieVar2);
                        PhotoViewer.s0().V1(v22Var);
                        PhotoViewer s02 = PhotoViewer.s0();
                        int i6 = v22Var.Z2;
                        boolean z4 = v22Var.a3;
                        s02.h = i6;
                        s02.n = z4;
                        if (!v22Var.g3.a0()) {
                            nm.x1(eVar2.getFragmentView().findFocus());
                            v22Var.j(v22Var.b.findFocus());
                        }
                        File w = kgb.w(v22Var.Q2, "webp");
                        Point point = nm.q;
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
                            tg4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        uu6 uu6Var = new uu6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(uu6Var);
                        PhotoViewer.s0().p1(arrayList2, 0, 11, false, new p12(v22Var, uu6Var), eVar2 instanceof yv1 ? (yv1) eVar2 : null);
                        if (v22Var.K0) {
                            PhotoViewer.s0().U(null, null, true, v22Var.N0);
                            break;
                        }
                        break;
                    case 1:
                        v12 v12Var = v22Var.Q1;
                        if (v12Var != null) {
                            gj7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(v22Var.getContext(), wieVar2);
                            a1Var.l1(v12Var.getText());
                            final char c3 = c2 == true ? 1 : 0;
                            a1Var.d2 = new d8f() { // from class: g12
                                @Override // d8f
                                public final void a(Object obj) {
                                    byte b5 = c3;
                                    v22 v22Var2 = v22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b5) {
                                        case 0:
                                            x12 x12Var = v22Var2.b2;
                                            x12Var.setText(charSequence);
                                            x12Var.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            v12 v12Var2 = v22Var2.Q1;
                                            v12Var2.setText(charSequence);
                                            v12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var.j1(v22Var.d1, v22Var.O2 != null, new h12(v22Var, c == true ? 1 : 0));
                            a1Var.show();
                            break;
                        }
                        break;
                    default:
                        x12 x12Var = v22Var.b2;
                        if (x12Var != null) {
                            gj7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(v22Var.getContext(), wieVar2);
                            a1Var2.l1(x12Var.getText());
                            final Object[] objArr3 = objArr2 == true ? 1 : 0;
                            a1Var2.d2 = new d8f() { // from class: g12
                                @Override // d8f
                                public final void a(Object obj) {
                                    byte b5 = objArr3;
                                    v22 v22Var2 = v22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b5) {
                                        case 0:
                                            x12 x12Var2 = v22Var2.b2;
                                            x12Var2.setText(charSequence);
                                            x12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            v12 v12Var2 = v22Var2.Q1;
                                            v12Var2.setText(charSequence);
                                            v12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var2.j1(v22Var.d1, v22Var.O2 != null, new h12(v22Var, objArr == true ? 1 : 0));
                            a1Var2.show();
                            break;
                        }
                        break;
                }
            }
        });
        r7Var4.setMenuYOffset(nm.M(-12.0f));
        r7Var4.setAdditionalXOffset(nm.M(12.0f));
        vy0 vy0Var = new vy0((byte) 2, context, this);
        this.y2 = vy0Var;
        vy0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, wieVar);
        this.s1 = chatAttachAlertPhotoLayout;
        j22VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.K1 = chatAttachAlertPhotoLayout;
        this.i2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, nqh.c(-1.0f, -1));
        q12 q12Var = new q12(this, context, (byte) 0);
        this.h1 = q12Var;
        this.d.addView(q12Var, nqh.g());
        r12 r12Var = new r12(context);
        this.a2 = r12Var;
        this.d.addView(r12Var, nqh.e(-1, -2, 55));
        this.d.addView(aVar, nqh.c(-2.0f, -1));
        this.d.addView(mtaVar, nqh.c(-2.0f, -1));
        s12 s12Var = new s12(this, context, (byte) 0);
        this.E2 = s12Var;
        t12 t12Var = new t12(this, context);
        this.F2 = t12Var;
        t12Var.setClipChildren(true);
        t12Var.setClipToPadding(false);
        o22 o22Var = new o22(this, context);
        this.H2 = o22Var;
        t12Var.setAdapter(o22Var);
        tb6 tb6Var = new tb6(0, false);
        this.G2 = tb6Var;
        t12Var.setLayoutManager(tb6Var);
        t12Var.setVerticalScrollBarEnabled(false);
        t12Var.setHorizontalScrollBarEnabled(false);
        t12Var.setItemAnimator(null);
        t12Var.setLayoutAnimation(null);
        cke.l(t12Var, 21, aje.u5, wieVar);
        t12Var.C2 = true;
        t12Var.setOverScrollMode(2);
        c65 c65Var = this.e;
        kn0Var3.j = c65Var;
        kn0Var4.j = c65Var;
        i65 a4 = di0.a(c65Var, u65Var3, z65Var, q12Var);
        this.f1 = a4;
        i65 c = di0.c(this.e, u65Var3, z65Var, q12Var, nm.M(72.0f), nm.M(96.0f), nm.M(80.0f));
        this.g1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        in0 c2 = kn0Var3.c(s12Var, ksg.g(wieVar), false);
        c2.s(nm.M(28.0f));
        c2.r(nm.M(7.0f));
        s12Var.setBackground(c2);
        t12Var.setPadding(nm.M(11.0f), nm.M(11.0f), nm.M(11.0f), nm.M(11.0f));
        t12Var.setClipToOutline(true);
        int M7 = nm.M(11.0f);
        float M8 = nm.M(28.0f);
        hk hkVar = xef.a;
        t12Var.setOutlineProvider(new vef(M7, M8));
        t12Var.setImportantForAccessibility(1);
        s12Var.addView(t12Var, nqh.g());
        this.d.addView(s12Var, nqh.e(-1, 70, 81));
        t12Var.setOnItemClickListener(new k0(this, wieVar, (byte) 8));
        t12Var.setOnItemLongClickListener(new b12(this, (byte) 2));
        final byte b4 = 0;
        vo voVar = new vo(context, true, false, true);
        this.L2 = voVar;
        voVar.setVisibility(8);
        voVar.setAlpha(0.0f);
        voVar.setGravity(17);
        voVar.setTypeface(nm.o());
        int M9 = nm.M(16.0f);
        voVar.setPadding(M9, 0, M9, 0);
        voVar.setTextSize(nm.M(14.0f));
        voVar.setOnClickListener(new View.OnClickListener(this) { // from class: f12
            public final /* synthetic */ v22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p32 p32Var;
                byte b32 = b4;
                v22 v22Var = this.b;
                switch (b32) {
                    case 0:
                        long j = v22Var.i2;
                        if (j < 0 && (p32Var = (p32) v22Var.J1.get(-j)) != null) {
                            hx0 webViewContainer = p32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = v22Var.k1;
                        if (!z4) {
                            v22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = v22Var.k1;
                        if (z5) {
                            v22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        v22Var.H0();
                        break;
                    default:
                        if (v22Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = v22Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof uu6) {
                                        uu6 uu6Var = (uu6) entry.getValue();
                                        if (uu6Var.d()) {
                                            uu6Var.O = Boolean.valueOf(j0);
                                            for (int i6 = 0; i6 < chatAttachAlertPhotoLayout2.T.getChildCount(); i6++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i6);
                                                if (childAt instanceof lg8) {
                                                    lg8 lg8Var = (lg8) childAt;
                                                    if (lg8Var.getPhotoEntry() == uu6Var) {
                                                        lg8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                fna.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            v22Var.r1(true);
                            tta ttaVar = v22Var.p2;
                            mta mtaVar2 = v22Var.k2;
                            ym5 ym5Var = v22Var.w2;
                            if (ym5Var != null) {
                                ym5Var.f(true);
                            }
                            ym5 ym5Var2 = new ym5(v22Var.getContext(), 1);
                            v22Var.w2 = ym5Var2;
                            ym5Var2.v(nm.X2(ki6.M0(!j0 ? 2131748471 : 2131748472, null)));
                            v22Var.w2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                            v22Var.w2.q(1.0f, -((v22Var.d.getWidth() - ((ttaVar.getWidth() / 2.0f) + (ttaVar.getX() + (mtaVar2.getMenu().getTranslationX() + mtaVar2.getMenu().getX())))) - nm.M(14.0f)));
                            v22Var.w2.setTranslationY(((mtaVar2.getTranslationY() + v22Var.i3.f) + v22Var.N0()) - nm.M(54.0f));
                            ym5 ym5Var3 = v22Var.w2;
                            ym5Var3.u0 = new az1(v22Var, ym5Var2, (byte) 5);
                            v22Var.d.addView(ym5Var3, nqh.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            v22Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        this.d.addView(voVar, nqh.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.J2 = radialProgressView;
        radialProgressView.setSize(nm.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, nqh.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.R1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i6 = aje.t6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cke.s(imageView, i6, wieVar, mode);
        imageView.setImageResource(R.drawable.menu_link_above);
        imageView.setVisibility(8);
        final byte b5 = 1;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: f12
            public final /* synthetic */ v22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p32 p32Var;
                byte b32 = b5;
                v22 v22Var = this.b;
                switch (b32) {
                    case 0:
                        long j = v22Var.i2;
                        if (j < 0 && (p32Var = (p32) v22Var.J1.get(-j)) != null) {
                            hx0 webViewContainer = p32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = v22Var.k1;
                        if (!z4) {
                            v22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = v22Var.k1;
                        if (z5) {
                            v22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        v22Var.H0();
                        break;
                    default:
                        if (v22Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = v22Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof uu6) {
                                        uu6 uu6Var = (uu6) entry.getValue();
                                        if (uu6Var.d()) {
                                            uu6Var.O = Boolean.valueOf(j0);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.T.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i62);
                                                if (childAt instanceof lg8) {
                                                    lg8 lg8Var = (lg8) childAt;
                                                    if (lg8Var.getPhotoEntry() == uu6Var) {
                                                        lg8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                fna.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            v22Var.r1(true);
                            tta ttaVar = v22Var.p2;
                            mta mtaVar2 = v22Var.k2;
                            ym5 ym5Var = v22Var.w2;
                            if (ym5Var != null) {
                                ym5Var.f(true);
                            }
                            ym5 ym5Var2 = new ym5(v22Var.getContext(), 1);
                            v22Var.w2 = ym5Var2;
                            ym5Var2.v(nm.X2(ki6.M0(!j0 ? 2131748471 : 2131748472, null)));
                            v22Var.w2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                            v22Var.w2.q(1.0f, -((v22Var.d.getWidth() - ((ttaVar.getWidth() / 2.0f) + (ttaVar.getX() + (mtaVar2.getMenu().getTranslationX() + mtaVar2.getMenu().getX())))) - nm.M(14.0f)));
                            v22Var.w2.setTranslationY(((mtaVar2.getTranslationY() + v22Var.i3.f) + v22Var.N0()) - nm.M(54.0f));
                            ym5 ym5Var3 = v22Var.w2;
                            ym5Var3.u0 = new az1(v22Var, ym5Var2, (byte) 5);
                            v22Var.d.addView(ym5Var3, nqh.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            v22Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        s12 s12Var2 = new s12(this, context, b5);
        this.P1 = s12Var2;
        u12 u12Var = new u12(this, context);
        this.O1 = u12Var;
        s12Var2.addView(u12Var, nqh.e(-1, -1, yv7.D1));
        in0 c3 = kn0Var4.c(f22Var, ksg.o(wieVar), false);
        this.M1 = c3;
        c3.X = true;
        c3.t(nm.M(29.0f), nm.M(29.0f), 0.0f, 0.0f);
        c3.v(nm.M(32.0f));
        c3.V.g = 0.4f;
        c3.o();
        in0 c4 = kn0Var3.c(u12Var, ksg.o(wieVar), false);
        this.N1 = c4;
        c4.s(nm.M(22.0f));
        c4.r(nm.M(7.0f));
        u12Var.setPadding(nm.M(7.0f), nm.M(5.0f), nm.M(7.0f), nm.M(5.0f));
        s12Var2.setWillNotDraw(false);
        s12Var2.setVisibility(4);
        s12Var2.setAlpha(0.0f);
        this.d.addView(s12Var2, nqh.e(-1, -2, 83));
        s12Var2.setOnTouchListener(new q8((byte) 28));
        vo voVar2 = new vo(context, false, false, false);
        this.D0 = voVar2;
        voVar2.setAllowCancel(true);
        voVar2.setScaleProperty(0.6f);
        voVar2.setVisibility(8);
        voVar2.setTextSize(nm.M(15.0f));
        int i7 = aje.s6;
        cke.U(voVar2, i7, wieVar);
        voVar2.setTypeface(nm.o());
        voVar2.setGravity(17);
        u12Var.addView(voVar2, nqh.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.F0 = imageView2;
        qd qdVar = new qd(context);
        this.G0 = qdVar;
        imageView2.setImageDrawable(qdVar);
        imageView2.setScaleType(scaleType);
        int i8 = aje.Fl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        cke.s(imageView2, i8, wieVar, mode2);
        int i9 = aje.c6;
        wu9 d05 = aje.d0(aje.u0(i9, this.a), 1, nm.M(16.0f));
        yje M10 = cke.M(i9);
        imageView2.setBackground(d05);
        cke.j(imageView2, d05, null, M10, wieVar);
        u12Var.addView(imageView2, nqh.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(ki6.M0(2131755003, null));
        cxh.a(imageView2);
        final byte b6 = 1;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: e12
            public final /* synthetic */ v22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                wie wieVar2 = wieVar;
                final v22 v22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c5 = 1;
                char c22 = 1;
                switch (b42) {
                    case 0:
                        v22Var.k2.x(true);
                        PhotoViewer s0 = PhotoViewer.s0();
                        e eVar2 = v22Var.n1;
                        s0.U1(null, eVar2, wieVar2);
                        PhotoViewer.s0().V1(v22Var);
                        PhotoViewer s02 = PhotoViewer.s0();
                        int i62 = v22Var.Z2;
                        boolean z4 = v22Var.a3;
                        s02.h = i62;
                        s02.n = z4;
                        if (!v22Var.g3.a0()) {
                            nm.x1(eVar2.getFragmentView().findFocus());
                            v22Var.j(v22Var.b.findFocus());
                        }
                        File w = kgb.w(v22Var.Q2, "webp");
                        Point point = nm.q;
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
                            tg4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        uu6 uu6Var = new uu6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(uu6Var);
                        PhotoViewer.s0().p1(arrayList2, 0, 11, false, new p12(v22Var, uu6Var), eVar2 instanceof yv1 ? (yv1) eVar2 : null);
                        if (v22Var.K0) {
                            PhotoViewer.s0().U(null, null, true, v22Var.N0);
                            break;
                        }
                        break;
                    case 1:
                        v12 v12Var = v22Var.Q1;
                        if (v12Var != null) {
                            gj7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(v22Var.getContext(), wieVar2);
                            a1Var.l1(v12Var.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            a1Var.d2 = new d8f() { // from class: g12
                                @Override // d8f
                                public final void a(Object obj) {
                                    byte b52 = c32;
                                    v22 v22Var2 = v22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            x12 x12Var2 = v22Var2.b2;
                                            x12Var2.setText(charSequence);
                                            x12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            v12 v12Var2 = v22Var2.Q1;
                                            v12Var2.setText(charSequence);
                                            v12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var.j1(v22Var.d1, v22Var.O2 != null, new h12(v22Var, c5 == true ? 1 : 0));
                            a1Var.show();
                            break;
                        }
                        break;
                    default:
                        x12 x12Var = v22Var.b2;
                        if (x12Var != null) {
                            gj7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(v22Var.getContext(), wieVar2);
                            a1Var2.l1(x12Var.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            a1Var2.d2 = new d8f() { // from class: g12
                                @Override // d8f
                                public final void a(Object obj) {
                                    byte b52 = objArr3;
                                    v22 v22Var2 = v22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            x12 x12Var2 = v22Var2.b2;
                                            x12Var2.setText(charSequence);
                                            x12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            v12 v12Var2 = v22Var2.Q1;
                                            v12Var2.setText(charSequence);
                                            v12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var2.j1(v22Var.d1, v22Var.O2 != null, new h12(v22Var, objArr == true ? 1 : 0));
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
        this.O0 = gj7.w1(b6f.w0).J0();
        v12 v12Var = new v12(this, context, f22Var, wieVar);
        this.Q1 = v12Var;
        v12Var.N = true;
        v12Var.setKeyboardHost(pp6Var);
        v12Var.setHint(ki6.M0(2131754447, "AddCaption"));
        v12Var.v();
        v12Var.getEditText().setLayoutParams(nqh.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        v12Var.getEditText().addTextChangedListener(new w12(this, (byte) 0));
        u12Var.addView(v12Var, nqh.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        u12Var.setClipChildren(false);
        s12Var2.setClipChildren(false);
        v12Var.setClipChildren(false);
        r12Var.setPadding(nm.M(10.0f), nm.M(2.0f), nm.M(10.0f), nm.M(10.0f));
        r12Var.setWillNotDraw(false);
        x12 x12Var = new x12(this, context, f22Var, wieVar);
        this.b2 = x12Var;
        x12Var.N = true;
        x12Var.setKeyboardHost(pp6Var);
        x12Var.getEditText().addTextChangedListener(new y12(this, eVar));
        x12Var.getEditText().setPadding(0, nm.M(9.0f), 0, nm.M(9.0f));
        x12Var.getEditText().setLayoutParams(nqh.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        x12Var.getEditText().setTextSize(1, 17.0f);
        x12Var.getEmojiButton().setLayoutParams(nqh.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        x12Var.setHint(ki6.M0(2131754447, "AddCaption"));
        r12Var.addView(x12Var, nqh.e(-1, -2, yv7.D1));
        r12Var.setAlpha(0.0f);
        r12Var.setVisibility(8);
        v12Var.addView(imageView, nqh.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        in0 c5 = kn0Var3.c(r12Var, ksg.o(wieVar), false);
        c5.s(nm.M(22.0f));
        c5.r(nm.M(7.0f));
        r12Var.setBackground(c5);
        r12Var.setPadding(nm.M(11.0f), nm.M(9.0f), nm.M(11.0f), nm.M(9.0f));
        vo voVar3 = new vo(context, false, false, false);
        this.E0 = voVar3;
        voVar3.setScaleProperty(0.6f);
        voVar3.setVisibility(8);
        voVar3.setTextSize(nm.M(15.0f));
        cke.U(voVar3, i7, wieVar);
        voVar3.setTypeface(nm.o());
        voVar3.setGravity(17);
        voVar3.setAllowCancel(true);
        r12Var.addView(voVar3, nqh.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_link_below);
        cke.s(imageView3, aje.Ie, wieVar, mode);
        x12Var.addView(imageView3, nqh.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        final byte b7 = 2;
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: f12
            public final /* synthetic */ v22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p32 p32Var;
                byte b32 = b7;
                v22 v22Var = this.b;
                switch (b32) {
                    case 0:
                        long j = v22Var.i2;
                        if (j < 0 && (p32Var = (p32) v22Var.J1.get(-j)) != null) {
                            hx0 webViewContainer = p32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = v22Var.k1;
                        if (!z4) {
                            v22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = v22Var.k1;
                        if (z5) {
                            v22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        v22Var.H0();
                        break;
                    default:
                        if (v22Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = v22Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof uu6) {
                                        uu6 uu6Var = (uu6) entry.getValue();
                                        if (uu6Var.d()) {
                                            uu6Var.O = Boolean.valueOf(j0);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.T.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i62);
                                                if (childAt instanceof lg8) {
                                                    lg8 lg8Var = (lg8) childAt;
                                                    if (lg8Var.getPhotoEntry() == uu6Var) {
                                                        lg8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                fna.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            v22Var.r1(true);
                            tta ttaVar = v22Var.p2;
                            mta mtaVar2 = v22Var.k2;
                            ym5 ym5Var = v22Var.w2;
                            if (ym5Var != null) {
                                ym5Var.f(true);
                            }
                            ym5 ym5Var2 = new ym5(v22Var.getContext(), 1);
                            v22Var.w2 = ym5Var2;
                            ym5Var2.v(nm.X2(ki6.M0(!j0 ? 2131748471 : 2131748472, null)));
                            v22Var.w2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                            v22Var.w2.q(1.0f, -((v22Var.d.getWidth() - ((ttaVar.getWidth() / 2.0f) + (ttaVar.getX() + (mtaVar2.getMenu().getTranslationX() + mtaVar2.getMenu().getX())))) - nm.M(14.0f)));
                            v22Var.w2.setTranslationY(((mtaVar2.getTranslationY() + v22Var.i3.f) + v22Var.N0()) - nm.M(54.0f));
                            ym5 ym5Var3 = v22Var.w2;
                            ym5Var3.u0 = new az1(v22Var, ym5Var2, (byte) 5);
                            v22Var.d.addView(ym5Var3, nqh.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            v22Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.H0 = imageView4;
        qd qdVar2 = new qd(context);
        this.I0 = qdVar2;
        imageView4.setImageDrawable(qdVar2);
        imageView4.setScaleType(scaleType);
        cke.s(imageView4, i8, wieVar, mode2);
        wu9 d06 = aje.d0(aje.u0(i9, this.a), 1, nm.M(16.0f));
        yje M11 = cke.M(i9);
        imageView4.setBackground(d06);
        cke.j(imageView4, d06, null, M11, wieVar);
        r12Var.addView(imageView4, nqh.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(ki6.M0(2131755003, null));
        cxh.a(imageView4);
        final byte b8 = 2;
        imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: e12
            public final /* synthetic */ v22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b8;
                wie wieVar2 = wieVar;
                final v22 v22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c52 = 1;
                char c22 = 1;
                switch (b42) {
                    case 0:
                        v22Var.k2.x(true);
                        PhotoViewer s0 = PhotoViewer.s0();
                        e eVar2 = v22Var.n1;
                        s0.U1(null, eVar2, wieVar2);
                        PhotoViewer.s0().V1(v22Var);
                        PhotoViewer s02 = PhotoViewer.s0();
                        int i62 = v22Var.Z2;
                        boolean z4 = v22Var.a3;
                        s02.h = i62;
                        s02.n = z4;
                        if (!v22Var.g3.a0()) {
                            nm.x1(eVar2.getFragmentView().findFocus());
                            v22Var.j(v22Var.b.findFocus());
                        }
                        File w = kgb.w(v22Var.Q2, "webp");
                        Point point = nm.q;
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
                            tg4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        uu6 uu6Var = new uu6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(uu6Var);
                        PhotoViewer.s0().p1(arrayList2, 0, 11, false, new p12(v22Var, uu6Var), eVar2 instanceof yv1 ? (yv1) eVar2 : null);
                        if (v22Var.K0) {
                            PhotoViewer.s0().U(null, null, true, v22Var.N0);
                            break;
                        }
                        break;
                    case 1:
                        v12 v12Var2 = v22Var.Q1;
                        if (v12Var2 != null) {
                            gj7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(v22Var.getContext(), wieVar2);
                            a1Var.l1(v12Var2.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            a1Var.d2 = new d8f() { // from class: g12
                                @Override // d8f
                                public final void a(Object obj) {
                                    byte b52 = c32;
                                    v22 v22Var2 = v22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            x12 x12Var2 = v22Var2.b2;
                                            x12Var2.setText(charSequence);
                                            x12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            v12 v12Var22 = v22Var2.Q1;
                                            v12Var22.setText(charSequence);
                                            v12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var.j1(v22Var.d1, v22Var.O2 != null, new h12(v22Var, c52 == true ? 1 : 0));
                            a1Var.show();
                            break;
                        }
                        break;
                    default:
                        x12 x12Var2 = v22Var.b2;
                        if (x12Var2 != null) {
                            gj7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(v22Var.getContext(), wieVar2);
                            a1Var2.l1(x12Var2.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            a1Var2.d2 = new d8f() { // from class: g12
                                @Override // d8f
                                public final void a(Object obj) {
                                    byte b52 = objArr3;
                                    v22 v22Var2 = v22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            x12 x12Var22 = v22Var2.b2;
                                            x12Var22.setText(charSequence);
                                            x12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            v12 v12Var22 = v22Var2.Q1;
                                            v12Var22.setText(charSequence);
                                            v12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var2.j1(v22Var.d1, v22Var.O2 != null, new h12(v22Var, objArr == true ? 1 : 0));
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
        s12 s12Var3 = new s12(this, context, b8);
        this.T1 = s12Var3;
        s12Var3.setFocusable(true);
        s12Var3.setFocusableInTouchMode(true);
        s12Var3.setVisibility(4);
        s12Var3.setScaleX(0.2f);
        s12Var3.setScaleY(0.2f);
        s12Var3.setAlpha(0.0f);
        s12Var3.setClipChildren(false);
        s12Var3.setClipToPadding(false);
        this.d.addView(s12Var3, nqh.e(yv7.u1, 50, 85));
        z12 z12Var = new z12(this, wieVar, context);
        this.U1 = z12Var;
        z12Var.setImportantForAccessibility(2);
        s12Var3.addView(z12Var, nqh.e(-1, -1, yv7.D1));
        z12Var.setTranslationX(this.w);
        int M12 = nm.M(52.0f);
        int M13 = nm.M(38.0f);
        z12Var.O = M12;
        z12Var.P = M13;
        float M14 = nm.M(7.0f);
        float M15 = nm.M(6.0f);
        z12Var.S = M14;
        z12Var.T = M15;
        z12Var.w0 = true;
        final byte b9 = 3;
        z12Var.setOnClickListener(new View.OnClickListener(this) { // from class: f12
            public final /* synthetic */ v22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p32 p32Var;
                byte b32 = b9;
                v22 v22Var = this.b;
                switch (b32) {
                    case 0:
                        long j = v22Var.i2;
                        if (j < 0 && (p32Var = (p32) v22Var.J1.get(-j)) != null) {
                            hx0 webViewContainer = p32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = v22Var.k1;
                        if (!z4) {
                            v22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = v22Var.k1;
                        if (z5) {
                            v22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        v22Var.H0();
                        break;
                    default:
                        if (v22Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z6 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = v22Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof uu6) {
                                        uu6 uu6Var = (uu6) entry.getValue();
                                        if (uu6Var.d()) {
                                            uu6Var.O = Boolean.valueOf(j0);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.T.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i62);
                                                if (childAt instanceof lg8) {
                                                    lg8 lg8Var = (lg8) childAt;
                                                    if (lg8Var.getPhotoEntry() == uu6Var) {
                                                        lg8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                fna.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            v22Var.r1(true);
                            tta ttaVar = v22Var.p2;
                            mta mtaVar2 = v22Var.k2;
                            ym5 ym5Var = v22Var.w2;
                            if (ym5Var != null) {
                                ym5Var.f(true);
                            }
                            ym5 ym5Var2 = new ym5(v22Var.getContext(), 1);
                            v22Var.w2 = ym5Var2;
                            ym5Var2.v(nm.X2(ki6.M0(!j0 ? 2131748471 : 2131748472, null)));
                            v22Var.w2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                            v22Var.w2.q(1.0f, -((v22Var.d.getWidth() - ((ttaVar.getWidth() / 2.0f) + (ttaVar.getX() + (mtaVar2.getMenu().getTranslationX() + mtaVar2.getMenu().getX())))) - nm.M(14.0f)));
                            v22Var.w2.setTranslationY(((mtaVar2.getTranslationY() + v22Var.i3.f) + v22Var.N0()) - nm.M(54.0f));
                            ym5 ym5Var3 = v22Var.w2;
                            ym5Var3.u0 = new az1(v22Var, ym5Var2, (byte) 5);
                            v22Var.d.addView(ym5Var3, nqh.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            v22Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        z12Var.setOnLongClickListener(new ln1(this, context, wieVar, eVar, (byte) 1));
        textPaint.setTextSize(nm.M(12.0f));
        textPaint.setTypeface(nm.o());
        q12 q12Var2 = new q12(this, context, (byte) 1);
        q12Var2.setAlpha(0.0f);
        q12Var2.setScaleX(0.2f);
        q12Var2.setScaleY(0.2f);
        if (z) {
            N();
        }
        a88 a88Var = new a88(context);
        this.W0 = a88Var;
        this.d.addView(a88Var, nqh.c(-1.0f, -1));
        nn0 nn0Var = new nn0(wieVar);
        nn0Var.e = new b12(this, (byte) 4);
        nn0Var.c = new b12(this, (byte) 5);
        nn0Var.d = new b12(this, (byte) 6);
        nn0Var.b = new b12(this, (byte) 7);
        float O = nm.O(3.3333333f);
        float O2 = nm.O(0.6666667f);
        nn0Var.n = O;
        nn0Var.r = O2;
        float O3 = nm.O(1.0f);
        float O4 = nm.O(0.6666667f);
        nn0Var.f = O3;
        nn0Var.h = O4;
        aVar.U(kn0Var3, nn0Var, false);
        mtaVar.d0 = kn0Var3;
        mtaVar.e0 = nn0Var;
        mtaVar.C();
        mtaVar.setMenuGlassColorProvider(ksg.m(wieVar));
        chatAttachAlertPhotoLayout.T.getFastScroll().a(kn0Var3, nn0Var);
        if (d75Var5 != null && d75Var4 != null) {
            a75 a75Var = new a75(d75Var5, d75Var4);
            kn0 kn0Var5 = new kn0(a75Var, d75Var4, z65Var);
            kn0Var5.k = true;
            int M16 = nm.M(48.0f);
            kn0Var5.d = M16;
            kn0Var5.e = M16;
            kn0Var5.j = this.e;
            mtaVar.E0 = kn0Var5;
            mtaVar.F0 = a75Var;
        }
        ej9Var.c(1L, false);
        this.e.i(this.d);
        c65 c65Var2 = this.e;
        c65Var2.a = new b12(this, (byte) 8);
        if (r55Var != null) {
            c65Var2.p = new b12(this, (byte) 9);
            ur urVar = c65Var2.q;
            if (urVar == null) {
                urVar = new ur();
                urVar.c = new float[64];
                urVar.d = new float[64];
                i = -1;
                urVar.b = -1;
                c65Var2.q = urVar;
            } else {
                i = -1;
            }
            urVar.b = i;
        }
    }

    public static boolean I(j22 j22Var) {
        return (j22Var == null || j22Var.getImeMode() != 0 || j22Var.getKeyboardList() == null) ? false : true;
    }

    public static void O0(j22 j22Var) {
        if (j22Var != null) {
            int i = cke.b;
            Object tag = j22Var.getTag(R.id.theme_generation);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            j22Var.setTag(R.id.theme_generation, Integer.valueOf(i));
            try {
                cke.c0(j22Var, true);
                j22Var.i();
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    public static float j1(j22 j22Var) {
        return (j22Var == null || j22Var.Z()) ? 1.0f : 0.0f;
    }

    public static void z(yz yzVar, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() != 0 || f2 <= 0.0f) {
            return;
        }
        float f3 = i + f;
        float height = (f + view.getHeight()) - i2;
        boolean isEmpty = yzVar.A.isEmpty();
        RectF rectF = yzVar.A;
        if (isEmpty) {
            rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
        } else {
            rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
        }
        yzVar.B = Math.max(yzVar.B, f2);
    }

    public static boolean z0(qzc qzcVar) {
        return (qzcVar == null || n6f.D(qzcVar) || n6f.v(qzcVar) || n6f.z(qzcVar) || n6f.C(qzcVar.id) || n6f.B(qzcVar) || n6f.u(qzcVar) || qzcVar.id == 489000 || gj7.O2(qzcVar)) ? false : true;
    }

    public final void A(j22 j22Var) {
        float j1 = j1(j22Var);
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
        ofFloat.addUpdateListener(new c12(this, (byte) 2));
        ofFloat.addListener(new rz(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(h63.h);
        this.D3 = ofFloat;
        ofFloat.start();
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        p22 p22Var = this.g3;
        if (p22Var == null || this.D2) {
            return;
        }
        boolean a0 = p22Var.a0();
        this.D2 = true;
        nm.i3(new eg7((Object) this, (Object) editTextBoldCursor, z, (byte) 12), a0 ? 200L : 0L);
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
        aje.B1(p0, drawable);
        this.i4 = p0;
        M(p0);
        D(true);
        this.d.invalidate();
    }

    public final void C(yz yzVar) {
        mta mtaVar = this.k2;
        if (mtaVar != null) {
            mtaVar.setTranslationY(yzVar.D - yzVar.f);
            View backButton = mtaVar.getBackButton();
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = yzVar.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                int i = yzVar.l > 0.0f ? 0 : 4;
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            mtaVar.setForceSkipTouches(yzVar.l < 0.5f);
            if (mtaVar.getDoneButton() != null) {
                mtaVar.c0(1.0f - yzVar.l, m0() - nm.M(7.0f), nm.M(7.0f));
            }
        }
    }

    public final void C0() {
        int i = 0;
        while (true) {
            j22[] j22VarArr = this.I1;
            if (i >= j22VarArr.length) {
                break;
            }
            j22 j22Var = j22VarArr[i];
            if (j22Var != null) {
                j22Var.w();
            }
            i++;
        }
        int i2 = this.Q2;
        yv7.f(i2).n(this, yv7.V0);
        yv7.f(i2).n(this, yv7.f5);
        yv7.f(i2).n(this, yv7.o5);
        yv7.f(i2).n(this, yv7.H1);
        this.Z0 = true;
        v12 v12Var = this.Q1;
        if (v12Var != null) {
            v12Var.q();
        }
        x12 x12Var = this.b2;
        if (x12Var != null) {
            x12Var.q();
        }
    }

    public final void D(boolean z) {
        j22 j22Var;
        CharSequence charSequence;
        o72 o72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        mta mtaVar = this.k2;
        if (mtaVar != null) {
            lta ltaVar = mtaVar.c;
            n52 n52Var = this.l2;
            if (n52Var == null || (j22Var = this.K1) == null) {
                return;
            }
            j22 j22Var2 = this.L1;
            j22 j22Var3 = (j22Var2 == null || n52Var.d != 0.0f) ? j22Var : j22Var2;
            q22 headerSpec = j22Var3.getHeaderSpec();
            j22 j22Var4 = this.m4;
            boolean z2 = j22Var3 != j22Var4 && (j22Var4 == null || (o72Var = this.z1) == null || !((j22Var3 == (chatAttachAlertPhotoLayout = this.s1) && j22Var4 == o72Var) || (j22Var3 == o72Var && j22Var4 == chatAttachAlertPhotoLayout)));
            if (n52Var.d == 0.0f && this.j4 > 0.0f && (headerSpec.c == null || z2 || !j22Var3.b0())) {
                W0(false, z);
                if (this.j4 > 0.0f) {
                    return;
                }
            }
            j22 j22Var5 = this.m4;
            if (j22Var5 != j22Var3) {
                this.m4 = j22Var3;
                if (j22Var5 != null) {
                    j22Var5.A(false);
                }
                j22Var3.A(true);
            }
            boolean z3 = n52Var.d >= 0.5f;
            if (z3 || (charSequence = headerSpec.c) == null) {
                charSequence = headerSpec.a;
            }
            boolean z4 = (z3 || headerSpec.c == null) ? false : true;
            Runnable runnable = z4 ? headerSpec.d : headerSpec.b;
            byte b = runnable == null ? (byte) 0 : z4 ? headerSpec.e : (byte) 1;
            if (!TextUtils.equals(charSequence, this.n4)) {
                this.n4 = charSequence;
                if (!z || mtaVar.getAlpha() <= 0.0f) {
                    mtaVar.setTitle(charSequence);
                } else {
                    boolean z5 = !z3;
                    if (mtaVar.O()) {
                        ltaVar.n = b;
                        ltaVar.f(charSequence, z5, 150L, h63.h);
                        ltaVar.a(0);
                    } else {
                        mtaVar.setTitle(charSequence);
                        mtaVar.g0(b, ltaVar.h);
                    }
                    this.p4 = b;
                }
            }
            if (runnable != this.o4 || b != this.p4) {
                this.o4 = runnable;
                this.p4 = b;
                mtaVar.g0(b, runnable);
            }
            int i = headerSpec.f;
            if (i == 0) {
                i = R.drawable.ic_ab_back;
            }
            int i2 = this.q4;
            if (i != i2) {
                if (i2 == 0 || !z) {
                    mtaVar.setBackButtonImage(i);
                } else {
                    mtaVar.setBackButtonImageAnimated(i);
                }
                this.q4 = i;
            }
            this.o2.Y(headerSpec.g, z);
            this.p2.Y(headerSpec.h, z);
            this.q2.Y(false, z);
            this.r2.Y(headerSpec.i, z);
            if (headerSpec.j) {
                if (mtaVar.getDoneButton() == null) {
                    mtaVar.D(40, ki6.M0(2131751676, null), ota.b, nta.b);
                    mtaVar.c0(1.0f - this.i3.l, m0() - nm.M(7.0f), nm.M(7.0f));
                }
                mtaVar.getDoneButton().a(headerSpec.k, z);
            } else {
                pta ptaVar = mtaVar.n;
                if (ptaVar != null) {
                    mtaVar.removeView(ptaVar);
                    mtaVar.n = null;
                    mtaVar.t();
                    mtaVar.requestLayout();
                }
            }
            W0(headerSpec.c != null && j22Var3.b0(), z);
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
            r22 r22Var = this.r3;
            if (i == r22Var.a && round == r22Var.b) {
                return;
            }
            int length = g0.length;
            for (int i2 = 0; i2 < length; i2++) {
                View view = g0[i2];
                s12 s12Var = this.E2;
                view.offsetTopAndBottom((view == s12Var ? r22Var.b : r22Var.a) - (view == s12Var ? round : i));
            }
            r22Var.a = i;
            r22Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void E0(ppb ppbVar, qzc qzcVar) {
        String r = ppbVar != null ? ppbVar.short_name : n6f.r(qzcVar);
        ArrayList<ppb> arrayList = sy6.e0(this.Q2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            ppb ppbVar2 = arrayList.get(i);
            i++;
            if (ppbVar2.bot_id == qzcVar.id) {
                break;
            }
        }
        String a0 = ki6.a0("BotRemoveFromMenu", null, 2131752945, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = ki6.M0(2131752944, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        if (ppbVar == null) {
            a0 = ki6.a0("BotRemoveInlineFromMenu", null, 2131752943, r);
        }
        zeVar.X = nm.X2(a0);
        alertDialog$Builder.j(ki6.M0(2131747396, "OK"), new ag((Object) this, (Object) ppbVar, (Object) qzcVar, (byte) 20));
        vs8.z("Cancel", 2131752532, alertDialog$Builder, null);
    }

    public final void F() {
        nm.t3(this, 0, false, null);
        nm.n3(this, ((double) nm.B(p0())) > 0.721d);
    }

    public final void F0() {
        int i = 0;
        while (true) {
            j22[] j22VarArr = this.I1;
            if (i >= j22VarArr.length) {
                this.j3 = true;
                return;
            }
            j22 j22Var = j22VarArr[i];
            if (j22Var != null) {
                j22Var.L();
            }
            i++;
        }
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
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
            z12 z12Var = this.U1;
            if (z12Var != null) {
                z12Var.setEphemeralFactor(f);
                z12Var.setSameWidthFactor(f);
                return;
            }
            return;
        }
        if (i == 6) {
            this.j4 = f;
            n52 n52Var = this.l2;
            if (n52Var != null && n52Var.e != f) {
                n52Var.e = f;
                n52Var.a();
            }
            f22 f22Var = this.d;
            if (f22Var != null) {
                f22Var.invalidate();
            }
        }
    }

    public final void G0() {
        int i = 0;
        this.j3 = false;
        while (true) {
            j22[] j22VarArr = this.I1;
            if (i >= j22VarArr.length) {
                break;
            }
            j22 j22Var = j22VarArr[i];
            if (j22Var != null) {
                j22Var.N();
            }
            i++;
        }
        if (isShowing()) {
            this.g3.a0();
        }
        o22 o22Var = this.H2;
        if (o22Var != null) {
            o22Var.f();
        }
    }

    public final void H() {
        i65 i65Var;
        q62 q62Var;
        int i;
        yz yzVar = this.i3;
        mta mtaVar = this.k2;
        if (mtaVar != null) {
            mtaVar.setRowHeight(yzVar.C);
        }
        q12 q12Var = this.h1;
        if (q12Var != null && (i65Var = this.f1) != null) {
            int left = q12Var.getLeft();
            int top = q12Var.getTop();
            int i2 = yzVar.h;
            int max = (int) Math.max(yzVar.u, 0.0f);
            int i3 = yzVar.i;
            int ceil = (int) Math.ceil(yzVar.E);
            Rect rect = this.i1;
            rect.set(i2, max, i3, ceil);
            int i4 = -left;
            int i5 = -top;
            rect.offset(i4, i5);
            i65Var.setBounds(rect);
            i65Var.setAlpha((int) (yzVar.F * 255.0f));
            rect.set(yzVar.h, (int) Math.floor(yzVar.G), yzVar.i, yzVar.e);
            rect.offset(i4, i5);
            i65 i65Var2 = this.g1;
            i65Var2.setBounds(rect);
            i65Var2.setAlpha((int) (yzVar.H * 255.0f));
            q12Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if (chatAttachAlertPhotoLayout != null && (q62Var = chatAttachAlertPhotoLayout.T) != null && q62Var.getFastScroll() != null && q62Var.getFastScroll().l0 != (i = ((int) (yzVar.E - yzVar.f)) + chatAttachAlertPhotoLayout.S1)) {
                q62Var.getFastScroll().l0 = i;
                if (q62Var.h1 != null && q62Var.getMeasuredHeight() != 0) {
                    q62Var.r1();
                    q62Var.q1(q62Var.getTop());
                    q62Var.h1.invalidate();
                }
            }
        }
        C(yzVar);
        r12 r12Var = this.a2;
        if (r12Var != null && r12Var.getVisibility() == 0) {
            u1();
        }
        if (yzVar.m && this.L1 != null) {
            j22 j22Var = this.K1;
            float f = yzVar.u - yzVar.q;
            if (j22Var.getTranslationY() != f) {
                j22Var.setTranslationY(f);
                j22Var.u();
            }
            j22 j22Var2 = this.L1;
            float f2 = yzVar.u - yzVar.k[1];
            if (j22Var2.getTranslationY() != f2) {
                j22Var2.setTranslationY(f2);
                j22Var2.u();
            }
        }
        int i6 = 0;
        while (i6 < 2) {
            j22 j22Var3 = i6 == 0 ? this.K1 : this.L1;
            if (j22Var3 != null) {
                j22Var3.Q(yzVar);
            }
            i6++;
        }
        this.d.invalidate();
    }

    public final void H0() {
        xa7 xa7Var = this.O2;
        e eVar = this.n1;
        int i = this.Q2;
        if (xa7Var != null && xa7Var.E5() && !pe2.z(i, 24, xa7.E0(this.O2.k)) && (eVar instanceof yv1)) {
            yv1 yv1Var = (yv1) eVar;
            hd7 hd7Var = yv1Var.D5;
            if (hd7Var == null) {
                hd7Var = hd7.b(this.O2.k.suggested_post);
            }
            if (!o5b.R(i, hd7Var.a)) {
                yv1Var.Lc(hd7Var);
                return;
            }
        }
        if (this.O0 - this.P0 < 0) {
            nm.E3(this.D0);
            nm.E3(this.E0);
            try {
                this.U1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (gj7.w1(i).T3() || gj7.w1(i).r4.x1.f() <= this.P0) {
                return;
            }
            b1(eVar);
            return;
        }
        if (this.O2 == null && (eVar instanceof yv1)) {
            yv1 yv1Var2 = (yv1) eVar;
            if (yv1Var2.f8()) {
                i75 I = qk.I(getContext(), yv1Var2.a(), new b12(this, (byte) 13), this.a);
                this.q1 = I != null ? (dz0) I.b : null;
                return;
            }
        }
        j22 j22Var = this.K1;
        if (j22Var == this.s1 || j22Var == this.z1) {
            R0(true, 0, 0, this.Z1, w0());
        } else {
            if (j22Var.W(true, 0, 0, this.Z1, w0())) {
                return;
            }
            this.I4 = true;
            dismiss();
        }
    }

    public final void I0(int i) {
        e eVar = this.n1;
        if (i == 3) {
            if (this.U2 || !K()) {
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
        if (i == 6 && nm.L1(eVar)) {
            if (this.x1 == null) {
                a62 a62Var = new a62(this, getContext(), this.a, (this.L0 || this.Y2) ? false : true);
                this.x1 = a62Var;
                this.I1[5] = a62Var;
                y52 y52Var = this.y4;
                if (y52Var != null) {
                    a62Var.setDelegate(y52Var);
                } else if (eVar instanceof yv1) {
                    a62Var.setDelegate(new b12(this, (byte) 20));
                }
            }
            d1(this.x1);
        }
    }

    public final void J() {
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

    public final void J0(boolean z) {
        boolean z2 = this.U2;
        wie wieVar = this.a;
        if (!z2 && z) {
            i92 i92Var = new i92(3, this, wieVar, getContext());
            this.X0 = i92Var;
            d1(i92Var);
        }
        int i = 1;
        if (this.u1 == null) {
            f32 f32Var = new f32(this, wieVar, getContext());
            this.u1 = f32Var;
            this.I1[3] = f32Var;
            f32Var.setupBlurredSearchField(this.N4);
            this.u1.setDelegate(new b12(this, (byte) 19));
            if (this.L0) {
                this.u1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.n1;
        if (eVar instanceof yv1) {
            tub tubVar = ((yv1) eVar).e;
            f32 f32Var2 = this.u1;
            if ((tubVar == null || pe2.N(tubVar) || !tubVar.slowmode_enabled) && this.O2 == null) {
                i = -1;
            }
            f32Var2.setMaxSelectedFiles(i);
        }
        if (z) {
            d1(this.u1);
        }
    }

    public final boolean K() {
        e eVar = this.n1;
        return (eVar instanceof yv1) && ((yv1) eVar).c5();
    }

    public final void K0() {
        boolean z = this.X2;
        wie wieVar = this.a;
        if (!z) {
            i92 i92Var = new i92(5, this, wieVar, getContext());
            this.X0 = i92Var;
            d1(i92Var);
        }
        if (this.t1 == null) {
            i42 i42Var = new i42(this, wieVar, getContext());
            this.t1 = i42Var;
            this.I1[2] = i42Var;
            i42Var.setupBlurredSearchField(this.N4);
            this.t1.setDelegate(new u6g(this));
        }
        e eVar = this.n1;
        if (eVar instanceof yv1) {
            tub tubVar = ((yv1) eVar).e;
            this.t1.setMultipleSelectionAllowed(tubVar == null || pe2.N(tubVar) || !tubVar.slowmode_enabled);
        }
        d1(this.t1);
    }

    public final boolean L(CharSequence charSequence) {
        e eVar = this.n1;
        if (!(eVar instanceof yv1)) {
            return false;
        }
        return ChatActivityEnterView.O(this.Q2, ((yv1) eVar).a(), eVar, charSequence);
    }

    public final void L0(boolean z) {
        boolean z2 = this.R2;
        wie wieVar = this.a;
        if (!z2 && z) {
            i92 i92Var = new i92(4, this, wieVar, getContext());
            this.X0 = i92Var;
            d1(i92Var);
        }
        boolean z3 = false;
        if (this.y1 == null) {
            b52 b52Var = new b52(this.R0 ? 2 : 0, this, wieVar, getContext());
            this.y1 = b52Var;
            this.I1[4] = b52Var;
            b52Var.setDelegate(new e22(this));
        }
        int i = 1;
        if (this.L0) {
            this.y1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.n1;
            if (eVar instanceof yv1) {
                tub tubVar = ((yv1) eVar).e;
                b52 b52Var2 = this.y1;
                if ((tubVar == null || pe2.N(tubVar) || !tubVar.slowmode_enabled) && this.O2 == null) {
                    i = -1;
                }
                b52Var2.setMaxSelectedFiles(i);
            } else {
                this.y1.setMaxSelectedFiles(this.Z2);
                b52 b52Var3 = this.y1;
                if (!this.R0 && !this.a1) {
                    z3 = true;
                }
                b52Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        b52 b52Var4 = this.y1;
        b52Var4.u0 = this.R0;
        if (z) {
            d1(b52Var4);
        }
    }

    public final void M(int i) {
        int customActionBarColorKey;
        if (this.o3) {
            j22 j22Var = this.L1;
            if (j22Var == null) {
                j22Var = this.K1;
            }
            if ((j22Var instanceof p32) && (customActionBarColorKey = ((p32) j22Var).getCustomActionBarColorKey()) >= 0) {
                this.p3 = aje.u0(customActionBarColorKey, this.a);
            }
            i = this.p3;
        }
        z65 z65Var = this.M4;
        if (z65Var.b != i) {
            z65Var.a(i);
            o1();
            q12 q12Var = this.h1;
            if (q12Var != null) {
                q12Var.invalidate();
            }
        }
    }

    public final void M0() {
        if (this.H3 == null && r0() > this.W.e && !this.V0 && this.L1 == null && I(this.K1)) {
            int currentItemTop = this.K1.getCurrentItemTop();
            int o0 = o0(this.K1);
            if (currentItemTop == Integer.MAX_VALUE || currentItemTop <= o0) {
                return;
            }
            this.K1.getKeyboardList().D0(currentItemTop - o0, yv7.Y3, h63.h);
        }
    }

    public final void N() {
        t12 t12Var = this.F2;
        if (t12Var == null) {
            return;
        }
        int childCount = t12Var.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            t12Var.getChildAt(i2);
        }
        boolean z = this.k3;
        int i3 = z ? aje.Qg : aje.d5;
        vy0 vy0Var = this.y2;
        wie wieVar = this.a;
        cke.X(vy0Var, i3, wieVar);
        int u0 = aje.u0(z ? aje.Qg : aje.d5, wieVar);
        boolean z2 = (this.a4 && u0 == this.Z3) ? false : true;
        this.a4 = true;
        this.Z3 = u0;
        r7 r7Var = this.t2;
        if (z2) {
            r7Var.setIconColor(u0);
        }
        aje.B1(aje.u0(z ? aje.Rg : aje.C5, wieVar), r7Var.getBackground());
        int i4 = aje.y8;
        r7Var.O(aje.u0(i4, wieVar), false);
        r7Var.O(aje.u0(i4, wieVar), true);
        r7Var.I(aje.u0(aje.A8, wieVar));
        r7 r7Var2 = this.v2;
        if (r7Var2 != null && z2) {
            r7Var2.setIconColor(u0);
        }
        r7 r7Var3 = this.x2;
        if (r7Var3 != null) {
            if (z2) {
                r7Var3.setIconColor(u0);
            }
            aje.B1(aje.u0(z ? aje.Rg : aje.C5, wieVar), r7Var3.getBackground());
        }
        v12 v12Var = this.Q1;
        wie wieVar2 = v12Var.P;
        tx3 tx3Var = v12Var.a;
        int i5 = v12Var.O;
        if (i5 == 0) {
            tx3Var.setHintTextColor(aje.u0(aje.B6, wieVar2));
            int i6 = aje.A6;
            tx3Var.setCursorColor(aje.u0(i6, wieVar2));
            tx3Var.setTextColor(aje.u0(i6, wieVar2));
        } else if (i5 == 2 || i5 == 3) {
            tx3Var.setHintTextColor(-1929379841);
            tx3Var.setTextColor(-1);
            tx3Var.setCursorColor(-1);
            tx3Var.setHandlesColor(-1);
            tx3Var.setHighlightColor(822083583);
            tx3Var.H = -1;
        } else {
            tx3Var.setHintTextColor(aje.u0(aje.n5, wieVar2));
            tx3Var.setTextColor(aje.u0(aje.d5, wieVar2));
        }
        v12Var.c.setColorFilter(new PorterDuffColorFilter(aje.u0(aje.Ie, wieVar2), PorterDuff.Mode.MULTIPLY));
        ux3 ux3Var = v12Var.d;
        if (ux3Var != null) {
            ux3Var.updateColors();
        }
        cke.l(t12Var, 21, aje.u5, wieVar);
        int i7 = z ? aje.Qg : aje.d5;
        a aVar = this.j2;
        cke.l(aVar, 1, i7, wieVar);
        cke.l(aVar, 3, z ? aje.Rg : aje.C5, wieVar);
        cke.l(aVar, 5, z ? aje.Qg : aje.d5, wieVar);
        v1();
        int p0 = p0();
        aje.B1(p0, this.r);
        this.i4 = p0;
        M(p0);
        this.d.invalidate();
        while (true) {
            j22[] j22VarArr = this.I1;
            if (i >= j22VarArr.length) {
                F();
                return;
            }
            j22 j22Var = j22VarArr[i];
            if (j22Var != null) {
                j22Var.i();
            }
            i++;
        }
    }

    public final int N0() {
        int i = this.j0;
        int i2 = this.k0;
        if (i <= 0 || i2 <= 0) {
            Configuration configuration = getContext().getResources().getConfiguration();
            i = nm.M(configuration.screenWidthDp);
            i2 = nm.M(configuration.screenHeightDp);
        }
        return nm.M(Math.min(i, i2) >= nm.M(600.0f) ? 58.0f : i > i2 ? 48.0f : 56.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r2.getSelectedItemsCount() > 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (xa7.p3(r0.k) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O(boolean z) {
        boolean z2;
        e eVar = this.n1;
        if (eVar == null || !(eVar instanceof yv1)) {
            return;
        }
        yv1 yv1Var = (yv1) eVar;
        zx3 zx3Var = this.k1 ? this.b2 : this.Q1;
        String obj = zx3Var != null ? zx3Var.getText().toString() : null;
        if (this.O2 == null) {
            j22 j22Var = this.K1;
            z2 = true;
            if (j22Var != null) {
            }
            if (u74.g(this.Q2).e(obj, yv1Var.C8) <= 0) {
                xa7 xa7Var = yv1Var.K5;
                if (xa7Var != null) {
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
        qu4.d(this.R1, emb.C(this.y0.e, this.z0.e, qkh.a(this.A0.e), this.Y2 ? 0.0f : 1.0f));
    }

    public final void P0() {
        LongSparseArray longSparseArray;
        f22 f22Var = this.d;
        if (f22Var != null) {
            f22Var.setVisibility(4);
        }
        Object obj = this.C2;
        if (obj != null) {
            this.C2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof xxa) {
                ((xxa) obj).d();
            }
        }
        J();
        j22 j22Var = this.m4;
        this.m4 = null;
        if (j22Var != null) {
            j22Var.A(false);
        }
        R();
        mta mtaVar = this.k2;
        if (mtaVar != null) {
            mtaVar.x(false);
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
            p32 p32Var = (p32) longSparseArray.valueAt(i);
            if (p32Var != null) {
                ArrayList arrayList = this.q3;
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
            j22[] j22VarArr = this.I1;
            if (i2 >= j22VarArr.length) {
                break;
            }
            j22 j22Var2 = j22VarArr[i2];
            if (j22Var2 != null) {
                j22Var2.w();
                this.d.removeView(j22VarArr[i2]);
                j22VarArr[i2] = null;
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
            WeakHashMap weakHashMap = fef.a;
            vdf.c(fragmentView);
        }
    }

    public final void Q() {
        z12 z12Var = this.U1;
        s12 s12Var = this.T1;
        r12 r12Var = this.a2;
        if (r12Var == null || r12Var.getVisibility() != 0 || r12Var.getAlpha() == 0.0f) {
            s12Var.setTranslationY(0.0f);
            z12Var.setAlpha(1.0f);
            return;
        }
        float f = this.v0.e;
        float abs = Math.abs(nm.V1(-1.0f, 1.0f, f));
        z12Var.setAlpha(abs * abs * abs * abs);
        s12Var.setTranslationY(nm.V1(0.0f, ((r12Var.getTranslationY() + r12Var.getTop()) - s12Var.getTop()) + nm.M(8.0f), h63.j.getInterpolation(f)));
    }

    public final void Q0() {
        f22 f22Var;
        J();
        this.O3 = false;
        if (g0() != null) {
            E(0);
        }
        r22 r22Var = this.r3;
        r22Var.a = 0;
        r22Var.b = 0;
        r22Var.c = 0;
        r22Var.d = 0;
        r22Var.e = 0;
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            this.D3 = null;
            valueAnimator.cancel();
        }
        this.C3 = j1(this.K1);
        j22 j22Var = this.x3;
        if (j22Var != null) {
            this.x3 = null;
            j22Var.H();
        }
        this.y3 = false;
        j22 j22Var2 = this.K1;
        if (j22Var2 != null) {
            j22Var2.E();
        }
        j22 j22Var3 = this.L1;
        if (j22Var3 != null && j22Var3 != this.K1) {
            j22Var3.E();
        }
        this.t3 = false;
        this.u3 = false;
        if (this.v3 && (f22Var = this.d) != null) {
            f22Var.removeCallbacks(this.w3);
        }
        this.v3 = false;
        v12 v12Var = this.Q1;
        if (v12Var != null && this.J4 != null) {
            l1();
        }
        if (v12Var != null) {
            v12Var.s(false);
            v12Var.e();
        }
        x12 x12Var = this.b2;
        if (x12Var != null) {
            x12Var.s(false);
            x12Var.e();
        }
    }

    public final void R() {
        a aVar = this.j2;
        if (aVar.r0) {
            aVar.t(true);
        }
        mta mtaVar = this.k2;
        if (mtaVar == null || !mtaVar.Q) {
            return;
        }
        mtaVar.y(true);
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.P2) {
            return false;
        }
        e eVar = this.n1;
        if (eVar instanceof yv1) {
            yv1 yv1Var = (yv1) eVar;
            tub tubVar = yv1Var.e;
            if (yv1Var.i() != null || ((pe2.T(tubVar) && tubVar.megagroup) || !pe2.T(tubVar))) {
                gj7.w1(this.Q2).c4.edit().putBoolean("silent_" + yv1Var.a(), !z).commit();
            }
        }
        if (L(j0().getText())) {
            return true;
        }
        B();
        if (this.A0.f) {
            this.P2 = true;
            this.g3.r1(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long k0 = k0();
        j22 j22Var = this.K1;
        return qk.Y(this.Q2, k0, f0() + (j22Var != null ? j22Var.getSelectedItemsCount() : 1), new d8f() { // from class: l12
            @Override // d8f
            public final void a(Object obj) {
                v22 v22Var = v22.this;
                v22Var.P2 = true;
                v22Var.g3.r1(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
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
        r12 r12Var;
        ?? r5;
        u12 u12Var;
        if (this.d == null || this.K1 == null || this.f4) {
            return;
        }
        yz yzVar = this.i3;
        yzVar.K = 0;
        RectF rectF = yzVar.A;
        RectF rectF2 = yzVar.y;
        int[] iArr = yzVar.b;
        float[] fArr = yzVar.k;
        yzVar.C = N0();
        uz uzVar = this.b;
        yzVar.a(uzVar.getWidth());
        yzVar.c = uzVar.getHeight();
        yzVar.d = this.d.getWidth();
        yzVar.e = this.d.getHeight();
        boolean z2 = this.o1;
        yzVar.f = z2 ? 0 : this.W.c;
        yzVar.g = this.W.e;
        int i2 = this.w;
        yzVar.h = i2;
        yzVar.i = this.d.getWidth() - i2;
        yzVar.j = q0();
        for (int i3 = 0; i3 < 2; i3++) {
            fArr[i3] = (yzVar.f + iArr[i3]) - yzVar.j;
        }
        j22 j22Var = this.L1;
        boolean z3 = j22Var != null && ((this.K1 instanceof o72) || (j22Var instanceof o72));
        yzVar.r = z3;
        yzVar.s = z3 ? this.l1 : 0.0f;
        n52 n52Var = this.l2;
        yzVar.l = n52Var != null ? n52Var.d : 0.0f;
        yzVar.a(this.j4);
        if (yzVar.m) {
            float f3 = yzVar.p;
            f = (nm.M(78.0f) * yzVar.o) + rh4.z(fArr[1], f3, yzVar.n, f3);
        } else if (yzVar.r) {
            float f4 = fArr[0];
            f = rh4.z(fArr[1], f4, yzVar.s, f4);
        } else {
            f = fArr[0];
        }
        float max = Math.max(f, 0.0f);
        float f5 = yzVar.l;
        yzVar.u = rh4.z(0.0f, max, f5, max) - yzVar.t;
        yzVar.v = 1.0f - f5;
        int i4 = this.i4;
        yzVar.w = i4;
        yzVar.x = Color.alpha(i4) == 255 && !z2;
        int M = nm.M(7.0f);
        rectF2.setEmpty();
        yzVar.z = 0.0f;
        r12 r12Var2 = this.a2;
        if (r12Var2 == null || r12Var2.getVisibility() != 0 || r12Var2.getAlpha() <= 0.0f) {
            i = 0;
            z = 1;
            f2 = 1.0f;
        } else {
            float s0 = s0(yzVar) + r12Var2.getTop();
            float f6 = M;
            i = 0;
            f2 = 1.0f;
            z = 1;
            rectF2.set(r12Var2.getX() + f6, s0 + f6, (r12Var2.getX() + r12Var2.getWidth()) - f6, (s0 + r12Var2.getHeight()) - f6);
            yzVar.z = r12Var2.getAlpha();
        }
        rectF.setEmpty();
        yzVar.B = 0.0f;
        s12 s12Var = this.E2;
        if (s12Var != null) {
            r12Var = r12Var2;
            z(yzVar, s12Var, s12Var.getY(), M, M, s12Var.getAlpha());
        } else {
            r12Var = r12Var2;
        }
        s12 s12Var2 = this.P1;
        if (s12Var2 != null && (u12Var = this.O1) != null && u12Var.getAlpha() > 0.0f) {
            z(yzVar, s12Var2, s12Var2.getY(), M + u12Var.getTop() + ((int) this.c3), 0, s12Var2.getAlpha() * u12Var.getAlpha());
        }
        s12 s12Var3 = this.T1;
        if (s12Var3 != null) {
            float f7 = (r12Var == null || r12Var.getVisibility() != 0 || r12Var.getAlpha() == 0.0f) ? 0.0f : this.v0.e;
            if (f7 < f2) {
                z(yzVar, s12Var3, s12Var3.getTop(), 0, 0, (f2 - f7) * s12Var3.getAlpha());
            }
        }
        vo voVar = this.L2;
        if (voVar != null) {
            int i5 = i;
            z(yzVar, voVar, voVar.getY(), i5 == true ? 1 : 0, i, voVar.getAlpha());
            r5 = i5;
        } else {
            r5 = i;
        }
        yzVar.a((int) this.d0);
        yzVar.D = Math.max(yzVar.f, yzVar.u - nm.M(f2));
        j22 j22Var2 = this.L1;
        if (j22Var2 == null || n52Var == null || n52Var.d != 0.0f) {
            j22Var2 = this.K1;
        }
        float f8 = this.K1.k() ? 0.0f : f2;
        j22 j22Var3 = this.L1;
        if (j22Var3 != null) {
            f8 = rh4.z(j22Var3.k() ? 0.0f : f2, f8, yzVar.m ? yzVar.n : yzVar.r ? yzVar.s : f2, f8);
        }
        float M2 = nm.M(6.0f) + N0() + yzVar.f;
        if (!rectF2.isEmpty()) {
            M2 = rh4.z(rectF2.bottom + nm.M(5.33f), M2, yzVar.z, M2);
        }
        yzVar.E = M2;
        yzVar.F = (j22Var2.l() || n52Var == null || !n52Var.h || !n52Var.g) ? 0.0f : n52Var.d;
        yzVar.G = rectF.isEmpty() ? yzVar.e : rectF.top - nm.M(9.0f);
        yzVar.H = yzVar.B * f8;
        j22 j22Var4 = this.K1;
        j22 j22Var5 = this.L1;
        yzVar.a(iArr[r5]);
        yzVar.a(iArr[z]);
        yzVar.a(yzVar.c);
        yzVar.a(yzVar.d);
        yzVar.a(yzVar.e);
        yzVar.a(yzVar.f);
        yzVar.a(yzVar.g);
        yzVar.a(yzVar.h);
        yzVar.a(yzVar.i);
        yzVar.a(yzVar.j);
        yzVar.a(fArr[r5]);
        yzVar.a(fArr[z]);
        yzVar.a(yzVar.l);
        yzVar.a(yzVar.m ? f2 : 0.0f);
        yzVar.a(yzVar.n);
        yzVar.a(yzVar.o);
        yzVar.a(yzVar.p);
        yzVar.a(yzVar.q);
        yzVar.a(yzVar.r ? f2 : 0.0f);
        yzVar.a(yzVar.s);
        yzVar.a(yzVar.t);
        yzVar.a(yzVar.u);
        yzVar.a(yzVar.v);
        yzVar.a(yzVar.w >>> 16);
        yzVar.a(yzVar.w & 65535);
        yzVar.a(yzVar.x ? f2 : 0.0f);
        yzVar.a(rectF2.left);
        yzVar.a(rectF2.top);
        yzVar.a(rectF2.right);
        yzVar.a(rectF2.bottom);
        yzVar.a(yzVar.z);
        yzVar.a(rectF.left);
        yzVar.a(rectF.top);
        yzVar.a(rectF.right);
        yzVar.a(rectF.bottom);
        yzVar.a(yzVar.B);
        yzVar.a(yzVar.C);
        yzVar.a(yzVar.D);
        yzVar.a(yzVar.E);
        yzVar.a(yzVar.F);
        yzVar.a(yzVar.G);
        yzVar.a(yzVar.H);
        boolean z4 = (j22Var4 == yzVar.M && j22Var5 == yzVar.N && yzVar.K == yzVar.L) ? r5 : z;
        if (!z4) {
            int i6 = r5;
            while (true) {
                if (i6 >= yzVar.K) {
                    break;
                }
                if (Float.compare(yzVar.I[i6], yzVar.J[i6]) != 0) {
                    z4 = z;
                    break;
                }
                i6++;
            }
        }
        float[] fArr2 = yzVar.J;
        yzVar.J = yzVar.I;
        yzVar.I = fArr2;
        yzVar.L = yzVar.K;
        yzVar.M = j22Var4;
        yzVar.N = j22Var5;
        if (z4) {
            yzVar.a++;
            this.f4 = z;
            try {
                H();
            } finally {
                this.f4 = r5;
            }
        }
    }

    public final void S0(boolean z) {
        e eVar;
        View view = this.S3;
        em1 em1Var = this.R3;
        if (view != null) {
            view.removeOnLayoutChangeListener(em1Var);
            this.S3 = null;
        }
        if (!z || (eVar = this.n1) == null || eVar.getFragmentView() == null) {
            return;
        }
        View fragmentView = eVar.getFragmentView();
        this.S3 = fragmentView;
        fragmentView.addOnLayoutChangeListener(em1Var);
    }

    public final void T() {
        ad1 ad1Var = new ad1(this, getContext(), this.d1, LaunchActivity.R(), this.a, (byte) 1);
        this.J4 = ad1Var;
        ad1Var.p(new i75((Object) this, (byte) 20));
        f22 f22Var = this.d;
        f22Var.addView(this.J4, f22Var.indexOfChild(this.P1), nqh.e(-1, -1, 83));
        ad1 ad1Var2 = this.J4;
        ad1Var2.getAdapter().c = false;
        ad1Var2.getAdapter().d = false;
        ad1Var2.getAdapter().e = false;
        e eVar = this.n1;
        if (eVar instanceof yv1) {
            ad1Var2.getAdapter().q0 = false;
            yv1 yv1Var = (yv1) eVar;
            x77 adapter = ad1Var2.getAdapter();
            yv1Var.i();
            tub tubVar = yv1Var.e;
            adapter.getClass();
            adapter.p0 = tubVar;
            ad1Var2.getAdapter().V(yv1Var.y8);
            ad1Var2.getAdapter().i0 = yv1Var.e != null;
        } else {
            ad1Var2.getAdapter().q0 = true;
            ad1Var2.getAdapter().V(null);
            ad1Var2.getAdapter().i0 = false;
        }
        ad1Var2.getAdapter().j0 = false;
        l1();
    }

    public final void T0(boolean z, boolean z2) {
        this.v0.a(z, z2);
        zx3 j0 = j0();
        this.k1 = z;
        zx3 j02 = j0();
        final byte b = 1;
        final boolean z3 = this.P1.getTag() != null;
        j22 j22Var = this.K1;
        final boolean z4 = this.k1 && (j22Var == this.s1 || j22Var == this.z1);
        r12 r12Var = this.a2;
        u12 u12Var = this.O1;
        if (z2) {
            r12Var.setVisibility(z3 ? 0 : 8);
            ViewPropertyAnimator duration = r12Var.animate().alpha((z4 && z3) ? 1.0f : 0.0f).setDuration(320L);
            h63 h63Var = h63.h;
            duration.setInterpolator(h63Var).setUpdateListener(new c12(this, (byte) 4)).withEndAction(new Runnable(this) { // from class: d12
                public final /* synthetic */ v22 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    v22 v22Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                v22Var.O1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                v22Var.a2.setVisibility(8);
                            }
                            v22Var.w1();
                            break;
                    }
                }
            }).start();
            u12Var.setVisibility(0);
            u12Var.animate().translationY((z4 || !z3) ? u12Var.getMeasuredHeight() : 0.0f).alpha((z4 || !z3) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(h63Var).setUpdateListener(new c12(this, r3)).withEndAction(new Runnable(this) { // from class: d12
                public final /* synthetic */ v22 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = r4;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    v22 v22Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                v22Var.O1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                v22Var.a2.setVisibility(8);
                            }
                            v22Var.w1();
                            break;
                    }
                }
            }).start();
        } else {
            r12Var.setVisibility((z4 && z3) ? 0 : 8);
            r12Var.setAlpha((z4 && z3) ? 1.0f : 0.0f);
            w1();
            u12Var.setAlpha((z4 || !z3) ? 0.0f : 1.0f);
            u12Var.setTranslationY((z4 || !z3) ? u12Var.getMeasuredHeight() : 0.0f);
            u12Var.setVisibility((z4 || !z3) ? (byte) 8 : (byte) 0);
        }
        if (j0 != j02) {
            j0.m(true);
            j02.setText(nn.cloneSpans(j0.getText()));
            j02.getEditText().setAllowTextEntitiesIntersection(j0.getEditText().getAllowTextEntitiesIntersection());
            if (j0.getEditText().isFocused()) {
                j02.getEditText().requestFocus();
                j02.getEditText().setSelection(j0.getEditText().getSelectionStart(), j0.getEditText().getSelectionEnd());
            }
        }
        nm.h3(new rs0(this, b));
    }

    public final void U() {
        ArrayList arrayList = this.q3;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            p32 p32Var = (p32) arrayList.get(size);
            if ((p32Var != this.K1 || this.Q) && p32Var != this.L1) {
                arrayList.remove(size);
                p32Var.w();
                ViewParent parent = p32Var.getParent();
                f22 f22Var = this.d;
                if (parent == f22Var) {
                    f22Var.removeView(p32Var);
                }
            }
        }
    }

    public final void U0(int i, xa7 xa7Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (xa7Var != null && (chatAttachAlertPhotoLayout = this.s1) != null) {
            chatAttachAlertPhotoLayout.q0();
        }
        if (this.O2 == xa7Var && this.N2 == i) {
            return;
        }
        this.O2 = xa7Var;
        if (xa7Var != null && xa7Var.K2()) {
            i = this.O2.V3() ? 2 : this.O2.h3() ? 1 : 0;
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
        m52 m52Var = this.F1;
        if (m52Var != null) {
            m52Var.setSendTransitionProgress(f);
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
        ze zeVar = this.H4;
        if (zeVar != null) {
            this.H4 = null;
            zeVar.dismiss();
        }
        o82 o82Var = this.v1;
        if (o82Var != null) {
            ze zeVar2 = o82Var.A1;
            if (zeVar2 != null) {
                o82Var.A1 = null;
                zeVar2.dismiss();
            }
            w51 w51Var = o82Var.z1;
            if (w51Var != null && w51Var.isShowing()) {
                w51Var.W();
                w51Var.C0();
            }
        }
        o82 o82Var2 = this.w1;
        if (o82Var2 != null) {
            ze zeVar3 = o82Var2.A1;
            if (zeVar3 != null) {
                o82Var2.A1 = null;
                zeVar3.dismiss();
            }
            w51 w51Var2 = o82Var2.z1;
            if (w51Var2 != null && w51Var2.isShowing()) {
                w51Var2.W();
                w51Var2.C0();
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0() && PhotoViewer.s0().e2 == this) {
            PhotoViewer.s0().A(false, true);
        }
        ry1 ry1Var = this.p1;
        if (ry1Var != null) {
            this.p1 = null;
            ry1Var.f(false);
        }
        dz0 dz0Var = this.q1;
        if (dz0Var != null) {
            this.q1 = null;
            if (dz0Var.isShowing()) {
                dz0Var.dismiss();
            }
        }
        this.I4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.r0(false);
        }
        v12 v12Var = this.Q1;
        if (v12Var != null) {
            nm.x1(v12Var.getEditText());
        }
        x12 x12Var = this.b2;
        if (x12Var != null) {
            nm.x1(x12Var.getEditText());
        }
        d0();
        if (this.F4 != null) {
            this.F4 = null;
            P0();
        } else {
            o1 o1Var = this.R;
            if (o1Var != null) {
                nm.r(o1Var);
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
        f22 f22Var;
        fo0 fo0Var = this.k4;
        if (fo0Var.f == z) {
            lc4 lc4Var = fo0Var.h;
            if (lc4Var != null && lc4Var.h) {
                return;
            }
            if (fo0Var.e == (z ? 1.0f : 0.0f)) {
                return;
            }
        }
        boolean z3 = z2 && (f22Var = this.d) != null && f22Var.isAttachedToWindow();
        this.l4 = !z3;
        try {
            fo0Var.a(z, z3);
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
            f22 f22Var = this.d;
            byte b = 0;
            animatorSet.playTogether(ObjectAnimator.ofFloat(f22Var, (Property<f22, Float>) View.TRANSLATION_Y, nm.M(10.0f) + (f22Var != null ? f22Var.getMeasuredHeight() : 0)), ObjectAnimator.ofInt(this.f, fp.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(h63.g);
            this.y.addListener(new rz(this, b));
            yv7.e().k(yv7.l1, 512);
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

    public final void Y(j22 j22Var) {
        o72 o72Var = this.z1;
        if (j22Var == o72Var) {
            o72Var.i0 = false;
            ViewPropertyAnimator viewPropertyAnimator = o72Var.g0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                o72Var.g0 = null;
            }
            o72Var.R.setAlpha(0.0f);
            o72Var.b0 = null;
            n72 n72Var = o72Var.P;
            ArrayList arrayList = n72Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((m72) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    l72 l72Var = (l72) arrayList2.get(i2);
                    oxa oxaVar = l72Var.s;
                    if (oxaVar != null) {
                        oxaVar.b(l72Var.O.z);
                        l72Var.s = null;
                    }
                }
            }
            arrayList.clear();
            n72Var.c.clear();
            n72Var.h = new ArrayList();
            n72Var.d = new HashMap();
            n72Var.requestLayout();
            o72Var.g0();
        }
        j22Var.setVisibility(8);
        if (j22Var != this.s1) {
            ViewParent parent = j22Var.getParent();
            f22 f22Var = this.d;
            if (parent == f22Var) {
                f22Var.removeView(j22Var);
            }
        }
        j22Var.B();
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
            v22 v22Var = chatAttachAlertPhotoLayout.d;
            chatAttachAlertPhotoLayout.E1 = (v22Var.c2 == 0 || v22Var.J0) ? false : true;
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
        r7 r7Var = this.z2;
        if (r7Var != null) {
            this.y2.setTranslationY(0.0f);
            r7Var.setVisibility(8);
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
            if ((eVar instanceof yv1) && !((yv1) eVar).C()) {
                z2 = true;
                if (this.D4 == z2) {
                    if (z2) {
                        gj7.w1(this.Q2).U1().b();
                    }
                    this.D4 = z2;
                    ImageView imageView = this.F0;
                    imageView.setVisibility(0);
                    ImageView imageView2 = this.H0;
                    imageView2.setVisibility(0);
                    ViewPropertyAnimator scaleY = imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f);
                    h63 h63Var = h63.h;
                    scaleY.setInterpolator(h63Var).setDuration(420L).withEndAction(new i12(this, z2, b2)).start();
                    imageView2.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(h63Var).setDuration(420L).withEndAction(new i12(this, z2, b)).start();
                    if (z2) {
                        qd qdVar = this.G0;
                        Objects.requireNonNull(qdVar);
                        imageView.postDelayed(new pd(qdVar, (byte) 1), 220L);
                        qd qdVar2 = this.I0;
                        Objects.requireNonNull(qdVar2);
                        imageView2.postDelayed(new pd(qdVar2, (byte) 1), 220L);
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

    @Override // yy0
    public final void a() {
        this.K1.K();
        if (this.k2 != null) {
            n0();
        }
        nm.k2(ki6.M0(2131754917, "AccDescrAttachButton"));
        if (this.T2 || this.S2) {
            return;
        }
        K();
    }

    @Override // kc4
    public final void a0(float f, int i) {
        if (i == 6 && f == 0.0f && !this.l4) {
            D(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(long j, String str, boolean z, boolean z2) {
        long j2;
        cic cicVar;
        ppb ppbVar;
        LongSparseArray longSparseArray = this.J1;
        byte b = 0;
        if (longSparseArray.get(j) != null && Objects.equals(str, ((p32) longSparseArray.get(j)).getStartCommand())) {
            p32 p32Var = (p32) longSparseArray.get(j);
            if (p32Var.V) {
                p32Var.V = false;
            }
            if (longSparseArray.get(j) == null) {
                ((p32) longSparseArray.get(j)).a0.setSwipeOffsetAnimationDisallowed(true);
                e1((j22) longSparseArray.get(j), -j, z2);
                if (z) {
                    p32 p32Var2 = (p32) longSparseArray.get(j);
                    qzc b2 = gj7.w1(p32Var2.T).b2(Long.valueOf(p32Var2.O));
                    ArrayList<ppb> arrayList = sy6.e0(p32Var2.T).b.bots;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            ppbVar = null;
                            break;
                        }
                        ppb ppbVar2 = arrayList.get(i);
                        i++;
                        ppbVar = ppbVar2;
                        if (ppbVar.bot_id == p32Var2.O) {
                            break;
                        }
                    }
                    if (ppbVar != null) {
                        nm.i3(new az1(p32Var2, ppbVar.show_in_side_menu ? ppbVar.show_in_attach_menu ? ki6.a0("BotAttachMenuShortcatAddedAttachAndSide", null, 2131753093, b2.first_name) : ki6.a0("BotAttachMenuShortcatAddedSide", null, 2131753092, b2.first_name) : ki6.a0("BotAttachMenuShortcatAddedAttach", null, 2131753094, b2.first_name), (byte) 12), 200L);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        e eVar = this.n1;
        if (eVar instanceof yv1) {
            p32 p32Var3 = new p32(this, this.a, getContext());
            p32 p32Var4 = (p32) longSparseArray.get(j);
            if (p32Var4 != null) {
                ArrayList arrayList2 = this.q3;
                if (!arrayList2.contains(p32Var4)) {
                    arrayList2.add(p32Var4);
                }
            }
            longSparseArray.put(j, p32Var3);
            ((p32) longSparseArray.get(j)).setDelegate(new c90(this, p32Var3, str, j));
            yv1 yv1Var = (yv1) eVar;
            xa7 replyingMessageObject = yv1Var.e0.getReplyingMessageObject();
            p32 p32Var5 = (p32) longSparseArray.get(j);
            long a = yv1Var.a();
            int i2 = replyingMessageObject != null ? replyingMessageObject.k.id : 0;
            long t7 = yv1Var.t7();
            fy0 fy0Var = p32Var5.M;
            int i3 = this.Q2;
            p32Var5.T = i3;
            p32Var5.P = a;
            p32Var5.O = j;
            p32Var5.R = i2;
            p32Var5.S = t7;
            p32Var5.U = str;
            a8 a8Var = p32Var5.d0;
            if (a8Var != null) {
                sy6.e0(i3);
                a8Var.setVisibility(0);
            }
            fy0Var.setBotUser(gj7.w1(i3).b2(Long.valueOf(j)));
            fy0Var.p(i3, j);
            i2e i2eVar = new i2e();
            i2eVar.peer = gj7.w1(i3).n1(a);
            i2eVar.bot = gj7.w1(i3).s1(j);
            i2eVar.silent = false;
            i2eVar.platform = "android";
            if (a < 0) {
                j2 = 0;
                vub P0 = gj7.w1(i3).P0(-a);
                if (P0 != null && (cicVar = P0.default_send_as) != null) {
                    i2eVar.send_as = gj7.w1(i3).p1(cicVar);
                }
            } else {
                j2 = 0;
            }
            if (str != null) {
                i2eVar.start_param = str;
            }
            if (i2 != 0) {
                vfa.B(i3);
                v6c v6cVar = new v6c();
                v6cVar.reply_to_msg_id = i2;
                i2eVar.reply_to = v6cVar;
                if (t7 != j2) {
                    v6cVar.monoforum_peer_id = gj7.w1(i3).n1(t7);
                    i2eVar.reply_to.flags |= 32;
                }
            } else if (t7 != j2) {
                b7c b7cVar = new b7c();
                i2eVar.reply_to = b7cVar;
                b7cVar.monoforum_peer_id = gj7.w1(i3).n1(t7);
            }
            JSONObject u = ny0.u(p32Var5.c, false);
            if (u != null) {
                vxb vxbVar = new vxb();
                i2eVar.theme_params = vxbVar;
                vxbVar.data = u.toString();
            }
            ConnectionsManager.getInstance(i3).sendRequest(i2eVar, new i32(p32Var5, i3, b));
            yv7.f(i3).b(p32Var5, yv7.B1);
        }
        if (longSparseArray.get(j) == null) {
        }
    }

    @Override // yy0
    public final boolean b() {
        return true;
    }

    public final void b0(d dVar) {
        String M0 = ki6.M0(2131752045, null);
        vy0 vy0Var = this.y2;
        vy0Var.setText(M0);
        this.e2 = false;
        this.E2.setVisibility(8);
        this.c2 = (byte) 1;
        this.J0 = true;
        this.K0 = true;
        this.r1 = false;
        this.N0 = dVar;
        r7 r7Var = this.z2;
        if (r7Var != null) {
            vy0Var.setTranslationY(-nm.M(8.0f));
            r7Var.setVisibility(0);
            r7Var.setClickable(true);
            r7Var.setAlpha(1.0f);
            r7Var.setScaleX(1.0f);
            r7Var.setScaleY(1.0f);
        }
    }

    public final void b1(e eVar) {
        if ((eVar instanceof yv1) && pe2.V(((yv1) eVar).e)) {
            new u41(this.B2, this.a).f(gj7.w1(this.Q2).r4.x1.f(), new az1(this, eVar, (byte) 6)).j();
        }
    }

    @Override // xz
    public final void c() {
        d0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            xxa xxaVar = this.U3;
            if (xxaVar != null) {
                xxaVar.d();
            }
            AnimatorSet animatorSet2 = this.V3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.y = null;
            this.H = (byte) 0;
        }
    }

    public final void c0(q22 q22Var, boolean z) {
        boolean z2;
        boolean z3 = this.c2 != 0 || this.f2 || this.J0 || this.R0;
        byte b = 3;
        byte b2 = 2;
        if (z) {
            q22Var.c = ki6.M0(2131753911, null);
            q22Var.d = new rs0(this, b2);
            q22Var.e = (byte) 3;
        } else if (this.A2 || z3) {
            vy0 vy0Var = this.y2;
            q22Var.c = vy0Var != null ? vy0Var.getText() : null;
            if (this.Q0 && this.c2 != 2 && this.A2 && !z3) {
                q22Var.d = new rs0(this, b);
                q22Var.e = (byte) 2;
            }
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        boolean z4 = (z || chatAttachAlertPhotoLayout == null) ? false : true;
        q22Var.g = ((z4 || z) && this.A2 && this.c2 == 0 && !this.f2) || (z4 && !this.J0 && !this.f2 && (!(this.c2 == 0 && this.A2) && (this.S2 || this.T2)));
        if (z4 && this.A2 && this.r1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.z0()) {
                z2 = true;
                q22Var.h = z2;
                q22Var.i = (z4 || !this.K0 || this.z2 == null) ? false : true;
            }
        }
        z2 = false;
        q22Var.h = z2;
        q22Var.i = (z4 || !this.K0 || this.z2 == null) ? false : true;
    }

    public final boolean c1(boolean z, boolean z2) {
        v12 v12Var;
        float f;
        int i;
        j22 j22Var;
        this.w0.a(z, true);
        s12 s12Var = this.P1;
        if (z == (s12Var.getTag() != null)) {
            return false;
        }
        AnimatorSet animatorSet = this.Y1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        s12Var.setTag(z ? 1 : null);
        v12 v12Var2 = this.Q1;
        if (v12Var2.getEditText().isFocused()) {
            j(v12Var2.getEditText());
        }
        v12Var2.m(true);
        this.b2.m(true);
        n52 n52Var = this.l2;
        s12 s12Var2 = this.E2;
        s12 s12Var3 = this.T1;
        if (z) {
            if (!this.R0) {
                s12Var.setVisibility(0);
            }
            s12Var3.setVisibility(0);
        } else if (this.e2 && !n52Var.f) {
            s12Var2.setVisibility(0);
        }
        j22 j22Var2 = this.K1;
        boolean z3 = (j22Var2 == this.s1 || j22Var2 == this.z1) && this.k1;
        r12 r12Var = this.a2;
        u12 u12Var = this.O1;
        z12 z12Var = this.U1;
        if (z2) {
            this.Y1 = new AnimatorSet();
            if (z3) {
                r12Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(s12Var, (Property<s12, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(u12Var, (Property<u12, Float>) property, (!z || z3) ? 0.0f : 1.0f));
            if (!z || z3) {
                v12Var = v12Var2;
            } else {
                u12Var.setVisibility(0);
                v12Var = v12Var2;
                arrayList.add(ObjectAnimator.ofFloat(u12Var, (Property<u12, Float>) View.TRANSLATION_Y, 0.0f));
            }
            arrayList.add(ObjectAnimator.ofFloat(r12Var, (Property<r12, Float>) property, (z && z3) ? 1.0f : 0.0f));
            Property property2 = View.SCALE_X;
            arrayList.add(ObjectAnimator.ofFloat(s12Var3, (Property<s12, Float>) property2, z ? 1.0f : 0.2f));
            Property property3 = View.SCALE_Y;
            arrayList.add(ObjectAnimator.ofFloat(s12Var3, (Property<s12, Float>) property3, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(s12Var3, (Property<s12, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(z12Var, (Property<z12, Float>) property2, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(z12Var, (Property<z12, Float>) property3, z ? 1.0f : 0.2f));
            if (n52Var.f) {
                arrayList.add(ObjectAnimator.ofFloat(s12Var, (Property<s12, Float>) View.TRANSLATION_Y, z ? 0.0f : nm.M(48.0f)));
            } else if (this.e2) {
                arrayList.add(ObjectAnimator.ofFloat(s12Var2, (Property<s12, Float>) View.TRANSLATION_Y, z ? nm.M(36.0f) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(s12Var2, (Property<s12, Float>) property, z ? 0.0f : 1.0f));
            }
            byte b = 3;
            if (z3) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new c12(this, b));
                arrayList.add(ofFloat);
            }
            this.Y1.playTogether(arrayList);
            this.Y1.setInterpolator(new DecelerateInterpolator());
            this.Y1.setDuration(180L);
            this.Y1.addListener(new x5(this, z, z3, b));
            this.Y1.start();
            i = 0;
        } else {
            v12Var = v12Var2;
            s12Var.setAlpha(z ? 1.0f : 0.0f);
            u12Var.setAlpha((z && z3) ? 1.0f : 0.0f);
            if (!z || z3) {
                f = 0.0f;
                i = 0;
            } else {
                i = 0;
                u12Var.setVisibility(0);
                f = 0.0f;
                u12Var.setTranslationY(0.0f);
            }
            s12Var3.setScaleX(z ? 1.0f : 0.2f);
            s12Var3.setScaleY(z ? 1.0f : 0.2f);
            s12Var3.setAlpha(z ? 1.0f : f);
            r12Var.setVisibility((z && z3) ? i : 8);
            r12Var.setAlpha((z && z3) ? 1.0f : f);
            z12Var.setScaleX(z ? 1.0f : 0.2f);
            z12Var.setScaleY(z ? 1.0f : 0.2f);
            if (n52Var.f) {
                s12Var.setTranslationY(z ? f : nm.M(48.0f));
            } else if (this.e2 && ((j22Var = this.K1) == null || j22Var.X())) {
                s12Var2.setTranslationY(z ? nm.M(84.0f) : f);
            }
            if (!z) {
                s12Var.setVisibility(4);
                s12Var3.setVisibility(4);
            }
            if (z3) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.K1.getSelectedItemsCount());
        }
        z12Var.g(i, z2);
        z12Var.i(f0() + this.K1.getSelectedItemsCount(), this.O2 != null ? 0L : gj7.w1(this.Q2).Q1(k0()), true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v12Var.getLayoutParams();
        int max = Math.max(nm.M(48.0f), z12Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            v12Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override // xz
    public void d() {
        p22 p22Var = this.g3;
        if (p22Var == null || this.E4) {
            this.F4 = null;
            P0();
        } else {
            o1 o1Var = new o1(this, (byte) 17);
            this.F4 = o1Var;
            p22Var.k(o1Var);
        }
    }

    public final void d0() {
        j22 j22Var;
        if (this.H == 1) {
            yz yzVar = this.i3;
            float f = yzVar.t;
            xxa xxaVar = this.U3;
            if (xxaVar != null) {
                this.U3 = null;
                xxaVar.d();
            }
            AnimatorSet animatorSet = this.V3;
            if (animatorSet != null) {
                this.V3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            d22 d22Var = this.T3;
            d22Var.getClass();
            d22Var.a(this, valueOf);
            this.H = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            up1 up1Var = this.W3;
            this.W3 = null;
            if (up1Var != null) {
                up1Var.run();
            }
            this.E2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.X3;
            if (valueAnimator != null) {
                this.X3 = null;
                valueAnimator.cancel();
            }
            if (f <= 0.0f || (j22Var = this.K1) == null) {
                yzVar.t = 0.0f;
                j22 j22Var2 = this.K1;
                if (j22Var2 != null) {
                    j22Var2.setTranslationY(0.0f);
                    return;
                }
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
            ofFloat.addUpdateListener(new rl(this, j22Var, (byte) 7));
            ofFloat.addListener(new u5((Object) this, (Object) j22Var, (byte) 15));
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(h63.f);
            this.X3 = ofFloat;
            ofFloat.start();
        }
    }

    public final void d1(j22 j22Var) {
        long j = this.i2;
        i92 i92Var = this.X0;
        if (j22Var == i92Var) {
            j = i92Var.O;
        } else if (j22Var == this.s1) {
            j = 1;
        } else if (j22Var == this.u1) {
            j = 3;
        } else if (j22Var == this.y1) {
            j = 4;
        } else if (j22Var == this.t1) {
            j = 5;
        } else if (j22Var == this.x1) {
            j = 6;
        } else if (j22Var == this.v1) {
            j = 9;
        } else if (j22Var == this.A1) {
            j = 10;
        } else if (j22Var == this.B1) {
            j = 11;
        } else if (j22Var == this.w1) {
            j = 12;
        } else if (j22Var == this.C1) {
            j = 14;
        } else if (j22Var == this.D1) {
            j = 13;
        } else if (j22Var == this.E1) {
            j = 16;
        } else if (j22Var == this.F1) {
            j = 17;
        }
        e1(j22Var, j, true);
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != yv7.V0 && i != yv7.f5 && i != yv7.H1) {
            if (i == yv7.o5) {
                this.O0 = gj7.w1(b6f.w0).J0();
            }
        } else {
            o22 o22Var = this.H2;
            if (o22Var != null) {
                o22Var.f();
            }
        }
    }

    @Override // xz, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        x12 x12Var;
        v12 v12Var;
        if (this.K1.x() || this.Q) {
            return;
        }
        j22 j22Var = this.K1;
        m52 m52Var = this.F1;
        byte b = 0;
        boolean z = (j22Var != m52Var || m52Var == null || m52Var.c0 || m52Var.d1 == null) ? false : true;
        this.G1 = z;
        if (!z && (v12Var = this.Q1) != null) {
            j(v12Var.getEditText());
        }
        if (!this.G1 && (x12Var = this.b2) != null) {
            j(x12Var.getEditText());
        }
        e eVar = this.n1;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        boolean z2 = this.I4;
        byte b2 = 14;
        wie wieVar = this.a;
        if (z2 || eVar == null || this.K1.getSelectedItemsCount() <= 0 || this.J0) {
            int i = 0;
            while (true) {
                j22[] j22VarArr = this.I1;
                if (i >= j22VarArr.length) {
                    break;
                }
                j22 j22Var2 = j22VarArr[i];
                if (j22Var2 != null && this.K1 != j22Var2) {
                    j22Var2.x();
                }
                i++;
            }
            nm.t3(this, ro2.p(aje.u0(aje.U6, wieVar), 0), true, new b12(this, b2));
            if (eVar != null) {
                nm.q3(this, eVar.isLightStatusBar());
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
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, eVar.getParentActivity());
        String M0 = ki6.M0(2131751322, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131751323, null);
        alertDialog$Builder.j(ki6.M0(2131751329, null), new b12(this, b));
        byte b3 = 3;
        alertDialog$Builder.g(ki6.M0(2131752532, null), new b12(this, b3));
        zeVar.setOnCancelListener(new vt0(this, b3));
        zeVar.R = new n1(this, b2);
        this.H4 = zeVar;
        zeVar.show();
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            cke.X(textView, aje.k7, wieVar);
        }
    }

    public final void e0(EditTextBoldCursor editTextBoldCursor, boolean z, int i) {
        if (this.Q) {
            return;
        }
        if (!editTextBoldCursor.isFocusable() || !editTextBoldCursor.isShown()) {
            if (i > 0) {
                nm.i3(new rt1((Object) this, (Object) editTextBoldCursor, z, i, (byte) 1), 50L);
                return;
            } else {
                this.D2 = false;
                return;
            }
        }
        u(true, false);
        editTextBoldCursor.requestFocus();
        if (z) {
            nm.h3(new az1(this, editTextBoldCursor, (byte) 7));
        }
    }

    public final void e1(j22 j22Var, long j, boolean z) {
        b72 b72Var;
        b72 b72Var2;
        int i;
        v22 v22Var = this;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (v22Var.C2 == null && v22Var.L1 == null && v22Var.Y1 == null) {
            j22 j22Var2 = v22Var.K1;
            if (j22Var2 == j22Var) {
                j22Var2.V();
                return;
            }
            o82 o82Var = v22Var.w1;
            e eVar = v22Var.n1;
            if (j22Var == o82Var && !b6f.h(v22Var.Q2).p()) {
                new lt8(eVar, 39, false).show();
                return;
            }
            v22Var.z0.a(j == 1, z);
            v22Var.B0.c(Long.valueOf(j), z);
            v22Var.K2 = false;
            v22Var.I2 = false;
            v22Var.M2 = 0.0f;
            v22Var.L2.setVisibility(8);
            RadialProgressView radialProgressView = v22Var.J2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            s12 s12Var = v22Var.E2;
            s12Var.setAlpha(1.0f);
            s12Var.setTranslationY(v22Var.M2);
            int i2 = 0;
            while (true) {
                LongSparseArray longSparseArray = v22Var.J1;
                if (i2 >= longSparseArray.size()) {
                    break;
                }
                ((p32) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
                i2++;
            }
            v22Var.i2 = j;
            t12 t12Var = v22Var.F2;
            int childCount = t12Var.getChildCount();
            int i3 = 0;
            while (i3 < childCount) {
                View childAt = t12Var.getChildAt(i3);
                float f2 = f;
                if (childAt instanceof l22) {
                    ((l22) childAt).b(true);
                } else if (childAt instanceof k22) {
                    ((k22) childAt).a(true);
                }
                i3++;
                f = f2;
            }
            float f3 = f;
            v22Var.L1 = j22Var;
            mta mtaVar = v22Var.k2;
            if (mtaVar != null) {
                mtaVar.x(false);
            }
            n52 n52Var = v22Var.l2;
            if (n52Var.d == f3) {
                v22Var.p1(v22Var.L1);
            }
            boolean z2 = v22Var.L1.r() != 0;
            if (n52Var.g != z2) {
                n52Var.g = z2;
                n52Var.a();
            }
            v22Var.R();
            v22Var.K1.C();
            j22 j22Var3 = v22Var.L1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v22Var.s1;
            if (j22Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            v22Var.L1.T(v22Var.K1);
            v22Var.L1.setVisibility(0);
            v22Var.A(v22Var.L1);
            v22Var.J();
            if (j22Var.getParent() != null) {
                v22Var.d.removeView(v22Var.L1);
            }
            int indexOfChild = v22Var.d.indexOfChild(v22Var.K1);
            if (v22Var.L1.getParent() != v22Var.d) {
                O0(v22Var.L1);
                f22 f22Var = v22Var.d;
                j22 j22Var4 = v22Var.L1;
                if (j22Var4 != v22Var.x1) {
                    indexOfChild++;
                }
                f22Var.addView(j22Var4, indexOfChild, nqh.c(-1.0f, -1));
            }
            rs0 rs0Var = new rs0(v22Var, (byte) 7);
            j22 j22Var5 = v22Var.K1;
            boolean z3 = j22Var5 instanceof o72;
            d22 d22Var = v22Var.m1;
            if (z3 || (v22Var.L1 instanceof o72)) {
                int max = Math.max(v22Var.L1.getWidth(), v22Var.K1.getWidth());
                j22 j22Var6 = v22Var.L1;
                if (j22Var6 instanceof o72) {
                    j22Var6.setTranslationX(max);
                    j22 j22Var7 = v22Var.K1;
                    if ((j22Var7 instanceof ChatAttachAlertPhotoLayout) && (b72Var2 = ((ChatAttachAlertPhotoLayout) j22Var7).h0) != null) {
                        b72Var2.setVisibility(4);
                    }
                } else {
                    v22Var.K1.setTranslationX(-max);
                    j22 j22Var8 = v22Var.L1;
                    if (j22Var8 == chatAttachAlertPhotoLayout && (b72Var = ((ChatAttachAlertPhotoLayout) j22Var8).h0) != null) {
                        b72Var.setVisibility(0);
                    }
                }
                v22Var.L1.setAlpha(1.0f);
                v22Var.K1.setAlpha(1.0f);
                j22 j22Var9 = v22Var.K1;
                if (z) {
                    d22Var.getClass();
                    d22Var.a(j22Var9, valueOf);
                    v22Var.d.getViewTreeObserver().addOnPreDrawListener(new gh1(v22Var, j22Var, rs0Var, (byte) 1));
                } else {
                    j22Var9.D(1.0f);
                    v22Var.L1.D(1.0f);
                    v22Var.K1.u();
                    v22Var.L1.u();
                    v22Var.d.invalidate();
                    j22 j22Var10 = v22Var.K1;
                    Float valueOf2 = Float.valueOf(1.0f);
                    d22Var.getClass();
                    d22Var.a(j22Var10, valueOf2);
                    rs0Var.run();
                }
            } else if (z) {
                AnimatorSet animatorSet = v22Var.s2;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    v22Var.s2 = null;
                }
                v22Var.V0 = false;
                if (n52Var.f) {
                    n52Var.f = false;
                    v22Var.x0.a(false, true);
                    if (v22Var.e2 && v22Var.P1.getTag() == null) {
                        s12Var.setVisibility(0);
                    }
                    if (eVar != null) {
                        nm.q3(v22Var, eVar.isLightStatusBar());
                    }
                }
                v22Var.S();
                yz yzVar = v22Var.i3;
                yzVar.p = Math.max(yzVar.k[0], f3);
                yzVar.q = yzVar.u;
                yzVar.n = f3;
                yzVar.o = f3;
                yzVar.m = true;
                v22Var.L1.setAlpha(f3);
                j22 j22Var11 = v22Var.K1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat(v22Var.K1, d22Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(n52Var, n52.i, n52Var.d, 0.0f));
                animatorSet2.setDuration(180L);
                animatorSet2.setInterpolator(h63.f);
                v22Var = this;
                animatorSet2.addListener(new c22(v22Var, yzVar, rs0Var, j22Var11, (byte) 0));
                v22Var.C2 = animatorSet2;
                j22 j22Var12 = v22Var.K1;
                d22Var.getClass();
                d22Var.a(j22Var12, valueOf);
                animatorSet2.start();
            } else {
                j22Var5.setAlpha(f3);
                rs0Var.run();
                v22Var.u1();
                v22Var.d.invalidate();
            }
            a aVar = v22Var.j2;
            if (aVar != null) {
                boolean z4 = j22Var instanceof p32;
                p32 p32Var = z4 ? (p32) j22Var : null;
                if (p32Var == null || !p32Var.l0) {
                    i = 0;
                    if (v22Var.o3) {
                        v22Var.o3 = false;
                        v22Var.e1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        v22Var.v1();
                        v22Var.B0();
                    }
                } else {
                    int customActionBarColorKey = p32Var.getCustomActionBarColorKey();
                    wie wieVar = v22Var.a;
                    int u0 = customActionBarColorKey >= 0 ? aje.u0(customActionBarColorKey, wieVar) : p32Var.getCustomActionBarBackground();
                    boolean z5 = p32Var.o0;
                    v22Var.e1 = z5;
                    v22Var.p3 = u0;
                    v22Var.o3 = true;
                    ix0 ix0Var = new ix0();
                    ix0Var.m((SparseIntArray) ix0Var.b, z5 ? u0 : 0, wieVar);
                    ix0Var.m((SparseIntArray) ix0Var.c, z5 ? u0 : 0, wieVar);
                    aVar.updateColors();
                    ix0Var.j(aVar, 1.0f);
                    aVar.invalidate();
                    if (mtaVar != null) {
                        int c = ix0Var.c(aje.A6);
                        mtaVar.setTitleColor(c);
                        i = 0;
                        mtaVar.e0(c, false);
                        mtaVar.d0(ix0Var.c(aje.o8), false);
                        mtaVar.i0();
                    } else {
                        i = 0;
                    }
                    v22Var.M(u0);
                }
                aVar.setForcedMenuWidth((j == 1 || j == 6 || j == 17 || z4) ? nm.M(46.0f) : j == 4 ? nm.M(84.0f) : i);
            }
        }
    }

    public final int f0() {
        bb7 bb7Var;
        za7 za7Var;
        e eVar = this.n1;
        if (!(eVar instanceof yv1) || (bb7Var = ((yv1) eVar).C5) == null || (za7Var = bb7Var.b) == null) {
            return 0;
        }
        return za7Var.g.size();
    }

    public final void f1(boolean z, Boolean bool) {
        v22 v22Var;
        if (this.v1 == null) {
            v22Var = this;
            o82 o82Var = new o82(v22Var, getContext(), false, this.a, bool);
            v22Var.v1 = o82Var;
            v22Var.I1[1] = o82Var;
            o82Var.setDelegate(new b12(v22Var, (byte) 18));
        } else {
            v22Var = this;
        }
        v22Var.e1(v22Var.v1, 9L, z);
    }

    @Override // xz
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
        s12 s12Var;
        s12 s12Var2;
        s12 s12Var3;
        vo voVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.s3;
        if (viewArr != null || (s12Var = this.P1) == null || (s12Var2 = this.T1) == null || (s12Var3 = this.E2) == null || (voVar = this.L2) == null || (radialProgressView = this.J2) == null) {
            return viewArr;
        }
        View[] viewArr2 = {s12Var, s12Var2, s12Var3, voVar, radialProgressView};
        this.s3 = viewArr2;
        return viewArr2;
    }

    public final void g1(int i) {
        r22 r22Var = this.r3;
        int i2 = r22Var.c - i;
        if (i2 > 0) {
            j22 j22Var = this.K1;
            RecyclerView keyboardList = j22Var != null ? j22Var.getKeyboardList() : null;
            if (keyboardList != null && keyboardList.isShown() && keyboardList.getLayoutManager() != null) {
                i2 = Math.min(i2, Math.max(0, keyboardList.canScrollVertically(1) ? (keyboardList.computeVerticalScrollRange() - keyboardList.computeVerticalScrollOffset()) - keyboardList.computeVerticalScrollExtent() : 0));
            }
            if (i2 > 0) {
                r22Var.c -= i2;
                this.d.requestLayout();
            }
        }
    }

    @Override // xz
    public final ArrayList h() {
        ArrayList<eke> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            j22[] j22VarArr = this.I1;
            if (i >= j22VarArr.length) {
                arrayList.add(new eke(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.c5));
                return arrayList;
            }
            j22 j22Var = j22VarArr[i];
            if (j22Var != null && (themeDescriptions = j22Var.getThemeDescriptions()) != null) {
                arrayList.addAll(themeDescriptions);
            }
            i++;
        }
    }

    public final tub h0() {
        e eVar = this.n1;
        return eVar instanceof yv1 ? ((yv1) eVar).e : gj7.w1(this.Q2).O0(Long.valueOf(-this.d1));
    }

    public final void h1(boolean z) {
        this.y3 = false;
        j22 j22Var = this.x3;
        if (j22Var != null) {
            this.x3 = null;
            j22Var.H();
        }
        j22 j22Var2 = this.K1;
        if (j22Var2 == null) {
            return;
        }
        this.x3 = j22Var2;
        r22 r22Var = this.r3;
        int i = r22Var.a;
        int i2 = this.e0;
        if (i2 < 0) {
            i2 = this.W.g;
        }
        this.z3 = Math.max(i, Math.max(0, i2 - this.W.e));
        this.A3 = r22Var.a;
        this.B3 = z;
        if ((this.K1 instanceof p32) && !this.K2) {
            this.E2.setVisibility(z ? 8 : 0);
        }
        this.x3.I(z);
    }

    public final float i0() {
        return r3.getMeasuredHeight() - ((1.0f - this.P1.getAlpha()) * (r3.getMeasuredHeight() - nm.M(84.0f)));
    }

    public final void i1() {
        j22 j22Var;
        int i;
        if (this.Q1 == null || this.b2 == null || (j22Var = this.K1) == null) {
            return;
        }
        if (j22Var.getOwnEmojiPanelView() != null) {
            i = this.K1.q() ? this.K1.getOwnEmojiPadding() : 0;
        } else {
            zx3 j0 = j0();
            int emojiPadding = j0.e ? j0.getEmojiPadding() : 0;
            if (j0.Q) {
                this.t3 = true;
            }
            i = emojiPadding;
        }
        oz ozVar = this.K;
        if (i <= 0) {
            if (ozVar.w == 0 || this.u3) {
                return;
            }
            this.u3 = true;
            ozVar.i(this.t3 && !this.J);
            return;
        }
        this.t3 = false;
        if (ozVar.w != i || ozVar.s == 1 || this.u3) {
            this.u3 = false;
            ozVar.g(i);
            t0(r0());
        }
    }

    public final zx3 j0() {
        j22 j22Var;
        return (this.k1 && ((j22Var = this.K1) == this.s1 || j22Var == this.z1)) ? this.b2 : this.Q1;
    }

    public final long k0() {
        e eVar = this.n1;
        return eVar instanceof yv1 ? ((yv1) eVar).a() : this.d1;
    }

    public final void k1(boolean z, boolean z2) {
        j22 j22Var;
        this.x0.a(z, z2);
        n52 n52Var = this.l2;
        if (z != n52Var.f) {
            n52Var.f = z;
            AnimatorSet animatorSet = this.s2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.s2 = null;
            }
            s12 s12Var = this.E2;
            if (!z && this.e2 && this.P1.getTag() == null) {
                s12Var.setVisibility(0);
            }
            e eVar = this.n1;
            if (eVar != null) {
                if (z) {
                    nm.q3(this, ro2.h(aje.u0(this.k3 ? aje.ch : aje.b5, this.a)) > 0.699999988079071d);
                } else {
                    nm.q3(this, eVar.isLightStatusBar());
                }
            }
            if (!z2) {
                if (z && this.e2 && ((j22Var = this.K1) == null || j22Var.X())) {
                    s12Var.setVisibility(4);
                }
                n52Var.b(z ? 1.0f : 0.0f);
                return;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.s2 = animatorSet2;
            animatorSet2.setDuration((long) (Math.abs((z ? 1.0f : 0.0f) - n52Var.d) * 180.0f));
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(n52Var, n52.i, z ? 1.0f : 0.0f));
            this.s2.playTogether(arrayList);
            this.s2.addListener(new y7((Object) this, z, (byte) 14));
            this.s2.setInterpolator(h63.g);
            this.s2.setDuration(220L);
            this.s2.start();
        }
    }

    public final int l0() {
        r12 r12Var;
        int N0 = N0() + nm.M(7.0f);
        return (!this.k1 || (r12Var = this.a2) == null || r12Var.getVisibility() != 0 || r12Var.getAlpha() <= 0.0f) ? N0 : nm.Y1(r12Var.getAlpha(), N0, r12Var.getMeasuredHeight() + nm.M(11.0f) + nm.M(1.0f) + m0());
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.S1;
        v12 v12Var = this.Q1;
        v12Var.getLocationOnScreen(iArr);
        if (this.J4 != null) {
            j22 j22Var = this.K1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if ((j22Var == chatAttachAlertPhotoLayout || j22Var == this.z1) && this.k1) {
                r12 r12Var = this.a2;
                alpha = (r12Var.getAlpha() * r12Var.getMeasuredHeight()) + (r12Var.getY() - this.J4.getTop());
            } else {
                alpha = (-v12Var.getHeight()) - this.r3.a;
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
        return (nm.M(6.0f) + (nm.M(23.0f) + ((N0() / 2) - nm.M(1.0f)))) - nm.M(11.0f);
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
            z12 z12Var = this.U1;
            if (selectedItemsCount == 0) {
                z12Var.g(0, i != 0);
                c1(false, i != 0);
            } else {
                if (c1(true, i != 0) || i == 0) {
                    z12Var.g(selectedItemsCount, i != 0);
                    z12Var.a();
                } else {
                    z12Var.g(selectedItemsCount, true);
                    z12Var.a();
                }
            }
            this.K1.O(selectedItemsCount);
            O(i != 0);
            if (this.K1 == this.s1 && ((this.n1 instanceof yv1) || this.c2 != 0 || this.f2)) {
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
            xa7 xa7Var = this.O2;
            long Q1 = (xa7Var == null || xa7Var.E5()) ? gj7.w1(this.Q2).Q1(k0()) : 0L;
            j22 j22Var = this.K1;
            z12Var.i(f0() + (j22Var != null ? j22Var.getSelectedItemsCount() : 0), Q1, true);
            v12 v12Var = this.Q1;
            if (v12Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v12Var.getLayoutParams();
                int max = Math.max(nm.M(48.0f), z12Var.l());
                if (marginLayoutParams.rightMargin != max) {
                    marginLayoutParams.rightMargin = max;
                    v12Var.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public final vta n0() {
        if (this.d == null) {
            return null;
        }
        if (this.n2 == null) {
            vta vtaVar = new vta(getContext());
            this.n2 = vtaVar;
            this.d.addView(vtaVar, nqh.c(-1.0f, -1));
        }
        return this.n2;
    }

    public final void n1(float f) {
        int i = 0;
        while (i < 2) {
            zx3 zx3Var = i == 0 ? this.Q1 : this.b2;
            t54 emojiView = zx3Var != null ? zx3Var.getEmojiView() : null;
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

    public final int o0(j22 j22Var) {
        int q0 = (q0() + j22Var.getButtonsHideOffset()) - nm.M(13.0f);
        return j22Var == this.s1 ? Math.min(q0, l0()) : q0;
    }

    public final void o1() {
        i65 i65Var = this.g1;
        if (i65Var != null) {
            i65Var.updateColors();
            i65Var.invalidateSelf();
        }
        i65 i65Var2 = this.f1;
        if (i65Var2 != null) {
            i65Var2.updateColors();
            i65Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j1;
            if (i >= arrayList.size()) {
                return;
            }
            ((i65) arrayList.get(i)).updateColors();
            ((i65) arrayList.get(i)).invalidateSelf();
            i++;
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        mta mtaVar;
        if (this.W0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
                return;
            }
            return;
        }
        if (this.m2 && (mtaVar = this.k2) != null && mtaVar.S()) {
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

    @Override // xz, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.n1;
        if (eVar != null) {
            nm.q3(this, eVar.isLightStatusBar());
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
        wie wieVar = this.a;
        if (z) {
            return aje.u0(aje.ch, wieVar);
        }
        boolean a = wieVar != null ? wieVar.a() : aje.I.o();
        Iterator it = this.B0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            td6 td6Var = (td6) it.next();
            long longValue = ((Long) td6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += td6Var.c();
            }
        }
        return ro2.f(trh.a(f, 0.0f, 1.0f), aje.u0(aje.b5, wieVar), aje.u0(a ? aje.U6 : aje.c5, wieVar));
    }

    public final void p1(j22 j22Var) {
        mta mtaVar;
        boolean z = j22Var == null || j22Var.b0();
        n52 n52Var = this.l2;
        if (n52Var != null && n52Var.h != z) {
            n52Var.h = z;
            n52Var.a();
        }
        if (this.m2 != z) {
            this.m2 = z;
            if (!z && (mtaVar = this.k2) != null) {
                mtaVar.x(false);
            }
            this.j2.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b4  */
    @Override // xz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        float c;
        f22 f22Var;
        float a;
        int i;
        int i2;
        if (this.d == null || g0() == null || this.K1 == null) {
            return;
        }
        oz ozVar = this.K;
        lc4 lc4Var = ozVar.a;
        p8f p8fVar = ozVar.d;
        float f = (lc4Var.h && ozVar.s != 1 && this.W.g == 0) ? p8fVar.d.a : ozVar.w;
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
            c = p8fVar.d.a;
        } else {
            if (ozVar.H != null && ozVar.K > 0) {
                float f3 = this.W.g;
                float f4 = ozVar.J;
                if (f3 < f4) {
                    c = Math.max(f4, Math.min(ozVar.w, p8fVar.d.a));
                }
            }
            c = ozVar.c();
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
        r22 r22Var = this.r3;
        boolean z2 = r22Var.e == 0 && max3 > 0;
        r22Var.e = max3;
        j22 j22Var = this.K1;
        RecyclerView keyboardList = (max3 <= 0 || !I(j22Var)) ? null : j22Var.getKeyboardList();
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
        if (z2 && this.H3 == null && !this.V0 && this.L1 == null && this.C2 == null && I(j22Var)) {
            int currentItemTop = j22Var.getCurrentItemTop();
            int o0 = o0(j22Var);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                RecyclerView keyboardList2 = j22Var.getKeyboardList();
                keyboardList2.I0();
                this.H3 = keyboardList2;
                this.I3 = currentItemTop;
                this.J3 = o0;
                this.K3 = Math.max(1, max3 - max2);
                this.L3 = max2;
                this.G3 = false;
                t1();
                if (!k() && !ozVar.a.h && Math.abs(this.d0 - r0()) < 1.0f) {
                    int i4 = this.J3;
                    if (currentItemTop <= i4) {
                        this.H3 = null;
                    } else {
                        this.G3 = true;
                        keyboardList2.D0(currentItemTop - i4, yv7.Y3, h63.h);
                    }
                    if (this.x3 != null) {
                        if (!this.B3 || (i = this.z3) <= (i2 = this.A3)) {
                            int i5 = this.z3;
                            a = i5 > 0 ? trh.a(max2 / i5, 0.0f, 1.0f) : x0() ? 1.0f : 0.0f;
                        } else {
                            a = trh.a((max2 - i2) / (i - i2), 0.0f, 1.0f);
                        }
                        j22 j22Var2 = this.x3;
                        int i6 = this.e0;
                        if (i6 < 0) {
                            i6 = this.W.g;
                        }
                        j22Var2.F(a, Math.max(0, i6 - this.W.e) - r22Var.a);
                    }
                    int r0 = r0();
                    t0(r0);
                    if (this.y3 && (f22Var = this.d) != null && !f22Var.isLayoutRequested()) {
                        this.d.requestLayout();
                    }
                    if (!k() || Math.abs(c - r0) >= 1.0f) {
                    }
                    t0(r0);
                    if (ozVar.w == 0) {
                        boolean z3 = this.u3;
                        zx3 zx3Var = this.b2;
                        zx3 zx3Var2 = this.Q1;
                        if (z3) {
                            if (zx3Var2 != null) {
                                zx3Var2.e();
                            }
                            if (zx3Var != null) {
                                zx3Var.e();
                            }
                        }
                        int i7 = 0;
                        while (i7 < 2) {
                            zx3 zx3Var3 = i7 == 0 ? zx3Var2 : zx3Var;
                            if (zx3Var3 != null && zx3Var3.getEmojiView() != null && zx3Var3.getEmojiView().getVisibility() != 8 && !zx3Var3.e && !zx3Var3.Q) {
                                zx3Var3.k();
                                zx3Var3.getEmojiView().setTranslationY(0.0f);
                            }
                            i7++;
                        }
                    }
                    g1(r0);
                    if (this.J) {
                        int i8 = r22Var.d;
                        int i9 = this.W.g;
                        if (i8 != i9) {
                            r22Var.d = i9;
                            this.d.requestLayout();
                            if ((this.K1 instanceof p32) && !this.K2) {
                                int i10 = 0;
                                while (true) {
                                    LongSparseArray longSparseArray = this.J1;
                                    if (i10 >= longSparseArray.size()) {
                                        break;
                                    }
                                    ((p32) longSparseArray.valueAt(i10)).setMeasureOffsetY(nm.M(84.0f));
                                    i10++;
                                }
                            }
                            j22 j22Var3 = this.K1;
                            if (j22Var3 != null) {
                                View findFocus = j22Var3.findFocus();
                                if (findFocus instanceof EditText) {
                                    findFocus.requestRectangleOnScreen(new Rect(0, 0, findFocus.getWidth(), findFocus.getHeight()), false);
                                }
                            }
                        }
                    }
                    j22 j22Var4 = this.x3;
                    if (j22Var4 != null) {
                        this.x3 = null;
                        j22Var4.H();
                        this.d.requestLayout();
                        return;
                    }
                    return;
                }
            }
        }
        RecyclerView recyclerView2 = this.H3;
        if (recyclerView2 != null && !this.G3) {
            if (j22Var != null && j22Var.getKeyboardList() == recyclerView2 && this.L1 == null && recyclerView2.K) {
                int currentItemTop2 = j22Var.getCurrentItemTop();
                if (currentItemTop2 != Integer.MAX_VALUE) {
                    if (max3 == 0) {
                        int i11 = this.J3;
                        if (currentItemTop2 <= i11) {
                            this.H3 = null;
                        } else {
                            this.G3 = true;
                            recyclerView2.D0(currentItemTop2 - i11, yv7.Y3, h63.h);
                        }
                    } else {
                        float a2 = trh.a((max2 - this.L3) / this.K3, 0.0f, 1.0f);
                        int round = Math.round(nm.Y1(a2, this.I3, this.J3));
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
        r12 r12Var = this.a2;
        return r0 + (r12Var != null ? (int) (r12Var.getAlpha() * r12Var.getMeasuredHeight()) : 0);
    }

    public final void q1(j22 j22Var, int i) {
        int currentItemTop;
        j22 j22Var2;
        if (j22Var == null || (currentItemTop = j22Var.getCurrentItemTop()) == Integer.MAX_VALUE) {
            return;
        }
        boolean z = false;
        if (j22Var == this.K1) {
            this.b4 = currentItemTop;
            RecyclerView recyclerView = this.H3;
            if (recyclerView != null && (currentItemTop <= this.J3 || (this.G3 && recyclerView.getScrollState() == 0))) {
                this.H3 = null;
                this.G3 = false;
            }
            t1();
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) j22Var.getLayoutParams();
        int h = mq1.h(11.0f, layoutParams == null ? 0 : layoutParams.topMargin, currentItemTop);
        j22 j22Var3 = this.K1;
        char c = j22Var3 == j22Var ? (char) 0 : (char) 1;
        if ((j22Var3 instanceof o72) || (this.L1 instanceof o72)) {
            Object obj = this.C2;
            if ((obj instanceof xxa) && ((xxa) obj).f) {
                z = true;
            }
        }
        int[] iArr = this.i3.b;
        if (iArr[c] != h || z) {
            iArr[c] = h;
            this.d.invalidate();
        }
        if (i == 0 || j22Var != (j22Var2 = this.K1)) {
            return;
        }
        RecyclerView keyboardList = j22Var2 != null ? j22Var2.getKeyboardList() : null;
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
        yn7 yn7Var;
        if (this.s1 == null || (yn7Var = this.u2) == null) {
            return;
        }
        boolean z2 = !ChatAttachAlertPhotoLayout.j0();
        yn7Var.e = z2;
        if (!z) {
            yn7Var.f.a(z2);
        }
        yn7Var.invalidateSelf();
        D(true);
    }

    public final float s0(yz yzVar) {
        float N0 = N0() - ((r0 - nm.M(46.0f)) / 2.0f);
        return Math.max(N0, (yzVar.u - this.a2.getTop()) + nm.V1(nm.Y1(this.j4, nm.M(13.0f), m0()) + nm.M(9.0f), N0 - nm.M(1.0f), this.j4));
    }

    public final void s1(boolean z) {
        j22 j22Var = this.s1;
        if (!z) {
            d1(j22Var);
            return;
        }
        if (this.Q0) {
            if (this.z1 == null) {
                Context context = getContext();
                wie wieVar = this.C0;
                if (wieVar == null) {
                    wieVar = this.a;
                }
                o72 o72Var = new o72(this, wieVar, context);
                o72Var.S = 0.0f;
                o72Var.T = 0.0f;
                o72Var.U = 0.0f;
                o72Var.V = 0.0f;
                o72Var.W = 0.0f;
                o72Var.a0 = 0.0f;
                o72Var.b0 = null;
                o72Var.c0 = false;
                o72Var.e0 = 0.0f;
                o72Var.i0 = false;
                o72Var.k0 = TLObject.FLAG_31;
                o72Var.l0 = false;
                v22 v22Var = o72Var.d;
                o72Var.m0 = !v22Var.o();
                o72Var.M = wieVar;
                o72Var.n = true;
                o72Var.setWillNotDraw(false);
                TextView textView = new TextView(context);
                o72Var.R = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = aje.d5;
                wie wieVar2 = o72Var.c;
                cke.X(textView, i, wieVar2);
                textView.setText(ki6.M0(2131753911, null));
                textView.setTypeface(nm.o());
                textView.setCompoundDrawablePadding(nm.M(4.0f));
                textView.setPadding(0, 0, nm.M(10.0f), 0);
                textView.setAlpha(0.0f);
                ov ovVar = new ov(o72Var, context, wieVar2, (byte) 10);
                o72Var.N = ovVar;
                ovVar.setAdapter(new vs(o72Var, (byte) 3));
                tb6 tb6Var = new tb6(1, false);
                o72Var.O = tb6Var;
                ovVar.setLayoutManager(tb6Var);
                ovVar.setClipChildren(false);
                ovVar.setClipToPadding(false);
                ovVar.setOverScrollMode(2);
                ovVar.setVerticalScrollBarEnabled(false);
                n72 n72Var = new n72(o72Var, context);
                o72Var.P = n72Var;
                n72Var.setClipToPadding(true);
                n72Var.setClipChildren(true);
                o72Var.addView(ovVar, nqh.c(-1.0f, -1));
                o72Var.setBlur3Capture(ovVar);
                o72Var.h0 = v22Var.s1;
                n72Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o72Var.h0;
                n72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                n72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                n72Var.c();
                UndoView undoView = new UndoView(context, null, false, v22Var.C0);
                o72Var.Q = undoView;
                undoView.setEnterOffsetMargin(nm.M(32.0f));
                o72Var.addView(undoView, nqh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                o72Var.f0 = context.getResources().getDrawable(R.drawable.play_mini_video);
                this.z1 = o72Var;
                o72Var.bringToFront();
            }
            j22 j22Var2 = this.K1;
            o72 o72Var2 = this.z1;
            if (j22Var2 != o72Var2) {
                j22Var = o72Var2;
            }
            d1(j22Var);
        }
    }

    @Override // xz, android.app.Dialog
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
        r22 r22Var = this.r3;
        if (i > r22Var.c) {
            r22Var.c = i;
            f22 f22Var = this.d;
            if (f22Var != null) {
                f22Var.requestLayout();
            }
        }
    }

    public final void t1() {
        boolean z;
        j22 j22Var = this.K1;
        if (j22Var == null || this.l2 == null || this.b4 == Integer.MAX_VALUE || this.i3.m) {
            return;
        }
        j22 j22Var2 = this.L1;
        if (j22Var2 == null || !((j22Var instanceof o72) || (j22Var2 instanceof o72))) {
            this.c4 = q0();
            if (this.H3 == null) {
                if (g59.f(13.0f, q0(), this.b4) > this.K1.getButtonsHideOffset()) {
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
        zx3 j0;
        this.O3 = true;
        J();
        f22 f22Var = this.d;
        View findFocus = f22Var != null ? f22Var.findFocus() : null;
        if (findFocus != null && this.J) {
            j(findFocus);
        }
        j22 j22Var = this.K1;
        if ((j22Var == null || !j22Var.m()) && (j0 = j0()) != null && j0.e) {
            j0.m(true);
        }
    }

    public final void u1() {
        r12 r12Var = this.a2;
        if (r12Var == null) {
            return;
        }
        r12Var.setTranslationY(s0(this.i3));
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
        qzc qzcVar;
        tub tubVar;
        boolean z;
        v22 v22Var;
        g64 g64Var;
        b72 b72Var;
        ly4 ly4Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        j22 j22Var;
        j22 j22Var2;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2;
        boolean isShowing = isShowing();
        n52 n52Var = this.l2;
        s12 s12Var = this.E2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = this.s1;
        if (!isShowing) {
            Object obj = this.C2;
            if (obj != null) {
                this.C2 = null;
                if (obj instanceof Animator) {
                    ((Animator) obj).cancel();
                } else if (obj instanceof xxa) {
                    ((xxa) obj).d();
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
                J();
                xxa xxaVar = this.U3;
                if (xxaVar != null) {
                    this.U3 = null;
                    xxaVar.d();
                }
                AnimatorSet animatorSet2 = this.V3;
                if (animatorSet2 != null) {
                    this.V3 = null;
                    animatorSet2.cancel();
                }
                j22 j22Var3 = this.L1;
                if (j22Var3 != null) {
                    this.L1 = null;
                    j22 j22Var4 = this.K1;
                    if (j22Var3 == chatAttachAlertPhotoLayout3) {
                        if (j22Var4 != null && j22Var4 != chatAttachAlertPhotoLayout3) {
                            Y(j22Var4);
                        }
                        this.K1 = chatAttachAlertPhotoLayout3;
                        this.v4 = true;
                    } else if (j22Var3 != j22Var4) {
                        Y(j22Var3);
                        if (this.K1 == chatAttachAlertPhotoLayout3) {
                            this.v4 = true;
                        }
                    }
                }
                j22 j22Var5 = this.K1;
                o72 o72Var = this.z1;
                if (j22Var5 == o72Var && o72Var != null) {
                    Y(o72Var);
                    this.K1 = chatAttachAlertPhotoLayout3;
                    this.v4 = true;
                }
                this.l1 = 0.0f;
                j22[] j22VarArr = {chatAttachAlertPhotoLayout3, this.z1};
                for (int i = 0; i < 2; i++) {
                    j22 j22Var6 = j22VarArr[i];
                    if (j22Var6 != null) {
                        j22Var6.setTranslationX(0.0f);
                        j22Var6.setTranslationY(0.0f);
                        j22Var6.setAlpha(1.0f);
                    }
                }
                R();
                mta mtaVar = this.k2;
                if (mtaVar != null) {
                    mtaVar.x(false);
                }
                if (n52Var != null) {
                    n52Var.f = false;
                    n52Var.b(0.0f);
                    if (n52Var.e != 0.0f) {
                        n52Var.e = 0.0f;
                        n52Var.a();
                    }
                }
                this.x0.a(false, false);
                this.j4 = 0.0f;
                j22 j22Var7 = this.m4;
                this.m4 = null;
                if (j22Var7 != null) {
                    j22Var7.A(false);
                }
                this.n4 = null;
                this.o4 = null;
                this.p4 = (byte) 0;
                this.q4 = 0;
                if (this.e2 && s12Var != null) {
                    s12Var.setVisibility(0);
                }
                this.V0 = false;
                this.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                this.c4 = TLObject.FLAG_31;
                yz yzVar = this.i3;
                yzVar.m = false;
                yzVar.r = false;
                yzVar.n = 0.0f;
                yzVar.o = 0.0f;
                yzVar.s = 0.0f;
                yzVar.t = 0.0f;
                int[] iArr = yzVar.b;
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
        s12Var.setAlpha(1.0f);
        s12Var.setTranslationY(0.0f);
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.J1;
            if (i2 >= longSparseArray.size()) {
                break;
            }
            ((p32) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
            i2++;
        }
        byte b = this.c2;
        e eVar = this.n1;
        if (b != 2) {
            if (eVar instanceof yv1) {
                yv1 yv1Var = (yv1) eVar;
                tubVar = yv1Var.e;
                qzcVar = yv1Var.i();
            } else {
                long j = this.d1;
                int i3 = this.Q2;
                if (j >= 0) {
                    qzcVar = gj7.w1(i3).b2(Long.valueOf(this.d1));
                    tubVar = null;
                } else if (j < 0) {
                    tubVar = gj7.w1(i3).O0(Long.valueOf(-this.d1));
                    qzcVar = null;
                }
            }
            z = eVar instanceof yv1;
            if ((z && this.c2 != 2) || tubVar != null || qzcVar != null) {
                if (tubVar != null) {
                    this.S2 = pe2.p(tubVar);
                    this.T2 = pe2.u(tubVar);
                    this.U2 = pe2.o(tubVar);
                    this.V2 = pe2.r(tubVar);
                    this.W2 = !pe2.V(tubVar) && pe2.r(tubVar);
                    this.X2 = pe2.q(tubVar);
                    this.R2 = pe2.l(tubVar);
                } else {
                    this.V2 = n6f.v(qzcVar) || n6f.D(qzcVar);
                    this.W2 = !z || ((yv1) eVar).h == null;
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
            v12 v12Var = this.Q1;
            if (z || this.c2 == 2) {
                v12Var.setVisibility(this.a1 ? 0 : 4);
            }
            boolean z3 = this.T2;
            boolean z4 = this.S2;
            boolean z5 = this.R2;
            v22Var = chatAttachAlertPhotoLayout3.d;
            g64Var = chatAttachAlertPhotoLayout3.W;
            boolean z6 = !z3 || z4;
            chatAttachAlertPhotoLayout3.K0 = z6;
            chatAttachAlertPhotoLayout3.L0 = z3;
            chatAttachAlertPhotoLayout3.M0 = z4;
            chatAttachAlertPhotoLayout3.O0 = z5;
            b72Var = chatAttachAlertPhotoLayout3.h0;
            if (b72Var != null) {
                b72Var.setAlpha(z6 ? 1.0f : 0.2f);
                chatAttachAlertPhotoLayout3.h0.setEnabled(chatAttachAlertPhotoLayout3.K0);
            }
            chatAttachAlertPhotoLayout3.r1 = rz4.a().d;
            chatAttachAlertPhotoLayout3.s1 = null;
            nm.r(chatAttachAlertPhotoLayout3.t1);
            if (!((v22Var.n1 instanceof yv1) && v22Var.h0() == null) && v22Var.c2 == 0) {
                nz4 nz4Var = chatAttachAlertPhotoLayout3.r1;
                chatAttachAlertPhotoLayout3.p1 = nz4Var != null ? nz4Var.e : null;
                if (chatAttachAlertPhotoLayout3.K0) {
                    g64Var.setText(ki6.M0(2131747749, null));
                    g64Var.a(0, 0, 0);
                } else {
                    tub h0 = v22Var.h0();
                    g64Var.a(R.raw.media_forbidden, yv7.f2, yv7.f2);
                    if (pe2.P(7, h0)) {
                        g64Var.setText(ki6.M0(2131749202, null));
                    } else if (nm.F1(h0.banned_rights)) {
                        g64Var.setText(ki6.a0("AttachMediaRestrictedForever", null, 2131753908, new Object[0]));
                    } else {
                        g64Var.setText(ki6.a0("AttachMediaRestricted", null, 2131753909, ki6.v(h0.banned_rights.until_date)));
                    }
                }
            } else {
                nz4 nz4Var2 = chatAttachAlertPhotoLayout3.r1;
                chatAttachAlertPhotoLayout3.p1 = nz4Var2 == null ? null : chatAttachAlertPhotoLayout3.P0() ? nz4Var2.e : nz4Var2.f;
            }
            chatAttachAlertPhotoLayout3.k1 = chatAttachAlertPhotoLayout3.B0();
            chatAttachAlertPhotoLayout3.q0();
            if (!PhotoViewer.s0().W0()) {
                ((SparseArray) ChatAttachAlertPhotoLayout.Y1.a).clear();
            }
            chatAttachAlertPhotoLayout3.a1(false);
            chatAttachAlertPhotoLayout3.O.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.U.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.setText(ki6.M0(2131752162, null));
            chatAttachAlertPhotoLayout3.d.D(true);
            ly4Var = chatAttachAlertPhotoLayout3.p1;
            chatAttachAlertPhotoLayout3.o1 = ly4Var;
            if (ly4Var == null || chatAttachAlertPhotoLayout3.r1 != null) {
                chatAttachAlertPhotoLayout3.v1 = false;
                if (g64Var != null) {
                    g64Var.c();
                }
            }
            chatAttachAlertPhotoLayout3.U0();
            v12Var.m(true);
            this.b2.m(true);
            this.D2 = false;
            u(false, false);
            if (!this.S0 || this.T0) {
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                if (this.x1 == null) {
                    a62 a62Var = new a62(this, getContext(), this.a, (this.L0 || this.T0 || this.Y2) ? false : true);
                    this.x1 = a62Var;
                    this.I1[5] = a62Var;
                    y52 y52Var = this.y4;
                    if (y52Var != null) {
                        a62Var.setDelegate(y52Var);
                    } else {
                        a62Var.setDelegate(new b12(this, (byte) 12));
                    }
                }
                this.i2 = 5L;
                j22Var = this.x1;
            } else if (this.R0) {
                L0(false);
                j22Var = this.y1;
                this.i2 = 4L;
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            } else {
                xa7 xa7Var = this.O2;
                if (xa7Var != null) {
                    int i4 = this.N2;
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    if (i4 == -1) {
                        this.e2 = true;
                        if (xa7Var.V3()) {
                            J0(false);
                            j22Var = this.u1;
                            this.i2 = 3L;
                        } else if (this.O2.h3()) {
                            L0(false);
                            j22Var = this.y1;
                            this.i2 = 4L;
                        } else {
                            this.i2 = 1L;
                        }
                    } else {
                        if (i4 == 2) {
                            J0(false);
                            j22Var = this.u1;
                            this.i2 = 3L;
                        } else if (i4 == 1) {
                            L0(false);
                            j22Var = this.y1;
                            this.i2 = 4L;
                        } else {
                            this.i2 = 1L;
                            j22Var = chatAttachAlertPhotoLayout;
                        }
                        this.e2 = false;
                    }
                } else {
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    this.e2 = this.c2 == 0 && !this.f2;
                    this.i2 = 1L;
                }
                j22Var = chatAttachAlertPhotoLayout;
            }
            s12Var.setVisibility(this.e2 ? 0 : 8);
            if (this.K1 == j22Var || this.v4) {
                R();
                j22Var2 = this.K1;
                if (j22Var2 != j22Var) {
                    this.d.removeView(j22Var2);
                    this.K1.C();
                    this.K1.setVisibility(8);
                    this.K1.B();
                }
                this.v4 = false;
                this.K1 = j22Var;
                this.M = true;
                if (j22Var.getParent() == null) {
                    O0(this.K1);
                    this.d.addView(this.K1, 0, nqh.c(-1.0f, -1));
                }
                j22Var.setAlpha(1.0f);
                j22Var.setVisibility(0);
                j22Var.T(null);
                j22Var.U();
                p1(j22Var);
                z2 = j22Var.r() != 0;
                if (n52Var.g != z2) {
                    n52Var.g = z2;
                    n52Var.a();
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
        qzcVar = null;
        tubVar = null;
        z = eVar instanceof yv1;
        if (z) {
            if (tubVar != null) {
            }
            if (this.K0) {
            }
            if (this.Y2) {
            }
            v12 v12Var2 = this.Q1;
            if (z) {
            }
            v12Var2.setVisibility(this.a1 ? 0 : 4);
            boolean z32 = this.T2;
            boolean z42 = this.S2;
            boolean z52 = this.R2;
            v22Var = chatAttachAlertPhotoLayout3.d;
            g64Var = chatAttachAlertPhotoLayout3.W;
            if (z32) {
            }
            chatAttachAlertPhotoLayout3.K0 = z6;
            chatAttachAlertPhotoLayout3.L0 = z32;
            chatAttachAlertPhotoLayout3.M0 = z42;
            chatAttachAlertPhotoLayout3.O0 = z52;
            b72Var = chatAttachAlertPhotoLayout3.h0;
            if (b72Var != null) {
            }
            chatAttachAlertPhotoLayout3.r1 = rz4.a().d;
            chatAttachAlertPhotoLayout3.s1 = null;
            nm.r(chatAttachAlertPhotoLayout3.t1);
            if (v22Var.n1 instanceof yv1) {
            }
            nz4 nz4Var3 = chatAttachAlertPhotoLayout3.r1;
            chatAttachAlertPhotoLayout3.p1 = nz4Var3 != null ? nz4Var3.e : null;
            if (chatAttachAlertPhotoLayout3.K0) {
            }
            chatAttachAlertPhotoLayout3.k1 = chatAttachAlertPhotoLayout3.B0();
            chatAttachAlertPhotoLayout3.q0();
            if (!PhotoViewer.s0().W0()) {
            }
            chatAttachAlertPhotoLayout3.a1(false);
            chatAttachAlertPhotoLayout3.O.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.U.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.setText(ki6.M0(2131752162, null));
            chatAttachAlertPhotoLayout3.d.D(true);
            ly4Var = chatAttachAlertPhotoLayout3.p1;
            chatAttachAlertPhotoLayout3.o1 = ly4Var;
            if (ly4Var == null) {
            }
            chatAttachAlertPhotoLayout3.v1 = false;
            if (g64Var != null) {
            }
            chatAttachAlertPhotoLayout3.U0();
            v12Var2.m(true);
            this.b2.m(true);
            this.D2 = false;
            u(false, false);
            if (this.S0) {
            }
            chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            if (this.x1 == null) {
            }
            this.i2 = 5L;
            j22Var = this.x1;
            s12Var.setVisibility(this.e2 ? 0 : 8);
            if (this.K1 == j22Var) {
            }
            R();
            j22Var2 = this.K1;
            if (j22Var2 != j22Var) {
            }
            this.v4 = false;
            this.K1 = j22Var;
            this.M = true;
            if (j22Var.getParent() == null) {
            }
            j22Var.setAlpha(1.0f);
            j22Var.setVisibility(0);
            j22Var.T(null);
            j22Var.U();
            p1(j22Var);
            if (j22Var.r() != 0) {
            }
            if (n52Var.g != z2) {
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
        if (tubVar != null) {
        }
        if (this.K0) {
        }
        if (this.Y2) {
        }
        v12 v12Var22 = this.Q1;
        if (z) {
        }
        v12Var22.setVisibility(this.a1 ? 0 : 4);
        boolean z322 = this.T2;
        boolean z422 = this.S2;
        boolean z522 = this.R2;
        v22Var = chatAttachAlertPhotoLayout3.d;
        g64Var = chatAttachAlertPhotoLayout3.W;
        if (z322) {
        }
        chatAttachAlertPhotoLayout3.K0 = z6;
        chatAttachAlertPhotoLayout3.L0 = z322;
        chatAttachAlertPhotoLayout3.M0 = z422;
        chatAttachAlertPhotoLayout3.O0 = z522;
        b72Var = chatAttachAlertPhotoLayout3.h0;
        if (b72Var != null) {
        }
        chatAttachAlertPhotoLayout3.r1 = rz4.a().d;
        chatAttachAlertPhotoLayout3.s1 = null;
        nm.r(chatAttachAlertPhotoLayout3.t1);
        if (v22Var.n1 instanceof yv1) {
        }
        nz4 nz4Var32 = chatAttachAlertPhotoLayout3.r1;
        chatAttachAlertPhotoLayout3.p1 = nz4Var32 != null ? nz4Var32.e : null;
        if (chatAttachAlertPhotoLayout3.K0) {
        }
        chatAttachAlertPhotoLayout3.k1 = chatAttachAlertPhotoLayout3.B0();
        chatAttachAlertPhotoLayout3.q0();
        if (!PhotoViewer.s0().W0()) {
        }
        chatAttachAlertPhotoLayout3.a1(false);
        chatAttachAlertPhotoLayout3.O.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.U.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.R.setText(ki6.M0(2131752162, null));
        chatAttachAlertPhotoLayout3.d.D(true);
        ly4Var = chatAttachAlertPhotoLayout3.p1;
        chatAttachAlertPhotoLayout3.o1 = ly4Var;
        if (ly4Var == null) {
        }
        chatAttachAlertPhotoLayout3.v1 = false;
        if (g64Var != null) {
        }
        chatAttachAlertPhotoLayout3.U0();
        v12Var22.m(true);
        this.b2.m(true);
        this.D2 = false;
        u(false, false);
        if (this.S0) {
        }
        chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
        if (this.x1 == null) {
        }
        this.i2 = 5L;
        j22Var = this.x1;
        s12Var.setVisibility(this.e2 ? 0 : 8);
        if (this.K1 == j22Var) {
        }
        R();
        j22Var2 = this.K1;
        if (j22Var2 != j22Var) {
        }
        this.v4 = false;
        this.K1 = j22Var;
        this.M = true;
        if (j22Var.getParent() == null) {
        }
        j22Var.setAlpha(1.0f);
        j22Var.setVisibility(0);
        j22Var.T(null);
        j22Var.U();
        p1(j22Var);
        if (j22Var.r() != 0) {
        }
        if (n52Var.g != z2) {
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
        mta mtaVar = this.k2;
        if (mtaVar == null) {
            return;
        }
        boolean z = this.k3;
        int i = z ? aje.Qg : aje.d5;
        wie wieVar = this.a;
        int u0 = aje.u0(i, wieVar);
        mtaVar.setTitleColor(u0);
        mtaVar.e0(u0, false);
        mtaVar.d0(aje.u0(z ? aje.Rg : aje.C5, wieVar), false);
        mtaVar.updateColors();
    }

    public final boolean w0() {
        if (!this.k1) {
            return false;
        }
        j22 j22Var = this.K1;
        return j22Var == this.s1 || j22Var == this.z1;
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
        return i > nm.M(20.0f);
    }

    public final boolean y0(View view) {
        j22 j22Var = this.K1;
        return r0() > this.W.e && this.L1 == null && I(j22Var) && j22Var.getKeyboardList() == view;
    }

    public v22(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
