// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t4b extends e implements ss7 {
    public final ArrayList A0;
    public final ArrayList B0;
    public final ArrayList C0;
    public boolean D0;
    public boolean E0;
    public h4b F0;
    public l8b G0;
    public g4b H;
    public int H0;
    public g4b I;
    public final o6a I0;
    public g4b J;
    public r7g J0;
    public q4b K;
    public PorterDuffColorFilter K0;
    public g4b L;
    public int L0;
    public g4b M;
    public g4b N;
    public g4b O;
    public g4b P;
    public g4b Q;
    public final ArrayList R;
    public final ArrayList S;
    public final ArrayList T;
    public final ArrayList U;
    public o82 V;
    public gw5 W;
    public l86 X;
    public final wr Y;
    public d79 Z;
    public lqb a;
    public a4b a0;
    public final long b;
    public w3b b0;
    public boolean c;
    public qy c0;
    public g4b d;
    public gh0 d0;
    public g4b e;
    public LinearLayout e0;
    public p4b f;
    public final boolean f0;
    public final boolean g0;
    public g4b h;
    public final boolean h0;
    public long i0;
    public long j0;
    public final bf[] k0;
    public u3b l0;
    public sh1 m0;
    public g4b n;
    public gk1 n0;
    public View o0;
    public FrameLayout p0;
    public zn0 q0;
    public g4b r;
    public final boolean r0;
    public g4b s;
    public jn6 s0;
    public FrameLayout t0;
    public n45[] u0;
    public int v0;
    public g4b w;
    public final SparseIntArray w0;
    public g4b x;
    public final SparseIntArray x0;
    public g4b y;
    public final ArrayList y0;
    public final ArrayList z0;

    public t4b(Bundle bundle) {
        super(bundle);
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.Y = new wr(50);
        this.k0 = new bf[1];
        this.v0 = -1;
        this.w0 = new SparseIntArray();
        this.x0 = new SparseIntArray();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.A0 = new ArrayList();
        this.B0 = new ArrayList();
        this.C0 = new ArrayList();
        this.E0 = true;
        this.I0 = new o6a(this, (byte) 6);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.f0 = bundle.getBoolean("is_megagroup", false);
        this.g0 = bundle.getBoolean("start_from_boosts", false);
        this.h0 = bundle.getBoolean("start_from_monetization", false);
        this.r0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().P0(j);
    }

    public static e l0(boolean z, iqb iqbVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", iqbVar.id);
        bundle.putBoolean("is_megagroup", iqbVar.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        lqb P0 = gg7.w1(zhf.w0).P0(iqbVar.id);
        return (P0 == null || !(P0.can_view_stats || P0.can_view_stars_revenue)) ? new zp0(-iqbVar.id) : new t4b(bundle);
    }

    public static ll1 m0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new ll1(jSONObject);
        }
        if (i == 1) {
            return new sr3(jSONObject);
        }
        if (i == 2) {
            jta jtaVar = new jta(jSONObject);
            int length = ((kl1) jtaVar.d.get(0)).a.length;
            int size = jtaVar.d.size();
            jtaVar.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = jtaVar.l;
                if (i2 >= length) {
                    jtaVar.m = new k49(jArr);
                    return jtaVar;
                }
                jArr[i2] = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    long[] jArr2 = jtaVar.l;
                    jArr2[i2] = jArr2[i2] + ((kl1) jtaVar.d.get(i3)).a[i2];
                }
                i2++;
            }
        } else {
            if (i != 4) {
                return null;
            }
            nta ntaVar = new nta(jSONObject);
            if (z) {
                long[] jArr3 = new long[ntaVar.d.size()];
                int[] iArr = new int[ntaVar.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < ntaVar.d.size(); i4++) {
                    int length2 = ntaVar.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((kl1) ntaVar.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < ntaVar.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > ntaVar.a.length / 2.0f) {
                        arrayList.add((kl1) ntaVar.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    ntaVar.d.remove((kl1) obj);
                }
            }
            int length3 = ((kl1) ntaVar.d.get(0)).a.length;
            int size3 = ntaVar.d.size();
            ntaVar.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = ntaVar.l;
                if (i8 >= length3) {
                    new k49(jArr4);
                    return ntaVar;
                }
                jArr4[i8] = 0;
                for (int i9 = 0; i9 < size3; i9++) {
                    long[] jArr5 = ntaVar.l;
                    jArr5[i8] = jArr5[i8] + ((kl1) ntaVar.d.get(i9)).a[i8];
                }
                i8++;
            }
        }
    }

    public static g4b n0(gzc gzcVar, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (gzcVar == null || (gzcVar instanceof jzc)) {
            return null;
        }
        g4b g4bVar = new g4b(str, i);
        g4bVar.m = z;
        if (gzcVar instanceof hzc) {
            try {
                ll1 m0 = m0(new JSONObject(((hzc) gzcVar).json.data), i, z);
                g4bVar.d = m0;
                if (m0 != null) {
                    m0.h = gzcVar.rate;
                }
                g4bVar.g = ((hzc) gzcVar).zoom_token;
                if (m0 == null || (jArr2 = m0.a) == null || jArr2.length < 2) {
                    g4bVar.l = true;
                }
                if (i == 4 && m0 != null && (jArr = m0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    g4bVar.e = new nta(m0, j);
                    g4bVar.c = j;
                    return g4bVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (gzcVar instanceof izc) {
            g4bVar.f = ((izc) gzcVar).token;
        }
        return g4bVar;
    }

    public static void u0(g4b g4bVar, ArrayList arrayList, cwe cweVar) {
        ll1 ll1Var;
        if (g4bVar == null || (ll1Var = g4bVar.d) == null) {
            return;
        }
        ArrayList arrayList2 = ll1Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            kl1 kl1Var = (kl1) obj;
            int i2 = kl1Var.g;
            if (i2 >= 0) {
                if (!ave.e1(i2)) {
                    ave.z1(kl1Var.g, ave.I == ave.J ? kl1Var.i : kl1Var.h, false);
                    ave.Zl[kl1Var.g] = kl1Var.h;
                }
                arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, cweVar, kl1Var.g));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0() {
        boolean z;
        float f;
        if (this.o0 == null || this.p0 == null) {
            return;
        }
        gk1 gk1Var = this.n0;
        if (gk1Var != null && gk1Var.getParent() == this.l0) {
            gk1 gk1Var2 = this.n0;
            if (gk1Var2.getVisibility() == 0 && gk1Var2.b1.getVisibility() != 0) {
                z = true;
                if (z) {
                    f = 0.0f;
                } else {
                    float x = this.n0.getX();
                    float width = this.n0.getWidth();
                    f = width > 0.0f ? Math.max(0.0f, Math.min(this.l0.getWidth(), x + width) - Math.max(0.0f, x)) / width : 0.0f;
                    this.p0.setTranslationX(this.l0.getX() + x);
                    this.p0.setTranslationY(this.n0.getY() + this.l0.getY());
                }
                this.p0.setVisibility((z || f <= 0.0f) ? 4 : 0);
                zn0 zn0Var = this.q0;
                this.o0.setTranslationY((-(1.0f - ((zn0Var != null ? zn0Var.e : 0.0f) * f))) * pm.M(44.0f));
            }
        }
        z = false;
        if (z) {
        }
        this.p0.setVisibility((z || f <= 0.0f) ? 4 : 0);
        zn0 zn0Var2 = this.q0;
        this.o0.setTranslationY((-(1.0f - ((zn0Var2 != null ? zn0Var2.e : 0.0f) * f))) * pm.M(44.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.j7));
        hashSet.add(Integer.valueOf(ave.p6));
        hashSet.add(Integer.valueOf(ave.o6));
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.ak));
        hashSet.add(Integer.valueOf(ave.r6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.b5));
        hashSet.add(Integer.valueOf(ave.Mj));
        hashSet.add(Integer.valueOf(ave.Lj));
        hashSet.add(Integer.valueOf(ave.Kj));
        hashSet.add(Integer.valueOf(ave.Jj));
        hashSet.add(Integer.valueOf(ave.Ij));
        hashSet.add(Integer.valueOf(ave.Hj));
        hashSet.add(Integer.valueOf(ave.d5));
        hashSet.add(Integer.valueOf(ave.u6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        t4b t4bVar = this;
        byte b = 1;
        t4bVar.setHasOwnBackground(true);
        t4bVar.d0 = new gh0((wue) null);
        gg7 w1 = gg7.w1(t4bVar.currentAccount);
        long j = t4bVar.b;
        iqb O0 = w1.O0(Long.valueOf(j));
        lqb P0 = gg7.w1(t4bVar.currentAccount).P0(j);
        boolean z = P0 != null && P0.can_view_stats;
        boolean R = gd2.R(O0);
        boolean z2 = P0 != null && (P0.can_view_revenue || P0.can_view_stars_revenue);
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(n45.c(context, t4bVar.resourceProvider, m45.N, 2131744310));
        }
        arrayList.add(n45.c(context, t4bVar.resourceProvider, m45.T, 2131753118));
        if (z2) {
            arrayList.add(n45.c(context, t4bVar.resourceProvider, m45.U, 2131748008));
        }
        t4bVar.u0 = (n45[]) arrayList.toArray(new n45[0]);
        jn6 jn6Var = new jn6(context, t4bVar.resourceProvider);
        t4bVar.s0 = jn6Var;
        jn6Var.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
        t4bVar.s0.setMaxWidth(pm.M(344.0f));
        t4bVar.s0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        t4bVar.t0 = frameLayout2;
        frameLayout2.setOnClickListener(new u20(b));
        t4bVar.t0.addView(t4bVar.s0, g2i.e(-1, 72, 81));
        t4bVar.t0.setClipToPadding(false);
        int i2 = 0;
        while (true) {
            n45[] n45VarArr = t4bVar.u0;
            if (i2 >= n45VarArr.length) {
                break;
            }
            n45 n45Var = n45VarArr[i2];
            n45Var.setOnClickListener(new v0(t4bVar, i2, (byte) 28));
            t4bVar.s0.addView(t4bVar.u0[i2]);
            t4bVar.s0.j(n45Var, true, false);
            i2++;
        }
        t4bVar.l0 = new u3b(t4bVar, t4bVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            sh1 sh1Var = new sh1(t4bVar, -j, t4bVar.getResourceProvider());
            t4bVar.m0 = sh1Var;
            sh1Var.J.setCaptureSectionsDecoratorAllowed(true);
            t4bVar.glassEngine.b(t4bVar.m0.J);
        }
        if (z2) {
            frameLayout = frameLayout3;
            i = -1;
            gk1 gk1Var = new gk1(t4bVar.getParentActivity(), t4bVar, t4bVar.currentAccount, -j, t4bVar.getResourceProvider(), t4bVar.glassEngine, gd2.V(O0) && P0.can_view_revenue, P0.can_view_stars_revenue);
            t4bVar = t4bVar;
            t4bVar.n0 = gk1Var;
            gk1Var.a1.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z3 = z;
        FrameLayout frameLayout4 = frameLayout;
        t4bVar.l0.setAdapter(new v3b(t4bVar, z3, R, z2, frameLayout4));
        boolean z4 = t4bVar.r0;
        boolean z5 = R && !z4;
        t4bVar.c = z5;
        if (z5) {
            if (t4bVar.g0) {
                t4bVar.l0.setPosition(z3 ? 1 : 0);
            } else if (t4bVar.h0) {
                t4bVar.l0.setPosition(((z4 || !R) ? 0 : 1) + (z3 ? 1 : 0));
            }
        }
        t4bVar.w0(t4bVar.l0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(t4bVar.getParentActivity());
        frameLayout5.addView(t4bVar.l0, g2i.g());
        View view = new View(context);
        t4bVar.o0 = view;
        frameLayout5.addView(view, g2i.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        t4bVar.p0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(t4bVar.p0, g2i.g());
        frameLayout5.addView(t4bVar.simpleActionBar);
        byte b2 = 13;
        if (t4bVar.c) {
            t4bVar.setBulletinDelegate(new k00(b2));
            t4bVar.t0.setBackground(t4bVar.getBaseSimpleGlass().d(t4bVar.t0));
            frameLayout5.addView(t4bVar.t0, g2i.e(i, -2, 80));
        }
        t4bVar.fragmentView = frameLayout5;
        gw5 gw5Var = new gw5(b, context, t4bVar);
        t4bVar.W = gw5Var;
        gw5Var.setCaptureSectionsDecoratorAllowed(true);
        t4bVar.W.setSections(true);
        t4bVar.W.setClipToPadding(false);
        t4bVar.glassEngine.b(t4bVar.W);
        t4bVar.W.z1();
        LinearLayout linearLayout = new LinearLayout(context);
        t4bVar.e0 = linearLayout;
        linearLayout.setOrientation(1);
        d79 d79Var = new d79(context);
        t4bVar.Z = d79Var;
        d79Var.setAutoRepeat(true);
        t4bVar.Z.f(R.raw.statistic_preload, ws7.E1, ws7.E1, null);
        t4bVar.Z.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        int i3 = ave.xj;
        bwe.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        textView.setText(rf6.M0(2131748413, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i4 = ave.yj;
        bwe.X(textView2, i4, null);
        textView2.setTag(Integer.valueOf(i4));
        textView2.setText(rf6.M0(2131748412, null));
        textView2.setGravity(1);
        t4bVar.e0.addView(t4bVar.Z, g2i.t(ws7.E1, ws7.E1, 1, 0, 0, 0, 20));
        t4bVar.e0.addView(textView, g2i.t(-2, -2, 1, 0, 0, 0, 10));
        t4bVar.e0.addView(textView2, g2i.r(-2, -2, 1));
        frameLayout4.addView(t4bVar.e0, g2i.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        a4b a4bVar = t4bVar.a0;
        if (a4bVar == null) {
            a4bVar = new a4b(t4bVar);
            t4bVar.a0 = a4bVar;
        }
        t4bVar.W.setAdapter(a4bVar);
        l86 l86Var = new l86();
        t4bVar.X = l86Var;
        t4bVar.W.setLayoutManager(l86Var);
        t4bVar.b0 = new w3b();
        t4bVar.W.setItemAnimator(null);
        t4bVar.W.l(new pma(t4bVar, (byte) 7));
        t4bVar.W.setOnItemClickListener(new t39(t4bVar, (byte) 17));
        t4bVar.W.setOnItemLongClickListener(new t3b(t4bVar));
        frameLayout4.addView(t4bVar.W);
        t4bVar.V = new o82(context, null, false, null);
        iqb O02 = t4bVar.getMessagesController().O0(Long.valueOf(j));
        t4bVar.V.setChatAvatar(O02);
        t4bVar.simpleActionBar.setBackButtonDrawable(new ze0(false));
        t4bVar.simpleActionBar.setTitle(O02 == null ? "" : O02.title);
        t4bVar.simpleActionBar.setActionBarMenuOnItemClick(new po8(t4bVar, (byte) 22));
        t4bVar.V.i(ave.v0(null, i3, false), ave.v0(null, i4, false));
        boolean z6 = t4bVar.E0;
        o6a o6aVar = t4bVar.I0;
        if (z6) {
            t4bVar.e0.setAlpha(0.0f);
            pm.i3(o6aVar, 500L);
            t4bVar.e0.setVisibility(0);
            t4bVar.W.setVisibility(8);
        } else {
            pm.r(o6aVar);
            t4bVar.e0.setVisibility(8);
            t4bVar.W.setVisibility(0);
        }
        cn0 c = t4bVar.getBaseSimpleGlass().c.c(t4bVar.s0, u3h.g(t4bVar.resourceProvider), false);
        qp8.s(c, pm.M(28.0f), 7.666f);
        t4bVar.s0.setBackground(c);
        t4bVar.glassEngine.c(t4bVar.l0);
        xh0 baseSimpleGlass = t4bVar.getBaseSimpleGlass();
        u3b u3bVar = t4bVar.l0;
        poa poaVar = t4bVar.simpleActionBar;
        wue wueVar = t4bVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = u3bVar;
        baseSimpleGlass.a.c(u3bVar);
        baseSimpleGlass.l(frameLayout5, poaVar, wueVar);
        t4bVar.q0 = new zn0(0, new t3b(t4bVar), t43.h, 380L, false);
        gk1 gk1Var2 = t4bVar.n0;
        if (gk1Var2 != null) {
            xh0 baseSimpleGlass2 = t4bVar.getBaseSimpleGlass();
            View view2 = gk1Var2.d1.e;
            cn0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(u3h.m(gk1Var2.q0));
            c2.r(pm.M(9.66f));
            c2.s(pm.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = t4bVar.n0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            pm.F2(transactionTabs);
            t4bVar.p0.addView(transactionTabs, layoutParams);
            t4bVar.n0.setTabsPinnedChangedListener(new jva((Object) t4bVar, (byte) 13));
            t4bVar.q0.a(t4bVar.n0.i0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new gc(t4bVar, (byte) 11));
        t4bVar.getBaseSimpleGlass().p = new dj3(t4bVar, frameLayout5, new df(frameLayout5, (byte) 2), b);
        t4bVar.getBaseSimpleGlass().o = null;
        t4bVar.simpleActionBar.setBackground(null);
        t4bVar.o0.setBackground(t4bVar.getBaseSimpleGlass().b(t4bVar.o0));
        pm.F2(t4bVar.V.e);
        frameLayout5.addView(t4bVar.V.e, g2i.e(42, 42, 53));
        t4bVar.k0();
        t4bVar.fragmentView.setBackgroundColor(t4bVar.getThemedColor(ave.U6));
        t4bVar.F0 = new h4b(t4bVar.a0, t4bVar.X);
        return t4bVar.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        int i3 = 0;
        if (i == ws7.G5) {
            if (((l8b) objArr[0]) == this.G0) {
                t0();
                y0();
                if (this.a0 != null) {
                    this.W.setItemAnimator(null);
                    this.F0.e();
                    return;
                }
                return;
            }
            return;
        }
        if (i == ws7.Y2) {
            if (getParentLayout() != null) {
                iqb iqbVar = (iqb) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                e eVar = fragmentStack.size() >= 2 ? (e) vp1.n(2, fragmentStack) : null;
                if (eVar instanceof u92) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                e eVar2 = fragmentStack2.size() >= 2 ? (e) vp1.n(2, fragmentStack2) : null;
                if (!booleanValue) {
                    finishFragment();
                    if (eVar2 instanceof ProfileActivity) {
                        x3h.f(eVar2, iqbVar, false);
                        return;
                    }
                    return;
                }
                e eVar3 = fragmentStack2.size() >= 3 ? (e) vp1.n(3, fragmentStack2) : null;
                if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                }
                finishFragment();
                if (eVar3 instanceof wu1) {
                    x3h.f(eVar3, iqbVar, true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != ws7.C) {
            if (i == ws7.V) {
                lqb lqbVar = (lqb) objArr[0];
                if (lqbVar.id == this.b && this.a == null) {
                    this.a = lqbVar;
                    s0();
                    return;
                }
                return;
            }
            return;
        }
        if (((Integer) objArr[10]).intValue() == this.classGuid) {
            ArrayList arrayList2 = (ArrayList) objArr[2];
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i4 = 0;
            while (true) {
                arrayList = this.y0;
                if (i4 >= size) {
                    break;
                }
                z77 z77Var = (z77) arrayList2.get(i4);
                int i5 = this.w0.get(z77Var.j1(), -1);
                if (i5 >= 0 && ((r4b) arrayList.get(i5)).b() == z77Var.j1()) {
                    if (z77Var.Z) {
                        arrayList3.add((r4b) arrayList.get(i5));
                    } else {
                        ((r4b) arrayList.get(i5)).b = z77Var;
                    }
                }
                i4++;
            }
            arrayList.removeAll(arrayList3);
            ArrayList arrayList4 = this.z0;
            arrayList4.clear();
            int size2 = arrayList.size();
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                r4b r4bVar = (r4b) arrayList.get(i3);
                if (r4bVar.b == null) {
                    this.v0 = r4bVar.b();
                    break;
                } else {
                    arrayList4.add(r4bVar);
                    i3++;
                }
            }
            if (arrayList4.size() < 20) {
                r0();
            }
            y0();
            if (this.a0 != null) {
                this.W.setItemAnimator(null);
                this.F0.e();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        q20 q20Var = new q20(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new dwe(this.W, 0, new Class[]{nl1.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.d5));
        if (this.f0) {
            while (i < 6) {
                u0(i == 0 ? this.d : i == 1 ? this.L : i == 2 ? this.M : i == 3 ? this.N : i == 4 ? this.O : this.P, arrayList, q20Var);
                i++;
            }
        } else {
            while (i < 12) {
                u0(i == 0 ? this.d : i == 1 ? this.h : i == 2 ? this.n : i == 3 ? this.r : i == 4 ? this.s : i == 5 ? this.w : i == 6 ? this.y : i == 7 ? this.e : i == 8 ? this.x : i == 9 ? this.H : i == 10 ? this.I : this.J, arrayList, q20Var);
                i++;
            }
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return en2.h(ave.v0(null, ave.X5, false)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        u3b u3bVar;
        if (motionEvent != null && this.n0 != null && (u3bVar = this.l0) != null) {
            View currentView = u3bVar.getCurrentView();
            gk1 gk1Var = this.n0;
            if (currentView == gk1Var && gk1Var.H((motionEvent.getX() - this.l0.getX()) - this.n0.getX(), (motionEvent.getY() - this.l0.getY()) - this.n0.getY())) {
                return false;
            }
        }
        u3b u3bVar2 = this.l0;
        if (u3bVar2 == null || (u3bVar2.b == 0 && u3bVar2.c == 1.0f)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void j0() {
        qy qyVar = this.c0;
        if (qyVar != null) {
            qyVar.b = true;
        }
        int childCount = this.W.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.W.getChildAt(i);
            if (childAt instanceof x3b) {
                ((x3b) childAt).b.x0.d(false, true);
            }
        }
    }

    public final void k0() {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.o0 != null) {
            int M = pm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.o0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.o0.setLayoutParams(layoutParams);
            }
            A0();
        }
        int M2 = this.c ? pm.M(72.0f) : 0;
        pm.A3(this.V.e, 0, ((a.getCurrentActionBarHeight() - pm.M(42.0f)) / 2) + this.mSystemInsets.b, pm.M(6.0f), 0);
        this.t0.setPadding(0, 0, 0, this.mSystemInsets.d);
        gw5 gw5Var = this.W;
        if (gw5Var != null) {
            ut5 ut5Var = this.mSystemInsets;
            xh0.i(gw5Var, ut5Var.b, ut5Var.d, currentActionBarHeight, M2);
        }
        sh1 sh1Var = this.m0;
        if (sh1Var != null) {
            rb9 rb9Var = sh1Var.J;
            ut5 ut5Var2 = this.mSystemInsets;
            xh0.i(rb9Var, ut5Var2.b, ut5Var2.d, currentActionBarHeight, M2);
        }
        gk1 gk1Var = this.n0;
        if (gk1Var != null) {
            ut5 ut5Var3 = this.mSystemInsets;
            int i = ut5Var3.b;
            int i2 = ut5Var3.d;
            gk1Var.X0 = i;
            gk1Var.Y0 = i2;
            gk1Var.Z0 = M2;
            int z = c50.z(48.0f, i, -pm.M(8.0f));
            int z2 = c50.z(48.0f, i2, -pm.M(8.0f));
            pgf pgfVar = gk1Var.a1;
            pm.A3(pgfVar, 0, z, 0, z2);
            pgfVar.setPadding(pgfVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i) - z, pgfVar.getPaddingRight(), (i2 + M2) - z2);
            gk1Var.A(-z, -z2);
            gk1Var.C();
            gk1Var.requestLayout();
            gk1Var.invalidate();
        }
    }

    public final void o0(g4b[] g4bVarArr) {
        a4b a4bVar = this.a0;
        if (a4bVar != null) {
            a4bVar.E();
            this.W.setItemAnimator(null);
            this.a0.f();
        }
        this.E0 = false;
        LinearLayout linearLayout = this.e0;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        pm.r(this.I0);
        this.e0.animate().alpha(0.0f).setDuration(230L).setListener(new msa(this, (byte) 3));
        this.W.setVisibility(0);
        this.W.setAlpha(0.0f);
        this.W.animate().alpha(1.0f).setDuration(230L).start();
        for (g4b g4bVar : g4bVarArr) {
            if (g4bVar != null && g4bVar.d == null && g4bVar.f != null) {
                g4bVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new qp1(this, g4bVar, (byte) 1));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        r7g r7gVar = this.J0;
        if (r7gVar != null) {
            r7gVar.a();
            this.J0 = null;
        }
        ws7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        r7g r7gVar2 = new r7g(notificationCenter, this);
        r7gVar2.b(ws7.C);
        r7gVar2.b(ws7.V);
        r7gVar2.b(ws7.Y2);
        r7gVar2.b(ws7.G5);
        this.J0 = r7gVar2;
        t8b S1 = getMessagesController().S1();
        long j = this.b;
        l8b z = S1.z(2, -1, -j, true);
        this.G0 = z;
        if (z != null) {
            this.H0 = z.o();
        }
        if (this.a != null) {
            s0();
        } else {
            gg7.w1(this.currentAccount).h3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        r7g r7gVar = this.J0;
        if (r7gVar != null) {
            r7gVar.a();
            this.J0 = null;
        }
        bf[] bfVarArr = this.k0;
        bf bfVar = bfVarArr[0];
        if (bfVar != null) {
            bfVar.dismiss();
            bfVarArr[0] = null;
        }
        l8b l8bVar = this.G0;
        if (l8bVar != null) {
            l8bVar.z(this.H0);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        k0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            o82 o82Var = this.V;
            if (o82Var != null) {
                o82Var.i(ave.v0(null, ave.xj, false), ave.v0(null, ave.yj, false));
            }
            z0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void p0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        byte b = 1;
        if (tLObject instanceof pnd) {
            ArrayList<fac> arrayList2 = ((pnd) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new z77(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().p1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        pm.h3(new r3b(this, arrayList, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v94 */
    public final void q0(TLObject tLObject) {
        final t4b t4bVar;
        ?? r10;
        String str;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str3;
        int i = 10;
        if (tLObject instanceof qsd) {
            qsd qsdVar = (qsd) tLObject;
            final g4b[] g4bVarArr = {n0(qsdVar.iv_interactions_graph, rf6.M0(2131748915, "IVInteractionsChartTitle"), 1, false), n0(qsdVar.followers_graph, rf6.M0(2131750528, "FollowersChartTitle"), 0, false), n0(qsdVar.top_hours_graph, rf6.M0(2131743445, "TopHoursChartTitle"), 0, false), n0(qsdVar.interactions_graph, rf6.M0(2131742939, "ViewsAndSharesChartTitle"), 1, false), n0(qsdVar.growth_graph, rf6.M0(2131749017, "GrowthChartTitle"), 0, false), n0(qsdVar.views_by_source_graph, rf6.M0(2131742938, "ViewsBySourceChartTitle"), 2, false), n0(qsdVar.new_followers_by_source_graph, rf6.M0(2131747875, "NewFollowersBySourceChartTitle"), 2, false), n0(qsdVar.languages_graph, rf6.M0(2131748677, "LanguagesChartTitle"), 4, true), n0(qsdVar.mute_graph, rf6.M0(2131747452, "NotificationsChartTitle"), 0, false), n0(qsdVar.reactions_by_emotion_graph, rf6.M0(2131745916, "ReactionsByEmotionChartTitle"), 2, false), n0(qsdVar.story_interactions_graph, rf6.M0(2131744073, "StoryInteractionsChartTitle"), 1, false), n0(qsdVar.story_reactions_by_emotion_graph, rf6.M0(2131743918, "StoryReactionsByEmotionChartTitle"), 2, false)};
            g4b g4bVar = g4bVarArr[2];
            if (g4bVar != null) {
                g4bVar.n = true;
            }
            p4b p4bVar = new p4b();
            r7g a = p4b.a(qsdVar.reactions_per_post);
            str2 = "+";
            p4bVar.o = rf6.M0(2131745909, "ReactionsPerPost");
            p4bVar.p = (String) a.a;
            p4bVar.q = (String) a.b;
            p4bVar.r = ((Boolean) a.c).booleanValue();
            p4bVar.s = ((Boolean) a.d).booleanValue();
            r7g a2 = p4b.a(qsdVar.reactions_per_story);
            p4bVar.t = rf6.M0(2131745908, "ReactionsPerStory");
            p4bVar.u = (String) a2.a;
            p4bVar.v = (String) a2.b;
            p4bVar.w = ((Boolean) a2.c).booleanValue();
            p4bVar.x = ((Boolean) a2.d).booleanValue();
            r7g a3 = p4b.a(qsdVar.views_per_story);
            p4bVar.y = rf6.M0(2131742936, "ViewsPerStory");
            p4bVar.z = (String) a3.a;
            p4bVar.A = (String) a3.b;
            p4bVar.B = ((Boolean) a3.c).booleanValue();
            p4bVar.C = ((Boolean) a3.d).booleanValue();
            r7g a4 = p4b.a(qsdVar.shares_per_story);
            p4bVar.D = rf6.M0(2131744920, "SharesPerStory");
            p4bVar.E = (String) a4.a;
            p4bVar.F = (String) a4.b;
            p4bVar.G = ((Boolean) a4.c).booleanValue();
            p4bVar.H = ((Boolean) a4.d).booleanValue();
            ezc ezcVar = qsdVar.followers;
            String str4 = "TopHoursChartTitle";
            double d = ezcVar.current;
            double d2 = ezcVar.previous;
            int i2 = (int) (d - d2);
            float abs = d2 == 0.0d ? 0.0f : Math.abs((i2 / ((float) d2)) * 100.0f);
            p4bVar.a = rf6.M0(2131750528, "FollowersChartTitle");
            p4bVar.b = pm.p0((int) qsdVar.followers.current, 0);
            if (i2 == 0 || abs == 0.0f) {
                p4bVar.c = "";
            } else {
                int i3 = (int) abs;
                if (abs == i3) {
                    Locale locale = Locale.ENGLISH;
                    p4bVar.c = ((i2 > 0 ? str2 : "") + pm.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    p4bVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i2 > 0 ? str2 : "") + pm.p0(i2, 0), Float.valueOf(abs), "%");
                }
            }
            p4bVar.d = i2 >= 0;
            ezc ezcVar2 = qsdVar.shares_per_post;
            double d3 = ezcVar2.current;
            double d4 = ezcVar2.previous;
            int i4 = (int) (d3 - d4);
            float abs2 = d4 == 0.0d ? 0.0f : Math.abs((i4 / ((float) d4)) * 100.0f);
            p4bVar.i = rf6.M0(2131744921, "SharesPerPost");
            p4bVar.j = pm.p0((int) qsdVar.shares_per_post.current, 0);
            if (i4 == 0 || abs2 == 0.0f) {
                p4bVar.k = "";
            } else {
                int i5 = (int) abs2;
                if (abs2 == i5) {
                    Locale locale2 = Locale.ENGLISH;
                    p4bVar.k = ((i4 > 0 ? str2 : "") + pm.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    p4bVar.k = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i4 > 0 ? str2 : "") + pm.p0(i4, 0), Float.valueOf(abs2), "%");
                }
            }
            p4bVar.l = i4 >= 0;
            ezc ezcVar3 = qsdVar.views_per_post;
            double d5 = ezcVar3.current;
            double d6 = ezcVar3.previous;
            int i6 = (int) (d5 - d6);
            float abs3 = d6 == 0.0d ? 0.0f : Math.abs((i6 / ((float) d6)) * 100.0f);
            p4bVar.e = rf6.M0(2131742937, "ViewsPerPost");
            p4bVar.f = pm.p0((int) qsdVar.views_per_post.current, 0);
            if (i6 == 0 || abs3 == 0.0f) {
                p4bVar.g = "";
            } else {
                int i7 = (int) abs3;
                if (abs3 == i7) {
                    Locale locale3 = Locale.ENGLISH;
                    p4bVar.g = ((i6 > 0 ? str2 : "") + pm.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    p4bVar.g = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i6 > 0 ? str2 : "") + pm.p0(i6, 0), Float.valueOf(abs3), "%");
                }
            }
            p4bVar.h = i6 >= 0;
            nzc nzcVar = qsdVar.enabled_notifications;
            float f = (float) ((nzcVar.part / nzcVar.total) * 100.0d);
            p4bVar.m = rf6.M0(2131751066, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale4 = Locale.ENGLISH;
                p4bVar.n = vp1.o(i8, "%");
            } else {
                p4bVar.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            t4bVar = this;
            t4bVar.f = p4bVar;
            fzc fzcVar = qsdVar.period;
            t4bVar.i0 = fzcVar.max_date * 1000;
            t4bVar.j0 = fzcVar.min_date * 1000;
            ArrayList arrayList3 = t4bVar.y0;
            arrayList3.clear();
            ArrayList arrayList4 = new ArrayList();
            ArrayList<npc> arrayList5 = qsdVar.recent_posts_interactions;
            int size = arrayList5.size();
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                npc npcVar = arrayList5.get(i11);
                int i12 = i11 + 1;
                ArrayList<npc> arrayList6 = arrayList5;
                npc npcVar2 = npcVar;
                int i13 = size;
                r4b r4bVar = new r4b();
                r4bVar.a = npcVar2;
                if (npcVar2 instanceof opc) {
                    arrayList3.add(r4bVar);
                    str3 = str4;
                    t4bVar.w0.put(r4bVar.b(), i9);
                    i9++;
                } else {
                    str3 = str4;
                }
                if (npcVar2 instanceof ppc) {
                    arrayList4.add(Integer.valueOf(r4bVar.b()));
                    t4bVar.A0.add(r4bVar);
                    t4bVar.x0.put(r4bVar.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str4 = str3;
            }
            str = str4;
            pm.h3(new r3b(t4bVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((r4b) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                wi7 messagesStorage = t4bVar.getMessagesStorage();
                long j = -t4bVar.b;
                int i14 = t4bVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new gh7(messagesStorage, uze.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, j, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            final Object[] objArr = 0 == true ? 1 : 0;
            pm.h3(new Runnable(t4bVar) { // from class: s3b
                public final /* synthetic */ t4b b;

                {
                    this.b = t4bVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr;
                    g4b[] g4bVarArr2 = g4bVarArr;
                    t4b t4bVar2 = this.b;
                    t4bVar2.getClass();
                    switch (b2) {
                        case 0:
                            t4bVar2.r = g4bVarArr2[0];
                            t4bVar2.h = g4bVarArr2[1];
                            t4bVar2.e = g4bVarArr2[2];
                            t4bVar2.n = g4bVarArr2[3];
                            t4bVar2.d = g4bVarArr2[4];
                            t4bVar2.s = g4bVarArr2[5];
                            t4bVar2.w = g4bVarArr2[6];
                            t4bVar2.x = g4bVarArr2[7];
                            t4bVar2.y = g4bVarArr2[8];
                            t4bVar2.H = g4bVarArr2[9];
                            t4bVar2.I = g4bVarArr2[10];
                            t4bVar2.J = g4bVarArr2[11];
                            t4bVar2.o0(g4bVarArr2);
                            break;
                        default:
                            t4bVar2.d = g4bVarArr2[0];
                            t4bVar2.L = g4bVarArr2[1];
                            t4bVar2.M = g4bVarArr2[2];
                            t4bVar2.N = g4bVarArr2[3];
                            t4bVar2.O = g4bVarArr2[4];
                            t4bVar2.P = g4bVarArr2[5];
                            t4bVar2.e = g4bVarArr2[6];
                            t4bVar2.Q = g4bVarArr2[7];
                            t4bVar2.o0(g4bVarArr2);
                            break;
                    }
                }
            });
        } else {
            t4bVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof rsd) {
            rsd rsdVar = (rsd) tLObject;
            g4b n0 = n0(rsdVar.growth_graph, rf6.M0(2131749017, "GrowthChartTitle"), r10, r10);
            g4b n02 = n0(rsdVar.members_graph, rf6.M0(2131749069, "GroupMembersChartTitle"), r10, r10);
            g4b n03 = n0(rsdVar.new_members_by_source_graph, rf6.M0(2131747872, "NewMembersBySourceChartTitle"), 2, r10);
            g4b n04 = n0(rsdVar.languages_graph, rf6.M0(2131748224, "MembersLanguageChartTitle"), 4, true);
            g4b n05 = n0(rsdVar.messages_graph, rf6.M0(2131748063, "MessagesChartTitle"), 2, r10);
            g4b n06 = n0(rsdVar.actions_graph, rf6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            g4b n07 = n0(rsdVar.top_hours_graph, rf6.M0(2131743445, str), r10, r10);
            g4b n08 = n0(rsdVar.weekdays_graph, rf6.M0(2131743446, "TopDaysOfWeekChartTitle"), 4, r10);
            final g4b[] g4bVarArr2 = new g4b[8];
            g4bVarArr2[r10] = n0;
            g4bVarArr2[1] = n02;
            g4bVarArr2[2] = n03;
            g4bVarArr2[3] = n04;
            g4bVarArr2[4] = n05;
            g4bVarArr2[5] = n06;
            g4bVarArr2[6] = n07;
            g4bVarArr2[7] = n08;
            g4b g4bVar2 = g4bVarArr2[6];
            if (g4bVar2 != null) {
                g4bVar2.n = true;
            }
            g4b g4bVar3 = g4bVarArr2[7];
            if (g4bVar3 != null) {
                g4bVar3.o = true;
            }
            q4b q4bVar = new q4b();
            ezc ezcVar4 = rsdVar.members;
            double d7 = ezcVar4.current;
            double d8 = ezcVar4.previous;
            int i15 = (int) (d7 - d8);
            float abs4 = d8 == 0.0d ? 0.0f : Math.abs((i15 / ((float) d8)) * 100.0f);
            q4bVar.a = rf6.M0(2131748223, "MembersOverviewTitle");
            q4bVar.b = pm.p0((int) rsdVar.members.current, 0);
            if (i15 == 0 || abs4 == 0.0f) {
                q4bVar.c = "";
            } else {
                int i16 = (int) abs4;
                if (abs4 == i16) {
                    Locale locale5 = Locale.ENGLISH;
                    q4bVar.c = ((i15 > 0 ? str2 : "") + pm.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    q4bVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i15 > 0 ? str2 : "") + pm.p0(i15, 0), Float.valueOf(abs4), "%");
                }
            }
            q4bVar.d = i15 >= 0;
            ezc ezcVar5 = rsdVar.viewers;
            double d9 = ezcVar5.current;
            double d10 = ezcVar5.previous;
            int i17 = (int) (d9 - d10);
            float abs5 = d10 == 0.0d ? 0.0f : Math.abs((i17 / ((float) d10)) * 100.0f);
            q4bVar.i = rf6.M0(2131742941, "ViewingMembers");
            q4bVar.j = pm.p0((int) rsdVar.viewers.current, 0);
            if (i17 == 0 || abs5 == 0.0f) {
                q4bVar.k = "";
            } else {
                Locale locale6 = Locale.ENGLISH;
                q4bVar.k = (i17 > 0 ? str2 : "") + pm.p0(i17, 0);
            }
            q4bVar.l = i17 >= 0;
            ezc ezcVar6 = rsdVar.posters;
            double d11 = ezcVar6.current;
            double d12 = ezcVar6.previous;
            int i18 = (int) (d11 - d12);
            float abs6 = d12 == 0.0d ? 0.0f : Math.abs((i18 / ((float) d12)) * 100.0f);
            q4bVar.m = rf6.M0(2131746600, "PostingMembers");
            q4bVar.n = pm.p0((int) rsdVar.posters.current, 0);
            if (i18 == 0 || abs6 == 0.0f) {
                q4bVar.o = "";
            } else {
                Locale locale7 = Locale.ENGLISH;
                q4bVar.o = (i18 > 0 ? str2 : "") + pm.p0(i18, 0);
            }
            q4bVar.p = i18 >= 0;
            ezc ezcVar7 = rsdVar.messages;
            double d13 = ezcVar7.current;
            double d14 = ezcVar7.previous;
            int i19 = (int) (d13 - d14);
            float abs7 = d14 == 0.0d ? 0.0f : Math.abs((i19 / ((float) d14)) * 100.0f);
            q4bVar.e = rf6.M0(2131748054, "MessagesOverview");
            q4bVar.f = pm.p0((int) rsdVar.messages.current, 0);
            if (i19 == 0 || abs7 == 0.0f) {
                q4bVar.g = "";
            } else {
                Locale locale8 = Locale.ENGLISH;
                q4bVar.g = (i19 > 0 ? str2 : "") + pm.p0(i19, 0);
            }
            q4bVar.h = i19 >= 0;
            t4bVar.K = q4bVar;
            fzc fzcVar2 = rsdVar.period;
            t4bVar.i0 = fzcVar2.max_date * 1000;
            t4bVar.j0 = fzcVar2.min_date * 1000;
            ArrayList<mzc> arrayList7 = rsdVar.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = rsdVar.top_posters.size();
                    arrayList = t4bVar.R;
                    arrayList2 = t4bVar.S;
                    if (i20 >= size3) {
                        break;
                    }
                    mzc mzcVar = rsdVar.top_posters.get(i20);
                    ArrayList<s8d> arrayList8 = rsdVar.users;
                    n4b n4bVar = new n4b();
                    n4bVar.a = n4b.a(arrayList8, mzcVar.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = mzcVar.messages;
                    if (i21 > 0) {
                        sb.append(rf6.G(i21, "messages", new Object[0]));
                    }
                    if (mzcVar.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(rf6.a0("CharactersPerMessage", null, 2131752178, rf6.G(mzcVar.avg_chars, "Characters", new Object[0])));
                    }
                    n4bVar.b = sb.toString();
                    int i22 = i;
                    if (arrayList2.size() < i22) {
                        arrayList2.add(n4bVar);
                    }
                    arrayList.add(n4bVar);
                    i20++;
                    i = i22;
                }
                if (arrayList.size() - arrayList2.size() < 2) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
            }
            ArrayList<kzc> arrayList9 = rsdVar.top_admins;
            if (arrayList9 != null && !arrayList9.isEmpty()) {
                for (int i23 = 0; i23 < rsdVar.top_admins.size(); i23++) {
                    kzc kzcVar = rsdVar.top_admins.get(i23);
                    ArrayList<s8d> arrayList10 = rsdVar.users;
                    n4b n4bVar2 = new n4b();
                    n4bVar2.a = n4b.a(arrayList10, kzcVar.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = kzcVar.deleted;
                    if (i24 > 0) {
                        sb2.append(rf6.G(i24, "Deletions", new Object[0]));
                    }
                    if (kzcVar.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(rf6.G(kzcVar.banned, "Bans", new Object[0]));
                    }
                    if (kzcVar.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(rf6.G(kzcVar.kicked, "Restrictions", new Object[0]));
                    }
                    n4bVar2.b = sb2.toString();
                    t4bVar.U.add(n4bVar2);
                }
            }
            ArrayList<lzc> arrayList11 = rsdVar.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < rsdVar.top_inviters.size(); i25++) {
                    lzc lzcVar = rsdVar.top_inviters.get(i25);
                    ArrayList<s8d> arrayList12 = rsdVar.users;
                    n4b n4bVar3 = new n4b();
                    n4bVar3.a = n4b.a(arrayList12, lzcVar.user_id);
                    int i26 = lzcVar.invitations;
                    if (i26 > 0) {
                        n4bVar3.b = rf6.G(i26, "Invitations", new Object[0]);
                    } else {
                        n4bVar3.b = "";
                    }
                    t4bVar.T.add(n4bVar3);
                }
            }
            final byte b2 = 1;
            pm.h3(new Runnable(t4bVar) { // from class: s3b
                public final /* synthetic */ t4b b;

                {
                    this.b = t4bVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    g4b[] g4bVarArr22 = g4bVarArr2;
                    t4b t4bVar2 = this.b;
                    t4bVar2.getClass();
                    switch (b22) {
                        case 0:
                            t4bVar2.r = g4bVarArr22[0];
                            t4bVar2.h = g4bVarArr22[1];
                            t4bVar2.e = g4bVarArr22[2];
                            t4bVar2.n = g4bVarArr22[3];
                            t4bVar2.d = g4bVarArr22[4];
                            t4bVar2.s = g4bVarArr22[5];
                            t4bVar2.w = g4bVarArr22[6];
                            t4bVar2.x = g4bVarArr22[7];
                            t4bVar2.y = g4bVarArr22[8];
                            t4bVar2.H = g4bVarArr22[9];
                            t4bVar2.I = g4bVarArr22[10];
                            t4bVar2.J = g4bVarArr22[11];
                            t4bVar2.o0(g4bVarArr22);
                            break;
                        default:
                            t4bVar2.d = g4bVarArr22[0];
                            t4bVar2.L = g4bVarArr22[1];
                            t4bVar2.M = g4bVarArr22[2];
                            t4bVar2.N = g4bVarArr22[3];
                            t4bVar2.O = g4bVarArr22[4];
                            t4bVar2.P = g4bVarArr22[5];
                            t4bVar2.e = g4bVarArr22[6];
                            t4bVar2.Q = g4bVarArr22[7];
                            t4bVar2.o0(g4bVarArr22);
                            break;
                    }
                }
            });
        }
    }

    public final void r0() {
        u2e u2eVar = new u2e();
        u2eVar.id = new ArrayList<>();
        ArrayList arrayList = this.y0;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = this.w0.get(this.v0); i2 < size; i2++) {
            if (((r4b) arrayList.get(i2)).b == null) {
                u2eVar.id.add(gg7.l1(((r4b) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        u2eVar.channel = gg7.w1(this.currentAccount).j1(this.b);
        this.D0 = true;
        getConnectionsManager().sendRequest(u2eVar, new p3b(this, (byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0() {
        gle gleVar;
        if (this.r0) {
            return;
        }
        boolean z = this.f0;
        long j = this.b;
        if (z) {
            hle hleVar = new hle();
            hleVar.channel = gg7.w1(this.currentAccount).j1(j);
            gleVar = hleVar;
        } else {
            gle gleVar2 = new gle();
            gleVar2.channel = gg7.w1(this.currentAccount).j1(j);
            gleVar = gleVar2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(gleVar, new p3b(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void t0() {
        ArrayList arrayList = this.B0;
        arrayList.clear();
        ArrayList arrayList2 = this.A0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            r4b r4bVar = (r4b) obj;
            z77 f = this.G0.f(r4bVar.b());
            if (f != null) {
                r4bVar.b = f;
                arrayList.add(r4bVar);
            }
        }
        this.x0.clear();
        arrayList2.clear();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(View view) {
        if (view instanceof x3b) {
            return;
        }
        if (!(view instanceof iga) || this.W.h1()) {
            if (view instanceof nl1) {
                ((nl1) view).a();
                return;
            }
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof in2) {
            in2 in2Var = (in2) background;
            if ((in2Var.a instanceof ColorDrawable) && in2Var.b != null) {
                int v0 = ave.v0(null, ave.V6, false);
                if (this.K0 == null || this.L0 != v0) {
                    this.L0 = v0;
                    this.K0 = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                ((ColorDrawable) in2Var.a).setColor(ave.v0(null, ave.U6, false));
                in2Var.b.setColorFilter(this.K0);
                view.invalidate();
                return;
            }
        }
        in2 in2Var2 = new in2(new ColorDrawable(ave.v0(null, ave.U6, false)), ave.Y0(org.telegram.messenger.a.b, R.drawable.greydivider, ave.V6), 0, 0);
        in2Var2.x = true;
        view.setBackground(in2Var2);
    }

    public final void w0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            n45[] n45VarArr = this.u0;
            if (i2 >= n45VarArr.length) {
                return;
            }
            n45VarArr[i2].f(i2 == i, z);
            i2++;
        }
    }

    public final void x0(boolean z, float f) {
        for (int i = 0; i < this.u0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            n45 n45Var = this.u0[i];
            n45Var.N = max;
            n45Var.M = z;
            n45Var.invalidate();
        }
        this.s0.invalidate();
    }

    public final void y0() {
        ArrayList arrayList = this.C0;
        arrayList.clear();
        arrayList.addAll(this.z0);
        arrayList.addAll(this.B0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$-CC.comparingLong(new sf((byte) 4))));
    }

    public final void z0() {
        gw5 gw5Var;
        gw5 gw5Var2;
        gw5 gw5Var3;
        gw5 gw5Var4;
        gw5 gw5Var5 = this.W;
        if (gw5Var5 != null) {
            int childCount = gw5Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                gw5Var = this.W;
                if (i2 >= childCount) {
                    break;
                }
                v0(gw5Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = gw5Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                gw5Var2 = this.W;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                v0(gw5Var2.Z(i3));
                i3++;
            }
            int cachedChildCount = gw5Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                gw5Var3 = this.W;
                if (i4 >= cachedChildCount) {
                    break;
                }
                v0(gw5Var3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = gw5Var3.getAttachedScrapChildCount();
            while (true) {
                gw5Var4 = this.W;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                v0(gw5Var4.R(i));
                i++;
            }
            gw5Var4.getRecycledViewPool().a();
        }
        gh0 gh0Var = this.d0;
        if (gh0Var != null) {
            gh0Var.b = true;
        }
    }
}
