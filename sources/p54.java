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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class p54 extends FrameLayout implements zxb, qb4, qv7, rv5 {
    public static final /* synthetic */ int U2 = 0;
    public final k54 A0;
    public final LongSparseArray A1;
    public int A2;
    public final l24 B0;
    public int B1;
    public ArrayList B2;
    public final c34 C0;
    public final d04 C1;
    public int C2;
    public final d34 D0;
    public final int D1;
    public long D2;
    public final ImageView E;
    public final x24 E0;
    public final int[] E1;
    public final on0 E2;
    public final ImageView F;
    public final y24 F0;
    public int F1;
    public ArrayList F2;
    public AnimatorSet G;
    public n54 G0;
    public int G1;
    public Drawable G2;
    public AnimatorSet H;
    public final b34 H0;
    public int H1;
    public int H2;
    public float I;
    public final zs4 I0;
    public int I1;
    public int I2;
    public final u34 J;
    public boolean J0;
    public int J1;
    public int J2;
    public final p34 K;
    public boolean K0;
    public TLRPC.ChatFull K1;
    public int K2;
    public final p7a L;
    public boolean L0;
    public boolean L1;
    public boolean L2;
    public final xs4 M;
    public final j44 M0;
    public int M1;
    public s9d M2;
    public final p7a N;
    public AnimatorSet N0;
    public final dw9 N1;
    public s9d N2;
    public final xs4 O;
    public final ac O0;
    public boolean O1;
    public boolean O2;
    public final View P;
    public w34 P0;
    public int P1;
    public AnimatorSet P2;
    public final c44 Q;
    public boolean Q0;
    public boolean Q1;
    public n24 Q2;
    public final q34 R;
    public final int[] R0;
    public boolean R1;
    public final h24 R2;
    public final z34 S;
    public final ObjectAnimator[] S0;
    public y44 S1;
    public boolean S2;
    public final p44 T;
    public boolean T0;
    public float T1;
    public boolean T2;
    public n54 U;
    public i34 U0;
    public float U1;
    public final zs4 V;
    public boolean V0;
    public float V1;
    public final p24 W;
    public boolean W0;
    public float W1;
    public String[] X0;
    public float X1;
    public final Drawable[] Y0;
    public boolean Y1;
    public final Drawable[] Z0;
    public final e Z1;
    public final on0 a;
    public AnimatorSet a0;
    public final Drawable[] a1;
    public final cyb a2;
    public final on0 b;
    public final n27 b0;
    public final String[] b1;
    public final vxb b2;
    public int c;
    public final n27 c0;
    public final int c1;
    public final vxb c2;
    public final ArrayList d;
    public boolean d0;
    public final int d1;
    public final boolean d2;
    public final ArrayList e;
    public final boolean e0;
    public final ArrayList e1;
    public LongSparseArray e2;
    public boolean f;
    public boolean f0;
    public int f1;
    public PorterDuffColorFilter f2;
    public boolean g0;
    public int g1;
    public final ex3 g2;
    public final e34 h;
    public final r24 h0;
    public boolean h1;
    public final l34 h2;
    public final s24 i0;
    public TLRPC.TL_messages_stickerSet i1;
    public boolean i2;
    public final v44 j0;
    public ArrayList j1;
    public final boolean j2;
    public final u44 k0;
    public ArrayList k1;
    public final tt3 k2;
    public final x44 l0;
    public ArrayList l1;
    public final jc0 l2;
    public final HashMap m0;
    public ArrayList m1;
    public final l55 m2;
    public final FrameLayout n;
    public final l24 n0;
    public final ArrayList n1;
    public final o45 n2;
    public final u44 o0;
    public final ArrayList o1;
    public boolean o2;
    public final u24 p0;
    public final ArrayList p1;
    public boolean p2;
    public final x34 q0;
    public final ArrayList q1;
    public int q2;
    public final FrameLayout r;
    public boolean r0;
    public final ArrayList r1;
    public float r2;
    public final FrameLayout s;
    public int s0;
    public final HashMap s1;
    public View s2;
    public int t0;
    public final Paint t1;
    public int t2;
    public int u0;
    public q44 u1;
    public int u2;
    public boolean v0;
    public long v1;
    public long v2;
    public final View w;
    public boolean w0;
    public boolean w1;
    public boolean w2;
    public final n38 x;
    public boolean x0;
    public boolean x1;
    public boolean x2;
    public final f34 y;
    public final v24 y0;
    public final TLRPC.StickerSetCovered[] y1;
    public final Rect y2;
    public final h54 z0;
    public final LongSparseArray z1;
    public final GradientDrawable z2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v64, types: [l24, uf9] */
    /* JADX WARN: Type inference failed for: r6v113, types: [l24, uf9] */
    public p54(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z5, final cyb cybVar, boolean z6, boolean z7) {
        super(context);
        int y;
        int y2;
        int y3;
        int y4;
        int y5;
        int y6;
        int y7;
        int y8;
        int y9;
        int y10;
        int y11;
        int y12;
        int y13;
        int y14;
        int y15;
        int y16;
        int y17;
        int y18;
        h24 h24Var;
        boolean z8;
        int i;
        p34 p34Var;
        boolean z9;
        Context context2;
        final cyb cybVar2;
        l55 l55Var;
        ArrayList arrayList;
        o45 o45Var;
        z34 z34Var;
        int i2;
        boolean z10;
        z34 z34Var2;
        boolean z11;
        boolean z12;
        tm0 tm0Var;
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 320L, false);
        this.b = new on0(1, this, f73Var, 320L, false);
        this.c = 2;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        this.e = new ArrayList();
        this.d0 = true;
        this.l0 = new x44(this);
        this.m0 = new HashMap();
        this.r0 = true;
        this.s0 = -2;
        this.t0 = -2;
        this.u0 = -2;
        this.v0 = true;
        this.x0 = true;
        this.J0 = true;
        this.R0 = new int[3];
        this.S0 = new ObjectAnimator[3];
        int i3 = ilc.t0;
        this.d1 = i3;
        this.e1 = new ArrayList();
        this.j1 = new ArrayList();
        this.k1 = new ArrayList();
        this.l1 = new ArrayList();
        this.m1 = new ArrayList();
        this.n1 = new ArrayList();
        this.o1 = new ArrayList();
        this.p1 = new ArrayList();
        this.q1 = new ArrayList();
        this.r1 = new ArrayList();
        this.s1 = new HashMap();
        this.y1 = new TLRPC.StickerSetCovered[10];
        this.z1 = new LongSparseArray();
        this.A1 = new LongSparseArray();
        this.E1 = new int[2];
        this.G1 = -2;
        this.H1 = -2;
        this.I1 = -2;
        this.J1 = -2;
        this.M1 = -1;
        this.g2 = new ex3(this, (byte) 2);
        this.h2 = new l34(this);
        this.i2 = true;
        o45 o45Var2 = new o45();
        this.n2 = o45Var2;
        this.r2 = -1.0f;
        this.t2 = -1;
        this.u2 = -1;
        this.v2 = -1L;
        this.w2 = false;
        this.x2 = true;
        this.y2 = new Rect();
        this.z2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.E2 = new on0(0, new i24(this, (byte) 3), f73Var, 380L, true);
        this.R2 = new h24(this, (byte) 1);
        this.S2 = false;
        this.v0 = z5;
        this.Z1 = eVar;
        this.d2 = z;
        this.a2 = cybVar;
        this.j2 = z7;
        l55 l55Var2 = new l55();
        this.m2 = l55Var2;
        l55Var2.a(y(gyb.X5));
        if (z6) {
            s(true);
        }
        hp2.o(y(gyb.Fl), 30);
        int M = bm.M(50.0f);
        this.c1 = M;
        this.e0 = z4;
        if (z7) {
            y = t(0.4f);
            y2 = t(0.8f);
        } else {
            y = y(gyb.Df);
            y2 = y(gyb.Af);
        }
        vxb S = gyb.S(context, R.drawable.smiles_tab_smiles, y, y2);
        if (z7) {
            y3 = t(0.4f);
            y4 = t(0.8f);
        } else {
            y3 = y(gyb.Df);
            y4 = y(gyb.Af);
        }
        vxb S2 = gyb.S(context, R.drawable.smiles_tab_gif, y3, y4);
        if (z7) {
            y5 = t(0.4f);
            y6 = t(0.8f);
        } else {
            y5 = y(gyb.Df);
            y6 = y(gyb.Af);
        }
        this.Y0 = new Drawable[]{S, S2, gyb.S(context, R.drawable.smiles_tab_stickers, y5, y6)};
        if (z7) {
            y7 = t(0.4f);
            y8 = t(0.8f);
        } else {
            y7 = y(gyb.yf);
            y8 = y(gyb.Af);
        }
        vxb S3 = gyb.S(context, R.drawable.msg_emoji_recent, y7, y8);
        if (z7) {
            y9 = t(0.4f);
            y10 = t(0.8f);
        } else {
            y9 = y(gyb.yf);
            y10 = y(gyb.Af);
        }
        vxb S4 = gyb.S(context, R.drawable.emoji_tabs_faves, y9, y10);
        if (z7) {
            y11 = t(0.4f);
            y12 = t(0.8f);
        } else {
            y11 = y(gyb.yf);
            y12 = y(gyb.Af);
        }
        vxb S5 = gyb.S(context, R.drawable.emoji_tabs_new3, y11, y12);
        if (z7) {
            y13 = t(0.4f);
            y14 = t(0.8f);
        } else {
            y13 = y(gyb.yf);
            y14 = y(gyb.Af);
        }
        vxb S6 = gyb.S(context, R.drawable.emoji_tabs_new1, y13, y14);
        this.b2 = S6;
        int i4 = gyb.Cf;
        vxb S7 = gyb.S(context, R.drawable.emoji_tabs_new2, y(i4), y(i4));
        this.c2 = S7;
        this.Z0 = new Drawable[]{S3, S4, S5, new LayerDrawable(new Drawable[]{S6, S7})};
        if (z7) {
            y15 = t(0.4f);
            y16 = t(0.8f);
        } else {
            y15 = y(gyb.yf);
            y16 = y(gyb.Af);
        }
        vxb S8 = gyb.S(context, R.drawable.msg_emoji_recent, y15, y16);
        if (z7) {
            y17 = t(0.4f);
            y18 = t(0.8f);
        } else {
            y17 = y(gyb.yf);
            y18 = y(gyb.Af);
        }
        this.a1 = new Drawable[]{S8, gyb.S(context, R.drawable.stickers_gifs_trending, y17, y18)};
        this.b1 = new String[]{ki6.M0(2131751154, null), ki6.M0(2131751153, null), ki6.M0(2131751152, null), ki6.M0(2131751151, null), ki6.M0(2131751150, null), ki6.M0(2131751149, null), ki6.M0(2131751148, null), ki6.M0(2131751147, null)};
        this.K1 = chatFull;
        Paint paint = new Paint(1);
        this.t1 = paint;
        paint.setColor(y(gyb.Mf));
        float M2 = bm.M(6.0f);
        sj sjVar = lsc.a;
        this.N1 = new dw9(M2);
        p34 p34Var2 = new p34(this, context);
        this.K = p34Var2;
        l54 l54Var = new l54();
        l54Var.a = (byte) 0;
        l54Var.b = p34Var2;
        arrayList2.add(l54Var);
        if (z) {
            sy6.d0(i3).D(5);
            sy6.d0(i3).y();
            this.f2 = new PorterDuffColorFilter(y(gyb.xi), PorterDuff.Mode.SRC_IN);
        }
        c44 c44Var = new c44(this, context);
        this.Q = c44Var;
        o45Var2.b(c44Var);
        ve3 ve3Var = new ve3();
        ve3Var.c = (short) 220;
        ve3Var.e = (short) 220;
        ve3Var.f = (short) 160;
        ve3Var.g = (short) 160;
        ve3Var.i = f73.g;
        c44Var.setItemAnimator(ve3Var);
        final byte b = 0;
        c44Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: j24
            public final /* synthetic */ p54 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b2 = b;
                p54 p54Var = this.b;
                switch (b2) {
                    case 0:
                        iz2 e = iz2.e();
                        c44 c44Var2 = p54Var.Q;
                        p54Var.getMeasuredHeight();
                        return e.i(motionEvent, c44Var2, null, p54Var.h2, cybVar);
                    case 1:
                        return iz2.e().i(motionEvent, p54Var.i0, p54Var.n0, p54Var.h2, cybVar);
                    default:
                        iz2 e2 = iz2.e();
                        x24 x24Var = p54Var.E0;
                        p54Var.getMeasuredHeight();
                        return e2.i(motionEvent, x24Var, p54Var.B0, p54Var.h2, cybVar);
                }
            }
        });
        c44Var.setOnItemLongClickListener(new i24(this, (byte) 1));
        c44Var.setInstantClick(true);
        q34 q34Var = new q34(this);
        this.R = q34Var;
        c44Var.setLayoutManager(q34Var);
        c44Var.setTopGlowOffset(bm.M(38.0f));
        c44Var.setBottomGlowOffset(bm.M(36.0f));
        c44Var.setPadding(bm.M(5.0f), bm.M(36.0f), bm.M(5.0f), bm.M(44.0f));
        int i5 = gyb.tf;
        izb.l(c44Var, 21, i5, cybVar);
        c44Var.setItemSelectorColorProvider(new wu3((byte) 8));
        c44Var.setClipToPadding(false);
        q34Var.O = new r34(this);
        z34 z34Var3 = new z34(this);
        this.S = z34Var3;
        c44Var.setAdapter(z34Var3);
        c44Var.i(new ks(this, (byte) 5));
        this.T = new p44(this, context);
        p34Var2.addView(c44Var, l3f.c(-1.0f, -1));
        n27 n27Var = new n27(c44Var, q34Var);
        this.c0 = n27Var;
        n27Var.i = new s34(this);
        c44Var.setOnScrollListener(new t34(this));
        if (eVar != null) {
            h24Var = new h24(this, (byte) 2);
            i = -1;
            p34Var = p34Var2;
            z9 = z7;
            context2 = context;
            cybVar2 = cybVar;
            l55Var = l55Var2;
            arrayList = arrayList2;
            o45Var = o45Var2;
            z34Var = z34Var3;
            i2 = i4;
            z8 = z;
        } else {
            h24Var = null;
            z8 = z;
            i = -1;
            p34Var = p34Var2;
            z9 = z7;
            context2 = context;
            cybVar2 = cybVar;
            l55Var = l55Var2;
            arrayList = arrayList2;
            o45Var = o45Var2;
            z34Var = z34Var3;
            i2 = i4;
        }
        u34 u34Var = new u34(this, context2, cybVar2, z8, h24Var, z9);
        this.J = u34Var;
        if (z4) {
            p24 p24Var = new p24(this, context2);
            this.W = p24Var;
            p34Var.addView(p24Var, new FrameLayout.LayoutParams(i, bm.h1() + M));
            p24Var.d.setOnFocusChangeListener(new q24(this));
            zs4 zs4Var = new zs4(context2, cybVar2);
            this.V = zs4Var;
            zs4Var.setVisibility(8);
            final byte b2 = 0;
            zs4Var.setOnBackClickListener(new View.OnClickListener(this) { // from class: k24
                public final /* synthetic */ p54 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    p54 p54Var = this.b;
                    switch (b3) {
                        case 0:
                            p44 p44Var = p54Var.T;
                            k44 k44Var = p44Var.c;
                            int childCount = k44Var.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                ((ys4) k44Var.getChildAt(i6)).a(false, true);
                            }
                            p44Var.d = 0L;
                            p44Var.G.b.a(false, true);
                            p44Var.f();
                            break;
                        case 1:
                            k54 k54Var = p54Var.A0;
                            k44 k44Var2 = k54Var.c;
                            int childCount2 = k44Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((ys4) k44Var2.getChildAt(i7)).a(false, true);
                            }
                            k54Var.d = 0L;
                            k54Var.R.a.a(false, true);
                            k54Var.f();
                            break;
                        case 2:
                            q44 q44Var = p54Var.u1;
                            if (q44Var != null) {
                                q44Var.v();
                                break;
                            }
                            break;
                        default:
                            int currentItem = p54Var.h.getCurrentItem();
                            d54 d54Var = currentItem == 0 ? p54Var.W : currentItem == 1 ? p54Var.p0 : p54Var.H0;
                            if (d54Var != null) {
                                b54 b54Var = d54Var.d;
                                b54Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                b54Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                b54Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                break;
                            }
                            break;
                    }
                }
            });
            p34Var.addView(zs4Var, new FrameLayout.LayoutParams(i, M));
        }
        if (Color.alpha(y(i5)) >= 255) {
            izb.h(i5, cybVar2, u34Var);
        }
        z34Var.G(true);
        u34Var.p(getEmojipacks());
        p34Var.addView(u34Var, l3f.c(36.0f, i));
        View view = new View(context2);
        this.P = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i6 = gyb.wf;
        izb.h(i6, cybVar2, view);
        z34 z34Var4 = z34Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, bm.h1(), 51);
        layoutParams.topMargin = bm.M(36.0f);
        p34Var.addView(view, layoutParams);
        xs4 xs4Var = new xs4(context2, cybVar2);
        this.M = xs4Var;
        p7a p7aVar = new p7a(context2, cybVar2, (byte) 16);
        this.L = p7aVar;
        p7aVar.setVisibility(8);
        p7aVar.addView(xs4Var, l3f.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        p34Var.addView(p7aVar, l3f.e(i, -2, 80));
        if (z2) {
            w3a w3aVar = w3a.b;
            if (z3) {
                r24 r24Var = new r24(this, context2);
                this.h0 = r24Var;
                l54 l54Var2 = new l54();
                l54Var2.a = (byte) 1;
                l54Var2.b = r24Var;
                arrayList.add(l54Var2);
                s24 s24Var = new s24(this, context2);
                this.i0 = s24Var;
                o45Var.b(s24Var);
                s24Var.setClipToPadding(false);
                v44 v44Var = new v44(this);
                this.j0 = v44Var;
                s24Var.setLayoutManager(v44Var);
                s24Var.i(new t24(this));
                s24Var.setPadding(0, M, 0, bm.M(44.0f) + this.q2);
                ((wva) s24Var.getItemAnimator()).m = false;
                u44 u44Var = new u44(this, context2, true, ConnectionsManager.DEFAULT_DATACENTER_ID);
                this.o0 = u44Var;
                s24Var.setAdapter(u44Var);
                this.k0 = new u44(this, context2, false, 0);
                s24Var.setOnScrollListener(new o54(this, 2));
                final byte b3 = 1;
                s24Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: j24
                    public final /* synthetic */ p54 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b22 = b3;
                        p54 p54Var = this.b;
                        switch (b22) {
                            case 0:
                                iz2 e = iz2.e();
                                c44 c44Var2 = p54Var.Q;
                                p54Var.getMeasuredHeight();
                                return e.i(motionEvent, c44Var2, null, p54Var.h2, cybVar2);
                            case 1:
                                return iz2.e().i(motionEvent, p54Var.i0, p54Var.n0, p54Var.h2, cybVar2);
                            default:
                                iz2 e2 = iz2.e();
                                x24 x24Var = p54Var.E0;
                                p54Var.getMeasuredHeight();
                                return e2.i(motionEvent, x24Var, p54Var.B0, p54Var.h2, cybVar2);
                        }
                    }
                });
                final byte b4 = 0;
                ?? r6 = new uf9(this) { // from class: l24
                    public final /* synthetic */ p54 b;

                    {
                        this.b = this;
                    }

                    @Override // uf9
                    public final void c(int i7, View view2) {
                        byte b5 = b4;
                        p54 p54Var = this.b;
                        switch (b5) {
                            case 0:
                                s24 s24Var2 = p54Var.i0;
                                u44 u44Var2 = p54Var.k0;
                                u44 u44Var3 = p54Var.o0;
                                if (p54Var.u1 != null) {
                                    u44Var3.getClass();
                                    ArrayList arrayList3 = u44Var3.y;
                                    if (s24Var2.getAdapter() != u44Var3) {
                                        if (s24Var2.getAdapter() == u44Var2 && i7 >= 0 && i7 < u44Var2.y.size()) {
                                            p54Var.u1.u(view2, u44Var2.y.get(i7), u44Var2.x, u44Var2.n, true, 0, 0);
                                            p54Var.X();
                                            break;
                                        }
                                    } else if (i7 >= 0) {
                                        int i8 = u44Var3.I;
                                        if (i7 >= i8) {
                                            int i9 = i8 > 0 ? (i7 - i8) - 1 : i7;
                                            if (i9 >= 0 && i9 < arrayList3.size()) {
                                                p54Var.u1.u(view2, arrayList3.get(i9), null, u44Var3.n, true, 0, 0);
                                                break;
                                            }
                                        } else {
                                            p54Var.u1.u(view2, p54Var.j1.get(i7), null, "gif", true, 0, 0);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                lg9 adapter = p54Var.E0.getAdapter();
                                k54 k54Var = p54Var.A0;
                                String str = adapter == k54Var ? k54Var.O : null;
                                if (view2 instanceof xcb) {
                                    xcb xcbVar = (xcb) view2;
                                    if (xcbVar.getSticker() != null && db7.Y3(xcbVar.getSticker()) && !ilc.h(k5.a(p54Var.d1).a).p()) {
                                        iz2.e().n(xcbVar);
                                        break;
                                    } else {
                                        iz2.e().k();
                                        if (!xcbVar.r) {
                                            xcbVar.r = true;
                                            xcbVar.n = 0.5f;
                                            xcbVar.y = 0L;
                                            wcb wcbVar = xcbVar.a;
                                            wcbVar.setAlpha(0.5f * xcbVar.I);
                                            wcbVar.invalidate();
                                            xcbVar.s = System.currentTimeMillis();
                                            xcbVar.invalidate();
                                            p54Var.u1.x(xcbVar, xcbVar.getSticker(), str, xcbVar.getParentObject(), xcbVar.getSendAnimationData(), true, 0);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                };
                this.n0 = r6;
                s24Var.setOnItemClickListener((uf9) r6);
                r24Var.addView(s24Var, l3f.c(-1.0f, -1));
                u24 u24Var = new u24(this, context2);
                this.p0 = u24Var;
                r24Var.addView(u24Var, new FrameLayout.LayoutParams(-1, bm.h1() + M));
                x34 x34Var = new x34(this, context2, cybVar2);
                this.q0 = x34Var;
                x34Var.setType(w3aVar);
                x34Var.setUnderlineHeight(bm.h1());
                x34Var.setIndicatorColor(y(i2));
                x34Var.setUnderlineColor(y(i6));
                izb.h(i5, cybVar2, x34Var);
                W();
                x34Var.setDelegate(new i24(this, (byte) 2));
                u44Var.F("", "", true, true, true);
            }
            v24 v24Var = new v24(this, context2, z5);
            this.y0 = v24Var;
            sy6.d0(i3).D(0);
            sy6.d0(i3).z();
            x24 x24Var = new x24(this, context2);
            this.E0 = x24Var;
            o45Var.b(x24Var);
            y24 y24Var = new y24(this);
            this.F0 = y24Var;
            x24Var.setLayoutManager(y24Var);
            y24Var.O = new z24(this);
            x24Var.setPadding(0, bm.M(36.0f), 0, bm.M(44.0f));
            x24Var.setClipToPadding(false);
            l54 l54Var3 = new l54();
            final byte b5 = 2;
            l54Var3.a = (byte) 2;
            l54Var3.b = v24Var;
            arrayList.add(l54Var3);
            this.A0 = new k54(this, context2);
            h54 h54Var = new h54(this, context2);
            this.z0 = h54Var;
            x24Var.setAdapter(h54Var);
            x24Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: j24
                public final /* synthetic */ p54 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b22 = b5;
                    p54 p54Var = this.b;
                    switch (b22) {
                        case 0:
                            iz2 e = iz2.e();
                            c44 c44Var2 = p54Var.Q;
                            p54Var.getMeasuredHeight();
                            return e.i(motionEvent, c44Var2, null, p54Var.h2, cybVar2);
                        case 1:
                            return iz2.e().i(motionEvent, p54Var.i0, p54Var.n0, p54Var.h2, cybVar2);
                        default:
                            iz2 e2 = iz2.e();
                            x24 x24Var2 = p54Var.E0;
                            p54Var.getMeasuredHeight();
                            return e2.i(motionEvent, x24Var2, p54Var.B0, p54Var.h2, cybVar2);
                    }
                }
            });
            final byte b6 = 1;
            ?? r4 = new uf9(this) { // from class: l24
                public final /* synthetic */ p54 b;

                {
                    this.b = this;
                }

                @Override // uf9
                public final void c(int i7, View view2) {
                    byte b52 = b6;
                    p54 p54Var = this.b;
                    switch (b52) {
                        case 0:
                            s24 s24Var2 = p54Var.i0;
                            u44 u44Var2 = p54Var.k0;
                            u44 u44Var3 = p54Var.o0;
                            if (p54Var.u1 != null) {
                                u44Var3.getClass();
                                ArrayList arrayList3 = u44Var3.y;
                                if (s24Var2.getAdapter() != u44Var3) {
                                    if (s24Var2.getAdapter() == u44Var2 && i7 >= 0 && i7 < u44Var2.y.size()) {
                                        p54Var.u1.u(view2, u44Var2.y.get(i7), u44Var2.x, u44Var2.n, true, 0, 0);
                                        p54Var.X();
                                        break;
                                    }
                                } else if (i7 >= 0) {
                                    int i8 = u44Var3.I;
                                    if (i7 >= i8) {
                                        int i9 = i8 > 0 ? (i7 - i8) - 1 : i7;
                                        if (i9 >= 0 && i9 < arrayList3.size()) {
                                            p54Var.u1.u(view2, arrayList3.get(i9), null, u44Var3.n, true, 0, 0);
                                            break;
                                        }
                                    } else {
                                        p54Var.u1.u(view2, p54Var.j1.get(i7), null, "gif", true, 0, 0);
                                        break;
                                    }
                                }
                            }
                            break;
                        default:
                            lg9 adapter = p54Var.E0.getAdapter();
                            k54 k54Var = p54Var.A0;
                            String str = adapter == k54Var ? k54Var.O : null;
                            if (view2 instanceof xcb) {
                                xcb xcbVar = (xcb) view2;
                                if (xcbVar.getSticker() != null && db7.Y3(xcbVar.getSticker()) && !ilc.h(k5.a(p54Var.d1).a).p()) {
                                    iz2.e().n(xcbVar);
                                    break;
                                } else {
                                    iz2.e().k();
                                    if (!xcbVar.r) {
                                        xcbVar.r = true;
                                        xcbVar.n = 0.5f;
                                        xcbVar.y = 0L;
                                        wcb wcbVar = xcbVar.a;
                                        wcbVar.setAlpha(0.5f * xcbVar.I);
                                        wcbVar.invalidate();
                                        xcbVar.s = System.currentTimeMillis();
                                        xcbVar.invalidate();
                                        p54Var.u1.x(xcbVar, xcbVar.getSticker(), str, xcbVar.getParentObject(), xcbVar.getSendAnimationData(), true, 0);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            };
            this.B0 = r4;
            x24Var.setOnItemClickListener((uf9) r4);
            izb.l(x24Var, 21, i5, cybVar2);
            v24Var.addView(x24Var);
            this.b0 = new n27(x24Var, y24Var);
            b34 b34Var = new b34(this, context2);
            this.H0 = b34Var;
            v24Var.addView(b34Var, new FrameLayout.LayoutParams(-1, bm.h1() + M));
            zs4 zs4Var2 = new zs4(context2, cybVar2);
            this.I0 = zs4Var2;
            zs4Var2.setVisibility(8);
            final byte b7 = 1;
            zs4Var2.setOnBackClickListener(new View.OnClickListener(this) { // from class: k24
                public final /* synthetic */ p54 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b32 = b7;
                    p54 p54Var = this.b;
                    switch (b32) {
                        case 0:
                            p44 p44Var = p54Var.T;
                            k44 k44Var = p44Var.c;
                            int childCount = k44Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((ys4) k44Var.getChildAt(i62)).a(false, true);
                            }
                            p44Var.d = 0L;
                            p44Var.G.b.a(false, true);
                            p44Var.f();
                            break;
                        case 1:
                            k54 k54Var = p54Var.A0;
                            k44 k44Var2 = k54Var.c;
                            int childCount2 = k44Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((ys4) k44Var2.getChildAt(i7)).a(false, true);
                            }
                            k54Var.d = 0L;
                            k54Var.R.a.a(false, true);
                            k54Var.f();
                            break;
                        case 2:
                            q44 q44Var = p54Var.u1;
                            if (q44Var != null) {
                                q44Var.v();
                                break;
                            }
                            break;
                        default:
                            int currentItem = p54Var.h.getCurrentItem();
                            d54 d54Var = currentItem == 0 ? p54Var.W : currentItem == 1 ? p54Var.p0 : p54Var.H0;
                            if (d54Var != null) {
                                b54 b54Var = d54Var.d;
                                b54Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                b54Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                b54Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                break;
                            }
                            break;
                    }
                }
            });
            v24Var.addView(zs4Var2, new FrameLayout.LayoutParams(-1, M));
            z10 = z5;
            c34 c34Var = new c34(this, context2, cybVar2, eVar, z10);
            this.C0 = c34Var;
            c34Var.setDragEnabled(true);
            c34Var.setWillNotDraw(false);
            c34Var.setType(w3aVar);
            c34Var.setUnderlineHeight(x24Var.canScrollVertically(-1) ? bm.h1() : 0);
            c34Var.setIndicatorColor(y(i2));
            c34Var.setUnderlineColor(y(i6));
            if (viewGroup == null || !z10) {
                v24Var.addView(c34Var, l3f.e(-1, 36, 51));
            } else {
                d34 d34Var = new d34(this, context2);
                this.D0 = d34Var;
                d34Var.addView(c34Var, l3f.e(-1, 36, 51));
                viewGroup.addView(d34Var, l3f.c(-2.0f, -1));
            }
            Y(true);
            c34Var.setDelegate(new i24(this, (byte) 4));
            x24Var.setOnScrollListener(new o54(this, 0));
            xs4 xs4Var2 = new xs4(context2, cybVar2);
            this.O = xs4Var2;
            p7a p7aVar2 = new p7a(context2, cybVar2, (byte) 16);
            this.N = p7aVar2;
            p7aVar2.setVisibility(8);
            p7aVar2.addView(xs4Var2, l3f.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            v24Var.addView(p7aVar2, l3f.e(-1, -2, 80));
        } else {
            z10 = z5;
        }
        this.e.clear();
        this.e.addAll(this.d);
        e34 e34Var = new e34(this, context2);
        this.h = e34Var;
        e34Var.b(new h45(o45Var, e34Var));
        e34Var.setOverScrollMode(2);
        j44 j44Var = new j44(this);
        this.M0 = j44Var;
        e34Var.setAdapter(j44Var);
        f34 f34Var = new f34(this, context2);
        this.y = f34Var;
        f34Var.setHapticFeedbackEnabled(true);
        f34Var.setImageResource(R.drawable.smiles_tab_clear);
        int t = z7 ? t(0.6f) : y(gyb.Df);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f34Var.setColorFilter(new PorterDuffColorFilter(t, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        f34Var.setScaleType(scaleType);
        f34Var.setContentDescription(ki6.M0(2131754916, null));
        f34Var.setFocusable(true);
        f34Var.setOnClickListener(new g34());
        v9f.a(f34Var);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, l3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (bm.h1() / bm.p) + 40.0f));
        } else {
            addView(frameLayout, l3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.s = frameLayout2;
        addView(frameLayout2, l3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n = frameLayout3;
        View view2 = new View(context2);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, bm.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, l3f.e(-1, 48, 80));
            frameLayout3.addView(f34Var, l3f.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context2);
                this.E = imageView;
                imageView.setImageResource(R.drawable.smiles_tab_settings);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : y(gyb.Df), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(ki6.M0(2131745129, null));
                v9f.a(imageView);
                frameLayout3.addView(imageView, l3f.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                final byte b8 = 2;
                imageView.setOnClickListener(new View.OnClickListener(this) { // from class: k24
                    public final /* synthetic */ p54 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b32 = b8;
                        p54 p54Var = this.b;
                        switch (b32) {
                            case 0:
                                p44 p44Var = p54Var.T;
                                k44 k44Var = p44Var.c;
                                int childCount = k44Var.getChildCount();
                                for (int i62 = 0; i62 < childCount; i62++) {
                                    ((ys4) k44Var.getChildAt(i62)).a(false, true);
                                }
                                p44Var.d = 0L;
                                p44Var.G.b.a(false, true);
                                p44Var.f();
                                break;
                            case 1:
                                k54 k54Var = p54Var.A0;
                                k44 k44Var2 = k54Var.c;
                                int childCount2 = k44Var2.getChildCount();
                                for (int i7 = 0; i7 < childCount2; i7++) {
                                    ((ys4) k44Var2.getChildAt(i7)).a(false, true);
                                }
                                k54Var.d = 0L;
                                k54Var.R.a.a(false, true);
                                k54Var.f();
                                break;
                            case 2:
                                q44 q44Var = p54Var.u1;
                                if (q44Var != null) {
                                    q44Var.v();
                                    break;
                                }
                                break;
                            default:
                                int currentItem = p54Var.h.getCurrentItem();
                                d54 d54Var = currentItem == 0 ? p54Var.W : currentItem == 1 ? p54Var.p0 : p54Var.H0;
                                if (d54Var != null) {
                                    b54 b54Var = d54Var.d;
                                    b54Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    b54Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    b54Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
            n38 n38Var = new n38(context2, cybVar2);
            this.x = n38Var;
            n38Var.setViewPager(e34Var);
            n38Var.setShouldExpand(false);
            n38Var.setIndicatorHeight(bm.M(3.0f));
            n38Var.setIndicatorColor(hp2.o(y(gyb.Af), 20));
            n38Var.setUnderlineHeight(0);
            n38Var.setTabPaddingLeftRight(bm.M(11.0f));
            n38Var.setPadding(bm.M(4.0f), bm.M(11.0f), bm.M(4.0f), bm.M(11.0f));
            frameLayout3.addView(n38Var, l3f.e(-2, 48, 81));
            n38Var.setOnPageChangeListener(new h34(this, z10));
            ImageView imageView2 = new ImageView(context2);
            this.F = imageView2;
            imageView2.setImageResource(R.drawable.smiles_tab_search);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : y(gyb.Df), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(ki6.M0(2131745476, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, l3f.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            final byte b9 = 3;
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: k24
                public final /* synthetic */ p54 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view22) {
                    byte b32 = b9;
                    p54 p54Var = this.b;
                    switch (b32) {
                        case 0:
                            p44 p44Var = p54Var.T;
                            k44 k44Var = p44Var.c;
                            int childCount = k44Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((ys4) k44Var.getChildAt(i62)).a(false, true);
                            }
                            p44Var.d = 0L;
                            p44Var.G.b.a(false, true);
                            p44Var.f();
                            break;
                        case 1:
                            k54 k54Var = p54Var.A0;
                            k44 k44Var2 = k54Var.c;
                            int childCount2 = k44Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((ys4) k44Var2.getChildAt(i7)).a(false, true);
                            }
                            k54Var.d = 0L;
                            k54Var.R.a.a(false, true);
                            k54Var.f();
                            break;
                        case 2:
                            q44 q44Var = p54Var.u1;
                            if (q44Var != null) {
                                q44Var.v();
                                break;
                            }
                            break;
                        default:
                            int currentItem = p54Var.h.getCurrentItem();
                            d54 d54Var = currentItem == 0 ? p54Var.W : currentItem == 1 ? p54Var.p0 : p54Var.H0;
                            if (d54Var != null) {
                                b54 b54Var = d54Var.d;
                                b54Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                b54Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                b54Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            addView(frameLayout3, l3f.d(56, 48.0f, (ki6.a0 ? 3 : 5) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            zv9 f0 = gyb.f0(bm.M(56.0f), y(i5), y(i5));
            v9f.a(f34Var);
            f34Var.setPadding(0, 0, bm.M(2.0f), 0);
            f34Var.setBackground(f0);
            f34Var.setContentDescription(ki6.M0(2131754916, null));
            f34Var.setFocusable(true);
            frameLayout3.addView(f34Var, l3f.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(e34Var, 0, l3f.e(-1, -1, 51));
        ac acVar = new ac(context2, (byte) 18);
        this.O0 = acVar;
        int M3 = bm.M(6.0f);
        int i7 = gyb.bg;
        ShapeDrawable Y = gyb.Y(M3, y(i7));
        ezb M4 = izb.M(i7);
        acVar.setBackground(Y);
        izb.j(acVar, Y, M4, null, cybVar2);
        izb.X(acVar, gyb.ag, cybVar2);
        acVar.setPadding(bm.M(12.0f), bm.M(7.0f), bm.M(12.0f), bm.M(7.0f));
        acVar.setGravity(16);
        acVar.setTextSize(1, 14.0f);
        acVar.setVisibility(4);
        addView(acVar, l3f.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.D1 = bm.M(bm.R1() ? 40.0f : 32.0f);
        Field field = d04.f;
        d04 d04Var = new d04(new c04(context2, cybVar2));
        Field field2 = d04.f;
        if (field2 == null) {
            try {
                field2 = PopupWindow.class.getDeclaredField("mOnScrollChangedListener");
                try {
                    field2.setAccessible(true);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                field2 = null;
            }
            d04.f = field2;
        }
        if (field2 != null) {
            try {
                d04Var.a = (ViewTreeObserver.OnScrollChangedListener) field2.get(d04Var);
                d04.f.set(d04Var, d04.g);
            } catch (Exception unused3) {
                d04Var.a = null;
            }
        }
        this.C1 = d04Var;
        d04Var.c.setOnSelectionUpdateListener(new la2(this, (byte) 24));
        this.B1 = oj7.d1().getInt("selected_page", 0);
        HashMap hashMap = ry3.h;
        if (!ry3.k) {
            ry3.k = true;
            SharedPreferences d1 = oj7.d1();
            try {
                hashMap.clear();
                if (d1.contains("emojis")) {
                    String string = d1.getString("emojis", "");
                    if (string != null && string.length() > 0) {
                        String[] split = string.split(",");
                        int length = split.length;
                        int i8 = 0;
                        while (i8 < length) {
                            String[] split2 = split[i8].split("=");
                            long longValue = Utilities.A(split2[0]).longValue();
                            StringBuilder sb = new StringBuilder();
                            String[] strArr = split;
                            int i9 = length;
                            int i10 = 0;
                            while (i10 < 4) {
                                int i11 = i10;
                                sb.insert(0, (char) longValue);
                                longValue >>= 16;
                                if (longValue == 0) {
                                    break;
                                } else {
                                    i10 = i11 + 1;
                                }
                            }
                            if (sb.length() > 0) {
                                hashMap.put(sb.toString(), Utilities.z(split2[1]));
                            }
                            i8++;
                            split = strArr;
                            length = i9;
                        }
                    }
                    d1.edit().remove("emojis").commit();
                    ry3.s();
                } else {
                    String string2 = d1.getString("emojis2", "");
                    if (string2 != null && string2.length() > 0) {
                        for (String str : string2.split(",")) {
                            String[] split3 = str.split("=");
                            hashMap.put(split3[0], Utilities.z(split3[1]));
                        }
                    }
                }
                if (hashMap.isEmpty() && !d1.getBoolean("filled_default", false)) {
                    int i12 = 0;
                    while (true) {
                        String[] strArr2 = ry3.o;
                        if (i12 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i12], Integer.valueOf(strArr2.length - i12));
                        i12++;
                    }
                    d1.edit().putBoolean("filled_default", true).commit();
                    ry3.s();
                }
                ry3.t();
            } catch (Exception e) {
                cg4.g(e, true);
            }
            try {
                String string3 = d1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        ry3.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z12 = true;
                cg4.g(e2, true);
                z34Var2 = z34Var4;
                z11 = false;
            }
        }
        z34Var2 = z34Var4;
        z11 = false;
        z12 = true;
        z34Var2.F(z11);
        I(z12, z2, z3, z11);
        if (Build.VERSION.SDK_INT >= 31) {
            tt3 tt3Var = new tt3(z11);
            this.k2 = tt3Var;
            o45Var.a(tt3Var);
            p55 p55Var = new p55(null);
            p55Var.f = l55Var;
            p55Var.d = tt3Var;
            p55Var.e = -2;
            tm0Var = new tm0(p55Var, p55Var, p55Var);
            tm0Var.k = true;
            int M5 = bm.M(bf6.e(262144) ? 8.0f : 48.0f);
            tm0Var.d = M5;
            tm0Var.e = M5;
            tm0Var.j = o45Var;
        } else {
            l55 l55Var3 = l55Var;
            tm0Var = new tm0(l55Var3, l55Var3, l55Var3);
            tm0Var.j = o45Var;
            this.k2 = null;
        }
        this.l2 = new jc0(this, (byte) 5);
        setBlurredBackgroundDrawableFactory(tm0Var);
        o45Var.i(this);
        o45Var.a = new i24(this, (byte) 0);
    }

    public static String c(String str, String str2) {
        String str3;
        boolean z = true;
        if (zt2.c(str) != null) {
            if (zt2.c(str) == null) {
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
        if (ry3.b(str)) {
            str = zu2.l(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = zu2.l(2, 0, str);
        } else if (length <= 3 || str.charAt(str.length() - 3) != 8205) {
            str3 = null;
        } else {
            str3 = str.substring(str.length() - 3);
            str = zu2.l(3, 0, str);
        }
        String j = o40.j(str, str2);
        if (str3 != null) {
            j = j.concat(str3);
        }
        return z ? j.concat("\u200d➡") : j;
    }

    public static void f(int i, View view) {
        if (view == null) {
            return;
        }
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
    }

    public final void A() {
        s9d s9dVar = this.M2;
        if (s9dVar != null) {
            s9dVar.a();
            this.M2 = null;
        }
        s9d s9dVar2 = this.N2;
        if (s9dVar2 != null) {
            s9dVar2.a();
            this.N2 = null;
            this.O2 = false;
        }
    }

    public final void B(boolean z, boolean z2) {
        c54 c54Var;
        int i = this.B1;
        if (i != 0 && this.x1) {
            this.B1 = 0;
            i = 0;
        }
        if (i == 0 && this.w1) {
            this.B1 = 1;
            i = 1;
        }
        e34 e34Var = this.h;
        if (i == 0 || z || this.e.size() == 1) {
            L(true, false);
            Q(false, false);
            if (e34Var.getCurrentItem() != 0) {
                e34Var.x(0, !z);
            }
            if (z2) {
                bm.g3(new h24(this, (byte) 3), 350L);
            }
        } else {
            int i2 = this.B1;
            if (i2 == 1) {
                L(false, false);
                Q(this.v0 || this.w0, false);
                if (e34Var.getCurrentItem() != 2) {
                    e34Var.x(2, false);
                }
                c34 c34Var = this.C0;
                if (c34Var != null) {
                    this.T0 = true;
                    int i3 = this.H1;
                    if (i3 >= 0) {
                        c34Var.m(i3);
                    } else {
                        int i4 = this.G1;
                        if (i4 >= 0) {
                            c34Var.m(i4);
                        } else {
                            c34Var.m(this.F1);
                        }
                    }
                    this.T0 = false;
                    this.F0.g1(0, 0);
                }
            } else if (i2 == 2) {
                L(false, false);
                Q(false, false);
                if (e34Var.getCurrentItem() != 1) {
                    e34Var.x(1, false);
                }
                x34 x34Var = this.q0;
                if (x34Var != null) {
                    x34Var.m(0);
                }
                u24 u24Var = this.p0;
                if (u24Var != null && (c54Var = u24Var.r) != null) {
                    c54Var.P1(null);
                }
            }
        }
        M(true);
    }

    public final void C() {
        h54 h54Var = this.z0;
        if (h54Var != null) {
            h54Var.f();
        }
        k54 k54Var = this.A0;
        if (k54Var != null) {
            k54Var.f();
        }
        if (iz2.e().E) {
            iz2.e().b();
        }
        iz2.e().k();
    }

    public final void D(int i) {
        q44 q44Var = this.u1;
        if ((q44Var == null || !q44Var.z()) && i != 0) {
            HorizontalScrollView x = x(i);
            this.R0[i] = 0;
            x.setTranslationY(0.0f);
        }
    }

    public final void F(int i, int i2) {
        q34 q34Var = this.R;
        View m = q34Var.m(i);
        int K0 = q34Var.K0();
        if ((m == null && Math.abs(i - K0) > q34Var.J * 9.0f) || !joa.c()) {
            r3 = q34Var.K0() < i ? (byte) 0 : (byte) 1;
            n27 n27Var = this.c0;
            n27Var.b = r3;
            n27Var.d(i, i2, false, false);
            return;
        }
        this.K0 = true;
        dz3 dz3Var = new dz3(r3, this.Q.getContext(), this);
        dz3Var.a = i;
        dz3Var.p = i2;
        q34Var.v0(dz3Var);
    }

    public final void G(int i, int i2) {
        y24 y24Var = this.F0;
        View m = y24Var.m(i);
        int K0 = y24Var.K0();
        if (m != null || Math.abs(i - K0) <= 40) {
            this.K0 = true;
            this.E0.D0(i);
        } else {
            int i3 = y24Var.K0() < i ? 0 : 1;
            n27 n27Var = this.b0;
            n27Var.b = i3;
            n27Var.d(i, i2, false, false);
        }
    }

    public final void H(y44 y44Var, String str) {
        String str2;
        q44 q44Var;
        if (y44Var != null) {
            if (y44Var.getSpan() == null) {
                this.D2 = SystemClock.elapsedRealtime();
                M(true);
                String str3 = str != null ? str : (String) y44Var.getTag();
                new SpannableStringBuilder().append((CharSequence) str3);
                if (str != null) {
                    q44 q44Var2 = this.u1;
                    if (q44Var2 != null) {
                        q44Var2.m(ry3.c(str));
                        return;
                    }
                    return;
                }
                if (!y44Var.c && (str2 = (String) ry3.j.get(str3)) != null) {
                    str3 = c(str3, str2);
                }
                d(str3);
                q44 q44Var3 = this.u1;
                if (q44Var3 != null) {
                    q44Var3.m(ry3.c(str3));
                    return;
                }
                return;
            }
            if (this.u1 != null) {
                long j = y44Var.getSpan().documentId;
                TLRPC.Document document = y44Var.getSpan().document;
                d44 d44Var = y44Var.e;
                boolean z = d44Var != null && d44Var.i;
                if (document == null) {
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.r1;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        d44 d44Var2 = (d44) arrayList.get(i);
                        int i2 = 0;
                        while (true) {
                            ArrayList arrayList2 = d44Var2.c;
                            if (arrayList2 != null && i2 < arrayList2.size()) {
                                if (((TLRPC.Document) d44Var2.c.get(i2)).id == j) {
                                    document = (TLRPC.Document) d44Var2.c.get(i2);
                                    break;
                                }
                                i2++;
                            }
                        }
                        i++;
                    }
                }
                int i3 = this.d1;
                if (document == null) {
                    document = qm.e(i3, j);
                }
                String U = document != null ? db7.U(document) : null;
                if (db7.o3(document) || ilc.h(i3).p() || (((q44Var = this.u1) != null && q44Var.h()) || this.V0 || z)) {
                    this.D2 = SystemClock.elapsedRealtime();
                    M(true);
                    d("animated_" + j);
                    this.u1.w(j, document, U, y44Var.c);
                    return;
                }
                M(false);
                e eVar = this.Z1;
                m41 b0 = eVar != null ? m41.b0(eVar) : new m41(this.r, this.a2);
                if (this.i2 || eVar == null) {
                    b0.r(document, bm.V2(ki6.M0(2131743422, null)), ki6.M0(2131746677, null), new h24(this, (byte) 4)).j();
                } else {
                    b0.K(R.raw.saved_messages, bm.V2(ki6.M0(2131743421, null)), ki6.M0(2131747459, null), new h24(this, (byte) 5)).j();
                }
                this.i2 = !this.i2;
            }
        }
    }

    public final void I(boolean z, boolean z2, boolean z3, boolean z4) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.d;
            if (i >= arrayList2.size()) {
                break;
            }
            if (((l54) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((l54) arrayList2.get(i));
            }
            if (((l54) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((l54) arrayList2.get(i));
            }
            if (((l54) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((l54) arrayList2.get(i));
            }
            i++;
        }
        n38 n38Var = this.x;
        if (n38Var != null) {
            bm.W3(n38Var, arrayList.size() > 1, 1.0f, true, z4);
        }
        e34 e34Var = this.h;
        if (e34Var != null) {
            e34Var.setAdapter(null);
            e34Var.setAdapter(this.M0);
            if (n38Var != null) {
                n38Var.setViewPager(e34Var);
            }
        }
    }

    public final void J(final xs4 xs4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        k54 k54Var;
        p44 p44Var;
        if (stickerSet != null) {
            if (!z || (p44Var = this.T) == null || p44Var.d == stickerSet.id) {
                if (z || (k54Var = this.A0) == null || k54Var.d == stickerSet.id) {
                    final boolean D0 = sy6.d0(this.d1).D0(stickerSet.id, true);
                    boolean z3 = stickerSet.masks;
                    if (D0) {
                        if (z3) {
                            G = ki6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                        } else {
                            boolean z4 = stickerSet.emojis;
                            int i = stickerSet.count;
                            G = z4 ? ki6.G(i, "RemoveManyEmojiCount", new Object[0]) : ki6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    } else if (z3) {
                        G = ki6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                    } else {
                        boolean z5 = stickerSet.emojis;
                        int i2 = stickerSet.count;
                        G = z5 ? ki6.G(i2, "AddManyEmojiCount", new Object[0]) : ki6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                    xs4Var.i(G, z2, true);
                    xs4Var.m0.a(!D0, z2);
                    xs4Var.setOnClickListener(new View.OnClickListener() { // from class: o24
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            p54 p54Var = p54.this;
                            sy6 d0 = sy6.d0(p54Var.d1);
                            Context context = p54Var.getContext();
                            int i3 = D0 ? 0 : 2;
                            e eVar = p54Var.Z1;
                            FrameLayout frameLayout = p54Var.s;
                            xs4 xs4Var2 = xs4Var;
                            TLObject tLObject2 = tLObject;
                            TLRPC.StickerSet stickerSet2 = stickerSet;
                            TLRPC.Document document2 = document;
                            boolean z6 = z;
                            d0.j2(context, tLObject2, document2, i3, eVar, frameLayout, false, true, new aga(p54Var, xs4Var2, tLObject2, stickerSet2, document2, z6), false);
                            p54Var.J(xs4Var2, tLObject2, stickerSet2, document2, z6, true);
                        }
                    });
                }
            }
        }
    }

    public final void K(long j, boolean z, boolean z2) {
        n38 n38Var = this.x;
        if (n38Var != null) {
            this.w1 = z;
            this.x1 = z2;
            if (z2 || z) {
                this.v1 = j;
            } else {
                this.v1 = 0L;
            }
            int i = z2 ? 2 : 0;
            LinearLayout linearLayout = n38Var.d;
            View childAt = i >= linearLayout.getChildCount() ? null : linearLayout.getChildAt(i);
            if (childAt != null) {
                childAt.setAlpha(this.v1 != 0 ? 0.15f : 1.0f);
                long j2 = this.v1;
                e34 e34Var = this.h;
                if (z2) {
                    if (j2 == 0 || e34Var.getCurrentItem() == 0) {
                        return;
                    }
                    L(true, true);
                    Q(false, true);
                    e34Var.x(0, false);
                    return;
                }
                if (j2 == 0 || e34Var.getCurrentItem() == 1) {
                    return;
                }
                L(false, true);
                Q(false, true);
                e34Var.x(1, false);
            }
        }
    }

    public final void L(boolean z, boolean z2) {
        f34 f34Var = this.y;
        Object tag = f34Var.getTag();
        if (z) {
            if (tag == null) {
                return;
            }
        } else if (tag != null) {
            return;
        }
        if (this.o2) {
            return;
        }
        AnimatorSet animatorSet = this.G;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.G = null;
        }
        f34Var.setTag(z ? null : 1);
        if (!z2) {
            f34Var.setAlpha(z ? 1.0f : 0.0f);
            f34Var.setScaleX(z ? 1.0f : 0.0f);
            f34Var.setScaleY(z ? 1.0f : 0.0f);
            f34Var.setVisibility(z ? (byte) 0 : (byte) 4);
            return;
        }
        if (z) {
            f34Var.setVisibility(0);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.G = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(f34Var, (Property<f34, Float>) View.ALPHA, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(f34Var, (Property<f34, Float>) View.SCALE_X, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(f34Var, (Property<f34, Float>) View.SCALE_Y, z ? 1.0f : 0.0f));
        this.G.setDuration(200L);
        this.G.setInterpolator(f73.g);
        this.G.addListener(new m34(this, z, r2));
        this.G.start();
    }

    public final void M(boolean z) {
        Integer num;
        this.I = 0.0f;
        q44 q44Var = this.u1;
        if (q44Var != null && q44Var.z()) {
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
        this.E2.a(z, true);
    }

    public final void N(boolean z, boolean z2) {
        View view = this.P;
        Object tag = view.getTag();
        if (z) {
            if (tag == null) {
                return;
            }
        } else if (tag != null) {
            return;
        }
        AnimatorSet animatorSet = this.a0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.a0 = null;
        }
        view.setTag(z ? null : 1);
        if (!z2) {
            view.setAlpha(z ? 1.0f : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a0 = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.a0.setDuration(200L);
        this.a0.setInterpolator(f73.g);
        this.a0.addListener(new zi2(this, (byte) 19));
        this.a0.start();
    }

    public final void O(boolean z) {
        for (int i = 0; i < 3; i++) {
            dc5 v = v(i);
            int K0 = v.K0();
            if (z) {
                if (K0 == 1 || K0 == 2) {
                    v.m0(0);
                    D(i);
                }
            } else if (K0 == 0) {
                v.g1(0, 0);
            }
        }
    }

    public final void P(boolean z, boolean z2, boolean z3) {
        float f;
        float translationY;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.Chat M0 = oj7.s1(this.d1).M0(Long.valueOf(this.v1));
        if (M0 != null) {
            byte b = 0;
            ac acVar = this.O0;
            if (z) {
                if (bf2.N(M0) || (tL_chatBannedRights = M0.default_banned_rights) == null || !(tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = M0.banned_rights;
                    if (tL_chatBannedRights2 == null) {
                        return;
                    }
                    if (!bm.E1(tL_chatBannedRights2)) {
                        if (z2) {
                            acVar.setText(ki6.a0("AttachPlainRestricted", null, 2131753929, ki6.v(M0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = M0.banned_rights;
                        if (z3) {
                            acVar.setText(ki6.a0("AttachGifRestricted", null, 2131753955, ki6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            acVar.setText(ki6.a0("AttachStickersRestricted", null, 2131753920, ki6.v(tL_chatBannedRights3.until_date)));
                        }
                    } else if (z2) {
                        acVar.setText(ki6.M0(2131753928, null));
                    } else if (z3) {
                        acVar.setText(ki6.M0(2131753954, null));
                    } else {
                        acVar.setText(ki6.M0(2131753919, null));
                    }
                } else {
                    e eVar = this.Z1;
                    if ((eVar instanceof gw1) && ((gw1) eVar).U4()) {
                        return;
                    }
                    if (z2) {
                        acVar.setText(ki6.M0(2131749284, null));
                    } else if (z3) {
                        acVar.setText(ki6.M0(2131749283, null));
                    } else {
                        acVar.setText(ki6.M0(2131749277, null));
                    }
                }
                acVar.setVisibility(0);
            }
            AnimatorSet animatorSet = this.P2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.P2 = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.P2 = animatorSet2;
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
                translationY = bm.M(12.0f);
            } else {
                translationY = acVar.getTranslationY();
                f2 = bm.M(12.0f);
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(acVar, (Property<ac, Float>) View.TRANSLATION_Y, translationY, f2));
            n24 n24Var = this.Q2;
            if (n24Var != null) {
                bm.r(n24Var);
            }
            if (z) {
                n24 n24Var2 = new n24(this, z2, z3, b);
                this.Q2 = n24Var2;
                bm.g3(n24Var2, 3500L);
            }
            this.P2.setDuration(320L);
            this.P2.setInterpolator(f73.h);
            this.P2.start();
        }
    }

    public final void Q(boolean z, boolean z2) {
        ImageView imageView = this.E;
        if (imageView == null || this.p2) {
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
        AnimatorSet animatorSet = this.H;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.H = null;
        }
        byte b = 1;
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
        this.H = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ALPHA, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_Y, z ? 1.0f : 0.0f));
        this.H.setDuration(200L);
        this.H.setInterpolator(f73.g);
        this.H.addListener(new m34(this, z, b));
        this.H.start();
    }

    public final void R(boolean z) {
        s24 s24Var = this.i0;
        if (s24Var != null) {
            int childCount = s24Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = s24Var.getChildAt(i);
                if (childAt instanceof mz2) {
                    ImageReceiver photoImage = ((mz2) childAt).getPhotoImage();
                    if (z) {
                        photoImage.u0 = true;
                        photoImage.w0(false);
                    } else {
                        photoImage.u0 = false;
                        photoImage.x0();
                    }
                }
            }
        }
    }

    public final void S() {
        e eVar;
        if (((View) getParent()) != null) {
            float y = (getY() + (getLayoutParams().height > 0 ? getLayoutParams().height : getMeasuredHeight())) - (((bm.E || ((eVar = this.Z1) != null && eVar.isInBubbleMode())) && !this.W0) ? bm.M(1.0f) : r0.getHeight());
            float f = this.r2;
            FrameLayout frameLayout = this.n;
            if (f >= 0.0f) {
                y += getMeasuredHeight() - this.r2;
            } else if (frameLayout.getTop() - y < 0.0f || !this.x2) {
                y = 0.0f;
            }
            float X1 = (-y) + bm.X1(this.E2.e, bm.M(50.0f), -this.q2);
            frameLayout.setTranslationY(X1);
            if (this.e0) {
                this.r.setTranslationY(X1);
            }
        }
    }

    public final void T() {
        d54 d54Var;
        boolean z;
        v14 v14Var;
        boolean z2 = this.v0;
        View view = this.w;
        if (!z2) {
            setBackground(null);
            view.setBackground(null);
        } else if (bm.E || this.O1) {
            Drawable background = getBackground();
            int y = y(gyb.tf);
            if (background != null && (background != this.G2 || y != this.H2)) {
                this.G2 = background;
                this.H2 = y;
                background.setColorFilter(new PorterDuffColorFilter(y, PorterDuff.Mode.MULTIPLY));
            }
        } else {
            int i = gyb.tf;
            setBackgroundColor(y(i));
            if (this.e0) {
                view.setBackgroundColor(y(i));
            }
        }
        u34 u34Var = this.J;
        if (u34Var != null) {
            if (this.v0) {
                u34Var.setBackgroundColor(y(gyb.tf));
                this.P.setBackgroundColor(y(gyb.wf));
            } else {
                u34Var.setBackground(null);
            }
        }
        d04 d04Var = this.C1;
        if (d04Var != null) {
            d04Var.c.a();
        }
        int i2 = 0;
        while (true) {
            d54Var = this.W;
            z = this.j2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                d54Var = this.H0;
            } else if (i2 != 1) {
                d54Var = this.p0;
            }
            if (d54Var != null) {
                b54 b54Var = d54Var.d;
                FrameLayout frameLayout = d54Var.n;
                boolean z3 = this.v0;
                View view2 = d54Var.f;
                if (z3) {
                    view2.setBackgroundColor(y(gyb.tf));
                } else {
                    view2.setBackground(null);
                }
                d54Var.e.setBackgroundColor(y(gyb.wf));
                d54Var.c.a(z ? t(0.4f) : y(gyb.vf));
                gyb.A1(z ? t(0.06f) : y(gyb.uf), frameLayout.getBackground());
                frameLayout.invalidate();
                b54Var.setHintTextColor(z ? t(0.45f) : y(gyb.vf));
                b54Var.setTextColor(z ? t(0.8f) : y(gyb.A6));
            }
            i2++;
        }
        Paint paint = this.t1;
        if (paint != null) {
            paint.setColor(y(gyb.Mf));
        }
        c44 c44Var = this.Q;
        if (c44Var != null) {
            c44Var.setGlowColor(y(gyb.tf));
        }
        x24 x24Var = this.E0;
        if (x24Var != null) {
            x24Var.setGlowColor(y(gyb.tf));
        }
        c34 c34Var = this.C0;
        if (c34Var != null) {
            c34Var.setIndicatorColor(y(gyb.Cf));
            c34Var.setUnderlineColor(y(gyb.wf));
            if (this.v0) {
                c34Var.setBackgroundColor(y(gyb.tf));
            } else {
                c34Var.setBackground(null);
            }
        }
        x34 x34Var = this.q0;
        if (x34Var != null) {
            x34Var.setIndicatorColor(y(gyb.Cf));
            x34Var.setUnderlineColor(y(gyb.wf));
            if (this.v0) {
                x34Var.setBackgroundColor(y(gyb.tf));
            } else {
                x34Var.setBackground(null);
            }
        }
        int t = z ? t(0.6f) : y(gyb.Df);
        boolean z4 = t != this.I2;
        this.I2 = t;
        f34 f34Var = this.y;
        if (f34Var != null) {
            if (z4) {
                f34Var.setColorFilter(new PorterDuffColorFilter(t, PorterDuff.Mode.MULTIPLY));
            }
            if (d54Var == null) {
                Drawable background2 = f34Var.getBackground();
                int i3 = gyb.tf;
                gyb.F1(background2, y(i3), false);
                gyb.F1(f34Var.getBackground(), y(i3), true);
            }
        }
        ImageView imageView = this.E;
        if (imageView != null && z4) {
            imageView.setColorFilter(new PorterDuffColorFilter(t, PorterDuff.Mode.MULTIPLY));
        }
        ImageView imageView2 = this.F;
        if (imageView2 != null && z4) {
            imageView2.setColorFilter(new PorterDuffColorFilter(t, PorterDuff.Mode.MULTIPLY));
        }
        ac acVar = this.O0;
        if (acVar != null) {
            if (acVar.getBackground() instanceof ShapeDrawable) {
                ((ShapeDrawable) acVar.getBackground()).getPaint().setColor(y(gyb.bg));
                acVar.invalidate();
            }
            acVar.setTextColor(y(gyb.ag));
        }
        u44 u44Var = this.k0;
        if (u44Var != null) {
            w44 w44Var = u44Var.e;
            int i4 = gyb.xf;
            int y2 = y(i4);
            if (y2 != this.J2) {
                this.J2 = y2;
                w44Var.a.setColorFilter(new PorterDuffColorFilter(y2, PorterDuff.Mode.MULTIPLY));
            }
            w44Var.b.setTextColor(y(i4));
            w44Var.c.setProgressColor(y(gyb.b6));
        }
        int y3 = y(gyb.xi);
        if (this.f2 == null || y3 != this.K2) {
            this.K2 = y3;
            this.f2 = new PorterDuffColorFilter(y3, PorterDuff.Mode.SRC_IN);
        }
        int i5 = 0;
        while (true) {
            Drawable[] drawableArr = this.Y0;
            if (i5 >= drawableArr.length) {
                break;
            }
            gyb.C1(drawableArr[i5], z ? t(0.4f) : y(gyb.zf), false);
            gyb.C1(drawableArr[i5], z ? t(0.8f) : y(gyb.Af), true);
            i5++;
        }
        if (u34Var != null && (v14Var = u34Var.y) != null) {
            v14Var.d();
        }
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr2 = this.Z0;
            if (i6 >= drawableArr2.length) {
                break;
            }
            gyb.C1(drawableArr2[i6], z ? t(0.4f) : y(gyb.yf), false);
            gyb.C1(drawableArr2[i6], z ? t(0.8f) : y(gyb.Af), true);
            i6++;
        }
        int i7 = 0;
        while (true) {
            Drawable[] drawableArr3 = this.a1;
            if (i7 >= drawableArr3.length) {
                break;
            }
            gyb.C1(drawableArr3[i7], z ? t(0.4f) : y(gyb.yf), false);
            gyb.C1(drawableArr3[i7], z ? t(0.8f) : y(gyb.Af), true);
            i7++;
        }
        vxb vxbVar = this.b2;
        if (vxbVar != null) {
            gyb.C1(vxbVar, z ? t(0.4f) : y(gyb.zf), false);
            gyb.C1(vxbVar, z ? t(0.8f) : y(gyb.Af), true);
        }
        vxb vxbVar2 = this.c2;
        if (vxbVar2 != null) {
            gyb.C1(vxbVar2, z ? t(0.4f) : y(gyb.Cf), false);
            gyb.C1(vxbVar2, z ? t(0.8f) : y(gyb.Cf), true);
        }
    }

    public final void U() {
        c44 c44Var = this.Q;
        if (c44Var != null) {
            for (int i = 0; i < c44Var.getChildCount(); i++) {
                View childAt = c44Var.getChildAt(i);
                if (childAt instanceof h44) {
                    ((h44) childAt).a(true);
                }
            }
        }
    }

    public final void V(int i) {
        if (this.g0) {
            return;
        }
        int i2 = -1;
        if (i != -1) {
            int size = getRecentEmoji().size() + (this.e0 ? 1 : 0);
            z34 z34Var = this.S;
            int i3 = z34Var.c;
            ArrayList arrayList = z34Var.y;
            int i4 = 0;
            int i5 = size + (i3 >= 0 ? 3 : 0);
            if (i >= i5) {
                int i6 = 0;
                while (true) {
                    String[][] strArr = l04.e;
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
                    ArrayList<d44> emojipacks = getEmojipacks();
                    int size2 = arrayList.size() - 1;
                    while (true) {
                        if (size2 < 0) {
                            break;
                        }
                        if (((Integer) arrayList.get(size2)).intValue() <= i) {
                            d44 d44Var = (d44) this.r1.get(size2);
                            while (i4 < emojipacks.size()) {
                                long j = emojipacks.get(i4).b.id;
                                long j2 = d44Var.b.id;
                                if (j == j2 && (!d44Var.g || (!d44Var.f && !this.q1.contains(Long.valueOf(j2))))) {
                                    char[] cArr = l04.a;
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
                this.J.j(i4, true);
            }
        }
    }

    public final void W() {
        int i;
        c54 c54Var;
        int i2;
        boolean z;
        x34 x34Var = this.q0;
        int currentPosition = x34Var.getCurrentPosition();
        int i3 = this.s0;
        boolean z2 = currentPosition == i3;
        boolean z3 = i3 >= 0;
        boolean isEmpty = this.j1.isEmpty();
        x34Var.d(false);
        this.s0 = -2;
        this.t0 = -2;
        this.u0 = -2;
        Drawable[] drawableArr = this.a1;
        if (isEmpty) {
            i = 0;
        } else {
            this.s0 = 0;
            x34Var.b(0, drawableArr[0]).setContentDescription(ki6.M0(2131746006, null));
            i = 1;
        }
        this.t0 = i;
        x34Var.b(1, drawableArr[1]).setContentDescription(ki6.M0(2131750793, null));
        this.u0 = i + 1;
        Typeface typeface = bm.a;
        int i4 = this.d1;
        ArrayList arrayList = oj7.s1(i4).A3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            ny3 g = ry3.g(str);
            if (g != null) {
                TLRPC.Document V = sy6.d0(i4).V(str);
                String j = ss9.j(i5 + 3, "tab");
                int i6 = x34Var.y;
                x34Var.y = i6 + 1;
                vdb vdbVar = (vdb) x34Var.n.get(j);
                if (vdbVar != null) {
                    x34Var.g(j, vdbVar, i6);
                    i2 = currentPosition;
                    z = z3;
                } else {
                    i2 = currentPosition;
                    z = z3;
                    vdbVar = new vdb(x34Var.getContext(), 2);
                    vdbVar.setFocusable(true);
                    vdbVar.setOnClickListener(new su8(x34Var, (byte) 16));
                    vdbVar.setExpanded(x34Var.g0);
                    vdbVar.a(x34Var.j0);
                    x34Var.e.addView(vdbVar, i6);
                }
                vdbVar.d = false;
                vdbVar.setTag(R.id.index_tag, Integer.valueOf(i6));
                vdbVar.setTag(R.id.parent_tag, g);
                vdbVar.setTag(R.id.object_tag, V);
                vdbVar.setSelected(i6 == x34Var.E);
                x34Var.h.put(j, vdbVar);
                vdbVar.setContentDescription(str);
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
        x34Var.h();
        x34Var.q();
        if (z2 && isEmpty) {
            x34Var.m(this.t0);
            u24 u24Var = this.p0;
            if (u24Var == null || (c54Var = u24Var.r) == null) {
                return;
            }
            c54Var.P1(null);
            return;
        }
        WeakHashMap weakHashMap = vrc.a;
        if (x34Var.isLaidOut()) {
            if (isEmpty) {
                if (z4) {
                    x34Var.k(i7 - 1, 0);
                }
            } else {
                if (z4) {
                    return;
                }
                x34Var.k(i7 + 1, 0);
            }
        }
    }

    public final void X() {
        u44 u44Var;
        int size = this.j1.size();
        long p = sy6.p(ConnectionsManager.DEFAULT_DATACENTER_ID, this.j1);
        ArrayList arrayList = new ArrayList(sy6.d0(this.d1).j0);
        this.j1 = arrayList;
        long p2 = sy6.p(ConnectionsManager.DEFAULT_DATACENTER_ID, arrayList);
        if ((this.q0 != null && size == 0 && !this.j1.isEmpty()) || (size != 0 && this.j1.isEmpty())) {
            W();
        }
        if ((size == this.j1.size() && p == p2) || (u44Var = this.o0) == null) {
            return;
        }
        u44Var.f();
    }

    public final void Y(boolean z) {
        TLRPC.Document document;
        boolean z2;
        byte b;
        cyb cybVar;
        ArrayList<TLRPC.Document> arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        final c34 c34Var = this.C0;
        if (c34Var != null) {
            uyb uybVar = c34Var.e;
            if (c34Var.s != null) {
                return;
            }
            this.G1 = -2;
            this.H1 = -2;
            this.I1 = -2;
            this.J1 = -2;
            final byte b2 = 0;
            this.f0 = false;
            this.F1 = 0;
            int currentPosition = c34Var.getCurrentPosition();
            final byte b3 = 1;
            c34Var.d((getParent() == null || getVisibility() != 0 || (this.z1.size() == 0 && this.A1.size() == 0)) ? false : true);
            int i = this.d1;
            sy6 d0 = sy6.d0(i);
            SharedPreferences sharedPreferences = oj7.s1(i).b4;
            ArrayList arrayList3 = this.n1;
            arrayList3.clear();
            ArrayList arrayList4 = d0.t0[0];
            int size = arrayList4.size();
            for (int i2 = 0; i2 < size; i2++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList4.get(i2);
                if (!d0.D0(stickerSetCovered.set.id, true)) {
                    arrayList3.add(stickerSetCovered);
                }
            }
            n54 n54Var = this.G0;
            if (n54Var != null) {
                n54Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.Z0;
            cyb cybVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList4.get(0)).set.id)) {
                int i3 = d0.v0[0].isEmpty() ? 2 : 3;
                vdb c = c34Var.c(i3, drawableArr[i3]);
                c.h.setText(ki6.M0(2131750790, null));
                c.setContentDescription(ki6.M0(2131750792, null));
                int i4 = this.F1;
                this.I1 = i4;
                this.F1 = i4 + 1;
            }
            if (!this.l1.isEmpty()) {
                int i5 = this.F1;
                this.H1 = i5;
                this.F1 = i5 + 1;
                vdb c2 = c34Var.c(1, drawableArr[1]);
                c2.h.setText(ki6.M0(2131750797, null));
                c2.setContentDescription(ki6.M0(2131750800, null));
            }
            if (!this.k1.isEmpty()) {
                int i6 = this.F1;
                this.G1 = i6;
                this.F1 = i6 + 1;
                vdb c3 = c34Var.c(0, drawableArr[0]);
                c3.h.setText(ki6.M0(2131746005, null));
                c3.setContentDescription(ki6.M0(2131746006, null));
            }
            ArrayList arrayList5 = this.e1;
            arrayList5.clear();
            this.i1 = null;
            this.g1 = -1;
            this.f1 = -10;
            ArrayList arrayList6 = this.F2;
            if (arrayList6 == null || z) {
                arrayList6 = new ArrayList(d0.t0(0));
                this.F2 = arrayList6;
            }
            int i7 = 0;
            while (true) {
                TLRPC.StickerSetCovered[] stickerSetCoveredArr = this.y1;
                if (i7 >= stickerSetCoveredArr.length) {
                    break;
                }
                TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCoveredArr[i7];
                long j2 = j;
                if (stickerSetCovered2 != null) {
                    TLRPC.TL_messages_stickerSet p0 = d0.p0(stickerSetCovered2.set.id);
                    if (p0 == null || (stickerSet = p0.set) == null || stickerSet.archived) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = new TLRPC.TL_messages_stickerSet();
                        tL_messages_stickerSet.set = stickerSetCovered2.set;
                        TLRPC.Document document2 = stickerSetCovered2.cover;
                        if (document2 != null) {
                            tL_messages_stickerSet.documents.add(document2);
                        } else if (!stickerSetCovered2.covers.isEmpty()) {
                            tL_messages_stickerSet.documents.addAll(stickerSetCovered2.covers);
                        }
                        if (!tL_messages_stickerSet.documents.isEmpty()) {
                            arrayList5.add(tL_messages_stickerSet);
                        }
                    } else {
                        stickerSetCoveredArr[i7] = null;
                    }
                }
                i7++;
                j = j2;
            }
            long j3 = j;
            ArrayList w0 = oj7.s1(i).w0(arrayList6);
            for (int i8 = 0; i8 < w0.size(); i8++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) w0.get(i8);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.K1 != null) {
                long j4 = oj7.s1(i).b4.getLong("group_hide_stickers_" + this.K1.id, -1L);
                TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(this.K1.id));
                if (M0 == null || this.K1.stickerset == null || !bf2.N(M0)) {
                    this.h1 = j4 != -1;
                } else {
                    TLRPC.StickerSet stickerSet3 = this.K1.stickerset;
                    if (stickerSet3 != null) {
                        this.h1 = j4 == stickerSet3.id;
                    }
                }
                TLRPC.ChatFull chatFull = this.K1;
                TLRPC.StickerSet stickerSet4 = chatFull.stickerset;
                if (stickerSet4 != null) {
                    TLRPC.TL_messages_stickerSet a0 = d0.a0(stickerSet4);
                    if (a0 != null && (arrayList = a0.documents) != null && !arrayList.isEmpty() && a0.set != null) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = new TLRPC.TL_messages_stickerSet();
                        tL_messages_stickerSet3.documents = a0.documents;
                        tL_messages_stickerSet3.packs = a0.packs;
                        tL_messages_stickerSet3.set = a0.set;
                        if (this.h1) {
                            this.f1 = arrayList5.size();
                            arrayList5.add(tL_messages_stickerSet3);
                        } else {
                            this.f1 = 0;
                            arrayList5.add(0, tL_messages_stickerSet3);
                        }
                        if (!this.K1.can_set_stickers) {
                            tL_messages_stickerSet3 = null;
                        }
                        this.i1 = tL_messages_stickerSet3;
                    }
                } else if (chatFull.can_set_stickers) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = new TLRPC.TL_messages_stickerSet();
                    if (this.h1) {
                        this.f1 = arrayList5.size();
                        arrayList5.add(tL_messages_stickerSet4);
                    } else {
                        this.f1 = 0;
                        arrayList5.add(0, tL_messages_stickerSet4);
                    }
                }
            }
            int i9 = 0;
            while (i9 < arrayList5.size()) {
                if (i9 == this.f1) {
                    TLRPC.Chat M02 = oj7.s1(i).M0(Long.valueOf(this.K1.id));
                    if (M02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.f0 = true;
                        String str = "chat" + M02.id;
                        int i10 = c34Var.y;
                        c34Var.y = i10 + 1;
                        vdb vdbVar = (vdb) c34Var.n.get(str);
                        if (vdbVar != null) {
                            c34Var.g(str, vdbVar, i10);
                        } else {
                            vdbVar = new vdb(c34Var.getContext(), b2);
                            vdbVar.setFocusable(true);
                            vdbVar.setOnClickListener(new View.OnClickListener() { // from class: r3a
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b4 = b2;
                                    c34 c34Var2 = c34Var;
                                    switch (b4) {
                                        case 0:
                                            c34Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                            break;
                                        default:
                                            c34Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                            break;
                                    }
                                }
                            });
                            uybVar.addView(vdbVar, i10);
                            vdbVar.x = true;
                            ad0 ad0Var = new ad0(cybVar2);
                            ad0Var.s(bm.M(14.0f));
                            ad0Var.p(M02);
                            int i11 = c34Var.a;
                            mf0 mf0Var = vdbVar.e;
                            mf0Var.setLayerNum(i11);
                            mf0Var.g(M02, ad0Var);
                            mf0Var.setAspectFit(true);
                            vdbVar.setExpanded(c34Var.g0);
                            vdbVar.a(c34Var.j0);
                            vdbVar.h.setText(M02.title);
                        }
                        vdbVar.d = true;
                        vdbVar.setTag(R.id.index_tag, Integer.valueOf(i10));
                        vdbVar.setSelected(i10 == c34Var.E);
                        c34Var.h.put(str, vdbVar);
                    }
                    b = 0;
                    cybVar = null;
                } else {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet5 = (TLRPC.TL_messages_stickerSet) arrayList5.get(i9);
                    TLRPC.StickerSet stickerSet5 = tL_messages_stickerSet5.set;
                    if (stickerSet5 != null && stickerSet5.thumb_document_id != j3) {
                        for (int i12 = 0; i12 < tL_messages_stickerSet5.documents.size(); i12++) {
                            document = tL_messages_stickerSet5.documents.get(i12);
                            if (document != null && tL_messages_stickerSet5.set.thumb_document_id == document.id) {
                                break;
                            }
                        }
                    }
                    document = null;
                    if (document == null) {
                        z2 = false;
                        document = tL_messages_stickerSet5.documents.get(0);
                    } else {
                        z2 = false;
                    }
                    Object x = xf4.x(tL_messages_stickerSet5.set.thumbs, 90, z2, null, z2);
                    if (x == null || tL_messages_stickerSet5.set.gifs) {
                        x = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i13 = c34Var.y;
                    c34Var.y = i13 + 1;
                    vdb vdbVar2 = (vdb) c34Var.n.get(str2);
                    if (vdbVar2 != null) {
                        c34Var.g(str2, vdbVar2, i13);
                    } else {
                        vdbVar2 = new vdb(c34Var.getContext(), 0);
                        vdbVar2.setFocusable(true);
                        vdbVar2.setOnClickListener(new View.OnClickListener() { // from class: r3a
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b4 = b3;
                                c34 c34Var2 = c34Var;
                                switch (b4) {
                                    case 0:
                                        c34Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                        break;
                                    default:
                                        c34Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                        break;
                                }
                            }
                        });
                        vdbVar2.setExpanded(c34Var.g0);
                        vdbVar2.a(c34Var.j0);
                        uybVar.addView(vdbVar2, i13);
                    }
                    vdbVar2.e.setLayerNum(c34Var.a);
                    b = 0;
                    vdbVar2.d = false;
                    vdbVar2.setTag(x);
                    vdbVar2.setTag(R.id.index_tag, Integer.valueOf(i13));
                    vdbVar2.setTag(R.id.parent_tag, tL_messages_stickerSet5);
                    vdbVar2.setTag(R.id.object_tag, document);
                    vdbVar2.setSelected(i13 == c34Var.E);
                    c34Var.h.put(str2, vdbVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    cybVar = null;
                    sb.append(ki6.M0(2131754752, null));
                    vdbVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                cybVar2 = cybVar;
            }
            c34Var.h();
            c34Var.q();
            if (currentPosition != 0) {
                c34Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Z() {
        d34 d34Var = this.D0;
        c34 c34Var = this.C0;
        if (c34Var != null && d34Var == null && this.u1 != null) {
            c34Var.setTranslationY(this.u1.o() * (-bm.M(50.0f)));
        }
        if (d34Var == null) {
            return;
        }
        boolean z = getVisibility() == 0 && this.L0 && this.u1.o() != 1.0f;
        d34Var.setVisibility(z ? 0 : 8);
        if (z) {
            Rect rect = this.y2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.y0, rect, null);
            float o = this.u1.o() * bm.M(50.0f);
            int i = rect.left;
            if (i != 0 || o != 0.0f) {
                this.Y1 = false;
            }
            d34Var.setTranslationX(i);
            float translationY = (((getTranslationY() + getTop()) - d34Var.getTop()) - c34Var.getExpandedOffset()) - o;
            if (d34Var.getTranslationY() != translationY) {
                d34Var.setTranslationY(translationY);
                d34Var.invalidate();
            }
        }
        if (this.Y1 && z && this.Q0) {
            c34Var.i(true, this.X1);
        } else {
            this.Y1 = false;
            c34Var.i(false, this.X1);
        }
    }

    @Override // rv5
    public final void a(int i) {
        setBottomInset(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bc A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0() {
        int i;
        boolean z;
        LongSparseArray longSparseArray = this.A1;
        LongSparseArray longSparseArray2 = this.z1;
        int i2 = this.d1;
        x24 x24Var = this.E0;
        if (x24Var != null) {
            try {
                int childCount = x24Var.getChildCount();
                ?? r7 = 0;
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = x24Var.getChildAt(i3);
                    if (!(childAt instanceof fc4) || ((qf9) x24Var.V(childAt)) == null) {
                        i = i3;
                    } else {
                        fc4 fc4Var = (fc4) childAt;
                        ArrayList arrayList = sy6.d0(i2).v0[r7];
                        TLRPC.StickerSetCovered stickerSet = fc4Var.getStickerSet();
                        boolean z2 = (arrayList == null || !arrayList.contains(Long.valueOf(stickerSet.set.id))) ? r7 : true;
                        int i4 = r7;
                        while (true) {
                            TLRPC.StickerSetCovered[] stickerSetCoveredArr = this.y1;
                            if (i4 >= stickerSetCoveredArr.length) {
                                i = i3;
                                z = false;
                                break;
                            }
                            TLRPC.StickerSetCovered stickerSetCovered = stickerSetCoveredArr[i4];
                            if (stickerSetCovered != null) {
                                i = i3;
                                if (stickerSetCovered.set.id == stickerSet.set.id) {
                                    z = true;
                                    break;
                                }
                            } else {
                                i = i3;
                            }
                            i4++;
                            i3 = i;
                        }
                        fc4Var.c(stickerSet, z2, true, 0, 0, z);
                        if (z2) {
                            sy6.d0(i2).g1(stickerSet.set.id);
                        }
                        boolean z3 = longSparseArray2.indexOfKey(stickerSet.set.id) >= 0;
                        boolean z4 = longSparseArray.indexOfKey(stickerSet.set.id) >= 0;
                        if (z3) {
                            if (fc4Var.r) {
                                longSparseArray2.remove(stickerSet.set.id);
                                z3 = false;
                                fc4Var.b(z && z3, true);
                            }
                            if (z4) {
                                longSparseArray.remove(stickerSet.set.id);
                            }
                            fc4Var.b(z && z3, true);
                        } else {
                            if (z4) {
                                if (z4 && !fc4Var.r) {
                                    longSparseArray.remove(stickerSet.set.id);
                                }
                            }
                            fc4Var.b(z && z3, true);
                        }
                    }
                    i3 = i + 1;
                    r7 = 0;
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override // rv5
    public final void b(float f) {
        this.r2 = f;
        S();
    }

    public final void d(String str) {
        if (str == null) {
            return;
        }
        if (!str.startsWith("animated_") && !ry3.h(str)) {
            return;
        }
        ry3.a(str);
        int i = 0;
        if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
            ry3.t();
            this.S.F(false);
        }
        ry3.s();
        if (this.d2) {
            return;
        }
        ArrayList arrayList = this.B2;
        if (arrayList == null) {
            this.B2 = new ArrayList();
        } else {
            arrayList.clear();
        }
        while (true) {
            ArrayList arrayList2 = ry3.i;
            if (i >= arrayList2.size()) {
                this.C2 = this.B2.size();
                return;
            } else {
                if (!((String) arrayList2.get(i)).startsWith("animated_")) {
                    this.B2.add((String) arrayList2.get(i));
                }
                i++;
            }
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cnc cncVar;
        TLRPC.StickerSet stickerSet;
        int i3 = uv7.z0;
        z34 z34Var = this.S;
        h24 h24Var = this.R2;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.z0 != null) {
                    Y(((Boolean) objArr[1]).booleanValue());
                    a0();
                    C();
                    l();
                    return;
                }
                return;
            }
            if (((Integer) objArr[0]).intValue() == 5) {
                if (!((Boolean) objArr[1]).booleanValue()) {
                    z34Var.F(false);
                    return;
                } else {
                    bm.r(h24Var);
                    bm.g3(h24Var, 100L);
                    return;
                }
            }
            return;
        }
        if (i == uv7.t3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            TLRPC.ChatFull chatFull = this.K1;
            if (chatFull != null && chatFull.id == longValue && booleanValue) {
                z34Var.F(true);
                return;
            }
            return;
        }
        if (i == uv7.Z0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
                return;
            }
            return;
        }
        if (i == uv7.B0) {
            a0();
            n38 n38Var = this.x;
            if (n38Var != null) {
                int childCount = n38Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    n38Var.getChildAt(i4).invalidate();
                }
            }
            Y(false);
            return;
        }
        if (i == uv7.C0) {
            if (z34Var != null) {
                z34Var.F(false);
                return;
            }
            return;
        }
        int i5 = uv7.D0;
        p44 p44Var = this.T;
        if (i == i5) {
            Long l = (Long) objArr[0];
            long longValue2 = l.longValue();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = objArr.length > 1 ? (TLRPC.TL_messages_stickerSet) objArr[1] : null;
            if (tL_messages_stickerSet != null) {
                k54 k54Var = this.A0;
                if (k54Var != null && k54Var.d == longValue2 && k54Var.f.size() < tL_messages_stickerSet.documents.size()) {
                    k54Var.f = tL_messages_stickerSet.documents;
                    k54Var.f();
                }
                if (p44Var != null && p44Var.d == longValue2 && p44Var.f.size() < tL_messages_stickerSet.documents.size()) {
                    p44Var.f = tL_messages_stickerSet.documents;
                    p44Var.f();
                }
            }
            TLRPC.ChatFull chatFull2 = this.K1;
            if (chatFull2 != null && (stickerSet = chatFull2.stickerset) != null && stickerSet.id == longValue2) {
                Y(false);
            }
            HashMap hashMap = this.s1;
            if (hashMap.containsKey(l) && objArr.length >= 2 && ((cnc) hashMap.get(l)) != null && tL_messages_stickerSet != null && (cncVar = (cnc) hashMap.remove(l)) != null) {
                cncVar.a(tL_messages_stickerSet);
            }
            bm.r(h24Var);
            bm.g3(h24Var, 100L);
            return;
        }
        int i6 = uv7.n4;
        c44 c44Var = this.Q;
        if (i != i6) {
            if (i != uv7.M2) {
                if (i == uv7.k5) {
                    if (z34Var != null) {
                        z34Var.F(false);
                    }
                    U();
                    Y(false);
                    return;
                }
                return;
            }
            if (c44Var == null || !this.e0) {
                return;
            }
            if ((this.W.c.k == 2 || c44Var.getAdapter() == p44Var) && !TextUtils.isEmpty(p44Var.w)) {
                p44Var.E(p44Var.w, true);
                return;
            }
            return;
        }
        x24 x24Var = this.E0;
        if (x24Var != null) {
            int childCount2 = x24Var.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt = x24Var.getChildAt(i7);
                if ((childAt instanceof udb) || (childAt instanceof xcb)) {
                    childAt.invalidate();
                }
            }
        }
        if (c44Var != null) {
            c44Var.invalidate();
            int childCount3 = c44Var.getChildCount();
            for (int i8 = 0; i8 < childCount3; i8++) {
                View childAt2 = c44Var.getChildAt(i8);
                if (childAt2 instanceof y44) {
                    childAt2.invalidate();
                }
            }
        }
        d04 d04Var = this.C1;
        if (d04Var != null) {
            d04Var.c.invalidate();
        }
        x34 x34Var = this.q0;
        if (x34Var != null) {
            uyb uybVar = x34Var.e;
            int childCount4 = uybVar.getChildCount();
            for (int i9 = 0; i9 < childCount4; i9++) {
                uybVar.getChildAt(i9).invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        S();
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.h) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (this.n.getVisibility() != 8 && !this.v0 && this.x0) {
            canvas.drawColor(hp2.o(-1, 25));
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        float S0 = bm.S0(this.q2);
        if (S0 > 0.0f) {
            int p1 = gyb.p1(S0, y(gyb.tf));
            int i = this.A2;
            GradientDrawable gradientDrawable = this.z2;
            if (i != p1) {
                gradientDrawable.setColors(new int[]{p1, gyb.p1(0.66f, p1), hp2.o(p1, 0)});
                this.A2 = p1;
            }
            gradientDrawable.setBounds(0, getMeasuredHeight() - this.q2, getMeasuredWidth(), getMeasuredHeight());
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
        return drawChild;
    }

    public final void e(int i, int i2, boolean z) {
        if (i == 2 || w(i).M(0) == null) {
            return;
        }
        n34 n34Var = new n34(getContext(), i2);
        n34Var.a = !z ? 1 : 0;
        v(i).v0(n34Var);
    }

    public final void g(boolean z) {
        if (z) {
            X();
            return;
        }
        int size = this.k1.size();
        int size2 = this.l1.size();
        int i = this.d1;
        this.k1 = sy6.d0(i).j0(0, true);
        this.l1 = sy6.d0(i).j0(2, false);
        if (ilc.h(i).p()) {
            this.m1 = sy6.d0(i).j0(7, false);
        } else {
            this.m1 = new ArrayList();
        }
        for (int i2 = 0; i2 < this.l1.size(); i2++) {
            TLRPC.Document document = (TLRPC.Document) this.l1.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < this.k1.size()) {
                    TLRPC.Document document2 = (TLRPC.Document) this.k1.get(i3);
                    if (document2.dc_id == document.dc_id && document2.id == document.id) {
                        this.k1.remove(i3);
                        break;
                    }
                    i3++;
                }
            }
        }
        if (oj7.s1(i).N3()) {
            int i4 = 0;
            while (i4 < this.l1.size()) {
                if (db7.Y3((TLRPC.Document) this.l1.get(i4))) {
                    this.l1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.k1.size()) {
                if (db7.Y3((TLRPC.Document) this.k1.get(i5))) {
                    this.k1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.k1.size() || size2 != this.l1.size()) {
            Y(false);
        }
        h54 h54Var = this.z0;
        if (h54Var != null) {
            h54Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.B1;
    }

    public ArrayList<d44> getEmojipacks() {
        ArrayList<d44> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.r1;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            d44 d44Var = (d44) arrayList2.get(i);
            boolean z = d44Var.g;
            ArrayList arrayList3 = this.q1;
            if ((!z && (d44Var.f || arrayList3.contains(Long.valueOf(d44Var.b.id)))) || (d44Var.g && !d44Var.f && !arrayList3.contains(Long.valueOf(d44Var.b.id)))) {
                arrayList.add(d44Var);
            }
            i++;
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.d2) {
            return ry3.i;
        }
        if (this.B2 == null) {
            this.B2 = new ArrayList();
        }
        if (ry3.i.size() != this.C2) {
            this.B2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = ry3.i;
                if (i >= arrayList.size()) {
                    break;
                }
                if (!((String) arrayList.get(i)).startsWith("animated_")) {
                    this.B2.add((String) arrayList.get(i));
                }
                i++;
            }
            this.C2 = this.B2.size();
        }
        return this.B2;
    }

    public float getStickersExpandOffset() {
        c34 c34Var = this.C0;
        if (c34Var == null) {
            return 0.0f;
        }
        return c34Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        q44 q44Var = this.u1;
        on0 on0Var = this.b;
        c44 c44Var = this.Q;
        p24 p24Var = this.W;
        if (q44Var != null && q44Var.z()) {
            hh9 M = c44Var.M(0);
            if (M == null) {
                p24Var.e(true, !z);
            } else {
                p24Var.e(M.a.getTop() < c44Var.getPaddingTop(), !z);
            }
            N(false, !z);
            p24Var.setTranslationY(on0Var.e * bm.M(15.0f));
            return;
        }
        if (p24Var == null || c44Var == null) {
            return;
        }
        p24Var.setTranslationY((on0Var.e * bm.M(15.0f)) + (c44Var.M(0) != null ? r0.a.getTop() : -this.c1));
        p24Var.e(false, !z);
        i(Math.round(this.J.getTranslationY()));
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.S0[1];
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            boolean z = false;
            hh9 M = this.Q.M(0);
            int M2 = bm.M(38.0f) + i;
            if (M2 > 0 && (M == null || M.a.getBottom() < M2)) {
                z = true;
            }
            N(z, !this.L1);
        }
    }

    public final void j(int i, View view) {
        c44 c44Var;
        hh9 M;
        u34 u34Var = this.J;
        int[] iArr = this.R0;
        if (view == null) {
            iArr[1] = 0;
            u34Var.setTranslationY(0.0f);
            return;
        }
        if (view.getVisibility() != 0 || this.g0) {
            return;
        }
        q44 q44Var = this.u1;
        if (q44Var == null || !q44Var.z()) {
            if (i > 0 && (c44Var = this.Q) != null && c44Var.getVisibility() == 0 && (M = c44Var.M(0)) != null) {
                if (M.a.getTop() + (this.e0 ? this.c1 : 0) >= c44Var.getPaddingTop()) {
                    return;
                }
            }
            int i2 = iArr[1] - i;
            iArr[1] = i2;
            if (i2 > 0) {
                iArr[1] = 0;
            } else if (i2 < (-bm.M(108.0f))) {
                iArr[1] = -bm.M(108.0f);
            }
            u34Var.setTranslationY(Math.max(-bm.M(36.0f), iArr[1]));
        }
    }

    public final void k(boolean z) {
        v44 v44Var;
        int M0;
        s24 s24Var = this.i0;
        if (s24Var != null && (s24Var.getAdapter() instanceof u44)) {
            u44 u44Var = (u44) s24Var.getAdapter();
            if (!u44Var.s && u44Var.h == 0 && !u44Var.y.isEmpty() && (M0 = (v44Var = this.j0).M0()) != -1 && M0 > v44Var.A() - 5) {
                String str = u44Var.x;
                String str2 = u44Var.r;
                boolean z2 = u44Var.w;
                u44Var.F(str, str2, true, z2, z2);
            }
        }
        q44 q44Var = this.u1;
        u24 u24Var = this.p0;
        if (q44Var == null || !q44Var.z()) {
            if (u24Var == null || s24Var == null) {
                return;
            }
            u24Var.e(true, !z);
            return;
        }
        hh9 M = s24Var.M(0);
        if (M == null) {
            u24Var.e(true, !z);
        } else {
            u24Var.e(M.a.getTop() < s24Var.getPaddingTop(), !z);
        }
    }

    public final void l() {
        int K0;
        c34 c34Var = this.C0;
        if (c34Var == null || (K0 = this.F0.K0()) == -1) {
            return;
        }
        int i = this.H1;
        if (i <= 0 && (i = this.G1) <= 0) {
            i = this.F1;
        }
        c34Var.k(this.z0.F(K0), i);
    }

    public final void m(int i) {
        int K0;
        int K02;
        if (i == 0) {
            if (this.K0 || (K02 = this.F0.K0()) == -1 || this.E0 == null) {
                return;
            }
            int i2 = this.H1;
            if (i2 <= 0 && (i2 = this.G1) <= 0) {
                i2 = this.F1;
            }
            this.C0.k(this.z0.F(K02), i2);
            return;
        }
        if (i == 2) {
            lg9 adapter = this.i0.getAdapter();
            u44 u44Var = this.o0;
            if (adapter != u44Var || u44Var.J < 0 || this.t0 < 0 || this.s0 < 0 || (K0 = this.j0.K0()) == -1) {
                return;
            }
            this.q0.k(K0 >= u44Var.J ? this.t0 : this.s0, 0);
        }
    }

    public final void n(boolean z) {
        q44 q44Var = this.u1;
        on0 on0Var = this.a;
        x24 x24Var = this.E0;
        b34 b34Var = this.H0;
        if (q44Var != null && q44Var.z()) {
            hh9 M = x24Var.M(0);
            if (M == null) {
                b34Var.e(true, !z);
            } else {
                b34Var.e(M.a.getTop() < x24Var.getPaddingTop(), !z);
            }
            b34Var.setTranslationY(on0Var.e * bm.M(15.0f));
            return;
        }
        if (b34Var == null || x24Var == null) {
            return;
        }
        b34Var.setTranslationY((on0Var.e * bm.M(15.0f)) + (x24Var.M(0) != null ? r0.a.getTop() : -this.c1));
        b34Var.e(false, !z);
    }

    public final void o(int i, int i2) {
        hh9 M;
        if (i == 1) {
            j(i2, this.Q);
            return;
        }
        q44 q44Var = this.u1;
        if ((q44Var == null || !q44Var.z()) && !this.K0) {
            gg9 w = w(i);
            if (i2 <= 0 || w == null || w.getVisibility() != 0 || (M = w.M(0)) == null || M.a.getTop() + this.c1 < w.getPaddingTop()) {
                int[] iArr = this.R0;
                int i3 = iArr[i] - i2;
                iArr[i] = i3;
                if (i3 > 0) {
                    iArr[i] = 0;
                } else if (i3 < (-bm.M(288.0f))) {
                    iArr[i] = -bm.M(288.0f);
                }
                if (i == 0) {
                    Z();
                } else {
                    x(i).setTranslationY(Math.max(-bm.M(48.0f), iArr[i]));
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        s9d s9dVar = this.M2;
        if (s9dVar != null) {
            s9dVar.a();
            this.M2 = null;
        }
        s9d s9dVar2 = (s9d) new xv0(uv7.f(this.d1), this).b;
        s9dVar2.c(uv7.n4);
        s9dVar2.b(uv7.M2);
        s9dVar2.b(uv7.t3);
        this.M2 = s9dVar2;
        if (this.z0 != null) {
            s9dVar2.b(uv7.z0);
            s9dVar2.b(uv7.Z0);
            s9dVar2.b(uv7.B0);
            s9dVar2.b(uv7.D0);
            s9dVar2.b(uv7.k5);
            bm.f3(new h24(this, (byte) 0));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d04 d04Var = this.C1;
        if (d04Var != null && d04Var.isShowing()) {
            d04Var.dismiss();
        }
        iz2 e = iz2.e();
        if (e.l == this.h2) {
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
        if (this.P1 != i5) {
            this.P1 = i5;
            C();
        }
        super.onLayout(z, i, i2, i3, i4);
        S();
        Z();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.L1 = true;
        boolean z = bm.E;
        View view = this.w;
        boolean z2 = this.e0;
        if (z || this.O1) {
            if (this.M1 != 1) {
                if (!this.L2) {
                    setOutlineProvider(this.N1);
                    setClipToOutline(true);
                    setElevation(bm.M(2.0f));
                }
                setBackgroundResource(R.drawable.smiles_popup);
                Drawable background = getBackground();
                int i3 = gyb.tf;
                background.setColorFilter(new PorterDuffColorFilter(y(i3), PorterDuff.Mode.MULTIPLY));
                if (z2 && this.v0) {
                    view.setBackgroundColor(y(i3));
                }
                this.M1 = 1;
            }
        } else if (this.M1 != 0) {
            if (!this.L2) {
                setOutlineProvider(null);
                setClipToOutline(false);
                setElevation(0.0f);
            }
            if (this.v0) {
                int i4 = gyb.tf;
                setBackgroundColor(y(i4));
                if (z2) {
                    view.setBackgroundColor(y(i4));
                }
            }
            this.M1 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
        this.L1 = false;
        setTranslationY(getTranslationY());
    }

    public final void p() {
        HashMap hashMap = ry3.a;
        oj7.d1().edit().putBoolean("filled_default", true).commit();
        ry3.h.clear();
        ry3.i.clear();
        ry3.s();
        this.S.F(false);
    }

    public final void q(long j, boolean z) {
        d54 d54Var;
        qb6 qb6Var;
        View view;
        gg9 gg9Var;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet p0;
        h54 h54Var;
        int E;
        AnimatorSet animatorSet = this.N0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.N0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (p0 = sy6.d0(this.d1).p0(j)) != null && (E = (h54Var = this.z0).E(p0)) >= 0 && E < h54Var.b()) {
            G(E, bm.M(48.0f));
        }
        int i4 = 0;
        u44 u44Var = this.k0;
        if (u44Var != null) {
            u44Var.L = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            gg9 gg9Var2 = this.E0;
            gg9 gg9Var3 = this.i0;
            u24 u24Var = this.p0;
            gg9 gg9Var4 = this.Q;
            if (i5 == 0) {
                d54Var = this.W;
                qb6Var = this.R;
                view = this.J;
                gg9Var = gg9Var4;
            } else if (i5 == 1) {
                qb6Var = this.j0;
                view = this.q0;
                gg9Var = gg9Var3;
                d54Var = u24Var;
            } else {
                d54Var = this.H0;
                qb6Var = this.F0;
                view = this.C0;
                gg9Var = gg9Var2;
            }
            if (d54Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                c54 c54Var = d54Var.r;
                int i7 = i3;
                d54Var.d.setText("");
                if (c54Var != null) {
                    c54Var.P1(null);
                    c54Var.N1();
                }
                int i8 = this.c1;
                if (i5 == currentItem && z) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.N0 = animatorSet2;
                    Property property = View.TRANSLATION_Y;
                    if (view == null || i5 == 1) {
                        float[] fArr = new float[1];
                        fArr[i6] = bm.M(36.0f) - i8;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(gg9Var, (Property<gg9, Float>) property, fArr);
                        Animator[] animatorArr = new Animator[1];
                        animatorArr[i6] = ofFloat;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr2 = new float[1];
                        fArr2[i6] = 0.0f;
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = bm.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(gg9Var, (Property<gg9, Float>) property, fArr3);
                        float[] fArr4 = new float[1];
                        fArr4[i6] = bm.M(36.0f);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(d54Var, (Property<d54, Float>) property, fArr4);
                        Animator[] animatorArr2 = new Animator[3];
                        animatorArr2[i6] = ofFloat2;
                        animatorArr2[1] = ofFloat3;
                        animatorArr2[i7] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.N0.setDuration(200L);
                    this.N0.setInterpolator(f73.h);
                    this.N0.addListener(new k8(this, qb6Var, gg9Var, (byte) 6));
                    this.N0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (d54Var != u24Var) {
                        d54Var.setTranslationY(bm.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (gg9Var == gg9Var2) {
                        i2 = i6;
                        gg9Var.setPadding(i2, bm.M(36.0f), i2, bm.M(44.0f) + this.q2);
                    } else {
                        i2 = i6;
                        if (gg9Var == gg9Var3) {
                            gg9Var.setPadding(i2, bm.M(40.0f), i2, bm.M(44.0f) + this.q2);
                        } else {
                            if (gg9Var == gg9Var4) {
                                gg9Var.setPadding(bm.M(5.0f), bm.M(36.0f), bm.M(5.0f), bm.M(44.0f) + this.q2);
                            }
                            i2 = 0;
                        }
                    }
                    qb6Var.g1(i2, i2);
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
        this.u1.j(i9);
    }

    public final void r(boolean z) {
        q(-1L, z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.L1) {
            return;
        }
        super.requestLayout();
    }

    public final void s(boolean z) {
        h54 h54Var;
        boolean z2 = this.T2;
        this.T2 = z;
        if (!z2 || z) {
            return;
        }
        int i = this.B1;
        if (i == 0) {
            z34 z34Var = this.S;
            if (z34Var != null) {
                z34Var.F(false);
                return;
            }
            return;
        }
        if (i == 1) {
            u44 u44Var = this.o0;
            if (u44Var != null) {
                u44Var.f();
                return;
            }
            return;
        }
        if (i != 2 || (h54Var = this.z0) == null) {
            return;
        }
        h54Var.f();
    }

    public void setBlurredBackgroundDrawableFactory(tm0 tm0Var) {
        cyb cybVar = this.a2;
        f34 f34Var = this.y;
        if (f34Var != null) {
            rm0 c = tm0Var.c(f34Var, null, false);
            c.q(u4e.e(cybVar));
            c.s(bm.M(18.0f));
            c.r(bm.M(6.0f));
            f34Var.setBackground(c);
        }
        ImageView imageView = this.F;
        if (imageView != null) {
            rm0 c2 = tm0Var.c(imageView, null, false);
            c2.q(u4e.e(cybVar));
            c2.s(bm.M(18.0f));
            c2.r(bm.M(6.0f));
            imageView.setBackground(c2);
        }
        n38 n38Var = this.x;
        if (n38Var != null) {
            rm0 c3 = tm0Var.c(n38Var, null, false);
            c3.q(u4e.e(cybVar));
            c3.s(bm.M(18.0f));
            c3.r(bm.M(6.0f));
            n38Var.setBackground(c3);
        }
        ImageView imageView2 = this.E;
        if (imageView2 != null) {
            rm0 c4 = tm0Var.c(imageView2, null, false);
            c4.q(u4e.e(cybVar));
            c4.s(bm.M(18.0f));
            c4.r(bm.M(6.0f));
            imageView2.setBackground(c4);
        }
    }

    public void setBottomInset(int i) {
        if (this.q2 != i) {
            this.q2 = i;
            f(i, this.L);
            f(i, this.N);
            f(bm.M(44.0f) + i, this.Q);
            f(bm.M(44.0f) + i, this.E0);
            f(bm.M(44.0f) + i, this.i0);
            FrameLayout frameLayout = this.s;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-i);
            }
            S();
            invalidate();
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.K1 = chatFull;
        Y(false);
    }

    public void setDelegate(q44 q44Var) {
        this.u1 = q44Var;
    }

    public void setDragListener(w34 w34Var) {
        this.P0 = w34Var;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        b34 b34Var = this.H0;
        if (b34Var != null) {
            b34Var.d.setEnabled(z);
        }
        u24 u24Var = this.p0;
        if (u24Var != null) {
            u24Var.d.setEnabled(z);
        }
        p24 p24Var = this.W;
        if (p24Var != null) {
            p24Var.d.setEnabled(z);
        }
    }

    public void setForseMultiwindowLayout(boolean z) {
        this.O1 = z;
    }

    public void setShouldDrawBackground(boolean z) {
        if (this.v0 != z) {
            this.v0 = z;
            updateColors();
        }
    }

    public void setShowing(boolean z) {
        this.Q0 = z;
        Z();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        Z();
        S();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        boolean z = getVisibility() != i;
        super.setVisibility(i);
        if (z) {
            if (i != 8) {
                ry3.t();
                this.S.F(false);
                s9d s9dVar = this.N2;
                int i2 = this.d1;
                if (s9dVar == null) {
                    s9dVar = (s9d) new xv0(uv7.f(i2), this).b;
                    s9dVar.b(uv7.z0);
                    this.N2 = s9dVar;
                }
                if (this.z0 != null) {
                    if (!this.O2) {
                        this.O2 = true;
                        s9dVar.b(uv7.Z0);
                    }
                    Y(false);
                    C();
                }
                g(true);
                g(false);
                sy6.d0(i2).Y0(true, true, false, 0);
                sy6.d0(i2).Y0(false, true, false, 0);
                sy6.d0(i2).Y0(false, true, false, 2);
            }
            i34 i34Var = this.U0;
            if (i34Var != null) {
                i34Var.a();
            }
        }
    }

    public final int t(float f) {
        return hp2.o(gyb.u0(gyb.Fl, this.a2), (int) (f * 255.0f));
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            b34 b34Var = this.H0;
            b34Var.setAlpha(f3);
            b34Var.setVisibility(f3 > 0.0f ? 0 : 4);
            float f4 = 1.0f - f3;
            zs4 zs4Var = this.I0;
            zs4Var.setAlpha(f4);
            zs4Var.setTranslationY((-bm.M(15.0f)) * f3);
            zs4Var.setVisibility(f4 > 0.0f ? 0 : 4);
            p7a p7aVar = this.N;
            p7aVar.setAlpha(f4);
            p7aVar.setTranslationY(bm.M(30.0f) * f3);
            p7aVar.setVisibility(f4 > 0.0f ? 0 : 4);
            S();
            this.y0.invalidate();
            return;
        }
        if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            p24 p24Var = this.W;
            p24Var.setAlpha(f5);
            p24Var.setVisibility(f5 > 0.0f ? 0 : 4);
            float f6 = 1.0f - f5;
            zs4 zs4Var2 = this.V;
            zs4Var2.setAlpha(f6);
            zs4Var2.setTranslationY((-bm.M(15.0f)) * f5);
            zs4Var2.setVisibility(f6 > 0.0f ? 0 : 4);
            p7a p7aVar2 = this.L;
            p7aVar2.setAlpha(f6);
            p7aVar2.setTranslationY(bm.M(30.0f) * f5);
            p7aVar2.setVisibility(f6 > 0.0f ? 0 : 4);
            S();
            this.K.invalidate();
        }
    }

    @Override // zxb
    public final void updateColors() {
        try {
            T();
            l55 l55Var = this.m2;
            if (l55Var != null) {
                l55Var.a(y(gyb.X5));
            }
            n38 n38Var = this.x;
            if (n38Var != null) {
                n38Var.setIndicatorColor(hp2.o(y(gyb.Af), 20));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final dc5 v(int i) {
        if (i == 0) {
            return this.F0;
        }
        if (i == 1) {
            return this.R;
        }
        if (i == 2) {
            return this.j0;
        }
        ji6.j(ss9.j(i, "Unexpected argument: "));
        return null;
    }

    public final gg9 w(int i) {
        if (i == 0) {
            return this.E0;
        }
        if (i == 1) {
            return this.Q;
        }
        if (i == 2) {
            return this.i0;
        }
        ji6.j(ss9.j(i, "Unexpected argument: "));
        return null;
    }

    public final HorizontalScrollView x(int i) {
        if (i == 0) {
            return this.C0;
        }
        if (i == 1) {
            return this.J;
        }
        if (i == 2) {
            return this.q0;
        }
        ji6.j(ss9.j(i, "Unexpected argument: "));
        return null;
    }

    public final int y(int i) {
        cyb cybVar = this.a2;
        return cybVar != null ? cybVar.i(i) : gyb.v0(null, i, false);
    }

    public final void z() {
        b34 b34Var = this.H0;
        if (b34Var != null) {
            b34Var.a();
        }
        u24 u24Var = this.p0;
        if (u24Var != null) {
            u24Var.a();
        }
        p24 p24Var = this.W;
        if (p24Var != null) {
            p24Var.a();
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // qb4
    public final void E(float f, int i) {
    }
}
