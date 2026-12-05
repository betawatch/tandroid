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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class s44 extends FrameLayout implements evb, sa4, nt7, ht5 {
    public static final /* synthetic */ int U2 = 0;
    public final n44 A0;
    public final LongSparseArray A1;
    public int A2;
    public final o14 B0;
    public int B1;
    public ArrayList B2;
    public final f24 C0;
    public final gz3 C1;
    public int C2;
    public final g24 D0;
    public final int D1;
    public long D2;
    public final ImageView E;
    public final a24 E0;
    public final int[] E1;
    public final dn0 E2;
    public final ImageView F;
    public final b24 F0;
    public int F1;
    public ArrayList F2;
    public AnimatorSet G;
    public q44 G0;
    public int G1;
    public Drawable G2;
    public AnimatorSet H;
    public final e24 H0;
    public int H1;
    public int H2;
    public float I;
    public final ds4 I0;
    public int I1;
    public int I2;
    public final x24 J;
    public boolean J0;
    public int J1;
    public int J2;
    public final s24 K;
    public boolean K0;
    public TLRPC.ChatFull K1;
    public int K2;
    public final fu L;
    public boolean L0;
    public boolean L1;
    public boolean L2;
    public final bs4 M;
    public final m34 M0;
    public int M1;
    public ofa M2;
    public final fu N;
    public AnimatorSet N0;
    public final st9 N1;
    public ofa N2;
    public final bs4 O;
    public final xb O0;
    public boolean O1;
    public boolean O2;
    public final View P;
    public z24 P0;
    public int P1;
    public AnimatorSet P2;
    public final f34 Q;
    public boolean Q0;
    public boolean Q1;
    public q14 Q2;
    public final t24 R;
    public final int[] R0;
    public boolean R1;
    public final k14 R2;
    public final c34 S;
    public final ObjectAnimator[] S0;
    public b44 S1;
    public boolean S2;
    public final s34 T;
    public boolean T0;
    public float T1;
    public boolean T2;
    public q44 U;
    public l24 U0;
    public float U1;
    public final ds4 V;
    public boolean V0;
    public float V1;
    public final s14 W;
    public boolean W0;
    public float W1;
    public String[] X0;
    public float X1;
    public final Drawable[] Y0;
    public boolean Y1;
    public final Drawable[] Z0;
    public final e Z1;
    public final dn0 a;
    public AnimatorSet a0;
    public final Drawable[] a1;
    public final hvb a2;
    public final dn0 b;
    public final p07 b0;
    public final String[] b1;
    public final avb b2;
    public int c;
    public final p07 c0;
    public final int c1;
    public final avb c2;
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
    public final hw3 g2;
    public final h24 h;
    public final u14 h0;
    public boolean h1;
    public final o24 h2;
    public final v14 i0;
    public TLRPC.TL_messages_stickerSet i1;
    public boolean i2;
    public final y34 j0;
    public ArrayList j1;
    public final boolean j2;
    public final x34 k0;
    public ArrayList k1;
    public final ws3 k2;
    public final a44 l0;
    public ArrayList l1;
    public final ks0 l2;
    public final HashMap m0;
    public ArrayList m1;
    public final h35 m2;
    public final FrameLayout n;
    public final o14 n0;
    public final ArrayList n1;
    public final n25 n2;
    public final x34 o0;
    public final ArrayList o1;
    public boolean o2;
    public final x14 p0;
    public final ArrayList p1;
    public boolean p2;
    public final a34 q0;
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
    public t34 u1;
    public int u2;
    public boolean v0;
    public long v1;
    public long v2;
    public final View w;
    public boolean w0;
    public boolean w1;
    public boolean w2;
    public final d18 x;
    public boolean x0;
    public boolean x1;
    public boolean x2;
    public final i24 y;
    public final y14 y0;
    public final TLRPC.StickerSetCovered[] y1;
    public final Rect y2;
    public final k44 z0;
    public final LongSparseArray z1;
    public final GradientDrawable z2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v75, types: [hd9, o14] */
    /* JADX WARN: Type inference failed for: r6v120, types: [hd9, o14] */
    public s44(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z5, final hvb hvbVar, boolean z6, boolean z7) {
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
        k14 k14Var;
        boolean z8;
        int i;
        s24 s24Var;
        boolean z9;
        Context context2;
        final hvb hvbVar2;
        h35 h35Var;
        ArrayList arrayList;
        n25 n25Var;
        c34 c34Var;
        int i2;
        int i3;
        boolean z10;
        c34 c34Var2;
        boolean z11;
        boolean z12;
        jm0 jm0Var;
        j63 j63Var = j63.h;
        this.a = new dn0(0, this, j63Var, 320L, false);
        this.b = new dn0(1, this, j63Var, 320L, false);
        this.c = 2;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        this.e = new ArrayList();
        this.d0 = true;
        this.l0 = new a44(this);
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
        int i4 = nic.t0;
        this.d1 = i4;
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
        this.g2 = new hw3(this, (byte) 2);
        this.h2 = new o24(this);
        this.i2 = true;
        n25 n25Var2 = new n25();
        this.n2 = n25Var2;
        this.r2 = -1.0f;
        this.t2 = -1;
        this.u2 = -1;
        this.v2 = -1L;
        this.w2 = false;
        this.x2 = true;
        this.y2 = new Rect();
        this.z2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.E2 = new dn0(0, new l14(this, (byte) 3), j63Var, 380L, true);
        this.R2 = new k14(this, (byte) 1);
        this.S2 = false;
        this.v0 = z5;
        this.Z1 = eVar;
        this.d2 = z;
        this.a2 = hvbVar;
        this.j2 = z7;
        h35 h35Var2 = new h35();
        this.m2 = h35Var2;
        h35Var2.a(x(lvb.d6));
        if (z6) {
            s(true);
        }
        mo2.o(x(lvb.Nl), 30);
        int M = pl.M(50.0f);
        this.c1 = M;
        this.e0 = z4;
        if (z7) {
            x = t(0.4f);
            x2 = t(0.8f);
        } else {
            x = x(lvb.Jf);
            x2 = x(lvb.Gf);
        }
        avb V = lvb.V(context, R.drawable.smiles_tab_smiles, x, x2);
        if (z7) {
            x3 = t(0.4f);
            x4 = t(0.8f);
        } else {
            x3 = x(lvb.Jf);
            x4 = x(lvb.Gf);
        }
        avb V2 = lvb.V(context, R.drawable.smiles_tab_gif, x3, x4);
        if (z7) {
            x5 = t(0.4f);
            x6 = t(0.8f);
        } else {
            x5 = x(lvb.Jf);
            x6 = x(lvb.Gf);
        }
        this.Y0 = new Drawable[]{V, V2, lvb.V(context, R.drawable.smiles_tab_stickers, x5, x6)};
        if (z7) {
            x7 = t(0.4f);
            x8 = t(0.8f);
        } else {
            x7 = x(lvb.Ef);
            x8 = x(lvb.Gf);
        }
        avb V3 = lvb.V(context, R.drawable.msg_emoji_recent, x7, x8);
        if (z7) {
            x9 = t(0.4f);
            x10 = t(0.8f);
        } else {
            x9 = x(lvb.Ef);
            x10 = x(lvb.Gf);
        }
        avb V4 = lvb.V(context, R.drawable.emoji_tabs_faves, x9, x10);
        if (z7) {
            x11 = t(0.4f);
            x12 = t(0.8f);
        } else {
            x11 = x(lvb.Ef);
            x12 = x(lvb.Gf);
        }
        avb V5 = lvb.V(context, R.drawable.emoji_tabs_new3, x11, x12);
        if (z7) {
            x13 = t(0.4f);
            x14 = t(0.8f);
        } else {
            x13 = x(lvb.Ef);
            x14 = x(lvb.Gf);
        }
        avb V6 = lvb.V(context, R.drawable.emoji_tabs_new1, x13, x14);
        this.b2 = V6;
        int i5 = lvb.If;
        avb V7 = lvb.V(context, R.drawable.emoji_tabs_new2, x(i5), x(i5));
        this.c2 = V7;
        this.Z0 = new Drawable[]{V3, V4, V5, new LayerDrawable(new Drawable[]{V6, V7})};
        if (z7) {
            x15 = t(0.4f);
            x16 = t(0.8f);
        } else {
            x15 = x(lvb.Ef);
            x16 = x(lvb.Gf);
        }
        avb V8 = lvb.V(context, R.drawable.msg_emoji_recent, x15, x16);
        if (z7) {
            x17 = t(0.4f);
            x18 = t(0.8f);
        } else {
            x17 = x(lvb.Ef);
            x18 = x(lvb.Gf);
        }
        this.a1 = new Drawable[]{V8, lvb.V(context, R.drawable.stickers_gifs_trending, x17, x18)};
        this.b1 = new String[]{ag6.M0(2131751152, null), ag6.M0(2131751151, null), ag6.M0(2131751150, null), ag6.M0(2131751149, null), ag6.M0(2131751148, null), ag6.M0(2131751147, null), ag6.M0(2131751146, null), ag6.M0(2131751145, null)};
        this.K1 = chatFull;
        Paint paint = new Paint(1);
        this.t1 = paint;
        paint.setColor(x(lvb.Sf));
        float M2 = pl.M(6.0f);
        gj gjVar = ppc.a;
        this.N1 = new st9(M2);
        s24 s24Var2 = new s24(this, context);
        this.K = s24Var2;
        o44 o44Var = new o44();
        o44Var.a = (byte) 0;
        o44Var.b = s24Var2;
        arrayList2.add(o44Var);
        if (z) {
            sw6.d0(i4).D(5);
            sw6.d0(i4).y();
            this.f2 = new PorterDuffColorFilter(x(lvb.Fi), PorterDuff.Mode.SRC_IN);
        }
        f34 f34Var = new f34(this, context);
        this.Q = f34Var;
        n25Var2.b(f34Var);
        yd3 yd3Var = new yd3();
        yd3Var.c = (short) 220;
        yd3Var.e = (short) 220;
        yd3Var.f = (short) 160;
        yd3Var.g = (short) 160;
        yd3Var.i = j63.g;
        f34Var.setItemAnimator(yd3Var);
        final byte b = 0;
        f34Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: m14
            public final /* synthetic */ s44 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b2 = b;
                s44 s44Var = this.b;
                switch (b2) {
                    case 0:
                        oy2 e = oy2.e();
                        f34 f34Var2 = s44Var.Q;
                        s44Var.getMeasuredHeight();
                        return e.i(motionEvent, f34Var2, null, s44Var.h2, hvbVar);
                    case 1:
                        return oy2.e().i(motionEvent, s44Var.i0, s44Var.n0, s44Var.h2, hvbVar);
                    default:
                        oy2 e2 = oy2.e();
                        a24 a24Var = s44Var.E0;
                        s44Var.getMeasuredHeight();
                        return e2.i(motionEvent, a24Var, s44Var.B0, s44Var.h2, hvbVar);
                }
            }
        });
        f34Var.setOnItemLongClickListener(new l14(this, (byte) 1));
        f34Var.setInstantClick(true);
        t24 t24Var = new t24(this);
        this.R = t24Var;
        f34Var.setLayoutManager(t24Var);
        f34Var.setTopGlowOffset(pl.M(38.0f));
        f34Var.setBottomGlowOffset(pl.M(36.0f));
        f34Var.setPadding(pl.M(5.0f), pl.M(36.0f), pl.M(5.0f), pl.M(44.0f));
        int i6 = lvb.zf;
        jwb.l(f34Var, 21, i6, hvbVar);
        f34Var.setItemSelectorColorProvider(new zt3((byte) 8));
        f34Var.setClipToPadding(false);
        t24Var.O = new u24(this);
        c34 c34Var3 = new c34(this);
        this.S = c34Var3;
        f34Var.setAdapter(c34Var3);
        f34Var.i(new xr(this, (byte) 5));
        this.T = new s34(this, context);
        s24Var2.addView(f34Var, j0f.c(-1.0f, -1));
        p07 p07Var = new p07(f34Var, t24Var);
        this.c0 = p07Var;
        p07Var.r = new v24(this);
        f34Var.setOnScrollListener(new w24(this));
        if (eVar != null) {
            k14Var = new k14(this, (byte) 2);
            i = -1;
            s24Var = s24Var2;
            z9 = z7;
            context2 = context;
            hvbVar2 = hvbVar;
            h35Var = h35Var2;
            arrayList = arrayList2;
            n25Var = n25Var2;
            c34Var = c34Var3;
            i2 = i5;
            i3 = 5;
            z8 = z;
        } else {
            k14Var = null;
            z8 = z;
            i = -1;
            s24Var = s24Var2;
            z9 = z7;
            context2 = context;
            hvbVar2 = hvbVar;
            h35Var = h35Var2;
            arrayList = arrayList2;
            n25Var = n25Var2;
            c34Var = c34Var3;
            i2 = i5;
            i3 = 5;
        }
        x24 x24Var = new x24(this, context2, hvbVar2, z8, k14Var, z9);
        this.J = x24Var;
        if (z4) {
            s14 s14Var = new s14(this, context2);
            this.W = s14Var;
            s24Var.addView(s14Var, new FrameLayout.LayoutParams(i, pl.g1() + M));
            s14Var.d.setOnFocusChangeListener(new t14(this));
            ds4 ds4Var = new ds4(context2, hvbVar2);
            this.V = ds4Var;
            ds4Var.setVisibility(8);
            final byte b2 = 0;
            ds4Var.setOnBackClickListener(new View.OnClickListener(this) { // from class: n14
                public final /* synthetic */ s44 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    s44 s44Var = this.b;
                    switch (b3) {
                        case 0:
                            s34 s34Var = s44Var.T;
                            n34 n34Var = s34Var.c;
                            int childCount = n34Var.getChildCount();
                            for (int i7 = 0; i7 < childCount; i7++) {
                                ((cs4) n34Var.getChildAt(i7)).a(false, true);
                            }
                            s34Var.d = 0L;
                            s34Var.G.b.a(false, true);
                            s34Var.f();
                            break;
                        case 1:
                            n44 n44Var = s44Var.A0;
                            n34 n34Var2 = n44Var.c;
                            int childCount2 = n34Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((cs4) n34Var2.getChildAt(i8)).a(false, true);
                            }
                            n44Var.d = 0L;
                            n44Var.R.a.a(false, true);
                            n44Var.f();
                            break;
                        case 2:
                            t34 t34Var = s44Var.u1;
                            if (t34Var != null) {
                                t34Var.v();
                                break;
                            }
                            break;
                        default:
                            int currentItem = s44Var.h.getCurrentItem();
                            g44 g44Var = currentItem == 0 ? s44Var.W : currentItem == 1 ? s44Var.p0 : s44Var.H0;
                            if (g44Var != null) {
                                e44 e44Var = g44Var.d;
                                e44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                e44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                e44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                break;
                            }
                            break;
                    }
                }
            });
            s24Var.addView(ds4Var, new FrameLayout.LayoutParams(i, M));
        }
        if (Color.alpha(x(i6)) >= 255) {
            jwb.h(i6, hvbVar2, x24Var);
        }
        c34Var.G(true);
        x24Var.p(getEmojipacks());
        s24Var.addView(x24Var, j0f.c(36.0f, i));
        View view = new View(context2);
        this.P = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i7 = lvb.Cf;
        jwb.h(i7, hvbVar2, view);
        c34 c34Var4 = c34Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, pl.g1(), 51);
        layoutParams.topMargin = pl.M(36.0f);
        s24Var.addView(view, layoutParams);
        bs4 bs4Var = new bs4(context2, hvbVar2);
        this.M = bs4Var;
        fu fuVar = new fu(context2, hvbVar2, (byte) 15);
        this.L = fuVar;
        fuVar.setVisibility(8);
        fuVar.addView(bs4Var, j0f.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        s24Var.addView(fuVar, j0f.e(i, -2, 80));
        if (z2) {
            n1a n1aVar = n1a.b;
            if (z3) {
                u14 u14Var = new u14(this, context2);
                this.h0 = u14Var;
                o44 o44Var2 = new o44();
                o44Var2.a = (byte) 1;
                o44Var2.b = u14Var;
                arrayList.add(o44Var2);
                v14 v14Var = new v14(this, context2);
                this.i0 = v14Var;
                n25Var.b(v14Var);
                v14Var.setClipToPadding(false);
                y34 y34Var = new y34(this);
                this.j0 = y34Var;
                v14Var.setLayoutManager(y34Var);
                v14Var.i(new w14(this));
                v14Var.setPadding(0, M, 0, pl.M(44.0f) + this.q2);
                ((eta) v14Var.getItemAnimator()).m = false;
                x34 x34Var = new x34(this, context2, true, ConnectionsManager.DEFAULT_DATACENTER_ID);
                this.o0 = x34Var;
                v14Var.setAdapter(x34Var);
                this.k0 = new x34(this, context2, false, 0);
                v14Var.setOnScrollListener(new r44(this, 2));
                final byte b3 = 1;
                v14Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: m14
                    public final /* synthetic */ s44 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b22 = b3;
                        s44 s44Var = this.b;
                        switch (b22) {
                            case 0:
                                oy2 e = oy2.e();
                                f34 f34Var2 = s44Var.Q;
                                s44Var.getMeasuredHeight();
                                return e.i(motionEvent, f34Var2, null, s44Var.h2, hvbVar2);
                            case 1:
                                return oy2.e().i(motionEvent, s44Var.i0, s44Var.n0, s44Var.h2, hvbVar2);
                            default:
                                oy2 e2 = oy2.e();
                                a24 a24Var = s44Var.E0;
                                s44Var.getMeasuredHeight();
                                return e2.i(motionEvent, a24Var, s44Var.B0, s44Var.h2, hvbVar2);
                        }
                    }
                });
                final byte b4 = 0;
                ?? r6 = new hd9(this) { // from class: o14
                    public final /* synthetic */ s44 b;

                    {
                        this.b = this;
                    }

                    @Override // hd9
                    public final void c(int i8, View view2) {
                        byte b5 = b4;
                        s44 s44Var = this.b;
                        switch (b5) {
                            case 0:
                                v14 v14Var2 = s44Var.i0;
                                x34 x34Var2 = s44Var.k0;
                                x34 x34Var3 = s44Var.o0;
                                if (s44Var.u1 != null) {
                                    x34Var3.getClass();
                                    ArrayList arrayList3 = x34Var3.y;
                                    if (v14Var2.getAdapter() != x34Var3) {
                                        if (v14Var2.getAdapter() == x34Var2 && i8 >= 0 && i8 < x34Var2.y.size()) {
                                            s44Var.u1.u(view2, x34Var2.y.get(i8), x34Var2.x, x34Var2.n, true, 0, 0);
                                            s44Var.X();
                                            break;
                                        }
                                    } else if (i8 >= 0) {
                                        int i9 = x34Var3.I;
                                        if (i8 >= i9) {
                                            int i10 = i9 > 0 ? (i8 - i9) - 1 : i8;
                                            if (i10 >= 0 && i10 < arrayList3.size()) {
                                                s44Var.u1.u(view2, arrayList3.get(i10), null, x34Var3.n, true, 0, 0);
                                                break;
                                            }
                                        } else {
                                            s44Var.u1.u(view2, s44Var.j1.get(i8), null, "gif", true, 0, 0);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                yd9 adapter = s44Var.E0.getAdapter();
                                n44 n44Var = s44Var.A0;
                                String str = adapter == n44Var ? n44Var.O : null;
                                if (view2 instanceof eab) {
                                    eab eabVar = (eab) view2;
                                    if (eabVar.getSticker() != null && e97.X3(eabVar.getSticker()) && !nic.h(k5.a(s44Var.d1).a).p()) {
                                        oy2.e().n(eabVar);
                                        break;
                                    } else {
                                        oy2.e().k();
                                        if (!eabVar.r) {
                                            eabVar.r = true;
                                            eabVar.n = 0.5f;
                                            eabVar.y = 0L;
                                            dab dabVar = eabVar.a;
                                            dabVar.setAlpha(0.5f * eabVar.I);
                                            dabVar.invalidate();
                                            eabVar.s = System.currentTimeMillis();
                                            eabVar.invalidate();
                                            s44Var.u1.x(eabVar, eabVar.getSticker(), str, eabVar.getParentObject(), eabVar.getSendAnimationData(), true, 0);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                };
                this.n0 = r6;
                v14Var.setOnItemClickListener((hd9) r6);
                u14Var.addView(v14Var, j0f.c(-1.0f, -1));
                x14 x14Var = new x14(this, context2);
                this.p0 = x14Var;
                u14Var.addView(x14Var, new FrameLayout.LayoutParams(-1, pl.g1() + M));
                a34 a34Var = new a34(this, context2, hvbVar2);
                this.q0 = a34Var;
                a34Var.setType(n1aVar);
                a34Var.setUnderlineHeight(pl.g1());
                a34Var.setIndicatorColor(x(i2));
                a34Var.setUnderlineColor(x(i7));
                jwb.h(i6, hvbVar2, a34Var);
                W();
                a34Var.setDelegate(new l14(this, (byte) 2));
                x34Var.F("", "", true, true, true);
            }
            y14 y14Var = new y14(this, context2, z5);
            this.y0 = y14Var;
            sw6.d0(i4).D(0);
            sw6.d0(i4).z();
            a24 a24Var = new a24(this, context2);
            this.E0 = a24Var;
            n25Var.b(a24Var);
            b24 b24Var = new b24(this);
            this.F0 = b24Var;
            a24Var.setLayoutManager(b24Var);
            b24Var.O = new c24(this);
            a24Var.setPadding(0, pl.M(36.0f), 0, pl.M(44.0f));
            a24Var.setClipToPadding(false);
            o44 o44Var3 = new o44();
            final byte b5 = 2;
            o44Var3.a = (byte) 2;
            o44Var3.b = y14Var;
            arrayList.add(o44Var3);
            this.A0 = new n44(this, context2);
            k44 k44Var = new k44(this, context2);
            this.z0 = k44Var;
            a24Var.setAdapter(k44Var);
            a24Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: m14
                public final /* synthetic */ s44 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b22 = b5;
                    s44 s44Var = this.b;
                    switch (b22) {
                        case 0:
                            oy2 e = oy2.e();
                            f34 f34Var2 = s44Var.Q;
                            s44Var.getMeasuredHeight();
                            return e.i(motionEvent, f34Var2, null, s44Var.h2, hvbVar2);
                        case 1:
                            return oy2.e().i(motionEvent, s44Var.i0, s44Var.n0, s44Var.h2, hvbVar2);
                        default:
                            oy2 e2 = oy2.e();
                            a24 a24Var2 = s44Var.E0;
                            s44Var.getMeasuredHeight();
                            return e2.i(motionEvent, a24Var2, s44Var.B0, s44Var.h2, hvbVar2);
                    }
                }
            });
            final byte b6 = 1;
            ?? r4 = new hd9(this) { // from class: o14
                public final /* synthetic */ s44 b;

                {
                    this.b = this;
                }

                @Override // hd9
                public final void c(int i8, View view2) {
                    byte b52 = b6;
                    s44 s44Var = this.b;
                    switch (b52) {
                        case 0:
                            v14 v14Var2 = s44Var.i0;
                            x34 x34Var2 = s44Var.k0;
                            x34 x34Var3 = s44Var.o0;
                            if (s44Var.u1 != null) {
                                x34Var3.getClass();
                                ArrayList arrayList3 = x34Var3.y;
                                if (v14Var2.getAdapter() != x34Var3) {
                                    if (v14Var2.getAdapter() == x34Var2 && i8 >= 0 && i8 < x34Var2.y.size()) {
                                        s44Var.u1.u(view2, x34Var2.y.get(i8), x34Var2.x, x34Var2.n, true, 0, 0);
                                        s44Var.X();
                                        break;
                                    }
                                } else if (i8 >= 0) {
                                    int i9 = x34Var3.I;
                                    if (i8 >= i9) {
                                        int i10 = i9 > 0 ? (i8 - i9) - 1 : i8;
                                        if (i10 >= 0 && i10 < arrayList3.size()) {
                                            s44Var.u1.u(view2, arrayList3.get(i10), null, x34Var3.n, true, 0, 0);
                                            break;
                                        }
                                    } else {
                                        s44Var.u1.u(view2, s44Var.j1.get(i8), null, "gif", true, 0, 0);
                                        break;
                                    }
                                }
                            }
                            break;
                        default:
                            yd9 adapter = s44Var.E0.getAdapter();
                            n44 n44Var = s44Var.A0;
                            String str = adapter == n44Var ? n44Var.O : null;
                            if (view2 instanceof eab) {
                                eab eabVar = (eab) view2;
                                if (eabVar.getSticker() != null && e97.X3(eabVar.getSticker()) && !nic.h(k5.a(s44Var.d1).a).p()) {
                                    oy2.e().n(eabVar);
                                    break;
                                } else {
                                    oy2.e().k();
                                    if (!eabVar.r) {
                                        eabVar.r = true;
                                        eabVar.n = 0.5f;
                                        eabVar.y = 0L;
                                        dab dabVar = eabVar.a;
                                        dabVar.setAlpha(0.5f * eabVar.I);
                                        dabVar.invalidate();
                                        eabVar.s = System.currentTimeMillis();
                                        eabVar.invalidate();
                                        s44Var.u1.x(eabVar, eabVar.getSticker(), str, eabVar.getParentObject(), eabVar.getSendAnimationData(), true, 0);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            };
            this.B0 = r4;
            a24Var.setOnItemClickListener((hd9) r4);
            jwb.l(a24Var, 21, i6, hvbVar2);
            y14Var.addView(a24Var);
            this.b0 = new p07(a24Var, b24Var);
            e24 e24Var = new e24(this, context2);
            this.H0 = e24Var;
            y14Var.addView(e24Var, new FrameLayout.LayoutParams(-1, pl.g1() + M));
            ds4 ds4Var2 = new ds4(context2, hvbVar2);
            this.I0 = ds4Var2;
            ds4Var2.setVisibility(8);
            final byte b7 = 1;
            ds4Var2.setOnBackClickListener(new View.OnClickListener(this) { // from class: n14
                public final /* synthetic */ s44 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b32 = b7;
                    s44 s44Var = this.b;
                    switch (b32) {
                        case 0:
                            s34 s34Var = s44Var.T;
                            n34 n34Var = s34Var.c;
                            int childCount = n34Var.getChildCount();
                            for (int i72 = 0; i72 < childCount; i72++) {
                                ((cs4) n34Var.getChildAt(i72)).a(false, true);
                            }
                            s34Var.d = 0L;
                            s34Var.G.b.a(false, true);
                            s34Var.f();
                            break;
                        case 1:
                            n44 n44Var = s44Var.A0;
                            n34 n34Var2 = n44Var.c;
                            int childCount2 = n34Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((cs4) n34Var2.getChildAt(i8)).a(false, true);
                            }
                            n44Var.d = 0L;
                            n44Var.R.a.a(false, true);
                            n44Var.f();
                            break;
                        case 2:
                            t34 t34Var = s44Var.u1;
                            if (t34Var != null) {
                                t34Var.v();
                                break;
                            }
                            break;
                        default:
                            int currentItem = s44Var.h.getCurrentItem();
                            g44 g44Var = currentItem == 0 ? s44Var.W : currentItem == 1 ? s44Var.p0 : s44Var.H0;
                            if (g44Var != null) {
                                e44 e44Var = g44Var.d;
                                e44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                e44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                e44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                break;
                            }
                            break;
                    }
                }
            });
            y14Var.addView(ds4Var2, new FrameLayout.LayoutParams(-1, M));
            z10 = z5;
            f24 f24Var = new f24(this, context2, hvbVar2, eVar, z10);
            this.C0 = f24Var;
            f24Var.setDragEnabled(true);
            f24Var.setWillNotDraw(false);
            f24Var.setType(n1aVar);
            f24Var.setUnderlineHeight(a24Var.canScrollVertically(-1) ? pl.g1() : 0);
            f24Var.setIndicatorColor(x(i2));
            f24Var.setUnderlineColor(x(i7));
            if (viewGroup == null || !z10) {
                y14Var.addView(f24Var, j0f.e(-1, 36, 51));
            } else {
                g24 g24Var = new g24(this, context2);
                this.D0 = g24Var;
                g24Var.addView(f24Var, j0f.e(-1, 36, 51));
                viewGroup.addView(g24Var, j0f.c(-2.0f, -1));
            }
            Y(true);
            f24Var.setDelegate(new l14(this, (byte) 4));
            a24Var.setOnScrollListener(new r44(this, 0));
            bs4 bs4Var2 = new bs4(context2, hvbVar2);
            this.O = bs4Var2;
            fu fuVar2 = new fu(context2, hvbVar2, (byte) 15);
            this.N = fuVar2;
            fuVar2.setVisibility(8);
            fuVar2.addView(bs4Var2, j0f.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            y14Var.addView(fuVar2, j0f.e(-1, -2, 80));
        } else {
            z10 = z5;
        }
        this.e.clear();
        this.e.addAll(this.d);
        h24 h24Var = new h24(this, context2);
        this.h = h24Var;
        h24Var.b(new f25(n25Var, h24Var));
        h24Var.setOverScrollMode(2);
        m34 m34Var = new m34(this);
        this.M0 = m34Var;
        h24Var.setAdapter(m34Var);
        i24 i24Var = new i24(this, context2);
        this.y = i24Var;
        i24Var.setHapticFeedbackEnabled(true);
        i24Var.setImageResource(R.drawable.smiles_tab_clear);
        int t = z7 ? t(0.6f) : x(lvb.Jf);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        i24Var.setColorFilter(new PorterDuffColorFilter(t, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        i24Var.setScaleType(scaleType);
        i24Var.setContentDescription(ag6.M0(2131754916, null));
        i24Var.setFocusable(true);
        i24Var.setOnClickListener(new j24());
        x6f.a(i24Var);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, j0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (pl.g1() / pl.p) + 40.0f));
        } else {
            addView(frameLayout, j0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.s = frameLayout2;
        addView(frameLayout2, j0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n = frameLayout3;
        View view2 = new View(context2);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, pl.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, j0f.e(-1, 48, 80));
            frameLayout3.addView(i24Var, j0f.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context2);
                this.E = imageView;
                imageView.setImageResource(R.drawable.smiles_tab_settings);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(lvb.Jf), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(ag6.M0(2131745167, null));
                x6f.a(imageView);
                frameLayout3.addView(imageView, j0f.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                final byte b8 = 2;
                imageView.setOnClickListener(new View.OnClickListener(this) { // from class: n14
                    public final /* synthetic */ s44 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b32 = b8;
                        s44 s44Var = this.b;
                        switch (b32) {
                            case 0:
                                s34 s34Var = s44Var.T;
                                n34 n34Var = s34Var.c;
                                int childCount = n34Var.getChildCount();
                                for (int i72 = 0; i72 < childCount; i72++) {
                                    ((cs4) n34Var.getChildAt(i72)).a(false, true);
                                }
                                s34Var.d = 0L;
                                s34Var.G.b.a(false, true);
                                s34Var.f();
                                break;
                            case 1:
                                n44 n44Var = s44Var.A0;
                                n34 n34Var2 = n44Var.c;
                                int childCount2 = n34Var2.getChildCount();
                                for (int i8 = 0; i8 < childCount2; i8++) {
                                    ((cs4) n34Var2.getChildAt(i8)).a(false, true);
                                }
                                n44Var.d = 0L;
                                n44Var.R.a.a(false, true);
                                n44Var.f();
                                break;
                            case 2:
                                t34 t34Var = s44Var.u1;
                                if (t34Var != null) {
                                    t34Var.v();
                                    break;
                                }
                                break;
                            default:
                                int currentItem = s44Var.h.getCurrentItem();
                                g44 g44Var = currentItem == 0 ? s44Var.W : currentItem == 1 ? s44Var.p0 : s44Var.H0;
                                if (g44Var != null) {
                                    e44 e44Var = g44Var.d;
                                    e44Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    e44Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    e44Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
            d18 d18Var = new d18(context2, hvbVar2);
            this.x = d18Var;
            d18Var.setViewPager(h24Var);
            d18Var.setShouldExpand(false);
            d18Var.setIndicatorHeight(pl.M(3.0f));
            d18Var.setIndicatorColor(mo2.o(x(lvb.Gf), 20));
            d18Var.setUnderlineHeight(0);
            d18Var.setTabPaddingLeftRight(pl.M(11.0f));
            d18Var.setPadding(pl.M(4.0f), pl.M(11.0f), pl.M(4.0f), pl.M(11.0f));
            frameLayout3.addView(d18Var, j0f.e(-2, 48, 81));
            d18Var.setOnPageChangeListener(new k24(this, z10));
            ImageView imageView2 = new ImageView(context2);
            this.F = imageView2;
            imageView2.setImageResource(R.drawable.smiles_tab_search);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(lvb.Jf), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(ag6.M0(2131745508, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, j0f.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            final byte b9 = 3;
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: n14
                public final /* synthetic */ s44 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view22) {
                    byte b32 = b9;
                    s44 s44Var = this.b;
                    switch (b32) {
                        case 0:
                            s34 s34Var = s44Var.T;
                            n34 n34Var = s34Var.c;
                            int childCount = n34Var.getChildCount();
                            for (int i72 = 0; i72 < childCount; i72++) {
                                ((cs4) n34Var.getChildAt(i72)).a(false, true);
                            }
                            s34Var.d = 0L;
                            s34Var.G.b.a(false, true);
                            s34Var.f();
                            break;
                        case 1:
                            n44 n44Var = s44Var.A0;
                            n34 n34Var2 = n44Var.c;
                            int childCount2 = n34Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((cs4) n34Var2.getChildAt(i8)).a(false, true);
                            }
                            n44Var.d = 0L;
                            n44Var.R.a.a(false, true);
                            n44Var.f();
                            break;
                        case 2:
                            t34 t34Var = s44Var.u1;
                            if (t34Var != null) {
                                t34Var.v();
                                break;
                            }
                            break;
                        default:
                            int currentItem = s44Var.h.getCurrentItem();
                            g44 g44Var = currentItem == 0 ? s44Var.W : currentItem == 1 ? s44Var.p0 : s44Var.H0;
                            if (g44Var != null) {
                                e44 e44Var = g44Var.d;
                                e44Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                e44Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                e44Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            addView(frameLayout3, j0f.d(56, 48.0f, (ag6.a0 ? 3 : i3) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            fg0 h0 = lvb.h0(pl.M(56.0f), x(i6), x(i6));
            x6f.a(i24Var);
            i24Var.setPadding(0, 0, pl.M(2.0f), 0);
            i24Var.setBackground(h0);
            i24Var.setContentDescription(ag6.M0(2131754916, null));
            i24Var.setFocusable(true);
            frameLayout3.addView(i24Var, j0f.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(h24Var, 0, j0f.e(-1, -1, 51));
        xb xbVar = new xb(context2, (byte) 18);
        this.O0 = xbVar;
        int M3 = pl.M(6.0f);
        int i8 = lvb.hg;
        ShapeDrawable b0 = lvb.b0(M3, x(i8));
        fwb M4 = jwb.M(i8);
        xbVar.setBackground(b0);
        jwb.j(xbVar, b0, M4, null, hvbVar2);
        jwb.X(xbVar, lvb.gg, hvbVar2);
        xbVar.setPadding(pl.M(12.0f), pl.M(7.0f), pl.M(12.0f), pl.M(7.0f));
        char c = 16;
        xbVar.setGravity(16);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setVisibility(4);
        addView(xbVar, j0f.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.D1 = pl.M(pl.Q1() ? 40.0f : 32.0f);
        Field field = gz3.f;
        gz3 gz3Var = new gz3(new fz3(context2, hvbVar2));
        Field field2 = gz3.f;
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
            gz3.f = field2;
        }
        if (field2 != null) {
            try {
                gz3Var.a = (ViewTreeObserver.OnScrollChangedListener) field2.get(gz3Var);
                gz3.f.set(gz3Var, gz3.g);
            } catch (Exception unused3) {
                gz3Var.a = null;
            }
        }
        this.C1 = gz3Var;
        gz3Var.c.setOnSelectionUpdateListener(new ba2(this, (byte) 24));
        this.B1 = kh7.d1().getInt("selected_page", 0);
        HashMap hashMap = ux3.h;
        if (!ux3.k) {
            ux3.k = true;
            SharedPreferences d1 = kh7.d1();
            try {
                hashMap.clear();
                if (d1.contains("emojis")) {
                    String string = d1.getString("emojis", "");
                    if (string != null && string.length() > 0) {
                        String[] split = string.split(",");
                        int length = split.length;
                        int i9 = 0;
                        while (i9 < length) {
                            String[] split2 = split[i9].split("=");
                            long longValue = Utilities.A(split2[0]).longValue();
                            char c2 = c;
                            StringBuilder sb = new StringBuilder();
                            String[] strArr = split;
                            int i10 = length;
                            int i11 = 0;
                            while (i11 < 4) {
                                int i12 = i11;
                                sb.insert(0, (char) longValue);
                                longValue >>= c2;
                                if (longValue == 0) {
                                    break;
                                } else {
                                    i11 = i12 + 1;
                                }
                            }
                            if (sb.length() > 0) {
                                hashMap.put(sb.toString(), Utilities.z(split2[1]));
                            }
                            i9++;
                            c = c2;
                            split = strArr;
                            length = i10;
                        }
                    }
                    d1.edit().remove("emojis").commit();
                    ux3.r();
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
                    int i13 = 0;
                    while (true) {
                        String[] strArr2 = ux3.o;
                        if (i13 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i13], Integer.valueOf(strArr2.length - i13));
                        i13++;
                    }
                    d1.edit().putBoolean("filled_default", true).commit();
                    ux3.r();
                }
                ux3.s();
            } catch (Exception e) {
                ef4.g(e, true);
            }
            try {
                String string3 = d1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        ux3.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z12 = true;
                ef4.g(e2, true);
                c34Var2 = c34Var4;
                z11 = false;
            }
        }
        c34Var2 = c34Var4;
        z11 = false;
        z12 = true;
        c34Var2.F(z11);
        H(z12, z2, z3, z11);
        if (Build.VERSION.SDK_INT >= 31) {
            ws3 ws3Var = new ws3(z11);
            this.k2 = ws3Var;
            n25Var.a(ws3Var);
            k35 k35Var = new k35(null);
            k35Var.f = h35Var;
            k35Var.d = ws3Var;
            k35Var.e = -2;
            jm0Var = new jm0(k35Var, k35Var, k35Var);
            jm0Var.k = true;
            int M5 = pl.M(rc6.e(262144) ? 8.0f : 48.0f);
            jm0Var.d = M5;
            jm0Var.e = M5;
            jm0Var.j = n25Var;
        } else {
            h35 h35Var3 = h35Var;
            jm0Var = new jm0(h35Var3, h35Var3, h35Var3);
            jm0Var.j = n25Var;
            this.k2 = null;
        }
        this.l2 = new ks0(this, (byte) 4);
        setBlurredBackgroundDrawableFactory(jm0Var);
        n25Var.i(this);
        n25Var.a = new l14(this, (byte) 0);
    }

    public static String c(String str, String str2) {
        String str3;
        boolean z = true;
        if (ft2.c(str) != null) {
            if (ft2.c(str) == null) {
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
        if (ux3.b(str)) {
            str = zt2.m(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = zt2.m(2, 0, str);
        } else if (length <= 3 || str.charAt(str.length() - 3) != 8205) {
            str3 = null;
        } else {
            str3 = str.substring(str.length() - 3);
            str = zt2.m(3, 0, str);
        }
        String i = a10.i(str, str2);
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

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            e24 e24Var = this.H0;
            e24Var.setAlpha(f3);
            e24Var.setVisibility(f3 > 0.0f ? 0 : 4);
            float f4 = 1.0f - f3;
            ds4 ds4Var = this.I0;
            ds4Var.setAlpha(f4);
            ds4Var.setTranslationY((-pl.M(15.0f)) * f3);
            ds4Var.setVisibility(f4 > 0.0f ? 0 : 4);
            fu fuVar = this.N;
            fuVar.setAlpha(f4);
            fuVar.setTranslationY(pl.M(30.0f) * f3);
            fuVar.setVisibility(f4 > 0.0f ? 0 : 4);
            S();
            this.y0.invalidate();
            return;
        }
        if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            s14 s14Var = this.W;
            s14Var.setAlpha(f5);
            s14Var.setVisibility(f5 > 0.0f ? 0 : 4);
            float f6 = 1.0f - f5;
            ds4 ds4Var2 = this.V;
            ds4Var2.setAlpha(f6);
            ds4Var2.setTranslationY((-pl.M(15.0f)) * f5);
            ds4Var2.setVisibility(f6 > 0.0f ? 0 : 4);
            fu fuVar2 = this.L;
            fuVar2.setAlpha(f6);
            fuVar2.setTranslationY(pl.M(30.0f) * f5);
            fuVar2.setVisibility(f6 > 0.0f ? 0 : 4);
            S();
            this.K.invalidate();
        }
    }

    public final void B(boolean z, boolean z2) {
        f44 f44Var;
        int i = this.B1;
        if (i != 0 && this.x1) {
            this.B1 = 0;
            i = 0;
        }
        if (i == 0 && this.w1) {
            this.B1 = 1;
            i = 1;
        }
        h24 h24Var = this.h;
        if (i == 0 || z || this.e.size() == 1) {
            L(true, false);
            Q(false, false);
            if (h24Var.getCurrentItem() != 0) {
                h24Var.x(0, !z);
            }
            if (z2) {
                pl.f3(new k14(this, (byte) 3), 350L);
            }
        } else {
            int i2 = this.B1;
            if (i2 == 1) {
                L(false, false);
                Q(this.v0 || this.w0, false);
                if (h24Var.getCurrentItem() != 2) {
                    h24Var.x(2, false);
                }
                f24 f24Var = this.C0;
                if (f24Var != null) {
                    this.T0 = true;
                    int i3 = this.H1;
                    if (i3 >= 0) {
                        f24Var.m(i3);
                    } else {
                        int i4 = this.G1;
                        if (i4 >= 0) {
                            f24Var.m(i4);
                        } else {
                            f24Var.m(this.F1);
                        }
                    }
                    this.T0 = false;
                    this.F0.g1(0, 0);
                }
            } else if (i2 == 2) {
                L(false, false);
                Q(false, false);
                if (h24Var.getCurrentItem() != 1) {
                    h24Var.x(1, false);
                }
                a34 a34Var = this.q0;
                if (a34Var != null) {
                    a34Var.m(0);
                }
                x14 x14Var = this.p0;
                if (x14Var != null && (f44Var = x14Var.r) != null) {
                    f44Var.O1(null);
                }
            }
        }
        M(true);
    }

    public final void C() {
        k44 k44Var = this.z0;
        if (k44Var != null) {
            k44Var.f();
        }
        n44 n44Var = this.A0;
        if (n44Var != null) {
            n44Var.f();
        }
        if (oy2.e().E) {
            oy2.e().b();
        }
        oy2.e().k();
    }

    public final void D(int i) {
        t34 t34Var = this.u1;
        if ((t34Var == null || !t34Var.z()) && i != 0) {
            HorizontalScrollView w = w(i);
            this.R0[i] = 0;
            w.setTranslationY(0.0f);
        }
    }

    public final void E(int i, int i2) {
        t24 t24Var = this.R;
        View m = t24Var.m(i);
        int K0 = t24Var.K0();
        if ((m == null && Math.abs(i - K0) > t24Var.J * 9.0f) || !tla.c()) {
            r3 = t24Var.K0() < i ? (byte) 0 : (byte) 1;
            p07 p07Var = this.c0;
            p07Var.b = r3;
            p07Var.n(i, i2, false, false);
            return;
        }
        this.K0 = true;
        gy3 gy3Var = new gy3(r3, this.Q.getContext(), this);
        gy3Var.a = i;
        gy3Var.p = i2;
        t24Var.v0(gy3Var);
    }

    public final void F(int i, int i2) {
        b24 b24Var = this.F0;
        View m = b24Var.m(i);
        int K0 = b24Var.K0();
        if (m != null || Math.abs(i - K0) <= 40) {
            this.K0 = true;
            this.E0.C0(i);
        } else {
            int i3 = b24Var.K0() < i ? 0 : 1;
            p07 p07Var = this.b0;
            p07Var.b = i3;
            p07Var.n(i, i2, false, false);
        }
    }

    public final void G(b44 b44Var, String str) {
        String str2;
        t34 t34Var;
        if (b44Var != null) {
            if (b44Var.getSpan() == null) {
                this.D2 = SystemClock.elapsedRealtime();
                M(true);
                String str3 = str != null ? str : (String) b44Var.getTag();
                new SpannableStringBuilder().append((CharSequence) str3);
                if (str != null) {
                    t34 t34Var2 = this.u1;
                    if (t34Var2 != null) {
                        t34Var2.m(ux3.c(str));
                        return;
                    }
                    return;
                }
                if (!b44Var.c && (str2 = (String) ux3.j.get(str3)) != null) {
                    str3 = c(str3, str2);
                }
                d(str3);
                t34 t34Var3 = this.u1;
                if (t34Var3 != null) {
                    t34Var3.m(ux3.c(str3));
                    return;
                }
                return;
            }
            if (this.u1 != null) {
                long j = b44Var.getSpan().documentId;
                TLRPC.Document document = b44Var.getSpan().document;
                g34 g34Var = b44Var.e;
                boolean z = g34Var != null && g34Var.i;
                if (document == null) {
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.r1;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        g34 g34Var2 = (g34) arrayList.get(i);
                        int i2 = 0;
                        while (true) {
                            ArrayList arrayList2 = g34Var2.c;
                            if (arrayList2 != null && i2 < arrayList2.size()) {
                                if (((TLRPC.Document) g34Var2.c.get(i2)).id == j) {
                                    document = (TLRPC.Document) g34Var2.c.get(i2);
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
                    document = em.e(i3, j);
                }
                String U = document != null ? e97.U(document) : null;
                if (e97.n3(document) || nic.h(i3).p() || (((t34Var = this.u1) != null && t34Var.h()) || this.V0 || z)) {
                    this.D2 = SystemClock.elapsedRealtime();
                    M(true);
                    d("animated_" + j);
                    this.u1.w(j, document, U, b44Var.c);
                    return;
                }
                M(false);
                e eVar = this.Z1;
                c41 b0 = eVar != null ? c41.b0(eVar) : new c41(this.r, this.a2);
                if (this.i2 || eVar == null) {
                    b0.r(document, pl.U2(ag6.M0(2131743460, null)), ag6.M0(2131746709, null), new k14(this, (byte) 4)).j();
                } else {
                    b0.K(R.raw.saved_messages, pl.U2(ag6.M0(2131743459, null)), ag6.M0(2131747491, null), new k14(this, (byte) 5)).j();
                }
                this.i2 = !this.i2;
            }
        }
    }

    public final void H(boolean z, boolean z2, boolean z3, boolean z4) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.d;
            if (i >= arrayList2.size()) {
                break;
            }
            if (((o44) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((o44) arrayList2.get(i));
            }
            if (((o44) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((o44) arrayList2.get(i));
            }
            if (((o44) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((o44) arrayList2.get(i));
            }
            i++;
        }
        d18 d18Var = this.x;
        if (d18Var != null) {
            pl.V3(d18Var, arrayList.size() > 1, 1.0f, true, z4);
        }
        h24 h24Var = this.h;
        if (h24Var != null) {
            h24Var.setAdapter(null);
            h24Var.setAdapter(this.M0);
            if (d18Var != null) {
                d18Var.setViewPager(h24Var);
            }
        }
    }

    public final void I(final bs4 bs4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        n44 n44Var;
        s34 s34Var;
        if (stickerSet != null) {
            if (!z || (s34Var = this.T) == null || s34Var.d == stickerSet.id) {
                if (z || (n44Var = this.A0) == null || n44Var.d == stickerSet.id) {
                    final boolean D0 = sw6.d0(this.d1).D0(stickerSet.id, true);
                    boolean z3 = stickerSet.masks;
                    if (D0) {
                        if (z3) {
                            G = ag6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                        } else {
                            boolean z4 = stickerSet.emojis;
                            int i = stickerSet.count;
                            G = z4 ? ag6.G(i, "RemoveManyEmojiCount", new Object[0]) : ag6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    } else if (z3) {
                        G = ag6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                    } else {
                        boolean z5 = stickerSet.emojis;
                        int i2 = stickerSet.count;
                        G = z5 ? ag6.G(i2, "AddManyEmojiCount", new Object[0]) : ag6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                    bs4Var.i(G, z2, true);
                    bs4Var.m0.a(!D0, z2);
                    bs4Var.setOnClickListener(new View.OnClickListener() { // from class: r14
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            s44 s44Var = s44.this;
                            sw6 d0 = sw6.d0(s44Var.d1);
                            Context context = s44Var.getContext();
                            int i3 = D0 ? 0 : 2;
                            e eVar = s44Var.Z1;
                            FrameLayout frameLayout = s44Var.s;
                            bs4 bs4Var2 = bs4Var;
                            TLObject tLObject2 = tLObject;
                            TLRPC.StickerSet stickerSet2 = stickerSet;
                            TLRPC.Document document2 = document;
                            boolean z6 = z;
                            d0.j2(context, tLObject2, document2, i3, eVar, frameLayout, false, true, new rda(s44Var, bs4Var2, tLObject2, stickerSet2, document2, z6), false);
                            s44Var.I(bs4Var2, tLObject2, stickerSet2, document2, z6, true);
                        }
                    });
                }
            }
        }
    }

    public final void K(long j, boolean z, boolean z2) {
        d18 d18Var = this.x;
        if (d18Var != null) {
            this.w1 = z;
            this.x1 = z2;
            if (z2 || z) {
                this.v1 = j;
            } else {
                this.v1 = 0L;
            }
            int i = z2 ? 2 : 0;
            LinearLayout linearLayout = d18Var.d;
            View childAt = i >= linearLayout.getChildCount() ? null : linearLayout.getChildAt(i);
            if (childAt != null) {
                childAt.setAlpha(this.v1 != 0 ? 0.15f : 1.0f);
                long j2 = this.v1;
                h24 h24Var = this.h;
                if (z2) {
                    if (j2 == 0 || h24Var.getCurrentItem() == 0) {
                        return;
                    }
                    L(true, true);
                    Q(false, true);
                    h24Var.x(0, false);
                    return;
                }
                if (j2 == 0 || h24Var.getCurrentItem() == 1) {
                    return;
                }
                L(false, true);
                Q(false, true);
                h24Var.x(1, false);
            }
        }
    }

    public final void L(boolean z, boolean z2) {
        i24 i24Var = this.y;
        Object tag = i24Var.getTag();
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
        i24Var.setTag(z ? null : 1);
        if (!z2) {
            i24Var.setAlpha(z ? 1.0f : 0.0f);
            i24Var.setScaleX(z ? 1.0f : 0.0f);
            i24Var.setScaleY(z ? 1.0f : 0.0f);
            i24Var.setVisibility(z ? (byte) 0 : (byte) 4);
            return;
        }
        if (z) {
            i24Var.setVisibility(0);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.G = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(i24Var, (Property<i24, Float>) View.ALPHA, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(i24Var, (Property<i24, Float>) View.SCALE_X, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(i24Var, (Property<i24, Float>) View.SCALE_Y, z ? 1.0f : 0.0f));
        this.G.setDuration(200L);
        this.G.setInterpolator(j63.g);
        this.G.addListener(new p24(this, z, r2));
        this.G.start();
    }

    public final void M(boolean z) {
        Integer num;
        this.I = 0.0f;
        t34 t34Var = this.u1;
        if (t34Var != null && t34Var.z()) {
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
        this.a0.setInterpolator(j63.g);
        this.a0.addListener(new ei2(this, (byte) 19));
        this.a0.start();
    }

    public final void O(boolean z) {
        for (int i = 0; i < 3; i++) {
            v95 u = u(i);
            int K0 = u.K0();
            if (z) {
                if (K0 == 1 || K0 == 2) {
                    u.m0(0);
                    D(i);
                }
            } else if (K0 == 0) {
                u.g1(0, 0);
            }
        }
    }

    public final void P(boolean z, boolean z2, boolean z3) {
        float f;
        float translationY;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.Chat M0 = kh7.s1(this.d1).M0(Long.valueOf(this.v1));
        if (M0 != null) {
            byte b = 0;
            xb xbVar = this.O0;
            if (z) {
                if (ne2.N(M0) || (tL_chatBannedRights = M0.default_banned_rights) == null || !(tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = M0.banned_rights;
                    if (tL_chatBannedRights2 == null) {
                        return;
                    }
                    if (!pl.D1(tL_chatBannedRights2)) {
                        if (z2) {
                            xbVar.setText(ag6.a0("AttachPlainRestricted", null, 2131753929, ag6.v(M0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = M0.banned_rights;
                        if (z3) {
                            xbVar.setText(ag6.a0("AttachGifRestricted", null, 2131753955, ag6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            xbVar.setText(ag6.a0("AttachStickersRestricted", null, 2131753920, ag6.v(tL_chatBannedRights3.until_date)));
                        }
                    } else if (z2) {
                        xbVar.setText(ag6.M0(2131753928, null));
                    } else if (z3) {
                        xbVar.setText(ag6.M0(2131753954, null));
                    } else {
                        xbVar.setText(ag6.M0(2131753919, null));
                    }
                } else {
                    e eVar = this.Z1;
                    if ((eVar instanceof bw1) && ((bw1) eVar).V4()) {
                        return;
                    }
                    if (z2) {
                        xbVar.setText(ag6.M0(2131749309, null));
                    } else if (z3) {
                        xbVar.setText(ag6.M0(2131749308, null));
                    } else {
                        xbVar.setText(ag6.M0(2131749302, null));
                    }
                }
                xbVar.setVisibility(0);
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
                f = xbVar.getAlpha();
            } else {
                f = 1.0f;
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(xbVar, (Property<xb, Float>) View.ALPHA, f, f3);
            if (z) {
                translationY = pl.M(12.0f);
            } else {
                translationY = xbVar.getTranslationY();
                f2 = pl.M(12.0f);
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(xbVar, (Property<xb, Float>) View.TRANSLATION_Y, translationY, f2));
            q14 q14Var = this.Q2;
            if (q14Var != null) {
                pl.r(q14Var);
            }
            if (z) {
                q14 q14Var2 = new q14(this, z2, z3, b);
                this.Q2 = q14Var2;
                pl.f3(q14Var2, 3500L);
            }
            this.P2.setDuration(320L);
            this.P2.setInterpolator(j63.h);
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
        this.H.setInterpolator(j63.g);
        this.H.addListener(new p24(this, z, b));
        this.H.start();
    }

    public final void R(boolean z) {
        v14 v14Var = this.i0;
        if (v14Var != null) {
            int childCount = v14Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = v14Var.getChildAt(i);
                if (childAt instanceof sy2) {
                    ImageReceiver photoImage = ((sy2) childAt).getPhotoImage();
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
            float y = (getY() + (getLayoutParams().height > 0 ? getLayoutParams().height : getMeasuredHeight())) - (((pl.E || ((eVar = this.Z1) != null && eVar.isInBubbleMode())) && !this.W0) ? pl.M(1.0f) : r0.getHeight());
            float f = this.r2;
            FrameLayout frameLayout = this.n;
            if (f >= 0.0f) {
                y += getMeasuredHeight() - this.r2;
            } else if (frameLayout.getTop() - y < 0.0f || !this.x2) {
                y = 0.0f;
            }
            float W1 = (-y) + pl.W1(this.E2.e, pl.M(50.0f), -this.q2);
            frameLayout.setTranslationY(W1);
            if (this.e0) {
                this.r.setTranslationY(W1);
            }
        }
    }

    public final void T() {
        g44 g44Var;
        boolean z;
        y04 y04Var;
        boolean z2 = this.v0;
        View view = this.w;
        if (!z2) {
            setBackground(null);
            view.setBackground(null);
        } else if (pl.E || this.O1) {
            Drawable background = getBackground();
            int x = x(lvb.zf);
            if (background != null && (background != this.G2 || x != this.H2)) {
                this.G2 = background;
                this.H2 = x;
                background.setColorFilter(new PorterDuffColorFilter(x, PorterDuff.Mode.MULTIPLY));
            }
        } else {
            int i = lvb.zf;
            setBackgroundColor(x(i));
            if (this.e0) {
                view.setBackgroundColor(x(i));
            }
        }
        x24 x24Var = this.J;
        if (x24Var != null) {
            if (this.v0) {
                x24Var.setBackgroundColor(x(lvb.zf));
                this.P.setBackgroundColor(x(lvb.Cf));
            } else {
                x24Var.setBackground(null);
            }
        }
        gz3 gz3Var = this.C1;
        if (gz3Var != null) {
            gz3Var.c.a();
        }
        int i2 = 0;
        while (true) {
            g44Var = this.W;
            z = this.j2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                g44Var = this.H0;
            } else if (i2 != 1) {
                g44Var = this.p0;
            }
            if (g44Var != null) {
                e44 e44Var = g44Var.d;
                FrameLayout frameLayout = g44Var.n;
                boolean z3 = this.v0;
                View view2 = g44Var.f;
                if (z3) {
                    view2.setBackgroundColor(x(lvb.zf));
                } else {
                    view2.setBackground(null);
                }
                g44Var.e.setBackgroundColor(x(lvb.Cf));
                g44Var.c.a(z ? t(0.4f) : x(lvb.Bf));
                lvb.A1(z ? t(0.06f) : x(lvb.Af), frameLayout.getBackground());
                frameLayout.invalidate();
                e44Var.setHintTextColor(z ? t(0.45f) : x(lvb.Bf));
                e44Var.setTextColor(z ? t(0.8f) : x(lvb.G6));
            }
            i2++;
        }
        Paint paint = this.t1;
        if (paint != null) {
            paint.setColor(x(lvb.Sf));
        }
        f34 f34Var = this.Q;
        if (f34Var != null) {
            f34Var.setGlowColor(x(lvb.zf));
        }
        a24 a24Var = this.E0;
        if (a24Var != null) {
            a24Var.setGlowColor(x(lvb.zf));
        }
        f24 f24Var = this.C0;
        if (f24Var != null) {
            f24Var.setIndicatorColor(x(lvb.If));
            f24Var.setUnderlineColor(x(lvb.Cf));
            if (this.v0) {
                f24Var.setBackgroundColor(x(lvb.zf));
            } else {
                f24Var.setBackground(null);
            }
        }
        a34 a34Var = this.q0;
        if (a34Var != null) {
            a34Var.setIndicatorColor(x(lvb.If));
            a34Var.setUnderlineColor(x(lvb.Cf));
            if (this.v0) {
                a34Var.setBackgroundColor(x(lvb.zf));
            } else {
                a34Var.setBackground(null);
            }
        }
        int t = z ? t(0.6f) : x(lvb.Jf);
        boolean z4 = t != this.I2;
        this.I2 = t;
        i24 i24Var = this.y;
        if (i24Var != null) {
            if (z4) {
                i24Var.setColorFilter(new PorterDuffColorFilter(t, PorterDuff.Mode.MULTIPLY));
            }
            if (g44Var == null) {
                Drawable background2 = i24Var.getBackground();
                int i3 = lvb.zf;
                lvb.F1(background2, x(i3), false);
                lvb.F1(i24Var.getBackground(), x(i3), true);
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
        xb xbVar = this.O0;
        if (xbVar != null) {
            if (xbVar.getBackground() instanceof ShapeDrawable) {
                ((ShapeDrawable) xbVar.getBackground()).getPaint().setColor(x(lvb.hg));
                xbVar.invalidate();
            }
            xbVar.setTextColor(x(lvb.gg));
        }
        x34 x34Var = this.k0;
        if (x34Var != null) {
            z34 z34Var = x34Var.e;
            int i4 = lvb.Df;
            int x2 = x(i4);
            if (x2 != this.J2) {
                this.J2 = x2;
                z34Var.a.setColorFilter(new PorterDuffColorFilter(x2, PorterDuff.Mode.MULTIPLY));
            }
            z34Var.b.setTextColor(x(i4));
            z34Var.c.setProgressColor(x(lvb.h6));
        }
        int x3 = x(lvb.Fi);
        if (this.f2 == null || x3 != this.K2) {
            this.K2 = x3;
            this.f2 = new PorterDuffColorFilter(x3, PorterDuff.Mode.SRC_IN);
        }
        int i5 = 0;
        while (true) {
            Drawable[] drawableArr = this.Y0;
            if (i5 >= drawableArr.length) {
                break;
            }
            lvb.C1(drawableArr[i5], z ? t(0.4f) : x(lvb.Ff), false);
            lvb.C1(drawableArr[i5], z ? t(0.8f) : x(lvb.Gf), true);
            i5++;
        }
        if (x24Var != null && (y04Var = x24Var.y) != null) {
            y04Var.d();
        }
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr2 = this.Z0;
            if (i6 >= drawableArr2.length) {
                break;
            }
            lvb.C1(drawableArr2[i6], z ? t(0.4f) : x(lvb.Ef), false);
            lvb.C1(drawableArr2[i6], z ? t(0.8f) : x(lvb.Gf), true);
            i6++;
        }
        int i7 = 0;
        while (true) {
            Drawable[] drawableArr3 = this.a1;
            if (i7 >= drawableArr3.length) {
                break;
            }
            lvb.C1(drawableArr3[i7], z ? t(0.4f) : x(lvb.Ef), false);
            lvb.C1(drawableArr3[i7], z ? t(0.8f) : x(lvb.Gf), true);
            i7++;
        }
        avb avbVar = this.b2;
        if (avbVar != null) {
            lvb.C1(avbVar, z ? t(0.4f) : x(lvb.Ff), false);
            lvb.C1(avbVar, z ? t(0.8f) : x(lvb.Gf), true);
        }
        avb avbVar2 = this.c2;
        if (avbVar2 != null) {
            lvb.C1(avbVar2, z ? t(0.4f) : x(lvb.If), false);
            lvb.C1(avbVar2, z ? t(0.8f) : x(lvb.If), true);
        }
    }

    public final void U() {
        f34 f34Var = this.Q;
        if (f34Var != null) {
            for (int i = 0; i < f34Var.getChildCount(); i++) {
                View childAt = f34Var.getChildAt(i);
                if (childAt instanceof k34) {
                    ((k34) childAt).a(true);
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
            c34 c34Var = this.S;
            int i3 = c34Var.c;
            ArrayList arrayList = c34Var.y;
            int i4 = 0;
            int i5 = size + (i3 >= 0 ? 3 : 0);
            if (i >= i5) {
                int i6 = 0;
                while (true) {
                    String[][] strArr = oz3.f;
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
                    ArrayList<g34> emojipacks = getEmojipacks();
                    int size2 = arrayList.size() - 1;
                    while (true) {
                        if (size2 < 0) {
                            break;
                        }
                        if (((Integer) arrayList.get(size2)).intValue() <= i) {
                            g34 g34Var = (g34) this.r1.get(size2);
                            while (i4 < emojipacks.size()) {
                                long j = emojipacks.get(i4).b.id;
                                long j2 = g34Var.b.id;
                                if (j == j2 && (!g34Var.g || (!g34Var.f && !this.q1.contains(Long.valueOf(j2))))) {
                                    char[] cArr = oz3.a;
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
        f44 f44Var;
        int i2;
        boolean z;
        a34 a34Var = this.q0;
        int currentPosition = a34Var.getCurrentPosition();
        int i3 = this.s0;
        boolean z2 = currentPosition == i3;
        boolean z3 = i3 >= 0;
        boolean isEmpty = this.j1.isEmpty();
        a34Var.d(false);
        this.s0 = -2;
        this.t0 = -2;
        this.u0 = -2;
        Drawable[] drawableArr = this.a1;
        if (isEmpty) {
            i = 0;
        } else {
            this.s0 = 0;
            a34Var.b(0, drawableArr[0]).setContentDescription(ag6.M0(2131746038, null));
            i = 1;
        }
        this.t0 = i;
        a34Var.b(1, drawableArr[1]).setContentDescription(ag6.M0(2131750791, null));
        this.u0 = i + 1;
        Typeface typeface = pl.a;
        int i4 = this.d1;
        ArrayList arrayList = kh7.s1(i4).A3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            qx3 g = ux3.g(str);
            if (g != null) {
                TLRPC.Document V = sw6.d0(i4).V(str);
                String j = io9.j(i5 + 3, "tab");
                int i6 = a34Var.y;
                a34Var.y = i6 + 1;
                cbb cbbVar = (cbb) a34Var.n.get(j);
                if (cbbVar != null) {
                    a34Var.g(j, cbbVar, i6);
                    i2 = currentPosition;
                    z = z3;
                } else {
                    i2 = currentPosition;
                    z = z3;
                    cbbVar = new cbb(a34Var.getContext(), 2);
                    cbbVar.setFocusable(true);
                    cbbVar.setOnClickListener(new au8(a34Var, (byte) 14));
                    cbbVar.setExpanded(a34Var.g0);
                    cbbVar.a(a34Var.j0);
                    a34Var.e.addView(cbbVar, i6);
                }
                cbbVar.d = false;
                cbbVar.setTag(R.id.index_tag, Integer.valueOf(i6));
                cbbVar.setTag(R.id.parent_tag, g);
                cbbVar.setTag(R.id.object_tag, V);
                cbbVar.setSelected(i6 == a34Var.E);
                a34Var.h.put(j, cbbVar);
                cbbVar.setContentDescription(str);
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
        a34Var.h();
        a34Var.q();
        if (z2 && isEmpty) {
            a34Var.m(this.t0);
            x14 x14Var = this.p0;
            if (x14Var == null || (f44Var = x14Var.r) == null) {
                return;
            }
            f44Var.O1(null);
            return;
        }
        WeakHashMap weakHashMap = zoc.a;
        if (a34Var.isLaidOut()) {
            if (isEmpty) {
                if (z4) {
                    a34Var.k(i7 - 1, 0);
                }
            } else {
                if (z4) {
                    return;
                }
                a34Var.k(i7 + 1, 0);
            }
        }
    }

    public final void X() {
        x34 x34Var;
        int size = this.j1.size();
        long p = sw6.p(ConnectionsManager.DEFAULT_DATACENTER_ID, this.j1);
        ArrayList arrayList = new ArrayList(sw6.d0(this.d1).j0);
        this.j1 = arrayList;
        long p2 = sw6.p(ConnectionsManager.DEFAULT_DATACENTER_ID, arrayList);
        if ((this.q0 != null && size == 0 && !this.j1.isEmpty()) || (size != 0 && this.j1.isEmpty())) {
            W();
        }
        if ((size == this.j1.size() && p == p2) || (x34Var = this.o0) == null) {
            return;
        }
        x34Var.f();
    }

    public final void Y(boolean z) {
        TLRPC.Document document;
        boolean z2;
        byte b;
        hvb hvbVar;
        ArrayList<TLRPC.Document> arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        final f24 f24Var = this.C0;
        if (f24Var != null) {
            zvb zvbVar = f24Var.e;
            if (f24Var.s != null) {
                return;
            }
            this.G1 = -2;
            this.H1 = -2;
            this.I1 = -2;
            this.J1 = -2;
            final byte b2 = 0;
            this.f0 = false;
            this.F1 = 0;
            int currentPosition = f24Var.getCurrentPosition();
            final byte b3 = 1;
            f24Var.d((getParent() == null || getVisibility() != 0 || (this.z1.size() == 0 && this.A1.size() == 0)) ? false : true);
            int i = this.d1;
            sw6 d0 = sw6.d0(i);
            SharedPreferences sharedPreferences = kh7.s1(i).b4;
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
            q44 q44Var = this.G0;
            if (q44Var != null) {
                q44Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.Z0;
            hvb hvbVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList4.get(0)).set.id)) {
                int i3 = d0.v0[0].isEmpty() ? 2 : 3;
                cbb c = f24Var.c(i3, drawableArr[i3]);
                c.h.setText(ag6.M0(2131750788, null));
                c.setContentDescription(ag6.M0(2131750790, null));
                int i4 = this.F1;
                this.I1 = i4;
                this.F1 = i4 + 1;
            }
            if (!this.l1.isEmpty()) {
                int i5 = this.F1;
                this.H1 = i5;
                this.F1 = i5 + 1;
                cbb c2 = f24Var.c(1, drawableArr[1]);
                c2.h.setText(ag6.M0(2131750795, null));
                c2.setContentDescription(ag6.M0(2131750798, null));
            }
            if (!this.k1.isEmpty()) {
                int i6 = this.F1;
                this.G1 = i6;
                this.F1 = i6 + 1;
                cbb c3 = f24Var.c(0, drawableArr[0]);
                c3.h.setText(ag6.M0(2131746037, null));
                c3.setContentDescription(ag6.M0(2131746038, null));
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
            ArrayList w0 = kh7.s1(i).w0(arrayList6);
            for (int i8 = 0; i8 < w0.size(); i8++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) w0.get(i8);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.K1 != null) {
                long j4 = kh7.s1(i).b4.getLong("group_hide_stickers_" + this.K1.id, -1L);
                TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(this.K1.id));
                if (M0 == null || this.K1.stickerset == null || !ne2.N(M0)) {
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
                    TLRPC.Chat M02 = kh7.s1(i).M0(Long.valueOf(this.K1.id));
                    if (M02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.f0 = true;
                        String str = "chat" + M02.id;
                        int i10 = f24Var.y;
                        f24Var.y = i10 + 1;
                        cbb cbbVar = (cbb) f24Var.n.get(str);
                        if (cbbVar != null) {
                            f24Var.g(str, cbbVar, i10);
                        } else {
                            cbbVar = new cbb(f24Var.getContext(), b2);
                            cbbVar.setFocusable(true);
                            cbbVar.setOnClickListener(new View.OnClickListener() { // from class: i1a
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b4 = b2;
                                    f24 f24Var2 = f24Var;
                                    switch (b4) {
                                        case 0:
                                            f24Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                            break;
                                        default:
                                            f24Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                            break;
                                    }
                                }
                            });
                            zvbVar.addView(cbbVar, i10);
                            cbbVar.x = true;
                            pc0 pc0Var = new pc0(hvbVar2);
                            pc0Var.s(pl.M(14.0f));
                            pc0Var.p(M02);
                            int i11 = f24Var.a;
                            bf0 bf0Var = cbbVar.e;
                            bf0Var.setLayerNum(i11);
                            bf0Var.g(M02, pc0Var);
                            bf0Var.setAspectFit(true);
                            cbbVar.setExpanded(f24Var.g0);
                            cbbVar.a(f24Var.j0);
                            cbbVar.h.setText(M02.title);
                        }
                        cbbVar.d = true;
                        cbbVar.setTag(R.id.index_tag, Integer.valueOf(i10));
                        cbbVar.setSelected(i10 == f24Var.E);
                        f24Var.h.put(str, cbbVar);
                    }
                    b = 0;
                    hvbVar = null;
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
                    Object x = ze4.x(tL_messages_stickerSet5.set.thumbs, 90, z2, null, z2);
                    if (x == null || tL_messages_stickerSet5.set.gifs) {
                        x = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i13 = f24Var.y;
                    f24Var.y = i13 + 1;
                    cbb cbbVar2 = (cbb) f24Var.n.get(str2);
                    if (cbbVar2 != null) {
                        f24Var.g(str2, cbbVar2, i13);
                    } else {
                        cbbVar2 = new cbb(f24Var.getContext(), 0);
                        cbbVar2.setFocusable(true);
                        cbbVar2.setOnClickListener(new View.OnClickListener() { // from class: i1a
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b4 = b3;
                                f24 f24Var2 = f24Var;
                                switch (b4) {
                                    case 0:
                                        f24Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                        break;
                                    default:
                                        f24Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                        break;
                                }
                            }
                        });
                        cbbVar2.setExpanded(f24Var.g0);
                        cbbVar2.a(f24Var.j0);
                        zvbVar.addView(cbbVar2, i13);
                    }
                    cbbVar2.e.setLayerNum(f24Var.a);
                    b = 0;
                    cbbVar2.d = false;
                    cbbVar2.setTag(x);
                    cbbVar2.setTag(R.id.index_tag, Integer.valueOf(i13));
                    cbbVar2.setTag(R.id.parent_tag, tL_messages_stickerSet5);
                    cbbVar2.setTag(R.id.object_tag, document);
                    cbbVar2.setSelected(i13 == f24Var.E);
                    f24Var.h.put(str2, cbbVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    hvbVar = null;
                    sb.append(ag6.M0(2131754752, null));
                    cbbVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                hvbVar2 = hvbVar;
            }
            f24Var.h();
            f24Var.q();
            if (currentPosition != 0) {
                f24Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Z() {
        g24 g24Var = this.D0;
        f24 f24Var = this.C0;
        if (f24Var != null && g24Var == null && this.u1 != null) {
            f24Var.setTranslationY(this.u1.o() * (-pl.M(50.0f)));
        }
        if (g24Var == null) {
            return;
        }
        boolean z = getVisibility() == 0 && this.L0 && this.u1.o() != 1.0f;
        g24Var.setVisibility(z ? 0 : 8);
        if (z) {
            Rect rect = this.y2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.y0, rect, null);
            float o = this.u1.o() * pl.M(50.0f);
            int i = rect.left;
            if (i != 0 || o != 0.0f) {
                this.Y1 = false;
            }
            g24Var.setTranslationX(i);
            float translationY = (((getTranslationY() + getTop()) - g24Var.getTop()) - f24Var.getExpandedOffset()) - o;
            if (g24Var.getTranslationY() != translationY) {
                g24Var.setTranslationY(translationY);
                g24Var.invalidate();
            }
        }
        if (this.Y1 && z && this.Q0) {
            f24Var.i(true, this.X1);
        } else {
            this.Y1 = false;
            f24Var.i(false, this.X1);
        }
    }

    @Override // ht5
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
        a24 a24Var = this.E0;
        if (a24Var != null) {
            try {
                int childCount = a24Var.getChildCount();
                ?? r7 = 0;
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = a24Var.getChildAt(i3);
                    if (!(childAt instanceof hb4) || ((dd9) a24Var.U(childAt)) == null) {
                        i = i3;
                    } else {
                        hb4 hb4Var = (hb4) childAt;
                        ArrayList arrayList = sw6.d0(i2).v0[r7];
                        TLRPC.StickerSetCovered stickerSet = hb4Var.getStickerSet();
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
                        hb4Var.c(stickerSet, z2, true, 0, 0, z);
                        if (z2) {
                            sw6.d0(i2).g1(stickerSet.set.id);
                        }
                        boolean z3 = longSparseArray2.indexOfKey(stickerSet.set.id) >= 0;
                        boolean z4 = longSparseArray.indexOfKey(stickerSet.set.id) >= 0;
                        if (z3) {
                            if (hb4Var.r) {
                                longSparseArray2.remove(stickerSet.set.id);
                                z3 = false;
                                hb4Var.b(z && z3, true);
                            }
                            if (z4) {
                                longSparseArray.remove(stickerSet.set.id);
                            }
                            hb4Var.b(z && z3, true);
                        } else {
                            if (z4) {
                                if (z4 && !hb4Var.r) {
                                    longSparseArray.remove(stickerSet.set.id);
                                }
                            }
                            hb4Var.b(z && z3, true);
                        }
                    }
                    i3 = i + 1;
                    r7 = 0;
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    @Override // ht5
    public final void b(float f) {
        this.r2 = f;
        S();
    }

    public final void d(String str) {
        if (str == null) {
            return;
        }
        if (!str.startsWith("animated_") && !ux3.h(str)) {
            return;
        }
        ux3.a(str);
        int i = 0;
        if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
            ux3.s();
            this.S.F(false);
        }
        ux3.r();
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
            ArrayList arrayList2 = ux3.i;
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

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fkc fkcVar;
        TLRPC.StickerSet stickerSet;
        int i3 = rt7.z0;
        c34 c34Var = this.S;
        k14 k14Var = this.R2;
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
                    c34Var.F(false);
                    return;
                } else {
                    pl.r(k14Var);
                    pl.f3(k14Var, 100L);
                    return;
                }
            }
            return;
        }
        if (i == rt7.t3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            TLRPC.ChatFull chatFull = this.K1;
            if (chatFull != null && chatFull.id == longValue && booleanValue) {
                c34Var.F(true);
                return;
            }
            return;
        }
        if (i == rt7.Z0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
                return;
            }
            return;
        }
        if (i == rt7.B0) {
            a0();
            d18 d18Var = this.x;
            if (d18Var != null) {
                int childCount = d18Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    d18Var.getChildAt(i4).invalidate();
                }
            }
            Y(false);
            return;
        }
        if (i == rt7.C0) {
            if (c34Var != null) {
                c34Var.F(false);
                return;
            }
            return;
        }
        int i5 = rt7.D0;
        s34 s34Var = this.T;
        if (i == i5) {
            Long l = (Long) objArr[0];
            long longValue2 = l.longValue();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = objArr.length > 1 ? (TLRPC.TL_messages_stickerSet) objArr[1] : null;
            if (tL_messages_stickerSet != null) {
                n44 n44Var = this.A0;
                if (n44Var != null && n44Var.d == longValue2 && n44Var.f.size() < tL_messages_stickerSet.documents.size()) {
                    n44Var.f = tL_messages_stickerSet.documents;
                    n44Var.f();
                }
                if (s34Var != null && s34Var.d == longValue2 && s34Var.f.size() < tL_messages_stickerSet.documents.size()) {
                    s34Var.f = tL_messages_stickerSet.documents;
                    s34Var.f();
                }
            }
            TLRPC.ChatFull chatFull2 = this.K1;
            if (chatFull2 != null && (stickerSet = chatFull2.stickerset) != null && stickerSet.id == longValue2) {
                Y(false);
            }
            HashMap hashMap = this.s1;
            if (hashMap.containsKey(l) && objArr.length >= 2 && ((fkc) hashMap.get(l)) != null && tL_messages_stickerSet != null && (fkcVar = (fkc) hashMap.remove(l)) != null) {
                fkcVar.a(tL_messages_stickerSet);
            }
            pl.r(k14Var);
            pl.f3(k14Var, 100L);
            return;
        }
        int i6 = rt7.n4;
        f34 f34Var = this.Q;
        if (i != i6) {
            if (i != rt7.M2) {
                if (i == rt7.k5) {
                    if (c34Var != null) {
                        c34Var.F(false);
                    }
                    U();
                    Y(false);
                    return;
                }
                return;
            }
            if (f34Var == null || !this.e0) {
                return;
            }
            if ((this.W.c.k == 2 || f34Var.getAdapter() == s34Var) && !TextUtils.isEmpty(s34Var.w)) {
                s34Var.E(s34Var.w, true);
                return;
            }
            return;
        }
        a24 a24Var = this.E0;
        if (a24Var != null) {
            int childCount2 = a24Var.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt = a24Var.getChildAt(i7);
                if ((childAt instanceof bbb) || (childAt instanceof eab)) {
                    childAt.invalidate();
                }
            }
        }
        if (f34Var != null) {
            f34Var.invalidate();
            int childCount3 = f34Var.getChildCount();
            for (int i8 = 0; i8 < childCount3; i8++) {
                View childAt2 = f34Var.getChildAt(i8);
                if (childAt2 instanceof b44) {
                    childAt2.invalidate();
                }
            }
        }
        gz3 gz3Var = this.C1;
        if (gz3Var != null) {
            gz3Var.c.invalidate();
        }
        a34 a34Var = this.q0;
        if (a34Var != null) {
            zvb zvbVar = a34Var.e;
            int childCount4 = zvbVar.getChildCount();
            for (int i9 = 0; i9 < childCount4; i9++) {
                zvbVar.getChildAt(i9).invalidate();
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
            canvas.drawColor(mo2.o(-1, 25));
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        float R0 = pl.R0(this.q2);
        if (R0 > 0.0f) {
            int p1 = lvb.p1(R0, x(lvb.zf));
            int i = this.A2;
            GradientDrawable gradientDrawable = this.z2;
            if (i != p1) {
                gradientDrawable.setColors(new int[]{p1, lvb.p1(0.66f, p1), mo2.o(p1, 0)});
                this.A2 = p1;
            }
            gradientDrawable.setBounds(0, getMeasuredHeight() - this.q2, getMeasuredWidth(), getMeasuredHeight());
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
        return drawChild;
    }

    public final void e(int i, int i2, boolean z) {
        if (i == 2 || v(i).L(0) == null) {
            return;
        }
        q24 q24Var = new q24(getContext(), i2);
        q24Var.a = !z ? 1 : 0;
        u(i).v0(q24Var);
    }

    public final void g(boolean z) {
        if (z) {
            X();
            return;
        }
        int size = this.k1.size();
        int size2 = this.l1.size();
        int i = this.d1;
        this.k1 = sw6.d0(i).j0(0, true);
        this.l1 = sw6.d0(i).j0(2, false);
        if (nic.h(i).p()) {
            this.m1 = sw6.d0(i).j0(7, false);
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
        if (kh7.s1(i).N3()) {
            int i4 = 0;
            while (i4 < this.l1.size()) {
                if (e97.X3((TLRPC.Document) this.l1.get(i4))) {
                    this.l1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.k1.size()) {
                if (e97.X3((TLRPC.Document) this.k1.get(i5))) {
                    this.k1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.k1.size() || size2 != this.l1.size()) {
            Y(false);
        }
        k44 k44Var = this.z0;
        if (k44Var != null) {
            k44Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.B1;
    }

    public ArrayList<g34> getEmojipacks() {
        ArrayList<g34> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.r1;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            g34 g34Var = (g34) arrayList2.get(i);
            boolean z = g34Var.g;
            ArrayList arrayList3 = this.q1;
            if ((!z && (g34Var.f || arrayList3.contains(Long.valueOf(g34Var.b.id)))) || (g34Var.g && !g34Var.f && !arrayList3.contains(Long.valueOf(g34Var.b.id)))) {
                arrayList.add(g34Var);
            }
            i++;
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.d2) {
            return ux3.i;
        }
        if (this.B2 == null) {
            this.B2 = new ArrayList();
        }
        if (ux3.i.size() != this.C2) {
            this.B2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = ux3.i;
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
        f24 f24Var = this.C0;
        if (f24Var == null) {
            return 0.0f;
        }
        return f24Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        t34 t34Var = this.u1;
        dn0 dn0Var = this.b;
        f34 f34Var = this.Q;
        s14 s14Var = this.W;
        if (t34Var != null && t34Var.z()) {
            ue9 L = f34Var.L(0);
            if (L == null) {
                s14Var.e(true, !z);
            } else {
                s14Var.e(L.a.getTop() < f34Var.getPaddingTop(), !z);
            }
            N(false, !z);
            s14Var.setTranslationY(dn0Var.e * pl.M(15.0f));
            return;
        }
        if (s14Var == null || f34Var == null) {
            return;
        }
        s14Var.setTranslationY((dn0Var.e * pl.M(15.0f)) + (f34Var.L(0) != null ? r0.a.getTop() : -this.c1));
        s14Var.e(false, !z);
        i(Math.round(this.J.getTranslationY()));
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.S0[1];
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            boolean z = false;
            ue9 L = this.Q.L(0);
            int M = pl.M(38.0f) + i;
            if (M > 0 && (L == null || L.a.getBottom() < M)) {
                z = true;
            }
            N(z, !this.L1);
        }
    }

    public final void j(int i, View view) {
        f34 f34Var;
        ue9 L;
        x24 x24Var = this.J;
        int[] iArr = this.R0;
        if (view == null) {
            iArr[1] = 0;
            x24Var.setTranslationY(0.0f);
            return;
        }
        if (view.getVisibility() != 0 || this.g0) {
            return;
        }
        t34 t34Var = this.u1;
        if (t34Var == null || !t34Var.z()) {
            if (i > 0 && (f34Var = this.Q) != null && f34Var.getVisibility() == 0 && (L = f34Var.L(0)) != null) {
                if (L.a.getTop() + (this.e0 ? this.c1 : 0) >= f34Var.getPaddingTop()) {
                    return;
                }
            }
            int i2 = iArr[1] - i;
            iArr[1] = i2;
            if (i2 > 0) {
                iArr[1] = 0;
            } else if (i2 < (-pl.M(108.0f))) {
                iArr[1] = -pl.M(108.0f);
            }
            x24Var.setTranslationY(Math.max(-pl.M(36.0f), iArr[1]));
        }
    }

    public final void k(boolean z) {
        y34 y34Var;
        int M0;
        v14 v14Var = this.i0;
        if (v14Var != null && (v14Var.getAdapter() instanceof x34)) {
            x34 x34Var = (x34) v14Var.getAdapter();
            if (!x34Var.s && x34Var.h == 0 && !x34Var.y.isEmpty() && (M0 = (y34Var = this.j0).M0()) != -1 && M0 > y34Var.A() - 5) {
                String str = x34Var.x;
                String str2 = x34Var.r;
                boolean z2 = x34Var.w;
                x34Var.F(str, str2, true, z2, z2);
            }
        }
        t34 t34Var = this.u1;
        x14 x14Var = this.p0;
        if (t34Var == null || !t34Var.z()) {
            if (x14Var == null || v14Var == null) {
                return;
            }
            x14Var.e(true, !z);
            return;
        }
        ue9 L = v14Var.L(0);
        if (L == null) {
            x14Var.e(true, !z);
        } else {
            x14Var.e(L.a.getTop() < v14Var.getPaddingTop(), !z);
        }
    }

    public final void l() {
        int K0;
        f24 f24Var = this.C0;
        if (f24Var == null || (K0 = this.F0.K0()) == -1) {
            return;
        }
        int i = this.H1;
        if (i <= 0 && (i = this.G1) <= 0) {
            i = this.F1;
        }
        f24Var.k(this.z0.F(K0), i);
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
            yd9 adapter = this.i0.getAdapter();
            x34 x34Var = this.o0;
            if (adapter != x34Var || x34Var.J < 0 || this.t0 < 0 || this.s0 < 0 || (K0 = this.j0.K0()) == -1) {
                return;
            }
            this.q0.k(K0 >= x34Var.J ? this.t0 : this.s0, 0);
        }
    }

    public final void n(boolean z) {
        t34 t34Var = this.u1;
        dn0 dn0Var = this.a;
        a24 a24Var = this.E0;
        e24 e24Var = this.H0;
        if (t34Var != null && t34Var.z()) {
            ue9 L = a24Var.L(0);
            if (L == null) {
                e24Var.e(true, !z);
            } else {
                e24Var.e(L.a.getTop() < a24Var.getPaddingTop(), !z);
            }
            e24Var.setTranslationY(dn0Var.e * pl.M(15.0f));
            return;
        }
        if (e24Var == null || a24Var == null) {
            return;
        }
        e24Var.setTranslationY((dn0Var.e * pl.M(15.0f)) + (a24Var.L(0) != null ? r0.a.getTop() : -this.c1));
        e24Var.e(false, !z);
    }

    public final void o(int i, int i2) {
        ue9 L;
        if (i == 1) {
            j(i2, this.Q);
            return;
        }
        t34 t34Var = this.u1;
        if ((t34Var == null || !t34Var.z()) && !this.K0) {
            td9 v = v(i);
            if (i2 <= 0 || v == null || v.getVisibility() != 0 || (L = v.L(0)) == null || L.a.getTop() + this.c1 < v.getPaddingTop()) {
                int[] iArr = this.R0;
                int i3 = iArr[i] - i2;
                iArr[i] = i3;
                if (i3 > 0) {
                    iArr[i] = 0;
                } else if (i3 < (-pl.M(288.0f))) {
                    iArr[i] = -pl.M(288.0f);
                }
                if (i == 0) {
                    Z();
                } else {
                    w(i).setTranslationY(Math.max(-pl.M(48.0f), iArr[i]));
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ofa ofaVar = this.M2;
        if (ofaVar != null) {
            ofaVar.a();
            this.M2 = null;
        }
        ofa ofaVar2 = (ofa) new nv0(rt7.f(this.d1), this).b;
        ofaVar2.e(rt7.n4);
        ofaVar2.b(rt7.M2);
        ofaVar2.b(rt7.t3);
        this.M2 = ofaVar2;
        if (this.z0 != null) {
            ofaVar2.b(rt7.z0);
            ofaVar2.b(rt7.Z0);
            ofaVar2.b(rt7.B0);
            ofaVar2.b(rt7.D0);
            ofaVar2.b(rt7.k5);
            pl.e3(new k14(this, (byte) 0));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gz3 gz3Var = this.C1;
        if (gz3Var != null && gz3Var.isShowing()) {
            gz3Var.dismiss();
        }
        oy2 e = oy2.e();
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
        boolean z = pl.E;
        View view = this.w;
        boolean z2 = this.e0;
        if (z || this.O1) {
            if (this.M1 != 1) {
                if (!this.L2) {
                    setOutlineProvider(this.N1);
                    setClipToOutline(true);
                    setElevation(pl.M(2.0f));
                }
                setBackgroundResource(R.drawable.smiles_popup);
                Drawable background = getBackground();
                int i3 = lvb.zf;
                background.setColorFilter(new PorterDuffColorFilter(x(i3), PorterDuff.Mode.MULTIPLY));
                if (z2 && this.v0) {
                    view.setBackgroundColor(x(i3));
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
                int i4 = lvb.zf;
                setBackgroundColor(x(i4));
                if (z2) {
                    view.setBackgroundColor(x(i4));
                }
            }
            this.M1 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
        this.L1 = false;
        setTranslationY(getTranslationY());
    }

    public final void p() {
        HashMap hashMap = ux3.a;
        kh7.d1().edit().putBoolean("filled_default", true).commit();
        ux3.h.clear();
        ux3.i.clear();
        ux3.r();
        this.S.F(false);
    }

    public final void q(long j, boolean z) {
        g44 g44Var;
        g96 g96Var;
        View view;
        td9 td9Var;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet p0;
        k44 k44Var;
        int E;
        AnimatorSet animatorSet = this.N0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.N0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (p0 = sw6.d0(this.d1).p0(j)) != null && (E = (k44Var = this.z0).E(p0)) >= 0 && E < k44Var.b()) {
            F(E, pl.M(48.0f));
        }
        int i4 = 0;
        x34 x34Var = this.k0;
        if (x34Var != null) {
            x34Var.L = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            td9 td9Var2 = this.E0;
            td9 td9Var3 = this.i0;
            x14 x14Var = this.p0;
            td9 td9Var4 = this.Q;
            if (i5 == 0) {
                g44Var = this.W;
                g96Var = this.R;
                view = this.J;
                td9Var = td9Var4;
            } else if (i5 == 1) {
                g96Var = this.j0;
                view = this.q0;
                td9Var = td9Var3;
                g44Var = x14Var;
            } else {
                g44Var = this.H0;
                g96Var = this.F0;
                view = this.C0;
                td9Var = td9Var2;
            }
            if (g44Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                f44 f44Var = g44Var.r;
                int i7 = i3;
                g44Var.d.setText("");
                if (f44Var != null) {
                    f44Var.O1(null);
                    f44Var.M1();
                }
                int i8 = this.c1;
                if (i5 == currentItem && z) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.N0 = animatorSet2;
                    Property property = View.TRANSLATION_Y;
                    if (view == null || i5 == 1) {
                        float[] fArr = new float[1];
                        fArr[i6] = pl.M(36.0f) - i8;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(td9Var, (Property<td9, Float>) property, fArr);
                        Animator[] animatorArr = new Animator[1];
                        animatorArr[i6] = ofFloat;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr2 = new float[1];
                        fArr2[i6] = 0.0f;
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = pl.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(td9Var, (Property<td9, Float>) property, fArr3);
                        float[] fArr4 = new float[1];
                        fArr4[i6] = pl.M(36.0f);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(g44Var, (Property<g44, Float>) property, fArr4);
                        Animator[] animatorArr2 = new Animator[3];
                        animatorArr2[i6] = ofFloat2;
                        animatorArr2[1] = ofFloat3;
                        animatorArr2[i7] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.N0.setDuration(200L);
                    this.N0.setInterpolator(j63.h);
                    this.N0.addListener(new j8(this, g96Var, td9Var, (byte) 6));
                    this.N0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (g44Var != x14Var) {
                        g44Var.setTranslationY(pl.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (td9Var == td9Var2) {
                        i2 = i6;
                        td9Var.setPadding(i2, pl.M(36.0f), i2, pl.M(44.0f) + this.q2);
                    } else {
                        i2 = i6;
                        if (td9Var == td9Var3) {
                            td9Var.setPadding(i2, pl.M(40.0f), i2, pl.M(44.0f) + this.q2);
                        } else {
                            if (td9Var == td9Var4) {
                                td9Var.setPadding(pl.M(5.0f), pl.M(36.0f), pl.M(5.0f), pl.M(44.0f) + this.q2);
                            }
                            i2 = 0;
                        }
                    }
                    g96Var.g1(i2, i2);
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
        k44 k44Var;
        boolean z2 = this.T2;
        this.T2 = z;
        if (!z2 || z) {
            return;
        }
        int i = this.B1;
        if (i == 0) {
            c34 c34Var = this.S;
            if (c34Var != null) {
                c34Var.F(false);
                return;
            }
            return;
        }
        if (i == 1) {
            x34 x34Var = this.o0;
            if (x34Var != null) {
                x34Var.f();
                return;
            }
            return;
        }
        if (i != 2 || (k44Var = this.z0) == null) {
            return;
        }
        k44Var.f();
    }

    public void setBlurredBackgroundDrawableFactory(jm0 jm0Var) {
        hvb hvbVar = this.a2;
        i24 i24Var = this.y;
        if (i24Var != null) {
            hm0 c = jm0Var.c(i24Var, null, false);
            c.q(x1e.e(hvbVar));
            c.s(pl.M(18.0f));
            c.r(pl.M(6.0f));
            i24Var.setBackground(c);
        }
        ImageView imageView = this.F;
        if (imageView != null) {
            hm0 c2 = jm0Var.c(imageView, null, false);
            c2.q(x1e.e(hvbVar));
            c2.s(pl.M(18.0f));
            c2.r(pl.M(6.0f));
            imageView.setBackground(c2);
        }
        d18 d18Var = this.x;
        if (d18Var != null) {
            hm0 c3 = jm0Var.c(d18Var, null, false);
            c3.q(x1e.e(hvbVar));
            c3.s(pl.M(18.0f));
            c3.r(pl.M(6.0f));
            d18Var.setBackground(c3);
        }
        ImageView imageView2 = this.E;
        if (imageView2 != null) {
            hm0 c4 = jm0Var.c(imageView2, null, false);
            c4.q(x1e.e(hvbVar));
            c4.s(pl.M(18.0f));
            c4.r(pl.M(6.0f));
            imageView2.setBackground(c4);
        }
    }

    public void setBottomInset(int i) {
        if (this.q2 != i) {
            this.q2 = i;
            f(i, this.L);
            f(i, this.N);
            f(pl.M(44.0f) + i, this.Q);
            f(pl.M(44.0f) + i, this.E0);
            f(pl.M(44.0f) + i, this.i0);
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

    public void setDelegate(t34 t34Var) {
        this.u1 = t34Var;
    }

    public void setDragListener(z24 z24Var) {
        this.P0 = z24Var;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        e24 e24Var = this.H0;
        if (e24Var != null) {
            e24Var.d.setEnabled(z);
        }
        x14 x14Var = this.p0;
        if (x14Var != null) {
            x14Var.d.setEnabled(z);
        }
        s14 s14Var = this.W;
        if (s14Var != null) {
            s14Var.d.setEnabled(z);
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
                ux3.s();
                this.S.F(false);
                ofa ofaVar = this.N2;
                int i2 = this.d1;
                if (ofaVar == null) {
                    ofaVar = (ofa) new nv0(rt7.f(i2), this).b;
                    ofaVar.b(rt7.z0);
                    this.N2 = ofaVar;
                }
                if (this.z0 != null) {
                    if (!this.O2) {
                        this.O2 = true;
                        ofaVar.b(rt7.Z0);
                    }
                    Y(false);
                    C();
                }
                g(true);
                g(false);
                sw6.d0(i2).Y0(true, true, false, 0);
                sw6.d0(i2).Y0(false, true, false, 0);
                sw6.d0(i2).Y0(false, true, false, 2);
            }
            l24 l24Var = this.U0;
            if (l24Var != null) {
                l24Var.a();
            }
        }
    }

    public final int t(float f) {
        return mo2.o(lvb.v0(lvb.Nl, this.a2), (int) (f * 255.0f));
    }

    public final v95 u(int i) {
        if (i == 0) {
            return this.F0;
        }
        if (i == 1) {
            return this.R;
        }
        if (i == 2) {
            return this.j0;
        }
        zf6.i(io9.j(i, "Unexpected argument: "));
        return null;
    }

    @Override // evb
    public final void updateColors() {
        try {
            T();
            h35 h35Var = this.m2;
            if (h35Var != null) {
                h35Var.a(x(lvb.d6));
            }
            d18 d18Var = this.x;
            if (d18Var != null) {
                d18Var.setIndicatorColor(mo2.o(x(lvb.Gf), 20));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final td9 v(int i) {
        if (i == 0) {
            return this.E0;
        }
        if (i == 1) {
            return this.Q;
        }
        if (i == 2) {
            return this.i0;
        }
        zf6.i(io9.j(i, "Unexpected argument: "));
        return null;
    }

    public final HorizontalScrollView w(int i) {
        if (i == 0) {
            return this.C0;
        }
        if (i == 1) {
            return this.J;
        }
        if (i == 2) {
            return this.q0;
        }
        zf6.i(io9.j(i, "Unexpected argument: "));
        return null;
    }

    public final int x(int i) {
        hvb hvbVar = this.a2;
        return hvbVar != null ? hvbVar.i(i) : lvb.w0(null, i, false);
    }

    public final void y() {
        e24 e24Var = this.H0;
        if (e24Var != null) {
            e24Var.a();
        }
        x14 x14Var = this.p0;
        if (x14Var != null) {
            x14Var.a();
        }
        s14 s14Var = this.W;
        if (s14Var != null) {
            s14Var.a();
        }
    }

    public final void z() {
        ofa ofaVar = this.M2;
        if (ofaVar != null) {
            ofaVar.a();
            this.M2 = null;
        }
        ofa ofaVar2 = this.N2;
        if (ofaVar2 != null) {
            ofaVar2.a();
            this.N2 = null;
            this.O2 = false;
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // sa4
    public final void J(float f, int i) {
    }
}
