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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class njb extends e implements r18 {
    public final ArrayList A0;
    public final ArrayList B0;
    public final ArrayList C0;
    public boolean D0;
    public boolean E0;
    public bjb F0;
    public onb G0;
    public ajb H;
    public int H0;
    public ajb I;
    public final x1b I0;
    public ajb J;
    public zpa J0;
    public kjb K;
    public PorterDuffColorFilter K0;
    public ajb L;
    public int L0;
    public ajb M;
    public ajb N;
    public ajb O;
    public ajb P;
    public ajb Q;
    public final ArrayList R;
    public final ArrayList S;
    public final ArrayList T;
    public final ArrayList U;
    public db2 V;
    public oib W;
    public ug6 X;
    public final jr Y;
    public ei9 Z;
    public TLRPC.ChatFull a;
    public tib a0;
    public final long b;
    public pib b0;
    public boolean c;
    public ly c0;
    public ajb d;
    public hh0 d0;
    public ajb e;
    public LinearLayout e0;
    public jjb f;
    public final boolean f0;
    public final boolean g0;
    public ajb h;
    public final boolean h0;
    public long i0;
    public long j0;
    public final ee[] k0;
    public mib l0;
    public zi1 m0;
    public ajb n;
    public rl1 n0;
    public View o0;
    public FrameLayout p0;
    public fo0 q0;
    public ajb r;
    public final boolean r0;
    public ajb s;
    public kv6 s0;
    public FrameLayout t0;
    public fa5[] u0;
    public int v0;
    public ajb w;
    public final SparseIntArray w0;
    public ajb x;
    public final SparseIntArray x0;
    public ajb y;
    public final ArrayList y0;
    public final ArrayList z0;

    public njb(Bundle bundle) {
        super(bundle);
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.Y = new jr(50);
        this.k0 = new ee[1];
        this.v0 = -1;
        this.w0 = new SparseIntArray();
        this.x0 = new SparseIntArray();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.A0 = new ArrayList();
        this.B0 = new ArrayList();
        this.C0 = new ArrayList();
        this.E0 = true;
        this.I0 = new x1b(this, (byte) 2);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.f0 = bundle.getBoolean("is_megagroup", false);
        this.g0 = bundle.getBoolean("start_from_boosts", false);
        this.h0 = bundle.getBoolean("start_from_monetization", false);
        this.r0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().N0(j);
    }

    public static e l0(TLRPC.Chat chat, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        bundle.putBoolean("is_megagroup", chat.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        TLRPC.ChatFull N0 = ep7.s1(ztc.w0).N0(chat.id);
        return (N0 == null || !(N0.can_view_stats || N0.can_view_stars_revenue)) ? new kq0(-chat.id) : new njb(bundle);
    }

    public static wm1 m0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new wm1(jSONObject);
        }
        if (i == 1) {
            return new iv3(jSONObject);
        }
        if (i == 2) {
            s7b s7bVar = new s7b(jSONObject);
            int length = ((vm1) s7bVar.d.get(0)).a.length;
            int size = s7bVar.d.size();
            s7bVar.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = s7bVar.l;
                if (i2 >= length) {
                    s7bVar.m = new iga(jArr);
                    return s7bVar;
                }
                jArr[i2] = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    long[] jArr2 = s7bVar.l;
                    jArr2[i2] = jArr2[i2] + ((vm1) s7bVar.d.get(i3)).a[i2];
                }
                i2++;
            }
        } else {
            if (i != 4) {
                return null;
            }
            w7b w7bVar = new w7b(jSONObject);
            if (z) {
                long[] jArr3 = new long[w7bVar.d.size()];
                int[] iArr = new int[w7bVar.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < w7bVar.d.size(); i4++) {
                    int length2 = w7bVar.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((vm1) w7bVar.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < w7bVar.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > w7bVar.a.length / 2.0f) {
                        arrayList.add((vm1) w7bVar.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    w7bVar.d.remove((vm1) obj);
                }
            }
            int length3 = ((vm1) w7bVar.d.get(0)).a.length;
            int size3 = w7bVar.d.size();
            w7bVar.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = w7bVar.l;
                if (i8 >= length3) {
                    new iga(jArr4);
                    return w7bVar;
                }
                jArr4[i8] = 0;
                for (int i9 = 0; i9 < size3; i9++) {
                    long[] jArr5 = w7bVar.l;
                    jArr5[i8] = jArr5[i8] + ((vm1) w7bVar.d.get(i9)).a[i8];
                }
                i8++;
            }
        }
    }

    public static ajb n0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        ajb ajbVar = new ajb(str, i);
        ajbVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                wm1 m0 = m0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                ajbVar.d = m0;
                if (m0 != null) {
                    m0.h = statsGraph.rate;
                }
                ajbVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (m0 == null || (jArr2 = m0.a) == null || jArr2.length < 2) {
                    ajbVar.l = true;
                }
                if (i == 4 && m0 != null && (jArr = m0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    ajbVar.e = new w7b(m0, j);
                    ajbVar.c = j;
                    return ajbVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            ajbVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return ajbVar;
    }

    public static void u0(ajb ajbVar, ArrayList arrayList, n7c n7cVar) {
        wm1 wm1Var;
        if (ajbVar == null || (wm1Var = ajbVar.d) == null) {
            return;
        }
        ArrayList arrayList2 = wm1Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            vm1 vm1Var = (vm1) obj;
            int i2 = vm1Var.g;
            if (i2 >= 0) {
                if (!j6c.d1(i2)) {
                    j6c.y1(vm1Var.g, j6c.I == j6c.J ? vm1Var.i : vm1Var.h, false);
                    j6c.Zl[vm1Var.g] = vm1Var.h;
                }
                arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, vm1Var.g));
            }
        }
    }

    public final void A0() {
        oib oibVar;
        oib oibVar2;
        oib oibVar3;
        oib oibVar4;
        oib oibVar5 = this.W;
        if (oibVar5 != null) {
            int childCount = oibVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                oibVar = this.W;
                if (i2 >= childCount) {
                    break;
                }
                v0(oibVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = oibVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                oibVar2 = this.W;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                v0(oibVar2.Z(i3));
                i3++;
            }
            int cachedChildCount = oibVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                oibVar3 = this.W;
                if (i4 >= cachedChildCount) {
                    break;
                }
                v0(oibVar3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = oibVar3.getAttachedScrapChildCount();
            while (true) {
                oibVar4 = this.W;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                v0(oibVar4.R(i));
                i++;
            }
            oibVar4.getRecycledViewPool().a();
        }
        hh0 hh0Var = this.d0;
        if (hh0Var != null) {
            hh0Var.b = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0() {
        boolean z;
        float f;
        if (this.o0 == null || this.p0 == null) {
            return;
        }
        rl1 rl1Var = this.n0;
        if (rl1Var != null && rl1Var.getParent() == this.l0) {
            rl1 rl1Var2 = this.n0;
            if (rl1Var2.getVisibility() == 0 && rl1Var2.b1.getVisibility() != 0) {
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
                fo0 fo0Var = this.q0;
                this.o0.setTranslationY((-(1.0f - ((fo0Var != null ? fo0Var.e : 0.0f) * f))) * cm.M(44.0f));
            }
        }
        z = false;
        if (z) {
        }
        this.p0.setVisibility((z || f <= 0.0f) ? 4 : 0);
        fo0 fo0Var2 = this.q0;
        this.o0.setTranslationY((-(1.0f - ((fo0Var2 != null ? fo0Var2.e : 0.0f) * f))) * cm.M(44.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.j7));
        hashSet.add(Integer.valueOf(j6c.p6));
        hashSet.add(Integer.valueOf(j6c.o6));
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.ak));
        hashSet.add(Integer.valueOf(j6c.r6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.b5));
        hashSet.add(Integer.valueOf(j6c.Mj));
        hashSet.add(Integer.valueOf(j6c.Lj));
        hashSet.add(Integer.valueOf(j6c.Kj));
        hashSet.add(Integer.valueOf(j6c.Jj));
        hashSet.add(Integer.valueOf(j6c.Ij));
        hashSet.add(Integer.valueOf(j6c.Hj));
        hashSet.add(Integer.valueOf(j6c.d5));
        hashSet.add(Integer.valueOf(j6c.u6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        njb njbVar = this;
        byte b = 1;
        njbVar.setHasOwnBackground(true);
        njbVar.d0 = new hh0((f6c) null);
        ep7 s1 = ep7.s1(njbVar.currentAccount);
        long j = njbVar.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = ep7.s1(njbVar.currentAccount).N0(j);
        boolean z = N0 != null && N0.can_view_stats;
        boolean R = dg2.R(M0);
        boolean z2 = N0 != null && (N0.can_view_revenue || N0.can_view_stars_revenue);
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(fa5.c(context, njbVar.resourceProvider, ea5.N, 2131744416));
        }
        arrayList.add(fa5.c(context, njbVar.resourceProvider, ea5.T, 2131753150));
        if (z2) {
            arrayList.add(fa5.c(context, njbVar.resourceProvider, ea5.U, 2131748082));
        }
        njbVar.u0 = (fa5[]) arrayList.toArray(new fa5[0]);
        kv6 kv6Var = new kv6(context, njbVar.resourceProvider);
        njbVar.s0 = kv6Var;
        kv6Var.setPadding(cm.M(12.0f), cm.M(12.0f), cm.M(12.0f), cm.M(12.0f));
        njbVar.s0.setMaxWidth(cm.M(344.0f));
        njbVar.s0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        njbVar.t0 = frameLayout2;
        frameLayout2.setOnClickListener(new p20(b));
        njbVar.t0.addView(njbVar.s0, zdf.e(-1, 72, 81));
        njbVar.t0.setClipToPadding(false);
        int i2 = 0;
        while (true) {
            fa5[] fa5VarArr = njbVar.u0;
            if (i2 >= fa5VarArr.length) {
                break;
            }
            fa5 fa5Var = fa5VarArr[i2];
            fa5Var.setOnClickListener(new v0(njbVar, i2, (byte) 28));
            njbVar.s0.addView(njbVar.u0[i2]);
            njbVar.s0.j(fa5Var, true, false);
            i2++;
        }
        njbVar.l0 = new mib(njbVar, njbVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            zi1 zi1Var = new zi1(njbVar, -j, njbVar.getResourceProvider());
            njbVar.m0 = zi1Var;
            zi1Var.J.setCaptureSectionsDecoratorAllowed(true);
            njbVar.glassEngine.b(njbVar.m0.J);
        }
        if (z2) {
            frameLayout = frameLayout3;
            i = -1;
            rl1 rl1Var = new rl1(njbVar.getParentActivity(), njbVar, njbVar.currentAccount, -j, njbVar.getResourceProvider(), njbVar.glassEngine, dg2.V(M0) && N0.can_view_revenue, N0.can_view_stars_revenue);
            njbVar = njbVar;
            njbVar.n0 = rl1Var;
            rl1Var.a1.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z3 = z;
        FrameLayout frameLayout4 = frameLayout;
        njbVar.l0.setAdapter(new nib(njbVar, z3, R, z2, frameLayout4));
        boolean z4 = njbVar.r0;
        boolean z5 = R && !z4;
        njbVar.c = z5;
        if (z5) {
            if (njbVar.g0) {
                njbVar.l0.setPosition(z3 ? 1 : 0);
            } else if (njbVar.h0) {
                njbVar.l0.setPosition(((z4 || !R) ? 0 : 1) + (z3 ? 1 : 0));
            }
        }
        njbVar.w0(njbVar.l0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(njbVar.getParentActivity());
        frameLayout5.addView(njbVar.l0, zdf.g());
        View view = new View(context);
        njbVar.o0 = view;
        frameLayout5.addView(view, zdf.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        njbVar.p0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(njbVar.p0, zdf.g());
        frameLayout5.addView(njbVar.simpleActionBar);
        if (njbVar.c) {
            njbVar.setBulletinDelegate(new f00((byte) 13));
            njbVar.t0.setBackground(njbVar.getBaseSimpleGlass().d(njbVar.t0));
            frameLayout5.addView(njbVar.t0, zdf.e(i, -2, 80));
        }
        njbVar.fragmentView = frameLayout5;
        oib oibVar = new oib(njbVar, context);
        njbVar.W = oibVar;
        oibVar.setCaptureSectionsDecoratorAllowed(true);
        njbVar.W.setSections(true);
        njbVar.W.setClipToPadding(false);
        njbVar.glassEngine.b(njbVar.W);
        njbVar.W.y1();
        LinearLayout linearLayout = new LinearLayout(context);
        njbVar.e0 = linearLayout;
        linearLayout.setOrientation(1);
        ei9 ei9Var = new ei9(context);
        njbVar.Z = ei9Var;
        ei9Var.setAutoRepeat(true);
        njbVar.Z.f(R.raw.statistic_preload, v18.E1, v18.E1, null);
        njbVar.Z.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        int i3 = j6c.xj;
        m7c.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        textView.setText(on6.M0(2131748459, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i4 = j6c.yj;
        m7c.X(textView2, i4, null);
        textView2.setTag(Integer.valueOf(i4));
        textView2.setText(on6.M0(2131748458, null));
        textView2.setGravity(1);
        njbVar.e0.addView(njbVar.Z, zdf.t(v18.E1, v18.E1, 1, 0, 0, 0, 20));
        njbVar.e0.addView(textView, zdf.t(-2, -2, 1, 0, 0, 0, 10));
        njbVar.e0.addView(textView2, zdf.r(-2, -2, 1));
        frameLayout4.addView(njbVar.e0, zdf.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        tib tibVar = njbVar.a0;
        if (tibVar == null) {
            tibVar = new tib(njbVar);
            njbVar.a0 = tibVar;
        }
        njbVar.W.setAdapter(tibVar);
        ug6 ug6Var = new ug6();
        njbVar.X = ug6Var;
        njbVar.W.setLayoutManager(ug6Var);
        njbVar.b0 = new pib();
        njbVar.W.setItemAnimator(null);
        byte b2 = 2;
        njbVar.W.l(new kgb(njbVar, b2));
        njbVar.W.setOnItemClickListener(new fj9(njbVar, (byte) 16));
        njbVar.W.setOnItemLongClickListener(new lib(njbVar));
        frameLayout4.addView(njbVar.W);
        njbVar.V = new db2(context, null, false, null);
        TLRPC.Chat M02 = njbVar.getMessagesController().M0(Long.valueOf(j));
        njbVar.V.setChatAvatar(M02);
        njbVar.simpleActionBar.setBackButtonDrawable(new af0(false));
        njbVar.simpleActionBar.setTitle(M02 == null ? "" : M02.title);
        njbVar.simpleActionBar.setActionBarMenuOnItemClick(new h39(njbVar, (byte) 17));
        njbVar.V.i(j6c.v0(null, i3, false), j6c.v0(null, i4, false));
        boolean z6 = njbVar.E0;
        byte b3 = 8;
        x1b x1bVar = njbVar.I0;
        if (z6) {
            njbVar.e0.setAlpha(0.0f);
            cm.g3(x1bVar, 500L);
            njbVar.e0.setVisibility(0);
            njbVar.W.setVisibility(8);
        } else {
            cm.r(x1bVar);
            njbVar.e0.setVisibility(8);
            njbVar.W.setVisibility(0);
        }
        hn0 c = njbVar.getBaseSimpleGlass().c.c(njbVar.s0, pfe.g(njbVar.resourceProvider), false);
        wz8.s(c, cm.M(28.0f), 7.666f);
        njbVar.s0.setBackground(c);
        njbVar.glassEngine.c(njbVar.l0);
        zh0 baseSimpleGlass = njbVar.getBaseSimpleGlass();
        mib mibVar = njbVar.l0;
        z2b z2bVar = njbVar.simpleActionBar;
        f6c f6cVar = njbVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = mibVar;
        baseSimpleGlass.a.c(mibVar);
        baseSimpleGlass.l(frameLayout5, z2bVar, f6cVar);
        njbVar.q0 = new fo0(0, new lib(njbVar), i83.h, 380L, false);
        rl1 rl1Var2 = njbVar.n0;
        if (rl1Var2 != null) {
            zh0 baseSimpleGlass2 = njbVar.getBaseSimpleGlass();
            View view2 = rl1Var2.d1.e;
            hn0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(pfe.l(rl1Var2.q0));
            c2.r(cm.M(9.66f));
            c2.s(cm.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = njbVar.n0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            cm.E2(transactionTabs);
            njbVar.p0.addView(transactionTabs, layoutParams);
            njbVar.n0.setTabsPinnedChangedListener(new ibb(njbVar, b3));
            njbVar.q0.a(njbVar.n0.i0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new od(njbVar, (byte) 9));
        njbVar.getBaseSimpleGlass().p = new tm3(njbVar, frameLayout5, new ge(frameLayout5, b2), b);
        njbVar.getBaseSimpleGlass().o = null;
        njbVar.simpleActionBar.setBackground(null);
        njbVar.o0.setBackground(njbVar.getBaseSimpleGlass().b(njbVar.o0));
        cm.E2(njbVar.V.e);
        frameLayout5.addView(njbVar.V.e, zdf.e(42, 42, 53));
        njbVar.k0();
        njbVar.fragmentView.setBackgroundColor(njbVar.getThemedColor(j6c.U6));
        njbVar.F0 = new bjb(njbVar.a0, njbVar.X);
        return njbVar.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        int i3 = 0;
        if (i == v18.C5) {
            if (((onb) objArr[0]) == this.G0) {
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
        if (i == v18.Y2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                e eVar = fragmentStack.size() >= 2 ? (e) fr1.n(2, fragmentStack) : null;
                if (eVar instanceof ic2) {
                    ((ActionBarLayout) getParentLayout()).b0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                e eVar2 = fragmentStack2.size() >= 2 ? (e) fr1.n(2, fragmentStack2) : null;
                if (!booleanValue) {
                    finishFragment();
                    if (eVar2 instanceof ProfileActivity) {
                        xo0.f(eVar2, chat, false);
                        return;
                    }
                    return;
                }
                e eVar3 = fragmentStack2.size() >= 3 ? (e) fr1.n(3, fragmentStack2) : null;
                if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) getParentLayout()).b0(eVar2, false);
                }
                finishFragment();
                if (eVar3 instanceof zw1) {
                    xo0.f(eVar3, chat, true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != v18.C) {
            if (i == v18.V) {
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
                if (chatFull.id == this.b && this.a == null) {
                    this.a = chatFull;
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
                ug7 ug7Var = (ug7) arrayList2.get(i4);
                int i5 = this.w0.get(ug7Var.f1(), -1);
                if (i5 >= 0 && ((ljb) arrayList.get(i5)).b() == ug7Var.f1()) {
                    if (ug7Var.Z) {
                        arrayList3.add((ljb) arrayList.get(i5));
                    } else {
                        ((ljb) arrayList.get(i5)).b = ug7Var;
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
                ljb ljbVar = (ljb) arrayList.get(i3);
                if (ljbVar.b == null) {
                    this.v0 = ljbVar.b();
                    break;
                } else {
                    arrayList4.add(ljbVar);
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
        l20 l20Var = new l20(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new o7c(this.W, 0, new Class[]{ym1.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.d5));
        if (this.f0) {
            while (i < 6) {
                u0(i == 0 ? this.d : i == 1 ? this.L : i == 2 ? this.M : i == 3 ? this.N : i == 4 ? this.O : this.P, arrayList, l20Var);
                i++;
            }
        } else {
            while (i < 12) {
                u0(i == 0 ? this.d : i == 1 ? this.h : i == 2 ? this.n : i == 3 ? this.r : i == 4 ? this.s : i == 5 ? this.w : i == 6 ? this.y : i == 7 ? this.e : i == 8 ? this.x : i == 9 ? this.H : i == 10 ? this.I : this.J, arrayList, l20Var);
                i++;
            }
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return lq2.h(j6c.v0(null, j6c.X5, false)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        mib mibVar;
        if (motionEvent != null && this.n0 != null && (mibVar = this.l0) != null) {
            View currentView = mibVar.getCurrentView();
            rl1 rl1Var = this.n0;
            if (currentView == rl1Var && rl1Var.H((motionEvent.getX() - this.l0.getX()) - this.n0.getX(), (motionEvent.getY() - this.l0.getY()) - this.n0.getY())) {
                return false;
            }
        }
        mib mibVar2 = this.l0;
        if (mibVar2 == null || (mibVar2.b == 0 && mibVar2.c == 1.0f)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void j0() {
        ly lyVar = this.c0;
        if (lyVar != null) {
            lyVar.b = true;
        }
        int childCount = this.W.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.W.getChildAt(i);
            if (childAt instanceof zib) {
                ((zib) childAt).b.x0.d(false, true);
            }
        }
    }

    public final void k0() {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.o0 != null) {
            int M = cm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.o0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.o0.setLayoutParams(layoutParams);
            }
            B0();
        }
        int M2 = this.c ? cm.M(72.0f) : 0;
        cm.y3(this.V.e, 0, ((a.getCurrentActionBarHeight() - cm.M(42.0f)) / 2) + this.mSystemInsets.b, cm.M(6.0f), 0);
        this.t0.setPadding(0, 0, 0, this.mSystemInsets.d);
        oib oibVar = this.W;
        if (oibVar != null) {
            u16 u16Var = this.mSystemInsets;
            zh0.i(oibVar, u16Var.b, u16Var.d, currentActionBarHeight, M2);
        }
        zi1 zi1Var = this.m0;
        if (zi1Var != null) {
            bn9 bn9Var = zi1Var.J;
            u16 u16Var2 = this.mSystemInsets;
            zh0.i(bn9Var, u16Var2.b, u16Var2.d, currentActionBarHeight, M2);
        }
        rl1 rl1Var = this.n0;
        if (rl1Var != null) {
            u16 u16Var3 = this.mSystemInsets;
            int i = u16Var3.b;
            int i2 = u16Var3.d;
            rl1Var.X0 = i;
            rl1Var.Y0 = i2;
            rl1Var.Z0 = M2;
            int z = y40.z(48.0f, i, -cm.M(8.0f));
            int z2 = y40.z(48.0f, i2, -cm.M(8.0f));
            qsc qscVar = rl1Var.a1;
            cm.y3(qscVar, 0, z, 0, z2);
            qscVar.setPadding(qscVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i) - z, qscVar.getPaddingRight(), (i2 + M2) - z2);
            rl1Var.A(-z, -z2);
            rl1Var.C();
            rl1Var.requestLayout();
            rl1Var.invalidate();
        }
    }

    public final void o0(ajb[] ajbVarArr) {
        tib tibVar = this.a0;
        if (tibVar != null) {
            tibVar.E();
            this.W.setItemAnimator(null);
            this.a0.f();
        }
        this.E0 = false;
        LinearLayout linearLayout = this.e0;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        cm.r(this.I0);
        this.e0.animate().alpha(0.0f).setDuration(230L).setListener(new t79((Object) this, (byte) 29));
        this.W.setVisibility(0);
        this.W.setAlpha(0.0f);
        this.W.animate().alpha(1.0f).setDuration(230L).start();
        for (ajb ajbVar : ajbVarArr) {
            if (ajbVar != null && ajbVar.d == null && ajbVar.f != null) {
                ajbVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new ar1(this, ajbVar, (byte) 1));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        zpa zpaVar = this.J0;
        if (zpaVar != null) {
            zpaVar.a();
            this.J0 = null;
        }
        v18 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        zpa zpaVar2 = new zpa(notificationCenter, this);
        zpaVar2.c(v18.C);
        zpaVar2.c(v18.V);
        zpaVar2.c(v18.Y2);
        zpaVar2.c(v18.C5);
        this.J0 = zpaVar2;
        vnb O1 = getMessagesController().O1();
        long j = this.b;
        onb z = O1.z(2, -1, -j, true);
        this.G0 = z;
        if (z != null) {
            this.H0 = z.o();
        }
        if (this.a != null) {
            s0();
        } else {
            ep7.s1(this.currentAccount).e3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        zpa zpaVar = this.J0;
        if (zpaVar != null) {
            zpaVar.a();
            this.J0 = null;
        }
        ee[] eeVarArr = this.k0;
        ee eeVar = eeVarArr[0];
        if (eeVar != null) {
            eeVar.dismiss();
            eeVarArr[0] = null;
        }
        onb onbVar = this.G0;
        if (onbVar != null) {
            onbVar.z(this.H0);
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
            db2 db2Var = this.V;
            if (db2Var != null) {
                db2Var.i(j6c.v0(null, j6c.xj, false), j6c.v0(null, j6c.yj, false));
            }
            A0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void p0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        byte b = 1;
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new ug7(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().n1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        cm.f3(new iib(this, arrayList, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v94 */
    public final void q0(TLObject tLObject) {
        final njb njbVar;
        ?? r10;
        String str;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str3;
        int i = 10;
        if (tLObject instanceof TL_stats.TL_broadcastStats) {
            TL_stats.TL_broadcastStats tL_broadcastStats = (TL_stats.TL_broadcastStats) tLObject;
            final ajb[] ajbVarArr = {n0(tL_broadcastStats.iv_interactions_graph, on6.M0(2131748958, "IVInteractionsChartTitle"), 1, false), n0(tL_broadcastStats.followers_graph, on6.M0(2131750564, "FollowersChartTitle"), 0, false), n0(tL_broadcastStats.top_hours_graph, on6.M0(2131743554, "TopHoursChartTitle"), 0, false), n0(tL_broadcastStats.interactions_graph, on6.M0(2131743049, "ViewsAndSharesChartTitle"), 1, false), n0(tL_broadcastStats.growth_graph, on6.M0(2131749060, "GrowthChartTitle"), 0, false), n0(tL_broadcastStats.views_by_source_graph, on6.M0(2131743048, "ViewsBySourceChartTitle"), 2, false), n0(tL_broadcastStats.new_followers_by_source_graph, on6.M0(2131747949, "NewFollowersBySourceChartTitle"), 2, false), n0(tL_broadcastStats.languages_graph, on6.M0(2131748723, "LanguagesChartTitle"), 4, true), n0(tL_broadcastStats.mute_graph, on6.M0(2131747526, "NotificationsChartTitle"), 0, false), n0(tL_broadcastStats.reactions_by_emotion_graph, on6.M0(2131745991, "ReactionsByEmotionChartTitle"), 2, false), n0(tL_broadcastStats.story_interactions_graph, on6.M0(2131744180, "StoryInteractionsChartTitle"), 1, false), n0(tL_broadcastStats.story_reactions_by_emotion_graph, on6.M0(2131744025, "StoryReactionsByEmotionChartTitle"), 2, false)};
            ajb ajbVar = ajbVarArr[2];
            if (ajbVar != null) {
                ajbVar.n = true;
            }
            jjb jjbVar = new jjb();
            zjd a = jjb.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            jjbVar.o = on6.M0(2131745984, "ReactionsPerPost");
            jjbVar.p = (String) a.b;
            jjbVar.q = (String) a.c;
            jjbVar.r = ((Boolean) a.d).booleanValue();
            jjbVar.s = ((Boolean) a.e).booleanValue();
            zjd a2 = jjb.a(tL_broadcastStats.reactions_per_story);
            jjbVar.t = on6.M0(2131745983, "ReactionsPerStory");
            jjbVar.u = (String) a2.b;
            jjbVar.v = (String) a2.c;
            jjbVar.w = ((Boolean) a2.d).booleanValue();
            jjbVar.x = ((Boolean) a2.e).booleanValue();
            zjd a3 = jjb.a(tL_broadcastStats.views_per_story);
            jjbVar.y = on6.M0(2131743046, "ViewsPerStory");
            jjbVar.z = (String) a3.b;
            jjbVar.A = (String) a3.c;
            jjbVar.B = ((Boolean) a3.d).booleanValue();
            jjbVar.C = ((Boolean) a3.e).booleanValue();
            zjd a4 = jjb.a(tL_broadcastStats.shares_per_story);
            jjbVar.D = on6.M0(2131744995, "SharesPerStory");
            jjbVar.E = (String) a4.b;
            jjbVar.F = (String) a4.c;
            jjbVar.G = ((Boolean) a4.d).booleanValue();
            jjbVar.H = ((Boolean) a4.e).booleanValue();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev = tL_broadcastStats.followers;
            String str4 = "TopHoursChartTitle";
            double d = tL_statsAbsValueAndPrev.current;
            double d2 = tL_statsAbsValueAndPrev.previous;
            int i2 = (int) (d - d2);
            float abs = d2 == 0.0d ? 0.0f : Math.abs((i2 / ((float) d2)) * 100.0f);
            jjbVar.a = on6.M0(2131750564, "FollowersChartTitle");
            jjbVar.b = cm.p0((int) tL_broadcastStats.followers.current, 0);
            if (i2 == 0 || abs == 0.0f) {
                jjbVar.c = "";
            } else {
                int i3 = (int) abs;
                if (abs == i3) {
                    Locale locale = Locale.ENGLISH;
                    jjbVar.c = ((i2 > 0 ? str2 : "") + cm.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    jjbVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i2 > 0 ? str2 : "") + cm.p0(i2, 0), Float.valueOf(abs), "%");
                }
            }
            jjbVar.d = i2 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev2 = tL_broadcastStats.shares_per_post;
            double d3 = tL_statsAbsValueAndPrev2.current;
            double d4 = tL_statsAbsValueAndPrev2.previous;
            int i4 = (int) (d3 - d4);
            float abs2 = d4 == 0.0d ? 0.0f : Math.abs((i4 / ((float) d4)) * 100.0f);
            jjbVar.i = on6.M0(2131744996, "SharesPerPost");
            jjbVar.j = cm.p0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 == 0 || abs2 == 0.0f) {
                jjbVar.k = "";
            } else {
                int i5 = (int) abs2;
                if (abs2 == i5) {
                    Locale locale2 = Locale.ENGLISH;
                    jjbVar.k = ((i4 > 0 ? str2 : "") + cm.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    jjbVar.k = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i4 > 0 ? str2 : "") + cm.p0(i4, 0), Float.valueOf(abs2), "%");
                }
            }
            jjbVar.l = i4 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev3 = tL_broadcastStats.views_per_post;
            double d5 = tL_statsAbsValueAndPrev3.current;
            double d6 = tL_statsAbsValueAndPrev3.previous;
            int i6 = (int) (d5 - d6);
            float abs3 = d6 == 0.0d ? 0.0f : Math.abs((i6 / ((float) d6)) * 100.0f);
            jjbVar.e = on6.M0(2131743047, "ViewsPerPost");
            jjbVar.f = cm.p0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 == 0 || abs3 == 0.0f) {
                jjbVar.g = "";
            } else {
                int i7 = (int) abs3;
                if (abs3 == i7) {
                    Locale locale3 = Locale.ENGLISH;
                    jjbVar.g = ((i6 > 0 ? str2 : "") + cm.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    jjbVar.g = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i6 > 0 ? str2 : "") + cm.p0(i6, 0), Float.valueOf(abs3), "%");
                }
            }
            jjbVar.h = i6 >= 0;
            TL_stats.TL_statsPercentValue tL_statsPercentValue = tL_broadcastStats.enabled_notifications;
            float f = (float) ((tL_statsPercentValue.part / tL_statsPercentValue.total) * 100.0d);
            jjbVar.m = on6.M0(2131751102, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale4 = Locale.ENGLISH;
                jjbVar.n = fr1.o(i8, "%");
            } else {
                jjbVar.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            njbVar = this;
            njbVar.f = jjbVar;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            njbVar.i0 = tL_statsDateRangeDays.max_date * 1000;
            njbVar.j0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = njbVar.y0;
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
                ljb ljbVar = new ljb();
                ljbVar.a = postInteractionCounters2;
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersMessage) {
                    arrayList3.add(ljbVar);
                    str3 = str4;
                    njbVar.w0.put(ljbVar.b(), i9);
                    i9++;
                } else {
                    str3 = str4;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(ljbVar.b()));
                    njbVar.A0.add(ljbVar);
                    njbVar.x0.put(ljbVar.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str4 = str3;
            }
            str = str4;
            cm.f3(new iib(njbVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((ljb) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                sr7 messagesStorage = njbVar.getMessagesStorage();
                long j = -njbVar.b;
                int i14 = njbVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new fq7(messagesStorage, lbc.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, j, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            final Object[] objArr = 0 == true ? 1 : 0;
            cm.f3(new Runnable(njbVar) { // from class: jib
                public final /* synthetic */ njb b;

                {
                    this.b = njbVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr;
                    ajb[] ajbVarArr2 = ajbVarArr;
                    njb njbVar2 = this.b;
                    njbVar2.getClass();
                    switch (b2) {
                        case 0:
                            njbVar2.r = ajbVarArr2[0];
                            njbVar2.h = ajbVarArr2[1];
                            njbVar2.e = ajbVarArr2[2];
                            njbVar2.n = ajbVarArr2[3];
                            njbVar2.d = ajbVarArr2[4];
                            njbVar2.s = ajbVarArr2[5];
                            njbVar2.w = ajbVarArr2[6];
                            njbVar2.x = ajbVarArr2[7];
                            njbVar2.y = ajbVarArr2[8];
                            njbVar2.H = ajbVarArr2[9];
                            njbVar2.I = ajbVarArr2[10];
                            njbVar2.J = ajbVarArr2[11];
                            njbVar2.o0(ajbVarArr2);
                            break;
                        default:
                            njbVar2.d = ajbVarArr2[0];
                            njbVar2.L = ajbVarArr2[1];
                            njbVar2.M = ajbVarArr2[2];
                            njbVar2.N = ajbVarArr2[3];
                            njbVar2.O = ajbVarArr2[4];
                            njbVar2.P = ajbVarArr2[5];
                            njbVar2.e = ajbVarArr2[6];
                            njbVar2.Q = ajbVarArr2[7];
                            njbVar2.o0(ajbVarArr2);
                            break;
                    }
                }
            });
        } else {
            njbVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            ajb n0 = n0(tL_megagroupStats.growth_graph, on6.M0(2131749060, "GrowthChartTitle"), r10, r10);
            ajb n02 = n0(tL_megagroupStats.members_graph, on6.M0(2131749112, "GroupMembersChartTitle"), r10, r10);
            ajb n03 = n0(tL_megagroupStats.new_members_by_source_graph, on6.M0(2131747946, "NewMembersBySourceChartTitle"), 2, r10);
            ajb n04 = n0(tL_megagroupStats.languages_graph, on6.M0(2131748300, "MembersLanguageChartTitle"), 4, true);
            ajb n05 = n0(tL_megagroupStats.messages_graph, on6.M0(2131748137, "MessagesChartTitle"), 2, r10);
            ajb n06 = n0(tL_megagroupStats.actions_graph, on6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            ajb n07 = n0(tL_megagroupStats.top_hours_graph, on6.M0(2131743554, str), r10, r10);
            ajb n08 = n0(tL_megagroupStats.weekdays_graph, on6.M0(2131743555, "TopDaysOfWeekChartTitle"), 4, r10);
            final ajb[] ajbVarArr2 = new ajb[8];
            ajbVarArr2[r10] = n0;
            ajbVarArr2[1] = n02;
            ajbVarArr2[2] = n03;
            ajbVarArr2[3] = n04;
            ajbVarArr2[4] = n05;
            ajbVarArr2[5] = n06;
            ajbVarArr2[6] = n07;
            ajbVarArr2[7] = n08;
            ajb ajbVar2 = ajbVarArr2[6];
            if (ajbVar2 != null) {
                ajbVar2.n = true;
            }
            ajb ajbVar3 = ajbVarArr2[7];
            if (ajbVar3 != null) {
                ajbVar3.o = true;
            }
            kjb kjbVar = new kjb();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev4 = tL_megagroupStats.members;
            double d7 = tL_statsAbsValueAndPrev4.current;
            double d8 = tL_statsAbsValueAndPrev4.previous;
            int i15 = (int) (d7 - d8);
            float abs4 = d8 == 0.0d ? 0.0f : Math.abs((i15 / ((float) d8)) * 100.0f);
            kjbVar.a = on6.M0(2131748299, "MembersOverviewTitle");
            kjbVar.b = cm.p0((int) tL_megagroupStats.members.current, 0);
            if (i15 == 0 || abs4 == 0.0f) {
                kjbVar.c = "";
            } else {
                int i16 = (int) abs4;
                if (abs4 == i16) {
                    Locale locale5 = Locale.ENGLISH;
                    kjbVar.c = ((i15 > 0 ? str2 : "") + cm.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    kjbVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i15 > 0 ? str2 : "") + cm.p0(i15, 0), Float.valueOf(abs4), "%");
                }
            }
            kjbVar.d = i15 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev5 = tL_megagroupStats.viewers;
            double d9 = tL_statsAbsValueAndPrev5.current;
            double d10 = tL_statsAbsValueAndPrev5.previous;
            int i17 = (int) (d9 - d10);
            float abs5 = d10 == 0.0d ? 0.0f : Math.abs((i17 / ((float) d10)) * 100.0f);
            kjbVar.i = on6.M0(2131743051, "ViewingMembers");
            kjbVar.j = cm.p0((int) tL_megagroupStats.viewers.current, 0);
            if (i17 == 0 || abs5 == 0.0f) {
                kjbVar.k = "";
            } else {
                Locale locale6 = Locale.ENGLISH;
                kjbVar.k = (i17 > 0 ? str2 : "") + cm.p0(i17, 0);
            }
            kjbVar.l = i17 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev6 = tL_megagroupStats.posters;
            double d11 = tL_statsAbsValueAndPrev6.current;
            double d12 = tL_statsAbsValueAndPrev6.previous;
            int i18 = (int) (d11 - d12);
            float abs6 = d12 == 0.0d ? 0.0f : Math.abs((i18 / ((float) d12)) * 100.0f);
            kjbVar.m = on6.M0(2131746675, "PostingMembers");
            kjbVar.n = cm.p0((int) tL_megagroupStats.posters.current, 0);
            if (i18 == 0 || abs6 == 0.0f) {
                kjbVar.o = "";
            } else {
                Locale locale7 = Locale.ENGLISH;
                kjbVar.o = (i18 > 0 ? str2 : "") + cm.p0(i18, 0);
            }
            kjbVar.p = i18 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev7 = tL_megagroupStats.messages;
            double d13 = tL_statsAbsValueAndPrev7.current;
            double d14 = tL_statsAbsValueAndPrev7.previous;
            int i19 = (int) (d13 - d14);
            float abs7 = d14 == 0.0d ? 0.0f : Math.abs((i19 / ((float) d14)) * 100.0f);
            kjbVar.e = on6.M0(2131748128, "MessagesOverview");
            kjbVar.f = cm.p0((int) tL_megagroupStats.messages.current, 0);
            if (i19 == 0 || abs7 == 0.0f) {
                kjbVar.g = "";
            } else {
                Locale locale8 = Locale.ENGLISH;
                kjbVar.g = (i19 > 0 ? str2 : "") + cm.p0(i19, 0);
            }
            kjbVar.h = i19 >= 0;
            njbVar.K = kjbVar;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            njbVar.i0 = tL_statsDateRangeDays2.max_date * 1000;
            njbVar.j0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = njbVar.R;
                    arrayList2 = njbVar.S;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    hjb hjbVar = new hjb();
                    hjbVar.a = hjb.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(on6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(on6.a0("CharactersPerMessage", null, 2131752213, on6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
                    }
                    hjbVar.b = sb.toString();
                    int i22 = i;
                    if (arrayList2.size() < i22) {
                        arrayList2.add(hjbVar);
                    }
                    arrayList.add(hjbVar);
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
                    hjb hjbVar2 = new hjb();
                    hjbVar2.a = hjb.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(on6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(on6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(on6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    hjbVar2.b = sb2.toString();
                    njbVar.U.add(hjbVar2);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    hjb hjbVar3 = new hjb();
                    hjbVar3.a = hjb.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        hjbVar3.b = on6.G(i26, "Invitations", new Object[0]);
                    } else {
                        hjbVar3.b = "";
                    }
                    njbVar.T.add(hjbVar3);
                }
            }
            final byte b2 = 1;
            cm.f3(new Runnable(njbVar) { // from class: jib
                public final /* synthetic */ njb b;

                {
                    this.b = njbVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    ajb[] ajbVarArr22 = ajbVarArr2;
                    njb njbVar2 = this.b;
                    njbVar2.getClass();
                    switch (b22) {
                        case 0:
                            njbVar2.r = ajbVarArr22[0];
                            njbVar2.h = ajbVarArr22[1];
                            njbVar2.e = ajbVarArr22[2];
                            njbVar2.n = ajbVarArr22[3];
                            njbVar2.d = ajbVarArr22[4];
                            njbVar2.s = ajbVarArr22[5];
                            njbVar2.w = ajbVarArr22[6];
                            njbVar2.x = ajbVarArr22[7];
                            njbVar2.y = ajbVarArr22[8];
                            njbVar2.H = ajbVarArr22[9];
                            njbVar2.I = ajbVarArr22[10];
                            njbVar2.J = ajbVarArr22[11];
                            njbVar2.o0(ajbVarArr22);
                            break;
                        default:
                            njbVar2.d = ajbVarArr22[0];
                            njbVar2.L = ajbVarArr22[1];
                            njbVar2.M = ajbVarArr22[2];
                            njbVar2.N = ajbVarArr22[3];
                            njbVar2.O = ajbVarArr22[4];
                            njbVar2.P = ajbVarArr22[5];
                            njbVar2.e = ajbVarArr22[6];
                            njbVar2.Q = ajbVarArr22[7];
                            njbVar2.o0(ajbVarArr22);
                            break;
                    }
                }
            });
        }
    }

    public final void r0() {
        TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
        tL_channels_getMessages.id = new ArrayList<>();
        ArrayList arrayList = this.y0;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = this.w0.get(this.v0); i2 < size; i2++) {
            if (((ljb) arrayList.get(i2)).b == null) {
                tL_channels_getMessages.id.add(Integer.valueOf(((ljb) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tL_channels_getMessages.channel = ep7.s1(this.currentAccount).h1(this.b);
        this.D0 = true;
        getConnectionsManager().sendRequest(tL_channels_getMessages, new hib(this, (byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0() {
        TL_stats.TL_getBroadcastStats tL_getBroadcastStats;
        if (this.r0) {
            return;
        }
        boolean z = this.f0;
        long j = this.b;
        if (z) {
            TL_stats.TL_getMegagroupStats tL_getMegagroupStats = new TL_stats.TL_getMegagroupStats();
            tL_getMegagroupStats.channel = ep7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getMegagroupStats;
        } else {
            TL_stats.TL_getBroadcastStats tL_getBroadcastStats2 = new TL_stats.TL_getBroadcastStats();
            tL_getBroadcastStats2.channel = ep7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getBroadcastStats, new hib(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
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
            ljb ljbVar = (ljb) obj;
            ug7 f = this.G0.f(ljbVar.b());
            if (f != null) {
                ljbVar.b = f;
                arrayList.add(ljbVar);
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
        if (view instanceof zib) {
            return;
        }
        if (!(view instanceof aua) || this.W.g1()) {
            if (view instanceof ym1) {
                ((ym1) view).a();
                return;
            }
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof pq2) {
            pq2 pq2Var = (pq2) background;
            if ((pq2Var.a instanceof ColorDrawable) && pq2Var.b != null) {
                int v0 = j6c.v0(null, j6c.V6, false);
                if (this.K0 == null || this.L0 != v0) {
                    this.L0 = v0;
                    this.K0 = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                ((ColorDrawable) pq2Var.a).setColor(j6c.v0(null, j6c.U6, false));
                pq2Var.b.setColorFilter(this.K0);
                view.invalidate();
                return;
            }
        }
        pq2 pq2Var2 = new pq2(new ColorDrawable(j6c.v0(null, j6c.U6, false)), j6c.W0(org.telegram.messenger.a.b, R.drawable.greydivider, j6c.V6), 0, 0);
        pq2Var2.x = true;
        view.setBackground(pq2Var2);
    }

    public final void w0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            fa5[] fa5VarArr = this.u0;
            if (i2 >= fa5VarArr.length) {
                return;
            }
            fa5VarArr[i2].f(i2 == i, z);
            i2++;
        }
    }

    public final void x0(boolean z, float f) {
        for (int i = 0; i < this.u0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            fa5 fa5Var = this.u0[i];
            fa5Var.N = max;
            fa5Var.M = z;
            fa5Var.invalidate();
        }
        this.s0.invalidate();
    }

    public final void y0() {
        ArrayList arrayList = this.C0;
        arrayList.clear();
        arrayList.addAll(this.z0);
        arrayList.addAll(this.B0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$-CC.comparingLong(new ai((byte) 4))));
    }
}
