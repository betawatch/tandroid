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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sbb extends e implements ax7 {
    public final ArrayList A0;
    public final ArrayList B0;
    public final ArrayList C0;
    public boolean D0;
    public boolean E0;
    public gbb F0;
    public pfb G0;
    public fbb H;
    public int H0;
    public fbb I;
    public final oca I0;
    public fbb J;
    public zia J0;
    public pbb K;
    public PorterDuffColorFilter K0;
    public fbb L;
    public int L0;
    public fbb M;
    public fbb N;
    public fbb O;
    public fbb P;
    public fbb Q;
    public final ArrayList R;
    public final ArrayList S;
    public final ArrayList T;
    public final ArrayList U;
    public v92 V;
    public rz5 W;
    public xb6 X;
    public final ur Y;
    public lc9 Z;
    public dxb a;
    public yab a0;
    public final long b;
    public uab b0;
    public boolean c;
    public uy c0;
    public fbb d;
    public mh0 d0;
    public fbb e;
    public LinearLayout e0;
    public obb f;
    public final boolean f0;
    public final boolean g0;
    public fbb h;
    public final boolean h0;
    public long i0;
    public long j0;
    public final ze[] k0;
    public sab l0;
    public hi1 m0;
    public fbb n;
    public zk1 n0;
    public View o0;
    public FrameLayout p0;
    public fo0 q0;
    public fbb r;
    public final boolean r0;
    public fbb s;
    public ar6 s0;
    public FrameLayout t0;
    public h75[] u0;
    public int v0;
    public fbb w;
    public final SparseIntArray w0;
    public fbb x;
    public final SparseIntArray x0;
    public fbb y;
    public final ArrayList y0;
    public final ArrayList z0;

    public sbb(Bundle bundle) {
        super(bundle);
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.Y = new ur(50);
        this.k0 = new ze[1];
        this.v0 = -1;
        this.w0 = new SparseIntArray();
        this.x0 = new SparseIntArray();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.A0 = new ArrayList();
        this.B0 = new ArrayList();
        this.C0 = new ArrayList();
        this.E0 = true;
        this.I0 = new oca((Object) this, (byte) 6);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.f0 = bundle.getBoolean("is_megagroup", false);
        this.g0 = bundle.getBoolean("start_from_boosts", false);
        this.h0 = bundle.getBoolean("start_from_monetization", false);
        this.r0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().P0(j);
    }

    public static e m0(bxb bxbVar, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", bxbVar.id);
        bundle.putBoolean("is_megagroup", bxbVar.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        dxb P0 = mk7.w1(t9f.w0).P0(bxbVar.id);
        return (P0 == null || !(P0.can_view_stats || P0.can_view_stars_revenue)) ? new hq0(-bxbVar.id) : new sbb(bundle);
    }

    public static em1 n0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new em1(jSONObject);
        }
        if (i == 1) {
            return new it3(jSONObject);
        }
        if (i == 2) {
            b0b b0bVar = new b0b(jSONObject);
            int length = ((dm1) b0bVar.d.get(0)).a.length;
            int size = b0bVar.d.size();
            b0bVar.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = b0bVar.l;
                if (i2 >= length) {
                    b0bVar.m = new ul9(jArr);
                    return b0bVar;
                }
                jArr[i2] = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    long[] jArr2 = b0bVar.l;
                    jArr2[i2] = jArr2[i2] + ((dm1) b0bVar.d.get(i3)).a[i2];
                }
                i2++;
            }
        } else {
            if (i != 4) {
                return null;
            }
            f0b f0bVar = new f0b(jSONObject);
            if (z) {
                long[] jArr3 = new long[f0bVar.d.size()];
                int[] iArr = new int[f0bVar.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < f0bVar.d.size(); i4++) {
                    int length2 = f0bVar.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((dm1) f0bVar.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < f0bVar.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > f0bVar.a.length / 2.0f) {
                        arrayList.add((dm1) f0bVar.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    f0bVar.d.remove((dm1) obj);
                }
            }
            int length3 = ((dm1) f0bVar.d.get(0)).a.length;
            int size3 = f0bVar.d.size();
            f0bVar.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = f0bVar.l;
                if (i8 >= length3) {
                    new ul9(jArr4);
                    return f0bVar;
                }
                jArr4[i8] = 0;
                for (int i9 = 0; i9 < size3; i9++) {
                    long[] jArr5 = f0bVar.l;
                    jArr5[i8] = jArr5[i8] + ((dm1) f0bVar.d.get(i9)).a[i8];
                }
                i8++;
            }
        }
    }

    public static fbb o0(ytc ytcVar, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (ytcVar == null || (ytcVar instanceof buc)) {
            return null;
        }
        fbb fbbVar = new fbb(str, i);
        fbbVar.m = z;
        if (ytcVar instanceof ztc) {
            try {
                em1 n0 = n0(new JSONObject(((ztc) ytcVar).json.data), i, z);
                fbbVar.d = n0;
                if (n0 != null) {
                    n0.h = ytcVar.rate;
                }
                fbbVar.g = ((ztc) ytcVar).zoom_token;
                if (n0 == null || (jArr2 = n0.a) == null || jArr2.length < 2) {
                    fbbVar.l = true;
                }
                if (i == 4 && n0 != null && (jArr = n0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    fbbVar.e = new f0b(n0, j);
                    fbbVar.c = j;
                    return fbbVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (ytcVar instanceof auc) {
            fbbVar.f = ((auc) ytcVar).token;
        }
        return fbbVar;
    }

    public static void v0(fbb fbbVar, ArrayList arrayList, bne bneVar) {
        em1 em1Var;
        if (fbbVar == null || (em1Var = fbbVar.d) == null) {
            return;
        }
        ArrayList arrayList2 = em1Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            dm1 dm1Var = (dm1) obj;
            int i2 = dm1Var.g;
            if (i2 >= 0) {
                if (!yle.e1(i2)) {
                    yle.z1(dm1Var.g, yle.I == yle.J ? dm1Var.i : dm1Var.h, false);
                    yle.Zl[dm1Var.g] = dm1Var.h;
                }
                arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bneVar, dm1Var.g));
            }
        }
    }

    public final void A0() {
        rz5 rz5Var;
        rz5 rz5Var2;
        rz5 rz5Var3;
        rz5 rz5Var4;
        rz5 rz5Var5 = this.W;
        if (rz5Var5 != null) {
            int childCount = rz5Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                rz5Var = this.W;
                if (i2 >= childCount) {
                    break;
                }
                w0(rz5Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = rz5Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                rz5Var2 = this.W;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                w0(rz5Var2.Z(i3));
                i3++;
            }
            int cachedChildCount = rz5Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                rz5Var3 = this.W;
                if (i4 >= cachedChildCount) {
                    break;
                }
                w0(rz5Var3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = rz5Var3.getAttachedScrapChildCount();
            while (true) {
                rz5Var4 = this.W;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                w0(rz5Var4.R(i));
                i++;
            }
            rz5Var4.getRecycledViewPool().a();
        }
        mh0 mh0Var = this.d0;
        if (mh0Var != null) {
            mh0Var.b = true;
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
        zk1 zk1Var = this.n0;
        if (zk1Var != null && zk1Var.getParent() == this.l0) {
            zk1 zk1Var2 = this.n0;
            if (zk1Var2.getVisibility() == 0 && zk1Var2.b1.getVisibility() != 0) {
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
                this.o0.setTranslationY((-(1.0f - ((fo0Var != null ? fo0Var.e : 0.0f) * f))) * nm.M(44.0f));
            }
        }
        z = false;
        if (z) {
        }
        this.p0.setVisibility((z || f <= 0.0f) ? 4 : 0);
        fo0 fo0Var2 = this.q0;
        this.o0.setTranslationY((-(1.0f - ((fo0Var2 != null ? fo0Var2.e : 0.0f) * f))) * nm.M(44.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.j7));
        hashSet.add(Integer.valueOf(yle.p6));
        hashSet.add(Integer.valueOf(yle.o6));
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.ak));
        hashSet.add(Integer.valueOf(yle.r6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.b5));
        hashSet.add(Integer.valueOf(yle.Mj));
        hashSet.add(Integer.valueOf(yle.Lj));
        hashSet.add(Integer.valueOf(yle.Kj));
        hashSet.add(Integer.valueOf(yle.Jj));
        hashSet.add(Integer.valueOf(yle.Ij));
        hashSet.add(Integer.valueOf(yle.Hj));
        hashSet.add(Integer.valueOf(yle.d5));
        hashSet.add(Integer.valueOf(yle.u6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        sbb sbbVar = this;
        byte b = 1;
        sbbVar.setHasOwnBackground(true);
        sbbVar.d0 = new mh0((ule) null);
        mk7 w1 = mk7.w1(sbbVar.currentAccount);
        long j = sbbVar.b;
        bxb O0 = w1.O0(Long.valueOf(j));
        dxb P0 = mk7.w1(sbbVar.currentAccount).P0(j);
        boolean z = P0 != null && P0.can_view_stats;
        boolean R = qe2.R(O0);
        boolean z2 = P0 != null && (P0.can_view_revenue || P0.can_view_stars_revenue);
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(h75.c(context, sbbVar.resourceProvider, g75.N, 2131744312));
        }
        arrayList.add(h75.c(context, sbbVar.resourceProvider, g75.T, 2131753118));
        if (z2) {
            arrayList.add(h75.c(context, sbbVar.resourceProvider, g75.U, 2131748008));
        }
        sbbVar.u0 = (h75[]) arrayList.toArray(new h75[0]);
        ar6 ar6Var = new ar6(context, sbbVar.resourceProvider);
        sbbVar.s0 = ar6Var;
        ar6Var.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
        sbbVar.s0.setMaxWidth(nm.M(344.0f));
        sbbVar.s0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        sbbVar.t0 = frameLayout2;
        frameLayout2.setOnClickListener(new z20(b));
        sbbVar.t0.addView(sbbVar.s0, euh.e(-1, 72, 81));
        sbbVar.t0.setClipToPadding(false);
        int i2 = 0;
        while (true) {
            h75[] h75VarArr = sbbVar.u0;
            if (i2 >= h75VarArr.length) {
                break;
            }
            h75 h75Var = h75VarArr[i2];
            h75Var.setOnClickListener(new v0(sbbVar, i2, (byte) 28));
            sbbVar.s0.addView(sbbVar.u0[i2]);
            sbbVar.s0.j(h75Var, true, false);
            i2++;
        }
        sbbVar.l0 = new sab(sbbVar, sbbVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            hi1 hi1Var = new hi1(sbbVar, -j, sbbVar.getResourceProvider());
            sbbVar.m0 = hi1Var;
            hi1Var.J.setCaptureSectionsDecoratorAllowed(true);
            sbbVar.glassEngine.b(sbbVar.m0.J);
        }
        if (z2) {
            frameLayout = frameLayout3;
            i = -1;
            zk1 zk1Var = new zk1(sbbVar.getParentActivity(), sbbVar, sbbVar.currentAccount, -j, sbbVar.getResourceProvider(), sbbVar.glassEngine, qe2.V(O0) && P0.can_view_revenue, P0.can_view_stars_revenue);
            sbbVar = sbbVar;
            sbbVar.n0 = zk1Var;
            zk1Var.a1.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z3 = z;
        FrameLayout frameLayout4 = frameLayout;
        sbbVar.l0.setAdapter(new tab(sbbVar, z3, R, z2, frameLayout4));
        boolean z4 = sbbVar.r0;
        boolean z5 = R && !z4;
        sbbVar.c = z5;
        if (z5) {
            if (sbbVar.g0) {
                sbbVar.l0.setPosition(z3 ? 1 : 0);
            } else if (sbbVar.h0) {
                sbbVar.l0.setPosition(((z4 || !R) ? 0 : 1) + (z3 ? 1 : 0));
            }
        }
        sbbVar.x0(sbbVar.l0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(sbbVar.getParentActivity());
        frameLayout5.addView(sbbVar.l0, euh.g());
        View view = new View(context);
        sbbVar.o0 = view;
        frameLayout5.addView(view, euh.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        sbbVar.p0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(sbbVar.p0, euh.g());
        frameLayout5.addView(sbbVar.simpleActionBar);
        if (sbbVar.c) {
            sbbVar.setBulletinDelegate(new o00((byte) 13));
            sbbVar.t0.setBackground(sbbVar.getBaseSimpleGlass().d(sbbVar.t0));
            frameLayout5.addView(sbbVar.t0, euh.e(i, -2, 80));
        }
        sbbVar.fragmentView = frameLayout5;
        rz5 rz5Var = new rz5(b, context, sbbVar);
        sbbVar.W = rz5Var;
        rz5Var.setCaptureSectionsDecoratorAllowed(true);
        sbbVar.W.setSections(true);
        sbbVar.W.setClipToPadding(false);
        sbbVar.glassEngine.b(sbbVar.W);
        sbbVar.W.z1();
        LinearLayout linearLayout = new LinearLayout(context);
        sbbVar.e0 = linearLayout;
        linearLayout.setOrientation(1);
        lc9 lc9Var = new lc9(context);
        sbbVar.Z = lc9Var;
        lc9Var.setAutoRepeat(true);
        sbbVar.Z.f(R.raw.statistic_preload, ex7.E1, ex7.E1, null);
        sbbVar.Z.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        int i3 = yle.xj;
        ane.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        textView.setText(fj6.M0(2131748413, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i4 = yle.yj;
        ane.X(textView2, i4, null);
        textView2.setTag(Integer.valueOf(i4));
        textView2.setText(fj6.M0(2131748412, null));
        textView2.setGravity(1);
        sbbVar.e0.addView(sbbVar.Z, euh.t(ex7.E1, ex7.E1, 1, 0, 0, 0, 20));
        sbbVar.e0.addView(textView, euh.t(-2, -2, 1, 0, 0, 0, 10));
        sbbVar.e0.addView(textView2, euh.r(-2, -2, 1));
        frameLayout4.addView(sbbVar.e0, euh.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        yab yabVar = sbbVar.a0;
        if (yabVar == null) {
            yabVar = new yab(sbbVar);
            sbbVar.a0 = yabVar;
        }
        sbbVar.W.setAdapter(yabVar);
        xb6 xb6Var = new xb6();
        sbbVar.X = xb6Var;
        sbbVar.W.setLayoutManager(xb6Var);
        sbbVar.b0 = new uab();
        sbbVar.W.setItemAnimator(null);
        sbbVar.W.l(new aua(sbbVar, (byte) 6));
        sbbVar.W.setOnItemClickListener(new c99(sbbVar, (byte) 17));
        sbbVar.W.setOnItemLongClickListener(new rab(sbbVar));
        frameLayout4.addView(sbbVar.W);
        sbbVar.V = new v92(context, null, false, null);
        bxb O02 = sbbVar.getMessagesController().O0(Long.valueOf(j));
        sbbVar.V.setChatAvatar(O02);
        sbbVar.simpleActionBar.setBackButtonDrawable(new ff0(false));
        sbbVar.simpleActionBar.setTitle(O02 == null ? "" : O02.title);
        sbbVar.simpleActionBar.setActionBarMenuOnItemClick(new sv8(sbbVar, (byte) 20));
        sbbVar.V.i(yle.v0(null, i3, false), yle.v0(null, i4, false));
        boolean z6 = sbbVar.E0;
        oca ocaVar = sbbVar.I0;
        if (z6) {
            sbbVar.e0.setAlpha(0.0f);
            nm.i3(ocaVar, 500L);
            sbbVar.e0.setVisibility(0);
            sbbVar.W.setVisibility(8);
        } else {
            nm.r(ocaVar);
            sbbVar.e0.setVisibility(8);
            sbbVar.W.setVisibility(0);
        }
        in0 c = sbbVar.getBaseSimpleGlass().c.c(sbbVar.s0, awg.g(sbbVar.resourceProvider), false);
        nu8.s(c, nm.M(28.0f), 7.666f);
        sbbVar.s0.setBackground(c);
        sbbVar.glassEngine.c(sbbVar.l0);
        di0 baseSimpleGlass = sbbVar.getBaseSimpleGlass();
        sab sabVar = sbbVar.l0;
        gva gvaVar = sbbVar.simpleActionBar;
        ule uleVar = sbbVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = sabVar;
        baseSimpleGlass.a.c(sabVar);
        baseSimpleGlass.l(frameLayout5, gvaVar, uleVar);
        sbbVar.q0 = new fo0(0, new rab(sbbVar), i63.h, 380L, false);
        zk1 zk1Var2 = sbbVar.n0;
        if (zk1Var2 != null) {
            di0 baseSimpleGlass2 = sbbVar.getBaseSimpleGlass();
            View view2 = zk1Var2.d1.e;
            in0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(awg.m(zk1Var2.q0));
            c2.r(nm.M(9.66f));
            c2.s(nm.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = sbbVar.n0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            nm.F2(transactionTabs);
            sbbVar.p0.addView(transactionTabs, layoutParams);
            sbbVar.n0.setTabsPinnedChangedListener(new qwa((Object) sbbVar, (byte) 16));
            sbbVar.q0.a(sbbVar.n0.i0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new ec(sbbVar, (byte) 11));
        sbbVar.getBaseSimpleGlass().p = new uk3(sbbVar, frameLayout5, new bf(frameLayout5, (byte) 2), b);
        sbbVar.getBaseSimpleGlass().o = null;
        sbbVar.simpleActionBar.setBackground(null);
        sbbVar.o0.setBackground(sbbVar.getBaseSimpleGlass().b(sbbVar.o0));
        nm.F2(sbbVar.V.e);
        frameLayout5.addView(sbbVar.V.e, euh.e(42, 42, 53));
        sbbVar.l0();
        sbbVar.fragmentView.setBackgroundColor(sbbVar.getThemedColor(yle.U6));
        sbbVar.F0 = new gbb(sbbVar.a0, sbbVar.X);
        return sbbVar.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        int i3 = 0;
        if (i == ex7.G5) {
            if (((pfb) objArr[0]) == this.G0) {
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
        if (i == ex7.Y2) {
            if (getParentLayout() != null) {
                bxb bxbVar = (bxb) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                e eVar = fragmentStack.size() >= 2 ? (e) oq1.n(2, fragmentStack) : null;
                if (eVar instanceof bb2) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                e eVar2 = fragmentStack2.size() >= 2 ? (e) oq1.n(2, fragmentStack2) : null;
                if (!booleanValue) {
                    finishFragment();
                    if (eVar2 instanceof ProfileActivity) {
                        xo0.f(eVar2, bxbVar, false);
                        return;
                    }
                    return;
                }
                e eVar3 = fragmentStack2.size() >= 3 ? (e) oq1.n(3, fragmentStack2) : null;
                if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                }
                finishFragment();
                if (eVar3 instanceof yv1) {
                    xo0.f(eVar3, bxbVar, true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != ex7.C) {
            if (i == ex7.V) {
                dxb dxbVar = (dxb) objArr[0];
                if (dxbVar.id == this.b && this.a == null) {
                    this.a = dxbVar;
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
                dc7 dc7Var = (dc7) arrayList2.get(i4);
                int i5 = this.w0.get(dc7Var.j1(), -1);
                if (i5 >= 0 && ((qbb) arrayList.get(i5)).b() == dc7Var.j1()) {
                    if (dc7Var.Z) {
                        arrayList3.add((qbb) arrayList.get(i5));
                    } else {
                        ((qbb) arrayList.get(i5)).b = dc7Var;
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
                qbb qbbVar = (qbb) arrayList.get(i3);
                if (qbbVar.b == null) {
                    this.v0 = qbbVar.b();
                    break;
                } else {
                    arrayList4.add(qbbVar);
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
        v20 v20Var = new v20(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new cne(this.W, 0, new Class[]{gm1.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.d5));
        if (this.f0) {
            while (i < 6) {
                v0(i == 0 ? this.d : i == 1 ? this.L : i == 2 ? this.M : i == 3 ? this.N : i == 4 ? this.O : this.P, arrayList, v20Var);
                i++;
            }
        } else {
            while (i < 12) {
                v0(i == 0 ? this.d : i == 1 ? this.h : i == 2 ? this.n : i == 3 ? this.r : i == 4 ? this.s : i == 5 ? this.w : i == 6 ? this.y : i == 7 ? this.e : i == 8 ? this.x : i == 9 ? this.H : i == 10 ? this.I : this.J, arrayList, v20Var);
                i++;
            }
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return so2.h(yle.v0(null, yle.X5, false)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        sab sabVar;
        if (motionEvent != null && this.n0 != null && (sabVar = this.l0) != null) {
            View currentView = sabVar.getCurrentView();
            zk1 zk1Var = this.n0;
            if (currentView == zk1Var && zk1Var.H((motionEvent.getX() - this.l0.getX()) - this.n0.getX(), (motionEvent.getY() - this.l0.getY()) - this.n0.getY())) {
                return false;
            }
        }
        sab sabVar2 = this.l0;
        if (sabVar2 == null || (sabVar2.b == 0 && sabVar2.c == 1.0f)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void k0() {
        uy uyVar = this.c0;
        if (uyVar != null) {
            uyVar.b = true;
        }
        int childCount = this.W.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.W.getChildAt(i);
            if (childAt instanceof ebb) {
                ((ebb) childAt).b.x0.d(false, true);
            }
        }
    }

    public final void l0() {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.o0 != null) {
            int M = nm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.o0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.o0.setLayoutParams(layoutParams);
            }
            B0();
        }
        int M2 = this.c ? nm.M(72.0f) : 0;
        nm.A3(this.V.e, 0, ((a.getCurrentActionBarHeight() - nm.M(42.0f)) / 2) + this.mSystemInsets.b, nm.M(6.0f), 0);
        this.t0.setPadding(0, 0, 0, this.mSystemInsets.d);
        rz5 rz5Var = this.W;
        if (rz5Var != null) {
            ex5 ex5Var = this.mSystemInsets;
            di0.i(rz5Var, ex5Var.b, ex5Var.d, currentActionBarHeight, M2);
        }
        hi1 hi1Var = this.m0;
        if (hi1Var != null) {
            ch9 ch9Var = hi1Var.J;
            ex5 ex5Var2 = this.mSystemInsets;
            di0.i(ch9Var, ex5Var2.b, ex5Var2.d, currentActionBarHeight, M2);
        }
        zk1 zk1Var = this.n0;
        if (zk1Var != null) {
            ex5 ex5Var3 = this.mSystemInsets;
            int i = ex5Var3.b;
            int i2 = ex5Var3.d;
            zk1Var.X0 = i;
            zk1Var.Y0 = i2;
            zk1Var.Z0 = M2;
            int z = h50.z(48.0f, i, -nm.M(8.0f));
            int z2 = h50.z(48.0f, i2, -nm.M(8.0f));
            l8f l8fVar = zk1Var.a1;
            nm.A3(l8fVar, 0, z, 0, z2);
            l8fVar.setPadding(l8fVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i) - z, l8fVar.getPaddingRight(), (i2 + M2) - z2);
            zk1Var.A(-z, -z2);
            zk1Var.C();
            zk1Var.requestLayout();
            zk1Var.invalidate();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        zia ziaVar = this.J0;
        if (ziaVar != null) {
            ziaVar.a();
            this.J0 = null;
        }
        ex7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        zia ziaVar2 = new zia(notificationCenter, this);
        ziaVar2.b(ex7.C);
        ziaVar2.b(ex7.V);
        ziaVar2.b(ex7.Y2);
        ziaVar2.b(ex7.G5);
        this.J0 = ziaVar2;
        xfb S1 = getMessagesController().S1();
        long j = this.b;
        pfb z = S1.z(2, -1, -j, true);
        this.G0 = z;
        if (z != null) {
            this.H0 = z.o();
        }
        if (this.a != null) {
            t0();
        } else {
            mk7.w1(this.currentAccount).h3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        zia ziaVar = this.J0;
        if (ziaVar != null) {
            ziaVar.a();
            this.J0 = null;
        }
        ze[] zeVarArr = this.k0;
        ze zeVar = zeVarArr[0];
        if (zeVar != null) {
            zeVar.dismiss();
            zeVarArr[0] = null;
        }
        pfb pfbVar = this.G0;
        if (pfbVar != null) {
            pfbVar.z(this.H0);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        l0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            v92 v92Var = this.V;
            if (v92Var != null) {
                v92Var.i(yle.v0(null, yle.xj, false), yle.v0(null, yle.yj, false));
            }
            A0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void p0(fbb[] fbbVarArr) {
        yab yabVar = this.a0;
        if (yabVar != null) {
            yabVar.E();
            this.W.setItemAnimator(null);
            this.a0.f();
        }
        this.E0 = false;
        LinearLayout linearLayout = this.e0;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        nm.r(this.I0);
        this.e0.animate().alpha(0.0f).setDuration(230L).setListener(new eza(this, (byte) 3));
        this.W.setVisibility(0);
        this.W.setAlpha(0.0f);
        this.W.animate().alpha(1.0f).setDuration(230L).start();
        for (fbb fbbVar : fbbVarArr) {
            if (fbbVar != null && fbbVar.d == null && fbbVar.f != null) {
                fbbVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new jq1(this, fbbVar, (byte) 1));
            }
        }
    }

    public final void q0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        byte b = 1;
        if (tLObject instanceof ifd) {
            ArrayList<TLRPC.Message> arrayList2 = ((ifd) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new dc7(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().p1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        nm.h3(new oab(this, arrayList, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v94 */
    public final void r0(TLObject tLObject) {
        final sbb sbbVar;
        ?? r10;
        String str;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str3;
        int i = 10;
        if (tLObject instanceof wjd) {
            wjd wjdVar = (wjd) tLObject;
            final fbb[] fbbVarArr = {o0(wjdVar.iv_interactions_graph, fj6.M0(2131748915, "IVInteractionsChartTitle"), 1, false), o0(wjdVar.followers_graph, fj6.M0(2131750528, "FollowersChartTitle"), 0, false), o0(wjdVar.top_hours_graph, fj6.M0(2131743447, "TopHoursChartTitle"), 0, false), o0(wjdVar.interactions_graph, fj6.M0(2131742941, "ViewsAndSharesChartTitle"), 1, false), o0(wjdVar.growth_graph, fj6.M0(2131749017, "GrowthChartTitle"), 0, false), o0(wjdVar.views_by_source_graph, fj6.M0(2131742940, "ViewsBySourceChartTitle"), 2, false), o0(wjdVar.new_followers_by_source_graph, fj6.M0(2131747875, "NewFollowersBySourceChartTitle"), 2, false), o0(wjdVar.languages_graph, fj6.M0(2131748677, "LanguagesChartTitle"), 4, true), o0(wjdVar.mute_graph, fj6.M0(2131747452, "NotificationsChartTitle"), 0, false), o0(wjdVar.reactions_by_emotion_graph, fj6.M0(2131745916, "ReactionsByEmotionChartTitle"), 2, false), o0(wjdVar.story_interactions_graph, fj6.M0(2131744075, "StoryInteractionsChartTitle"), 1, false), o0(wjdVar.story_reactions_by_emotion_graph, fj6.M0(2131743920, "StoryReactionsByEmotionChartTitle"), 2, false)};
            fbb fbbVar = fbbVarArr[2];
            if (fbbVar != null) {
                fbbVar.n = true;
            }
            obb obbVar = new obb();
            zia a = obb.a(wjdVar.reactions_per_post);
            str2 = "+";
            obbVar.o = fj6.M0(2131745909, "ReactionsPerPost");
            obbVar.p = (String) a.b;
            obbVar.q = (String) a.e;
            obbVar.r = ((Boolean) a.c).booleanValue();
            obbVar.s = ((Boolean) a.d).booleanValue();
            zia a2 = obb.a(wjdVar.reactions_per_story);
            obbVar.t = fj6.M0(2131745908, "ReactionsPerStory");
            obbVar.u = (String) a2.b;
            obbVar.v = (String) a2.e;
            obbVar.w = ((Boolean) a2.c).booleanValue();
            obbVar.x = ((Boolean) a2.d).booleanValue();
            zia a3 = obb.a(wjdVar.views_per_story);
            obbVar.y = fj6.M0(2131742938, "ViewsPerStory");
            obbVar.z = (String) a3.b;
            obbVar.A = (String) a3.e;
            obbVar.B = ((Boolean) a3.c).booleanValue();
            obbVar.C = ((Boolean) a3.d).booleanValue();
            zia a4 = obb.a(wjdVar.shares_per_story);
            obbVar.D = fj6.M0(2131744920, "SharesPerStory");
            obbVar.E = (String) a4.b;
            obbVar.F = (String) a4.e;
            obbVar.G = ((Boolean) a4.c).booleanValue();
            obbVar.H = ((Boolean) a4.d).booleanValue();
            wtc wtcVar = wjdVar.followers;
            String str4 = "TopHoursChartTitle";
            double d = wtcVar.current;
            double d2 = wtcVar.previous;
            int i2 = (int) (d - d2);
            float abs = d2 == 0.0d ? 0.0f : Math.abs((i2 / ((float) d2)) * 100.0f);
            obbVar.a = fj6.M0(2131750528, "FollowersChartTitle");
            obbVar.b = nm.p0((int) wjdVar.followers.current, 0);
            if (i2 == 0 || abs == 0.0f) {
                obbVar.c = "";
            } else {
                int i3 = (int) abs;
                if (abs == i3) {
                    Locale locale = Locale.ENGLISH;
                    obbVar.c = ((i2 > 0 ? str2 : "") + nm.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    obbVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i2 > 0 ? str2 : "") + nm.p0(i2, 0), Float.valueOf(abs), "%");
                }
            }
            obbVar.d = i2 >= 0;
            wtc wtcVar2 = wjdVar.shares_per_post;
            double d3 = wtcVar2.current;
            double d4 = wtcVar2.previous;
            int i4 = (int) (d3 - d4);
            float abs2 = d4 == 0.0d ? 0.0f : Math.abs((i4 / ((float) d4)) * 100.0f);
            obbVar.i = fj6.M0(2131744921, "SharesPerPost");
            obbVar.j = nm.p0((int) wjdVar.shares_per_post.current, 0);
            if (i4 == 0 || abs2 == 0.0f) {
                obbVar.k = "";
            } else {
                int i5 = (int) abs2;
                if (abs2 == i5) {
                    Locale locale2 = Locale.ENGLISH;
                    obbVar.k = ((i4 > 0 ? str2 : "") + nm.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    obbVar.k = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i4 > 0 ? str2 : "") + nm.p0(i4, 0), Float.valueOf(abs2), "%");
                }
            }
            obbVar.l = i4 >= 0;
            wtc wtcVar3 = wjdVar.views_per_post;
            double d5 = wtcVar3.current;
            double d6 = wtcVar3.previous;
            int i6 = (int) (d5 - d6);
            float abs3 = d6 == 0.0d ? 0.0f : Math.abs((i6 / ((float) d6)) * 100.0f);
            obbVar.e = fj6.M0(2131742939, "ViewsPerPost");
            obbVar.f = nm.p0((int) wjdVar.views_per_post.current, 0);
            if (i6 == 0 || abs3 == 0.0f) {
                obbVar.g = "";
            } else {
                int i7 = (int) abs3;
                if (abs3 == i7) {
                    Locale locale3 = Locale.ENGLISH;
                    obbVar.g = ((i6 > 0 ? str2 : "") + nm.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    obbVar.g = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i6 > 0 ? str2 : "") + nm.p0(i6, 0), Float.valueOf(abs3), "%");
                }
            }
            obbVar.h = i6 >= 0;
            fuc fucVar = wjdVar.enabled_notifications;
            float f = (float) ((fucVar.part / fucVar.total) * 100.0d);
            obbVar.m = fj6.M0(2131751066, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale4 = Locale.ENGLISH;
                obbVar.n = oq1.o(i8, "%");
            } else {
                obbVar.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            sbbVar = this;
            sbbVar.f = obbVar;
            xtc xtcVar = wjdVar.period;
            sbbVar.i0 = xtcVar.max_date * 1000;
            sbbVar.j0 = xtcVar.min_date * 1000;
            ArrayList arrayList3 = sbbVar.y0;
            arrayList3.clear();
            ArrayList arrayList4 = new ArrayList();
            ArrayList<rmc> arrayList5 = wjdVar.recent_posts_interactions;
            int size = arrayList5.size();
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                rmc rmcVar = arrayList5.get(i11);
                int i12 = i11 + 1;
                ArrayList<rmc> arrayList6 = arrayList5;
                rmc rmcVar2 = rmcVar;
                int i13 = size;
                qbb qbbVar = new qbb();
                qbbVar.a = rmcVar2;
                if (rmcVar2 instanceof smc) {
                    arrayList3.add(qbbVar);
                    str3 = str4;
                    sbbVar.w0.put(qbbVar.b(), i9);
                    i9++;
                } else {
                    str3 = str4;
                }
                if (rmcVar2 instanceof tmc) {
                    arrayList4.add(Integer.valueOf(qbbVar.b()));
                    sbbVar.A0.add(qbbVar);
                    sbbVar.x0.put(qbbVar.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str4 = str3;
            }
            str = str4;
            nm.h3(new oab(sbbVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((qbb) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                cn7 messagesStorage = sbbVar.getMessagesStorage();
                long j = -sbbVar.b;
                int i14 = sbbVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new kl7(messagesStorage, xqe.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, j, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            final Object[] objArr = 0 == true ? 1 : 0;
            nm.h3(new Runnable(sbbVar) { // from class: pab
                public final /* synthetic */ sbb b;

                {
                    this.b = sbbVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr;
                    fbb[] fbbVarArr2 = fbbVarArr;
                    sbb sbbVar2 = this.b;
                    sbbVar2.getClass();
                    switch (b2) {
                        case 0:
                            sbbVar2.r = fbbVarArr2[0];
                            sbbVar2.h = fbbVarArr2[1];
                            sbbVar2.e = fbbVarArr2[2];
                            sbbVar2.n = fbbVarArr2[3];
                            sbbVar2.d = fbbVarArr2[4];
                            sbbVar2.s = fbbVarArr2[5];
                            sbbVar2.w = fbbVarArr2[6];
                            sbbVar2.x = fbbVarArr2[7];
                            sbbVar2.y = fbbVarArr2[8];
                            sbbVar2.H = fbbVarArr2[9];
                            sbbVar2.I = fbbVarArr2[10];
                            sbbVar2.J = fbbVarArr2[11];
                            sbbVar2.p0(fbbVarArr2);
                            break;
                        default:
                            sbbVar2.d = fbbVarArr2[0];
                            sbbVar2.L = fbbVarArr2[1];
                            sbbVar2.M = fbbVarArr2[2];
                            sbbVar2.N = fbbVarArr2[3];
                            sbbVar2.O = fbbVarArr2[4];
                            sbbVar2.P = fbbVarArr2[5];
                            sbbVar2.e = fbbVarArr2[6];
                            sbbVar2.Q = fbbVarArr2[7];
                            sbbVar2.p0(fbbVarArr2);
                            break;
                    }
                }
            });
        } else {
            sbbVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof xjd) {
            xjd xjdVar = (xjd) tLObject;
            fbb o0 = o0(xjdVar.growth_graph, fj6.M0(2131749017, "GrowthChartTitle"), r10, r10);
            fbb o02 = o0(xjdVar.members_graph, fj6.M0(2131749069, "GroupMembersChartTitle"), r10, r10);
            fbb o03 = o0(xjdVar.new_members_by_source_graph, fj6.M0(2131747872, "NewMembersBySourceChartTitle"), 2, r10);
            fbb o04 = o0(xjdVar.languages_graph, fj6.M0(2131748224, "MembersLanguageChartTitle"), 4, true);
            fbb o05 = o0(xjdVar.messages_graph, fj6.M0(2131748063, "MessagesChartTitle"), 2, r10);
            fbb o06 = o0(xjdVar.actions_graph, fj6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            fbb o07 = o0(xjdVar.top_hours_graph, fj6.M0(2131743447, str), r10, r10);
            fbb o08 = o0(xjdVar.weekdays_graph, fj6.M0(2131743448, "TopDaysOfWeekChartTitle"), 4, r10);
            final fbb[] fbbVarArr2 = new fbb[8];
            fbbVarArr2[r10] = o0;
            fbbVarArr2[1] = o02;
            fbbVarArr2[2] = o03;
            fbbVarArr2[3] = o04;
            fbbVarArr2[4] = o05;
            fbbVarArr2[5] = o06;
            fbbVarArr2[6] = o07;
            fbbVarArr2[7] = o08;
            fbb fbbVar2 = fbbVarArr2[6];
            if (fbbVar2 != null) {
                fbbVar2.n = true;
            }
            fbb fbbVar3 = fbbVarArr2[7];
            if (fbbVar3 != null) {
                fbbVar3.o = true;
            }
            pbb pbbVar = new pbb();
            wtc wtcVar4 = xjdVar.members;
            double d7 = wtcVar4.current;
            double d8 = wtcVar4.previous;
            int i15 = (int) (d7 - d8);
            float abs4 = d8 == 0.0d ? 0.0f : Math.abs((i15 / ((float) d8)) * 100.0f);
            pbbVar.a = fj6.M0(2131748223, "MembersOverviewTitle");
            pbbVar.b = nm.p0((int) xjdVar.members.current, 0);
            if (i15 == 0 || abs4 == 0.0f) {
                pbbVar.c = "";
            } else {
                int i16 = (int) abs4;
                if (abs4 == i16) {
                    Locale locale5 = Locale.ENGLISH;
                    pbbVar.c = ((i15 > 0 ? str2 : "") + nm.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    pbbVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i15 > 0 ? str2 : "") + nm.p0(i15, 0), Float.valueOf(abs4), "%");
                }
            }
            pbbVar.d = i15 >= 0;
            wtc wtcVar5 = xjdVar.viewers;
            double d9 = wtcVar5.current;
            double d10 = wtcVar5.previous;
            int i17 = (int) (d9 - d10);
            float abs5 = d10 == 0.0d ? 0.0f : Math.abs((i17 / ((float) d10)) * 100.0f);
            pbbVar.i = fj6.M0(2131742943, "ViewingMembers");
            pbbVar.j = nm.p0((int) xjdVar.viewers.current, 0);
            if (i17 == 0 || abs5 == 0.0f) {
                pbbVar.k = "";
            } else {
                Locale locale6 = Locale.ENGLISH;
                pbbVar.k = (i17 > 0 ? str2 : "") + nm.p0(i17, 0);
            }
            pbbVar.l = i17 >= 0;
            wtc wtcVar6 = xjdVar.posters;
            double d11 = wtcVar6.current;
            double d12 = wtcVar6.previous;
            int i18 = (int) (d11 - d12);
            float abs6 = d12 == 0.0d ? 0.0f : Math.abs((i18 / ((float) d12)) * 100.0f);
            pbbVar.m = fj6.M0(2131746600, "PostingMembers");
            pbbVar.n = nm.p0((int) xjdVar.posters.current, 0);
            if (i18 == 0 || abs6 == 0.0f) {
                pbbVar.o = "";
            } else {
                Locale locale7 = Locale.ENGLISH;
                pbbVar.o = (i18 > 0 ? str2 : "") + nm.p0(i18, 0);
            }
            pbbVar.p = i18 >= 0;
            wtc wtcVar7 = xjdVar.messages;
            double d13 = wtcVar7.current;
            double d14 = wtcVar7.previous;
            int i19 = (int) (d13 - d14);
            float abs7 = d14 == 0.0d ? 0.0f : Math.abs((i19 / ((float) d14)) * 100.0f);
            pbbVar.e = fj6.M0(2131748054, "MessagesOverview");
            pbbVar.f = nm.p0((int) xjdVar.messages.current, 0);
            if (i19 == 0 || abs7 == 0.0f) {
                pbbVar.g = "";
            } else {
                Locale locale8 = Locale.ENGLISH;
                pbbVar.g = (i19 > 0 ? str2 : "") + nm.p0(i19, 0);
            }
            pbbVar.h = i19 >= 0;
            sbbVar.K = pbbVar;
            xtc xtcVar2 = xjdVar.period;
            sbbVar.i0 = xtcVar2.max_date * 1000;
            sbbVar.j0 = xtcVar2.min_date * 1000;
            ArrayList<euc> arrayList7 = xjdVar.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = xjdVar.top_posters.size();
                    arrayList = sbbVar.R;
                    arrayList2 = sbbVar.S;
                    if (i20 >= size3) {
                        break;
                    }
                    euc eucVar = xjdVar.top_posters.get(i20);
                    ArrayList<k2d> arrayList8 = xjdVar.users;
                    mbb mbbVar = new mbb();
                    mbbVar.a = mbb.a(arrayList8, eucVar.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = eucVar.messages;
                    if (i21 > 0) {
                        sb.append(fj6.G(i21, "messages", new Object[0]));
                    }
                    if (eucVar.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(fj6.a0("CharactersPerMessage", null, 2131752178, fj6.G(eucVar.avg_chars, "Characters", new Object[0])));
                    }
                    mbbVar.b = sb.toString();
                    int i22 = i;
                    if (arrayList2.size() < i22) {
                        arrayList2.add(mbbVar);
                    }
                    arrayList.add(mbbVar);
                    i20++;
                    i = i22;
                }
                if (arrayList.size() - arrayList2.size() < 2) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
            }
            ArrayList<cuc> arrayList9 = xjdVar.top_admins;
            if (arrayList9 != null && !arrayList9.isEmpty()) {
                for (int i23 = 0; i23 < xjdVar.top_admins.size(); i23++) {
                    cuc cucVar = xjdVar.top_admins.get(i23);
                    ArrayList<k2d> arrayList10 = xjdVar.users;
                    mbb mbbVar2 = new mbb();
                    mbbVar2.a = mbb.a(arrayList10, cucVar.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = cucVar.deleted;
                    if (i24 > 0) {
                        sb2.append(fj6.G(i24, "Deletions", new Object[0]));
                    }
                    if (cucVar.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(fj6.G(cucVar.banned, "Bans", new Object[0]));
                    }
                    if (cucVar.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(fj6.G(cucVar.kicked, "Restrictions", new Object[0]));
                    }
                    mbbVar2.b = sb2.toString();
                    sbbVar.U.add(mbbVar2);
                }
            }
            ArrayList<duc> arrayList11 = xjdVar.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < xjdVar.top_inviters.size(); i25++) {
                    duc ducVar = xjdVar.top_inviters.get(i25);
                    ArrayList<k2d> arrayList12 = xjdVar.users;
                    mbb mbbVar3 = new mbb();
                    mbbVar3.a = mbb.a(arrayList12, ducVar.user_id);
                    int i26 = ducVar.invitations;
                    if (i26 > 0) {
                        mbbVar3.b = fj6.G(i26, "Invitations", new Object[0]);
                    } else {
                        mbbVar3.b = "";
                    }
                    sbbVar.T.add(mbbVar3);
                }
            }
            final byte b2 = 1;
            nm.h3(new Runnable(sbbVar) { // from class: pab
                public final /* synthetic */ sbb b;

                {
                    this.b = sbbVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    fbb[] fbbVarArr22 = fbbVarArr2;
                    sbb sbbVar2 = this.b;
                    sbbVar2.getClass();
                    switch (b22) {
                        case 0:
                            sbbVar2.r = fbbVarArr22[0];
                            sbbVar2.h = fbbVarArr22[1];
                            sbbVar2.e = fbbVarArr22[2];
                            sbbVar2.n = fbbVarArr22[3];
                            sbbVar2.d = fbbVarArr22[4];
                            sbbVar2.s = fbbVarArr22[5];
                            sbbVar2.w = fbbVarArr22[6];
                            sbbVar2.x = fbbVarArr22[7];
                            sbbVar2.y = fbbVarArr22[8];
                            sbbVar2.H = fbbVarArr22[9];
                            sbbVar2.I = fbbVarArr22[10];
                            sbbVar2.J = fbbVarArr22[11];
                            sbbVar2.p0(fbbVarArr22);
                            break;
                        default:
                            sbbVar2.d = fbbVarArr22[0];
                            sbbVar2.L = fbbVarArr22[1];
                            sbbVar2.M = fbbVarArr22[2];
                            sbbVar2.N = fbbVarArr22[3];
                            sbbVar2.O = fbbVarArr22[4];
                            sbbVar2.P = fbbVarArr22[5];
                            sbbVar2.e = fbbVarArr22[6];
                            sbbVar2.Q = fbbVarArr22[7];
                            sbbVar2.p0(fbbVarArr22);
                            break;
                    }
                }
            });
        }
    }

    public final void s0() {
        std stdVar = new std();
        stdVar.id = new ArrayList<>();
        ArrayList arrayList = this.y0;
        int size = arrayList.size();
        byte b = 0;
        int i = 0;
        for (int i2 = this.w0.get(this.v0); i2 < size; i2++) {
            if (((qbb) arrayList.get(i2)).b == null) {
                stdVar.id.add(mk7.l1(((qbb) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        stdVar.channel = mk7.w1(this.currentAccount).j1(this.b);
        this.D0 = true;
        getConnectionsManager().sendRequest(stdVar, new nab(this, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t0() {
        fce fceVar;
        if (this.r0) {
            return;
        }
        boolean z = this.f0;
        long j = this.b;
        if (z) {
            gce gceVar = new gce();
            gceVar.channel = mk7.w1(this.currentAccount).j1(j);
            fceVar = gceVar;
        } else {
            fce fceVar2 = new fce();
            fceVar2.channel = mk7.w1(this.currentAccount).j1(j);
            fceVar = fceVar2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(fceVar, new nab(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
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
            qbb qbbVar = (qbb) obj;
            dc7 f = this.G0.f(qbbVar.b());
            if (f != null) {
                qbbVar.b = f;
                arrayList.add(qbbVar);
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
        if (view instanceof ebb) {
            return;
        }
        if (!(view instanceof tma) || this.W.h1()) {
            if (view instanceof gm1) {
                ((gm1) view).a();
                return;
            }
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof wo2) {
            wo2 wo2Var = (wo2) background;
            if ((wo2Var.a instanceof ColorDrawable) && wo2Var.b != null) {
                int v0 = yle.v0(null, yle.V6, false);
                if (this.K0 == null || this.L0 != v0) {
                    this.L0 = v0;
                    this.K0 = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                ((ColorDrawable) wo2Var.a).setColor(yle.v0(null, yle.U6, false));
                wo2Var.b.setColorFilter(this.K0);
                view.invalidate();
                return;
            }
        }
        wo2 wo2Var2 = new wo2(new ColorDrawable(yle.v0(null, yle.U6, false)), yle.Y0(org.telegram.messenger.a.b, R.drawable.greydivider, yle.V6), 0, 0);
        wo2Var2.x = true;
        view.setBackground(wo2Var2);
    }

    public final void x0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            h75[] h75VarArr = this.u0;
            if (i2 >= h75VarArr.length) {
                return;
            }
            h75VarArr[i2].f(i2 == i, z);
            i2++;
        }
    }

    public final void y0(boolean z, float f) {
        for (int i = 0; i < this.u0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            h75 h75Var = this.u0[i];
            h75Var.N = max;
            h75Var.M = z;
            h75Var.invalidate();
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
