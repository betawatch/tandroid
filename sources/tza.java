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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tza extends e implements fq7 {
    public final ArrayList A0;
    public final ArrayList B0;
    public final ArrayList C0;
    public boolean D0;
    public boolean E0;
    public iza F0;
    public g3b G0;
    public hza H;
    public int H0;
    public hza I;
    public final wq9 I0;
    public hza J;
    public f8a J0;
    public qza K;
    public PorterDuffColorFilter K0;
    public hza L;
    public int L0;
    public hza M;
    public hza N;
    public hza O;
    public hza P;
    public hza Q;
    public final ArrayList R;
    public final ArrayList S;
    public final ArrayList T;
    public final ArrayList U;
    public x72 V;
    public eu5 W;
    public h66 X;
    public final wr Y;
    public p39 Z;
    public nlb a;
    public bza a0;
    public final long b;
    public xya b0;
    public boolean c;
    public py c0;
    public hza d;
    public fh0 d0;
    public hza e;
    public LinearLayout e0;
    public pza f;
    public final boolean f0;
    public final boolean g0;
    public hza h;
    public final boolean h0;
    public long i0;
    public long j0;
    public final bf[] k0;
    public vya l0;
    public mh1 m0;
    public hza n;
    public zj1 n0;
    public View o0;
    public FrameLayout p0;
    public wn0 q0;
    public hza r;
    public final boolean r0;
    public hza s;
    public el6 s0;
    public FrameLayout t0;
    public r25[] u0;
    public int v0;
    public hza w;
    public final SparseIntArray w0;
    public hza x;
    public final SparseIntArray x0;
    public hza y;
    public final ArrayList y0;
    public final ArrayList z0;

    public tza(Bundle bundle) {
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
        this.I0 = new wq9(this, (byte) 9);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.f0 = bundle.getBoolean("is_megagroup", false);
        this.g0 = bundle.getBoolean("start_from_boosts", false);
        this.h0 = bundle.getBoolean("start_from_monetization", false);
        this.r0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().P0(j);
    }

    public static e k0(boolean z, jlb jlbVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", jlbVar.id);
        bundle.putBoolean("is_megagroup", jlbVar.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        nlb P0 = rd7.w1(yhf.w0).P0(jlbVar.id);
        return (P0 == null || !(P0.can_view_stats || P0.can_view_stars_revenue)) ? new wp0(-jlbVar.id) : new tza(bundle);
    }

    public static el1 l0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new el1(jSONObject);
        }
        if (i == 1) {
            return new iq3(jSONObject);
        }
        if (i == 2) {
            noa noaVar = new noa(jSONObject);
            int length = ((dl1) noaVar.d.get(0)).a.length;
            int size = noaVar.d.size();
            noaVar.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = noaVar.l;
                if (i2 >= length) {
                    noaVar.m = new u38(jArr);
                    return noaVar;
                }
                jArr[i2] = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    long[] jArr2 = noaVar.l;
                    jArr2[i2] = jArr2[i2] + ((dl1) noaVar.d.get(i3)).a[i2];
                }
                i2++;
            }
        } else {
            if (i != 4) {
                return null;
            }
            roa roaVar = new roa(jSONObject);
            if (z) {
                long[] jArr3 = new long[roaVar.d.size()];
                int[] iArr = new int[roaVar.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < roaVar.d.size(); i4++) {
                    int length2 = roaVar.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((dl1) roaVar.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < roaVar.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > roaVar.a.length / 2.0f) {
                        arrayList.add((dl1) roaVar.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    roaVar.d.remove((dl1) obj);
                }
            }
            int length3 = ((dl1) roaVar.d.get(0)).a.length;
            int size3 = roaVar.d.size();
            roaVar.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = roaVar.l;
                if (i8 >= length3) {
                    new u38(jArr4);
                    return roaVar;
                }
                jArr4[i8] = 0;
                for (int i9 = 0; i9 < size3; i9++) {
                    long[] jArr5 = roaVar.l;
                    jArr5[i8] = jArr5[i8] + ((dl1) roaVar.d.get(i9)).a[i8];
                }
                i8++;
            }
        }
    }

    public static hza m0(jzc jzcVar, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (jzcVar == null || (jzcVar instanceof mzc)) {
            return null;
        }
        hza hzaVar = new hza(str, i);
        hzaVar.m = z;
        if (jzcVar instanceof kzc) {
            try {
                el1 l0 = l0(new JSONObject(((kzc) jzcVar).json.data), i, z);
                hzaVar.d = l0;
                if (l0 != null) {
                    l0.h = jzcVar.rate;
                }
                hzaVar.g = ((kzc) jzcVar).zoom_token;
                if (l0 == null || (jArr2 = l0.a) == null || jArr2.length < 2) {
                    hzaVar.l = true;
                }
                if (i == 4 && l0 != null && (jArr = l0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    hzaVar.e = new roa(l0, j);
                    hzaVar.c = j;
                    return hzaVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (jzcVar instanceof lzc) {
            hzaVar.f = ((lzc) jzcVar).token;
        }
        return hzaVar;
    }

    public static void v0(hza hzaVar, ArrayList arrayList, gwe gweVar) {
        el1 el1Var;
        if (hzaVar == null || (el1Var = hzaVar.d) == null) {
            return;
        }
        ArrayList arrayList2 = el1Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            dl1 dl1Var = (dl1) obj;
            int i2 = dl1Var.g;
            if (i2 >= 0) {
                if (!eve.e1(i2)) {
                    eve.z1(dl1Var.g, eve.I == eve.J ? dl1Var.i : dl1Var.h, false);
                    eve.Zl[dl1Var.g] = dl1Var.h;
                }
                arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, gweVar, dl1Var.g));
            }
        }
    }

    public final void A0() {
        eu5 eu5Var;
        eu5 eu5Var2;
        eu5 eu5Var3;
        eu5 eu5Var4;
        eu5 eu5Var5 = this.W;
        if (eu5Var5 != null) {
            int childCount = eu5Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                eu5Var = this.W;
                if (i2 >= childCount) {
                    break;
                }
                w0(eu5Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = eu5Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                eu5Var2 = this.W;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                w0(eu5Var2.Z(i3));
                i3++;
            }
            int cachedChildCount = eu5Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                eu5Var3 = this.W;
                if (i4 >= cachedChildCount) {
                    break;
                }
                w0(eu5Var3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = eu5Var3.getAttachedScrapChildCount();
            while (true) {
                eu5Var4 = this.W;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                w0(eu5Var4.R(i));
                i++;
            }
            eu5Var4.getRecycledViewPool().a();
        }
        fh0 fh0Var = this.d0;
        if (fh0Var != null) {
            fh0Var.b = true;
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
        zj1 zj1Var = this.n0;
        if (zj1Var != null && zj1Var.getParent() == this.l0) {
            zj1 zj1Var2 = this.n0;
            if (zj1Var2.getVisibility() == 0 && zj1Var2.b1.getVisibility() != 0) {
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
                wn0 wn0Var = this.q0;
                this.o0.setTranslationY((-(1.0f - ((wn0Var != null ? wn0Var.e : 0.0f) * f))) * pm.M(44.0f));
            }
        }
        z = false;
        if (z) {
        }
        this.p0.setVisibility((z || f <= 0.0f) ? 4 : 0);
        wn0 wn0Var2 = this.q0;
        this.o0.setTranslationY((-(1.0f - ((wn0Var2 != null ? wn0Var2.e : 0.0f) * f))) * pm.M(44.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.j7));
        hashSet.add(Integer.valueOf(eve.p6));
        hashSet.add(Integer.valueOf(eve.o6));
        hashSet.add(Integer.valueOf(eve.g6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.ak));
        hashSet.add(Integer.valueOf(eve.r6));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.b5));
        hashSet.add(Integer.valueOf(eve.Mj));
        hashSet.add(Integer.valueOf(eve.Lj));
        hashSet.add(Integer.valueOf(eve.Kj));
        hashSet.add(Integer.valueOf(eve.Jj));
        hashSet.add(Integer.valueOf(eve.Ij));
        hashSet.add(Integer.valueOf(eve.Hj));
        hashSet.add(Integer.valueOf(eve.d5));
        hashSet.add(Integer.valueOf(eve.u6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        tza tzaVar = this;
        byte b = 1;
        tzaVar.setHasOwnBackground(true);
        tzaVar.d0 = new fh0((ave) null);
        rd7 w1 = rd7.w1(tzaVar.currentAccount);
        long j = tzaVar.b;
        jlb O0 = w1.O0(Long.valueOf(j));
        nlb P0 = rd7.w1(tzaVar.currentAccount).P0(j);
        boolean z = P0 != null && P0.can_view_stats;
        boolean R = lc2.R(O0);
        boolean z2 = P0 != null && (P0.can_view_revenue || P0.can_view_stars_revenue);
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(r25.c(context, tzaVar.resourceProvider, q25.N, 2131744300));
        }
        arrayList.add(r25.c(context, tzaVar.resourceProvider, q25.T, 2131753118));
        if (z2) {
            arrayList.add(r25.c(context, tzaVar.resourceProvider, q25.U, 2131748008));
        }
        tzaVar.u0 = (r25[]) arrayList.toArray(new r25[0]);
        el6 el6Var = new el6(context, tzaVar.resourceProvider);
        tzaVar.s0 = el6Var;
        el6Var.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
        tzaVar.s0.setMaxWidth(pm.M(344.0f));
        tzaVar.s0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        tzaVar.t0 = frameLayout2;
        frameLayout2.setOnClickListener(new t20(b));
        tzaVar.t0.addView(tzaVar.s0, f2i.e(-1, 72, 81));
        tzaVar.t0.setClipToPadding(false);
        int i2 = 0;
        while (true) {
            r25[] r25VarArr = tzaVar.u0;
            if (i2 >= r25VarArr.length) {
                break;
            }
            r25 r25Var = r25VarArr[i2];
            r25Var.setOnClickListener(new v0(tzaVar, i2, (byte) 28));
            tzaVar.s0.addView(tzaVar.u0[i2]);
            tzaVar.s0.j(r25Var, true, false);
            i2++;
        }
        tzaVar.l0 = new vya(tzaVar, tzaVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            mh1 mh1Var = new mh1(tzaVar, -j, tzaVar.getResourceProvider());
            tzaVar.m0 = mh1Var;
            mh1Var.J.setCaptureSectionsDecoratorAllowed(true);
            tzaVar.glassEngine.b(tzaVar.m0.J);
        }
        if (z2) {
            frameLayout = frameLayout3;
            i = -1;
            zj1 zj1Var = new zj1(tzaVar.getParentActivity(), tzaVar, tzaVar.currentAccount, -j, tzaVar.getResourceProvider(), tzaVar.glassEngine, lc2.V(O0) && P0.can_view_revenue, P0.can_view_stars_revenue);
            tzaVar = tzaVar;
            tzaVar.n0 = zj1Var;
            zj1Var.a1.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z3 = z;
        FrameLayout frameLayout4 = frameLayout;
        tzaVar.l0.setAdapter(new wya(tzaVar, z3, R, z2, frameLayout4));
        boolean z4 = tzaVar.r0;
        boolean z5 = R && !z4;
        tzaVar.c = z5;
        if (z5) {
            if (tzaVar.g0) {
                tzaVar.l0.setPosition(z3 ? 1 : 0);
            } else if (tzaVar.h0) {
                tzaVar.l0.setPosition(((z4 || !R) ? 0 : 1) + (z3 ? 1 : 0));
            }
        }
        tzaVar.x0(tzaVar.l0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(tzaVar.getParentActivity());
        frameLayout5.addView(tzaVar.l0, f2i.g());
        View view = new View(context);
        tzaVar.o0 = view;
        frameLayout5.addView(view, f2i.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        tzaVar.p0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(tzaVar.p0, f2i.g());
        frameLayout5.addView(tzaVar.simpleActionBar);
        if (tzaVar.c) {
            tzaVar.setBulletinDelegate(new j00((byte) 13));
            tzaVar.t0.setBackground(tzaVar.getBaseSimpleGlass().d(tzaVar.t0));
            frameLayout5.addView(tzaVar.t0, f2i.e(i, -2, 80));
        }
        tzaVar.fragmentView = frameLayout5;
        eu5 eu5Var = new eu5(b, context, tzaVar);
        tzaVar.W = eu5Var;
        eu5Var.setCaptureSectionsDecoratorAllowed(true);
        tzaVar.W.setSections(true);
        tzaVar.W.setClipToPadding(false);
        tzaVar.glassEngine.b(tzaVar.W);
        tzaVar.W.z1();
        LinearLayout linearLayout = new LinearLayout(context);
        tzaVar.e0 = linearLayout;
        linearLayout.setOrientation(1);
        p39 p39Var = new p39(context);
        tzaVar.Z = p39Var;
        p39Var.setAutoRepeat(true);
        tzaVar.Z.f(R.raw.statistic_preload, jq7.E1, jq7.E1, null);
        tzaVar.Z.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        int i3 = eve.xj;
        fwe.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        textView.setText(md6.M0(2131748413, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i4 = eve.yj;
        fwe.X(textView2, i4, null);
        textView2.setTag(Integer.valueOf(i4));
        textView2.setText(md6.M0(2131748412, null));
        textView2.setGravity(1);
        tzaVar.e0.addView(tzaVar.Z, f2i.t(jq7.E1, jq7.E1, 1, 0, 0, 0, 20));
        tzaVar.e0.addView(textView, f2i.t(-2, -2, 1, 0, 0, 0, 10));
        tzaVar.e0.addView(textView2, f2i.r(-2, -2, 1));
        frameLayout4.addView(tzaVar.e0, f2i.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        bza bzaVar = tzaVar.a0;
        if (bzaVar == null) {
            bzaVar = new bza(tzaVar);
            tzaVar.a0 = bzaVar;
        }
        tzaVar.W.setAdapter(bzaVar);
        h66 h66Var = new h66();
        tzaVar.X = h66Var;
        tzaVar.W.setLayoutManager(h66Var);
        tzaVar.b0 = new xya();
        tzaVar.W.setItemAnimator(null);
        tzaVar.W.l(new uha(tzaVar, (byte) 7));
        tzaVar.W.setOnItemClickListener(new k09(tzaVar, (byte) 17));
        tzaVar.W.setOnItemLongClickListener(new uya(tzaVar));
        frameLayout4.addView(tzaVar.W);
        tzaVar.V = new x72(context, null, false, null);
        jlb O02 = tzaVar.getMessagesController().O0(Long.valueOf(j));
        tzaVar.V.setChatAvatar(O02);
        tzaVar.simpleActionBar.setBackButtonDrawable(new ye0(false));
        tzaVar.simpleActionBar.setTitle(O02 == null ? "" : O02.title);
        tzaVar.simpleActionBar.setActionBarMenuOnItemClick(new yk8(tzaVar, (byte) 24));
        tzaVar.V.i(eve.v0(null, i3, false), eve.v0(null, i4, false));
        boolean z6 = tzaVar.E0;
        wq9 wq9Var = tzaVar.I0;
        if (z6) {
            tzaVar.e0.setAlpha(0.0f);
            pm.i3(wq9Var, 500L);
            tzaVar.e0.setVisibility(0);
            tzaVar.W.setVisibility(8);
        } else {
            pm.r(wq9Var);
            tzaVar.e0.setVisibility(8);
            tzaVar.W.setVisibility(0);
        }
        zm0 c = tzaVar.getBaseSimpleGlass().c.c(tzaVar.s0, n3h.g(tzaVar.resourceProvider), false);
        qm8.s(c, pm.M(28.0f), 7.666f);
        tzaVar.s0.setBackground(c);
        tzaVar.glassEngine.c(tzaVar.l0);
        wh0 baseSimpleGlass = tzaVar.getBaseSimpleGlass();
        vya vyaVar = tzaVar.l0;
        sja sjaVar = tzaVar.simpleActionBar;
        ave aveVar = tzaVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = vyaVar;
        baseSimpleGlass.a.c(vyaVar);
        baseSimpleGlass.l(frameLayout5, sjaVar, aveVar);
        tzaVar.q0 = new wn0(0, new uya(tzaVar), q33.h, 380L, false);
        zj1 zj1Var2 = tzaVar.n0;
        if (zj1Var2 != null) {
            wh0 baseSimpleGlass2 = tzaVar.getBaseSimpleGlass();
            View view2 = zj1Var2.d1.e;
            zm0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(n3h.m(zj1Var2.q0));
            c2.r(pm.M(9.66f));
            c2.s(pm.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = tzaVar.n0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            pm.F2(transactionTabs);
            tzaVar.p0.addView(transactionTabs, layoutParams);
            tzaVar.n0.setTabsPinnedChangedListener(new kqa((Object) tzaVar, (byte) 12));
            tzaVar.q0.a(tzaVar.n0.i0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new gc(tzaVar, (byte) 11));
        tzaVar.getBaseSimpleGlass().p = new ai3(tzaVar, frameLayout5, new df(frameLayout5, (byte) 2), b);
        tzaVar.getBaseSimpleGlass().o = null;
        tzaVar.simpleActionBar.setBackground(null);
        tzaVar.o0.setBackground(tzaVar.getBaseSimpleGlass().b(tzaVar.o0));
        pm.F2(tzaVar.V.e);
        frameLayout5.addView(tzaVar.V.e, f2i.e(42, 42, 53));
        tzaVar.j0();
        tzaVar.fragmentView.setBackgroundColor(tzaVar.getThemedColor(eve.U6));
        tzaVar.F0 = new iza(tzaVar.a0, tzaVar.X);
        return tzaVar.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        int i3 = 0;
        if (i == jq7.G5) {
            if (((g3b) objArr[0]) == this.G0) {
                u0();
                z0();
                if (this.a0 != null) {
                    this.W.setItemAnimator(null);
                    this.F0.e();
                    return;
                }
                return;
            }
            return;
        }
        if (i == jq7.Y2) {
            if (getParentLayout() != null) {
                jlb jlbVar = (jlb) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                e eVar = fragmentStack.size() >= 2 ? (e) op1.n(2, fragmentStack) : null;
                if (eVar instanceof b92) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                e eVar2 = fragmentStack2.size() >= 2 ? (e) op1.n(2, fragmentStack2) : null;
                if (!booleanValue) {
                    finishFragment();
                    if (eVar2 instanceof ProfileActivity) {
                        q3h.f(eVar2, jlbVar, false);
                        return;
                    }
                    return;
                }
                e eVar3 = fragmentStack2.size() >= 3 ? (e) op1.n(3, fragmentStack2) : null;
                if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                }
                finishFragment();
                if (eVar3 instanceof ku1) {
                    q3h.f(eVar3, jlbVar, true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != jq7.C) {
            if (i == jq7.V) {
                nlb nlbVar = (nlb) objArr[0];
                if (nlbVar.id == this.b && this.a == null) {
                    this.a = nlbVar;
                    t0();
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
                n57 n57Var = (n57) arrayList2.get(i4);
                int i5 = this.w0.get(n57Var.j1(), -1);
                if (i5 >= 0 && ((rza) arrayList.get(i5)).b() == n57Var.j1()) {
                    if (n57Var.Z) {
                        arrayList3.add((rza) arrayList.get(i5));
                    } else {
                        ((rza) arrayList.get(i5)).b = n57Var;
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
                rza rzaVar = (rza) arrayList.get(i3);
                if (rzaVar.b == null) {
                    this.v0 = rzaVar.b();
                    break;
                } else {
                    arrayList4.add(rzaVar);
                    i3++;
                }
            }
            if (arrayList4.size() < 20) {
                s0();
            }
            z0();
            if (this.a0 != null) {
                this.W.setItemAnimator(null);
                this.F0.e();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        p20 p20Var = new p20(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new hwe(this.W, 0, new Class[]{gl1.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.d5));
        if (this.f0) {
            while (i < 6) {
                v0(i == 0 ? this.d : i == 1 ? this.L : i == 2 ? this.M : i == 3 ? this.N : i == 4 ? this.O : this.P, arrayList, p20Var);
                i++;
            }
        } else {
            while (i < 12) {
                v0(i == 0 ? this.d : i == 1 ? this.h : i == 2 ? this.n : i == 3 ? this.r : i == 4 ? this.s : i == 5 ? this.w : i == 6 ? this.y : i == 7 ? this.e : i == 8 ? this.x : i == 9 ? this.H : i == 10 ? this.I : this.J, arrayList, p20Var);
                i++;
            }
        }
        return arrayList;
    }

    public final void i0() {
        py pyVar = this.c0;
        if (pyVar != null) {
            pyVar.b = true;
        }
        int childCount = this.W.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.W.getChildAt(i);
            if (childAt instanceof yya) {
                ((yya) childAt).b.x0.d(false, true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return im2.h(eve.v0(null, eve.X5, false)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        vya vyaVar;
        if (motionEvent != null && this.n0 != null && (vyaVar = this.l0) != null) {
            View currentView = vyaVar.getCurrentView();
            zj1 zj1Var = this.n0;
            if (currentView == zj1Var && zj1Var.H((motionEvent.getX() - this.l0.getX()) - this.n0.getX(), (motionEvent.getY() - this.l0.getY()) - this.n0.getY())) {
                return false;
            }
        }
        vya vyaVar2 = this.l0;
        if (vyaVar2 == null || (vyaVar2.b == 0 && vyaVar2.c == 1.0f)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void j0() {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.o0 != null) {
            int M = pm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.o0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.o0.setLayoutParams(layoutParams);
            }
            B0();
        }
        int M2 = this.c ? pm.M(72.0f) : 0;
        pm.A3(this.V.e, 0, ((a.getCurrentActionBarHeight() - pm.M(42.0f)) / 2) + this.mSystemInsets.b, pm.M(6.0f), 0);
        this.t0.setPadding(0, 0, 0, this.mSystemInsets.d);
        eu5 eu5Var = this.W;
        if (eu5Var != null) {
            wr5 wr5Var = this.mSystemInsets;
            wh0.i(eu5Var, wr5Var.b, wr5Var.d, currentActionBarHeight, M2);
        }
        mh1 mh1Var = this.m0;
        if (mh1Var != null) {
            a89 a89Var = mh1Var.J;
            wr5 wr5Var2 = this.mSystemInsets;
            wh0.i(a89Var, wr5Var2.b, wr5Var2.d, currentActionBarHeight, M2);
        }
        zj1 zj1Var = this.n0;
        if (zj1Var != null) {
            wr5 wr5Var3 = this.mSystemInsets;
            int i = wr5Var3.b;
            int i2 = wr5Var3.d;
            zj1Var.X0 = i;
            zj1Var.Y0 = i2;
            zj1Var.Z0 = M2;
            int z = b50.z(48.0f, i, -pm.M(8.0f));
            int z2 = b50.z(48.0f, i2, -pm.M(8.0f));
            ogf ogfVar = zj1Var.a1;
            pm.A3(ogfVar, 0, z, 0, z2);
            ogfVar.setPadding(ogfVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i) - z, ogfVar.getPaddingRight(), (i2 + M2) - z2);
            zj1Var.A(-z, -z2);
            zj1Var.C();
            zj1Var.requestLayout();
            zj1Var.invalidate();
        }
    }

    public final void n0(hza[] hzaVarArr) {
        bza bzaVar = this.a0;
        if (bzaVar != null) {
            bzaVar.E();
            this.W.setItemAnimator(null);
            this.a0.f();
        }
        this.E0 = false;
        LinearLayout linearLayout = this.e0;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        pm.r(this.I0);
        this.e0.animate().alpha(0.0f).setDuration(230L).setListener(new qna(this, (byte) 3));
        this.W.setVisibility(0);
        this.W.setAlpha(0.0f);
        this.W.animate().alpha(1.0f).setDuration(230L).start();
        for (hza hzaVar : hzaVarArr) {
            if (hzaVar != null && hzaVar.d == null && hzaVar.f != null) {
                hzaVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new jp1(this, hzaVar, (byte) 1));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        f8a f8aVar = this.J0;
        if (f8aVar != null) {
            f8aVar.c();
            this.J0 = null;
        }
        jq7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        f8a f8aVar2 = new f8a(notificationCenter, this);
        f8aVar2.d(jq7.C);
        f8aVar2.d(jq7.V);
        f8aVar2.d(jq7.Y2);
        f8aVar2.d(jq7.G5);
        this.J0 = f8aVar2;
        o3b S1 = getMessagesController().S1();
        long j = this.b;
        g3b z = S1.z(2, -1, -j, true);
        this.G0 = z;
        if (z != null) {
            this.H0 = z.o();
        }
        if (this.a != null) {
            t0();
        } else {
            rd7.w1(this.currentAccount).h3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        f8a f8aVar = this.J0;
        if (f8aVar != null) {
            f8aVar.c();
            this.J0 = null;
        }
        bf[] bfVarArr = this.k0;
        bf bfVar = bfVarArr[0];
        if (bfVar != null) {
            bfVar.dismiss();
            bfVarArr[0] = null;
        }
        g3b g3bVar = this.G0;
        if (g3bVar != null) {
            g3bVar.z(this.H0);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        j0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            x72 x72Var = this.V;
            if (x72Var != null) {
                x72Var.i(eve.v0(null, eve.xj, false), eve.v0(null, eve.yj, false));
            }
            A0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void p0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        byte b = 1;
        if (tLObject instanceof und) {
            ArrayList<a9c> arrayList2 = ((und) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new n57(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().p1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        pm.h3(new sya(this, arrayList, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v94 */
    public final void r0(TLObject tLObject) {
        final tza tzaVar;
        ?? r10;
        String str;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str3;
        int i = 10;
        if (tLObject instanceof wsd) {
            wsd wsdVar = (wsd) tLObject;
            final hza[] hzaVarArr = {m0(wsdVar.iv_interactions_graph, md6.M0(2131748915, "IVInteractionsChartTitle"), 1, false), m0(wsdVar.followers_graph, md6.M0(2131750528, "FollowersChartTitle"), 0, false), m0(wsdVar.top_hours_graph, md6.M0(2131743383, "TopHoursChartTitle"), 0, false), m0(wsdVar.interactions_graph, md6.M0(2131742877, "ViewsAndSharesChartTitle"), 1, false), m0(wsdVar.growth_graph, md6.M0(2131749017, "GrowthChartTitle"), 0, false), m0(wsdVar.views_by_source_graph, md6.M0(2131742876, "ViewsBySourceChartTitle"), 2, false), m0(wsdVar.new_followers_by_source_graph, md6.M0(2131747875, "NewFollowersBySourceChartTitle"), 2, false), m0(wsdVar.languages_graph, md6.M0(2131748677, "LanguagesChartTitle"), 4, true), m0(wsdVar.mute_graph, md6.M0(2131747452, "NotificationsChartTitle"), 0, false), m0(wsdVar.reactions_by_emotion_graph, md6.M0(2131745916, "ReactionsByEmotionChartTitle"), 2, false), m0(wsdVar.story_interactions_graph, md6.M0(2131744038, "StoryInteractionsChartTitle"), 1, false), m0(wsdVar.story_reactions_by_emotion_graph, md6.M0(2131743865, "StoryReactionsByEmotionChartTitle"), 2, false)};
            hza hzaVar = hzaVarArr[2];
            if (hzaVar != null) {
                hzaVar.n = true;
            }
            pza pzaVar = new pza();
            f8a a = pza.a(wsdVar.reactions_per_post);
            str2 = "+";
            pzaVar.o = md6.M0(2131745909, "ReactionsPerPost");
            pzaVar.p = (String) a.a;
            pzaVar.q = (String) a.d;
            pzaVar.r = ((Boolean) a.b).booleanValue();
            pzaVar.s = ((Boolean) a.c).booleanValue();
            f8a a2 = pza.a(wsdVar.reactions_per_story);
            pzaVar.t = md6.M0(2131745908, "ReactionsPerStory");
            pzaVar.u = (String) a2.a;
            pzaVar.v = (String) a2.d;
            pzaVar.w = ((Boolean) a2.b).booleanValue();
            pzaVar.x = ((Boolean) a2.c).booleanValue();
            f8a a3 = pza.a(wsdVar.views_per_story);
            pzaVar.y = md6.M0(2131742874, "ViewsPerStory");
            pzaVar.z = (String) a3.a;
            pzaVar.A = (String) a3.d;
            pzaVar.B = ((Boolean) a3.b).booleanValue();
            pzaVar.C = ((Boolean) a3.c).booleanValue();
            f8a a4 = pza.a(wsdVar.shares_per_story);
            pzaVar.D = md6.M0(2131744920, "SharesPerStory");
            pzaVar.E = (String) a4.a;
            pzaVar.F = (String) a4.d;
            pzaVar.G = ((Boolean) a4.b).booleanValue();
            pzaVar.H = ((Boolean) a4.c).booleanValue();
            hzc hzcVar = wsdVar.followers;
            String str4 = "TopHoursChartTitle";
            double d = hzcVar.current;
            double d2 = hzcVar.previous;
            int i2 = (int) (d - d2);
            float abs = d2 == 0.0d ? 0.0f : Math.abs((i2 / ((float) d2)) * 100.0f);
            pzaVar.a = md6.M0(2131750528, "FollowersChartTitle");
            pzaVar.b = pm.p0((int) wsdVar.followers.current, 0);
            if (i2 == 0 || abs == 0.0f) {
                pzaVar.c = "";
            } else {
                int i3 = (int) abs;
                if (abs == i3) {
                    Locale locale = Locale.ENGLISH;
                    pzaVar.c = ((i2 > 0 ? str2 : "") + pm.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    pzaVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i2 > 0 ? str2 : "") + pm.p0(i2, 0), Float.valueOf(abs), "%");
                }
            }
            pzaVar.d = i2 >= 0;
            hzc hzcVar2 = wsdVar.shares_per_post;
            double d3 = hzcVar2.current;
            double d4 = hzcVar2.previous;
            int i4 = (int) (d3 - d4);
            float abs2 = d4 == 0.0d ? 0.0f : Math.abs((i4 / ((float) d4)) * 100.0f);
            pzaVar.i = md6.M0(2131744921, "SharesPerPost");
            pzaVar.j = pm.p0((int) wsdVar.shares_per_post.current, 0);
            if (i4 == 0 || abs2 == 0.0f) {
                pzaVar.k = "";
            } else {
                int i5 = (int) abs2;
                if (abs2 == i5) {
                    Locale locale2 = Locale.ENGLISH;
                    pzaVar.k = ((i4 > 0 ? str2 : "") + pm.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    pzaVar.k = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i4 > 0 ? str2 : "") + pm.p0(i4, 0), Float.valueOf(abs2), "%");
                }
            }
            pzaVar.l = i4 >= 0;
            hzc hzcVar3 = wsdVar.views_per_post;
            double d5 = hzcVar3.current;
            double d6 = hzcVar3.previous;
            int i6 = (int) (d5 - d6);
            float abs3 = d6 == 0.0d ? 0.0f : Math.abs((i6 / ((float) d6)) * 100.0f);
            pzaVar.e = md6.M0(2131742875, "ViewsPerPost");
            pzaVar.f = pm.p0((int) wsdVar.views_per_post.current, 0);
            if (i6 == 0 || abs3 == 0.0f) {
                pzaVar.g = "";
            } else {
                int i7 = (int) abs3;
                if (abs3 == i7) {
                    Locale locale3 = Locale.ENGLISH;
                    pzaVar.g = ((i6 > 0 ? str2 : "") + pm.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    pzaVar.g = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i6 > 0 ? str2 : "") + pm.p0(i6, 0), Float.valueOf(abs3), "%");
                }
            }
            pzaVar.h = i6 >= 0;
            qzc qzcVar = wsdVar.enabled_notifications;
            float f = (float) ((qzcVar.part / qzcVar.total) * 100.0d);
            pzaVar.m = md6.M0(2131751066, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale4 = Locale.ENGLISH;
                pzaVar.n = op1.o(i8, "%");
            } else {
                pzaVar.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            tzaVar = this;
            tzaVar.f = pzaVar;
            izc izcVar = wsdVar.period;
            tzaVar.i0 = izcVar.max_date * 1000;
            tzaVar.j0 = izcVar.min_date * 1000;
            ArrayList arrayList3 = tzaVar.y0;
            arrayList3.clear();
            ArrayList arrayList4 = new ArrayList();
            ArrayList<woc> arrayList5 = wsdVar.recent_posts_interactions;
            int size = arrayList5.size();
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                woc wocVar = arrayList5.get(i11);
                int i12 = i11 + 1;
                ArrayList<woc> arrayList6 = arrayList5;
                woc wocVar2 = wocVar;
                int i13 = size;
                rza rzaVar = new rza();
                rzaVar.a = wocVar2;
                if (wocVar2 instanceof xoc) {
                    arrayList3.add(rzaVar);
                    str3 = str4;
                    tzaVar.w0.put(rzaVar.b(), i9);
                    i9++;
                } else {
                    str3 = str4;
                }
                if (wocVar2 instanceof yoc) {
                    arrayList4.add(Integer.valueOf(rzaVar.b()));
                    tzaVar.A0.add(rzaVar);
                    tzaVar.x0.put(rzaVar.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str4 = str3;
            }
            str = str4;
            pm.h3(new sya(tzaVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((rza) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                hg7 messagesStorage = tzaVar.getMessagesStorage();
                long j = -tzaVar.b;
                int i14 = tzaVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new re7(messagesStorage, yze.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, j, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            final Object[] objArr = 0 == true ? 1 : 0;
            pm.h3(new Runnable(tzaVar) { // from class: tya
                public final /* synthetic */ tza b;

                {
                    this.b = tzaVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr;
                    hza[] hzaVarArr2 = hzaVarArr;
                    tza tzaVar2 = this.b;
                    tzaVar2.getClass();
                    switch (b2) {
                        case 0:
                            tzaVar2.r = hzaVarArr2[0];
                            tzaVar2.h = hzaVarArr2[1];
                            tzaVar2.e = hzaVarArr2[2];
                            tzaVar2.n = hzaVarArr2[3];
                            tzaVar2.d = hzaVarArr2[4];
                            tzaVar2.s = hzaVarArr2[5];
                            tzaVar2.w = hzaVarArr2[6];
                            tzaVar2.x = hzaVarArr2[7];
                            tzaVar2.y = hzaVarArr2[8];
                            tzaVar2.H = hzaVarArr2[9];
                            tzaVar2.I = hzaVarArr2[10];
                            tzaVar2.J = hzaVarArr2[11];
                            tzaVar2.n0(hzaVarArr2);
                            break;
                        default:
                            tzaVar2.d = hzaVarArr2[0];
                            tzaVar2.L = hzaVarArr2[1];
                            tzaVar2.M = hzaVarArr2[2];
                            tzaVar2.N = hzaVarArr2[3];
                            tzaVar2.O = hzaVarArr2[4];
                            tzaVar2.P = hzaVarArr2[5];
                            tzaVar2.e = hzaVarArr2[6];
                            tzaVar2.Q = hzaVarArr2[7];
                            tzaVar2.n0(hzaVarArr2);
                            break;
                    }
                }
            });
        } else {
            tzaVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof xsd) {
            xsd xsdVar = (xsd) tLObject;
            hza m0 = m0(xsdVar.growth_graph, md6.M0(2131749017, "GrowthChartTitle"), r10, r10);
            hza m02 = m0(xsdVar.members_graph, md6.M0(2131749069, "GroupMembersChartTitle"), r10, r10);
            hza m03 = m0(xsdVar.new_members_by_source_graph, md6.M0(2131747872, "NewMembersBySourceChartTitle"), 2, r10);
            hza m04 = m0(xsdVar.languages_graph, md6.M0(2131748224, "MembersLanguageChartTitle"), 4, true);
            hza m05 = m0(xsdVar.messages_graph, md6.M0(2131748063, "MessagesChartTitle"), 2, r10);
            hza m06 = m0(xsdVar.actions_graph, md6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            hza m07 = m0(xsdVar.top_hours_graph, md6.M0(2131743383, str), r10, r10);
            hza m08 = m0(xsdVar.weekdays_graph, md6.M0(2131743384, "TopDaysOfWeekChartTitle"), 4, r10);
            final hza[] hzaVarArr2 = new hza[8];
            hzaVarArr2[r10] = m0;
            hzaVarArr2[1] = m02;
            hzaVarArr2[2] = m03;
            hzaVarArr2[3] = m04;
            hzaVarArr2[4] = m05;
            hzaVarArr2[5] = m06;
            hzaVarArr2[6] = m07;
            hzaVarArr2[7] = m08;
            hza hzaVar2 = hzaVarArr2[6];
            if (hzaVar2 != null) {
                hzaVar2.n = true;
            }
            hza hzaVar3 = hzaVarArr2[7];
            if (hzaVar3 != null) {
                hzaVar3.o = true;
            }
            qza qzaVar = new qza();
            hzc hzcVar4 = xsdVar.members;
            double d7 = hzcVar4.current;
            double d8 = hzcVar4.previous;
            int i15 = (int) (d7 - d8);
            float abs4 = d8 == 0.0d ? 0.0f : Math.abs((i15 / ((float) d8)) * 100.0f);
            qzaVar.a = md6.M0(2131748223, "MembersOverviewTitle");
            qzaVar.b = pm.p0((int) xsdVar.members.current, 0);
            if (i15 == 0 || abs4 == 0.0f) {
                qzaVar.c = "";
            } else {
                int i16 = (int) abs4;
                if (abs4 == i16) {
                    Locale locale5 = Locale.ENGLISH;
                    qzaVar.c = ((i15 > 0 ? str2 : "") + pm.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    qzaVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i15 > 0 ? str2 : "") + pm.p0(i15, 0), Float.valueOf(abs4), "%");
                }
            }
            qzaVar.d = i15 >= 0;
            hzc hzcVar5 = xsdVar.viewers;
            double d9 = hzcVar5.current;
            double d10 = hzcVar5.previous;
            int i17 = (int) (d9 - d10);
            float abs5 = d10 == 0.0d ? 0.0f : Math.abs((i17 / ((float) d10)) * 100.0f);
            qzaVar.i = md6.M0(2131742879, "ViewingMembers");
            qzaVar.j = pm.p0((int) xsdVar.viewers.current, 0);
            if (i17 == 0 || abs5 == 0.0f) {
                qzaVar.k = "";
            } else {
                Locale locale6 = Locale.ENGLISH;
                qzaVar.k = (i17 > 0 ? str2 : "") + pm.p0(i17, 0);
            }
            qzaVar.l = i17 >= 0;
            hzc hzcVar6 = xsdVar.posters;
            double d11 = hzcVar6.current;
            double d12 = hzcVar6.previous;
            int i18 = (int) (d11 - d12);
            float abs6 = d12 == 0.0d ? 0.0f : Math.abs((i18 / ((float) d12)) * 100.0f);
            qzaVar.m = md6.M0(2131746600, "PostingMembers");
            qzaVar.n = pm.p0((int) xsdVar.posters.current, 0);
            if (i18 == 0 || abs6 == 0.0f) {
                qzaVar.o = "";
            } else {
                Locale locale7 = Locale.ENGLISH;
                qzaVar.o = (i18 > 0 ? str2 : "") + pm.p0(i18, 0);
            }
            qzaVar.p = i18 >= 0;
            hzc hzcVar7 = xsdVar.messages;
            double d13 = hzcVar7.current;
            double d14 = hzcVar7.previous;
            int i19 = (int) (d13 - d14);
            float abs7 = d14 == 0.0d ? 0.0f : Math.abs((i19 / ((float) d14)) * 100.0f);
            qzaVar.e = md6.M0(2131748054, "MessagesOverview");
            qzaVar.f = pm.p0((int) xsdVar.messages.current, 0);
            if (i19 == 0 || abs7 == 0.0f) {
                qzaVar.g = "";
            } else {
                Locale locale8 = Locale.ENGLISH;
                qzaVar.g = (i19 > 0 ? str2 : "") + pm.p0(i19, 0);
            }
            qzaVar.h = i19 >= 0;
            tzaVar.K = qzaVar;
            izc izcVar2 = xsdVar.period;
            tzaVar.i0 = izcVar2.max_date * 1000;
            tzaVar.j0 = izcVar2.min_date * 1000;
            ArrayList<pzc> arrayList7 = xsdVar.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = xsdVar.top_posters.size();
                    arrayList = tzaVar.R;
                    arrayList2 = tzaVar.S;
                    if (i20 >= size3) {
                        break;
                    }
                    pzc pzcVar = xsdVar.top_posters.get(i20);
                    ArrayList<w8d> arrayList8 = xsdVar.users;
                    nza nzaVar = new nza();
                    nzaVar.a = nza.a(arrayList8, pzcVar.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = pzcVar.messages;
                    if (i21 > 0) {
                        sb.append(md6.G(i21, "messages", new Object[0]));
                    }
                    if (pzcVar.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(md6.a0("CharactersPerMessage", null, 2131752178, md6.G(pzcVar.avg_chars, "Characters", new Object[0])));
                    }
                    nzaVar.b = sb.toString();
                    int i22 = i;
                    if (arrayList2.size() < i22) {
                        arrayList2.add(nzaVar);
                    }
                    arrayList.add(nzaVar);
                    i20++;
                    i = i22;
                }
                if (arrayList.size() - arrayList2.size() < 2) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
            }
            ArrayList<nzc> arrayList9 = xsdVar.top_admins;
            if (arrayList9 != null && !arrayList9.isEmpty()) {
                for (int i23 = 0; i23 < xsdVar.top_admins.size(); i23++) {
                    nzc nzcVar = xsdVar.top_admins.get(i23);
                    ArrayList<w8d> arrayList10 = xsdVar.users;
                    nza nzaVar2 = new nza();
                    nzaVar2.a = nza.a(arrayList10, nzcVar.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = nzcVar.deleted;
                    if (i24 > 0) {
                        sb2.append(md6.G(i24, "Deletions", new Object[0]));
                    }
                    if (nzcVar.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(md6.G(nzcVar.banned, "Bans", new Object[0]));
                    }
                    if (nzcVar.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(md6.G(nzcVar.kicked, "Restrictions", new Object[0]));
                    }
                    nzaVar2.b = sb2.toString();
                    tzaVar.U.add(nzaVar2);
                }
            }
            ArrayList<ozc> arrayList11 = xsdVar.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < xsdVar.top_inviters.size(); i25++) {
                    ozc ozcVar = xsdVar.top_inviters.get(i25);
                    ArrayList<w8d> arrayList12 = xsdVar.users;
                    nza nzaVar3 = new nza();
                    nzaVar3.a = nza.a(arrayList12, ozcVar.user_id);
                    int i26 = ozcVar.invitations;
                    if (i26 > 0) {
                        nzaVar3.b = md6.G(i26, "Invitations", new Object[0]);
                    } else {
                        nzaVar3.b = "";
                    }
                    tzaVar.T.add(nzaVar3);
                }
            }
            final byte b2 = 1;
            pm.h3(new Runnable(tzaVar) { // from class: tya
                public final /* synthetic */ tza b;

                {
                    this.b = tzaVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    hza[] hzaVarArr22 = hzaVarArr2;
                    tza tzaVar2 = this.b;
                    tzaVar2.getClass();
                    switch (b22) {
                        case 0:
                            tzaVar2.r = hzaVarArr22[0];
                            tzaVar2.h = hzaVarArr22[1];
                            tzaVar2.e = hzaVarArr22[2];
                            tzaVar2.n = hzaVarArr22[3];
                            tzaVar2.d = hzaVarArr22[4];
                            tzaVar2.s = hzaVarArr22[5];
                            tzaVar2.w = hzaVarArr22[6];
                            tzaVar2.x = hzaVarArr22[7];
                            tzaVar2.y = hzaVarArr22[8];
                            tzaVar2.H = hzaVarArr22[9];
                            tzaVar2.I = hzaVarArr22[10];
                            tzaVar2.J = hzaVarArr22[11];
                            tzaVar2.n0(hzaVarArr22);
                            break;
                        default:
                            tzaVar2.d = hzaVarArr22[0];
                            tzaVar2.L = hzaVarArr22[1];
                            tzaVar2.M = hzaVarArr22[2];
                            tzaVar2.N = hzaVarArr22[3];
                            tzaVar2.O = hzaVarArr22[4];
                            tzaVar2.P = hzaVarArr22[5];
                            tzaVar2.e = hzaVarArr22[6];
                            tzaVar2.Q = hzaVarArr22[7];
                            tzaVar2.n0(hzaVarArr22);
                            break;
                    }
                }
            });
        }
    }

    public final void s0() {
        z2e z2eVar = new z2e();
        z2eVar.id = new ArrayList<>();
        ArrayList arrayList = this.y0;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = this.w0.get(this.v0); i2 < size; i2++) {
            if (((rza) arrayList.get(i2)).b == null) {
                z2eVar.id.add(rd7.l1(((rza) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        z2eVar.channel = rd7.w1(this.currentAccount).j1(this.b);
        this.D0 = true;
        getConnectionsManager().sendRequest(z2eVar, new qya(this, (byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t0() {
        ole oleVar;
        if (this.r0) {
            return;
        }
        boolean z = this.f0;
        long j = this.b;
        if (z) {
            ple pleVar = new ple();
            pleVar.channel = rd7.w1(this.currentAccount).j1(j);
            oleVar = pleVar;
        } else {
            ole oleVar2 = new ole();
            oleVar2.channel = rd7.w1(this.currentAccount).j1(j);
            oleVar = oleVar2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(oleVar, new qya(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void u0() {
        ArrayList arrayList = this.B0;
        arrayList.clear();
        ArrayList arrayList2 = this.A0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            rza rzaVar = (rza) obj;
            n57 f = this.G0.f(rzaVar.b());
            if (f != null) {
                rzaVar.b = f;
                arrayList.add(rzaVar);
            }
        }
        this.x0.clear();
        arrayList2.clear();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0(View view) {
        if (view instanceof yya) {
            return;
        }
        if (!(view instanceof uba) || this.W.h1()) {
            if (view instanceof gl1) {
                ((gl1) view).a();
                return;
            }
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof mm2) {
            mm2 mm2Var = (mm2) background;
            if ((mm2Var.a instanceof ColorDrawable) && mm2Var.b != null) {
                int v0 = eve.v0(null, eve.V6, false);
                if (this.K0 == null || this.L0 != v0) {
                    this.L0 = v0;
                    this.K0 = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                ((ColorDrawable) mm2Var.a).setColor(eve.v0(null, eve.U6, false));
                mm2Var.b.setColorFilter(this.K0);
                view.invalidate();
                return;
            }
        }
        mm2 mm2Var2 = new mm2(new ColorDrawable(eve.v0(null, eve.U6, false)), eve.Y0(org.telegram.messenger.a.b, R.drawable.greydivider, eve.V6), 0, 0);
        mm2Var2.x = true;
        view.setBackground(mm2Var2);
    }

    public final void x0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            r25[] r25VarArr = this.u0;
            if (i2 >= r25VarArr.length) {
                return;
            }
            r25VarArr[i2].f(i2 == i, z);
            i2++;
        }
    }

    public final void y0(boolean z, float f) {
        for (int i = 0; i < this.u0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            r25 r25Var = this.u0[i];
            r25Var.N = max;
            r25Var.M = z;
            r25Var.invalidate();
        }
        this.s0.invalidate();
    }

    public final void z0() {
        ArrayList arrayList = this.C0;
        arrayList.clear();
        arrayList.addAll(this.z0);
        arrayList.addAll(this.B0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$-CC.comparingLong(new pf((byte) 4))));
    }
}
