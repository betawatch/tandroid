// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class d24 extends FrameLayout implements xue, s84, fq7, nq5 {
    public static final /* synthetic */ int W2 = 0;
    public boolean A0;
    public boolean A1;
    public final Rect A2;
    public final m7 B0;
    public final vzc[] B1;
    public final GradientDrawable B2;
    public final w14 C0;
    public final LongSparseArray C1;
    public int C2;
    public final z14 D0;
    public final LongSparseArray D1;
    public ArrayList D2;
    public final uz3 E0;
    public int E1;
    public int E2;
    public final f04 F0;
    public final ux3 F1;
    public long F2;
    public final ey9 G0;
    public final int G1;
    public final wn0 G2;
    public final ImageView H;
    public final a04 H0;
    public final int[] H1;
    public ArrayList H2;
    public final ImageView I;
    public final d04 I0;
    public int I1;
    public Drawable I2;
    public AnimatorSet J;
    public b24 J0;
    public int J1;
    public int J2;
    public AnimatorSet K;
    public final yz3 K0;
    public int K1;
    public int K2;
    public float L;
    public final np4 L0;
    public int L1;
    public int L2;
    public final ex3 M;
    public boolean M0;
    public int M1;
    public int M2;
    public final zz3 N;
    public boolean N0;
    public nlb N1;
    public boolean N2;
    public final ey9 O;
    public boolean O0;
    public boolean O1;
    public f8a O2;
    public final lp4 P;
    public final d14 P0;
    public int P1;
    public f8a P2;
    public final ey9 Q;
    public AnimatorSet Q0;
    public final om9 Q1;
    public boolean Q2;
    public final lp4 R;
    public final ac R0;
    public boolean R1;
    public AnimatorSet R2;
    public final View S;
    public r04 S0;
    public int S1;
    public wz3 S2;
    public final w04 T;
    public boolean T0;
    public boolean T1;
    public final rz3 T2;
    public final d04 U;
    public final int[] U0;
    public boolean U1;
    public boolean U2;
    public final u04 V;
    public final ObjectAnimator[] V0;
    public o14 V1;
    public boolean V2;
    public final h14 W;
    public boolean W0;
    public float W1;
    public j04 X0;
    public float X1;
    public boolean Y0;
    public float Y1;
    public boolean Z0;
    public float Z1;
    public final wn0 a;
    public b24 a0;
    public String[] a1;
    public float a2;
    public final wn0 b;
    public final np4 b0;
    public final Drawable[] b1;
    public boolean b2;
    public int c;
    public final yz3 c0;
    public final Drawable[] c1;
    public final e c2;
    public final ArrayList d;
    public AnimatorSet d0;
    public final Drawable[] d1;
    public final ave d2;
    public final ArrayList e;
    public final ox6 e0;
    public final String[] e1;
    public final tue e2;
    public boolean f;
    public final ox6 f0;
    public final int f1;
    public final tue f2;
    public boolean g0;
    public final int g1;
    public final boolean g2;
    public final g04 h;
    public final boolean h0;
    public final ArrayList h1;
    public PorterDuffColorFilter h2;
    public boolean i0;
    public int i1;
    public final zq3 i2;
    public boolean j0;
    public int j1;
    public final yhg j2;
    public final zz3 k0;
    public boolean k1;
    public boolean k2;
    public final a04 l0;
    public npd l1;
    public final boolean l2;
    public final ax3 m0;
    public ArrayList m1;
    public final kr3 m2;
    public final FrameLayout n;
    public final m14 n0;
    public ArrayList n1;
    public final wc0 n2;
    public final cu3 o0;
    public ArrayList o1;
    public final k25 o2;
    public final HashMap p0;
    public ArrayList p1;
    public final n15 p2;
    public final uz3 q0;
    public final ArrayList q1;
    public boolean q2;
    public final FrameLayout r;
    public final m14 r0;
    public final ArrayList r1;
    public boolean r2;
    public final FrameLayout s;
    public final yz3 s0;
    public final ArrayList s1;
    public int s2;
    public final s04 t0;
    public final ArrayList t1;
    public float t2;
    public boolean u0;
    public final ArrayList u1;
    public View u2;
    public int v0;
    public final HashMap v1;
    public int v2;
    public final View w;
    public int w0;
    public final Paint w1;
    public int w2;
    public final ly7 x;
    public int x0;
    public i14 x1;
    public long x2;
    public final e7 y;
    public boolean y0;
    public long y1;
    public boolean y2;
    public boolean z0;
    public boolean z1;
    public boolean z2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v104, types: [o79, uz3] */
    /* JADX WARN: Type inference failed for: r8v23, types: [o79, uz3] */
    public d24(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, nlb nlbVar, ViewGroup viewGroup, boolean z5, final ave aveVar, boolean z6, boolean z7) {
        super(context);
        int x;
        int x2;
        int x3;
        int x4;
        int x5;
        int x6;
        int x7;
        int x8;
        int x9;
        int x10;
        int x11;
        int x12;
        int x13;
        int x14;
        int x15;
        int x16;
        int x17;
        int x18;
        zz3 zz3Var;
        n15 n15Var;
        boolean z8;
        boolean z9;
        Field field;
        u04 u04Var;
        boolean z10;
        boolean z11;
        bn0 bn0Var;
        int i;
        q33 q33Var = q33.h;
        this.a = new wn0(0, this, q33Var, 320L, false);
        this.b = new wn0(1, this, q33Var, 320L, false);
        this.c = 2;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.e = new ArrayList();
        this.g0 = true;
        this.o0 = new cu3(this);
        this.p0 = new HashMap();
        this.u0 = true;
        this.v0 = -2;
        this.w0 = -2;
        this.x0 = -2;
        this.y0 = true;
        this.A0 = true;
        this.M0 = true;
        this.U0 = new int[3];
        this.V0 = new ObjectAnimator[3];
        int i2 = yhf.w0;
        this.g1 = i2;
        this.h1 = new ArrayList();
        this.m1 = new ArrayList();
        this.n1 = new ArrayList();
        this.o1 = new ArrayList();
        this.p1 = new ArrayList();
        this.q1 = new ArrayList();
        this.r1 = new ArrayList();
        this.s1 = new ArrayList();
        this.t1 = new ArrayList();
        this.u1 = new ArrayList();
        this.v1 = new HashMap();
        this.B1 = new vzc[10];
        this.C1 = new LongSparseArray();
        this.D1 = new LongSparseArray();
        this.H1 = new int[2];
        this.J1 = -2;
        this.K1 = -2;
        this.L1 = -2;
        this.M1 = -2;
        this.P1 = -1;
        this.i2 = new zq3(this, (byte) 5);
        this.j2 = new yhg(this, (byte) 29);
        this.k2 = true;
        n15 n15Var2 = new n15();
        this.p2 = n15Var2;
        this.t2 = -1.0f;
        this.v2 = -1;
        this.w2 = -1;
        this.x2 = -1L;
        this.y2 = false;
        this.z2 = true;
        this.A2 = new Rect();
        this.B2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        byte b = 0;
        this.G2 = new wn0(0, new qz3(this, b), q33Var, 380L, true);
        this.T2 = new rz3(this, b);
        this.U2 = false;
        this.y0 = z5;
        this.c2 = eVar;
        this.g2 = z;
        this.d2 = aveVar;
        this.l2 = z7;
        k25 k25Var = new k25();
        this.o2 = k25Var;
        k25Var.a(x(eve.X5));
        if (z6) {
            s(true);
        }
        im2.p(x(eve.Fl), 30);
        int M = pm.M(50.0f);
        this.f1 = M;
        this.h0 = z4;
        if (z7) {
            x = t(0.4f);
            x2 = t(0.8f);
        } else {
            x = x(eve.Df);
            x2 = x(eve.Af);
        }
        tue T = eve.T(context, R.drawable.smiles_tab_smiles, x, x2);
        if (z7) {
            x3 = t(0.4f);
            x4 = t(0.8f);
        } else {
            x3 = x(eve.Df);
            x4 = x(eve.Af);
        }
        tue T2 = eve.T(context, R.drawable.smiles_tab_gif, x3, x4);
        if (z7) {
            x5 = t(0.4f);
            x6 = t(0.8f);
        } else {
            x5 = x(eve.Df);
            x6 = x(eve.Af);
        }
        this.b1 = new Drawable[]{T, T2, eve.T(context, R.drawable.smiles_tab_stickers, x5, x6)};
        if (z7) {
            x7 = t(0.4f);
            x8 = t(0.8f);
        } else {
            x7 = x(eve.yf);
            x8 = x(eve.Af);
        }
        tue T3 = eve.T(context, R.drawable.msg_emoji_recent, x7, x8);
        if (z7) {
            x9 = t(0.4f);
            x10 = t(0.8f);
        } else {
            x9 = x(eve.yf);
            x10 = x(eve.Af);
        }
        tue T4 = eve.T(context, R.drawable.emoji_tabs_faves, x9, x10);
        if (z7) {
            x11 = t(0.4f);
            x12 = t(0.8f);
        } else {
            x11 = x(eve.yf);
            x12 = x(eve.Af);
        }
        tue T5 = eve.T(context, R.drawable.emoji_tabs_new3, x11, x12);
        if (z7) {
            x13 = t(0.4f);
            x14 = t(0.8f);
        } else {
            x13 = x(eve.yf);
            x14 = x(eve.Af);
        }
        tue T6 = eve.T(context, R.drawable.emoji_tabs_new1, x13, x14);
        this.e2 = T6;
        int i3 = eve.Cf;
        tue T7 = eve.T(context, R.drawable.emoji_tabs_new2, x(i3), x(i3));
        this.f2 = T7;
        this.c1 = new Drawable[]{T3, T4, T5, new LayerDrawable(new Drawable[]{T6, T7})};
        if (z7) {
            x15 = t(0.4f);
            x16 = t(0.8f);
        } else {
            x15 = x(eve.yf);
            x16 = x(eve.Af);
        }
        tue T8 = eve.T(context, R.drawable.msg_emoji_recent, x15, x16);
        if (z7) {
            x17 = t(0.4f);
            x18 = t(0.8f);
        } else {
            x17 = x(eve.yf);
            x18 = x(eve.Af);
        }
        this.d1 = new Drawable[]{T8, eve.T(context, R.drawable.stickers_gifs_trending, x17, x18)};
        this.e1 = new String[]{md6.M0(2131751118, null), md6.M0(2131751117, null), md6.M0(2131751116, null), md6.M0(2131751115, null), md6.M0(2131751114, null), md6.M0(2131751113, null), md6.M0(2131751112, null), md6.M0(2131751111, null)};
        this.N1 = nlbVar;
        Paint paint = new Paint(1);
        this.w1 = paint;
        paint.setColor(x(eve.Mf));
        float M2 = pm.M(6.0f);
        jk jkVar = xqf.a;
        this.Q1 = new om9(M2);
        zz3 zz3Var2 = new zz3(this, context, (byte) 1);
        this.N = zz3Var2;
        a24 a24Var = new a24();
        a24Var.a = (byte) 0;
        a24Var.b = zz3Var2;
        arrayList.add(a24Var);
        if (z) {
            ut6.e0(i2).E(5);
            ut6.e0(i2).z();
            this.h2 = new PorterDuffColorFilter(x(eve.xi), PorterDuff.Mode.SRC_IN);
        }
        w04 w04Var = new w04(this, context);
        this.T = w04Var;
        n15Var2.b(w04Var);
        wb3 wb3Var = new wb3();
        wb3Var.c = (short) 220;
        wb3Var.e = (short) 220;
        wb3Var.f = (short) 160;
        wb3Var.g = (short) 160;
        wb3Var.i = q33.g;
        w04Var.setItemAnimator(wb3Var);
        final byte b2 = 0;
        w04Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: sz3
            public final /* synthetic */ d24 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b3 = b2;
                d24 d24Var = this.b;
                switch (b3) {
                    case 0:
                        aw2 e = aw2.e();
                        w04 w04Var2 = d24Var.T;
                        d24Var.getMeasuredHeight();
                        return e.i(motionEvent, w04Var2, null, d24Var.j2, aveVar);
                    case 1:
                        return aw2.e().i(motionEvent, d24Var.l0, d24Var.q0, d24Var.j2, aveVar);
                    default:
                        aw2 e2 = aw2.e();
                        a04 a04Var = d24Var.H0;
                        d24Var.getMeasuredHeight();
                        return e2.i(motionEvent, a04Var, d24Var.E0, d24Var.j2, aveVar);
                }
            }
        });
        w04Var.setOnItemLongClickListener(new qz3(this, (byte) 1));
        w04Var.setInstantClick(true);
        d04 d04Var = new d04(this, (byte) 1);
        this.U = d04Var;
        w04Var.setLayoutManager(d04Var);
        w04Var.setTopGlowOffset(pm.M(38.0f));
        w04Var.setBottomGlowOffset(pm.M(36.0f));
        w04Var.setPadding(pm.M(5.0f), pm.M(36.0f), pm.M(5.0f), pm.M(44.0f));
        int i4 = eve.tf;
        fwe.l(w04Var, 21, i4, aveVar);
        w04Var.setItemSelectorColorProvider(new cp3((byte) 12));
        w04Var.setClipToPadding(false);
        byte b3 = 1;
        d04Var.O = new e04(this, b3);
        u04 u04Var2 = new u04(this);
        this.V = u04Var2;
        w04Var.setAdapter(u04Var2);
        w04Var.i(new b04(this, b3));
        this.W = new h14(this, context);
        zz3Var2.addView(w04Var, f2i.c(-1.0f, -1));
        ox6 ox6Var = new ox6(w04Var, d04Var);
        this.f0 = ox6Var;
        byte b4 = 1;
        ox6Var.d = new uw3(this, (byte) 1);
        w04Var.setOnScrollListener(new p04(this));
        ex3 ex3Var = new ex3(this, context, aveVar, z, eVar != null ? new rz3(this, b4) : null, z7);
        this.M = ex3Var;
        if (z4) {
            yz3 yz3Var = new yz3(this, context, (byte) 0);
            this.c0 = yz3Var;
            zz3Var = zz3Var2;
            zz3Var.addView(yz3Var, new FrameLayout.LayoutParams(-1, pm.i1() + M));
            yz3Var.d.setOnFocusChangeListener(new du3(this, (byte) 2));
            np4 np4Var = new np4(context, aveVar);
            this.b0 = np4Var;
            np4Var.setVisibility(8);
            final byte b5 = 0;
            np4Var.setOnBackClickListener(new View.OnClickListener(this) { // from class: tz3
                public final /* synthetic */ d24 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b6 = b5;
                    d24 d24Var = this.b;
                    switch (b6) {
                        case 0:
                            h14 h14Var = d24Var.W;
                            e14 e14Var = h14Var.c;
                            int childCount = e14Var.getChildCount();
                            for (int i5 = 0; i5 < childCount; i5++) {
                                ((mp4) e14Var.getChildAt(i5)).a(false, true);
                            }
                            h14Var.d = 0L;
                            h14Var.J.b.a(false, true);
                            h14Var.f();
                            break;
                        case 1:
                            z14 z14Var = d24Var.D0;
                            e14 e14Var2 = z14Var.c;
                            int childCount2 = e14Var2.getChildCount();
                            for (int i6 = 0; i6 < childCount2; i6++) {
                                ((mp4) e14Var2.getChildAt(i6)).a(false, true);
                            }
                            z14Var.d = 0L;
                            z14Var.U.a.a(false, true);
                            z14Var.f();
                            break;
                        case 2:
                            i14 i14Var = d24Var.x1;
                            if (i14Var != null) {
                                i14Var.o2();
                                break;
                            }
                            break;
                        default:
                            int currentItem = d24Var.h.getCurrentItem();
                            yz3 yz3Var2 = currentItem == 0 ? d24Var.c0 : currentItem == 1 ? d24Var.s0 : d24Var.K0;
                            if (yz3Var2 != null) {
                                r14 r14Var = yz3Var2.d;
                                r14Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                r14Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                r14Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                break;
                            }
                            break;
                    }
                }
            });
            zz3Var.addView(np4Var, new FrameLayout.LayoutParams(-1, M));
        } else {
            zz3Var = zz3Var2;
        }
        if (Color.alpha(x(i4)) >= 255) {
            fwe.h(i4, aveVar, ex3Var);
        }
        u04Var2.G(true);
        ex3Var.p(getEmojipacks());
        zz3Var.addView(ex3Var, f2i.c(36.0f, -1));
        View view = new View(context);
        this.S = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i5 = eve.wf;
        fwe.h(i5, aveVar, view);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.i1(), 51);
        layoutParams.topMargin = pm.M(36.0f);
        zz3Var.addView(view, layoutParams);
        lp4 lp4Var = new lp4(context, aveVar);
        this.P = lp4Var;
        ey9 ey9Var = new ey9(context, aveVar, (byte) 17);
        this.O = ey9Var;
        ey9Var.setVisibility(8);
        ey9Var.addView(lp4Var, f2i.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        zz3Var.addView(ey9Var, f2i.e(-1, -2, 80));
        if (z2) {
            pu9 pu9Var = pu9.b;
            if (z3) {
                byte b6 = 0;
                zz3 zz3Var3 = new zz3(this, context, b6);
                this.k0 = zz3Var3;
                a24 a24Var2 = new a24();
                a24Var2.a = (byte) 1;
                a24Var2.b = zz3Var3;
                arrayList.add(a24Var2);
                a04 a04Var = new a04(this, context, b6);
                this.l0 = a04Var;
                n15Var2.b(a04Var);
                a04Var.setClipToPadding(false);
                ax3 ax3Var = new ax3(this);
                this.m0 = ax3Var;
                a04Var.setLayoutManager(ax3Var);
                a04Var.i(new b04(this, b6));
                a04Var.setPadding(0, M, 0, pm.M(44.0f) + this.s2);
                ((lka) a04Var.getItemAnimator()).m = false;
                m14 m14Var = new m14(this, context, true, ConnectionsManager.DEFAULT_DATACENTER_ID);
                this.r0 = m14Var;
                a04Var.setAdapter(m14Var);
                this.n0 = new m14(this, context, false, 0);
                a04Var.setOnScrollListener(new c24(this, 2));
                final byte b7 = 1;
                a04Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: sz3
                    public final /* synthetic */ d24 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b32 = b7;
                        d24 d24Var = this.b;
                        switch (b32) {
                            case 0:
                                aw2 e = aw2.e();
                                w04 w04Var2 = d24Var.T;
                                d24Var.getMeasuredHeight();
                                return e.i(motionEvent, w04Var2, null, d24Var.j2, aveVar);
                            case 1:
                                return aw2.e().i(motionEvent, d24Var.l0, d24Var.q0, d24Var.j2, aveVar);
                            default:
                                aw2 e2 = aw2.e();
                                a04 a04Var2 = d24Var.H0;
                                d24Var.getMeasuredHeight();
                                return e2.i(motionEvent, a04Var2, d24Var.E0, d24Var.j2, aveVar);
                        }
                    }
                });
                final byte b8 = 0;
                ?? r8 = new o79(this) { // from class: uz3
                    public final /* synthetic */ d24 b;

                    {
                        this.b = this;
                    }

                    @Override // o79
                    public final void f(int i6, View view2) {
                        byte b9 = b8;
                        d24 d24Var = this.b;
                        switch (b9) {
                            case 0:
                                a04 a04Var2 = d24Var.l0;
                                m14 m14Var2 = d24Var.n0;
                                m14 m14Var3 = d24Var.r0;
                                if (d24Var.x1 != null) {
                                    m14Var3.getClass();
                                    ArrayList arrayList2 = m14Var3.y;
                                    if (a04Var2.getAdapter() != m14Var3) {
                                        if (a04Var2.getAdapter() == m14Var2 && i6 >= 0 && i6 < m14Var2.y.size()) {
                                            d24Var.x1.k2(view2, m14Var2.y.get(i6), m14Var2.x, m14Var2.n, true, 0, 0);
                                            d24Var.W();
                                            break;
                                        }
                                    } else if (i6 >= 0) {
                                        int i7 = m14Var3.L;
                                        if (i6 >= i7) {
                                            int i8 = i7 > 0 ? (i6 - i7) - 1 : i6;
                                            if (i8 >= 0 && i8 < arrayList2.size()) {
                                                d24Var.x1.k2(view2, arrayList2.get(i8), null, m14Var3.n, true, 0, 0);
                                                break;
                                            }
                                        } else {
                                            d24Var.x1.k2(view2, d24Var.m1.get(i6), null, "gif", true, 0, 0);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                d89 adapter = d24Var.H0.getAdapter();
                                z14 z14Var = d24Var.D0;
                                String str = adapter == z14Var ? z14Var.R : null;
                                if (view2 instanceof p0b) {
                                    p0b p0bVar = (p0b) view2;
                                    if (p0bVar.getSticker() != null && n57.k4(p0bVar.getSticker()) && !yhf.h(l5.a(d24Var.g1).a).p()) {
                                        aw2.e().n(p0bVar);
                                        break;
                                    } else {
                                        aw2.e().k();
                                        if (!p0bVar.r) {
                                            p0bVar.r = true;
                                            p0bVar.n = 0.5f;
                                            p0bVar.y = 0L;
                                            o0b o0bVar = p0bVar.a;
                                            o0bVar.setAlpha(0.5f * p0bVar.L);
                                            o0bVar.invalidate();
                                            p0bVar.s = System.currentTimeMillis();
                                            p0bVar.invalidate();
                                            d24Var.x1.O(p0bVar, p0bVar.getSticker(), str, p0bVar.getParentObject(), p0bVar.getSendAnimationData(), true, 0);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                };
                this.q0 = r8;
                a04Var.setOnItemClickListener((o79) r8);
                zz3Var3.addView(a04Var, f2i.c(-1.0f, -1));
                yz3 yz3Var2 = new yz3(this, context, (byte) 1);
                this.s0 = yz3Var2;
                zz3Var3.addView(yz3Var2, new FrameLayout.LayoutParams(-1, pm.i1() + M));
                s04 s04Var = new s04(this, context, aveVar);
                this.t0 = s04Var;
                s04Var.setType(pu9Var);
                s04Var.setUnderlineHeight(pm.i1());
                i = i3;
                s04Var.setIndicatorColor(x(i));
                s04Var.setUnderlineColor(x(i5));
                fwe.h(i4, aveVar, s04Var);
                V();
                s04Var.setDelegate(new qz3(this, (byte) 2));
                m14Var.F("", "", true, true, true);
            } else {
                i = i3;
            }
            m7 m7Var = new m7(this, context, z5);
            this.B0 = m7Var;
            ut6.e0(i2).E(0);
            ut6.e0(i2).A();
            a04 a04Var2 = new a04(this, context, (byte) 1);
            this.H0 = a04Var2;
            n15Var2.b(a04Var2);
            d04 d04Var2 = new d04(this, (byte) 0);
            this.I0 = d04Var2;
            a04Var2.setLayoutManager(d04Var2);
            d04Var2.O = new e04(this, (byte) 0);
            n15Var = n15Var2;
            a04Var2.setPadding(0, pm.M(36.0f), 0, pm.M(44.0f));
            a04Var2.setClipToPadding(false);
            a24 a24Var3 = new a24();
            final byte b9 = 2;
            a24Var3.a = (byte) 2;
            a24Var3.b = m7Var;
            arrayList.add(a24Var3);
            this.D0 = new z14(this, context);
            w14 w14Var = new w14(this, context);
            this.C0 = w14Var;
            a04Var2.setAdapter(w14Var);
            a04Var2.setOnTouchListener(new View.OnTouchListener(this) { // from class: sz3
                public final /* synthetic */ d24 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b32 = b9;
                    d24 d24Var = this.b;
                    switch (b32) {
                        case 0:
                            aw2 e = aw2.e();
                            w04 w04Var2 = d24Var.T;
                            d24Var.getMeasuredHeight();
                            return e.i(motionEvent, w04Var2, null, d24Var.j2, aveVar);
                        case 1:
                            return aw2.e().i(motionEvent, d24Var.l0, d24Var.q0, d24Var.j2, aveVar);
                        default:
                            aw2 e2 = aw2.e();
                            a04 a04Var22 = d24Var.H0;
                            d24Var.getMeasuredHeight();
                            return e2.i(motionEvent, a04Var22, d24Var.E0, d24Var.j2, aveVar);
                    }
                }
            });
            final byte b10 = 1;
            ?? r4 = new o79(this) { // from class: uz3
                public final /* synthetic */ d24 b;

                {
                    this.b = this;
                }

                @Override // o79
                public final void f(int i6, View view2) {
                    byte b92 = b10;
                    d24 d24Var = this.b;
                    switch (b92) {
                        case 0:
                            a04 a04Var22 = d24Var.l0;
                            m14 m14Var2 = d24Var.n0;
                            m14 m14Var3 = d24Var.r0;
                            if (d24Var.x1 != null) {
                                m14Var3.getClass();
                                ArrayList arrayList2 = m14Var3.y;
                                if (a04Var22.getAdapter() != m14Var3) {
                                    if (a04Var22.getAdapter() == m14Var2 && i6 >= 0 && i6 < m14Var2.y.size()) {
                                        d24Var.x1.k2(view2, m14Var2.y.get(i6), m14Var2.x, m14Var2.n, true, 0, 0);
                                        d24Var.W();
                                        break;
                                    }
                                } else if (i6 >= 0) {
                                    int i7 = m14Var3.L;
                                    if (i6 >= i7) {
                                        int i8 = i7 > 0 ? (i6 - i7) - 1 : i6;
                                        if (i8 >= 0 && i8 < arrayList2.size()) {
                                            d24Var.x1.k2(view2, arrayList2.get(i8), null, m14Var3.n, true, 0, 0);
                                            break;
                                        }
                                    } else {
                                        d24Var.x1.k2(view2, d24Var.m1.get(i6), null, "gif", true, 0, 0);
                                        break;
                                    }
                                }
                            }
                            break;
                        default:
                            d89 adapter = d24Var.H0.getAdapter();
                            z14 z14Var = d24Var.D0;
                            String str = adapter == z14Var ? z14Var.R : null;
                            if (view2 instanceof p0b) {
                                p0b p0bVar = (p0b) view2;
                                if (p0bVar.getSticker() != null && n57.k4(p0bVar.getSticker()) && !yhf.h(l5.a(d24Var.g1).a).p()) {
                                    aw2.e().n(p0bVar);
                                    break;
                                } else {
                                    aw2.e().k();
                                    if (!p0bVar.r) {
                                        p0bVar.r = true;
                                        p0bVar.n = 0.5f;
                                        p0bVar.y = 0L;
                                        o0b o0bVar = p0bVar.a;
                                        o0bVar.setAlpha(0.5f * p0bVar.L);
                                        o0bVar.invalidate();
                                        p0bVar.s = System.currentTimeMillis();
                                        p0bVar.invalidate();
                                        d24Var.x1.O(p0bVar, p0bVar.getSticker(), str, p0bVar.getParentObject(), p0bVar.getSendAnimationData(), true, 0);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            };
            this.E0 = r4;
            a04Var2.setOnItemClickListener((o79) r4);
            fwe.l(a04Var2, 21, i4, aveVar);
            m7Var.addView(a04Var2);
            this.e0 = new ox6(a04Var2, d04Var2);
            yz3 yz3Var3 = new yz3(this, context, (byte) 2);
            this.K0 = yz3Var3;
            m7Var.addView(yz3Var3, new FrameLayout.LayoutParams(-1, pm.i1() + M));
            np4 np4Var2 = new np4(context, aveVar);
            this.L0 = np4Var2;
            np4Var2.setVisibility(8);
            final byte b11 = 1;
            np4Var2.setOnBackClickListener(new View.OnClickListener(this) { // from class: tz3
                public final /* synthetic */ d24 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b62 = b11;
                    d24 d24Var = this.b;
                    switch (b62) {
                        case 0:
                            h14 h14Var = d24Var.W;
                            e14 e14Var = h14Var.c;
                            int childCount = e14Var.getChildCount();
                            for (int i52 = 0; i52 < childCount; i52++) {
                                ((mp4) e14Var.getChildAt(i52)).a(false, true);
                            }
                            h14Var.d = 0L;
                            h14Var.J.b.a(false, true);
                            h14Var.f();
                            break;
                        case 1:
                            z14 z14Var = d24Var.D0;
                            e14 e14Var2 = z14Var.c;
                            int childCount2 = e14Var2.getChildCount();
                            for (int i6 = 0; i6 < childCount2; i6++) {
                                ((mp4) e14Var2.getChildAt(i6)).a(false, true);
                            }
                            z14Var.d = 0L;
                            z14Var.U.a.a(false, true);
                            z14Var.f();
                            break;
                        case 2:
                            i14 i14Var = d24Var.x1;
                            if (i14Var != null) {
                                i14Var.o2();
                                break;
                            }
                            break;
                        default:
                            int currentItem = d24Var.h.getCurrentItem();
                            yz3 yz3Var22 = currentItem == 0 ? d24Var.c0 : currentItem == 1 ? d24Var.s0 : d24Var.K0;
                            if (yz3Var22 != null) {
                                r14 r14Var = yz3Var22.d;
                                r14Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                r14Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                r14Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                break;
                            }
                            break;
                    }
                }
            });
            m7Var.addView(np4Var2, new FrameLayout.LayoutParams(-1, M));
            z8 = z5;
            z9 = true;
            f04 f04Var = new f04(this, context, aveVar, eVar, z8);
            this.F0 = f04Var;
            f04Var.setDragEnabled(true);
            f04Var.setWillNotDraw(false);
            f04Var.setType(pu9Var);
            f04Var.setUnderlineHeight(a04Var2.canScrollVertically(-1) ? pm.i1() : 0);
            f04Var.setIndicatorColor(x(i));
            f04Var.setUnderlineColor(x(i5));
            if (viewGroup == null || !z8) {
                m7Var.addView(f04Var, f2i.e(-1, 36, 51));
            } else {
                ey9 ey9Var2 = new ey9(this, context);
                this.G0 = ey9Var2;
                ey9Var2.addView(f04Var, f2i.e(-1, 36, 51));
                viewGroup.addView(ey9Var2, f2i.c(-2.0f, -1));
            }
            X(true);
            f04Var.setDelegate(new qz3(this, (byte) 3));
            a04Var2.setOnScrollListener(new c24(this, 0));
            lp4 lp4Var2 = new lp4(context, aveVar);
            this.R = lp4Var2;
            ey9 ey9Var3 = new ey9(context, aveVar, (byte) 17);
            this.Q = ey9Var3;
            ey9Var3.setVisibility(8);
            ey9Var3.addView(lp4Var2, f2i.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            m7Var.addView(ey9Var3, f2i.e(-1, -2, 80));
        } else {
            n15Var = n15Var2;
            z8 = z5;
            z9 = true;
        }
        this.e.clear();
        this.e.addAll(this.d);
        g04 g04Var = new g04(this, context);
        this.h = g04Var;
        n15 n15Var3 = n15Var;
        g04Var.b(new g15(n15Var3, g04Var));
        g04Var.setOverScrollMode(2);
        d14 d14Var = new d14(this);
        this.P0 = d14Var;
        g04Var.setAdapter(d14Var);
        e7 e7Var = new e7((byte) 2, context, this);
        this.y = e7Var;
        e7Var.setHapticFeedbackEnabled(z9);
        e7Var.setImageResource(R.drawable.smiles_tab_clear);
        int t = z7 ? t(0.6f) : x(eve.Df);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        e7Var.setColorFilter(new PorterDuffColorFilter(t, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        e7Var.setScaleType(scaleType);
        e7Var.setContentDescription(md6.M0(2131754916, null));
        e7Var.setFocusable(z9);
        e7Var.setOnClickListener(new h04((byte) 0));
        bai.a(e7Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, f2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (pm.i1() / pm.p) + 40.0f));
        } else {
            addView(frameLayout, f2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        addView(frameLayout2, f2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n = frameLayout3;
        View view2 = new View(context);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, pm.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, f2i.e(-1, 48, 80));
            frameLayout3.addView(e7Var, f2i.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context);
                this.H = imageView;
                imageView.setImageResource(R.drawable.smiles_tab_settings);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(eve.Df), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(md6.M0(2131745018, null));
                bai.a(imageView);
                frameLayout3.addView(imageView, f2i.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                final byte b12 = 2;
                imageView.setOnClickListener(new View.OnClickListener(this) { // from class: tz3
                    public final /* synthetic */ d24 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b62 = b12;
                        d24 d24Var = this.b;
                        switch (b62) {
                            case 0:
                                h14 h14Var = d24Var.W;
                                e14 e14Var = h14Var.c;
                                int childCount = e14Var.getChildCount();
                                for (int i52 = 0; i52 < childCount; i52++) {
                                    ((mp4) e14Var.getChildAt(i52)).a(false, true);
                                }
                                h14Var.d = 0L;
                                h14Var.J.b.a(false, true);
                                h14Var.f();
                                break;
                            case 1:
                                z14 z14Var = d24Var.D0;
                                e14 e14Var2 = z14Var.c;
                                int childCount2 = e14Var2.getChildCount();
                                for (int i6 = 0; i6 < childCount2; i6++) {
                                    ((mp4) e14Var2.getChildAt(i6)).a(false, true);
                                }
                                z14Var.d = 0L;
                                z14Var.U.a.a(false, true);
                                z14Var.f();
                                break;
                            case 2:
                                i14 i14Var = d24Var.x1;
                                if (i14Var != null) {
                                    i14Var.o2();
                                    break;
                                }
                                break;
                            default:
                                int currentItem = d24Var.h.getCurrentItem();
                                yz3 yz3Var22 = currentItem == 0 ? d24Var.c0 : currentItem == 1 ? d24Var.s0 : d24Var.K0;
                                if (yz3Var22 != null) {
                                    r14 r14Var = yz3Var22.d;
                                    r14Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    r14Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    r14Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
            ly7 ly7Var = new ly7(context, aveVar);
            this.x = ly7Var;
            ly7Var.setViewPager(g04Var);
            ly7Var.setShouldExpand(false);
            ly7Var.setIndicatorHeight(pm.M(3.0f));
            ly7Var.setIndicatorColor(im2.p(x(eve.Af), 20));
            ly7Var.setUnderlineHeight(0);
            ly7Var.setTabPaddingLeftRight(pm.M(11.0f));
            ly7Var.setPadding(pm.M(4.0f), pm.M(11.0f), pm.M(4.0f), pm.M(11.0f));
            frameLayout3.addView(ly7Var, f2i.e(-2, 48, 81));
            ly7Var.setOnPageChangeListener(new i04(this, z8));
            ImageView imageView2 = new ImageView(context);
            this.I = imageView2;
            imageView2.setImageResource(R.drawable.smiles_tab_search);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(eve.Df), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(md6.M0(2131745365, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, f2i.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            final byte b13 = 3;
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: tz3
                public final /* synthetic */ d24 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view22) {
                    byte b62 = b13;
                    d24 d24Var = this.b;
                    switch (b62) {
                        case 0:
                            h14 h14Var = d24Var.W;
                            e14 e14Var = h14Var.c;
                            int childCount = e14Var.getChildCount();
                            for (int i52 = 0; i52 < childCount; i52++) {
                                ((mp4) e14Var.getChildAt(i52)).a(false, true);
                            }
                            h14Var.d = 0L;
                            h14Var.J.b.a(false, true);
                            h14Var.f();
                            break;
                        case 1:
                            z14 z14Var = d24Var.D0;
                            e14 e14Var2 = z14Var.c;
                            int childCount2 = e14Var2.getChildCount();
                            for (int i6 = 0; i6 < childCount2; i6++) {
                                ((mp4) e14Var2.getChildAt(i6)).a(false, true);
                            }
                            z14Var.d = 0L;
                            z14Var.U.a.a(false, true);
                            z14Var.f();
                            break;
                        case 2:
                            i14 i14Var = d24Var.x1;
                            if (i14Var != null) {
                                i14Var.o2();
                                break;
                            }
                            break;
                        default:
                            int currentItem = d24Var.h.getCurrentItem();
                            yz3 yz3Var22 = currentItem == 0 ? d24Var.c0 : currentItem == 1 ? d24Var.s0 : d24Var.K0;
                            if (yz3Var22 != null) {
                                r14 r14Var = yz3Var22.d;
                                r14Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                r14Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                r14Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            addView(frameLayout3, f2i.d(56, 48.0f, (md6.a0 ? 3 : 5) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            km9 g0 = eve.g0(pm.M(56.0f), x(i4), x(i4));
            bai.a(e7Var);
            e7Var.setPadding(0, 0, pm.M(2.0f), 0);
            e7Var.setBackground(g0);
            e7Var.setContentDescription(md6.M0(2131754916, null));
            e7Var.setFocusable(true);
            frameLayout3.addView(e7Var, f2i.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(g04Var, 0, f2i.e(-1, -1, 51));
        ac acVar = new ac(context, (byte) 22);
        this.R0 = acVar;
        int M3 = pm.M(6.0f);
        int i6 = eve.bg;
        ShapeDrawable Z = eve.Z(M3, x(i6));
        bwe M4 = fwe.M(i6);
        acVar.setBackground(Z);
        fwe.j(acVar, Z, M4, null, aveVar);
        fwe.X(acVar, eve.ag, aveVar);
        acVar.setPadding(pm.M(12.0f), pm.M(7.0f), pm.M(12.0f), pm.M(7.0f));
        char c = 16;
        acVar.setGravity(16);
        acVar.setTextSize(1, 14.0f);
        int i7 = 4;
        acVar.setVisibility(4);
        addView(acVar, f2i.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.G1 = pm.M(pm.S1() ? 40.0f : 32.0f);
        Field field2 = ux3.f;
        ux3 ux3Var = new ux3(new tx3(context, aveVar));
        Field field3 = ux3.f;
        if (field3 == null) {
            try {
                field = PopupWindow.class.getDeclaredField("mOnScrollChangedListener");
                try {
                    field.setAccessible(true);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                field = null;
            }
            field3 = field;
            ux3.f = field3;
        }
        if (field3 != null) {
            try {
                ux3Var.a = (ViewTreeObserver.OnScrollChangedListener) field3.get(ux3Var);
                ux3.f.set(ux3Var, ux3.g);
            } catch (Exception unused3) {
                ux3Var.a = null;
            }
        }
        this.F1 = ux3Var;
        ux3Var.c.setOnSelectionUpdateListener(new i82(this, (byte) 24));
        this.E1 = rd7.f1().getInt("selected_page", 0);
        HashMap hashMap = lw3.h;
        if (!lw3.k) {
            lw3.k = true;
            SharedPreferences f1 = rd7.f1();
            try {
                hashMap.clear();
                if (f1.contains("emojis")) {
                    String string = f1.getString("emojis", "");
                    if (string != null && string.length() > 0) {
                        String[] split = string.split(",");
                        int length = split.length;
                        int i8 = 0;
                        while (i8 < length) {
                            String[] split2 = split[i8].split("=");
                            long longValue = Utilities.B(split2[0]).longValue();
                            char c2 = c;
                            StringBuilder sb = new StringBuilder();
                            String[] strArr = split;
                            int i9 = length;
                            long j = longValue;
                            int i10 = 0;
                            while (i10 < i7) {
                                sb.insert(0, (char) j);
                                j >>= c2;
                                if (j == 0) {
                                    break;
                                }
                                i10++;
                                i7 = 4;
                            }
                            if (sb.length() > 0) {
                                hashMap.put(sb.toString(), Utilities.A(split2[1]));
                            }
                            i8++;
                            c = c2;
                            split = strArr;
                            length = i9;
                            i7 = 4;
                        }
                    }
                    f1.edit().remove("emojis").commit();
                    lw3.s();
                } else {
                    String string2 = f1.getString("emojis2", "");
                    if (string2 != null && string2.length() > 0) {
                        for (String str : string2.split(",")) {
                            String[] split3 = str.split("=");
                            hashMap.put(split3[0], Utilities.A(split3[1]));
                        }
                    }
                }
                if (hashMap.isEmpty() && !f1.getBoolean("filled_default", false)) {
                    int i11 = 0;
                    while (true) {
                        String[] strArr2 = lw3.o;
                        if (i11 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i11], Integer.valueOf(strArr2.length - i11));
                        i11++;
                    }
                    f1.edit().putBoolean("filled_default", true).commit();
                    lw3.s();
                }
                lw3.t();
            } catch (Exception e) {
                xc4.g(e, true);
            }
            try {
                String string3 = f1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        lw3.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z11 = true;
                xc4.g(e2, true);
                u04Var = u04Var2;
                z10 = false;
            }
        }
        u04Var = u04Var2;
        z10 = false;
        z11 = true;
        u04Var.F(z10);
        G(z11, z2, z3, z10);
        if (Build.VERSION.SDK_INT >= 31) {
            kr3 kr3Var = new kr3(z10);
            this.m2 = kr3Var;
            n15Var3.a(kr3Var);
            o25 o25Var = new o25(null);
            o25Var.f = k25Var;
            o25Var.d = kr3Var;
            o25Var.e = -2;
            bn0Var = new bn0(o25Var, o25Var, o25Var);
            bn0Var.k = true;
            int M5 = pm.M(a3i.e(262144) ? 8.0f : 48.0f);
            bn0Var.d = M5;
            bn0Var.e = M5;
            bn0Var.j = n15Var3;
        } else {
            bn0Var = new bn0(k25Var, k25Var, k25Var);
            bn0Var.j = n15Var3;
            this.m2 = null;
        }
        this.n2 = new wc0(this, (byte) 5);
        setBlurredBackgroundDrawableFactory(bn0Var);
        n15Var3.i(this);
        n15Var3.a = new qz3(this, (byte) 4);
    }

    public static String c(String str, String str2) {
        String str3;
        boolean z = true;
        if (ar2.c(str) != null) {
            if (ar2.c(str) == null) {
                return str;
            }
            if (str2 == null) {
                return "🤝";
            }
            if (!str2.contains("\u200d")) {
                return "🤝".concat(str2);
            }
            String[] split = str2.split("\u200d");
            StringBuilder sb = new StringBuilder("🫱");
            sb.append(split.length >= 1 ? split[0] : "");
            sb.append("\u200d🫲");
            sb.append(split.length >= 2 ? split[1] : "");
            return sb.toString();
        }
        if (lw3.b(str)) {
            str = sr2.n(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = sr2.n(2, 0, str);
        } else if (length <= 3 || str.charAt(str.length() - 3) != 8205) {
            str3 = null;
        } else {
            str3 = str.substring(str.length() - 3);
            str = sr2.n(3, 0, str);
        }
        String i = b50.i(str, str2);
        if (str3 != null) {
            i = i.concat(str3);
        }
        return z ? i.concat("\u200d➡") : i;
    }

    public static void f(int i, View view) {
        if (view == null) {
            return;
        }
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
    }

    public final void A(boolean z, boolean z2) {
        s14 s14Var;
        int i = this.E1;
        if (i != 0 && this.A1) {
            this.E1 = 0;
            i = 0;
        }
        if (i == 0 && this.z1) {
            this.E1 = 1;
            i = 1;
        }
        g04 g04Var = this.h;
        if (i == 0 || z || this.e.size() == 1) {
            J(true, false);
            P(false, false);
            if (g04Var.getCurrentItem() != 0) {
                g04Var.x(0, !z);
            }
            if (z2) {
                pm.i3(new rz3(this, (byte) 3), 350L);
            }
        } else {
            int i2 = this.E1;
            if (i2 == 1) {
                J(false, false);
                P(this.y0 || this.z0, false);
                if (g04Var.getCurrentItem() != 2) {
                    g04Var.x(2, false);
                }
                f04 f04Var = this.F0;
                if (f04Var != null) {
                    this.W0 = true;
                    int i3 = this.K1;
                    if (i3 >= 0) {
                        f04Var.m(i3);
                    } else {
                        int i4 = this.J1;
                        if (i4 >= 0) {
                            f04Var.m(i4);
                        } else {
                            f04Var.m(this.I1);
                        }
                    }
                    this.W0 = false;
                    this.I0.g1(0, 0);
                }
            } else if (i2 == 2) {
                J(false, false);
                P(false, false);
                if (g04Var.getCurrentItem() != 1) {
                    g04Var.x(1, false);
                }
                s04 s04Var = this.t0;
                if (s04Var != null) {
                    s04Var.m(0);
                }
                yz3 yz3Var = this.s0;
                if (yz3Var != null && (s14Var = yz3Var.r) != null) {
                    s14Var.R1(null);
                }
            }
        }
        L(true);
    }

    public final void B() {
        w14 w14Var = this.C0;
        if (w14Var != null) {
            w14Var.f();
        }
        z14 z14Var = this.D0;
        if (z14Var != null) {
            z14Var.f();
        }
        if (aw2.e().E) {
            aw2.e().b();
        }
        aw2.e().k();
    }

    public final void C(int i) {
        i14 i14Var = this.x1;
        if ((i14Var == null || !i14Var.J2()) && i != 0) {
            HorizontalScrollView w = w(i);
            this.U0[i] = 0;
            w.setTranslationY(0.0f);
        }
    }

    public final void D(int i, int i2) {
        d04 d04Var = this.U;
        View m = d04Var.m(i);
        int K0 = d04Var.K0();
        if ((m == null && Math.abs(i - K0) > d04Var.J * 9.0f) || !yda.c()) {
            int i3 = d04Var.K0() < i ? 0 : 1;
            ox6 ox6Var = this.f0;
            ox6Var.b = i3;
            ox6Var.g(i, i2, false, false);
            return;
        }
        this.N0 = true;
        vw3 vw3Var = new vw3((byte) 1, this.T.getContext(), this);
        vw3Var.a = i;
        vw3Var.p = i2;
        d04Var.v0(vw3Var);
    }

    public final void E(int i, int i2) {
        d04 d04Var = this.I0;
        View m = d04Var.m(i);
        int K0 = d04Var.K0();
        if (m != null || Math.abs(i - K0) <= 40) {
            this.N0 = true;
            this.H0.E0(i);
        } else {
            int i3 = d04Var.K0() < i ? 0 : 1;
            ox6 ox6Var = this.e0;
            ox6Var.b = i3;
            ox6Var.g(i, i2, false, false);
        }
    }

    public final void F(o14 o14Var, String str) {
        String str2;
        i14 i14Var;
        if (o14Var != null) {
            if (o14Var.getSpan() == null) {
                this.F2 = SystemClock.elapsedRealtime();
                L(true);
                String str3 = str != null ? str : (String) o14Var.getTag();
                new SpannableStringBuilder().append((CharSequence) str3);
                if (str != null) {
                    i14 i14Var2 = this.x1;
                    if (i14Var2 != null) {
                        i14Var2.D0(lw3.c(str));
                        return;
                    }
                    return;
                }
                if (!o14Var.b && (str2 = (String) lw3.j.get(str3)) != null) {
                    str3 = c(str3, str2);
                }
                d(str3);
                i14 i14Var3 = this.x1;
                if (i14Var3 != null) {
                    i14Var3.D0(lw3.c(str3));
                    return;
                }
                return;
            }
            if (this.x1 != null) {
                long j = o14Var.getSpan().documentId;
                dsb dsbVar = o14Var.getSpan().document;
                x04 x04Var = o14Var.e;
                boolean z = x04Var != null && x04Var.i;
                if (dsbVar == null) {
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.u1;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        x04 x04Var2 = (x04) arrayList.get(i);
                        int i2 = 0;
                        while (true) {
                            ArrayList arrayList2 = x04Var2.c;
                            if (arrayList2 != null && i2 < arrayList2.size()) {
                                if (((dsb) x04Var2.c.get(i2)).id == j) {
                                    dsbVar = (dsb) x04Var2.c.get(i2);
                                    break;
                                }
                                i2++;
                            }
                        }
                        i++;
                    }
                }
                int i3 = this.g1;
                if (dsbVar == null) {
                    dsbVar = en.e(i3, j);
                }
                String V = dsbVar != null ? n57.V(dsbVar) : null;
                if (n57.A3(dsbVar) || yhf.h(i3).p() || (((i14Var = this.x1) != null && i14Var.a0()) || this.Y0 || z)) {
                    this.F2 = SystemClock.elapsedRealtime();
                    L(true);
                    d("animated_" + j);
                    this.x1.l1(j, dsbVar, V, o14Var.b);
                    return;
                }
                L(false);
                e eVar = this.c2;
                d41 b0 = eVar != null ? d41.b0(eVar) : new d41(this.r, this.d2);
                if (this.k2 || eVar == null) {
                    b0.r(dsbVar, pm.X2(md6.M0(2131743215, null)), md6.M0(2131746566, null), new rz3(this, (byte) 4)).j();
                } else {
                    b0.K(R.raw.saved_messages, pm.X2(md6.M0(2131743214, null)), md6.M0(2131747349, null), new rz3(this, (byte) 5)).j();
                }
                this.k2 = !this.k2;
            }
        }
    }

    public final void G(boolean z, boolean z2, boolean z3, boolean z4) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.d;
            if (i >= arrayList2.size()) {
                break;
            }
            if (((a24) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((a24) arrayList2.get(i));
            }
            if (((a24) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((a24) arrayList2.get(i));
            }
            if (((a24) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((a24) arrayList2.get(i));
            }
            i++;
        }
        ly7 ly7Var = this.x;
        if (ly7Var != null) {
            pm.Y3(ly7Var, arrayList.size() > 1, 1.0f, true, z4);
        }
        g04 g04Var = this.h;
        if (g04Var != null) {
            g04Var.setAdapter(null);
            g04Var.setAdapter(this.P0);
            if (ly7Var != null) {
                ly7Var.setViewPager(g04Var);
            }
        }
    }

    public final void H(final lp4 lp4Var, final TLObject tLObject, final uzc uzcVar, final dsb dsbVar, final boolean z, boolean z2) {
        String G;
        z14 z14Var;
        h14 h14Var;
        if (uzcVar != null) {
            if (!z || (h14Var = this.W) == null || h14Var.d == uzcVar.id) {
                if (z || (z14Var = this.D0) == null || z14Var.d == uzcVar.id) {
                    final boolean E0 = ut6.e0(this.g1).E0(uzcVar.id, true);
                    boolean z3 = uzcVar.masks;
                    if (E0) {
                        if (z3) {
                            G = md6.G(uzcVar.count, "RemoveManyMasksCount", new Object[0]);
                        } else {
                            boolean z4 = uzcVar.emojis;
                            int i = uzcVar.count;
                            G = z4 ? md6.G(i, "RemoveManyEmojiCount", new Object[0]) : md6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    } else if (z3) {
                        G = md6.G(uzcVar.count, "AddManyMasksCount", new Object[0]);
                    } else {
                        boolean z5 = uzcVar.emojis;
                        int i2 = uzcVar.count;
                        G = z5 ? md6.G(i2, "AddManyEmojiCount", new Object[0]) : md6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                    lp4Var.i(G, z2, true);
                    lp4Var.p0.a(!E0, z2);
                    lp4Var.setOnClickListener(new View.OnClickListener() { // from class: xz3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            d24 d24Var = d24.this;
                            ut6 e0 = ut6.e0(d24Var.g1);
                            Context context = d24Var.getContext();
                            int i3 = E0 ? 0 : 2;
                            e eVar = d24Var.c2;
                            FrameLayout frameLayout = d24Var.s;
                            lp4 lp4Var2 = lp4Var;
                            TLObject tLObject2 = tLObject;
                            uzc uzcVar2 = uzcVar;
                            dsb dsbVar2 = dsbVar;
                            boolean z6 = z;
                            e0.k2(context, tLObject2, dsbVar2, i3, eVar, frameLayout, false, true, new d6a(d24Var, lp4Var2, tLObject2, uzcVar2, dsbVar2, z6), false);
                            d24Var.H(lp4Var2, tLObject2, uzcVar2, dsbVar2, z6, true);
                        }
                    });
                }
            }
        }
    }

    public final void I(long j, boolean z, boolean z2) {
        ly7 ly7Var = this.x;
        if (ly7Var != null) {
            this.z1 = z;
            this.A1 = z2;
            if (z2 || z) {
                this.y1 = j;
            } else {
                this.y1 = 0L;
            }
            int i = z2 ? 2 : 0;
            LinearLayout linearLayout = ly7Var.d;
            View childAt = i >= linearLayout.getChildCount() ? null : linearLayout.getChildAt(i);
            if (childAt != null) {
                childAt.setAlpha(this.y1 != 0 ? 0.15f : 1.0f);
                long j2 = this.y1;
                g04 g04Var = this.h;
                if (z2) {
                    if (j2 == 0 || g04Var.getCurrentItem() == 0) {
                        return;
                    }
                    J(true, true);
                    P(false, true);
                    g04Var.x(0, false);
                    return;
                }
                if (j2 == 0 || g04Var.getCurrentItem() == 1) {
                    return;
                }
                J(false, true);
                P(false, true);
                g04Var.x(1, false);
            }
        }
    }

    public final void J(boolean z, boolean z2) {
        e7 e7Var = this.y;
        Object tag = e7Var.getTag();
        if (z) {
            if (tag == null) {
                return;
            }
        } else if (tag != null) {
            return;
        }
        if (this.q2) {
            return;
        }
        AnimatorSet animatorSet = this.J;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.J = null;
        }
        e7Var.setTag(z ? null : 1);
        if (!z2) {
            e7Var.setAlpha(z ? 1.0f : 0.0f);
            e7Var.setScaleX(z ? 1.0f : 0.0f);
            e7Var.setScaleY(z ? 1.0f : 0.0f);
            e7Var.setVisibility(z ? 0 : 4);
            return;
        }
        if (z) {
            e7Var.setVisibility(0);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.J = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(e7Var, (Property<e7, Float>) View.ALPHA, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(e7Var, (Property<e7, Float>) View.SCALE_X, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(e7Var, (Property<e7, Float>) View.SCALE_Y, z ? 1.0f : 0.0f));
        this.J.setDuration(200L);
        this.J.setInterpolator(q33.g);
        this.J.addListener(new m04(this, z, (byte) 0));
        this.J.start();
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            yz3 yz3Var = this.K0;
            yz3Var.setAlpha(f3);
            yz3Var.setVisibility(f3 > 0.0f ? 0 : 4);
            float f4 = 1.0f - f3;
            np4 np4Var = this.L0;
            np4Var.setAlpha(f4);
            np4Var.setTranslationY((-pm.M(15.0f)) * f3);
            np4Var.setVisibility(f4 > 0.0f ? 0 : 4);
            ey9 ey9Var = this.Q;
            ey9Var.setAlpha(f4);
            ey9Var.setTranslationY(pm.M(30.0f) * f3);
            ey9Var.setVisibility(f4 > 0.0f ? 0 : 4);
            R();
            this.B0.invalidate();
            return;
        }
        if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            yz3 yz3Var2 = this.c0;
            yz3Var2.setAlpha(f5);
            yz3Var2.setVisibility(f5 > 0.0f ? 0 : 4);
            float f6 = 1.0f - f5;
            np4 np4Var2 = this.b0;
            np4Var2.setAlpha(f6);
            np4Var2.setTranslationY((-pm.M(15.0f)) * f5);
            np4Var2.setVisibility(f6 > 0.0f ? 0 : 4);
            ey9 ey9Var2 = this.O;
            ey9Var2.setAlpha(f6);
            ey9Var2.setTranslationY(pm.M(30.0f) * f5);
            ey9Var2.setVisibility(f6 > 0.0f ? 0 : 4);
            R();
            this.N.invalidate();
        }
    }

    public final void L(boolean z) {
        Integer num;
        this.L = 0.0f;
        i14 i14Var = this.x1;
        if (i14Var != null && i14Var.J2()) {
            z = false;
        }
        FrameLayout frameLayout = this.n;
        Object tag = frameLayout.getTag();
        if (z) {
            if (tag == null) {
                return;
            } else {
                num = null;
            }
        } else if (tag != null) {
            return;
        } else {
            num = 1;
        }
        frameLayout.setTag(num);
        this.G2.a(z, true);
    }

    public final void M(boolean z, boolean z2) {
        View view = this.S;
        Object tag = view.getTag();
        if (z) {
            if (tag == null) {
                return;
            }
        } else if (tag != null) {
            return;
        }
        AnimatorSet animatorSet = this.d0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d0 = null;
        }
        view.setTag(z ? null : 1);
        if (!z2) {
            view.setAlpha(z ? 1.0f : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.d0 = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.d0.setDuration(200L);
        this.d0.setInterpolator(q33.g);
        this.d0.addListener(new ve2((Object) this, (byte) 21));
        this.d0.start();
    }

    public final void N(boolean z) {
        for (int i = 0; i < 3; i++) {
            z85 u = u(i);
            int K0 = u.K0();
            if (z) {
                if (K0 == 1 || K0 == 2) {
                    u.m0(0);
                    C(i);
                }
            } else if (K0 == 0) {
                u.g1(0, 0);
            }
        }
    }

    public final void O(boolean z, boolean z2, boolean z3) {
        float f;
        float translationY;
        mlb mlbVar;
        jlb O0 = rd7.w1(this.g1).O0(Long.valueOf(this.y1));
        if (O0 != null) {
            byte b = 0;
            ac acVar = this.R0;
            if (z) {
                if (lc2.N(O0) || (mlbVar = O0.default_banned_rights) == null || !(mlbVar.send_stickers || (z2 && mlbVar.send_plain))) {
                    mlb mlbVar2 = O0.banned_rights;
                    if (mlbVar2 == null) {
                        return;
                    }
                    if (!pm.F1(mlbVar2)) {
                        if (z2) {
                            acVar.setText(md6.a0("AttachPlainRestricted", null, 2131753897, md6.v(O0.banned_rights.until_date)));
                        }
                        mlb mlbVar3 = O0.banned_rights;
                        if (z3) {
                            acVar.setText(md6.a0("AttachGifRestricted", null, 2131753923, md6.v(mlbVar3.until_date)));
                        } else {
                            acVar.setText(md6.a0("AttachStickersRestricted", null, 2131753888, md6.v(mlbVar3.until_date)));
                        }
                    } else if (z2) {
                        acVar.setText(md6.M0(2131753896, null));
                    } else if (z3) {
                        acVar.setText(md6.M0(2131753922, null));
                    } else {
                        acVar.setText(md6.M0(2131753887, null));
                    }
                } else {
                    e eVar = this.c2;
                    if ((eVar instanceof ku1) && ((ku1) eVar).c5()) {
                        return;
                    }
                    if (z2) {
                        acVar.setText(md6.M0(2131749205, null));
                    } else if (z3) {
                        acVar.setText(md6.M0(2131749204, null));
                    } else {
                        acVar.setText(md6.M0(2131749198, null));
                    }
                }
                acVar.setVisibility(0);
            }
            AnimatorSet animatorSet = this.R2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.R2 = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.R2 = animatorSet2;
            float f2 = 0.0f;
            float f3 = 1.0f;
            if (z) {
                f = acVar.getAlpha();
            } else {
                f = 1.0f;
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(acVar, (Property<ac, Float>) View.ALPHA, f, f3);
            if (z) {
                translationY = pm.M(12.0f);
            } else {
                translationY = acVar.getTranslationY();
                f2 = pm.M(12.0f);
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(acVar, (Property<ac, Float>) View.TRANSLATION_Y, translationY, f2));
            wz3 wz3Var = this.S2;
            if (wz3Var != null) {
                pm.r(wz3Var);
            }
            if (z) {
                wz3 wz3Var2 = new wz3(this, z2, z3, b);
                this.S2 = wz3Var2;
                pm.i3(wz3Var2, 3500L);
            }
            this.R2.setDuration(320L);
            this.R2.setInterpolator(q33.h);
            this.R2.start();
        }
    }

    public final void P(boolean z, boolean z2) {
        ImageView imageView = this.H;
        if (imageView == null || this.r2) {
            return;
        }
        Object tag = imageView.getTag();
        if (z) {
            if (tag == null) {
                return;
            }
        } else if (tag != null) {
            return;
        }
        AnimatorSet animatorSet = this.K;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.K = null;
        }
        imageView.setTag(z ? null : 1);
        if (!z2) {
            imageView.setAlpha(z ? 1.0f : 0.0f);
            imageView.setScaleX(z ? 1.0f : 0.0f);
            imageView.setScaleY(z ? 1.0f : 0.0f);
            imageView.setVisibility(z ? 0 : 4);
            return;
        }
        if (z) {
            imageView.setVisibility(0);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.K = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ALPHA, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_Y, z ? 1.0f : 0.0f));
        this.K.setDuration(200L);
        this.K.setInterpolator(q33.g);
        this.K.addListener(new m04(this, z, (byte) 1));
        this.K.start();
    }

    public final void Q(boolean z) {
        a04 a04Var = this.l0;
        if (a04Var != null) {
            int childCount = a04Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = a04Var.getChildAt(i);
                if (childAt instanceof ew2) {
                    ImageReceiver photoImage = ((ew2) childAt).getPhotoImage();
                    if (z) {
                        photoImage.x0 = true;
                        photoImage.u0(false);
                    } else {
                        photoImage.x0 = false;
                        photoImage.v0();
                    }
                }
            }
        }
    }

    public final void R() {
        e eVar;
        if (((View) getParent()) != null) {
            float y = (getY() + (getLayoutParams().height > 0 ? getLayoutParams().height : getMeasuredHeight())) - (((pm.E || ((eVar = this.c2) != null && eVar.isInBubbleMode())) && !this.Z0) ? pm.M(1.0f) : r0.getHeight());
            float f = this.t2;
            FrameLayout frameLayout = this.n;
            if (f >= 0.0f) {
                y += getMeasuredHeight() - this.t2;
            } else if (frameLayout.getTop() - y < 0.0f || !this.z2) {
                y = 0.0f;
            }
            float Y1 = (-y) + pm.Y1(this.G2.e, pm.M(50.0f), -this.s2);
            frameLayout.setTranslationY(Y1);
            if (this.h0) {
                this.r.setTranslationY(Y1);
            }
        }
    }

    public final void S() {
        yz3 yz3Var;
        boolean z;
        ez3 ez3Var;
        boolean z2 = this.y0;
        View view = this.w;
        if (!z2) {
            setBackground(null);
            view.setBackground(null);
        } else if (pm.E || this.R1) {
            Drawable background = getBackground();
            int x = x(eve.tf);
            if (background != null && (background != this.I2 || x != this.J2)) {
                this.I2 = background;
                this.J2 = x;
                background.setColorFilter(new PorterDuffColorFilter(x, PorterDuff.Mode.MULTIPLY));
            }
        } else {
            int i = eve.tf;
            setBackgroundColor(x(i));
            if (this.h0) {
                view.setBackgroundColor(x(i));
            }
        }
        ex3 ex3Var = this.M;
        if (ex3Var != null) {
            if (this.y0) {
                ex3Var.setBackgroundColor(x(eve.tf));
                this.S.setBackgroundColor(x(eve.wf));
            } else {
                ex3Var.setBackground(null);
            }
        }
        ux3 ux3Var = this.F1;
        if (ux3Var != null) {
            ux3Var.c.a();
        }
        int i2 = 0;
        while (true) {
            yz3Var = this.c0;
            z = this.l2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                yz3Var = this.K0;
            } else if (i2 != 1) {
                yz3Var = this.s0;
            }
            if (yz3Var != null) {
                r14 r14Var = yz3Var.d;
                FrameLayout frameLayout = yz3Var.n;
                boolean z3 = this.y0;
                View view2 = yz3Var.f;
                if (z3) {
                    view2.setBackgroundColor(x(eve.tf));
                } else {
                    view2.setBackground(null);
                }
                yz3Var.e.setBackgroundColor(x(eve.wf));
                yz3Var.c.a(z ? t(0.4f) : x(eve.vf));
                eve.B1(z ? t(0.06f) : x(eve.uf), frameLayout.getBackground());
                frameLayout.invalidate();
                r14Var.setHintTextColor(z ? t(0.45f) : x(eve.vf));
                r14Var.setTextColor(z ? t(0.8f) : x(eve.A6));
            }
            i2++;
        }
        Paint paint = this.w1;
        if (paint != null) {
            paint.setColor(x(eve.Mf));
        }
        w04 w04Var = this.T;
        if (w04Var != null) {
            w04Var.setGlowColor(x(eve.tf));
        }
        a04 a04Var = this.H0;
        if (a04Var != null) {
            a04Var.setGlowColor(x(eve.tf));
        }
        f04 f04Var = this.F0;
        if (f04Var != null) {
            f04Var.setIndicatorColor(x(eve.Cf));
            f04Var.setUnderlineColor(x(eve.wf));
            if (this.y0) {
                f04Var.setBackgroundColor(x(eve.tf));
            } else {
                f04Var.setBackground(null);
            }
        }
        s04 s04Var = this.t0;
        if (s04Var != null) {
            s04Var.setIndicatorColor(x(eve.Cf));
            s04Var.setUnderlineColor(x(eve.wf));
            if (this.y0) {
                s04Var.setBackgroundColor(x(eve.tf));
            } else {
                s04Var.setBackground(null);
            }
        }
        int t = z ? t(0.6f) : x(eve.Df);
        boolean z4 = t != this.K2;
        this.K2 = t;
        e7 e7Var = this.y;
        if (e7Var != null) {
            if (z4) {
                e7Var.setColorFilter(new PorterDuffColorFilter(t, PorterDuff.Mode.MULTIPLY));
            }
            if (yz3Var == null) {
                Drawable background2 = e7Var.getBackground();
                int i3 = eve.tf;
                eve.G1(background2, x(i3), false);
                eve.G1(e7Var.getBackground(), x(i3), true);
            }
        }
        ImageView imageView = this.H;
        if (imageView != null && z4) {
            imageView.setColorFilter(new PorterDuffColorFilter(t, PorterDuff.Mode.MULTIPLY));
        }
        ImageView imageView2 = this.I;
        if (imageView2 != null && z4) {
            imageView2.setColorFilter(new PorterDuffColorFilter(t, PorterDuff.Mode.MULTIPLY));
        }
        ac acVar = this.R0;
        if (acVar != null) {
            if (acVar.getBackground() instanceof ShapeDrawable) {
                ((ShapeDrawable) acVar.getBackground()).getPaint().setColor(x(eve.bg));
                acVar.invalidate();
            }
            acVar.setTextColor(x(eve.ag));
        }
        m14 m14Var = this.n0;
        if (m14Var != null) {
            n14 n14Var = m14Var.e;
            int i4 = eve.xf;
            int x2 = x(i4);
            if (x2 != this.L2) {
                this.L2 = x2;
                ((ImageView) n14Var.c).setColorFilter(new PorterDuffColorFilter(x2, PorterDuff.Mode.MULTIPLY));
            }
            ((TextView) n14Var.d).setTextColor(x(i4));
            ((RadialProgressView) n14Var.e).setProgressColor(x(eve.b6));
        }
        int x3 = x(eve.xi);
        if (this.h2 == null || x3 != this.M2) {
            this.M2 = x3;
            this.h2 = new PorterDuffColorFilter(x3, PorterDuff.Mode.SRC_IN);
        }
        int i5 = 0;
        while (true) {
            Drawable[] drawableArr = this.b1;
            if (i5 >= drawableArr.length) {
                break;
            }
            eve.D1(drawableArr[i5], z ? t(0.4f) : x(eve.zf), false);
            eve.D1(drawableArr[i5], z ? t(0.8f) : x(eve.Af), true);
            i5++;
        }
        if (ex3Var != null && (ez3Var = ex3Var.y) != null) {
            ez3Var.d();
        }
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr2 = this.c1;
            if (i6 >= drawableArr2.length) {
                break;
            }
            eve.D1(drawableArr2[i6], z ? t(0.4f) : x(eve.yf), false);
            eve.D1(drawableArr2[i6], z ? t(0.8f) : x(eve.Af), true);
            i6++;
        }
        int i7 = 0;
        while (true) {
            Drawable[] drawableArr3 = this.d1;
            if (i7 >= drawableArr3.length) {
                break;
            }
            eve.D1(drawableArr3[i7], z ? t(0.4f) : x(eve.yf), false);
            eve.D1(drawableArr3[i7], z ? t(0.8f) : x(eve.Af), true);
            i7++;
        }
        tue tueVar = this.e2;
        if (tueVar != null) {
            eve.D1(tueVar, z ? t(0.4f) : x(eve.zf), false);
            eve.D1(tueVar, z ? t(0.8f) : x(eve.Af), true);
        }
        tue tueVar2 = this.f2;
        if (tueVar2 != null) {
            eve.D1(tueVar2, z ? t(0.4f) : x(eve.Cf), false);
            eve.D1(tueVar2, z ? t(0.8f) : x(eve.Cf), true);
        }
    }

    public final void T() {
        w04 w04Var = this.T;
        if (w04Var != null) {
            for (int i = 0; i < w04Var.getChildCount(); i++) {
                View childAt = w04Var.getChildAt(i);
                if (childAt instanceof b14) {
                    ((b14) childAt).a(true);
                }
            }
        }
    }

    public final void U(int i) {
        if (this.j0) {
            return;
        }
        int i2 = -1;
        if (i != -1) {
            int size = getRecentEmoji().size() + (this.h0 ? 1 : 0);
            u04 u04Var = this.V;
            int i3 = u04Var.c;
            ArrayList arrayList = u04Var.y;
            int i4 = 0;
            int i5 = size + (i3 >= 0 ? 3 : 0);
            if (i >= i5) {
                int i6 = 0;
                while (true) {
                    String[][] strArr = cy3.e;
                    if (i6 >= 8) {
                        break;
                    }
                    i5 += strArr[i6].length + 1;
                    if (i < i5) {
                        i2 = i6 + 1;
                        break;
                    }
                    i6++;
                }
                if (i2 < 0) {
                    ArrayList<x04> emojipacks = getEmojipacks();
                    int size2 = arrayList.size() - 1;
                    while (true) {
                        if (size2 < 0) {
                            break;
                        }
                        if (((Integer) arrayList.get(size2)).intValue() <= i) {
                            x04 x04Var = (x04) this.u1.get(size2);
                            while (i4 < emojipacks.size()) {
                                long j = emojipacks.get(i4).b.id;
                                long j2 = x04Var.b.id;
                                if (j == j2 && (!x04Var.g || (!x04Var.f && !this.t1.contains(Long.valueOf(j2))))) {
                                    char[] cArr = cy3.a;
                                    i4 = 9 + i4;
                                    break;
                                }
                                i4++;
                            }
                        } else {
                            size2--;
                        }
                    }
                }
                i4 = i2;
            }
            if (i4 >= 0) {
                this.M.j(i4, true);
            }
        }
    }

    public final void V() {
        int i;
        s14 s14Var;
        int i2;
        boolean z;
        s04 s04Var = this.t0;
        int currentPosition = s04Var.getCurrentPosition();
        int i3 = this.v0;
        boolean z2 = currentPosition == i3;
        boolean z3 = i3 >= 0;
        boolean isEmpty = this.m1.isEmpty();
        s04Var.d(false);
        this.v0 = -2;
        this.w0 = -2;
        this.x0 = -2;
        Drawable[] drawableArr = this.d1;
        if (isEmpty) {
            i = 0;
        } else {
            this.v0 = 0;
            s04Var.b(0, drawableArr[0]).setContentDescription(md6.M0(2131745895, null));
            i = 1;
        }
        this.w0 = i;
        s04Var.b(1, drawableArr[1]).setContentDescription(md6.M0(2131750757, null));
        this.x0 = i + 1;
        Typeface typeface = pm.a;
        int i4 = this.g1;
        ArrayList arrayList = rd7.w1(i4).D3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            hw3 g = lw3.g(str);
            if (g != null) {
                dsb W = ut6.e0(i4).W(str);
                String j = dja.j(i5 + 3, "tab");
                int i6 = s04Var.y;
                s04Var.y = i6 + 1;
                o1b o1bVar = (o1b) s04Var.n.get(j);
                if (o1bVar != null) {
                    s04Var.g(j, o1bVar, i6);
                    i2 = currentPosition;
                    z = z3;
                } else {
                    i2 = currentPosition;
                    z = z3;
                    o1bVar = new o1b(s04Var.getContext(), 2);
                    o1bVar.setFocusable(true);
                    o1bVar.setOnClickListener(new cl8(s04Var, (byte) 19));
                    o1bVar.setExpanded(s04Var.j0);
                    o1bVar.a(s04Var.m0);
                    s04Var.e.addView(o1bVar, i6);
                }
                o1bVar.d = false;
                o1bVar.setTag(R.id.index_tag, Integer.valueOf(i6));
                o1bVar.setTag(R.id.parent_tag, g);
                o1bVar.setTag(R.id.object_tag, W);
                o1bVar.setSelected(i6 == s04Var.H);
                s04Var.h.put(j, o1bVar);
                o1bVar.setContentDescription(str);
            } else {
                i2 = currentPosition;
                z = z3;
            }
            i5++;
            currentPosition = i2;
            z3 = z;
        }
        int i7 = currentPosition;
        boolean z4 = z3;
        s04Var.h();
        s04Var.q();
        if (z2 && isEmpty) {
            s04Var.m(this.w0);
            yz3 yz3Var = this.s0;
            if (yz3Var == null || (s14Var = yz3Var.r) == null) {
                return;
            }
            s14Var.R1(null);
            return;
        }
        WeakHashMap weakHashMap = eqf.a;
        if (s04Var.isLaidOut()) {
            if (isEmpty) {
                if (z4) {
                    s04Var.k(i7 - 1, 0);
                }
            } else {
                if (z4) {
                    return;
                }
                s04Var.k(i7 + 1, 0);
            }
        }
    }

    public final void W() {
        m14 m14Var;
        int size = this.m1.size();
        long q = ut6.q(ConnectionsManager.DEFAULT_DATACENTER_ID, this.m1);
        ArrayList arrayList = new ArrayList(ut6.e0(this.g1).m0);
        this.m1 = arrayList;
        long q2 = ut6.q(ConnectionsManager.DEFAULT_DATACENTER_ID, arrayList);
        if ((this.t0 != null && size == 0 && !this.m1.isEmpty()) || (size != 0 && this.m1.isEmpty())) {
            V();
        }
        if ((size == this.m1.size() && q == q2) || (m14Var = this.r0) == null) {
            return;
        }
        m14Var.f();
    }

    public final void X(boolean z) {
        dsb dsbVar;
        boolean z2;
        byte b;
        ave aveVar;
        ArrayList<dsb> arrayList;
        ArrayList<dsb> arrayList2;
        uzc uzcVar;
        final f04 f04Var = this.F0;
        if (f04Var != null) {
            rve rveVar = f04Var.e;
            if (f04Var.s != null) {
                return;
            }
            this.J1 = -2;
            this.K1 = -2;
            this.L1 = -2;
            this.M1 = -2;
            final byte b2 = 0;
            this.i0 = false;
            this.I1 = 0;
            int currentPosition = f04Var.getCurrentPosition();
            final byte b3 = 1;
            f04Var.d((getParent() == null || getVisibility() != 0 || (this.C1.size() == 0 && this.D1.size() == 0)) ? false : true);
            int i = this.g1;
            ut6 e0 = ut6.e0(i);
            SharedPreferences sharedPreferences = rd7.w1(i).e4;
            ArrayList arrayList3 = this.q1;
            arrayList3.clear();
            ArrayList arrayList4 = e0.w0[0];
            int size = arrayList4.size();
            for (int i2 = 0; i2 < size; i2++) {
                vzc vzcVar = (vzc) arrayList4.get(i2);
                if (!e0.E0(vzcVar.set.id, true)) {
                    arrayList3.add(vzcVar);
                }
            }
            b24 b24Var = this.J0;
            if (b24Var != null) {
                b24Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.c1;
            ave aveVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((vzc) arrayList4.get(0)).set.id)) {
                int i3 = e0.y0[0].isEmpty() ? 2 : 3;
                o1b c = f04Var.c(i3, drawableArr[i3]);
                c.h.setText(md6.M0(2131750754, null));
                c.setContentDescription(md6.M0(2131750756, null));
                int i4 = this.I1;
                this.L1 = i4;
                this.I1 = i4 + 1;
            }
            if (!this.o1.isEmpty()) {
                int i5 = this.I1;
                this.K1 = i5;
                this.I1 = i5 + 1;
                o1b c2 = f04Var.c(1, drawableArr[1]);
                c2.h.setText(md6.M0(2131750761, null));
                c2.setContentDescription(md6.M0(2131750764, null));
            }
            if (!this.n1.isEmpty()) {
                int i6 = this.I1;
                this.J1 = i6;
                this.I1 = i6 + 1;
                o1b c3 = f04Var.c(0, drawableArr[0]);
                c3.h.setText(md6.M0(2131745894, null));
                c3.setContentDescription(md6.M0(2131745895, null));
            }
            ArrayList arrayList5 = this.h1;
            arrayList5.clear();
            this.l1 = null;
            this.j1 = -1;
            this.i1 = -10;
            ArrayList arrayList6 = this.H2;
            if (arrayList6 == null || z) {
                arrayList6 = new ArrayList(e0.u0(0));
                this.H2 = arrayList6;
            }
            int i7 = 0;
            while (true) {
                vzc[] vzcVarArr = this.B1;
                if (i7 >= vzcVarArr.length) {
                    break;
                }
                vzc vzcVar2 = vzcVarArr[i7];
                long j2 = j;
                if (vzcVar2 != null) {
                    jpd q0 = e0.q0(vzcVar2.set.id);
                    if (q0 == null || (uzcVar = q0.set) == null || uzcVar.archived) {
                        npd npdVar = new npd();
                        npdVar.set = vzcVar2.set;
                        dsb dsbVar2 = vzcVar2.cover;
                        if (dsbVar2 != null) {
                            npdVar.documents.add(dsbVar2);
                        } else if (!vzcVar2.covers.isEmpty()) {
                            npdVar.documents.addAll(vzcVar2.covers);
                        }
                        if (!npdVar.documents.isEmpty()) {
                            arrayList5.add(npdVar);
                        }
                    } else {
                        vzcVarArr[i7] = null;
                    }
                }
                i7++;
                j = j2;
            }
            long j3 = j;
            ArrayList y0 = rd7.w1(i).y0(arrayList6);
            for (int i8 = 0; i8 < y0.size(); i8++) {
                jpd jpdVar = (jpd) y0.get(i8);
                uzc uzcVar2 = jpdVar.set;
                if ((uzcVar2 == null || !uzcVar2.archived) && (arrayList2 = jpdVar.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(jpdVar);
                }
            }
            if (this.N1 != null) {
                long j4 = rd7.w1(i).e4.getLong("group_hide_stickers_" + this.N1.id, -1L);
                jlb O0 = rd7.w1(i).O0(Long.valueOf(this.N1.id));
                if (O0 == null || this.N1.stickerset == null || !lc2.N(O0)) {
                    this.k1 = j4 != -1;
                } else {
                    uzc uzcVar3 = this.N1.stickerset;
                    if (uzcVar3 != null) {
                        this.k1 = j4 == uzcVar3.id;
                    }
                }
                nlb nlbVar = this.N1;
                uzc uzcVar4 = nlbVar.stickerset;
                if (uzcVar4 != null) {
                    jpd b0 = e0.b0(uzcVar4);
                    if (b0 != null && (arrayList = b0.documents) != null && !arrayList.isEmpty() && b0.set != null) {
                        npd npdVar2 = new npd();
                        npdVar2.documents = b0.documents;
                        npdVar2.packs = b0.packs;
                        npdVar2.set = b0.set;
                        if (this.k1) {
                            this.i1 = arrayList5.size();
                            arrayList5.add(npdVar2);
                        } else {
                            this.i1 = 0;
                            arrayList5.add(0, npdVar2);
                        }
                        if (!this.N1.can_set_stickers) {
                            npdVar2 = null;
                        }
                        this.l1 = npdVar2;
                    }
                } else if (nlbVar.can_set_stickers) {
                    npd npdVar3 = new npd();
                    if (this.k1) {
                        this.i1 = arrayList5.size();
                        arrayList5.add(npdVar3);
                    } else {
                        this.i1 = 0;
                        arrayList5.add(0, npdVar3);
                    }
                }
            }
            int i9 = 0;
            while (i9 < arrayList5.size()) {
                if (i9 == this.i1) {
                    jlb O02 = rd7.w1(i).O0(Long.valueOf(this.N1.id));
                    if (O02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.i0 = true;
                        String str = "chat" + O02.id;
                        int i10 = f04Var.y;
                        f04Var.y = i10 + 1;
                        o1b o1bVar = (o1b) f04Var.n.get(str);
                        if (o1bVar != null) {
                            f04Var.g(str, o1bVar, i10);
                        } else {
                            o1bVar = new o1b(f04Var.getContext(), b2);
                            o1bVar.setFocusable(true);
                            o1bVar.setOnClickListener(new View.OnClickListener() { // from class: ku9
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b4 = b2;
                                    f04 f04Var2 = f04Var;
                                    switch (b4) {
                                        case 0:
                                            f04Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                            break;
                                        default:
                                            f04Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                            break;
                                    }
                                }
                            });
                            rveVar.addView(o1bVar, i10);
                            o1bVar.x = true;
                            md0 md0Var = new md0(aveVar2);
                            md0Var.s(pm.M(14.0f));
                            md0Var.o(O02);
                            int i11 = f04Var.a;
                            vf0 vf0Var = o1bVar.e;
                            vf0Var.setLayerNum(i11);
                            vf0Var.h(O02, md0Var);
                            vf0Var.setAspectFit(true);
                            o1bVar.setExpanded(f04Var.j0);
                            o1bVar.a(f04Var.m0);
                            o1bVar.h.setText(O02.title);
                        }
                        o1bVar.d = true;
                        o1bVar.setTag(R.id.index_tag, Integer.valueOf(i10));
                        o1bVar.setSelected(i10 == f04Var.H);
                        f04Var.h.put(str, o1bVar);
                    }
                    b = 0;
                    aveVar = null;
                } else {
                    jpd jpdVar2 = (jpd) arrayList5.get(i9);
                    uzc uzcVar5 = jpdVar2.set;
                    if (uzcVar5 != null && uzcVar5.thumb_document_id != j3) {
                        for (int i12 = 0; i12 < jpdVar2.documents.size(); i12++) {
                            dsbVar = jpdVar2.documents.get(i12);
                            if (dsbVar != null && jpdVar2.set.thumb_document_id == dsbVar.id) {
                                break;
                            }
                        }
                    }
                    dsbVar = null;
                    if (dsbVar == null) {
                        z2 = false;
                        dsbVar = jpdVar2.documents.get(0);
                    } else {
                        z2 = false;
                    }
                    Object y = sc4.y(jpdVar2.set.thumbs, 90, z2, null, z2);
                    if (y == null || jpdVar2.set.gifs) {
                        y = dsbVar;
                    }
                    String str2 = "set" + jpdVar2.set.id;
                    int i13 = f04Var.y;
                    f04Var.y = i13 + 1;
                    o1b o1bVar2 = (o1b) f04Var.n.get(str2);
                    if (o1bVar2 != null) {
                        f04Var.g(str2, o1bVar2, i13);
                    } else {
                        o1bVar2 = new o1b(f04Var.getContext(), 0);
                        o1bVar2.setFocusable(true);
                        o1bVar2.setOnClickListener(new View.OnClickListener() { // from class: ku9
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b4 = b3;
                                f04 f04Var2 = f04Var;
                                switch (b4) {
                                    case 0:
                                        f04Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                        break;
                                    default:
                                        f04Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                        break;
                                }
                            }
                        });
                        o1bVar2.setExpanded(f04Var.j0);
                        o1bVar2.a(f04Var.m0);
                        rveVar.addView(o1bVar2, i13);
                    }
                    o1bVar2.e.setLayerNum(f04Var.a);
                    b = 0;
                    o1bVar2.d = false;
                    o1bVar2.setTag(y);
                    o1bVar2.setTag(R.id.index_tag, Integer.valueOf(i13));
                    o1bVar2.setTag(R.id.parent_tag, jpdVar2);
                    o1bVar2.setTag(R.id.object_tag, dsbVar);
                    o1bVar2.setSelected(i13 == f04Var.H);
                    f04Var.h.put(str2, o1bVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(jpdVar2.set.title);
                    sb.append(", ");
                    aveVar = null;
                    sb.append(md6.M0(2131754752, null));
                    o1bVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                aveVar2 = aveVar;
            }
            f04Var.h();
            f04Var.q();
            if (currentPosition != 0) {
                f04Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Y() {
        ey9 ey9Var = this.G0;
        f04 f04Var = this.F0;
        if (f04Var != null && ey9Var == null && this.x1 != null) {
            f04Var.setTranslationY(this.x1.x1() * (-pm.M(50.0f)));
        }
        if (ey9Var == null) {
            return;
        }
        boolean z = getVisibility() == 0 && this.O0 && this.x1.x1() != 1.0f;
        ey9Var.setVisibility(z ? 0 : 8);
        if (z) {
            Rect rect = this.A2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.B0, rect, null);
            float x1 = this.x1.x1() * pm.M(50.0f);
            int i = rect.left;
            if (i != 0 || x1 != 0.0f) {
                this.b2 = false;
            }
            ey9Var.setTranslationX(i);
            float translationY = (((getTranslationY() + getTop()) - ey9Var.getTop()) - f04Var.getExpandedOffset()) - x1;
            if (ey9Var.getTranslationY() != translationY) {
                ey9Var.setTranslationY(translationY);
                ey9Var.invalidate();
            }
        }
        if (this.b2 && z && this.T0) {
            f04Var.i(true, this.a2);
        } else {
            this.b2 = false;
            f04Var.i(false, this.a2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bc A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z() {
        int i;
        boolean z;
        LongSparseArray longSparseArray = this.D1;
        LongSparseArray longSparseArray2 = this.C1;
        int i2 = this.g1;
        a04 a04Var = this.H0;
        if (a04Var != null) {
            try {
                int childCount = a04Var.getChildCount();
                ?? r7 = 0;
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = a04Var.getChildAt(i3);
                    if (!(childAt instanceof f94) || ((k79) a04Var.W(childAt)) == null) {
                        i = i3;
                    } else {
                        f94 f94Var = (f94) childAt;
                        ArrayList arrayList = ut6.e0(i2).y0[r7];
                        vzc stickerSet = f94Var.getStickerSet();
                        boolean z2 = (arrayList == null || !arrayList.contains(Long.valueOf(stickerSet.set.id))) ? r7 : true;
                        int i4 = r7;
                        while (true) {
                            vzc[] vzcVarArr = this.B1;
                            if (i4 >= vzcVarArr.length) {
                                i = i3;
                                z = false;
                                break;
                            }
                            vzc vzcVar = vzcVarArr[i4];
                            if (vzcVar != null) {
                                i = i3;
                                if (vzcVar.set.id == stickerSet.set.id) {
                                    z = true;
                                    break;
                                }
                            } else {
                                i = i3;
                            }
                            i4++;
                            i3 = i;
                        }
                        f94Var.c(stickerSet, z2, true, 0, 0, z);
                        if (z2) {
                            ut6.e0(i2).h1(stickerSet.set.id);
                        }
                        boolean z3 = longSparseArray2.indexOfKey(stickerSet.set.id) >= 0;
                        boolean z4 = longSparseArray.indexOfKey(stickerSet.set.id) >= 0;
                        if (z3) {
                            if (f94Var.r) {
                                longSparseArray2.remove(stickerSet.set.id);
                                z3 = false;
                                f94Var.b(z && z3, true);
                            }
                            if (z4) {
                                longSparseArray.remove(stickerSet.set.id);
                            }
                            f94Var.b(z && z3, true);
                        } else {
                            if (z4) {
                                if (z4 && !f94Var.r) {
                                    longSparseArray.remove(stickerSet.set.id);
                                }
                            }
                            f94Var.b(z && z3, true);
                        }
                    }
                    i3 = i + 1;
                    r7 = 0;
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    @Override // nq5
    public final void a(int i) {
        setBottomInset(i);
    }

    @Override // nq5
    public final void b(float f) {
        this.t2 = f;
        R();
    }

    public final void d(String str) {
        if (str == null) {
            return;
        }
        if (!str.startsWith("animated_") && !lw3.h(str)) {
            return;
        }
        lw3.a(str);
        int i = 0;
        if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
            lw3.t();
            this.V.F(false);
        }
        lw3.s();
        if (this.g2) {
            return;
        }
        ArrayList arrayList = this.D2;
        if (arrayList == null) {
            this.D2 = new ArrayList();
        } else {
            arrayList.clear();
        }
        while (true) {
            ArrayList arrayList2 = lw3.i;
            if (i >= arrayList2.size()) {
                this.E2 = this.D2.size();
                return;
            } else {
                if (!((String) arrayList2.get(i)).startsWith("animated_")) {
                    this.D2.add((String) arrayList2.get(i));
                }
                i++;
            }
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xjf xjfVar;
        uzc uzcVar;
        int i3 = jq7.z0;
        u04 u04Var = this.V;
        rz3 rz3Var = this.T2;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.C0 != null) {
                    X(((Boolean) objArr[1]).booleanValue());
                    Z();
                    B();
                    l();
                    return;
                }
                return;
            }
            if (((Integer) objArr[0]).intValue() == 5) {
                if (!((Boolean) objArr[1]).booleanValue()) {
                    u04Var.F(false);
                    return;
                } else {
                    pm.r(rz3Var);
                    pm.i3(rz3Var, 100L);
                    return;
                }
            }
            return;
        }
        if (i == jq7.w3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            nlb nlbVar = this.N1;
            if (nlbVar != null && nlbVar.id == longValue && booleanValue) {
                u04Var.F(true);
                return;
            }
            return;
        }
        if (i == jq7.Z0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
                return;
            }
            return;
        }
        if (i == jq7.B0) {
            Z();
            ly7 ly7Var = this.x;
            if (ly7Var != null) {
                int childCount = ly7Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    ly7Var.getChildAt(i4).invalidate();
                }
            }
            X(false);
            return;
        }
        if (i == jq7.C0) {
            if (u04Var != null) {
                u04Var.F(false);
                return;
            }
            return;
        }
        int i5 = jq7.D0;
        h14 h14Var = this.W;
        if (i == i5) {
            Long l = (Long) objArr[0];
            long longValue2 = l.longValue();
            jpd jpdVar = objArr.length > 1 ? (jpd) objArr[1] : null;
            if (jpdVar != null) {
                z14 z14Var = this.D0;
                if (z14Var != null && z14Var.d == longValue2 && z14Var.f.size() < jpdVar.documents.size()) {
                    z14Var.f = jpdVar.documents;
                    z14Var.f();
                }
                if (h14Var != null && h14Var.d == longValue2 && h14Var.f.size() < jpdVar.documents.size()) {
                    h14Var.f = jpdVar.documents;
                    h14Var.f();
                }
            }
            nlb nlbVar2 = this.N1;
            if (nlbVar2 != null && (uzcVar = nlbVar2.stickerset) != null && uzcVar.id == longValue2) {
                X(false);
            }
            HashMap hashMap = this.v1;
            if (hashMap.containsKey(l) && objArr.length >= 2 && ((xjf) hashMap.get(l)) != null && jpdVar != null && (xjfVar = (xjf) hashMap.remove(l)) != null) {
                xjfVar.a(jpdVar);
            }
            pm.r(rz3Var);
            pm.i3(rz3Var, 100L);
            return;
        }
        int i6 = jq7.r4;
        w04 w04Var = this.T;
        if (i != i6) {
            if (i != jq7.M2) {
                if (i == jq7.o5) {
                    if (u04Var != null) {
                        u04Var.F(false);
                    }
                    T();
                    X(false);
                    return;
                }
                return;
            }
            if (w04Var == null || !this.h0) {
                return;
            }
            if ((this.c0.c.k == 2 || w04Var.getAdapter() == h14Var) && !TextUtils.isEmpty(h14Var.w)) {
                h14Var.E(h14Var.w, true);
                return;
            }
            return;
        }
        a04 a04Var = this.H0;
        if (a04Var != null) {
            int childCount2 = a04Var.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt = a04Var.getChildAt(i7);
                if ((childAt instanceof n1b) || (childAt instanceof p0b)) {
                    childAt.invalidate();
                }
            }
        }
        if (w04Var != null) {
            w04Var.invalidate();
            int childCount3 = w04Var.getChildCount();
            for (int i8 = 0; i8 < childCount3; i8++) {
                View childAt2 = w04Var.getChildAt(i8);
                if (childAt2 instanceof o14) {
                    childAt2.invalidate();
                }
            }
        }
        ux3 ux3Var = this.F1;
        if (ux3Var != null) {
            ux3Var.c.invalidate();
        }
        s04 s04Var = this.t0;
        if (s04Var != null) {
            rve rveVar = s04Var.e;
            int childCount4 = rveVar.getChildCount();
            for (int i9 = 0; i9 < childCount4; i9++) {
                rveVar.getChildAt(i9).invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        R();
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.h) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (this.n.getVisibility() != 8 && !this.y0 && this.A0) {
            canvas.drawColor(im2.p(-1, 25));
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        float T0 = pm.T0(this.s2);
        if (T0 > 0.0f) {
            int q1 = eve.q1(T0, x(eve.tf));
            int i = this.C2;
            GradientDrawable gradientDrawable = this.B2;
            if (i != q1) {
                gradientDrawable.setColors(new int[]{q1, eve.q1(0.66f, q1), im2.p(q1, 0)});
                this.C2 = q1;
            }
            gradientDrawable.setBounds(0, getMeasuredHeight() - this.s2, getMeasuredWidth(), getMeasuredHeight());
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
        return drawChild;
    }

    public final void e(int i, int i2, boolean z) {
        if (i == 2 || v(i).N(0) == null) {
            return;
        }
        n04 n04Var = new n04(getContext(), i2);
        n04Var.a = !z ? 1 : 0;
        u(i).v0(n04Var);
    }

    public final void g(boolean z) {
        if (z) {
            W();
            return;
        }
        int size = this.n1.size();
        int size2 = this.o1.size();
        int i = this.g1;
        this.n1 = ut6.e0(i).k0(0, true);
        this.o1 = ut6.e0(i).k0(2, false);
        if (yhf.h(i).p()) {
            this.p1 = ut6.e0(i).k0(7, false);
        } else {
            this.p1 = new ArrayList();
        }
        for (int i2 = 0; i2 < this.o1.size(); i2++) {
            dsb dsbVar = (dsb) this.o1.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < this.n1.size()) {
                    dsb dsbVar2 = (dsb) this.n1.get(i3);
                    if (dsbVar2.dc_id == dsbVar.dc_id && dsbVar2.id == dsbVar.id) {
                        this.n1.remove(i3);
                        break;
                    }
                    i3++;
                }
            }
        }
        if (rd7.w1(i).R3()) {
            int i4 = 0;
            while (i4 < this.o1.size()) {
                if (n57.k4((dsb) this.o1.get(i4))) {
                    this.o1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.n1.size()) {
                if (n57.k4((dsb) this.n1.get(i5))) {
                    this.n1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.n1.size() || size2 != this.o1.size()) {
            X(false);
        }
        w14 w14Var = this.C0;
        if (w14Var != null) {
            w14Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.E1;
    }

    public ArrayList<x04> getEmojipacks() {
        ArrayList<x04> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.u1;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            x04 x04Var = (x04) arrayList2.get(i);
            boolean z = x04Var.g;
            ArrayList arrayList3 = this.t1;
            if ((!z && (x04Var.f || arrayList3.contains(Long.valueOf(x04Var.b.id)))) || (x04Var.g && !x04Var.f && !arrayList3.contains(Long.valueOf(x04Var.b.id)))) {
                arrayList.add(x04Var);
            }
            i++;
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.g2) {
            return lw3.i;
        }
        if (this.D2 == null) {
            this.D2 = new ArrayList();
        }
        if (lw3.i.size() != this.E2) {
            this.D2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = lw3.i;
                if (i >= arrayList.size()) {
                    break;
                }
                if (!((String) arrayList.get(i)).startsWith("animated_")) {
                    this.D2.add((String) arrayList.get(i));
                }
                i++;
            }
            this.E2 = this.D2.size();
        }
        return this.D2;
    }

    public float getStickersExpandOffset() {
        f04 f04Var = this.F0;
        if (f04Var == null) {
            return 0.0f;
        }
        return f04Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        i14 i14Var = this.x1;
        wn0 wn0Var = this.b;
        w04 w04Var = this.T;
        yz3 yz3Var = this.c0;
        if (i14Var != null && i14Var.J2()) {
            z89 N = w04Var.N(0);
            if (N == null) {
                yz3Var.e(true, !z);
            } else {
                yz3Var.e(N.a.getTop() < w04Var.getPaddingTop(), !z);
            }
            M(false, !z);
            yz3Var.setTranslationY(wn0Var.e * pm.M(15.0f));
            return;
        }
        if (yz3Var == null || w04Var == null) {
            return;
        }
        yz3Var.setTranslationY((wn0Var.e * pm.M(15.0f)) + (w04Var.N(0) != null ? r0.a.getTop() : -this.f1));
        yz3Var.e(false, !z);
        i(Math.round(this.M.getTranslationY()));
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.V0[1];
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            boolean z = false;
            z89 N = this.T.N(0);
            int M = pm.M(38.0f) + i;
            if (M > 0 && (N == null || N.a.getBottom() < M)) {
                z = true;
            }
            M(z, !this.O1);
        }
    }

    public final void j(int i, View view) {
        w04 w04Var;
        z89 N;
        ex3 ex3Var = this.M;
        int[] iArr = this.U0;
        if (view == null) {
            iArr[1] = 0;
            ex3Var.setTranslationY(0.0f);
            return;
        }
        if (view.getVisibility() != 0 || this.j0) {
            return;
        }
        i14 i14Var = this.x1;
        if (i14Var == null || !i14Var.J2()) {
            if (i > 0 && (w04Var = this.T) != null && w04Var.getVisibility() == 0 && (N = w04Var.N(0)) != null) {
                if (N.a.getTop() + (this.h0 ? this.f1 : 0) >= w04Var.getPaddingTop()) {
                    return;
                }
            }
            int i2 = iArr[1] - i;
            iArr[1] = i2;
            if (i2 > 0) {
                iArr[1] = 0;
            } else if (i2 < (-pm.M(108.0f))) {
                iArr[1] = -pm.M(108.0f);
            }
            ex3Var.setTranslationY(Math.max(-pm.M(36.0f), iArr[1]));
        }
    }

    public final void k(boolean z) {
        ax3 ax3Var;
        int M0;
        a04 a04Var = this.l0;
        if (a04Var != null && (a04Var.getAdapter() instanceof m14)) {
            m14 m14Var = (m14) a04Var.getAdapter();
            if (!m14Var.s && m14Var.h == 0 && !m14Var.y.isEmpty() && (M0 = (ax3Var = this.m0).M0()) != -1 && M0 > ax3Var.A() - 5) {
                String str = m14Var.x;
                String str2 = m14Var.r;
                boolean z2 = m14Var.w;
                m14Var.F(str, str2, true, z2, z2);
            }
        }
        i14 i14Var = this.x1;
        yz3 yz3Var = this.s0;
        if (i14Var == null || !i14Var.J2()) {
            if (yz3Var == null || a04Var == null) {
                return;
            }
            yz3Var.e(true, !z);
            return;
        }
        z89 N = a04Var.N(0);
        if (N == null) {
            yz3Var.e(true, !z);
        } else {
            yz3Var.e(N.a.getTop() < a04Var.getPaddingTop(), !z);
        }
    }

    public final void l() {
        int K0;
        f04 f04Var = this.F0;
        if (f04Var == null || (K0 = this.I0.K0()) == -1) {
            return;
        }
        int i = this.K1;
        if (i <= 0 && (i = this.J1) <= 0) {
            i = this.I1;
        }
        f04Var.k(this.C0.F(K0), i);
    }

    public final void m(int i) {
        int K0;
        int K02;
        if (i == 0) {
            if (this.N0 || (K02 = this.I0.K0()) == -1 || this.H0 == null) {
                return;
            }
            int i2 = this.K1;
            if (i2 <= 0 && (i2 = this.J1) <= 0) {
                i2 = this.I1;
            }
            this.F0.k(this.C0.F(K02), i2);
            return;
        }
        if (i == 2) {
            d89 adapter = this.l0.getAdapter();
            m14 m14Var = this.r0;
            if (adapter != m14Var || m14Var.M < 0 || this.w0 < 0 || this.v0 < 0 || (K0 = this.m0.K0()) == -1) {
                return;
            }
            this.t0.k(K0 >= m14Var.M ? this.w0 : this.v0, 0);
        }
    }

    public final void n(boolean z) {
        i14 i14Var = this.x1;
        wn0 wn0Var = this.a;
        a04 a04Var = this.H0;
        yz3 yz3Var = this.K0;
        if (i14Var != null && i14Var.J2()) {
            z89 N = a04Var.N(0);
            if (N == null) {
                yz3Var.e(true, !z);
            } else {
                yz3Var.e(N.a.getTop() < a04Var.getPaddingTop(), !z);
            }
            yz3Var.setTranslationY(wn0Var.e * pm.M(15.0f));
            return;
        }
        if (yz3Var == null || a04Var == null) {
            return;
        }
        yz3Var.setTranslationY((wn0Var.e * pm.M(15.0f)) + (a04Var.N(0) != null ? r0.a.getTop() : -this.f1));
        yz3Var.e(false, !z);
    }

    public final void o(int i, int i2) {
        z89 N;
        if (i == 1) {
            j(i2, this.T);
            return;
        }
        i14 i14Var = this.x1;
        if ((i14Var == null || !i14Var.J2()) && !this.N0) {
            a89 v = v(i);
            if (i2 <= 0 || v == null || v.getVisibility() != 0 || (N = v.N(0)) == null || N.a.getTop() + this.f1 < v.getPaddingTop()) {
                int[] iArr = this.U0;
                int i3 = iArr[i] - i2;
                iArr[i] = i3;
                if (i3 > 0) {
                    iArr[i] = 0;
                } else if (i3 < (-pm.M(288.0f))) {
                    iArr[i] = -pm.M(288.0f);
                }
                if (i == 0) {
                    Y();
                } else {
                    w(i).setTranslationY(Math.max(-pm.M(48.0f), iArr[i]));
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        f8a f8aVar = this.O2;
        if (f8aVar != null) {
            f8aVar.c();
            this.O2 = null;
        }
        f8a f8aVar2 = (f8a) new qv0(jq7.f(this.g1), this).b;
        f8aVar2.g(jq7.r4);
        f8aVar2.d(jq7.M2);
        f8aVar2.d(jq7.w3);
        this.O2 = f8aVar2;
        if (this.C0 != null) {
            f8aVar2.d(jq7.z0);
            f8aVar2.d(jq7.Z0);
            f8aVar2.d(jq7.B0);
            f8aVar2.d(jq7.D0);
            f8aVar2.d(jq7.o5);
            pm.h3(new rz3(this, (byte) 2));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ux3 ux3Var = this.F1;
        if (ux3Var != null && ux3Var.isShowing()) {
            ux3Var.dismiss();
        }
        aw2 e = aw2.e();
        if (e.l == this.j2) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.S1 != i5) {
            this.S1 = i5;
            B();
        }
        super.onLayout(z, i, i2, i3, i4);
        R();
        Y();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.O1 = true;
        boolean z = pm.E;
        View view = this.w;
        boolean z2 = this.h0;
        if (z || this.R1) {
            if (this.P1 != 1) {
                if (!this.N2) {
                    setOutlineProvider(this.Q1);
                    setClipToOutline(true);
                    setElevation(pm.M(2.0f));
                }
                setBackgroundResource(R.drawable.smiles_popup);
                Drawable background = getBackground();
                int i3 = eve.tf;
                background.setColorFilter(new PorterDuffColorFilter(x(i3), PorterDuff.Mode.MULTIPLY));
                if (z2 && this.y0) {
                    view.setBackgroundColor(x(i3));
                }
                this.P1 = 1;
            }
        } else if (this.P1 != 0) {
            if (!this.N2) {
                setOutlineProvider(null);
                setClipToOutline(false);
                setElevation(0.0f);
            }
            if (this.y0) {
                int i4 = eve.tf;
                setBackgroundColor(x(i4));
                if (z2) {
                    view.setBackgroundColor(x(i4));
                }
            }
            this.P1 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
        this.O1 = false;
        setTranslationY(getTranslationY());
    }

    public final void p() {
        HashMap hashMap = lw3.a;
        rd7.f1().edit().putBoolean("filled_default", true).commit();
        lw3.h.clear();
        lw3.i.clear();
        lw3.s();
        this.V.F(false);
    }

    public final void q(long j, boolean z) {
        yz3 yz3Var;
        h66 h66Var;
        View view;
        a89 a89Var;
        int i;
        int i2;
        jpd q0;
        w14 w14Var;
        int E;
        AnimatorSet animatorSet = this.Q0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Q0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (q0 = ut6.e0(this.g1).q0(j)) != null && (E = (w14Var = this.C0).E(q0)) >= 0 && E < w14Var.b()) {
            E(E, pm.M(48.0f));
        }
        int i4 = 0;
        m14 m14Var = this.n0;
        if (m14Var != null) {
            m14Var.O = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            a89 a89Var2 = this.H0;
            a89 a89Var3 = this.l0;
            yz3 yz3Var2 = this.s0;
            a89 a89Var4 = this.T;
            if (i5 == 0) {
                yz3Var = this.c0;
                h66Var = this.U;
                view = this.M;
                a89Var = a89Var4;
            } else if (i5 == 1) {
                h66Var = this.m0;
                view = this.t0;
                a89Var = a89Var3;
                yz3Var = yz3Var2;
            } else {
                yz3Var = this.K0;
                h66Var = this.I0;
                view = this.F0;
                a89Var = a89Var2;
            }
            if (yz3Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                s14 s14Var = yz3Var.r;
                int i7 = i3;
                yz3Var.d.setText("");
                if (s14Var != null) {
                    s14Var.R1(null);
                    s14Var.P1();
                }
                int i8 = this.f1;
                if (i5 == currentItem && z) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.Q0 = animatorSet2;
                    Property property = View.TRANSLATION_Y;
                    if (view == null || i5 == 1) {
                        float[] fArr = new float[1];
                        fArr[i6] = pm.M(36.0f) - i8;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a89Var, (Property<a89, Float>) property, fArr);
                        Animator[] animatorArr = new Animator[1];
                        animatorArr[i6] = ofFloat;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr2 = new float[1];
                        fArr2[i6] = 0.0f;
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = pm.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(a89Var, (Property<a89, Float>) property, fArr3);
                        float[] fArr4 = new float[1];
                        fArr4[i6] = pm.M(36.0f);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(yz3Var, (Property<yz3, Float>) property, fArr4);
                        Animator[] animatorArr2 = new Animator[3];
                        animatorArr2[i6] = ofFloat2;
                        animatorArr2[1] = ofFloat3;
                        animatorArr2[i7] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.Q0.setDuration(200L);
                    this.Q0.setInterpolator(q33.h);
                    this.Q0.addListener(new k8(this, h66Var, a89Var, (byte) 7));
                    this.Q0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (yz3Var != yz3Var2) {
                        yz3Var.setTranslationY(pm.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (a89Var == a89Var2) {
                        i2 = i6;
                        a89Var.setPadding(i2, pm.M(36.0f), i2, pm.M(44.0f) + this.s2);
                    } else {
                        i2 = i6;
                        if (a89Var == a89Var3) {
                            a89Var.setPadding(i2, pm.M(40.0f), i2, pm.M(44.0f) + this.s2);
                        } else {
                            if (a89Var == a89Var4) {
                                a89Var.setPadding(pm.M(5.0f), pm.M(36.0f), pm.M(5.0f), pm.M(44.0f) + this.s2);
                            }
                            i2 = 0;
                        }
                    }
                    h66Var.g1(i2, i2);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        int i9 = i4;
        if (z) {
            return;
        }
        this.x1.m0(i9);
    }

    public final void r(boolean z) {
        q(-1L, z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.O1) {
            return;
        }
        super.requestLayout();
    }

    public final void s(boolean z) {
        w14 w14Var;
        boolean z2 = this.V2;
        this.V2 = z;
        if (!z2 || z) {
            return;
        }
        int i = this.E1;
        if (i == 0) {
            u04 u04Var = this.V;
            if (u04Var != null) {
                u04Var.F(false);
                return;
            }
            return;
        }
        if (i == 1) {
            m14 m14Var = this.r0;
            if (m14Var != null) {
                m14Var.f();
                return;
            }
            return;
        }
        if (i != 2 || (w14Var = this.C0) == null) {
            return;
        }
        w14Var.f();
    }

    public void setBlurredBackgroundDrawableFactory(bn0 bn0Var) {
        ave aveVar = this.d2;
        e7 e7Var = this.y;
        if (e7Var != null) {
            zm0 c = bn0Var.c(e7Var, null, false);
            c.q(n3h.e(aveVar));
            c.s(pm.M(18.0f));
            c.r(pm.M(6.0f));
            e7Var.setBackground(c);
        }
        ImageView imageView = this.I;
        if (imageView != null) {
            zm0 c2 = bn0Var.c(imageView, null, false);
            c2.q(n3h.e(aveVar));
            c2.s(pm.M(18.0f));
            c2.r(pm.M(6.0f));
            imageView.setBackground(c2);
        }
        ly7 ly7Var = this.x;
        if (ly7Var != null) {
            zm0 c3 = bn0Var.c(ly7Var, null, false);
            c3.q(n3h.e(aveVar));
            c3.s(pm.M(18.0f));
            c3.r(pm.M(6.0f));
            ly7Var.setBackground(c3);
        }
        ImageView imageView2 = this.H;
        if (imageView2 != null) {
            zm0 c4 = bn0Var.c(imageView2, null, false);
            c4.q(n3h.e(aveVar));
            c4.s(pm.M(18.0f));
            c4.r(pm.M(6.0f));
            imageView2.setBackground(c4);
        }
    }

    public void setBottomInset(int i) {
        if (this.s2 != i) {
            this.s2 = i;
            f(i, this.O);
            f(i, this.Q);
            f(pm.M(44.0f) + i, this.T);
            f(pm.M(44.0f) + i, this.H0);
            f(pm.M(44.0f) + i, this.l0);
            FrameLayout frameLayout = this.s;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-i);
            }
            R();
            invalidate();
        }
    }

    public void setChatInfo(nlb nlbVar) {
        this.N1 = nlbVar;
        X(false);
    }

    public void setDelegate(i14 i14Var) {
        this.x1 = i14Var;
    }

    public void setDragListener(r04 r04Var) {
        this.S0 = r04Var;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        yz3 yz3Var = this.K0;
        if (yz3Var != null) {
            yz3Var.d.setEnabled(z);
        }
        yz3 yz3Var2 = this.s0;
        if (yz3Var2 != null) {
            yz3Var2.d.setEnabled(z);
        }
        yz3 yz3Var3 = this.c0;
        if (yz3Var3 != null) {
            yz3Var3.d.setEnabled(z);
        }
    }

    public void setForseMultiwindowLayout(boolean z) {
        this.R1 = z;
    }

    public void setShouldDrawBackground(boolean z) {
        if (this.y0 != z) {
            this.y0 = z;
            updateColors();
        }
    }

    public void setShowing(boolean z) {
        this.T0 = z;
        Y();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        Y();
        R();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        boolean z = getVisibility() != i;
        super.setVisibility(i);
        if (z) {
            if (i != 8) {
                lw3.t();
                this.V.F(false);
                f8a f8aVar = this.P2;
                int i2 = this.g1;
                if (f8aVar == null) {
                    f8aVar = (f8a) new qv0(jq7.f(i2), this).b;
                    f8aVar.d(jq7.z0);
                    this.P2 = f8aVar;
                }
                if (this.C0 != null) {
                    if (!this.Q2) {
                        this.Q2 = true;
                        f8aVar.d(jq7.Z0);
                    }
                    X(false);
                    B();
                }
                g(true);
                g(false);
                ut6.e0(i2).Z0(true, true, false, 0);
                ut6.e0(i2).Z0(false, true, false, 0);
                ut6.e0(i2).Z0(false, true, false, 2);
            }
            j04 j04Var = this.X0;
            if (j04Var != null) {
                j04Var.a();
            }
        }
    }

    public final int t(float f) {
        return im2.p(eve.u0(eve.Fl, this.d2), (int) (f * 255.0f));
    }

    public final z85 u(int i) {
        if (i == 0) {
            return this.I0;
        }
        if (i == 1) {
            return this.U;
        }
        if (i == 2) {
            return this.m0;
        }
        ld6.l(dja.j(i, "Unexpected argument: "));
        return null;
    }

    @Override // xue
    public final void updateColors() {
        try {
            S();
            k25 k25Var = this.o2;
            if (k25Var != null) {
                k25Var.a(x(eve.X5));
            }
            ly7 ly7Var = this.x;
            if (ly7Var != null) {
                ly7Var.setIndicatorColor(im2.p(x(eve.Af), 20));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final a89 v(int i) {
        if (i == 0) {
            return this.H0;
        }
        if (i == 1) {
            return this.T;
        }
        if (i == 2) {
            return this.l0;
        }
        ld6.l(dja.j(i, "Unexpected argument: "));
        return null;
    }

    public final HorizontalScrollView w(int i) {
        if (i == 0) {
            return this.F0;
        }
        if (i == 1) {
            return this.M;
        }
        if (i == 2) {
            return this.t0;
        }
        ld6.l(dja.j(i, "Unexpected argument: "));
        return null;
    }

    public final int x(int i) {
        ave aveVar = this.d2;
        return aveVar != null ? aveVar.h(i) : eve.v0(null, i, false);
    }

    public final void y() {
        yz3 yz3Var = this.K0;
        if (yz3Var != null) {
            yz3Var.a();
        }
        yz3 yz3Var2 = this.s0;
        if (yz3Var2 != null) {
            yz3Var2.a();
        }
        yz3 yz3Var3 = this.c0;
        if (yz3Var3 != null) {
            yz3Var3.a();
        }
    }

    public final void z() {
        f8a f8aVar = this.O2;
        if (f8aVar != null) {
            f8aVar.c();
            this.O2 = null;
        }
        f8a f8aVar2 = this.P2;
        if (f8aVar2 != null) {
            f8aVar2.c();
            this.P2 = null;
            this.Q2 = false;
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
