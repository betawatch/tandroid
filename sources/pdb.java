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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tlgen.TLMethod_channels_getMessages;
import org.telegram.tlgen.TLMethod_stats_getBroadcastStats;
import org.telegram.tlgen.TLMethod_stats_getMegagroupStats;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class pdb extends e implements tw7 {
    public boolean A0;
    public boolean B0;
    public cdb C0;
    public rhb D0;
    public bdb E;
    public int E0;
    public bdb F;
    public final uva F0;
    public bdb G;
    public xcd G0;
    public ldb H;
    public PorterDuffColorFilter H0;
    public bdb I;
    public int I0;
    public bdb J;
    public bdb K;
    public bdb L;
    public bdb M;
    public bdb N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public z92 S;
    public pcb T;
    public cc6 U;
    public final ir V;
    public fd9 W;
    public ucb X;
    public qcb Y;
    public odb Z;
    public TLRPC.ChatFull a;
    public wg0 a0;
    public final long b;
    public LinearLayout b0;
    public boolean c;
    public final boolean c0;
    public bdb d;
    public final boolean d0;
    public bdb e;
    public final boolean e0;
    public kdb f;
    public long f0;
    public long g0;
    public bdb h;
    public final de[] h0;
    public ncb i0;
    public ci1 j0;
    public sk1 k0;
    public View l0;
    public FrameLayout m0;
    public bdb n;
    public mn0 n0;
    public final boolean o0;
    public tq6 p0;
    public FrameLayout q0;
    public bdb r;
    public b65[] r0;
    public bdb s;
    public int s0;
    public final SparseIntArray t0;
    public final SparseIntArray u0;
    public final ArrayList v0;
    public bdb w;
    public final ArrayList w0;
    public bdb x;
    public final ArrayList x0;
    public bdb y;
    public final ArrayList y0;
    public final ArrayList z0;

    public pdb(Bundle bundle) {
        super(bundle);
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.V = new ir(50);
        this.h0 = new de[1];
        this.s0 = -1;
        this.t0 = new SparseIntArray();
        this.u0 = new SparseIntArray();
        this.v0 = new ArrayList();
        this.w0 = new ArrayList();
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.B0 = true;
        this.F0 = new uva((Object) this, (byte) 2);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.c0 = bundle.getBoolean("is_megagroup", false);
        this.d0 = bundle.getBoolean("start_from_boosts", false);
        this.e0 = bundle.getBoolean("start_from_monetization", false);
        this.o0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().N0(j);
    }

    public static e e0(TLRPC.Chat chat, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        bundle.putBoolean("is_megagroup", chat.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        TLRPC.ChatFull N0 = pk7.u1(znc.t0).N0(chat.id);
        return (N0 == null || !(N0.can_view_stats || N0.can_view_stars_revenue)) ? new sp0(-chat.id) : new pdb(bundle);
    }

    public static xl1 f0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new xl1(jSONObject);
        }
        if (i == 1) {
            return new vs3(jSONObject);
        }
        if (i == 2) {
            u1b u1bVar = new u1b(jSONObject);
            int length = ((wl1) u1bVar.d.get(0)).a.length;
            int size = u1bVar.d.size();
            u1bVar.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = u1bVar.l;
                if (i2 >= length) {
                    u1bVar.m = new fn4(jArr);
                    return u1bVar;
                }
                jArr[i2] = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    long[] jArr2 = u1bVar.l;
                    jArr2[i2] = jArr2[i2] + ((wl1) u1bVar.d.get(i3)).a[i2];
                }
                i2++;
            }
        } else {
            if (i != 4) {
                return null;
            }
            y1b y1bVar = new y1b(jSONObject);
            if (z) {
                long[] jArr3 = new long[y1bVar.d.size()];
                int[] iArr = new int[y1bVar.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < y1bVar.d.size(); i4++) {
                    int length2 = y1bVar.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((wl1) y1bVar.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < y1bVar.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > y1bVar.a.length / 2.0f) {
                        arrayList.add((wl1) y1bVar.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    y1bVar.d.remove((wl1) obj);
                }
            }
            int length3 = ((wl1) y1bVar.d.get(0)).a.length;
            int size3 = y1bVar.d.size();
            y1bVar.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = y1bVar.l;
                if (i8 >= length3) {
                    new fn4(jArr4);
                    return y1bVar;
                }
                jArr4[i8] = 0;
                for (int i9 = 0; i9 < size3; i9++) {
                    long[] jArr5 = y1bVar.l;
                    jArr5[i8] = jArr5[i8] + ((wl1) y1bVar.d.get(i9)).a[i8];
                }
                i8++;
            }
        }
    }

    public static bdb g0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        bdb bdbVar = new bdb(str, i);
        bdbVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                xl1 f0 = f0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                bdbVar.d = f0;
                if (f0 != null) {
                    f0.h = statsGraph.rate;
                }
                bdbVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (f0 == null || (jArr2 = f0.a) == null || jArr2.length < 2) {
                    bdbVar.l = true;
                }
                if (i == 4 && f0 != null && (jArr = f0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    bdbVar.e = new y1b(f0, j);
                    bdbVar.c = j;
                    return bdbVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            bdbVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return bdbVar;
    }

    public static void n0(bdb bdbVar, ArrayList arrayList, s1c s1cVar) {
        xl1 xl1Var;
        if (bdbVar == null || (xl1Var = bdbVar.d) == null) {
            return;
        }
        ArrayList arrayList2 = xl1Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            wl1 wl1Var = (wl1) obj;
            int i2 = wl1Var.g;
            if (i2 >= 0) {
                if (!p0c.d1(i2)) {
                    p0c.y1(wl1Var.g, p0c.I == p0c.J ? wl1Var.i : wl1Var.h, false);
                    p0c.Zl[wl1Var.g] = wl1Var.h;
                }
                arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, wl1Var.g));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.j7));
        hashSet.add(Integer.valueOf(p0c.p6));
        hashSet.add(Integer.valueOf(p0c.o6));
        hashSet.add(Integer.valueOf(p0c.g6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.ak));
        hashSet.add(Integer.valueOf(p0c.r6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.b5));
        hashSet.add(Integer.valueOf(p0c.Mj));
        hashSet.add(Integer.valueOf(p0c.Lj));
        hashSet.add(Integer.valueOf(p0c.Kj));
        hashSet.add(Integer.valueOf(p0c.Jj));
        hashSet.add(Integer.valueOf(p0c.Ij));
        hashSet.add(Integer.valueOf(p0c.Hj));
        hashSet.add(Integer.valueOf(p0c.d5));
        hashSet.add(Integer.valueOf(p0c.u6));
    }

    public final void c0() {
        odb odbVar = this.Z;
        if (odbVar != null) {
            odbVar.b = true;
        }
        int childCount = this.T.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.T.getChildAt(i);
            if (childAt instanceof adb) {
                ((adb) childAt).b.u0.d(false, true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        pdb pdbVar = this;
        byte b = 1;
        pdbVar.setHasOwnBackground(true);
        pdbVar.a0 = new wg0((k0c) null);
        pk7 u1 = pk7.u1(pdbVar.currentAccount);
        long j = pdbVar.b;
        TLRPC.Chat M0 = u1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = pk7.u1(pdbVar.currentAccount).N0(j);
        byte b2 = 0;
        boolean z = N0 != null && N0.can_view_stats;
        boolean R = bf2.R(M0);
        boolean z2 = N0 != null && (N0.can_view_revenue || N0.can_view_stars_revenue);
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(b65.c(context, pdbVar.resourceProvider, a65.K, 2131744373));
        }
        arrayList.add(b65.c(context, pdbVar.resourceProvider, a65.Q, 2131753150));
        if (z2) {
            arrayList.add(b65.c(context, pdbVar.resourceProvider, a65.R, 2131748069));
        }
        pdbVar.r0 = (b65[]) arrayList.toArray(new b65[0]);
        tq6 tq6Var = new tq6(context, pdbVar.resourceProvider);
        pdbVar.p0 = tq6Var;
        tq6Var.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        pdbVar.p0.setMaxWidth(bm.M(344.0f));
        pdbVar.p0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        pdbVar.q0 = frameLayout2;
        frameLayout2.setOnClickListener(new f20(b));
        pdbVar.q0.addView(pdbVar.p0, n6f.e(-1, 72, 81));
        pdbVar.q0.setClipToPadding(false);
        int i2 = 0;
        while (true) {
            b65[] b65VarArr = pdbVar.r0;
            if (i2 >= b65VarArr.length) {
                break;
            }
            b65 b65Var = b65VarArr[i2];
            b65Var.setOnClickListener(new w0(pdbVar, i2, (byte) 28));
            pdbVar.p0.addView(pdbVar.r0[i2]);
            pdbVar.p0.j(b65Var, true, false);
            i2++;
        }
        pdbVar.i0 = new ncb(pdbVar, pdbVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            ci1 ci1Var = new ci1(pdbVar, -j, pdbVar.getResourceProvider());
            pdbVar.j0 = ci1Var;
            ci1Var.G.setCaptureSectionsDecoratorAllowed(true);
            pdbVar.glassEngine.b(pdbVar.j0.G);
        }
        if (z2) {
            frameLayout = frameLayout3;
            i = -1;
            sk1 sk1Var = new sk1(pdbVar.getParentActivity(), pdbVar, pdbVar.currentAccount, -j, pdbVar.getResourceProvider(), pdbVar.glassEngine, bf2.V(M0) && N0.can_view_revenue, N0.can_view_stars_revenue);
            pdbVar = pdbVar;
            pdbVar.k0 = sk1Var;
            sk1Var.X0.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z3 = z;
        FrameLayout frameLayout4 = frameLayout;
        pdbVar.i0.setAdapter(new ocb(pdbVar, z3, R, z2, frameLayout4));
        boolean z4 = pdbVar.o0;
        boolean z5 = R && !z4;
        pdbVar.c = z5;
        if (z5) {
            if (pdbVar.d0) {
                pdbVar.i0.setPosition(z3 ? 1 : 0);
            } else if (pdbVar.e0) {
                pdbVar.i0.setPosition(((z4 || !R) ? 0 : 1) + (z3 ? 1 : 0));
            }
        }
        pdbVar.q0(pdbVar.i0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(pdbVar.getParentActivity());
        frameLayout5.addView(pdbVar.i0, n6f.g());
        View view = new View(context);
        pdbVar.l0 = view;
        frameLayout5.addView(view, n6f.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        pdbVar.m0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(pdbVar.m0, n6f.g());
        frameLayout5.addView(pdbVar.simpleActionBar);
        if (pdbVar.c) {
            pdbVar.setBulletinDelegate(new a00((byte) 12));
            pdbVar.q0.setBackground(pdbVar.getBaseSimpleGlass().d(pdbVar.q0));
            frameLayout5.addView(pdbVar.q0, n6f.e(i, -2, 80));
        }
        pdbVar.fragmentView = frameLayout5;
        pcb pcbVar = new pcb(pdbVar, context);
        pdbVar.T = pcbVar;
        pcbVar.setCaptureSectionsDecoratorAllowed(true);
        pdbVar.T.setSections(true);
        pdbVar.T.setClipToPadding(false);
        pdbVar.glassEngine.b(pdbVar.T);
        pdbVar.T.z1();
        LinearLayout linearLayout = new LinearLayout(context);
        pdbVar.b0 = linearLayout;
        linearLayout.setOrientation(1);
        fd9 fd9Var = new fd9(context);
        pdbVar.W = fd9Var;
        fd9Var.setAutoRepeat(true);
        pdbVar.W.f(R.raw.statistic_preload, xw7.E1, xw7.E1, null);
        pdbVar.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i3 = p0c.xj;
        r1c.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        textView.setText(wi6.M0(2131748446, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i4 = p0c.yj;
        r1c.X(textView2, i4, null);
        textView2.setTag(Integer.valueOf(i4));
        textView2.setText(wi6.M0(2131748445, null));
        textView2.setGravity(1);
        pdbVar.b0.addView(pdbVar.W, n6f.t(xw7.E1, xw7.E1, 1, 0, 0, 0, 20));
        pdbVar.b0.addView(textView, n6f.t(-2, -2, 1, 0, 0, 0, 10));
        pdbVar.b0.addView(textView2, n6f.r(-2, -2, 1));
        frameLayout4.addView(pdbVar.b0, n6f.d(xw7.P3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        ucb ucbVar = pdbVar.X;
        if (ucbVar == null) {
            ucbVar = new ucb(pdbVar);
            pdbVar.X = ucbVar;
        }
        pdbVar.T.setAdapter(ucbVar);
        cc6 cc6Var = new cc6();
        pdbVar.U = cc6Var;
        pdbVar.T.setLayoutManager(cc6Var);
        pdbVar.Y = new qcb();
        pdbVar.T.setItemAnimator(null);
        byte b3 = 2;
        pdbVar.T.l(new kab(pdbVar, b3));
        pdbVar.T.setOnItemClickListener(new fe9(pdbVar, (byte) 16));
        pdbVar.T.setOnItemLongClickListener(new lcb(pdbVar));
        frameLayout4.addView(pdbVar.T);
        pdbVar.S = new z92(context, null, false, null);
        TLRPC.Chat M02 = pdbVar.getMessagesController().M0(Long.valueOf(j));
        pdbVar.S.setChatAvatar(M02);
        pdbVar.simpleActionBar.setBackButtonDrawable(new pe0(false));
        pdbVar.simpleActionBar.setTitle(M02 == null ? "" : M02.title);
        pdbVar.simpleActionBar.setActionBarMenuOnItemClick(new ey8(pdbVar, (byte) 17));
        pdbVar.S.i(p0c.v0(null, i3, false), p0c.v0(null, i4, false));
        boolean z6 = pdbVar.B0;
        uva uvaVar = pdbVar.F0;
        if (z6) {
            pdbVar.b0.setAlpha(0.0f);
            bm.h3(uvaVar, 500L);
            pdbVar.b0.setVisibility(0);
            pdbVar.T.setVisibility(8);
        } else {
            bm.r(uvaVar);
            pdbVar.b0.setVisibility(8);
            pdbVar.T.setVisibility(0);
        }
        qm0 c = pdbVar.getBaseSimpleGlass().c.c(pdbVar.p0, v7e.g(pdbVar.resourceProvider), false);
        vu8.s(c, bm.M(28.0f), 7.666f);
        pdbVar.p0.setBackground(c);
        pdbVar.glassEngine.c(pdbVar.i0);
        oh0 baseSimpleGlass = pdbVar.getBaseSimpleGlass();
        ncb ncbVar = pdbVar.i0;
        dxa dxaVar = pdbVar.simpleActionBar;
        k0c k0cVar = pdbVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = ncbVar;
        baseSimpleGlass.a.c(ncbVar);
        baseSimpleGlass.l(frameLayout5, dxaVar, k0cVar);
        pdbVar.n0 = new mn0(0, new lcb(pdbVar), a73.h, 380L, false);
        sk1 sk1Var2 = pdbVar.k0;
        if (sk1Var2 != null) {
            oh0 baseSimpleGlass2 = pdbVar.getBaseSimpleGlass();
            View view2 = sk1Var2.a1.e;
            qm0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(v7e.m(sk1Var2.n0));
            c2.r(bm.M(9.66f));
            c2.s(bm.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = pdbVar.k0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            bm.F2(transactionTabs);
            pdbVar.m0.addView(transactionTabs, layoutParams);
            pdbVar.k0.setTabsPinnedChangedListener(new mcb(pdbVar, b2));
            pdbVar.n0.a(pdbVar.k0.f0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new nd(pdbVar, (byte) 9));
        pdbVar.getBaseSimpleGlass().p = new fk3(pdbVar, frameLayout5, new fe(frameLayout5, b3), b);
        pdbVar.getBaseSimpleGlass().o = null;
        pdbVar.simpleActionBar.setBackground(null);
        pdbVar.l0.setBackground(pdbVar.getBaseSimpleGlass().b(pdbVar.l0));
        bm.F2(pdbVar.S.e);
        frameLayout5.addView(pdbVar.S.e, n6f.e(42, 42, 53));
        pdbVar.d0();
        pdbVar.fragmentView.setBackgroundColor(pdbVar.getThemedColor(p0c.U6));
        pdbVar.C0 = new cdb(pdbVar.X, pdbVar.U);
        return pdbVar.fragmentView;
    }

    public final void d0() {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.l0 != null) {
            int M = bm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.l0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.l0.setLayoutParams(layoutParams);
            }
            u0();
        }
        int M2 = this.c ? bm.M(72.0f) : 0;
        bm.z3(this.S.e, 0, ((a.getCurrentActionBarHeight() - bm.M(42.0f)) / 2) + this.mSystemInsets.b, bm.M(6.0f), 0);
        this.q0.setPadding(0, 0, 0, this.mSystemInsets.d);
        pcb pcbVar = this.T;
        if (pcbVar != null) {
            hx5 hx5Var = this.mSystemInsets;
            oh0.i(pcbVar, hx5Var.b, hx5Var.d, currentActionBarHeight, M2);
        }
        ci1 ci1Var = this.j0;
        if (ci1Var != null) {
            bi9 bi9Var = ci1Var.G;
            hx5 hx5Var2 = this.mSystemInsets;
            oh0.i(bi9Var, hx5Var2.b, hx5Var2.d, currentActionBarHeight, M2);
        }
        sk1 sk1Var = this.k0;
        if (sk1Var != null) {
            hx5 hx5Var3 = this.mSystemInsets;
            int i = hx5Var3.b;
            int i2 = hx5Var3.d;
            sk1Var.U0 = i;
            sk1Var.V0 = i2;
            sk1Var.W0 = M2;
            int z = o40.z(48.0f, i, -bm.M(8.0f));
            int z2 = o40.z(48.0f, i2, -bm.M(8.0f));
            pmc pmcVar = sk1Var.X0;
            bm.z3(pmcVar, 0, z, 0, z2);
            pmcVar.setPadding(pmcVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i) - z, pmcVar.getPaddingRight(), (i2 + M2) - z2);
            sk1Var.A(-z, -z2);
            sk1Var.C();
            sk1Var.requestLayout();
            sk1Var.invalidate();
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        int i3 = 0;
        if (i == xw7.F5) {
            if (((rhb) objArr[0]) == this.D0) {
                m0();
                s0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                    return;
                }
                return;
            }
            return;
        }
        if (i == xw7.Y2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                e eVar = fragmentStack.size() >= 2 ? (e) xr1.p(2, fragmentStack) : null;
                if (eVar instanceof eb2) {
                    ((ActionBarLayout) getParentLayout()).b0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                e eVar2 = fragmentStack2.size() >= 2 ? (e) xr1.p(2, fragmentStack2) : null;
                if (!booleanValue) {
                    finishFragment();
                    if (eVar2 instanceof ProfileActivity) {
                        fo0.f(eVar2, chat, false);
                        return;
                    }
                    return;
                }
                e eVar3 = fragmentStack2.size() >= 3 ? (e) xr1.p(3, fragmentStack2) : null;
                if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) getParentLayout()).b0(eVar2, false);
                }
                finishFragment();
                if (eVar3 instanceof zv1) {
                    fo0.f(eVar3, chat, true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != xw7.C) {
            if (i == xw7.V) {
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
                if (chatFull.id == this.b && this.a == null) {
                    this.a = chatFull;
                    l0();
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
                arrayList = this.v0;
                if (i4 >= size) {
                    break;
                }
                fc7 fc7Var = (fc7) arrayList2.get(i4);
                int i5 = this.t0.get(fc7Var.i1(), -1);
                if (i5 >= 0 && ((mdb) arrayList.get(i5)).b() == fc7Var.i1()) {
                    if (fc7Var.Z) {
                        arrayList3.add((mdb) arrayList.get(i5));
                    } else {
                        ((mdb) arrayList.get(i5)).b = fc7Var;
                    }
                }
                i4++;
            }
            arrayList.removeAll(arrayList3);
            ArrayList arrayList4 = this.w0;
            arrayList4.clear();
            int size2 = arrayList.size();
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                mdb mdbVar = (mdb) arrayList.get(i3);
                if (mdbVar.b == null) {
                    this.s0 = mdbVar.b();
                    break;
                } else {
                    arrayList4.add(mdbVar);
                    i3++;
                }
            }
            if (arrayList4.size() < 20) {
                k0();
            }
            s0();
            if (this.X != null) {
                this.T.setItemAnimator(null);
                this.C0.e();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        b20 b20Var = new b20(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new t1c(this.T, 0, new Class[]{zl1.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.d5));
        if (this.c0) {
            while (i < 6) {
                n0(i == 0 ? this.d : i == 1 ? this.I : i == 2 ? this.J : i == 3 ? this.K : i == 4 ? this.L : this.M, arrayList, b20Var);
                i++;
            }
        } else {
            while (i < 12) {
                n0(i == 0 ? this.d : i == 1 ? this.h : i == 2 ? this.n : i == 3 ? this.r : i == 4 ? this.s : i == 5 ? this.w : i == 6 ? this.y : i == 7 ? this.e : i == 8 ? this.x : i == 9 ? this.E : i == 10 ? this.F : this.G, arrayList, b20Var);
                i++;
            }
        }
        return arrayList;
    }

    public final void h0(bdb[] bdbVarArr) {
        ucb ucbVar = this.X;
        if (ucbVar != null) {
            ucbVar.E();
            this.T.setItemAnimator(null);
            this.X.f();
        }
        this.B0 = false;
        LinearLayout linearLayout = this.b0;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        bm.r(this.F0);
        this.b0.animate().alpha(0.0f).setDuration(230L).setListener(new o29((Object) this, (byte) 29));
        this.T.setVisibility(0);
        this.T.setAlpha(0.0f);
        this.T.animate().alpha(1.0f).setDuration(230L).start();
        for (bdb bdbVar : bdbVarArr) {
            if (bdbVar != null && bdbVar.d == null && bdbVar.f != null) {
                bdbVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new bq1(this, bdbVar, (byte) 1));
            }
        }
    }

    public final void i0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        byte b = 1;
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new fc7(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().n1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        bm.g3(new icb(this, arrayList, b));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return fp2.h(p0c.v0(null, p0c.X5, false)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        ncb ncbVar;
        if (motionEvent != null && this.k0 != null && (ncbVar = this.i0) != null) {
            View currentView = ncbVar.getCurrentView();
            sk1 sk1Var = this.k0;
            if (currentView == sk1Var && sk1Var.H((motionEvent.getX() - this.i0.getX()) - this.k0.getX(), (motionEvent.getY() - this.i0.getY()) - this.k0.getY())) {
                return false;
            }
        }
        ncb ncbVar2 = this.i0;
        if (ncbVar2 == null || (ncbVar2.b == 0 && ncbVar2.c == 1.0f)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v94 */
    public final void j0(TLObject tLObject) {
        final pdb pdbVar;
        ?? r10;
        String str;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str3;
        int i = 10;
        if (tLObject instanceof TL_stats.TL_broadcastStats) {
            TL_stats.TL_broadcastStats tL_broadcastStats = (TL_stats.TL_broadcastStats) tLObject;
            final bdb[] bdbVarArr = {g0(tL_broadcastStats.iv_interactions_graph, wi6.M0(2131748945, "IVInteractionsChartTitle"), 1, false), g0(tL_broadcastStats.followers_graph, wi6.M0(2131750561, "FollowersChartTitle"), 0, false), g0(tL_broadcastStats.top_hours_graph, wi6.M0(2131743509, "TopHoursChartTitle"), 0, false), g0(tL_broadcastStats.interactions_graph, wi6.M0(2131743004, "ViewsAndSharesChartTitle"), 1, false), g0(tL_broadcastStats.growth_graph, wi6.M0(2131749047, "GrowthChartTitle"), 0, false), g0(tL_broadcastStats.views_by_source_graph, wi6.M0(2131743003, "ViewsBySourceChartTitle"), 2, false), g0(tL_broadcastStats.new_followers_by_source_graph, wi6.M0(2131747936, "NewFollowersBySourceChartTitle"), 2, false), g0(tL_broadcastStats.languages_graph, wi6.M0(2131748710, "LanguagesChartTitle"), 4, true), g0(tL_broadcastStats.mute_graph, wi6.M0(2131747513, "NotificationsChartTitle"), 0, false), g0(tL_broadcastStats.reactions_by_emotion_graph, wi6.M0(2131745977, "ReactionsByEmotionChartTitle"), 2, false), g0(tL_broadcastStats.story_interactions_graph, wi6.M0(2131744137, "StoryInteractionsChartTitle"), 1, false), g0(tL_broadcastStats.story_reactions_by_emotion_graph, wi6.M0(2131743982, "StoryReactionsByEmotionChartTitle"), 2, false)};
            bdb bdbVar = bdbVarArr[2];
            if (bdbVar != null) {
                bdbVar.n = true;
            }
            kdb kdbVar = new kdb();
            yja a = kdb.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            kdbVar.o = wi6.M0(2131745970, "ReactionsPerPost");
            kdbVar.p = (String) a.b;
            kdbVar.q = (String) a.e;
            kdbVar.r = ((Boolean) a.c).booleanValue();
            kdbVar.s = ((Boolean) a.d).booleanValue();
            yja a2 = kdb.a(tL_broadcastStats.reactions_per_story);
            kdbVar.t = wi6.M0(2131745969, "ReactionsPerStory");
            kdbVar.u = (String) a2.b;
            kdbVar.v = (String) a2.e;
            kdbVar.w = ((Boolean) a2.c).booleanValue();
            kdbVar.x = ((Boolean) a2.d).booleanValue();
            yja a3 = kdb.a(tL_broadcastStats.views_per_story);
            kdbVar.y = wi6.M0(2131743001, "ViewsPerStory");
            kdbVar.z = (String) a3.b;
            kdbVar.A = (String) a3.e;
            kdbVar.B = ((Boolean) a3.c).booleanValue();
            kdbVar.C = ((Boolean) a3.d).booleanValue();
            yja a4 = kdb.a(tL_broadcastStats.shares_per_story);
            kdbVar.D = wi6.M0(2131744981, "SharesPerStory");
            kdbVar.E = (String) a4.b;
            kdbVar.F = (String) a4.e;
            kdbVar.G = ((Boolean) a4.c).booleanValue();
            kdbVar.H = ((Boolean) a4.d).booleanValue();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev = tL_broadcastStats.followers;
            String str4 = "TopHoursChartTitle";
            double d = tL_statsAbsValueAndPrev.current;
            double d2 = tL_statsAbsValueAndPrev.previous;
            int i2 = (int) (d - d2);
            float abs = d2 == 0.0d ? 0.0f : Math.abs((i2 / ((float) d2)) * 100.0f);
            kdbVar.a = wi6.M0(2131750561, "FollowersChartTitle");
            kdbVar.b = bm.p0((int) tL_broadcastStats.followers.current, 0);
            if (i2 == 0 || abs == 0.0f) {
                kdbVar.c = "";
            } else {
                int i3 = (int) abs;
                if (abs == i3) {
                    Locale locale = Locale.ENGLISH;
                    kdbVar.c = ((i2 > 0 ? str2 : "") + bm.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    kdbVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i2 > 0 ? str2 : "") + bm.p0(i2, 0), Float.valueOf(abs), "%");
                }
            }
            kdbVar.d = i2 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev2 = tL_broadcastStats.shares_per_post;
            double d3 = tL_statsAbsValueAndPrev2.current;
            double d4 = tL_statsAbsValueAndPrev2.previous;
            int i4 = (int) (d3 - d4);
            float abs2 = d4 == 0.0d ? 0.0f : Math.abs((i4 / ((float) d4)) * 100.0f);
            kdbVar.i = wi6.M0(2131744982, "SharesPerPost");
            kdbVar.j = bm.p0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 == 0 || abs2 == 0.0f) {
                kdbVar.k = "";
            } else {
                int i5 = (int) abs2;
                if (abs2 == i5) {
                    Locale locale2 = Locale.ENGLISH;
                    kdbVar.k = ((i4 > 0 ? str2 : "") + bm.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    kdbVar.k = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i4 > 0 ? str2 : "") + bm.p0(i4, 0), Float.valueOf(abs2), "%");
                }
            }
            kdbVar.l = i4 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev3 = tL_broadcastStats.views_per_post;
            double d5 = tL_statsAbsValueAndPrev3.current;
            double d6 = tL_statsAbsValueAndPrev3.previous;
            int i6 = (int) (d5 - d6);
            float abs3 = d6 == 0.0d ? 0.0f : Math.abs((i6 / ((float) d6)) * 100.0f);
            kdbVar.e = wi6.M0(2131743002, "ViewsPerPost");
            kdbVar.f = bm.p0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 == 0 || abs3 == 0.0f) {
                kdbVar.g = "";
            } else {
                int i7 = (int) abs3;
                if (abs3 == i7) {
                    Locale locale3 = Locale.ENGLISH;
                    kdbVar.g = ((i6 > 0 ? str2 : "") + bm.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    kdbVar.g = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i6 > 0 ? str2 : "") + bm.p0(i6, 0), Float.valueOf(abs3), "%");
                }
            }
            kdbVar.h = i6 >= 0;
            TL_stats.TL_statsPercentValue tL_statsPercentValue = tL_broadcastStats.enabled_notifications;
            float f = (float) ((tL_statsPercentValue.part / tL_statsPercentValue.total) * 100.0d);
            kdbVar.m = wi6.M0(2131751099, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale4 = Locale.ENGLISH;
                kdbVar.n = xr1.q(i8, "%");
            } else {
                kdbVar.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            pdbVar = this;
            pdbVar.f = kdbVar;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            pdbVar.f0 = tL_statsDateRangeDays.max_date * 1000;
            pdbVar.g0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = pdbVar.v0;
            arrayList3.clear();
            ArrayList arrayList4 = new ArrayList();
            ArrayList<TL_stats.PostInteractionCounters> arrayList5 = tL_broadcastStats.recent_posts_interactions;
            int size = arrayList5.size();
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                TL_stats.PostInteractionCounters postInteractionCounters = arrayList5.get(i11);
                int i12 = i11 + 1;
                ArrayList<TL_stats.PostInteractionCounters> arrayList6 = arrayList5;
                TL_stats.PostInteractionCounters postInteractionCounters2 = postInteractionCounters;
                int i13 = size;
                mdb mdbVar = new mdb();
                mdbVar.a = postInteractionCounters2;
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersMessage) {
                    arrayList3.add(mdbVar);
                    str3 = str4;
                    pdbVar.t0.put(mdbVar.b(), i9);
                    i9++;
                } else {
                    str3 = str4;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(mdbVar.b()));
                    pdbVar.x0.add(mdbVar);
                    pdbVar.u0.put(mdbVar.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str4 = str3;
            }
            str = str4;
            bm.g3(new icb(pdbVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((mdb) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                en7 messagesStorage = pdbVar.getMessagesStorage();
                long j = -pdbVar.b;
                int i14 = pdbVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new pl7(messagesStorage, s5c.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, j, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            final Object[] objArr = 0 == true ? 1 : 0;
            bm.g3(new Runnable(pdbVar) { // from class: jcb
                public final /* synthetic */ pdb b;

                {
                    this.b = pdbVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr;
                    bdb[] bdbVarArr2 = bdbVarArr;
                    pdb pdbVar2 = this.b;
                    pdbVar2.getClass();
                    switch (b2) {
                        case 0:
                            pdbVar2.r = bdbVarArr2[0];
                            pdbVar2.h = bdbVarArr2[1];
                            pdbVar2.e = bdbVarArr2[2];
                            pdbVar2.n = bdbVarArr2[3];
                            pdbVar2.d = bdbVarArr2[4];
                            pdbVar2.s = bdbVarArr2[5];
                            pdbVar2.w = bdbVarArr2[6];
                            pdbVar2.x = bdbVarArr2[7];
                            pdbVar2.y = bdbVarArr2[8];
                            pdbVar2.E = bdbVarArr2[9];
                            pdbVar2.F = bdbVarArr2[10];
                            pdbVar2.G = bdbVarArr2[11];
                            pdbVar2.h0(bdbVarArr2);
                            break;
                        default:
                            pdbVar2.d = bdbVarArr2[0];
                            pdbVar2.I = bdbVarArr2[1];
                            pdbVar2.J = bdbVarArr2[2];
                            pdbVar2.K = bdbVarArr2[3];
                            pdbVar2.L = bdbVarArr2[4];
                            pdbVar2.M = bdbVarArr2[5];
                            pdbVar2.e = bdbVarArr2[6];
                            pdbVar2.N = bdbVarArr2[7];
                            pdbVar2.h0(bdbVarArr2);
                            break;
                    }
                }
            });
        } else {
            pdbVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            bdb g0 = g0(tL_megagroupStats.growth_graph, wi6.M0(2131749047, "GrowthChartTitle"), r10, r10);
            bdb g02 = g0(tL_megagroupStats.members_graph, wi6.M0(2131749099, "GroupMembersChartTitle"), r10, r10);
            bdb g03 = g0(tL_megagroupStats.new_members_by_source_graph, wi6.M0(2131747933, "NewMembersBySourceChartTitle"), 2, r10);
            bdb g04 = g0(tL_megagroupStats.languages_graph, wi6.M0(2131748287, "MembersLanguageChartTitle"), 4, true);
            bdb g05 = g0(tL_megagroupStats.messages_graph, wi6.M0(2131748124, "MessagesChartTitle"), 2, r10);
            bdb g06 = g0(tL_megagroupStats.actions_graph, wi6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            bdb g07 = g0(tL_megagroupStats.top_hours_graph, wi6.M0(2131743509, str), r10, r10);
            bdb g08 = g0(tL_megagroupStats.weekdays_graph, wi6.M0(2131743510, "TopDaysOfWeekChartTitle"), 4, r10);
            final bdb[] bdbVarArr2 = new bdb[8];
            bdbVarArr2[r10] = g0;
            bdbVarArr2[1] = g02;
            bdbVarArr2[2] = g03;
            bdbVarArr2[3] = g04;
            bdbVarArr2[4] = g05;
            bdbVarArr2[5] = g06;
            bdbVarArr2[6] = g07;
            bdbVarArr2[7] = g08;
            bdb bdbVar2 = bdbVarArr2[6];
            if (bdbVar2 != null) {
                bdbVar2.n = true;
            }
            bdb bdbVar3 = bdbVarArr2[7];
            if (bdbVar3 != null) {
                bdbVar3.o = true;
            }
            ldb ldbVar = new ldb();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev4 = tL_megagroupStats.members;
            double d7 = tL_statsAbsValueAndPrev4.current;
            double d8 = tL_statsAbsValueAndPrev4.previous;
            int i15 = (int) (d7 - d8);
            float abs4 = d8 == 0.0d ? 0.0f : Math.abs((i15 / ((float) d8)) * 100.0f);
            ldbVar.a = wi6.M0(2131748286, "MembersOverviewTitle");
            ldbVar.b = bm.p0((int) tL_megagroupStats.members.current, 0);
            if (i15 == 0 || abs4 == 0.0f) {
                ldbVar.c = "";
            } else {
                int i16 = (int) abs4;
                if (abs4 == i16) {
                    Locale locale5 = Locale.ENGLISH;
                    ldbVar.c = ((i15 > 0 ? str2 : "") + bm.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    ldbVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i15 > 0 ? str2 : "") + bm.p0(i15, 0), Float.valueOf(abs4), "%");
                }
            }
            ldbVar.d = i15 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev5 = tL_megagroupStats.viewers;
            double d9 = tL_statsAbsValueAndPrev5.current;
            double d10 = tL_statsAbsValueAndPrev5.previous;
            int i17 = (int) (d9 - d10);
            float abs5 = d10 == 0.0d ? 0.0f : Math.abs((i17 / ((float) d10)) * 100.0f);
            ldbVar.i = wi6.M0(2131743006, "ViewingMembers");
            ldbVar.j = bm.p0((int) tL_megagroupStats.viewers.current, 0);
            if (i17 == 0 || abs5 == 0.0f) {
                ldbVar.k = "";
            } else {
                Locale locale6 = Locale.ENGLISH;
                ldbVar.k = (i17 > 0 ? str2 : "") + bm.p0(i17, 0);
            }
            ldbVar.l = i17 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev6 = tL_megagroupStats.posters;
            double d11 = tL_statsAbsValueAndPrev6.current;
            double d12 = tL_statsAbsValueAndPrev6.previous;
            int i18 = (int) (d11 - d12);
            float abs6 = d12 == 0.0d ? 0.0f : Math.abs((i18 / ((float) d12)) * 100.0f);
            ldbVar.m = wi6.M0(2131746661, "PostingMembers");
            ldbVar.n = bm.p0((int) tL_megagroupStats.posters.current, 0);
            if (i18 == 0 || abs6 == 0.0f) {
                ldbVar.o = "";
            } else {
                Locale locale7 = Locale.ENGLISH;
                ldbVar.o = (i18 > 0 ? str2 : "") + bm.p0(i18, 0);
            }
            ldbVar.p = i18 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev7 = tL_megagroupStats.messages;
            double d13 = tL_statsAbsValueAndPrev7.current;
            double d14 = tL_statsAbsValueAndPrev7.previous;
            int i19 = (int) (d13 - d14);
            float abs7 = d14 == 0.0d ? 0.0f : Math.abs((i19 / ((float) d14)) * 100.0f);
            ldbVar.e = wi6.M0(2131748115, "MessagesOverview");
            ldbVar.f = bm.p0((int) tL_megagroupStats.messages.current, 0);
            if (i19 == 0 || abs7 == 0.0f) {
                ldbVar.g = "";
            } else {
                Locale locale8 = Locale.ENGLISH;
                ldbVar.g = (i19 > 0 ? str2 : "") + bm.p0(i19, 0);
            }
            ldbVar.h = i19 >= 0;
            pdbVar.H = ldbVar;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            pdbVar.f0 = tL_statsDateRangeDays2.max_date * 1000;
            pdbVar.g0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = pdbVar.O;
                    arrayList2 = pdbVar.P;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    idb idbVar = new idb();
                    idbVar.a = idb.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(wi6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(wi6.a0("CharactersPerMessage", null, 2131752210, wi6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
                    }
                    idbVar.b = sb.toString();
                    int i22 = i;
                    if (arrayList2.size() < i22) {
                        arrayList2.add(idbVar);
                    }
                    arrayList.add(idbVar);
                    i20++;
                    i = i22;
                }
                if (arrayList.size() - arrayList2.size() < 2) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopAdmin> arrayList9 = tL_megagroupStats.top_admins;
            if (arrayList9 != null && !arrayList9.isEmpty()) {
                for (int i23 = 0; i23 < tL_megagroupStats.top_admins.size(); i23++) {
                    TL_stats.TL_statsGroupTopAdmin tL_statsGroupTopAdmin = tL_megagroupStats.top_admins.get(i23);
                    ArrayList<TLRPC.User> arrayList10 = tL_megagroupStats.users;
                    idb idbVar2 = new idb();
                    idbVar2.a = idb.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(wi6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(wi6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(wi6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    idbVar2.b = sb2.toString();
                    pdbVar.R.add(idbVar2);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    idb idbVar3 = new idb();
                    idbVar3.a = idb.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        idbVar3.b = wi6.G(i26, "Invitations", new Object[0]);
                    } else {
                        idbVar3.b = "";
                    }
                    pdbVar.Q.add(idbVar3);
                }
            }
            final byte b2 = 1;
            bm.g3(new Runnable(pdbVar) { // from class: jcb
                public final /* synthetic */ pdb b;

                {
                    this.b = pdbVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    bdb[] bdbVarArr22 = bdbVarArr2;
                    pdb pdbVar2 = this.b;
                    pdbVar2.getClass();
                    switch (b22) {
                        case 0:
                            pdbVar2.r = bdbVarArr22[0];
                            pdbVar2.h = bdbVarArr22[1];
                            pdbVar2.e = bdbVarArr22[2];
                            pdbVar2.n = bdbVarArr22[3];
                            pdbVar2.d = bdbVarArr22[4];
                            pdbVar2.s = bdbVarArr22[5];
                            pdbVar2.w = bdbVarArr22[6];
                            pdbVar2.x = bdbVarArr22[7];
                            pdbVar2.y = bdbVarArr22[8];
                            pdbVar2.E = bdbVarArr22[9];
                            pdbVar2.F = bdbVarArr22[10];
                            pdbVar2.G = bdbVarArr22[11];
                            pdbVar2.h0(bdbVarArr22);
                            break;
                        default:
                            pdbVar2.d = bdbVarArr22[0];
                            pdbVar2.I = bdbVarArr22[1];
                            pdbVar2.J = bdbVarArr22[2];
                            pdbVar2.K = bdbVarArr22[3];
                            pdbVar2.L = bdbVarArr22[4];
                            pdbVar2.M = bdbVarArr22[5];
                            pdbVar2.e = bdbVarArr22[6];
                            pdbVar2.N = bdbVarArr22[7];
                            pdbVar2.h0(bdbVarArr22);
                            break;
                    }
                }
            });
        }
    }

    public final void k0() {
        TLMethod_channels_getMessages tLMethod_channels_getMessages = new TLMethod_channels_getMessages();
        tLMethod_channels_getMessages.id = new ArrayList<>();
        ArrayList arrayList = this.v0;
        int size = arrayList.size();
        byte b = 0;
        int i = 0;
        for (int i2 = this.t0.get(this.s0); i2 < size; i2++) {
            if (((mdb) arrayList.get(i2)).b == null) {
                tLMethod_channels_getMessages.id.add(pk7.j1(((mdb) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tLMethod_channels_getMessages.channel = pk7.u1(this.currentAccount).h1(this.b);
        this.A0 = true;
        getConnectionsManager().sendRequest(tLMethod_channels_getMessages, new hcb(this, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        TLMethod_stats_getBroadcastStats tLMethod_stats_getBroadcastStats;
        if (this.o0) {
            return;
        }
        boolean z = this.c0;
        long j = this.b;
        if (z) {
            TLMethod_stats_getMegagroupStats tLMethod_stats_getMegagroupStats = new TLMethod_stats_getMegagroupStats();
            tLMethod_stats_getMegagroupStats.channel = pk7.u1(this.currentAccount).h1(j);
            tLMethod_stats_getBroadcastStats = tLMethod_stats_getMegagroupStats;
        } else {
            TLMethod_stats_getBroadcastStats tLMethod_stats_getBroadcastStats2 = new TLMethod_stats_getBroadcastStats();
            tLMethod_stats_getBroadcastStats2.channel = pk7.u1(this.currentAccount).h1(j);
            tLMethod_stats_getBroadcastStats = tLMethod_stats_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_stats_getBroadcastStats, new hcb(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void m0() {
        ArrayList arrayList = this.y0;
        arrayList.clear();
        ArrayList arrayList2 = this.x0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            mdb mdbVar = (mdb) obj;
            fc7 f = this.D0.f(mdbVar.b());
            if (f != null) {
                mdbVar.b = f;
                arrayList.add(mdbVar);
            }
        }
        this.u0.clear();
        arrayList2.clear();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        xcd xcdVar = this.G0;
        if (xcdVar != null) {
            xcdVar.a();
            this.G0 = null;
        }
        xw7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        xcd xcdVar2 = new xcd(notificationCenter, this);
        xcdVar2.b(xw7.C);
        xcdVar2.b(xw7.V);
        xcdVar2.b(xw7.Y2);
        xcdVar2.b(xw7.F5);
        this.G0 = xcdVar2;
        yhb Q1 = getMessagesController().Q1();
        long j = this.b;
        rhb z = Q1.z(2, -1, -j, true);
        this.D0 = z;
        if (z != null) {
            this.E0 = z.o();
        }
        if (this.a != null) {
            l0();
        } else {
            pk7.u1(this.currentAccount).g3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        xcd xcdVar = this.G0;
        if (xcdVar != null) {
            xcdVar.a();
            this.G0 = null;
        }
        de[] deVarArr = this.h0;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
            deVarArr[0] = null;
        }
        rhb rhbVar = this.D0;
        if (rhbVar != null) {
            rhbVar.z(this.E0);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            z92 z92Var = this.S;
            if (z92Var != null) {
                z92Var.i(p0c.v0(null, p0c.xj, false), p0c.v0(null, p0c.yj, false));
            }
            t0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void p0(View view) {
        if (view instanceof adb) {
            return;
        }
        if (!(view instanceof aoa) || this.T.h1()) {
            if (view instanceof zl1) {
                ((zl1) view).a();
                return;
            }
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof jp2) {
            jp2 jp2Var = (jp2) background;
            if ((jp2Var.a instanceof ColorDrawable) && jp2Var.b != null) {
                int v0 = p0c.v0(null, p0c.V6, false);
                if (this.H0 == null || this.I0 != v0) {
                    this.I0 = v0;
                    this.H0 = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                ((ColorDrawable) jp2Var.a).setColor(p0c.v0(null, p0c.U6, false));
                jp2Var.b.setColorFilter(this.H0);
                view.invalidate();
                return;
            }
        }
        jp2 jp2Var2 = new jp2(new ColorDrawable(p0c.v0(null, p0c.U6, false)), p0c.X0(org.telegram.messenger.a.b, R.drawable.greydivider, p0c.V6), 0, 0);
        jp2Var2.x = true;
        view.setBackground(jp2Var2);
    }

    public final void q0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            b65[] b65VarArr = this.r0;
            if (i2 >= b65VarArr.length) {
                return;
            }
            b65VarArr[i2].f(i2 == i, z);
            i2++;
        }
    }

    public final void r0(boolean z, float f) {
        for (int i = 0; i < this.r0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            b65 b65Var = this.r0[i];
            b65Var.K = max;
            b65Var.J = z;
            b65Var.invalidate();
        }
        this.p0.invalidate();
    }

    public final void s0() {
        ArrayList arrayList = this.z0;
        arrayList.clear();
        arrayList.addAll(this.w0);
        arrayList.addAll(this.y0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$-CC.comparingLong(new zh((byte) 4))));
    }

    public final void t0() {
        pcb pcbVar;
        pcb pcbVar2;
        pcb pcbVar3;
        pcb pcbVar4;
        pcb pcbVar5 = this.T;
        if (pcbVar5 != null) {
            int childCount = pcbVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                pcbVar = this.T;
                if (i2 >= childCount) {
                    break;
                }
                p0(pcbVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = pcbVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                pcbVar2 = this.T;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                p0(pcbVar2.Z(i3));
                i3++;
            }
            int cachedChildCount = pcbVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                pcbVar3 = this.T;
                if (i4 >= cachedChildCount) {
                    break;
                }
                p0(pcbVar3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = pcbVar3.getAttachedScrapChildCount();
            while (true) {
                pcbVar4 = this.T;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                p0(pcbVar4.R(i));
                i++;
            }
            pcbVar4.getRecycledViewPool().a();
        }
        wg0 wg0Var = this.a0;
        if (wg0Var != null) {
            wg0Var.b = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u0() {
        boolean z;
        float f;
        if (this.l0 == null || this.m0 == null) {
            return;
        }
        sk1 sk1Var = this.k0;
        if (sk1Var != null && sk1Var.getParent() == this.i0) {
            sk1 sk1Var2 = this.k0;
            if (sk1Var2.getVisibility() == 0 && sk1Var2.Y0.getVisibility() != 0) {
                z = true;
                if (z) {
                    f = 0.0f;
                } else {
                    float x = this.k0.getX();
                    float width = this.k0.getWidth();
                    f = width > 0.0f ? Math.max(0.0f, Math.min(this.i0.getWidth(), x + width) - Math.max(0.0f, x)) / width : 0.0f;
                    this.m0.setTranslationX(this.i0.getX() + x);
                    this.m0.setTranslationY(this.k0.getY() + this.i0.getY());
                }
                this.m0.setVisibility((z || f <= 0.0f) ? 4 : 0);
                mn0 mn0Var = this.n0;
                this.l0.setTranslationY((-(1.0f - ((mn0Var != null ? mn0Var.e : 0.0f) * f))) * bm.M(44.0f));
            }
        }
        z = false;
        if (z) {
        }
        this.m0.setVisibility((z || f <= 0.0f) ? 4 : 0);
        mn0 mn0Var2 = this.n0;
        this.l0.setTranslationY((-(1.0f - ((mn0Var2 != null ? mn0Var2.e : 0.0f) * f))) * bm.M(44.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
