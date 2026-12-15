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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pbb extends e implements kv7 {
    public boolean A0;
    public boolean B0;
    public cbb C0;
    public rfb D0;
    public bbb E;
    public int E0;
    public bbb F;
    public final xta F0;
    public bbb G;
    public f9d G0;
    public lbb H;
    public PorterDuffColorFilter H0;
    public bbb I;
    public int I0;
    public bbb J;
    public bbb K;
    public bbb L;
    public bbb M;
    public bbb N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public aa2 S;
    public pab T;
    public lb6 U;
    public final ir V;
    public db9 W;
    public uab X;
    public qab Y;
    public obb Z;
    public TLRPC.ChatFull a;
    public wg0 a0;
    public final long b;
    public LinearLayout b0;
    public boolean c;
    public final boolean c0;
    public bbb d;
    public final boolean d0;
    public bbb e;
    public final boolean e0;
    public kbb f;
    public long f0;
    public long g0;
    public bbb h;
    public final de[] h0;
    public nab i0;
    public fi1 j0;
    public vk1 k0;
    public View l0;
    public FrameLayout m0;
    public bbb n;
    public on0 n0;
    public final boolean o0;
    public yp6 p0;
    public FrameLayout q0;
    public bbb r;
    public n55[] r0;
    public bbb s;
    public int s0;
    public final SparseIntArray t0;
    public final SparseIntArray u0;
    public final ArrayList v0;
    public bbb w;
    public final ArrayList w0;
    public bbb x;
    public final ArrayList x0;
    public bbb y;
    public final ArrayList y0;
    public final ArrayList z0;

    public pbb(Bundle bundle) {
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
        this.F0 = new xta((Object) this, (byte) 2);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.c0 = bundle.getBoolean("is_megagroup", false);
        this.d0 = bundle.getBoolean("start_from_boosts", false);
        this.e0 = bundle.getBoolean("start_from_monetization", false);
        this.o0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().N0(j);
    }

    public static e f0(TLRPC.Chat chat, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        bundle.putBoolean("is_megagroup", chat.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        TLRPC.ChatFull N0 = ij7.s1(wkc.t0).N0(chat.id);
        return (N0 == null || !(N0.can_view_stats || N0.can_view_stars_revenue)) ? new up0(-chat.id) : new pbb(bundle);
    }

    public static am1 g0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new am1(jSONObject);
        }
        if (i == 1) {
            return new ps3(jSONObject);
        }
        if (i == 2) {
            sza szaVar = new sza(jSONObject);
            int length = ((zl1) szaVar.d.get(0)).a.length;
            int size = szaVar.d.size();
            szaVar.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = szaVar.l;
                if (i2 >= length) {
                    szaVar.m = new vt4(jArr);
                    return szaVar;
                }
                jArr[i2] = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    long[] jArr2 = szaVar.l;
                    jArr2[i2] = jArr2[i2] + ((zl1) szaVar.d.get(i3)).a[i2];
                }
                i2++;
            }
        } else {
            if (i != 4) {
                return null;
            }
            wza wzaVar = new wza(jSONObject);
            if (z) {
                long[] jArr3 = new long[wzaVar.d.size()];
                int[] iArr = new int[wzaVar.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < wzaVar.d.size(); i4++) {
                    int length2 = wzaVar.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((zl1) wzaVar.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < wzaVar.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > wzaVar.a.length / 2.0f) {
                        arrayList.add((zl1) wzaVar.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    wzaVar.d.remove((zl1) obj);
                }
            }
            int length3 = ((zl1) wzaVar.d.get(0)).a.length;
            int size3 = wzaVar.d.size();
            wzaVar.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = wzaVar.l;
                if (i8 >= length3) {
                    new vt4(jArr4);
                    return wzaVar;
                }
                jArr4[i8] = 0;
                for (int i9 = 0; i9 < size3; i9++) {
                    long[] jArr5 = wzaVar.l;
                    jArr5[i8] = jArr5[i8] + ((zl1) wzaVar.d.get(i9)).a[i8];
                }
                i8++;
            }
        }
    }

    public static bbb h0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        bbb bbbVar = new bbb(str, i);
        bbbVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                am1 g0 = g0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                bbbVar.d = g0;
                if (g0 != null) {
                    g0.h = statsGraph.rate;
                }
                bbbVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (g0 == null || (jArr2 = g0.a) == null || jArr2.length < 2) {
                    bbbVar.l = true;
                }
                if (i == 4 && g0 != null && (jArr = g0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    bbbVar.e = new wza(g0, j);
                    bbbVar.c = j;
                    return bbbVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            bbbVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return bbbVar;
    }

    public static void o0(bbb bbbVar, ArrayList arrayList, yyb yybVar) {
        am1 am1Var;
        if (bbbVar == null || (am1Var = bbbVar.d) == null) {
            return;
        }
        ArrayList arrayList2 = am1Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            zl1 zl1Var = (zl1) obj;
            int i2 = zl1Var.g;
            if (i2 >= 0) {
                if (!vxb.d1(i2)) {
                    vxb.y1(zl1Var.g, vxb.I == vxb.J ? zl1Var.i : zl1Var.h, false);
                    vxb.Zl[zl1Var.g] = zl1Var.h;
                }
                arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, yybVar, zl1Var.g));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.j7));
        hashSet.add(Integer.valueOf(vxb.p6));
        hashSet.add(Integer.valueOf(vxb.o6));
        hashSet.add(Integer.valueOf(vxb.g6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.ak));
        hashSet.add(Integer.valueOf(vxb.r6));
        hashSet.add(Integer.valueOf(vxb.V6));
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.b5));
        hashSet.add(Integer.valueOf(vxb.Mj));
        hashSet.add(Integer.valueOf(vxb.Lj));
        hashSet.add(Integer.valueOf(vxb.Kj));
        hashSet.add(Integer.valueOf(vxb.Jj));
        hashSet.add(Integer.valueOf(vxb.Ij));
        hashSet.add(Integer.valueOf(vxb.Hj));
        hashSet.add(Integer.valueOf(vxb.d5));
        hashSet.add(Integer.valueOf(vxb.u6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        pbb pbbVar = this;
        byte b = 1;
        pbbVar.setHasOwnBackground(true);
        pbbVar.a0 = new wg0((rxb) null);
        ij7 s1 = ij7.s1(pbbVar.currentAccount);
        long j = pbbVar.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = ij7.s1(pbbVar.currentAccount).N0(j);
        boolean z = N0 != null && N0.can_view_stats;
        boolean R = bf2.R(M0);
        boolean z2 = N0 != null && (N0.can_view_revenue || N0.can_view_stars_revenue);
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(n55.c(context, pbbVar.resourceProvider, m55.K, 2131744452));
        }
        arrayList.add(n55.c(context, pbbVar.resourceProvider, m55.Q, 2131753150));
        if (z2) {
            arrayList.add(n55.c(context, pbbVar.resourceProvider, m55.R, 2131748118));
        }
        pbbVar.r0 = (n55[]) arrayList.toArray(new n55[0]);
        yp6 yp6Var = new yp6(context, pbbVar.resourceProvider);
        pbbVar.p0 = yp6Var;
        yp6Var.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        pbbVar.p0.setMaxWidth(bm.M(344.0f));
        pbbVar.p0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        pbbVar.q0 = frameLayout2;
        frameLayout2.setOnClickListener(new f20(b));
        pbbVar.q0.addView(pbbVar.p0, x2f.e(-1, 72, 81));
        pbbVar.q0.setClipToPadding(false);
        int i2 = 0;
        while (true) {
            n55[] n55VarArr = pbbVar.r0;
            if (i2 >= n55VarArr.length) {
                break;
            }
            n55 n55Var = n55VarArr[i2];
            n55Var.setOnClickListener(new w0(pbbVar, i2, (byte) 28));
            pbbVar.p0.addView(pbbVar.r0[i2]);
            pbbVar.p0.j(n55Var, true, false);
            i2++;
        }
        pbbVar.i0 = new nab(pbbVar, pbbVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            fi1 fi1Var = new fi1(pbbVar, -j, pbbVar.getResourceProvider());
            pbbVar.j0 = fi1Var;
            fi1Var.G.setCaptureSectionsDecoratorAllowed(true);
            pbbVar.glassEngine.b(pbbVar.j0.G);
        }
        if (z2) {
            frameLayout = frameLayout3;
            i = -1;
            vk1 vk1Var = new vk1(pbbVar.getParentActivity(), pbbVar, pbbVar.currentAccount, -j, pbbVar.getResourceProvider(), pbbVar.glassEngine, bf2.V(M0) && N0.can_view_revenue, N0.can_view_stars_revenue);
            pbbVar = pbbVar;
            pbbVar.k0 = vk1Var;
            vk1Var.X0.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z3 = z;
        FrameLayout frameLayout4 = frameLayout;
        pbbVar.i0.setAdapter(new oab(pbbVar, z3, R, z2, frameLayout4));
        boolean z4 = pbbVar.o0;
        boolean z5 = R && !z4;
        pbbVar.c = z5;
        if (z5) {
            if (pbbVar.d0) {
                pbbVar.i0.setPosition(z3 ? 1 : 0);
            } else if (pbbVar.e0) {
                pbbVar.i0.setPosition(((z4 || !R) ? 0 : 1) + (z3 ? 1 : 0));
            }
        }
        pbbVar.q0(pbbVar.i0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(pbbVar.getParentActivity());
        frameLayout5.addView(pbbVar.i0, x2f.g());
        View view = new View(context);
        pbbVar.l0 = view;
        frameLayout5.addView(view, x2f.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        pbbVar.m0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(pbbVar.m0, x2f.g());
        frameLayout5.addView(pbbVar.simpleActionBar);
        if (pbbVar.c) {
            pbbVar.setBulletinDelegate(new zz((byte) 13));
            pbbVar.q0.setBackground(pbbVar.getBaseSimpleGlass().d(pbbVar.q0));
            frameLayout5.addView(pbbVar.q0, x2f.e(i, -2, 80));
        }
        pbbVar.fragmentView = frameLayout5;
        pab pabVar = new pab(pbbVar, context);
        pbbVar.T = pabVar;
        pabVar.setCaptureSectionsDecoratorAllowed(true);
        pbbVar.T.setSections(true);
        pbbVar.T.setClipToPadding(false);
        pbbVar.glassEngine.b(pbbVar.T);
        pbbVar.T.y1();
        LinearLayout linearLayout = new LinearLayout(context);
        pbbVar.b0 = linearLayout;
        linearLayout.setOrientation(1);
        db9 db9Var = new db9(context);
        pbbVar.W = db9Var;
        db9Var.setAutoRepeat(true);
        pbbVar.W.f(R.raw.statistic_preload, ov7.E1, ov7.E1, null);
        pbbVar.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i3 = vxb.xj;
        xyb.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        textView.setText(fi6.M0(2131748495, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i4 = vxb.yj;
        xyb.X(textView2, i4, null);
        textView2.setTag(Integer.valueOf(i4));
        textView2.setText(fi6.M0(2131748494, null));
        textView2.setGravity(1);
        pbbVar.b0.addView(pbbVar.W, x2f.t(ov7.E1, ov7.E1, 1, 0, 0, 0, 20));
        pbbVar.b0.addView(textView, x2f.t(-2, -2, 1, 0, 0, 0, 10));
        pbbVar.b0.addView(textView2, x2f.r(-2, -2, 1));
        frameLayout4.addView(pbbVar.b0, x2f.d(ov7.O3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        uab uabVar = pbbVar.X;
        if (uabVar == null) {
            uabVar = new uab(pbbVar);
            pbbVar.X = uabVar;
        }
        pbbVar.T.setAdapter(uabVar);
        lb6 lb6Var = new lb6();
        pbbVar.U = lb6Var;
        pbbVar.T.setLayoutManager(lb6Var);
        pbbVar.Y = new qab();
        pbbVar.T.setItemAnimator(null);
        byte b2 = 2;
        pbbVar.T.k(new k8b(pbbVar, b2));
        byte b3 = 16;
        pbbVar.T.setOnItemClickListener(new dc9(pbbVar, b3));
        pbbVar.T.setOnItemLongClickListener(new mab(pbbVar));
        frameLayout4.addView(pbbVar.T);
        pbbVar.S = new aa2(context, null, false, null);
        TLRPC.Chat M02 = pbbVar.getMessagesController().M0(Long.valueOf(j));
        pbbVar.S.setChatAvatar(M02);
        pbbVar.simpleActionBar.setBackButtonDrawable(new pe0(false));
        pbbVar.simpleActionBar.setTitle(M02 == null ? "" : M02.title);
        pbbVar.simpleActionBar.setActionBarMenuOnItemClick(new lw8(pbbVar, b3));
        pbbVar.S.i(vxb.v0(null, i3, false), vxb.v0(null, i4, false));
        boolean z6 = pbbVar.B0;
        xta xtaVar = pbbVar.F0;
        if (z6) {
            pbbVar.b0.setAlpha(0.0f);
            bm.g3(xtaVar, 500L);
            pbbVar.b0.setVisibility(0);
            pbbVar.T.setVisibility(8);
        } else {
            bm.r(xtaVar);
            pbbVar.b0.setVisibility(8);
            pbbVar.T.setVisibility(0);
        }
        rm0 c = pbbVar.getBaseSimpleGlass().c.c(pbbVar.p0, g4e.g(pbbVar.resourceProvider), false);
        zs8.s(c, bm.M(28.0f), 7.666f);
        pbbVar.p0.setBackground(c);
        pbbVar.glassEngine.c(pbbVar.i0);
        oh0 baseSimpleGlass = pbbVar.getBaseSimpleGlass();
        nab nabVar = pbbVar.i0;
        yua yuaVar = pbbVar.simpleActionBar;
        rxb rxbVar = pbbVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = nabVar;
        baseSimpleGlass.a.c(nabVar);
        baseSimpleGlass.l(frameLayout5, yuaVar, rxbVar);
        pbbVar.n0 = new on0(0, new mab(pbbVar), f73.h, 380L, false);
        vk1 vk1Var2 = pbbVar.k0;
        if (vk1Var2 != null) {
            oh0 baseSimpleGlass2 = pbbVar.getBaseSimpleGlass();
            View view2 = vk1Var2.a1.e;
            rm0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(g4e.l(vk1Var2.n0));
            c2.r(bm.M(9.66f));
            c2.s(bm.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = pbbVar.k0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            bm.E2(transactionTabs);
            pbbVar.m0.addView(transactionTabs, layoutParams);
            pbbVar.k0.setTabsPinnedChangedListener(new u8b(pbbVar, b2));
            pbbVar.n0.a(pbbVar.k0.f0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new nd(pbbVar, (byte) 9));
        pbbVar.getBaseSimpleGlass().p = new fk3(pbbVar, frameLayout5, new fe(frameLayout5, b2), b);
        pbbVar.getBaseSimpleGlass().o = null;
        pbbVar.simpleActionBar.setBackground(null);
        pbbVar.l0.setBackground(pbbVar.getBaseSimpleGlass().b(pbbVar.l0));
        bm.E2(pbbVar.S.e);
        frameLayout5.addView(pbbVar.S.e, x2f.e(42, 42, 53));
        pbbVar.e0();
        pbbVar.fragmentView.setBackgroundColor(pbbVar.getThemedColor(vxb.U6));
        pbbVar.C0 = new cbb(pbbVar.X, pbbVar.U);
        return pbbVar.fragmentView;
    }

    public final void d0() {
        obb obbVar = this.Z;
        if (obbVar != null) {
            obbVar.b = true;
        }
        int childCount = this.T.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.T.getChildAt(i);
            if (childAt instanceof abb) {
                ((abb) childAt).b.u0.d(false, true);
            }
        }
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        int i3 = 0;
        if (i == ov7.C5) {
            if (((rfb) objArr[0]) == this.D0) {
                n0();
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
        if (i == ov7.Y2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                e eVar = fragmentStack.size() >= 2 ? (e) ds1.p(2, fragmentStack) : null;
                if (eVar instanceof fb2) {
                    ((ActionBarLayout) getParentLayout()).b0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                e eVar2 = fragmentStack2.size() >= 2 ? (e) ds1.p(2, fragmentStack2) : null;
                if (!booleanValue) {
                    finishFragment();
                    if (eVar2 instanceof ProfileActivity) {
                        ho0.f(eVar2, chat, false);
                        return;
                    }
                    return;
                }
                e eVar3 = fragmentStack2.size() >= 3 ? (e) ds1.p(3, fragmentStack2) : null;
                if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) getParentLayout()).b0(eVar2, false);
                }
                finishFragment();
                if (eVar3 instanceof gw1) {
                    ho0.f(eVar3, chat, true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != ov7.C) {
            if (i == ov7.V) {
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
                if (chatFull.id == this.b && this.a == null) {
                    this.a = chatFull;
                    m0();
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
                xa7 xa7Var = (xa7) arrayList2.get(i4);
                int i5 = this.t0.get(xa7Var.f1(), -1);
                if (i5 >= 0 && ((mbb) arrayList.get(i5)).b() == xa7Var.f1()) {
                    if (xa7Var.Z) {
                        arrayList3.add((mbb) arrayList.get(i5));
                    } else {
                        ((mbb) arrayList.get(i5)).b = xa7Var;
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
                mbb mbbVar = (mbb) arrayList.get(i3);
                if (mbbVar.b == null) {
                    this.s0 = mbbVar.b();
                    break;
                } else {
                    arrayList4.add(mbbVar);
                    i3++;
                }
            }
            if (arrayList4.size() < 20) {
                l0();
            }
            s0();
            if (this.X != null) {
                this.T.setItemAnimator(null);
                this.C0.e();
            }
        }
    }

    public final void e0() {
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
        bm.y3(this.S.e, 0, ((a.getCurrentActionBarHeight() - bm.M(42.0f)) / 2) + this.mSystemInsets.b, bm.M(6.0f), 0);
        this.q0.setPadding(0, 0, 0, this.mSystemInsets.d);
        pab pabVar = this.T;
        if (pabVar != null) {
            sw5 sw5Var = this.mSystemInsets;
            oh0.i(pabVar, sw5Var.b, sw5Var.d, currentActionBarHeight, M2);
        }
        fi1 fi1Var = this.j0;
        if (fi1Var != null) {
            ag9 ag9Var = fi1Var.G;
            sw5 sw5Var2 = this.mSystemInsets;
            oh0.i(ag9Var, sw5Var2.b, sw5Var2.d, currentActionBarHeight, M2);
        }
        vk1 vk1Var = this.k0;
        if (vk1Var != null) {
            sw5 sw5Var3 = this.mSystemInsets;
            int i = sw5Var3.b;
            int i2 = sw5Var3.d;
            vk1Var.U0 = i;
            vk1Var.V0 = i2;
            vk1Var.W0 = M2;
            int z = o40.z(48.0f, i, -bm.M(8.0f));
            int z2 = o40.z(48.0f, i2, -bm.M(8.0f));
            pjc pjcVar = vk1Var.X0;
            bm.y3(pjcVar, 0, z, 0, z2);
            pjcVar.setPadding(pjcVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i) - z, pjcVar.getPaddingRight(), (i2 + M2) - z2);
            vk1Var.A(-z, -z2);
            vk1Var.C();
            vk1Var.requestLayout();
            vk1Var.invalidate();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        b20 b20Var = new b20(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new zyb(this.T, 0, new Class[]{cm1.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.d5));
        if (this.c0) {
            while (i < 6) {
                o0(i == 0 ? this.d : i == 1 ? this.I : i == 2 ? this.J : i == 3 ? this.K : i == 4 ? this.L : this.M, arrayList, b20Var);
                i++;
            }
        } else {
            while (i < 12) {
                o0(i == 0 ? this.d : i == 1 ? this.h : i == 2 ? this.n : i == 3 ? this.r : i == 4 ? this.s : i == 5 ? this.w : i == 6 ? this.y : i == 7 ? this.e : i == 8 ? this.x : i == 9 ? this.E : i == 10 ? this.F : this.G, arrayList, b20Var);
                i++;
            }
        }
        return arrayList;
    }

    public final void i0(bbb[] bbbVarArr) {
        uab uabVar = this.X;
        if (uabVar != null) {
            uabVar.E();
            this.T.setItemAnimator(null);
            this.X.f();
        }
        this.B0 = false;
        LinearLayout linearLayout = this.b0;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        bm.r(this.F0);
        this.b0.animate().alpha(0.0f).setDuration(230L).setListener(new w09((Object) this, (byte) 29));
        this.T.setVisibility(0);
        this.T.setAlpha(0.0f);
        this.T.animate().alpha(1.0f).setDuration(230L).start();
        for (bbb bbbVar : bbbVarArr) {
            if (bbbVar != null && bbbVar.d == null && bbbVar.f != null) {
                bbbVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new eq1(this, bbbVar, (byte) 1));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return hp2.h(vxb.v0(null, vxb.X5, false)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        nab nabVar;
        if (motionEvent != null && this.k0 != null && (nabVar = this.i0) != null) {
            View currentView = nabVar.getCurrentView();
            vk1 vk1Var = this.k0;
            if (currentView == vk1Var && vk1Var.H((motionEvent.getX() - this.i0.getX()) - this.k0.getX(), (motionEvent.getY() - this.i0.getY()) - this.k0.getY())) {
                return false;
            }
        }
        nab nabVar2 = this.i0;
        if (nabVar2 == null || (nabVar2.b == 0 && nabVar2.c == 1.0f)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void j0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        byte b = 1;
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new xa7(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().m1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        bm.f3(new jab(this, arrayList, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v94 */
    public final void k0(TLObject tLObject) {
        final pbb pbbVar;
        ?? r10;
        String str;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str3;
        int i = 10;
        if (tLObject instanceof TL_stats.TL_broadcastStats) {
            TL_stats.TL_broadcastStats tL_broadcastStats = (TL_stats.TL_broadcastStats) tLObject;
            final bbb[] bbbVarArr = {h0(tL_broadcastStats.iv_interactions_graph, fi6.M0(2131748994, "IVInteractionsChartTitle"), 1, false), h0(tL_broadcastStats.followers_graph, fi6.M0(2131750564, "FollowersChartTitle"), 0, false), h0(tL_broadcastStats.top_hours_graph, fi6.M0(2131743590, "TopHoursChartTitle"), 0, false), h0(tL_broadcastStats.interactions_graph, fi6.M0(2131743085, "ViewsAndSharesChartTitle"), 1, false), h0(tL_broadcastStats.growth_graph, fi6.M0(2131749096, "GrowthChartTitle"), 0, false), h0(tL_broadcastStats.views_by_source_graph, fi6.M0(2131743084, "ViewsBySourceChartTitle"), 2, false), h0(tL_broadcastStats.new_followers_by_source_graph, fi6.M0(2131747985, "NewFollowersBySourceChartTitle"), 2, false), h0(tL_broadcastStats.languages_graph, fi6.M0(2131748759, "LanguagesChartTitle"), 4, true), h0(tL_broadcastStats.mute_graph, fi6.M0(2131747562, "NotificationsChartTitle"), 0, false), h0(tL_broadcastStats.reactions_by_emotion_graph, fi6.M0(2131746027, "ReactionsByEmotionChartTitle"), 2, false), h0(tL_broadcastStats.story_interactions_graph, fi6.M0(2131744216, "StoryInteractionsChartTitle"), 1, false), h0(tL_broadcastStats.story_reactions_by_emotion_graph, fi6.M0(2131744061, "StoryReactionsByEmotionChartTitle"), 2, false)};
            bbb bbbVar = bbbVarArr[2];
            if (bbbVar != null) {
                bbbVar.n = true;
            }
            kbb kbbVar = new kbb();
            wha a = kbb.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            kbbVar.o = fi6.M0(2131746020, "ReactionsPerPost");
            kbbVar.p = (String) a.b;
            kbbVar.q = (String) a.e;
            kbbVar.r = ((Boolean) a.c).booleanValue();
            kbbVar.s = ((Boolean) a.d).booleanValue();
            wha a2 = kbb.a(tL_broadcastStats.reactions_per_story);
            kbbVar.t = fi6.M0(2131746019, "ReactionsPerStory");
            kbbVar.u = (String) a2.b;
            kbbVar.v = (String) a2.e;
            kbbVar.w = ((Boolean) a2.c).booleanValue();
            kbbVar.x = ((Boolean) a2.d).booleanValue();
            wha a3 = kbb.a(tL_broadcastStats.views_per_story);
            kbbVar.y = fi6.M0(2131743082, "ViewsPerStory");
            kbbVar.z = (String) a3.b;
            kbbVar.A = (String) a3.e;
            kbbVar.B = ((Boolean) a3.c).booleanValue();
            kbbVar.C = ((Boolean) a3.d).booleanValue();
            wha a4 = kbb.a(tL_broadcastStats.shares_per_story);
            kbbVar.D = fi6.M0(2131745031, "SharesPerStory");
            kbbVar.E = (String) a4.b;
            kbbVar.F = (String) a4.e;
            kbbVar.G = ((Boolean) a4.c).booleanValue();
            kbbVar.H = ((Boolean) a4.d).booleanValue();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev = tL_broadcastStats.followers;
            String str4 = "TopHoursChartTitle";
            double d = tL_statsAbsValueAndPrev.current;
            double d2 = tL_statsAbsValueAndPrev.previous;
            int i2 = (int) (d - d2);
            float abs = d2 == 0.0d ? 0.0f : Math.abs((i2 / ((float) d2)) * 100.0f);
            kbbVar.a = fi6.M0(2131750564, "FollowersChartTitle");
            kbbVar.b = bm.p0((int) tL_broadcastStats.followers.current, 0);
            if (i2 == 0 || abs == 0.0f) {
                kbbVar.c = "";
            } else {
                int i3 = (int) abs;
                if (abs == i3) {
                    Locale locale = Locale.ENGLISH;
                    kbbVar.c = ((i2 > 0 ? str2 : "") + bm.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    kbbVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i2 > 0 ? str2 : "") + bm.p0(i2, 0), Float.valueOf(abs), "%");
                }
            }
            kbbVar.d = i2 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev2 = tL_broadcastStats.shares_per_post;
            double d3 = tL_statsAbsValueAndPrev2.current;
            double d4 = tL_statsAbsValueAndPrev2.previous;
            int i4 = (int) (d3 - d4);
            float abs2 = d4 == 0.0d ? 0.0f : Math.abs((i4 / ((float) d4)) * 100.0f);
            kbbVar.i = fi6.M0(2131745032, "SharesPerPost");
            kbbVar.j = bm.p0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 == 0 || abs2 == 0.0f) {
                kbbVar.k = "";
            } else {
                int i5 = (int) abs2;
                if (abs2 == i5) {
                    Locale locale2 = Locale.ENGLISH;
                    kbbVar.k = ((i4 > 0 ? str2 : "") + bm.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    kbbVar.k = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i4 > 0 ? str2 : "") + bm.p0(i4, 0), Float.valueOf(abs2), "%");
                }
            }
            kbbVar.l = i4 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev3 = tL_broadcastStats.views_per_post;
            double d5 = tL_statsAbsValueAndPrev3.current;
            double d6 = tL_statsAbsValueAndPrev3.previous;
            int i6 = (int) (d5 - d6);
            float abs3 = d6 == 0.0d ? 0.0f : Math.abs((i6 / ((float) d6)) * 100.0f);
            kbbVar.e = fi6.M0(2131743083, "ViewsPerPost");
            kbbVar.f = bm.p0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 == 0 || abs3 == 0.0f) {
                kbbVar.g = "";
            } else {
                int i7 = (int) abs3;
                if (abs3 == i7) {
                    Locale locale3 = Locale.ENGLISH;
                    kbbVar.g = ((i6 > 0 ? str2 : "") + bm.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    kbbVar.g = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i6 > 0 ? str2 : "") + bm.p0(i6, 0), Float.valueOf(abs3), "%");
                }
            }
            kbbVar.h = i6 >= 0;
            TL_stats.TL_statsPercentValue tL_statsPercentValue = tL_broadcastStats.enabled_notifications;
            float f = (float) ((tL_statsPercentValue.part / tL_statsPercentValue.total) * 100.0d);
            kbbVar.m = fi6.M0(2131751102, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale4 = Locale.ENGLISH;
                kbbVar.n = ds1.q(i8, "%");
            } else {
                kbbVar.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            pbbVar = this;
            pbbVar.f = kbbVar;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            pbbVar.f0 = tL_statsDateRangeDays.max_date * 1000;
            pbbVar.g0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = pbbVar.v0;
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
                mbb mbbVar = new mbb();
                mbbVar.a = postInteractionCounters2;
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersMessage) {
                    arrayList3.add(mbbVar);
                    str3 = str4;
                    pbbVar.t0.put(mbbVar.b(), i9);
                    i9++;
                } else {
                    str3 = str4;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(mbbVar.b()));
                    pbbVar.x0.add(mbbVar);
                    pbbVar.u0.put(mbbVar.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str4 = str3;
            }
            str = str4;
            bm.f3(new jab(pbbVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((mbb) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                wl7 messagesStorage = pbbVar.getMessagesStorage();
                long j = -pbbVar.b;
                int i14 = pbbVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new tk7(messagesStorage, q2c.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, j, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            final Object[] objArr = 0 == true ? 1 : 0;
            bm.f3(new Runnable(pbbVar) { // from class: kab
                public final /* synthetic */ pbb b;

                {
                    this.b = pbbVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr;
                    bbb[] bbbVarArr2 = bbbVarArr;
                    pbb pbbVar2 = this.b;
                    pbbVar2.getClass();
                    switch (b2) {
                        case 0:
                            pbbVar2.r = bbbVarArr2[0];
                            pbbVar2.h = bbbVarArr2[1];
                            pbbVar2.e = bbbVarArr2[2];
                            pbbVar2.n = bbbVarArr2[3];
                            pbbVar2.d = bbbVarArr2[4];
                            pbbVar2.s = bbbVarArr2[5];
                            pbbVar2.w = bbbVarArr2[6];
                            pbbVar2.x = bbbVarArr2[7];
                            pbbVar2.y = bbbVarArr2[8];
                            pbbVar2.E = bbbVarArr2[9];
                            pbbVar2.F = bbbVarArr2[10];
                            pbbVar2.G = bbbVarArr2[11];
                            pbbVar2.i0(bbbVarArr2);
                            break;
                        default:
                            pbbVar2.d = bbbVarArr2[0];
                            pbbVar2.I = bbbVarArr2[1];
                            pbbVar2.J = bbbVarArr2[2];
                            pbbVar2.K = bbbVarArr2[3];
                            pbbVar2.L = bbbVarArr2[4];
                            pbbVar2.M = bbbVarArr2[5];
                            pbbVar2.e = bbbVarArr2[6];
                            pbbVar2.N = bbbVarArr2[7];
                            pbbVar2.i0(bbbVarArr2);
                            break;
                    }
                }
            });
        } else {
            pbbVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            bbb h0 = h0(tL_megagroupStats.growth_graph, fi6.M0(2131749096, "GrowthChartTitle"), r10, r10);
            bbb h02 = h0(tL_megagroupStats.members_graph, fi6.M0(2131749148, "GroupMembersChartTitle"), r10, r10);
            bbb h03 = h0(tL_megagroupStats.new_members_by_source_graph, fi6.M0(2131747982, "NewMembersBySourceChartTitle"), 2, r10);
            bbb h04 = h0(tL_megagroupStats.languages_graph, fi6.M0(2131748336, "MembersLanguageChartTitle"), 4, true);
            bbb h05 = h0(tL_megagroupStats.messages_graph, fi6.M0(2131748173, "MessagesChartTitle"), 2, r10);
            bbb h06 = h0(tL_megagroupStats.actions_graph, fi6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            bbb h07 = h0(tL_megagroupStats.top_hours_graph, fi6.M0(2131743590, str), r10, r10);
            bbb h08 = h0(tL_megagroupStats.weekdays_graph, fi6.M0(2131743591, "TopDaysOfWeekChartTitle"), 4, r10);
            final bbb[] bbbVarArr2 = new bbb[8];
            bbbVarArr2[r10] = h0;
            bbbVarArr2[1] = h02;
            bbbVarArr2[2] = h03;
            bbbVarArr2[3] = h04;
            bbbVarArr2[4] = h05;
            bbbVarArr2[5] = h06;
            bbbVarArr2[6] = h07;
            bbbVarArr2[7] = h08;
            bbb bbbVar2 = bbbVarArr2[6];
            if (bbbVar2 != null) {
                bbbVar2.n = true;
            }
            bbb bbbVar3 = bbbVarArr2[7];
            if (bbbVar3 != null) {
                bbbVar3.o = true;
            }
            lbb lbbVar = new lbb();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev4 = tL_megagroupStats.members;
            double d7 = tL_statsAbsValueAndPrev4.current;
            double d8 = tL_statsAbsValueAndPrev4.previous;
            int i15 = (int) (d7 - d8);
            float abs4 = d8 == 0.0d ? 0.0f : Math.abs((i15 / ((float) d8)) * 100.0f);
            lbbVar.a = fi6.M0(2131748335, "MembersOverviewTitle");
            lbbVar.b = bm.p0((int) tL_megagroupStats.members.current, 0);
            if (i15 == 0 || abs4 == 0.0f) {
                lbbVar.c = "";
            } else {
                int i16 = (int) abs4;
                if (abs4 == i16) {
                    Locale locale5 = Locale.ENGLISH;
                    lbbVar.c = ((i15 > 0 ? str2 : "") + bm.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    lbbVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i15 > 0 ? str2 : "") + bm.p0(i15, 0), Float.valueOf(abs4), "%");
                }
            }
            lbbVar.d = i15 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev5 = tL_megagroupStats.viewers;
            double d9 = tL_statsAbsValueAndPrev5.current;
            double d10 = tL_statsAbsValueAndPrev5.previous;
            int i17 = (int) (d9 - d10);
            float abs5 = d10 == 0.0d ? 0.0f : Math.abs((i17 / ((float) d10)) * 100.0f);
            lbbVar.i = fi6.M0(2131743087, "ViewingMembers");
            lbbVar.j = bm.p0((int) tL_megagroupStats.viewers.current, 0);
            if (i17 == 0 || abs5 == 0.0f) {
                lbbVar.k = "";
            } else {
                Locale locale6 = Locale.ENGLISH;
                lbbVar.k = (i17 > 0 ? str2 : "") + bm.p0(i17, 0);
            }
            lbbVar.l = i17 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev6 = tL_megagroupStats.posters;
            double d11 = tL_statsAbsValueAndPrev6.current;
            double d12 = tL_statsAbsValueAndPrev6.previous;
            int i18 = (int) (d11 - d12);
            float abs6 = d12 == 0.0d ? 0.0f : Math.abs((i18 / ((float) d12)) * 100.0f);
            lbbVar.m = fi6.M0(2131746711, "PostingMembers");
            lbbVar.n = bm.p0((int) tL_megagroupStats.posters.current, 0);
            if (i18 == 0 || abs6 == 0.0f) {
                lbbVar.o = "";
            } else {
                Locale locale7 = Locale.ENGLISH;
                lbbVar.o = (i18 > 0 ? str2 : "") + bm.p0(i18, 0);
            }
            lbbVar.p = i18 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev7 = tL_megagroupStats.messages;
            double d13 = tL_statsAbsValueAndPrev7.current;
            double d14 = tL_statsAbsValueAndPrev7.previous;
            int i19 = (int) (d13 - d14);
            float abs7 = d14 == 0.0d ? 0.0f : Math.abs((i19 / ((float) d14)) * 100.0f);
            lbbVar.e = fi6.M0(2131748164, "MessagesOverview");
            lbbVar.f = bm.p0((int) tL_megagroupStats.messages.current, 0);
            if (i19 == 0 || abs7 == 0.0f) {
                lbbVar.g = "";
            } else {
                Locale locale8 = Locale.ENGLISH;
                lbbVar.g = (i19 > 0 ? str2 : "") + bm.p0(i19, 0);
            }
            lbbVar.h = i19 >= 0;
            pbbVar.H = lbbVar;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            pbbVar.f0 = tL_statsDateRangeDays2.max_date * 1000;
            pbbVar.g0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = pbbVar.O;
                    arrayList2 = pbbVar.P;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    ibb ibbVar = new ibb();
                    ibbVar.a = ibb.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(fi6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(fi6.a0("CharactersPerMessage", null, 2131752213, fi6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
                    }
                    ibbVar.b = sb.toString();
                    int i22 = i;
                    if (arrayList2.size() < i22) {
                        arrayList2.add(ibbVar);
                    }
                    arrayList.add(ibbVar);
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
                    ibb ibbVar2 = new ibb();
                    ibbVar2.a = ibb.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(fi6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(fi6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(fi6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    ibbVar2.b = sb2.toString();
                    pbbVar.R.add(ibbVar2);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    ibb ibbVar3 = new ibb();
                    ibbVar3.a = ibb.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        ibbVar3.b = fi6.G(i26, "Invitations", new Object[0]);
                    } else {
                        ibbVar3.b = "";
                    }
                    pbbVar.Q.add(ibbVar3);
                }
            }
            final byte b2 = 1;
            bm.f3(new Runnable(pbbVar) { // from class: kab
                public final /* synthetic */ pbb b;

                {
                    this.b = pbbVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    bbb[] bbbVarArr22 = bbbVarArr2;
                    pbb pbbVar2 = this.b;
                    pbbVar2.getClass();
                    switch (b22) {
                        case 0:
                            pbbVar2.r = bbbVarArr22[0];
                            pbbVar2.h = bbbVarArr22[1];
                            pbbVar2.e = bbbVarArr22[2];
                            pbbVar2.n = bbbVarArr22[3];
                            pbbVar2.d = bbbVarArr22[4];
                            pbbVar2.s = bbbVarArr22[5];
                            pbbVar2.w = bbbVarArr22[6];
                            pbbVar2.x = bbbVarArr22[7];
                            pbbVar2.y = bbbVarArr22[8];
                            pbbVar2.E = bbbVarArr22[9];
                            pbbVar2.F = bbbVarArr22[10];
                            pbbVar2.G = bbbVarArr22[11];
                            pbbVar2.i0(bbbVarArr22);
                            break;
                        default:
                            pbbVar2.d = bbbVarArr22[0];
                            pbbVar2.I = bbbVarArr22[1];
                            pbbVar2.J = bbbVarArr22[2];
                            pbbVar2.K = bbbVarArr22[3];
                            pbbVar2.L = bbbVarArr22[4];
                            pbbVar2.M = bbbVarArr22[5];
                            pbbVar2.e = bbbVarArr22[6];
                            pbbVar2.N = bbbVarArr22[7];
                            pbbVar2.i0(bbbVarArr22);
                            break;
                    }
                }
            });
        }
    }

    public final void l0() {
        TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
        tL_channels_getMessages.id = new ArrayList<>();
        ArrayList arrayList = this.v0;
        int size = arrayList.size();
        byte b = 0;
        int i = 0;
        for (int i2 = this.t0.get(this.s0); i2 < size; i2++) {
            if (((mbb) arrayList.get(i2)).b == null) {
                tL_channels_getMessages.id.add(Integer.valueOf(((mbb) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tL_channels_getMessages.channel = ij7.s1(this.currentAccount).h1(this.b);
        this.A0 = true;
        getConnectionsManager().sendRequest(tL_channels_getMessages, new iab(this, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m0() {
        TL_stats.TL_getBroadcastStats tL_getBroadcastStats;
        if (this.o0) {
            return;
        }
        boolean z = this.c0;
        long j = this.b;
        if (z) {
            TL_stats.TL_getMegagroupStats tL_getMegagroupStats = new TL_stats.TL_getMegagroupStats();
            tL_getMegagroupStats.channel = ij7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getMegagroupStats;
        } else {
            TL_stats.TL_getBroadcastStats tL_getBroadcastStats2 = new TL_stats.TL_getBroadcastStats();
            tL_getBroadcastStats2.channel = ij7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getBroadcastStats, new iab(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void n0() {
        ArrayList arrayList = this.y0;
        arrayList.clear();
        ArrayList arrayList2 = this.x0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            mbb mbbVar = (mbb) obj;
            xa7 f = this.D0.f(mbbVar.b());
            if (f != null) {
                mbbVar.b = f;
                arrayList.add(mbbVar);
            }
        }
        this.u0.clear();
        arrayList2.clear();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        f9d f9dVar = this.G0;
        if (f9dVar != null) {
            f9dVar.a();
            this.G0 = null;
        }
        ov7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        f9d f9dVar2 = new f9d(notificationCenter, this);
        f9dVar2.b(ov7.C);
        f9dVar2.b(ov7.V);
        f9dVar2.b(ov7.Y2);
        f9dVar2.b(ov7.C5);
        this.G0 = f9dVar2;
        yfb O1 = getMessagesController().O1();
        long j = this.b;
        rfb z = O1.z(2, -1, -j, true);
        this.D0 = z;
        if (z != null) {
            this.E0 = z.o();
        }
        if (this.a != null) {
            m0();
        } else {
            ij7.s1(this.currentAccount).e3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        f9d f9dVar = this.G0;
        if (f9dVar != null) {
            f9dVar.a();
            this.G0 = null;
        }
        de[] deVarArr = this.h0;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
            deVarArr[0] = null;
        }
        rfb rfbVar = this.D0;
        if (rfbVar != null) {
            rfbVar.z(this.E0);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        e0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            aa2 aa2Var = this.S;
            if (aa2Var != null) {
                aa2Var.i(vxb.v0(null, vxb.xj, false), vxb.v0(null, vxb.yj, false));
            }
            t0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void p0(View view) {
        if (view instanceof abb) {
            return;
        }
        if (!(view instanceof wla) || this.T.g1()) {
            if (view instanceof cm1) {
                ((cm1) view).a();
                return;
            }
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof lp2) {
            lp2 lp2Var = (lp2) background;
            if ((lp2Var.a instanceof ColorDrawable) && lp2Var.b != null) {
                int v0 = vxb.v0(null, vxb.V6, false);
                if (this.H0 == null || this.I0 != v0) {
                    this.I0 = v0;
                    this.H0 = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                ((ColorDrawable) lp2Var.a).setColor(vxb.v0(null, vxb.U6, false));
                lp2Var.b.setColorFilter(this.H0);
                view.invalidate();
                return;
            }
        }
        lp2 lp2Var2 = new lp2(new ColorDrawable(vxb.v0(null, vxb.U6, false)), vxb.W0(org.telegram.messenger.a.b, R.drawable.greydivider, vxb.V6), 0, 0);
        lp2Var2.x = true;
        view.setBackground(lp2Var2);
    }

    public final void q0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            n55[] n55VarArr = this.r0;
            if (i2 >= n55VarArr.length) {
                return;
            }
            n55VarArr[i2].f(i2 == i, z);
            i2++;
        }
    }

    public final void r0(boolean z, float f) {
        for (int i = 0; i < this.r0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            n55 n55Var = this.r0[i];
            n55Var.K = max;
            n55Var.J = z;
            n55Var.invalidate();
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
        pab pabVar;
        pab pabVar2;
        pab pabVar3;
        pab pabVar4;
        pab pabVar5 = this.T;
        if (pabVar5 != null) {
            int childCount = pabVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                pabVar = this.T;
                if (i2 >= childCount) {
                    break;
                }
                p0(pabVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = pabVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                pabVar2 = this.T;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                p0(pabVar2.Y(i3));
                i3++;
            }
            int cachedChildCount = pabVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                pabVar3 = this.T;
                if (i4 >= cachedChildCount) {
                    break;
                }
                p0(pabVar3.R(i4));
                i4++;
            }
            int attachedScrapChildCount = pabVar3.getAttachedScrapChildCount();
            while (true) {
                pabVar4 = this.T;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                p0(pabVar4.Q(i));
                i++;
            }
            pabVar4.getRecycledViewPool().a();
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
        vk1 vk1Var = this.k0;
        if (vk1Var != null && vk1Var.getParent() == this.i0) {
            vk1 vk1Var2 = this.k0;
            if (vk1Var2.getVisibility() == 0 && vk1Var2.Y0.getVisibility() != 0) {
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
                on0 on0Var = this.n0;
                this.l0.setTranslationY((-(1.0f - ((on0Var != null ? on0Var.e : 0.0f) * f))) * bm.M(44.0f));
            }
        }
        z = false;
        if (z) {
        }
        this.m0.setVisibility((z || f <= 0.0f) ? 4 : 0);
        on0 on0Var2 = this.n0;
        this.l0.setTranslationY((-(1.0f - ((on0Var2 != null ? on0Var2.e : 0.0f) * f))) * bm.M(44.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
