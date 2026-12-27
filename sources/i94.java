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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class i94 extends FrameLayout implements ypd, zf4, m28, h16 {
    public static final /* synthetic */ int W2 = 0;
    public boolean A0;
    public boolean A1;
    public final Rect A2;
    public final q64 B0;
    public final TLRPC.StickerSetCovered[] B1;
    public final GradientDrawable B2;
    public final a94 C0;
    public final LongSparseArray C1;
    public int C2;
    public final d94 D0;
    public final LongSparseArray D1;
    public ArrayList D2;
    public final g64 E0;
    public int E1;
    public int E2;
    public final w64 F0;
    public final z34 F1;
    public long F2;
    public final x64 G0;
    public final int G1;
    public final bp0 G2;
    public final ImageView H;
    public final s64 H0;
    public final int[] H1;
    public ArrayList H2;
    public final ImageView I;
    public final t64 I0;
    public int I1;
    public Drawable I2;
    public AnimatorSet J;
    public g94 J0;
    public int J1;
    public int J2;
    public AnimatorSet K;
    public final v64 K0;
    public int K1;
    public int K2;
    public float L;
    public final sx4 L0;
    public int L1;
    public int L2;
    public final o74 M;
    public boolean M0;
    public int M1;
    public int M2;
    public final j74 N;
    public boolean N0;
    public TLRPC.ChatFull N1;
    public boolean N2;
    public final qfa O;
    public boolean O0;
    public boolean O1;
    public e4f O2;
    public final qx4 P;
    public final c84 P0;
    public int P1;
    public e4f P2;
    public final qfa Q;
    public AnimatorSet Q0;
    public final j3a Q1;
    public boolean Q2;
    public final qx4 R;
    public final ac R0;
    public boolean R1;
    public AnimatorSet R2;
    public final View S;
    public q74 S0;
    public int S1;
    public i64 S2;
    public final v74 T;
    public boolean T0;
    public boolean T1;
    public final c64 T2;
    public final k74 U;
    public final int[] U0;
    public boolean U1;
    public boolean U2;
    public final t74 V;
    public final ObjectAnimator[] V0;
    public r84 V1;
    public boolean V2;
    public final i84 W;
    public boolean W0;
    public float W1;
    public c74 X0;
    public float X1;
    public boolean Y0;
    public float Y1;
    public boolean Z0;
    public float Z1;
    public final bp0 a;
    public g94 a0;
    public String[] a1;
    public float a2;
    public final bp0 b;
    public final sx4 b0;
    public final Drawable[] b1;
    public boolean b2;
    public int c;
    public final k64 c0;
    public final Drawable[] c1;
    public final e c2;
    public final ArrayList d;
    public AnimatorSet d0;
    public final Drawable[] d1;
    public final bqd d2;
    public final ArrayList e;
    public final v87 e0;
    public final String[] e1;
    public final upd e2;
    public boolean f;
    public final v87 f0;
    public final int f1;
    public final upd f2;
    public boolean g0;
    public final int g1;
    public final boolean g2;
    public final y64 h;
    public final boolean h0;
    public final ArrayList h1;
    public PorterDuffColorFilter h2;
    public boolean i0;
    public int i1;
    public final t04 i2;
    public boolean j0;
    public int j1;
    public final f74 j2;
    public final m64 k0;
    public boolean k1;
    public boolean k2;
    public final n64 l0;
    public TLRPC.TL_messages_stickerSet l1;
    public final boolean l2;
    public final o84 m0;
    public ArrayList m1;
    public final jx3 m2;
    public final FrameLayout n;
    public final n84 n0;
    public ArrayList n1;
    public final sd0 n2;
    public final q84 o0;
    public ArrayList o1;
    public final ab5 o2;
    public final HashMap p0;
    public ArrayList p1;
    public final da5 p2;
    public final g64 q0;
    public final ArrayList q1;
    public boolean q2;
    public final FrameLayout r;
    public final n84 r0;
    public final ArrayList r1;
    public boolean r2;
    public final FrameLayout s;
    public final p64 s0;
    public final ArrayList s1;
    public int s2;
    public final r74 t0;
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
    public final la8 x;
    public int x0;
    public j84 x1;
    public long x2;
    public final z64 y;
    public boolean y0;
    public long y1;
    public boolean y2;
    public boolean z0;
    public boolean z1;
    public boolean z2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v33, types: [dn9, g64] */
    /* JADX WARN: Type inference failed for: r4v58, types: [dn9, g64] */
    public i94(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z5, final bqd bqdVar, boolean z6, boolean z7) {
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
        c64 c64Var;
        boolean z8;
        int i;
        j74 j74Var;
        boolean z9;
        Context context2;
        final bqd bqdVar2;
        ab5 ab5Var;
        ArrayList arrayList;
        da5 da5Var;
        t74 t74Var;
        int i2;
        boolean z10;
        t74 t74Var2;
        boolean z11;
        go0 go0Var;
        c93 c93Var = c93.h;
        this.a = new bp0(0, this, c93Var, 320L, false);
        this.b = new bp0(1, this, c93Var, 320L, false);
        this.c = 2;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        this.e = new ArrayList();
        this.g0 = true;
        this.o0 = new q84(this);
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
        int i3 = aee.w0;
        this.g1 = i3;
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
        this.B1 = new TLRPC.StickerSetCovered[10];
        this.C1 = new LongSparseArray();
        this.D1 = new LongSparseArray();
        this.H1 = new int[2];
        this.J1 = -2;
        this.K1 = -2;
        this.L1 = -2;
        this.M1 = -2;
        this.P1 = -1;
        this.i2 = new t04(this, (byte) 2);
        this.j2 = new f74(this);
        this.k2 = true;
        da5 da5Var2 = new da5();
        this.p2 = da5Var2;
        this.t2 = -1.0f;
        this.v2 = -1;
        this.w2 = -1;
        this.x2 = -1L;
        this.y2 = false;
        this.z2 = true;
        this.A2 = new Rect();
        this.B2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.G2 = new bp0(0, new d64(this, (byte) 3), c93Var, 380L, true);
        this.T2 = new c64(this, (byte) 1);
        this.U2 = false;
        this.y0 = z5;
        this.c2 = eVar;
        this.g2 = z;
        this.d2 = bqdVar;
        this.l2 = z7;
        ab5 ab5Var2 = new ab5();
        this.o2 = ab5Var2;
        ab5Var2.a(x(fqd.X5));
        if (z6) {
            s(true);
        }
        fr2.p(x(fqd.Fl), 30);
        int M = an.M(50.0f);
        this.f1 = M;
        this.h0 = z4;
        if (z7) {
            x = t(0.4f);
            x2 = t(0.8f);
        } else {
            x = x(fqd.Df);
            x2 = x(fqd.Af);
        }
        upd T = fqd.T(context, R.drawable.smiles_tab_smiles, x, x2);
        if (z7) {
            x3 = t(0.4f);
            x4 = t(0.8f);
        } else {
            x3 = x(fqd.Df);
            x4 = x(fqd.Af);
        }
        upd T2 = fqd.T(context, R.drawable.smiles_tab_gif, x3, x4);
        if (z7) {
            x5 = t(0.4f);
            x6 = t(0.8f);
        } else {
            x5 = x(fqd.Df);
            x6 = x(fqd.Af);
        }
        this.b1 = new Drawable[]{T, T2, fqd.T(context, R.drawable.smiles_tab_stickers, x5, x6)};
        if (z7) {
            x7 = t(0.4f);
            x8 = t(0.8f);
        } else {
            x7 = x(fqd.yf);
            x8 = x(fqd.Af);
        }
        upd T3 = fqd.T(context, R.drawable.msg_emoji_recent, x7, x8);
        if (z7) {
            x9 = t(0.4f);
            x10 = t(0.8f);
        } else {
            x9 = x(fqd.yf);
            x10 = x(fqd.Af);
        }
        upd T4 = fqd.T(context, R.drawable.emoji_tabs_faves, x9, x10);
        if (z7) {
            x11 = t(0.4f);
            x12 = t(0.8f);
        } else {
            x11 = x(fqd.yf);
            x12 = x(fqd.Af);
        }
        upd T5 = fqd.T(context, R.drawable.emoji_tabs_new3, x11, x12);
        if (z7) {
            x13 = t(0.4f);
            x14 = t(0.8f);
        } else {
            x13 = x(fqd.yf);
            x14 = x(fqd.Af);
        }
        upd T6 = fqd.T(context, R.drawable.emoji_tabs_new1, x13, x14);
        this.e2 = T6;
        int i4 = fqd.Cf;
        upd T7 = fqd.T(context, R.drawable.emoji_tabs_new2, x(i4), x(i4));
        this.f2 = T7;
        this.c1 = new Drawable[]{T3, T4, T5, new LayerDrawable(new Drawable[]{T6, T7})};
        if (z7) {
            x15 = t(0.4f);
            x16 = t(0.8f);
        } else {
            x15 = x(fqd.yf);
            x16 = x(fqd.Af);
        }
        upd T8 = fqd.T(context, R.drawable.msg_emoji_recent, x15, x16);
        if (z7) {
            x17 = t(0.4f);
            x18 = t(0.8f);
        } else {
            x17 = x(fqd.yf);
            x18 = x(fqd.Af);
        }
        this.d1 = new Drawable[]{T8, fqd.T(context, R.drawable.stickers_gifs_trending, x17, x18)};
        this.e1 = new String[]{oo6.M0(2131751118, null), oo6.M0(2131751117, null), oo6.M0(2131751116, null), oo6.M0(2131751115, null), oo6.M0(2131751114, null), oo6.M0(2131751113, null), oo6.M0(2131751112, null), oo6.M0(2131751111, null)};
        this.N1 = chatFull;
        Paint paint = new Paint(1);
        this.w1 = paint;
        paint.setColor(x(fqd.Mf));
        float M2 = an.M(6.0f);
        sk skVar = ume.a;
        this.Q1 = new j3a(M2);
        j74 j74Var2 = new j74(this, context);
        this.N = j74Var2;
        e94 e94Var = new e94();
        e94Var.a = (byte) 0;
        e94Var.b = j74Var2;
        arrayList2.add(e94Var);
        if (z) {
            c57.e0(i3).E(5);
            c57.e0(i3).z();
            this.h2 = new PorterDuffColorFilter(x(fqd.xi), PorterDuff.Mode.SRC_IN);
        }
        v74 v74Var = new v74(this, context);
        this.T = v74Var;
        da5Var2.b(v74Var);
        kh3 kh3Var = new kh3();
        kh3Var.c = (short) 220;
        kh3Var.e = (short) 220;
        kh3Var.f = (short) 160;
        kh3Var.g = (short) 160;
        kh3Var.i = c93.g;
        v74Var.setItemAnimator(kh3Var);
        final byte b = 0;
        v74Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: e64
            public final /* synthetic */ i94 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b2 = b;
                i94 i94Var = this.b;
                switch (b2) {
                    case 0:
                        g13 e = g13.e();
                        v74 v74Var2 = i94Var.T;
                        i94Var.getMeasuredHeight();
                        return e.i(motionEvent, v74Var2, null, i94Var.j2, bqdVar);
                    case 1:
                        return g13.e().i(motionEvent, i94Var.l0, i94Var.q0, i94Var.j2, bqdVar);
                    default:
                        g13 e2 = g13.e();
                        s64 s64Var = i94Var.H0;
                        i94Var.getMeasuredHeight();
                        return e2.i(motionEvent, s64Var, i94Var.E0, i94Var.j2, bqdVar);
                }
            }
        });
        v74Var.setOnItemLongClickListener(new d64(this, (byte) 1));
        v74Var.setInstantClick(true);
        k74 k74Var = new k74(this);
        this.U = k74Var;
        v74Var.setLayoutManager(k74Var);
        v74Var.setTopGlowOffset(an.M(38.0f));
        v74Var.setBottomGlowOffset(an.M(36.0f));
        v74Var.setPadding(an.M(5.0f), an.M(36.0f), an.M(5.0f), an.M(44.0f));
        int i5 = fqd.tf;
        hrd.l(v74Var, 21, i5, bqdVar);
        v74Var.setItemSelectorColorProvider(new av3((byte) 13));
        v74Var.setClipToPadding(false);
        k74Var.O = new l74(this);
        t74 t74Var3 = new t74(this);
        this.V = t74Var3;
        v74Var.setAdapter(t74Var3);
        v74Var.i(new kt(this, (byte) 7));
        this.W = new i84(this, context);
        j74Var2.addView(v74Var, hyg.c(-1.0f, -1));
        v87 v87Var = new v87(v74Var, k74Var);
        this.f0 = v87Var;
        v87Var.i = new m74(this);
        v74Var.setOnScrollListener(new n74(this));
        if (eVar != null) {
            c64Var = new c64(this, (byte) 2);
            i = -1;
            j74Var = j74Var2;
            z9 = z7;
            context2 = context;
            bqdVar2 = bqdVar;
            ab5Var = ab5Var2;
            arrayList = arrayList2;
            da5Var = da5Var2;
            t74Var = t74Var3;
            i2 = i4;
            z8 = z;
        } else {
            c64Var = null;
            z8 = z;
            i = -1;
            j74Var = j74Var2;
            z9 = z7;
            context2 = context;
            bqdVar2 = bqdVar;
            ab5Var = ab5Var2;
            arrayList = arrayList2;
            da5Var = da5Var2;
            t74Var = t74Var3;
            i2 = i4;
        }
        o74 o74Var = new o74(this, context2, bqdVar2, z8, c64Var, z9);
        this.M = o74Var;
        if (z4) {
            k64 k64Var = new k64(this, context2);
            this.c0 = k64Var;
            j74Var.addView(k64Var, new FrameLayout.LayoutParams(i, an.i1() + M));
            k64Var.d.setOnFocusChangeListener(new l64(this));
            sx4 sx4Var = new sx4(context2, bqdVar2);
            this.b0 = sx4Var;
            sx4Var.setVisibility(8);
            final byte b2 = 0;
            sx4Var.setOnBackClickListener(new View.OnClickListener(this) { // from class: f64
                public final /* synthetic */ i94 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    i94 i94Var = this.b;
                    switch (b3) {
                        case 0:
                            i84 i84Var = i94Var.W;
                            d84 d84Var = i84Var.c;
                            int childCount = d84Var.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                ((rx4) d84Var.getChildAt(i6)).a(false, true);
                            }
                            i84Var.d = 0L;
                            i84Var.J.b.a(false, true);
                            i84Var.f();
                            break;
                        case 1:
                            d94 d94Var = i94Var.D0;
                            d84 d84Var2 = d94Var.c;
                            int childCount2 = d84Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((rx4) d84Var2.getChildAt(i7)).a(false, true);
                            }
                            d94Var.d = 0L;
                            d94Var.U.a.a(false, true);
                            d94Var.f();
                            break;
                        case 2:
                            j84 j84Var = i94Var.x1;
                            if (j84Var != null) {
                                j84Var.v();
                                break;
                            }
                            break;
                        default:
                            int currentItem = i94Var.h.getCurrentItem();
                            w84 w84Var = currentItem == 0 ? i94Var.c0 : currentItem == 1 ? i94Var.s0 : i94Var.K0;
                            if (w84Var != null) {
                                u84 u84Var = w84Var.d;
                                u84Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                u84Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                u84Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                break;
                            }
                            break;
                    }
                }
            });
            j74Var.addView(sx4Var, new FrameLayout.LayoutParams(i, M));
        }
        if (Color.alpha(x(i5)) >= 255) {
            hrd.h(i5, bqdVar2, o74Var);
        }
        t74Var.G(true);
        o74Var.p(getEmojipacks());
        j74Var.addView(o74Var, hyg.c(36.0f, i));
        View view = new View(context2);
        this.S = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i6 = fqd.wf;
        hrd.h(i6, bqdVar2, view);
        t74 t74Var4 = t74Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, an.i1(), 51);
        layoutParams.topMargin = an.M(36.0f);
        j74Var.addView(view, layoutParams);
        qx4 qx4Var = new qx4(context2, bqdVar2);
        this.P = qx4Var;
        qfa qfaVar = new qfa(context2, bqdVar2, (byte) 16);
        this.O = qfaVar;
        qfaVar.setVisibility(8);
        qfaVar.addView(qx4Var, hyg.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        j74Var.addView(qfaVar, hyg.e(i, -2, 80));
        if (z2) {
            tba tbaVar = tba.b;
            if (z3) {
                m64 m64Var = new m64(this, context2);
                this.k0 = m64Var;
                e94 e94Var2 = new e94();
                e94Var2.a = (byte) 1;
                e94Var2.b = m64Var;
                arrayList.add(e94Var2);
                n64 n64Var = new n64(this, context2);
                this.l0 = n64Var;
                da5Var.b(n64Var);
                n64Var.setClipToPadding(false);
                o84 o84Var = new o84(this);
                this.m0 = o84Var;
                n64Var.setLayoutManager(o84Var);
                n64Var.i(new o64(this));
                n64Var.setPadding(0, M, 0, an.M(44.0f) + this.s2);
                ((h4b) n64Var.getItemAnimator()).m = false;
                n84 n84Var = new n84(this, context2, true, ConnectionsManager.DEFAULT_DATACENTER_ID);
                this.r0 = n84Var;
                n64Var.setAdapter(n84Var);
                this.n0 = new n84(this, context2, false, 0);
                n64Var.setOnScrollListener(new h94(this, 2));
                final byte b3 = 1;
                n64Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: e64
                    public final /* synthetic */ i94 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b22 = b3;
                        i94 i94Var = this.b;
                        switch (b22) {
                            case 0:
                                g13 e = g13.e();
                                v74 v74Var2 = i94Var.T;
                                i94Var.getMeasuredHeight();
                                return e.i(motionEvent, v74Var2, null, i94Var.j2, bqdVar2);
                            case 1:
                                return g13.e().i(motionEvent, i94Var.l0, i94Var.q0, i94Var.j2, bqdVar2);
                            default:
                                g13 e2 = g13.e();
                                s64 s64Var = i94Var.H0;
                                i94Var.getMeasuredHeight();
                                return e2.i(motionEvent, s64Var, i94Var.E0, i94Var.j2, bqdVar2);
                        }
                    }
                });
                final byte b4 = 0;
                ?? r12 = new dn9(this) { // from class: g64
                    public final /* synthetic */ i94 b;

                    {
                        this.b = this;
                    }

                    @Override // dn9
                    public final void e(int i7, View view2) {
                        byte b5 = b4;
                        i94 i94Var = this.b;
                        switch (b5) {
                            case 0:
                                n64 n64Var2 = i94Var.l0;
                                n84 n84Var2 = i94Var.n0;
                                n84 n84Var3 = i94Var.r0;
                                if (i94Var.x1 != null) {
                                    n84Var3.getClass();
                                    ArrayList arrayList3 = n84Var3.y;
                                    if (n64Var2.getAdapter() != n84Var3) {
                                        if (n64Var2.getAdapter() == n84Var2 && i7 >= 0 && i7 < n84Var2.y.size()) {
                                            i94Var.x1.u(view2, n84Var2.y.get(i7), n84Var2.x, n84Var2.n, true, 0, 0);
                                            i94Var.W();
                                            break;
                                        }
                                    } else if (i7 >= 0) {
                                        int i8 = n84Var3.L;
                                        if (i7 >= i8) {
                                            int i9 = i8 > 0 ? (i7 - i8) - 1 : i7;
                                            if (i9 >= 0 && i9 < arrayList3.size()) {
                                                i94Var.x1.u(view2, arrayList3.get(i9), null, n84Var3.n, true, 0, 0);
                                                break;
                                            }
                                        } else {
                                            i94Var.x1.u(view2, i94Var.m1.get(i7), null, "gif", true, 0, 0);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                un9 adapter = i94Var.H0.getAdapter();
                                d94 d94Var = i94Var.D0;
                                String str = adapter == d94Var ? d94Var.R : null;
                                if (view2 instanceof glb) {
                                    glb glbVar = (glb) view2;
                                    if (glbVar.getSticker() != null && hh7.i4(glbVar.getSticker()) && !aee.h(k5.a(i94Var.g1).a).p()) {
                                        g13.e().n(glbVar);
                                        break;
                                    } else {
                                        g13.e().k();
                                        if (!glbVar.r) {
                                            glbVar.r = true;
                                            glbVar.n = 0.5f;
                                            glbVar.y = 0L;
                                            flb flbVar = glbVar.a;
                                            flbVar.setAlpha(0.5f * glbVar.L);
                                            flbVar.invalidate();
                                            glbVar.s = System.currentTimeMillis();
                                            glbVar.invalidate();
                                            i94Var.x1.x(glbVar, glbVar.getSticker(), str, glbVar.getParentObject(), glbVar.getSendAnimationData(), true, 0);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                };
                this.q0 = r12;
                n64Var.setOnItemClickListener((dn9) r12);
                m64Var.addView(n64Var, hyg.c(-1.0f, -1));
                p64 p64Var = new p64(this, context2);
                this.s0 = p64Var;
                m64Var.addView(p64Var, new FrameLayout.LayoutParams(-1, an.i1() + M));
                r74 r74Var = new r74(this, context2, bqdVar2);
                this.t0 = r74Var;
                r74Var.setType(tbaVar);
                r74Var.setUnderlineHeight(an.i1());
                r74Var.setIndicatorColor(x(i2));
                r74Var.setUnderlineColor(x(i6));
                hrd.h(i5, bqdVar2, r74Var);
                V();
                r74Var.setDelegate(new d64(this, (byte) 2));
                n84Var.F("", "", true, true, true);
            }
            q64 q64Var = new q64(this, context2, z5);
            this.B0 = q64Var;
            c57.e0(i3).E(0);
            c57.e0(i3).A();
            s64 s64Var = new s64(this, context2);
            this.H0 = s64Var;
            da5Var.b(s64Var);
            t64 t64Var = new t64(this);
            this.I0 = t64Var;
            s64Var.setLayoutManager(t64Var);
            t64Var.O = new u64(this);
            s64Var.setPadding(0, an.M(36.0f), 0, an.M(44.0f));
            s64Var.setClipToPadding(false);
            e94 e94Var3 = new e94();
            final byte b5 = 2;
            e94Var3.a = (byte) 2;
            e94Var3.b = q64Var;
            arrayList.add(e94Var3);
            this.D0 = new d94(this, context2);
            a94 a94Var = new a94(this, context2);
            this.C0 = a94Var;
            s64Var.setAdapter(a94Var);
            s64Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: e64
                public final /* synthetic */ i94 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b22 = b5;
                    i94 i94Var = this.b;
                    switch (b22) {
                        case 0:
                            g13 e = g13.e();
                            v74 v74Var2 = i94Var.T;
                            i94Var.getMeasuredHeight();
                            return e.i(motionEvent, v74Var2, null, i94Var.j2, bqdVar2);
                        case 1:
                            return g13.e().i(motionEvent, i94Var.l0, i94Var.q0, i94Var.j2, bqdVar2);
                        default:
                            g13 e2 = g13.e();
                            s64 s64Var2 = i94Var.H0;
                            i94Var.getMeasuredHeight();
                            return e2.i(motionEvent, s64Var2, i94Var.E0, i94Var.j2, bqdVar2);
                    }
                }
            });
            final byte b6 = 1;
            ?? r4 = new dn9(this) { // from class: g64
                public final /* synthetic */ i94 b;

                {
                    this.b = this;
                }

                @Override // dn9
                public final void e(int i7, View view2) {
                    byte b52 = b6;
                    i94 i94Var = this.b;
                    switch (b52) {
                        case 0:
                            n64 n64Var2 = i94Var.l0;
                            n84 n84Var2 = i94Var.n0;
                            n84 n84Var3 = i94Var.r0;
                            if (i94Var.x1 != null) {
                                n84Var3.getClass();
                                ArrayList arrayList3 = n84Var3.y;
                                if (n64Var2.getAdapter() != n84Var3) {
                                    if (n64Var2.getAdapter() == n84Var2 && i7 >= 0 && i7 < n84Var2.y.size()) {
                                        i94Var.x1.u(view2, n84Var2.y.get(i7), n84Var2.x, n84Var2.n, true, 0, 0);
                                        i94Var.W();
                                        break;
                                    }
                                } else if (i7 >= 0) {
                                    int i8 = n84Var3.L;
                                    if (i7 >= i8) {
                                        int i9 = i8 > 0 ? (i7 - i8) - 1 : i7;
                                        if (i9 >= 0 && i9 < arrayList3.size()) {
                                            i94Var.x1.u(view2, arrayList3.get(i9), null, n84Var3.n, true, 0, 0);
                                            break;
                                        }
                                    } else {
                                        i94Var.x1.u(view2, i94Var.m1.get(i7), null, "gif", true, 0, 0);
                                        break;
                                    }
                                }
                            }
                            break;
                        default:
                            un9 adapter = i94Var.H0.getAdapter();
                            d94 d94Var = i94Var.D0;
                            String str = adapter == d94Var ? d94Var.R : null;
                            if (view2 instanceof glb) {
                                glb glbVar = (glb) view2;
                                if (glbVar.getSticker() != null && hh7.i4(glbVar.getSticker()) && !aee.h(k5.a(i94Var.g1).a).p()) {
                                    g13.e().n(glbVar);
                                    break;
                                } else {
                                    g13.e().k();
                                    if (!glbVar.r) {
                                        glbVar.r = true;
                                        glbVar.n = 0.5f;
                                        glbVar.y = 0L;
                                        flb flbVar = glbVar.a;
                                        flbVar.setAlpha(0.5f * glbVar.L);
                                        flbVar.invalidate();
                                        glbVar.s = System.currentTimeMillis();
                                        glbVar.invalidate();
                                        i94Var.x1.x(glbVar, glbVar.getSticker(), str, glbVar.getParentObject(), glbVar.getSendAnimationData(), true, 0);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            };
            this.E0 = r4;
            s64Var.setOnItemClickListener((dn9) r4);
            hrd.l(s64Var, 21, i5, bqdVar2);
            q64Var.addView(s64Var);
            this.e0 = new v87(s64Var, t64Var);
            v64 v64Var = new v64(this, context2);
            this.K0 = v64Var;
            q64Var.addView(v64Var, new FrameLayout.LayoutParams(-1, an.i1() + M));
            sx4 sx4Var2 = new sx4(context2, bqdVar2);
            this.L0 = sx4Var2;
            sx4Var2.setVisibility(8);
            final byte b7 = 1;
            sx4Var2.setOnBackClickListener(new View.OnClickListener(this) { // from class: f64
                public final /* synthetic */ i94 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b32 = b7;
                    i94 i94Var = this.b;
                    switch (b32) {
                        case 0:
                            i84 i84Var = i94Var.W;
                            d84 d84Var = i84Var.c;
                            int childCount = d84Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((rx4) d84Var.getChildAt(i62)).a(false, true);
                            }
                            i84Var.d = 0L;
                            i84Var.J.b.a(false, true);
                            i84Var.f();
                            break;
                        case 1:
                            d94 d94Var = i94Var.D0;
                            d84 d84Var2 = d94Var.c;
                            int childCount2 = d84Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((rx4) d84Var2.getChildAt(i7)).a(false, true);
                            }
                            d94Var.d = 0L;
                            d94Var.U.a.a(false, true);
                            d94Var.f();
                            break;
                        case 2:
                            j84 j84Var = i94Var.x1;
                            if (j84Var != null) {
                                j84Var.v();
                                break;
                            }
                            break;
                        default:
                            int currentItem = i94Var.h.getCurrentItem();
                            w84 w84Var = currentItem == 0 ? i94Var.c0 : currentItem == 1 ? i94Var.s0 : i94Var.K0;
                            if (w84Var != null) {
                                u84 u84Var = w84Var.d;
                                u84Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                u84Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                u84Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                break;
                            }
                            break;
                    }
                }
            });
            q64Var.addView(sx4Var2, new FrameLayout.LayoutParams(-1, M));
            z10 = z5;
            w64 w64Var = new w64(this, context2, bqdVar2, eVar, z10);
            this.F0 = w64Var;
            w64Var.setDragEnabled(true);
            w64Var.setWillNotDraw(false);
            w64Var.setType(tbaVar);
            w64Var.setUnderlineHeight(s64Var.canScrollVertically(-1) ? an.i1() : 0);
            w64Var.setIndicatorColor(x(i2));
            w64Var.setUnderlineColor(x(i6));
            if (viewGroup == null || !z10) {
                q64Var.addView(w64Var, hyg.e(-1, 36, 51));
            } else {
                x64 x64Var = new x64(this, context2);
                this.G0 = x64Var;
                x64Var.addView(w64Var, hyg.e(-1, 36, 51));
                viewGroup.addView(x64Var, hyg.c(-2.0f, -1));
            }
            X(true);
            w64Var.setDelegate(new d64(this, (byte) 4));
            s64Var.setOnScrollListener(new h94(this, 0));
            qx4 qx4Var2 = new qx4(context2, bqdVar2);
            this.R = qx4Var2;
            qfa qfaVar2 = new qfa(context2, bqdVar2, (byte) 16);
            this.Q = qfaVar2;
            qfaVar2.setVisibility(8);
            qfaVar2.addView(qx4Var2, hyg.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            q64Var.addView(qfaVar2, hyg.e(-1, -2, 80));
        } else {
            z10 = z5;
        }
        this.e.clear();
        this.e.addAll(this.d);
        y64 y64Var = new y64(this, context2);
        this.h = y64Var;
        y64Var.b(new w95(da5Var, y64Var));
        y64Var.setOverScrollMode(2);
        c84 c84Var = new c84(this);
        this.P0 = c84Var;
        y64Var.setAdapter(c84Var);
        z64 z64Var = new z64(this, context2);
        this.y = z64Var;
        z64Var.setHapticFeedbackEnabled(true);
        z64Var.setImageResource(R.drawable.smiles_tab_clear);
        int t = z7 ? t(0.6f) : x(fqd.Df);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        z64Var.setColorFilter(new PorterDuffColorFilter(t, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        z64Var.setScaleType(scaleType);
        z64Var.setContentDescription(oo6.M0(2131754916, null));
        z64Var.setFocusable(true);
        z64Var.setOnClickListener(new a74());
        y4h.a(z64Var);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, hyg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (an.i1() / an.p) + 40.0f));
        } else {
            addView(frameLayout, hyg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.s = frameLayout2;
        addView(frameLayout2, hyg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n = frameLayout3;
        View view2 = new View(context2);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, an.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, hyg.e(-1, 48, 80));
            frameLayout3.addView(z64Var, hyg.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context2);
                this.H = imageView;
                imageView.setImageResource(R.drawable.smiles_tab_settings);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(fqd.Df), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(oo6.M0(2131745051, null));
                y4h.a(imageView);
                frameLayout3.addView(imageView, hyg.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                final byte b8 = 2;
                imageView.setOnClickListener(new View.OnClickListener(this) { // from class: f64
                    public final /* synthetic */ i94 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b32 = b8;
                        i94 i94Var = this.b;
                        switch (b32) {
                            case 0:
                                i84 i84Var = i94Var.W;
                                d84 d84Var = i84Var.c;
                                int childCount = d84Var.getChildCount();
                                for (int i62 = 0; i62 < childCount; i62++) {
                                    ((rx4) d84Var.getChildAt(i62)).a(false, true);
                                }
                                i84Var.d = 0L;
                                i84Var.J.b.a(false, true);
                                i84Var.f();
                                break;
                            case 1:
                                d94 d94Var = i94Var.D0;
                                d84 d84Var2 = d94Var.c;
                                int childCount2 = d84Var2.getChildCount();
                                for (int i7 = 0; i7 < childCount2; i7++) {
                                    ((rx4) d84Var2.getChildAt(i7)).a(false, true);
                                }
                                d94Var.d = 0L;
                                d94Var.U.a.a(false, true);
                                d94Var.f();
                                break;
                            case 2:
                                j84 j84Var = i94Var.x1;
                                if (j84Var != null) {
                                    j84Var.v();
                                    break;
                                }
                                break;
                            default:
                                int currentItem = i94Var.h.getCurrentItem();
                                w84 w84Var = currentItem == 0 ? i94Var.c0 : currentItem == 1 ? i94Var.s0 : i94Var.K0;
                                if (w84Var != null) {
                                    u84 u84Var = w84Var.d;
                                    u84Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    u84Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    u84Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
            la8 la8Var = new la8(context2, bqdVar2);
            this.x = la8Var;
            la8Var.setViewPager(y64Var);
            la8Var.setShouldExpand(false);
            la8Var.setIndicatorHeight(an.M(3.0f));
            la8Var.setIndicatorColor(fr2.p(x(fqd.Af), 20));
            la8Var.setUnderlineHeight(0);
            la8Var.setTabPaddingLeftRight(an.M(11.0f));
            la8Var.setPadding(an.M(4.0f), an.M(11.0f), an.M(4.0f), an.M(11.0f));
            frameLayout3.addView(la8Var, hyg.e(-2, 48, 81));
            la8Var.setOnPageChangeListener(new b74(this, z10));
            ImageView imageView2 = new ImageView(context2);
            this.I = imageView2;
            imageView2.setImageResource(R.drawable.smiles_tab_search);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : x(fqd.Df), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(oo6.M0(2131745398, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, hyg.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            final byte b9 = 3;
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: f64
                public final /* synthetic */ i94 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view22) {
                    byte b32 = b9;
                    i94 i94Var = this.b;
                    switch (b32) {
                        case 0:
                            i84 i84Var = i94Var.W;
                            d84 d84Var = i84Var.c;
                            int childCount = d84Var.getChildCount();
                            for (int i62 = 0; i62 < childCount; i62++) {
                                ((rx4) d84Var.getChildAt(i62)).a(false, true);
                            }
                            i84Var.d = 0L;
                            i84Var.J.b.a(false, true);
                            i84Var.f();
                            break;
                        case 1:
                            d94 d94Var = i94Var.D0;
                            d84 d84Var2 = d94Var.c;
                            int childCount2 = d84Var2.getChildCount();
                            for (int i7 = 0; i7 < childCount2; i7++) {
                                ((rx4) d84Var2.getChildAt(i7)).a(false, true);
                            }
                            d94Var.d = 0L;
                            d94Var.U.a.a(false, true);
                            d94Var.f();
                            break;
                        case 2:
                            j84 j84Var = i94Var.x1;
                            if (j84Var != null) {
                                j84Var.v();
                                break;
                            }
                            break;
                        default:
                            int currentItem = i94Var.h.getCurrentItem();
                            w84 w84Var = currentItem == 0 ? i94Var.c0 : currentItem == 1 ? i94Var.s0 : i94Var.K0;
                            if (w84Var != null) {
                                u84 u84Var = w84Var.d;
                                u84Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                u84Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                u84Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            addView(frameLayout3, hyg.d(56, 48.0f, (oo6.a0 ? 3 : 5) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            f3a g0 = fqd.g0(an.M(56.0f), x(i5), x(i5));
            y4h.a(z64Var);
            z64Var.setPadding(0, 0, an.M(2.0f), 0);
            z64Var.setBackground(g0);
            z64Var.setContentDescription(oo6.M0(2131754916, null));
            z64Var.setFocusable(true);
            frameLayout3.addView(z64Var, hyg.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(y64Var, 0, hyg.e(-1, -1, 51));
        ac acVar = new ac(context2, (byte) 18);
        this.R0 = acVar;
        int M3 = an.M(6.0f);
        int i7 = fqd.bg;
        ShapeDrawable Z = fqd.Z(M3, x(i7));
        drd M4 = hrd.M(i7);
        acVar.setBackground(Z);
        hrd.j(acVar, Z, M4, null, bqdVar2);
        hrd.X(acVar, fqd.ag, bqdVar2);
        acVar.setPadding(an.M(12.0f), an.M(7.0f), an.M(12.0f), an.M(7.0f));
        acVar.setGravity(16);
        acVar.setTextSize(1, 14.0f);
        acVar.setVisibility(4);
        addView(acVar, hyg.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.G1 = an.M(an.S1() ? 40.0f : 32.0f);
        Field field = z34.f;
        z34 z34Var = new z34(new y34(context2, bqdVar2));
        Field field2 = z34.f;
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
            z34.f = field2;
        }
        if (field2 != null) {
            try {
                z34Var.a = (ViewTreeObserver.OnScrollChangedListener) field2.get(z34Var);
                z34.f.set(z34Var, z34.g);
            } catch (Exception unused3) {
                z34Var.a = null;
            }
        }
        this.F1 = z34Var;
        z34Var.c.setOnSelectionUpdateListener(new gc2(this, (byte) 24));
        this.E1 = wp7.f1().getInt("selected_page", 0);
        HashMap hashMap = o24.h;
        if (!o24.k) {
            o24.k = true;
            SharedPreferences f1 = wp7.f1();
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
                    f1.edit().remove("emojis").commit();
                    o24.s();
                } else {
                    String string2 = f1.getString("emojis2", "");
                    if (string2 != null && string2.length() > 0) {
                        for (String str : string2.split(",")) {
                            String[] split3 = str.split("=");
                            hashMap.put(split3[0], Utilities.z(split3[1]));
                        }
                    }
                }
                if (hashMap.isEmpty() && !f1.getBoolean("filled_default", false)) {
                    int i12 = 0;
                    while (true) {
                        String[] strArr2 = o24.o;
                        if (i12 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i12], Integer.valueOf(strArr2.length - i12));
                        i12++;
                    }
                    f1.edit().putBoolean("filled_default", true).commit();
                    o24.s();
                }
                o24.t();
            } catch (Exception e) {
                lk4.g(e, true);
            }
            try {
                String string3 = f1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        o24.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z11 = true;
                lk4.g(e2, true);
                t74Var2 = t74Var4;
            }
        }
        t74Var2 = t74Var4;
        z11 = true;
        t74Var2.F(false);
        G(z11, z2, z3, false);
        if (Build.VERSION.SDK_INT >= 31) {
            jx3 jx3Var = new jx3(false);
            this.m2 = jx3Var;
            da5Var.a(jx3Var);
            eb5 eb5Var = new eb5(null);
            eb5Var.f = ab5Var;
            eb5Var.d = jx3Var;
            eb5Var.e = -2;
            go0Var = new go0(eb5Var, eb5Var, eb5Var);
            go0Var.k = true;
            int M5 = an.M(gl6.e(262144) ? 8.0f : 48.0f);
            go0Var.d = M5;
            go0Var.e = M5;
            go0Var.j = da5Var;
        } else {
            ab5 ab5Var3 = ab5Var;
            go0Var = new go0(ab5Var3, ab5Var3, ab5Var3);
            go0Var.j = da5Var;
            this.m2 = null;
        }
        this.n2 = new sd0(this, (byte) 5);
        setBlurredBackgroundDrawableFactory(go0Var);
        da5Var.i(this);
        da5Var.a = new d64(this, (byte) 0);
    }

    public static String a(String str, String str2) {
        String str3;
        boolean z = true;
        if (zv2.c(str) != null) {
            if (zv2.c(str) == null) {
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
        if (o24.b(str)) {
            str = rw2.n(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = rw2.n(2, 0, str);
        } else if (length <= 3 || str.charAt(str.length() - 3) != 8205) {
            str3 = null;
        } else {
            str3 = str.substring(str.length() - 3);
            str = rw2.n(3, 0, str);
        }
        String i = w50.i(str, str2);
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
        v84 v84Var;
        int i = this.E1;
        if (i != 0 && this.A1) {
            this.E1 = 0;
            i = 0;
        }
        if (i == 0 && this.z1) {
            this.E1 = 1;
            i = 1;
        }
        y64 y64Var = this.h;
        if (i == 0 || z || this.e.size() == 1) {
            J(true, false);
            O(false, false);
            if (y64Var.getCurrentItem() != 0) {
                y64Var.x(0, !z);
            }
            if (z2) {
                an.i3(new c64(this, (byte) 3), 350L);
            }
        } else {
            int i2 = this.E1;
            if (i2 == 1) {
                J(false, false);
                O(this.y0 || this.z0, false);
                if (y64Var.getCurrentItem() != 2) {
                    y64Var.x(2, false);
                }
                w64 w64Var = this.F0;
                if (w64Var != null) {
                    this.W0 = true;
                    int i3 = this.K1;
                    if (i3 >= 0) {
                        w64Var.m(i3);
                    } else {
                        int i4 = this.J1;
                        if (i4 >= 0) {
                            w64Var.m(i4);
                        } else {
                            w64Var.m(this.I1);
                        }
                    }
                    this.W0 = false;
                    this.I0.g1(0, 0);
                }
            } else if (i2 == 2) {
                J(false, false);
                O(false, false);
                if (y64Var.getCurrentItem() != 1) {
                    y64Var.x(1, false);
                }
                r74 r74Var = this.t0;
                if (r74Var != null) {
                    r74Var.m(0);
                }
                p64 p64Var = this.s0;
                if (p64Var != null && (v84Var = p64Var.r) != null) {
                    v84Var.R1(null);
                }
            }
        }
        K(true);
    }

    public final void B() {
        a94 a94Var = this.C0;
        if (a94Var != null) {
            a94Var.f();
        }
        d94 d94Var = this.D0;
        if (d94Var != null) {
            d94Var.f();
        }
        if (g13.e().E) {
            g13.e().b();
        }
        g13.e().k();
    }

    public final void C(int i) {
        j84 j84Var = this.x1;
        if ((j84Var == null || !j84Var.z()) && i != 0) {
            HorizontalScrollView w = w(i);
            this.U0[i] = 0;
            w.setTranslationY(0.0f);
        }
    }

    public final void D(int i, int i2) {
        k74 k74Var = this.U;
        View m = k74Var.m(i);
        int K0 = k74Var.K0();
        if ((m == null && Math.abs(i - K0) > k74Var.J * 9.0f) || !pwa.c()) {
            r3 = k74Var.K0() < i ? (byte) 0 : (byte) 1;
            v87 v87Var = this.f0;
            v87Var.b = r3;
            v87Var.d(i, i2, false, false);
            return;
        }
        this.N0 = true;
        z24 z24Var = new z24(r3, this.T.getContext(), this);
        z24Var.a = i;
        z24Var.p = i2;
        k74Var.v0(z24Var);
    }

    public final void E(int i, int i2) {
        t64 t64Var = this.I0;
        View m = t64Var.m(i);
        int K0 = t64Var.K0();
        if (m != null || Math.abs(i - K0) <= 40) {
            this.N0 = true;
            this.H0.E0(i);
        } else {
            int i3 = t64Var.K0() < i ? 0 : 1;
            v87 v87Var = this.e0;
            v87Var.b = i3;
            v87Var.d(i, i2, false, false);
        }
    }

    public final void F(r84 r84Var, String str) {
        String str2;
        j84 j84Var;
        if (r84Var != null) {
            if (r84Var.getSpan() == null) {
                this.F2 = SystemClock.elapsedRealtime();
                K(true);
                String str3 = str != null ? str : (String) r84Var.getTag();
                new SpannableStringBuilder().append((CharSequence) str3);
                if (str != null) {
                    j84 j84Var2 = this.x1;
                    if (j84Var2 != null) {
                        j84Var2.m(o24.c(str));
                        return;
                    }
                    return;
                }
                if (!r84Var.b && (str2 = (String) o24.j.get(str3)) != null) {
                    str3 = a(str3, str2);
                }
                d(str3);
                j84 j84Var3 = this.x1;
                if (j84Var3 != null) {
                    j84Var3.m(o24.c(str3));
                    return;
                }
                return;
            }
            if (this.x1 != null) {
                long j = r84Var.getSpan().documentId;
                TLRPC.Document document = r84Var.getSpan().document;
                w74 w74Var = r84Var.e;
                boolean z = w74Var != null && w74Var.i;
                if (document == null) {
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.u1;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        w74 w74Var2 = (w74) arrayList.get(i);
                        int i2 = 0;
                        while (true) {
                            ArrayList arrayList2 = w74Var2.c;
                            if (arrayList2 != null && i2 < arrayList2.size()) {
                                if (((TLRPC.Document) w74Var2.c.get(i2)).id == j) {
                                    document = (TLRPC.Document) w74Var2.c.get(i2);
                                    break;
                                }
                                i2++;
                            }
                        }
                        i++;
                    }
                }
                int i3 = this.g1;
                if (document == null) {
                    document = pn.e(i3, j);
                }
                String V = document != null ? hh7.V(document) : null;
                if (hh7.y3(document) || aee.h(i3).p() || (((j84Var = this.x1) != null && j84Var.h()) || this.Y0 || z)) {
                    this.F2 = SystemClock.elapsedRealtime();
                    K(true);
                    d("animated_" + j);
                    this.x1.w(j, document, V, r84Var.b);
                    return;
                }
                K(false);
                e eVar = this.c2;
                w51 b0 = eVar != null ? w51.b0(eVar) : new w51(this.r, this.d2);
                if (this.k2 || eVar == null) {
                    b0.r(document, an.X2(oo6.M0(2131743313, null)), oo6.M0(2131746599, null), new c64(this, (byte) 4)).j();
                } else {
                    b0.K(R.raw.saved_messages, an.X2(oo6.M0(2131743312, null)), oo6.M0(2131747382, null), new c64(this, (byte) 5)).j();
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
            if (((e94) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((e94) arrayList2.get(i));
            }
            if (((e94) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((e94) arrayList2.get(i));
            }
            if (((e94) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((e94) arrayList2.get(i));
            }
            i++;
        }
        la8 la8Var = this.x;
        if (la8Var != null) {
            an.Y3(la8Var, arrayList.size() > 1, 1.0f, true, z4);
        }
        y64 y64Var = this.h;
        if (y64Var != null) {
            y64Var.setAdapter(null);
            y64Var.setAdapter(this.P0);
            if (la8Var != null) {
                la8Var.setViewPager(y64Var);
            }
        }
    }

    public final void H(final qx4 qx4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        d94 d94Var;
        i84 i84Var;
        if (stickerSet != null) {
            if (!z || (i84Var = this.W) == null || i84Var.d == stickerSet.id) {
                if (z || (d94Var = this.D0) == null || d94Var.d == stickerSet.id) {
                    final boolean E0 = c57.e0(this.g1).E0(stickerSet.id, true);
                    boolean z3 = stickerSet.masks;
                    if (E0) {
                        if (z3) {
                            G = oo6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                        } else {
                            boolean z4 = stickerSet.emojis;
                            int i = stickerSet.count;
                            G = z4 ? oo6.G(i, "RemoveManyEmojiCount", new Object[0]) : oo6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    } else if (z3) {
                        G = oo6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                    } else {
                        boolean z5 = stickerSet.emojis;
                        int i2 = stickerSet.count;
                        G = z5 ? oo6.G(i2, "AddManyEmojiCount", new Object[0]) : oo6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                    qx4Var.i(G, z2, true);
                    qx4Var.p0.a(!E0, z2);
                    qx4Var.setOnClickListener(new View.OnClickListener() { // from class: j64
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            i94 i94Var = i94.this;
                            c57 e0 = c57.e0(i94Var.g1);
                            Context context = i94Var.getContext();
                            int i3 = E0 ? 0 : 2;
                            e eVar = i94Var.c2;
                            FrameLayout frameLayout = i94Var.s;
                            qx4 qx4Var2 = qx4Var;
                            TLObject tLObject2 = tLObject;
                            TLRPC.StickerSet stickerSet2 = stickerSet;
                            TLRPC.Document document2 = document;
                            boolean z6 = z;
                            e0.k2(context, tLObject2, document2, i3, eVar, frameLayout, false, true, new sna(i94Var, qx4Var2, tLObject2, stickerSet2, document2, z6), false);
                            i94Var.H(qx4Var2, tLObject2, stickerSet2, document2, z6, true);
                        }
                    });
                }
            }
        }
    }

    public final void I(long j, boolean z, boolean z2) {
        la8 la8Var = this.x;
        if (la8Var != null) {
            this.z1 = z;
            this.A1 = z2;
            if (z2 || z) {
                this.y1 = j;
            } else {
                this.y1 = 0L;
            }
            int i = z2 ? 2 : 0;
            LinearLayout linearLayout = la8Var.d;
            View childAt = i >= linearLayout.getChildCount() ? null : linearLayout.getChildAt(i);
            if (childAt != null) {
                childAt.setAlpha(this.y1 != 0 ? 0.15f : 1.0f);
                long j2 = this.y1;
                y64 y64Var = this.h;
                if (z2) {
                    if (j2 == 0 || y64Var.getCurrentItem() == 0) {
                        return;
                    }
                    J(true, true);
                    O(false, true);
                    y64Var.x(0, false);
                    return;
                }
                if (j2 == 0 || y64Var.getCurrentItem() == 1) {
                    return;
                }
                J(false, true);
                O(false, true);
                y64Var.x(1, false);
            }
        }
    }

    public final void J(boolean z, boolean z2) {
        z64 z64Var = this.y;
        Object tag = z64Var.getTag();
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
        z64Var.setTag(z ? null : 1);
        if (!z2) {
            z64Var.setAlpha(z ? 1.0f : 0.0f);
            z64Var.setScaleX(z ? 1.0f : 0.0f);
            z64Var.setScaleY(z ? 1.0f : 0.0f);
            z64Var.setVisibility(z ? (byte) 0 : (byte) 4);
            return;
        }
        if (z) {
            z64Var.setVisibility(0);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.J = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(z64Var, (Property<z64, Float>) View.ALPHA, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(z64Var, (Property<z64, Float>) View.SCALE_X, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(z64Var, (Property<z64, Float>) View.SCALE_Y, z ? 1.0f : 0.0f));
        this.J.setDuration(200L);
        this.J.setInterpolator(c93.g);
        this.J.addListener(new g74(this, z, r2));
        this.J.start();
    }

    public final void K(boolean z) {
        Integer num;
        this.L = 0.0f;
        j84 j84Var = this.x1;
        if (j84Var != null && j84Var.z()) {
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

    public final void L(boolean z, boolean z2) {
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
        this.d0.setInterpolator(c93.g);
        this.d0.addListener(new pi2((Object) this, (byte) 22));
        this.d0.start();
    }

    public final void M(boolean z) {
        for (int i = 0; i < 3; i++) {
            ph5 u = u(i);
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

    public final void N(boolean z, boolean z2, boolean z3) {
        float f;
        float translationY;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.Chat O0 = wp7.w1(this.g1).O0(Long.valueOf(this.y1));
        if (O0 != null) {
            byte b = 0;
            ac acVar = this.R0;
            if (z) {
                if (xg2.N(O0) || (tL_chatBannedRights = O0.default_banned_rights) == null || !(tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = O0.banned_rights;
                    if (tL_chatBannedRights2 == null) {
                        return;
                    }
                    if (!an.F1(tL_chatBannedRights2)) {
                        if (z2) {
                            acVar.setText(oo6.a0("AttachPlainRestricted", null, 2131753897, oo6.v(O0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = O0.banned_rights;
                        if (z3) {
                            acVar.setText(oo6.a0("AttachGifRestricted", null, 2131753923, oo6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            acVar.setText(oo6.a0("AttachStickersRestricted", null, 2131753888, oo6.v(tL_chatBannedRights3.until_date)));
                        }
                    } else if (z2) {
                        acVar.setText(oo6.M0(2131753896, null));
                    } else if (z3) {
                        acVar.setText(oo6.M0(2131753922, null));
                    } else {
                        acVar.setText(oo6.M0(2131753887, null));
                    }
                } else {
                    e eVar = this.c2;
                    if ((eVar instanceof qx1) && ((qx1) eVar).c5()) {
                        return;
                    }
                    if (z2) {
                        acVar.setText(oo6.M0(2131749205, null));
                    } else if (z3) {
                        acVar.setText(oo6.M0(2131749204, null));
                    } else {
                        acVar.setText(oo6.M0(2131749198, null));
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
                translationY = an.M(12.0f);
            } else {
                translationY = acVar.getTranslationY();
                f2 = an.M(12.0f);
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(acVar, (Property<ac, Float>) View.TRANSLATION_Y, translationY, f2));
            i64 i64Var = this.S2;
            if (i64Var != null) {
                an.r(i64Var);
            }
            if (z) {
                i64 i64Var2 = new i64(this, z2, z3, b);
                this.S2 = i64Var2;
                an.i3(i64Var2, 3500L);
            }
            this.R2.setDuration(320L);
            this.R2.setInterpolator(c93.h);
            this.R2.start();
        }
    }

    public final void O(boolean z, boolean z2) {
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
        this.K = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ALPHA, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_Y, z ? 1.0f : 0.0f));
        this.K.setDuration(200L);
        this.K.setInterpolator(c93.g);
        this.K.addListener(new g74(this, z, b));
        this.K.start();
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            v64 v64Var = this.K0;
            v64Var.setAlpha(f3);
            v64Var.setVisibility(f3 > 0.0f ? 0 : 4);
            float f4 = 1.0f - f3;
            sx4 sx4Var = this.L0;
            sx4Var.setAlpha(f4);
            sx4Var.setTranslationY((-an.M(15.0f)) * f3);
            sx4Var.setVisibility(f4 > 0.0f ? 0 : 4);
            qfa qfaVar = this.Q;
            qfaVar.setAlpha(f4);
            qfaVar.setTranslationY(an.M(30.0f) * f3);
            qfaVar.setVisibility(f4 > 0.0f ? 0 : 4);
            R();
            this.B0.invalidate();
            return;
        }
        if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            k64 k64Var = this.c0;
            k64Var.setAlpha(f5);
            k64Var.setVisibility(f5 > 0.0f ? 0 : 4);
            float f6 = 1.0f - f5;
            sx4 sx4Var2 = this.b0;
            sx4Var2.setAlpha(f6);
            sx4Var2.setTranslationY((-an.M(15.0f)) * f5);
            sx4Var2.setVisibility(f6 > 0.0f ? 0 : 4);
            qfa qfaVar2 = this.O;
            qfaVar2.setAlpha(f6);
            qfaVar2.setTranslationY(an.M(30.0f) * f5);
            qfaVar2.setVisibility(f6 > 0.0f ? 0 : 4);
            R();
            this.N.invalidate();
        }
    }

    public final void Q(boolean z) {
        n64 n64Var = this.l0;
        if (n64Var != null) {
            int childCount = n64Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = n64Var.getChildAt(i);
                if (childAt instanceof k13) {
                    ImageReceiver photoImage = ((k13) childAt).getPhotoImage();
                    if (z) {
                        photoImage.x0 = true;
                        photoImage.v0(false);
                    } else {
                        photoImage.x0 = false;
                        photoImage.w0();
                    }
                }
            }
        }
    }

    public final void R() {
        e eVar;
        if (((View) getParent()) != null) {
            float y = (getY() + (getLayoutParams().height > 0 ? getLayoutParams().height : getMeasuredHeight())) - (((an.E || ((eVar = this.c2) != null && eVar.isInBubbleMode())) && !this.Z0) ? an.M(1.0f) : r0.getHeight());
            float f = this.t2;
            FrameLayout frameLayout = this.n;
            if (f >= 0.0f) {
                y += getMeasuredHeight() - this.t2;
            } else if (frameLayout.getTop() - y < 0.0f || !this.z2) {
                y = 0.0f;
            }
            float Y1 = (-y) + an.Y1(this.G2.e, an.M(50.0f), -this.s2);
            frameLayout.setTranslationY(Y1);
            if (this.h0) {
                this.r.setTranslationY(Y1);
            }
        }
    }

    public final void S() {
        w84 w84Var;
        boolean z;
        q54 q54Var;
        boolean z2 = this.y0;
        View view = this.w;
        if (!z2) {
            setBackground(null);
            view.setBackground(null);
        } else if (an.E || this.R1) {
            Drawable background = getBackground();
            int x = x(fqd.tf);
            if (background != null && (background != this.I2 || x != this.J2)) {
                this.I2 = background;
                this.J2 = x;
                background.setColorFilter(new PorterDuffColorFilter(x, PorterDuff.Mode.MULTIPLY));
            }
        } else {
            int i = fqd.tf;
            setBackgroundColor(x(i));
            if (this.h0) {
                view.setBackgroundColor(x(i));
            }
        }
        o74 o74Var = this.M;
        if (o74Var != null) {
            if (this.y0) {
                o74Var.setBackgroundColor(x(fqd.tf));
                this.S.setBackgroundColor(x(fqd.wf));
            } else {
                o74Var.setBackground(null);
            }
        }
        z34 z34Var = this.F1;
        if (z34Var != null) {
            z34Var.c.a();
        }
        int i2 = 0;
        while (true) {
            w84Var = this.c0;
            z = this.l2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                w84Var = this.K0;
            } else if (i2 != 1) {
                w84Var = this.s0;
            }
            if (w84Var != null) {
                u84 u84Var = w84Var.d;
                FrameLayout frameLayout = w84Var.n;
                boolean z3 = this.y0;
                View view2 = w84Var.f;
                if (z3) {
                    view2.setBackgroundColor(x(fqd.tf));
                } else {
                    view2.setBackground(null);
                }
                w84Var.e.setBackgroundColor(x(fqd.wf));
                w84Var.c.a(z ? t(0.4f) : x(fqd.vf));
                fqd.B1(z ? t(0.06f) : x(fqd.uf), frameLayout.getBackground());
                frameLayout.invalidate();
                u84Var.setHintTextColor(z ? t(0.45f) : x(fqd.vf));
                u84Var.setTextColor(z ? t(0.8f) : x(fqd.A6));
            }
            i2++;
        }
        Paint paint = this.w1;
        if (paint != null) {
            paint.setColor(x(fqd.Mf));
        }
        v74 v74Var = this.T;
        if (v74Var != null) {
            v74Var.setGlowColor(x(fqd.tf));
        }
        s64 s64Var = this.H0;
        if (s64Var != null) {
            s64Var.setGlowColor(x(fqd.tf));
        }
        w64 w64Var = this.F0;
        if (w64Var != null) {
            w64Var.setIndicatorColor(x(fqd.Cf));
            w64Var.setUnderlineColor(x(fqd.wf));
            if (this.y0) {
                w64Var.setBackgroundColor(x(fqd.tf));
            } else {
                w64Var.setBackground(null);
            }
        }
        r74 r74Var = this.t0;
        if (r74Var != null) {
            r74Var.setIndicatorColor(x(fqd.Cf));
            r74Var.setUnderlineColor(x(fqd.wf));
            if (this.y0) {
                r74Var.setBackgroundColor(x(fqd.tf));
            } else {
                r74Var.setBackground(null);
            }
        }
        int t = z ? t(0.6f) : x(fqd.Df);
        boolean z4 = t != this.K2;
        this.K2 = t;
        z64 z64Var = this.y;
        if (z64Var != null) {
            if (z4) {
                z64Var.setColorFilter(new PorterDuffColorFilter(t, PorterDuff.Mode.MULTIPLY));
            }
            if (w84Var == null) {
                Drawable background2 = z64Var.getBackground();
                int i3 = fqd.tf;
                fqd.G1(background2, x(i3), false);
                fqd.G1(z64Var.getBackground(), x(i3), true);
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
                ((ShapeDrawable) acVar.getBackground()).getPaint().setColor(x(fqd.bg));
                acVar.invalidate();
            }
            acVar.setTextColor(x(fqd.ag));
        }
        n84 n84Var = this.n0;
        if (n84Var != null) {
            p84 p84Var = n84Var.e;
            int i4 = fqd.xf;
            int x2 = x(i4);
            if (x2 != this.L2) {
                this.L2 = x2;
                p84Var.a.setColorFilter(new PorterDuffColorFilter(x2, PorterDuff.Mode.MULTIPLY));
            }
            p84Var.b.setTextColor(x(i4));
            p84Var.c.setProgressColor(x(fqd.b6));
        }
        int x3 = x(fqd.xi);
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
            fqd.D1(drawableArr[i5], z ? t(0.4f) : x(fqd.zf), false);
            fqd.D1(drawableArr[i5], z ? t(0.8f) : x(fqd.Af), true);
            i5++;
        }
        if (o74Var != null && (q54Var = o74Var.y) != null) {
            q54Var.d();
        }
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr2 = this.c1;
            if (i6 >= drawableArr2.length) {
                break;
            }
            fqd.D1(drawableArr2[i6], z ? t(0.4f) : x(fqd.yf), false);
            fqd.D1(drawableArr2[i6], z ? t(0.8f) : x(fqd.Af), true);
            i6++;
        }
        int i7 = 0;
        while (true) {
            Drawable[] drawableArr3 = this.d1;
            if (i7 >= drawableArr3.length) {
                break;
            }
            fqd.D1(drawableArr3[i7], z ? t(0.4f) : x(fqd.yf), false);
            fqd.D1(drawableArr3[i7], z ? t(0.8f) : x(fqd.Af), true);
            i7++;
        }
        upd updVar = this.e2;
        if (updVar != null) {
            fqd.D1(updVar, z ? t(0.4f) : x(fqd.zf), false);
            fqd.D1(updVar, z ? t(0.8f) : x(fqd.Af), true);
        }
        upd updVar2 = this.f2;
        if (updVar2 != null) {
            fqd.D1(updVar2, z ? t(0.4f) : x(fqd.Cf), false);
            fqd.D1(updVar2, z ? t(0.8f) : x(fqd.Cf), true);
        }
    }

    public final void T() {
        v74 v74Var = this.T;
        if (v74Var != null) {
            for (int i = 0; i < v74Var.getChildCount(); i++) {
                View childAt = v74Var.getChildAt(i);
                if (childAt instanceof a84) {
                    ((a84) childAt).a(true);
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
            t74 t74Var = this.V;
            int i3 = t74Var.c;
            ArrayList arrayList = t74Var.y;
            int i4 = 0;
            int i5 = size + (i3 >= 0 ? 3 : 0);
            if (i >= i5) {
                int i6 = 0;
                while (true) {
                    String[][] strArr = h44.e;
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
                    ArrayList<w74> emojipacks = getEmojipacks();
                    int size2 = arrayList.size() - 1;
                    while (true) {
                        if (size2 < 0) {
                            break;
                        }
                        if (((Integer) arrayList.get(size2)).intValue() <= i) {
                            w74 w74Var = (w74) this.u1.get(size2);
                            while (i4 < emojipacks.size()) {
                                long j = emojipacks.get(i4).b.id;
                                long j2 = w74Var.b.id;
                                if (j == j2 && (!w74Var.g || (!w74Var.f && !this.t1.contains(Long.valueOf(j2))))) {
                                    char[] cArr = h44.a;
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
        v84 v84Var;
        int i2;
        boolean z;
        r74 r74Var = this.t0;
        int currentPosition = r74Var.getCurrentPosition();
        int i3 = this.v0;
        boolean z2 = currentPosition == i3;
        boolean z3 = i3 >= 0;
        boolean isEmpty = this.m1.isEmpty();
        r74Var.d(false);
        this.v0 = -2;
        this.w0 = -2;
        this.x0 = -2;
        Drawable[] drawableArr = this.d1;
        if (isEmpty) {
            i = 0;
        } else {
            this.v0 = 0;
            r74Var.b(0, drawableArr[0]).setContentDescription(oo6.M0(2131745928, null));
            i = 1;
        }
        this.w0 = i;
        r74Var.b(1, drawableArr[1]).setContentDescription(oo6.M0(2131750757, null));
        this.x0 = i + 1;
        Typeface typeface = an.a;
        int i4 = this.g1;
        ArrayList arrayList = wp7.w1(i4).D3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            k24 g = o24.g(str);
            if (g != null) {
                TLRPC.Document W = c57.e0(i4).W(str);
                String i6 = uwb.i(i5 + 3, "tab");
                int i7 = r74Var.y;
                r74Var.y = i7 + 1;
                fmb fmbVar = (fmb) r74Var.n.get(i6);
                if (fmbVar != null) {
                    r74Var.g(i6, fmbVar, i7);
                    i2 = currentPosition;
                    z = z3;
                } else {
                    i2 = currentPosition;
                    z = z3;
                    fmbVar = new fmb(r74Var.getContext(), 2);
                    fmbVar.setFocusable(true);
                    fmbVar.setOnClickListener(new py8(r74Var, (byte) 19));
                    fmbVar.setExpanded(r74Var.j0);
                    fmbVar.a(r74Var.m0);
                    r74Var.e.addView(fmbVar, i7);
                }
                fmbVar.d = false;
                fmbVar.setTag(R.id.index_tag, Integer.valueOf(i7));
                fmbVar.setTag(R.id.parent_tag, g);
                fmbVar.setTag(R.id.object_tag, W);
                fmbVar.setSelected(i7 == r74Var.H);
                r74Var.h.put(i6, fmbVar);
                fmbVar.setContentDescription(str);
            } else {
                i2 = currentPosition;
                z = z3;
            }
            i5++;
            currentPosition = i2;
            z3 = z;
        }
        int i8 = currentPosition;
        boolean z4 = z3;
        r74Var.h();
        r74Var.q();
        if (z2 && isEmpty) {
            r74Var.m(this.w0);
            p64 p64Var = this.s0;
            if (p64Var == null || (v84Var = p64Var.r) == null) {
                return;
            }
            v84Var.R1(null);
            return;
        }
        WeakHashMap weakHashMap = dme.a;
        if (r74Var.isLaidOut()) {
            if (isEmpty) {
                if (z4) {
                    r74Var.k(i8 - 1, 0);
                }
            } else {
                if (z4) {
                    return;
                }
                r74Var.k(i8 + 1, 0);
            }
        }
    }

    public final void W() {
        n84 n84Var;
        int size = this.m1.size();
        long q = c57.q(ConnectionsManager.DEFAULT_DATACENTER_ID, this.m1);
        ArrayList arrayList = new ArrayList(c57.e0(this.g1).m0);
        this.m1 = arrayList;
        long q2 = c57.q(ConnectionsManager.DEFAULT_DATACENTER_ID, arrayList);
        if ((this.t0 != null && size == 0 && !this.m1.isEmpty()) || (size != 0 && this.m1.isEmpty())) {
            V();
        }
        if ((size == this.m1.size() && q == q2) || (n84Var = this.r0) == null) {
            return;
        }
        n84Var.f();
    }

    public final void X(boolean z) {
        TLRPC.Document document;
        boolean z2;
        byte b;
        bqd bqdVar;
        ArrayList<TLRPC.Document> arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        final w64 w64Var = this.F0;
        if (w64Var != null) {
            tqd tqdVar = w64Var.e;
            if (w64Var.s != null) {
                return;
            }
            this.J1 = -2;
            this.K1 = -2;
            this.L1 = -2;
            this.M1 = -2;
            final byte b2 = 0;
            this.i0 = false;
            this.I1 = 0;
            int currentPosition = w64Var.getCurrentPosition();
            final byte b3 = 1;
            w64Var.d((getParent() == null || getVisibility() != 0 || (this.C1.size() == 0 && this.D1.size() == 0)) ? false : true);
            int i = this.g1;
            c57 e0 = c57.e0(i);
            SharedPreferences sharedPreferences = wp7.w1(i).e4;
            ArrayList arrayList3 = this.q1;
            arrayList3.clear();
            ArrayList arrayList4 = e0.w0[0];
            int size = arrayList4.size();
            for (int i2 = 0; i2 < size; i2++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList4.get(i2);
                if (!e0.E0(stickerSetCovered.set.id, true)) {
                    arrayList3.add(stickerSetCovered);
                }
            }
            g94 g94Var = this.J0;
            if (g94Var != null) {
                g94Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.c1;
            bqd bqdVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList4.get(0)).set.id)) {
                int i3 = e0.y0[0].isEmpty() ? 2 : 3;
                fmb c = w64Var.c(i3, drawableArr[i3]);
                c.h.setText(oo6.M0(2131750754, null));
                c.setContentDescription(oo6.M0(2131750756, null));
                int i4 = this.I1;
                this.L1 = i4;
                this.I1 = i4 + 1;
            }
            if (!this.o1.isEmpty()) {
                int i5 = this.I1;
                this.K1 = i5;
                this.I1 = i5 + 1;
                fmb c2 = w64Var.c(1, drawableArr[1]);
                c2.h.setText(oo6.M0(2131750761, null));
                c2.setContentDescription(oo6.M0(2131750764, null));
            }
            if (!this.n1.isEmpty()) {
                int i6 = this.I1;
                this.J1 = i6;
                this.I1 = i6 + 1;
                fmb c3 = w64Var.c(0, drawableArr[0]);
                c3.h.setText(oo6.M0(2131745927, null));
                c3.setContentDescription(oo6.M0(2131745928, null));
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
                TLRPC.StickerSetCovered[] stickerSetCoveredArr = this.B1;
                if (i7 >= stickerSetCoveredArr.length) {
                    break;
                }
                TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCoveredArr[i7];
                long j2 = j;
                if (stickerSetCovered2 != null) {
                    TLRPC.TL_messages_stickerSet q0 = e0.q0(stickerSetCovered2.set.id);
                    if (q0 == null || (stickerSet = q0.set) == null || stickerSet.archived) {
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
            ArrayList x0 = wp7.w1(i).x0(arrayList6);
            for (int i8 = 0; i8 < x0.size(); i8++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) x0.get(i8);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.N1 != null) {
                long j4 = wp7.w1(i).e4.getLong("group_hide_stickers_" + this.N1.id, -1L);
                TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(this.N1.id));
                if (O0 == null || this.N1.stickerset == null || !xg2.N(O0)) {
                    this.k1 = j4 != -1;
                } else {
                    TLRPC.StickerSet stickerSet3 = this.N1.stickerset;
                    if (stickerSet3 != null) {
                        this.k1 = j4 == stickerSet3.id;
                    }
                }
                TLRPC.ChatFull chatFull = this.N1;
                TLRPC.StickerSet stickerSet4 = chatFull.stickerset;
                if (stickerSet4 != null) {
                    TLRPC.TL_messages_stickerSet b0 = e0.b0(stickerSet4);
                    if (b0 != null && (arrayList = b0.documents) != null && !arrayList.isEmpty() && b0.set != null) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = new TLRPC.TL_messages_stickerSet();
                        tL_messages_stickerSet3.documents = b0.documents;
                        tL_messages_stickerSet3.packs = b0.packs;
                        tL_messages_stickerSet3.set = b0.set;
                        if (this.k1) {
                            this.i1 = arrayList5.size();
                            arrayList5.add(tL_messages_stickerSet3);
                        } else {
                            this.i1 = 0;
                            arrayList5.add(0, tL_messages_stickerSet3);
                        }
                        if (!this.N1.can_set_stickers) {
                            tL_messages_stickerSet3 = null;
                        }
                        this.l1 = tL_messages_stickerSet3;
                    }
                } else if (chatFull.can_set_stickers) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = new TLRPC.TL_messages_stickerSet();
                    if (this.k1) {
                        this.i1 = arrayList5.size();
                        arrayList5.add(tL_messages_stickerSet4);
                    } else {
                        this.i1 = 0;
                        arrayList5.add(0, tL_messages_stickerSet4);
                    }
                }
            }
            int i9 = 0;
            while (i9 < arrayList5.size()) {
                if (i9 == this.i1) {
                    TLRPC.Chat O02 = wp7.w1(i).O0(Long.valueOf(this.N1.id));
                    if (O02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.i0 = true;
                        String str = "chat" + O02.id;
                        int i10 = w64Var.y;
                        w64Var.y = i10 + 1;
                        fmb fmbVar = (fmb) w64Var.n.get(str);
                        if (fmbVar != null) {
                            w64Var.g(str, fmbVar, i10);
                        } else {
                            fmbVar = new fmb(w64Var.getContext(), b2);
                            fmbVar.setFocusable(true);
                            fmbVar.setOnClickListener(new View.OnClickListener() { // from class: oba
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b4 = b2;
                                    w64 w64Var2 = w64Var;
                                    switch (b4) {
                                        case 0:
                                            w64Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                            break;
                                        default:
                                            w64Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                            break;
                                    }
                                }
                            });
                            tqdVar.addView(fmbVar, i10);
                            fmbVar.x = true;
                            je0 je0Var = new je0(bqdVar2);
                            je0Var.s(an.M(14.0f));
                            je0Var.p(O02);
                            int i11 = w64Var.a;
                            vg0 vg0Var = fmbVar.e;
                            vg0Var.setLayerNum(i11);
                            vg0Var.g(O02, je0Var);
                            vg0Var.setAspectFit(true);
                            fmbVar.setExpanded(w64Var.j0);
                            fmbVar.a(w64Var.m0);
                            fmbVar.h.setText(O02.title);
                        }
                        fmbVar.d = true;
                        fmbVar.setTag(R.id.index_tag, Integer.valueOf(i10));
                        fmbVar.setSelected(i10 == w64Var.H);
                        w64Var.h.put(str, fmbVar);
                    }
                    b = 0;
                    bqdVar = null;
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
                    Object y = gk4.y(tL_messages_stickerSet5.set.thumbs, 90, z2, null, z2);
                    if (y == null || tL_messages_stickerSet5.set.gifs) {
                        y = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i13 = w64Var.y;
                    w64Var.y = i13 + 1;
                    fmb fmbVar2 = (fmb) w64Var.n.get(str2);
                    if (fmbVar2 != null) {
                        w64Var.g(str2, fmbVar2, i13);
                    } else {
                        fmbVar2 = new fmb(w64Var.getContext(), 0);
                        fmbVar2.setFocusable(true);
                        fmbVar2.setOnClickListener(new View.OnClickListener() { // from class: oba
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b4 = b3;
                                w64 w64Var2 = w64Var;
                                switch (b4) {
                                    case 0:
                                        w64Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                        break;
                                    default:
                                        w64Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                        break;
                                }
                            }
                        });
                        fmbVar2.setExpanded(w64Var.j0);
                        fmbVar2.a(w64Var.m0);
                        tqdVar.addView(fmbVar2, i13);
                    }
                    fmbVar2.e.setLayerNum(w64Var.a);
                    b = 0;
                    fmbVar2.d = false;
                    fmbVar2.setTag(y);
                    fmbVar2.setTag(R.id.index_tag, Integer.valueOf(i13));
                    fmbVar2.setTag(R.id.parent_tag, tL_messages_stickerSet5);
                    fmbVar2.setTag(R.id.object_tag, document);
                    fmbVar2.setSelected(i13 == w64Var.H);
                    w64Var.h.put(str2, fmbVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    bqdVar = null;
                    sb.append(oo6.M0(2131754752, null));
                    fmbVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                bqdVar2 = bqdVar;
            }
            w64Var.h();
            w64Var.q();
            if (currentPosition != 0) {
                w64Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Y() {
        x64 x64Var = this.G0;
        w64 w64Var = this.F0;
        if (w64Var != null && x64Var == null && this.x1 != null) {
            w64Var.setTranslationY(this.x1.o() * (-an.M(50.0f)));
        }
        if (x64Var == null) {
            return;
        }
        boolean z = getVisibility() == 0 && this.O0 && this.x1.o() != 1.0f;
        x64Var.setVisibility(z ? 0 : 8);
        if (z) {
            Rect rect = this.A2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.B0, rect, null);
            float o = this.x1.o() * an.M(50.0f);
            int i = rect.left;
            if (i != 0 || o != 0.0f) {
                this.b2 = false;
            }
            x64Var.setTranslationX(i);
            float translationY = (((getTranslationY() + getTop()) - x64Var.getTop()) - w64Var.getExpandedOffset()) - o;
            if (x64Var.getTranslationY() != translationY) {
                x64Var.setTranslationY(translationY);
                x64Var.invalidate();
            }
        }
        if (this.b2 && z && this.T0) {
            w64Var.i(true, this.a2);
        } else {
            this.b2 = false;
            w64Var.i(false, this.a2);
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
        s64 s64Var = this.H0;
        if (s64Var != null) {
            try {
                int childCount = s64Var.getChildCount();
                ?? r7 = 0;
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = s64Var.getChildAt(i3);
                    if (!(childAt instanceof og4) || ((zm9) s64Var.W(childAt)) == null) {
                        i = i3;
                    } else {
                        og4 og4Var = (og4) childAt;
                        ArrayList arrayList = c57.e0(i2).y0[r7];
                        TLRPC.StickerSetCovered stickerSet = og4Var.getStickerSet();
                        boolean z2 = (arrayList == null || !arrayList.contains(Long.valueOf(stickerSet.set.id))) ? r7 : true;
                        int i4 = r7;
                        while (true) {
                            TLRPC.StickerSetCovered[] stickerSetCoveredArr = this.B1;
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
                        og4Var.c(stickerSet, z2, true, 0, 0, z);
                        if (z2) {
                            c57.e0(i2).h1(stickerSet.set.id);
                        }
                        boolean z3 = longSparseArray2.indexOfKey(stickerSet.set.id) >= 0;
                        boolean z4 = longSparseArray.indexOfKey(stickerSet.set.id) >= 0;
                        if (z3) {
                            if (og4Var.r) {
                                longSparseArray2.remove(stickerSet.set.id);
                                z3 = false;
                                og4Var.b(z && z3, true);
                            }
                            if (z4) {
                                longSparseArray.remove(stickerSet.set.id);
                            }
                            og4Var.b(z && z3, true);
                        } else {
                            if (z4) {
                                if (z4 && !og4Var.r) {
                                    longSparseArray.remove(stickerSet.set.id);
                                }
                            }
                            og4Var.b(z && z3, true);
                        }
                    }
                    i3 = i + 1;
                    r7 = 0;
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }

    @Override // h16
    public final void b(int i) {
        setBottomInset(i);
    }

    @Override // h16
    public final void c(float f) {
        this.t2 = f;
        R();
    }

    public final void d(String str) {
        if (str == null) {
            return;
        }
        if (!str.startsWith("animated_") && !o24.h(str)) {
            return;
        }
        o24.a(str);
        int i = 0;
        if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
            o24.t();
            this.V.F(false);
        }
        o24.s();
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
            ArrayList arrayList2 = o24.i;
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

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ege egeVar;
        TLRPC.StickerSet stickerSet;
        int i3 = q28.z0;
        t74 t74Var = this.V;
        c64 c64Var = this.T2;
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
                    t74Var.F(false);
                    return;
                } else {
                    an.r(c64Var);
                    an.i3(c64Var, 100L);
                    return;
                }
            }
            return;
        }
        if (i == q28.w3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            TLRPC.ChatFull chatFull = this.N1;
            if (chatFull != null && chatFull.id == longValue && booleanValue) {
                t74Var.F(true);
                return;
            }
            return;
        }
        if (i == q28.Z0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
                return;
            }
            return;
        }
        if (i == q28.B0) {
            Z();
            la8 la8Var = this.x;
            if (la8Var != null) {
                int childCount = la8Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    la8Var.getChildAt(i4).invalidate();
                }
            }
            X(false);
            return;
        }
        if (i == q28.C0) {
            if (t74Var != null) {
                t74Var.F(false);
                return;
            }
            return;
        }
        int i5 = q28.D0;
        i84 i84Var = this.W;
        if (i == i5) {
            Long l = (Long) objArr[0];
            long longValue2 = l.longValue();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = objArr.length > 1 ? (TLRPC.TL_messages_stickerSet) objArr[1] : null;
            if (tL_messages_stickerSet != null) {
                d94 d94Var = this.D0;
                if (d94Var != null && d94Var.d == longValue2 && d94Var.f.size() < tL_messages_stickerSet.documents.size()) {
                    d94Var.f = tL_messages_stickerSet.documents;
                    d94Var.f();
                }
                if (i84Var != null && i84Var.d == longValue2 && i84Var.f.size() < tL_messages_stickerSet.documents.size()) {
                    i84Var.f = tL_messages_stickerSet.documents;
                    i84Var.f();
                }
            }
            TLRPC.ChatFull chatFull2 = this.N1;
            if (chatFull2 != null && (stickerSet = chatFull2.stickerset) != null && stickerSet.id == longValue2) {
                X(false);
            }
            HashMap hashMap = this.v1;
            if (hashMap.containsKey(l) && objArr.length >= 2 && ((ege) hashMap.get(l)) != null && tL_messages_stickerSet != null && (egeVar = (ege) hashMap.remove(l)) != null) {
                egeVar.a(tL_messages_stickerSet);
            }
            an.r(c64Var);
            an.i3(c64Var, 100L);
            return;
        }
        int i6 = q28.r4;
        v74 v74Var = this.T;
        if (i != i6) {
            if (i != q28.M2) {
                if (i == q28.o5) {
                    if (t74Var != null) {
                        t74Var.F(false);
                    }
                    T();
                    X(false);
                    return;
                }
                return;
            }
            if (v74Var == null || !this.h0) {
                return;
            }
            if ((this.c0.c.k == 2 || v74Var.getAdapter() == i84Var) && !TextUtils.isEmpty(i84Var.w)) {
                i84Var.E(i84Var.w, true);
                return;
            }
            return;
        }
        s64 s64Var = this.H0;
        if (s64Var != null) {
            int childCount2 = s64Var.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt = s64Var.getChildAt(i7);
                if ((childAt instanceof emb) || (childAt instanceof glb)) {
                    childAt.invalidate();
                }
            }
        }
        if (v74Var != null) {
            v74Var.invalidate();
            int childCount3 = v74Var.getChildCount();
            for (int i8 = 0; i8 < childCount3; i8++) {
                View childAt2 = v74Var.getChildAt(i8);
                if (childAt2 instanceof r84) {
                    childAt2.invalidate();
                }
            }
        }
        z34 z34Var = this.F1;
        if (z34Var != null) {
            z34Var.c.invalidate();
        }
        r74 r74Var = this.t0;
        if (r74Var != null) {
            tqd tqdVar = r74Var.e;
            int childCount4 = tqdVar.getChildCount();
            for (int i9 = 0; i9 < childCount4; i9++) {
                tqdVar.getChildAt(i9).invalidate();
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
            canvas.drawColor(fr2.p(-1, 25));
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        float T0 = an.T0(this.s2);
        if (T0 > 0.0f) {
            int q1 = fqd.q1(T0, x(fqd.tf));
            int i = this.C2;
            GradientDrawable gradientDrawable = this.B2;
            if (i != q1) {
                gradientDrawable.setColors(new int[]{q1, fqd.q1(0.66f, q1), fr2.p(q1, 0)});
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
        h74 h74Var = new h74(getContext(), i2);
        h74Var.a = !z ? 1 : 0;
        u(i).v0(h74Var);
    }

    public final void g(boolean z) {
        if (z) {
            W();
            return;
        }
        int size = this.n1.size();
        int size2 = this.o1.size();
        int i = this.g1;
        this.n1 = c57.e0(i).k0(0, true);
        this.o1 = c57.e0(i).k0(2, false);
        if (aee.h(i).p()) {
            this.p1 = c57.e0(i).k0(7, false);
        } else {
            this.p1 = new ArrayList();
        }
        for (int i2 = 0; i2 < this.o1.size(); i2++) {
            TLRPC.Document document = (TLRPC.Document) this.o1.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < this.n1.size()) {
                    TLRPC.Document document2 = (TLRPC.Document) this.n1.get(i3);
                    if (document2.dc_id == document.dc_id && document2.id == document.id) {
                        this.n1.remove(i3);
                        break;
                    }
                    i3++;
                }
            }
        }
        if (wp7.w1(i).T3()) {
            int i4 = 0;
            while (i4 < this.o1.size()) {
                if (hh7.i4((TLRPC.Document) this.o1.get(i4))) {
                    this.o1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.n1.size()) {
                if (hh7.i4((TLRPC.Document) this.n1.get(i5))) {
                    this.n1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.n1.size() || size2 != this.o1.size()) {
            X(false);
        }
        a94 a94Var = this.C0;
        if (a94Var != null) {
            a94Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.E1;
    }

    public ArrayList<w74> getEmojipacks() {
        ArrayList<w74> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.u1;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            w74 w74Var = (w74) arrayList2.get(i);
            boolean z = w74Var.g;
            ArrayList arrayList3 = this.t1;
            if ((!z && (w74Var.f || arrayList3.contains(Long.valueOf(w74Var.b.id)))) || (w74Var.g && !w74Var.f && !arrayList3.contains(Long.valueOf(w74Var.b.id)))) {
                arrayList.add(w74Var);
            }
            i++;
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.g2) {
            return o24.i;
        }
        if (this.D2 == null) {
            this.D2 = new ArrayList();
        }
        if (o24.i.size() != this.E2) {
            this.D2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = o24.i;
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
        w64 w64Var = this.F0;
        if (w64Var == null) {
            return 0.0f;
        }
        return w64Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        j84 j84Var = this.x1;
        bp0 bp0Var = this.b;
        v74 v74Var = this.T;
        k64 k64Var = this.c0;
        if (j84Var != null && j84Var.z()) {
            qo9 N = v74Var.N(0);
            if (N == null) {
                k64Var.e(true, !z);
            } else {
                k64Var.e(N.a.getTop() < v74Var.getPaddingTop(), !z);
            }
            L(false, !z);
            k64Var.setTranslationY(bp0Var.e * an.M(15.0f));
            return;
        }
        if (k64Var == null || v74Var == null) {
            return;
        }
        k64Var.setTranslationY((bp0Var.e * an.M(15.0f)) + (v74Var.N(0) != null ? r0.a.getTop() : -this.f1));
        k64Var.e(false, !z);
        i(Math.round(this.M.getTranslationY()));
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.V0[1];
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            boolean z = false;
            qo9 N = this.T.N(0);
            int M = an.M(38.0f) + i;
            if (M > 0 && (N == null || N.a.getBottom() < M)) {
                z = true;
            }
            L(z, !this.O1);
        }
    }

    public final void j(int i, View view) {
        v74 v74Var;
        qo9 N;
        o74 o74Var = this.M;
        int[] iArr = this.U0;
        if (view == null) {
            iArr[1] = 0;
            o74Var.setTranslationY(0.0f);
            return;
        }
        if (view.getVisibility() != 0 || this.j0) {
            return;
        }
        j84 j84Var = this.x1;
        if (j84Var == null || !j84Var.z()) {
            if (i > 0 && (v74Var = this.T) != null && v74Var.getVisibility() == 0 && (N = v74Var.N(0)) != null) {
                if (N.a.getTop() + (this.h0 ? this.f1 : 0) >= v74Var.getPaddingTop()) {
                    return;
                }
            }
            int i2 = iArr[1] - i;
            iArr[1] = i2;
            if (i2 > 0) {
                iArr[1] = 0;
            } else if (i2 < (-an.M(108.0f))) {
                iArr[1] = -an.M(108.0f);
            }
            o74Var.setTranslationY(Math.max(-an.M(36.0f), iArr[1]));
        }
    }

    public final void k(boolean z) {
        o84 o84Var;
        int M0;
        n64 n64Var = this.l0;
        if (n64Var != null && (n64Var.getAdapter() instanceof n84)) {
            n84 n84Var = (n84) n64Var.getAdapter();
            if (!n84Var.s && n84Var.h == 0 && !n84Var.y.isEmpty() && (M0 = (o84Var = this.m0).M0()) != -1 && M0 > o84Var.A() - 5) {
                String str = n84Var.x;
                String str2 = n84Var.r;
                boolean z2 = n84Var.w;
                n84Var.F(str, str2, true, z2, z2);
            }
        }
        j84 j84Var = this.x1;
        p64 p64Var = this.s0;
        if (j84Var == null || !j84Var.z()) {
            if (p64Var == null || n64Var == null) {
                return;
            }
            p64Var.e(true, !z);
            return;
        }
        qo9 N = n64Var.N(0);
        if (N == null) {
            p64Var.e(true, !z);
        } else {
            p64Var.e(N.a.getTop() < n64Var.getPaddingTop(), !z);
        }
    }

    public final void l() {
        int K0;
        w64 w64Var = this.F0;
        if (w64Var == null || (K0 = this.I0.K0()) == -1) {
            return;
        }
        int i = this.K1;
        if (i <= 0 && (i = this.J1) <= 0) {
            i = this.I1;
        }
        w64Var.k(this.C0.F(K0), i);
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
            un9 adapter = this.l0.getAdapter();
            n84 n84Var = this.r0;
            if (adapter != n84Var || n84Var.M < 0 || this.w0 < 0 || this.v0 < 0 || (K0 = this.m0.K0()) == -1) {
                return;
            }
            this.t0.k(K0 >= n84Var.M ? this.w0 : this.v0, 0);
        }
    }

    public final void n(boolean z) {
        j84 j84Var = this.x1;
        bp0 bp0Var = this.a;
        s64 s64Var = this.H0;
        v64 v64Var = this.K0;
        if (j84Var != null && j84Var.z()) {
            qo9 N = s64Var.N(0);
            if (N == null) {
                v64Var.e(true, !z);
            } else {
                v64Var.e(N.a.getTop() < s64Var.getPaddingTop(), !z);
            }
            v64Var.setTranslationY(bp0Var.e * an.M(15.0f));
            return;
        }
        if (v64Var == null || s64Var == null) {
            return;
        }
        v64Var.setTranslationY((bp0Var.e * an.M(15.0f)) + (s64Var.N(0) != null ? r0.a.getTop() : -this.f1));
        v64Var.e(false, !z);
    }

    public final void o(int i, int i2) {
        qo9 N;
        if (i == 1) {
            j(i2, this.T);
            return;
        }
        j84 j84Var = this.x1;
        if ((j84Var == null || !j84Var.z()) && !this.N0) {
            pn9 v = v(i);
            if (i2 <= 0 || v == null || v.getVisibility() != 0 || (N = v.N(0)) == null || N.a.getTop() + this.f1 < v.getPaddingTop()) {
                int[] iArr = this.U0;
                int i3 = iArr[i] - i2;
                iArr[i] = i3;
                if (i3 > 0) {
                    iArr[i] = 0;
                } else if (i3 < (-an.M(288.0f))) {
                    iArr[i] = -an.M(288.0f);
                }
                if (i == 0) {
                    Y();
                } else {
                    w(i).setTranslationY(Math.max(-an.M(48.0f), iArr[i]));
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e4f e4fVar = this.O2;
        if (e4fVar != null) {
            e4fVar.a();
            this.O2 = null;
        }
        e4f e4fVar2 = (e4f) new fx0(q28.f(this.g1), this).b;
        e4fVar2.c(q28.r4);
        e4fVar2.b(q28.M2);
        e4fVar2.b(q28.w3);
        this.O2 = e4fVar2;
        if (this.C0 != null) {
            e4fVar2.b(q28.z0);
            e4fVar2.b(q28.Z0);
            e4fVar2.b(q28.B0);
            e4fVar2.b(q28.D0);
            e4fVar2.b(q28.o5);
            an.h3(new c64(this, (byte) 0));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z34 z34Var = this.F1;
        if (z34Var != null && z34Var.isShowing()) {
            z34Var.dismiss();
        }
        g13 e = g13.e();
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
        boolean z = an.E;
        View view = this.w;
        boolean z2 = this.h0;
        if (z || this.R1) {
            if (this.P1 != 1) {
                if (!this.N2) {
                    setOutlineProvider(this.Q1);
                    setClipToOutline(true);
                    setElevation(an.M(2.0f));
                }
                setBackgroundResource(R.drawable.smiles_popup);
                Drawable background = getBackground();
                int i3 = fqd.tf;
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
                int i4 = fqd.tf;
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
        HashMap hashMap = o24.a;
        wp7.f1().edit().putBoolean("filled_default", true).commit();
        o24.h.clear();
        o24.i.clear();
        o24.s();
        this.V.F(false);
    }

    public final void q(long j, boolean z) {
        w84 w84Var;
        vh6 vh6Var;
        View view;
        View view2;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet q0;
        a94 a94Var;
        int E;
        AnimatorSet animatorSet = this.Q0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Q0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (q0 = c57.e0(this.g1).q0(j)) != null && (E = (a94Var = this.C0).E(q0)) >= 0 && E < a94Var.b()) {
            E(E, an.M(48.0f));
        }
        int i4 = 0;
        n84 n84Var = this.n0;
        if (n84Var != null) {
            n84Var.O = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            View view3 = this.H0;
            View view4 = this.l0;
            p64 p64Var = this.s0;
            View view5 = this.T;
            if (i5 == 0) {
                w84Var = this.c0;
                vh6Var = this.U;
                view = this.M;
                view2 = view5;
            } else if (i5 == 1) {
                vh6Var = this.m0;
                view = this.t0;
                view2 = view4;
                w84Var = p64Var;
            } else {
                w84Var = this.K0;
                vh6Var = this.I0;
                view = this.F0;
                view2 = view3;
            }
            if (w84Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                v84 v84Var = w84Var.r;
                int i7 = i3;
                w84Var.d.setText("");
                if (v84Var != null) {
                    v84Var.R1(null);
                    v84Var.P1();
                }
                int i8 = this.f1;
                if (i5 == currentItem && z) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.Q0 = animatorSet2;
                    Property property = View.TRANSLATION_Y;
                    if (view == null || i5 == 1) {
                        float[] fArr = new float[1];
                        fArr[i6] = an.M(36.0f) - i8;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr);
                        Animator[] animatorArr = new Animator[1];
                        animatorArr[i6] = ofFloat;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr2 = new float[1];
                        fArr2[i6] = 0.0f;
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = an.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr3);
                        float[] fArr4 = new float[1];
                        fArr4[i6] = an.M(36.0f);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(w84Var, (Property<w84, Float>) property, fArr4);
                        Animator[] animatorArr2 = new Animator[3];
                        animatorArr2[i6] = ofFloat2;
                        animatorArr2[1] = ofFloat3;
                        animatorArr2[i7] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.Q0.setDuration(200L);
                    this.Q0.setInterpolator(c93.h);
                    this.Q0.addListener(new k8(this, vh6Var, view2, (byte) 6));
                    this.Q0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (w84Var != p64Var) {
                        w84Var.setTranslationY(an.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (view2 == view3) {
                        i2 = i6;
                        view2.setPadding(i2, an.M(36.0f), i2, an.M(44.0f) + this.s2);
                    } else {
                        i2 = i6;
                        if (view2 == view4) {
                            view2.setPadding(i2, an.M(40.0f), i2, an.M(44.0f) + this.s2);
                        } else {
                            if (view2 == view5) {
                                view2.setPadding(an.M(5.0f), an.M(36.0f), an.M(5.0f), an.M(44.0f) + this.s2);
                            }
                            i2 = 0;
                        }
                    }
                    vh6Var.g1(i2, i2);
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
        this.x1.j(i9);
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
        a94 a94Var;
        boolean z2 = this.V2;
        this.V2 = z;
        if (!z2 || z) {
            return;
        }
        int i = this.E1;
        if (i == 0) {
            t74 t74Var = this.V;
            if (t74Var != null) {
                t74Var.F(false);
                return;
            }
            return;
        }
        if (i == 1) {
            n84 n84Var = this.r0;
            if (n84Var != null) {
                n84Var.f();
                return;
            }
            return;
        }
        if (i != 2 || (a94Var = this.C0) == null) {
            return;
        }
        a94Var.f();
    }

    public void setBlurredBackgroundDrawableFactory(go0 go0Var) {
        bqd bqdVar = this.d2;
        z64 z64Var = this.y;
        if (z64Var != null) {
            eo0 c = go0Var.c(z64Var, null, false);
            c.q(d0g.e(bqdVar));
            c.s(an.M(18.0f));
            c.r(an.M(6.0f));
            z64Var.setBackground(c);
        }
        ImageView imageView = this.I;
        if (imageView != null) {
            eo0 c2 = go0Var.c(imageView, null, false);
            c2.q(d0g.e(bqdVar));
            c2.s(an.M(18.0f));
            c2.r(an.M(6.0f));
            imageView.setBackground(c2);
        }
        la8 la8Var = this.x;
        if (la8Var != null) {
            eo0 c3 = go0Var.c(la8Var, null, false);
            c3.q(d0g.e(bqdVar));
            c3.s(an.M(18.0f));
            c3.r(an.M(6.0f));
            la8Var.setBackground(c3);
        }
        ImageView imageView2 = this.H;
        if (imageView2 != null) {
            eo0 c4 = go0Var.c(imageView2, null, false);
            c4.q(d0g.e(bqdVar));
            c4.s(an.M(18.0f));
            c4.r(an.M(6.0f));
            imageView2.setBackground(c4);
        }
    }

    public void setBottomInset(int i) {
        if (this.s2 != i) {
            this.s2 = i;
            f(i, this.O);
            f(i, this.Q);
            f(an.M(44.0f) + i, this.T);
            f(an.M(44.0f) + i, this.H0);
            f(an.M(44.0f) + i, this.l0);
            FrameLayout frameLayout = this.s;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-i);
            }
            R();
            invalidate();
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.N1 = chatFull;
        X(false);
    }

    public void setDelegate(j84 j84Var) {
        this.x1 = j84Var;
    }

    public void setDragListener(q74 q74Var) {
        this.S0 = q74Var;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        v64 v64Var = this.K0;
        if (v64Var != null) {
            v64Var.d.setEnabled(z);
        }
        p64 p64Var = this.s0;
        if (p64Var != null) {
            p64Var.d.setEnabled(z);
        }
        k64 k64Var = this.c0;
        if (k64Var != null) {
            k64Var.d.setEnabled(z);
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
                o24.t();
                this.V.F(false);
                e4f e4fVar = this.P2;
                int i2 = this.g1;
                if (e4fVar == null) {
                    e4fVar = (e4f) new fx0(q28.f(i2), this).b;
                    e4fVar.b(q28.z0);
                    this.P2 = e4fVar;
                }
                if (this.C0 != null) {
                    if (!this.Q2) {
                        this.Q2 = true;
                        e4fVar.b(q28.Z0);
                    }
                    X(false);
                    B();
                }
                g(true);
                g(false);
                c57.e0(i2).Z0(true, true, false, 0);
                c57.e0(i2).Z0(false, true, false, 0);
                c57.e0(i2).Z0(false, true, false, 2);
            }
            c74 c74Var = this.X0;
            if (c74Var != null) {
                c74Var.a();
            }
        }
    }

    public final int t(float f) {
        return fr2.p(fqd.u0(fqd.Fl, this.d2), (int) (f * 255.0f));
    }

    public final ph5 u(int i) {
        if (i == 0) {
            return this.I0;
        }
        if (i == 1) {
            return this.U;
        }
        if (i == 2) {
            return this.m0;
        }
        no6.j(uwb.i(i, "Unexpected argument: "));
        return null;
    }

    @Override // ypd
    public final void updateColors() {
        try {
            S();
            ab5 ab5Var = this.o2;
            if (ab5Var != null) {
                ab5Var.a(x(fqd.X5));
            }
            la8 la8Var = this.x;
            if (la8Var != null) {
                la8Var.setIndicatorColor(fr2.p(x(fqd.Af), 20));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final pn9 v(int i) {
        if (i == 0) {
            return this.H0;
        }
        if (i == 1) {
            return this.T;
        }
        if (i == 2) {
            return this.l0;
        }
        no6.j(uwb.i(i, "Unexpected argument: "));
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
        no6.j(uwb.i(i, "Unexpected argument: "));
        return null;
    }

    public final int x(int i) {
        bqd bqdVar = this.d2;
        return bqdVar != null ? bqdVar.h(i) : fqd.v0(null, i, false);
    }

    public final void y() {
        v64 v64Var = this.K0;
        if (v64Var != null) {
            v64Var.a();
        }
        p64 p64Var = this.s0;
        if (p64Var != null) {
            p64Var.a();
        }
        k64 k64Var = this.c0;
        if (k64Var != null) {
            k64Var.a();
        }
    }

    public final void z() {
        e4f e4fVar = this.O2;
        if (e4fVar != null) {
            e4fVar.a();
            this.O2 = null;
        }
        e4f e4fVar2 = this.P2;
        if (e4fVar2 != null) {
            e4fVar2.a();
            this.P2 = null;
            this.Q2 = false;
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
