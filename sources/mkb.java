// default package

import android.app.Activity;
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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mkb extends e implements r28 {
    public final ArrayList A0;
    public final ArrayList B0;
    public final ArrayList C0;
    public boolean D0;
    public boolean E0;
    public akb F0;
    public nob G0;
    public zjb H;
    public int H0;
    public zjb I;
    public final l2b I0;
    public zjb J;
    public qqa J0;
    public jkb K;
    public PorterDuffColorFilter K0;
    public zjb L;
    public int L0;
    public zjb M;
    public zjb N;
    public zjb O;
    public zjb P;
    public zjb Q;
    public final ArrayList R;
    public final ArrayList S;
    public final ArrayList T;
    public final ArrayList U;
    public cc2 V;
    public njb W;
    public bi6 X;
    public final js Y;
    public yi9 Z;
    public TLRPC.ChatFull a;
    public sjb a0;
    public final long b;
    public ojb b0;
    public boolean c;
    public lz c0;
    public zjb d;
    public ii0 d0;
    public zjb e;
    public LinearLayout e0;
    public ikb f;
    public final boolean f0;
    public final boolean g0;
    public zjb h;
    public final boolean h0;
    public long i0;
    public long j0;
    public final ef[] k0;
    public ljb l0;
    public vj1 m0;
    public zjb n;
    public nm1 n0;
    public View o0;
    public FrameLayout p0;
    public ep0 q0;
    public zjb r;
    public final boolean r0;
    public zjb s;
    public rw6 s0;
    public FrameLayout t0;
    public mb5[] u0;
    public int v0;
    public zjb w;
    public final SparseIntArray w0;
    public zjb x;
    public final SparseIntArray x0;
    public zjb y;
    public final ArrayList y0;
    public final ArrayList z0;

    public mkb(Bundle bundle) {
        super(bundle);
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.Y = new js(50);
        this.k0 = new ef[1];
        this.v0 = -1;
        this.w0 = new SparseIntArray();
        this.x0 = new SparseIntArray();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.A0 = new ArrayList();
        this.B0 = new ArrayList();
        this.C0 = new ArrayList();
        this.E0 = true;
        this.I0 = new l2b((Object) this, (byte) 2);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.f0 = bundle.getBoolean("is_megagroup", false);
        this.g0 = bundle.getBoolean("start_from_boosts", false);
        this.h0 = bundle.getBoolean("start_from_monetization", false);
        this.r0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().P0(j);
    }

    public static e l0(TLRPC.Chat chat, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        bundle.putBoolean("is_megagroup", chat.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        TLRPC.ChatFull P0 = cq7.w1(yuc.w0).P0(chat.id);
        return (P0 == null || !(P0.can_view_stats || P0.can_view_stars_revenue)) ? new jr0(-chat.id) : new mkb(bundle);
    }

    public static sn1 m0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new sn1(jSONObject);
        }
        if (i == 1) {
            return new nw3(jSONObject);
        }
        if (i == 2) {
            q8b q8bVar = new q8b(jSONObject);
            int length = ((rn1) q8bVar.d.get(0)).a.length;
            int size = q8bVar.d.size();
            q8bVar.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = q8bVar.l;
                if (i2 >= length) {
                    q8bVar.m = new yi4(jArr);
                    return q8bVar;
                }
                jArr[i2] = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    long[] jArr2 = q8bVar.l;
                    jArr2[i2] = jArr2[i2] + ((rn1) q8bVar.d.get(i3)).a[i2];
                }
                i2++;
            }
        } else {
            if (i != 4) {
                return null;
            }
            u8b u8bVar = new u8b(jSONObject);
            if (z) {
                long[] jArr3 = new long[u8bVar.d.size()];
                int[] iArr = new int[u8bVar.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < u8bVar.d.size(); i4++) {
                    int length2 = u8bVar.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((rn1) u8bVar.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < u8bVar.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > u8bVar.a.length / 2.0f) {
                        arrayList.add((rn1) u8bVar.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    u8bVar.d.remove((rn1) obj);
                }
            }
            int length3 = ((rn1) u8bVar.d.get(0)).a.length;
            int size3 = u8bVar.d.size();
            u8bVar.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = u8bVar.l;
                if (i8 >= length3) {
                    new yi4(jArr4);
                    return u8bVar;
                }
                jArr4[i8] = 0;
                for (int i9 = 0; i9 < size3; i9++) {
                    long[] jArr5 = u8bVar.l;
                    jArr5[i8] = jArr5[i8] + ((rn1) u8bVar.d.get(i9)).a[i8];
                }
                i8++;
            }
        }
    }

    public static zjb n0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        zjb zjbVar = new zjb(str, i);
        zjbVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                sn1 m0 = m0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                zjbVar.d = m0;
                if (m0 != null) {
                    m0.h = statsGraph.rate;
                }
                zjbVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (m0 == null || (jArr2 = m0.a) == null || jArr2.length < 2) {
                    zjbVar.l = true;
                }
                if (i == 4 && m0 != null && (jArr = m0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    zjbVar.e = new u8b(m0, j);
                    zjbVar.c = j;
                    return zjbVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            zjbVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return zjbVar;
    }

    public static void v0(zjb zjbVar, ArrayList arrayList, g8c g8cVar) {
        sn1 sn1Var;
        if (zjbVar == null || (sn1Var = zjbVar.d) == null) {
            return;
        }
        ArrayList arrayList2 = sn1Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            rn1 rn1Var = (rn1) obj;
            int i2 = rn1Var.g;
            if (i2 >= 0) {
                if (!d7c.e1(i2)) {
                    d7c.z1(rn1Var.g, d7c.I == d7c.J ? rn1Var.i : rn1Var.h, false);
                    d7c.Zl[rn1Var.g] = rn1Var.h;
                }
                arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, rn1Var.g));
            }
        }
    }

    public final void A0() {
        njb njbVar;
        njb njbVar2;
        njb njbVar3;
        njb njbVar4;
        njb njbVar5 = this.W;
        if (njbVar5 != null) {
            int childCount = njbVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                njbVar = this.W;
                if (i2 >= childCount) {
                    break;
                }
                w0(njbVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = njbVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                njbVar2 = this.W;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                w0(njbVar2.Z(i3));
                i3++;
            }
            int cachedChildCount = njbVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                njbVar3 = this.W;
                if (i4 >= cachedChildCount) {
                    break;
                }
                w0(njbVar3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = njbVar3.getAttachedScrapChildCount();
            while (true) {
                njbVar4 = this.W;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                w0(njbVar4.R(i));
                i++;
            }
            njbVar4.getRecycledViewPool().a();
        }
        ii0 ii0Var = this.d0;
        if (ii0Var != null) {
            ii0Var.b = true;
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
        nm1 nm1Var = this.n0;
        if (nm1Var != null && nm1Var.getParent() == this.l0) {
            nm1 nm1Var2 = this.n0;
            if (nm1Var2.getVisibility() == 0 && nm1Var2.b1.getVisibility() != 0) {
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
                ep0 ep0Var = this.q0;
                this.o0.setTranslationY((-(1.0f - ((ep0Var != null ? ep0Var.e : 0.0f) * f))) * cn.M(44.0f));
            }
        }
        z = false;
        if (z) {
        }
        this.p0.setVisibility((z || f <= 0.0f) ? 4 : 0);
        ep0 ep0Var2 = this.q0;
        this.o0.setTranslationY((-(1.0f - ((ep0Var2 != null ? ep0Var2.e : 0.0f) * f))) * cn.M(44.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.j7));
        hashSet.add(Integer.valueOf(d7c.p6));
        hashSet.add(Integer.valueOf(d7c.o6));
        hashSet.add(Integer.valueOf(d7c.g6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.ak));
        hashSet.add(Integer.valueOf(d7c.r6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.b5));
        hashSet.add(Integer.valueOf(d7c.Mj));
        hashSet.add(Integer.valueOf(d7c.Lj));
        hashSet.add(Integer.valueOf(d7c.Kj));
        hashSet.add(Integer.valueOf(d7c.Jj));
        hashSet.add(Integer.valueOf(d7c.Ij));
        hashSet.add(Integer.valueOf(d7c.Hj));
        hashSet.add(Integer.valueOf(d7c.d5));
        hashSet.add(Integer.valueOf(d7c.u6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        int i2;
        boolean z;
        mkb mkbVar = this;
        byte b = 1;
        mkbVar.setHasOwnBackground(true);
        mkbVar.d0 = new ii0((z6c) null);
        cq7 w1 = cq7.w1(mkbVar.currentAccount);
        long j = mkbVar.b;
        TLRPC.Chat O0 = w1.O0(Long.valueOf(j));
        TLRPC.ChatFull P0 = cq7.w1(mkbVar.currentAccount).P0(j);
        boolean z2 = P0 != null && P0.can_view_stats;
        boolean R = fh2.R(O0);
        boolean z3 = P0 != null && (P0.can_view_revenue || P0.can_view_stars_revenue);
        ArrayList arrayList = new ArrayList(3);
        if (z2) {
            arrayList.add(mb5.c(context, mkbVar.resourceProvider, lb5.N, 2131744345));
        }
        arrayList.add(mb5.c(context, mkbVar.resourceProvider, lb5.T, 2131753118));
        if (z3) {
            arrayList.add(mb5.c(context, mkbVar.resourceProvider, lb5.U, 2131748041));
        }
        mkbVar.u0 = (mb5[]) arrayList.toArray(new mb5[0]);
        rw6 rw6Var = new rw6(context, mkbVar.resourceProvider);
        mkbVar.s0 = rw6Var;
        rw6Var.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
        mkbVar.s0.setMaxWidth(cn.M(344.0f));
        mkbVar.s0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        mkbVar.t0 = frameLayout2;
        frameLayout2.setOnClickListener(new q30(b));
        mkbVar.t0.addView(mkbVar.s0, eff.e(-1, 72, 81));
        mkbVar.t0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            mb5[] mb5VarArr = mkbVar.u0;
            if (i3 >= mb5VarArr.length) {
                break;
            }
            mb5 mb5Var = mb5VarArr[i3];
            mb5Var.setOnClickListener(new v0(mkbVar, i3, (byte) 28));
            mkbVar.s0.addView(mkbVar.u0[i3]);
            mkbVar.s0.j(mb5Var, true, false);
            i3++;
        }
        mkbVar.l0 = new ljb(mkbVar, mkbVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            vj1 vj1Var = new vj1(mkbVar, -j, mkbVar.getResourceProvider());
            mkbVar.m0 = vj1Var;
            vj1Var.J.setCaptureSectionsDecoratorAllowed(true);
            mkbVar.glassEngine.b(mkbVar.m0.J);
        }
        if (z3) {
            Activity parentActivity = mkbVar.getParentActivity();
            int i4 = mkbVar.currentAccount;
            long j2 = -j;
            z6c resourceProvider = mkbVar.getResourceProvider();
            frameLayout = frameLayout3;
            ia5 ia5Var = mkbVar.glassEngine;
            if (fh2.V(O0) && P0.can_view_revenue) {
                i2 = -1;
                z = true;
            } else {
                i2 = -1;
                z = false;
            }
            i = i2;
            nm1 nm1Var = new nm1(parentActivity, mkbVar, i4, j2, resourceProvider, ia5Var, z, P0.can_view_stars_revenue);
            mkbVar = mkbVar;
            mkbVar.n0 = nm1Var;
            nm1Var.a1.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z4 = z2;
        FrameLayout frameLayout4 = frameLayout;
        mkbVar.l0.setAdapter(new mjb(mkbVar, z4, R, z3, frameLayout4));
        boolean z5 = mkbVar.r0;
        boolean z6 = R && !z5;
        mkbVar.c = z6;
        if (z6) {
            if (mkbVar.g0) {
                mkbVar.l0.setPosition(z4 ? 1 : 0);
            } else if (mkbVar.h0) {
                mkbVar.l0.setPosition(((z5 || !R) ? 0 : 1) + (z4 ? 1 : 0));
            }
        }
        mkbVar.x0(mkbVar.l0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(mkbVar.getParentActivity());
        frameLayout5.addView(mkbVar.l0, eff.g());
        View view = new View(context);
        mkbVar.o0 = view;
        frameLayout5.addView(view, eff.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        mkbVar.p0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(mkbVar.p0, eff.g());
        frameLayout5.addView(mkbVar.simpleActionBar);
        if (mkbVar.c) {
            mkbVar.setBulletinDelegate(new f10((byte) 12));
            mkbVar.t0.setBackground(mkbVar.getBaseSimpleGlass().d(mkbVar.t0));
            frameLayout5.addView(mkbVar.t0, eff.e(i, -2, 80));
        }
        mkbVar.fragmentView = frameLayout5;
        njb njbVar = new njb(mkbVar, context);
        mkbVar.W = njbVar;
        njbVar.setCaptureSectionsDecoratorAllowed(true);
        mkbVar.W.setSections(true);
        mkbVar.W.setClipToPadding(false);
        mkbVar.glassEngine.b(mkbVar.W);
        mkbVar.W.z1();
        LinearLayout linearLayout = new LinearLayout(context);
        mkbVar.e0 = linearLayout;
        linearLayout.setOrientation(1);
        yi9 yi9Var = new yi9(context);
        mkbVar.Z = yi9Var;
        yi9Var.setAutoRepeat(true);
        mkbVar.Z.f(R.raw.statistic_preload, v28.E1, v28.E1, null);
        mkbVar.Z.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        int i5 = d7c.xj;
        f8c.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(uo6.M0(2131748416, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = d7c.yj;
        f8c.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(uo6.M0(2131748415, null));
        textView2.setGravity(1);
        mkbVar.e0.addView(mkbVar.Z, eff.t(v28.E1, v28.E1, 1, 0, 0, 0, 20));
        mkbVar.e0.addView(textView, eff.t(-2, -2, 1, 0, 0, 0, 10));
        mkbVar.e0.addView(textView2, eff.r(-2, -2, 1));
        frameLayout4.addView(mkbVar.e0, eff.d(v28.P3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        sjb sjbVar = mkbVar.a0;
        if (sjbVar == null) {
            sjbVar = new sjb(mkbVar);
            mkbVar.a0 = sjbVar;
        }
        mkbVar.W.setAdapter(sjbVar);
        bi6 bi6Var = new bi6();
        mkbVar.X = bi6Var;
        mkbVar.W.setLayoutManager(bi6Var);
        mkbVar.b0 = new ojb();
        mkbVar.W.setItemAnimator(null);
        mkbVar.W.l(new wbb(mkbVar, (byte) 3));
        mkbVar.W.setOnItemClickListener(new nf9(mkbVar, (byte) 17));
        mkbVar.W.setOnItemLongClickListener(new kjb(mkbVar));
        frameLayout4.addView(mkbVar.W);
        mkbVar.V = new cc2(context, null, false, null);
        TLRPC.Chat O02 = mkbVar.getMessagesController().O0(Long.valueOf(j));
        mkbVar.V.setChatAvatar(O02);
        mkbVar.simpleActionBar.setBackButtonDrawable(new ag0(false));
        mkbVar.simpleActionBar.setTitle(O02 == null ? "" : O02.title);
        mkbVar.simpleActionBar.setActionBarMenuOnItemClick(new y39(mkbVar, (byte) 16));
        mkbVar.V.i(d7c.v0(null, i5, false), d7c.v0(null, i6, false));
        boolean z7 = mkbVar.E0;
        l2b l2bVar = mkbVar.I0;
        if (z7) {
            mkbVar.e0.setAlpha(0.0f);
            cn.h3(l2bVar, 500L);
            mkbVar.e0.setVisibility(0);
            mkbVar.W.setVisibility(8);
        } else {
            cn.r(l2bVar);
            mkbVar.e0.setVisibility(8);
            mkbVar.W.setVisibility(0);
        }
        ho0 c = mkbVar.getBaseSimpleGlass().c.c(mkbVar.s0, che.g(mkbVar.resourceProvider), false);
        k09.s(c, cn.M(28.0f), 7.666f);
        mkbVar.s0.setBackground(c);
        mkbVar.glassEngine.c(mkbVar.l0);
        zi0 baseSimpleGlass = mkbVar.getBaseSimpleGlass();
        ljb ljbVar = mkbVar.l0;
        v3b v3bVar = mkbVar.simpleActionBar;
        z6c z6cVar = mkbVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = ljbVar;
        baseSimpleGlass.a.c(ljbVar);
        baseSimpleGlass.l(frameLayout5, v3bVar, z6cVar);
        mkbVar.q0 = new ep0(0, new kjb(mkbVar), k93.h, 380L, false);
        nm1 nm1Var2 = mkbVar.n0;
        if (nm1Var2 != null) {
            zi0 baseSimpleGlass2 = mkbVar.getBaseSimpleGlass();
            View view2 = nm1Var2.d1.e;
            ho0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(che.m(nm1Var2.q0));
            c2.r(cn.M(9.66f));
            c2.s(cn.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = mkbVar.n0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            cn.F2(transactionTabs);
            mkbVar.p0.addView(transactionTabs, layoutParams);
            mkbVar.n0.setTabsPinnedChangedListener(new gab((Object) mkbVar, (byte) 13));
            mkbVar.q0.a(mkbVar.n0.i0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new gc(mkbVar, (byte) 11));
        mkbVar.getBaseSimpleGlass().p = new wn3(mkbVar, frameLayout5, new gf(frameLayout5, (byte) 2), b);
        mkbVar.getBaseSimpleGlass().o = null;
        mkbVar.simpleActionBar.setBackground(null);
        mkbVar.o0.setBackground(mkbVar.getBaseSimpleGlass().b(mkbVar.o0));
        cn.F2(mkbVar.V.e);
        frameLayout5.addView(mkbVar.V.e, eff.e(42, 42, 53));
        mkbVar.k0();
        mkbVar.fragmentView.setBackgroundColor(mkbVar.getThemedColor(d7c.U6));
        mkbVar.F0 = new akb(mkbVar.a0, mkbVar.X);
        return mkbVar.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        int i3 = 0;
        if (i == v28.G5) {
            if (((nob) objArr[0]) == this.G0) {
                t0();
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
        if (i == v28.Y2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                e eVar = fragmentStack.size() >= 2 ? (e) bs1.n(2, fragmentStack) : null;
                if (eVar instanceof id2) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                e eVar2 = fragmentStack2.size() >= 2 ? (e) bs1.n(2, fragmentStack2) : null;
                if (!booleanValue) {
                    finishFragment();
                    if (eVar2 instanceof ProfileActivity) {
                        wp0.f(eVar2, chat, false);
                        return;
                    }
                    return;
                }
                e eVar3 = fragmentStack2.size() >= 3 ? (e) bs1.n(3, fragmentStack2) : null;
                if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                }
                finishFragment();
                if (eVar3 instanceof wx1) {
                    wp0.f(eVar3, chat, true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != v28.C) {
            if (i == v28.V) {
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
                qh7 qh7Var = (qh7) arrayList2.get(i4);
                int i5 = this.w0.get(qh7Var.i1(), -1);
                if (i5 >= 0 && ((kkb) arrayList.get(i5)).b() == qh7Var.i1()) {
                    if (qh7Var.Z) {
                        arrayList3.add((kkb) arrayList.get(i5));
                    } else {
                        ((kkb) arrayList.get(i5)).b = qh7Var;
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
                kkb kkbVar = (kkb) arrayList.get(i3);
                if (kkbVar.b == null) {
                    this.v0 = kkbVar.b();
                    break;
                } else {
                    arrayList4.add(kkbVar);
                    i3++;
                }
            }
            if (arrayList4.size() < 20) {
                r0();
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
        m30 m30Var = new m30(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new h8c(this.W, 0, new Class[]{un1.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.d5));
        if (this.f0) {
            while (i < 6) {
                v0(i == 0 ? this.d : i == 1 ? this.L : i == 2 ? this.M : i == 3 ? this.N : i == 4 ? this.O : this.P, arrayList, m30Var);
                i++;
            }
        } else {
            while (i < 12) {
                v0(i == 0 ? this.d : i == 1 ? this.h : i == 2 ? this.n : i == 3 ? this.r : i == 4 ? this.s : i == 5 ? this.w : i == 6 ? this.y : i == 7 ? this.e : i == 8 ? this.x : i == 9 ? this.H : i == 10 ? this.I : this.J, arrayList, m30Var);
                i++;
            }
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return mr2.h(d7c.v0(null, d7c.X5, false)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        ljb ljbVar;
        if (motionEvent != null && this.n0 != null && (ljbVar = this.l0) != null) {
            View currentView = ljbVar.getCurrentView();
            nm1 nm1Var = this.n0;
            if (currentView == nm1Var && nm1Var.H((motionEvent.getX() - this.l0.getX()) - this.n0.getX(), (motionEvent.getY() - this.l0.getY()) - this.n0.getY())) {
                return false;
            }
        }
        ljb ljbVar2 = this.l0;
        if (ljbVar2 == null || (ljbVar2.b == 0 && ljbVar2.c == 1.0f)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void j0() {
        lz lzVar = this.c0;
        if (lzVar != null) {
            lzVar.b = true;
        }
        int childCount = this.W.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.W.getChildAt(i);
            if (childAt instanceof yjb) {
                ((yjb) childAt).b.x0.d(false, true);
            }
        }
    }

    public final void k0() {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.o0 != null) {
            int M = cn.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.o0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.o0.setLayoutParams(layoutParams);
            }
            B0();
        }
        int M2 = this.c ? cn.M(72.0f) : 0;
        cn.z3(this.V.e, 0, ((a.getCurrentActionBarHeight() - cn.M(42.0f)) / 2) + this.mSystemInsets.b, cn.M(6.0f), 0);
        this.t0.setPadding(0, 0, 0, this.mSystemInsets.d);
        njb njbVar = this.W;
        if (njbVar != null) {
            x26 x26Var = this.mSystemInsets;
            zi0.i(njbVar, x26Var.b, x26Var.d, currentActionBarHeight, M2);
        }
        vj1 vj1Var = this.m0;
        if (vj1Var != null) {
            un9 un9Var = vj1Var.J;
            x26 x26Var2 = this.mSystemInsets;
            zi0.i(un9Var, x26Var2.b, x26Var2.d, currentActionBarHeight, M2);
        }
        nm1 nm1Var = this.n0;
        if (nm1Var != null) {
            x26 x26Var3 = this.mSystemInsets;
            int i = x26Var3.b;
            int i2 = x26Var3.d;
            nm1Var.X0 = i;
            nm1Var.Y0 = i2;
            nm1Var.Z0 = M2;
            int z = y50.z(48.0f, i, -cn.M(8.0f));
            int z2 = y50.z(48.0f, i2, -cn.M(8.0f));
            ptc ptcVar = nm1Var.a1;
            cn.z3(ptcVar, 0, z, 0, z2);
            ptcVar.setPadding(ptcVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i) - z, ptcVar.getPaddingRight(), (i2 + M2) - z2);
            nm1Var.A(-z, -z2);
            nm1Var.C();
            nm1Var.requestLayout();
            nm1Var.invalidate();
        }
    }

    public final void o0(zjb[] zjbVarArr) {
        sjb sjbVar = this.a0;
        if (sjbVar != null) {
            sjbVar.E();
            this.W.setItemAnimator(null);
            this.a0.f();
        }
        this.E0 = false;
        LinearLayout linearLayout = this.e0;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        cn.r(this.I0);
        this.e0.animate().alpha(0.0f).setDuration(230L).setListener(new rhb(this, (byte) 1));
        this.W.setVisibility(0);
        this.W.setAlpha(0.0f);
        this.W.animate().alpha(1.0f).setDuration(230L).start();
        for (zjb zjbVar : zjbVarArr) {
            if (zjbVar != null && zjbVar.d == null && zjbVar.f != null) {
                zjbVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new wr1(this, zjbVar, (byte) 1));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        qqa qqaVar = this.J0;
        if (qqaVar != null) {
            qqaVar.a();
            this.J0 = null;
        }
        v28 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        qqa qqaVar2 = new qqa(notificationCenter, this);
        qqaVar2.b(v28.C);
        qqaVar2.b(v28.V);
        qqaVar2.b(v28.Y2);
        qqaVar2.b(v28.G5);
        this.J0 = qqaVar2;
        uob S1 = getMessagesController().S1();
        long j = this.b;
        nob z = S1.z(2, -1, -j, true);
        this.G0 = z;
        if (z != null) {
            this.H0 = z.o();
        }
        if (this.a != null) {
            s0();
        } else {
            cq7.w1(this.currentAccount).j3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        qqa qqaVar = this.J0;
        if (qqaVar != null) {
            qqaVar.a();
            this.J0 = null;
        }
        ef[] efVarArr = this.k0;
        ef efVar = efVarArr[0];
        if (efVar != null) {
            efVar.dismiss();
            efVarArr[0] = null;
        }
        nob nobVar = this.G0;
        if (nobVar != null) {
            nobVar.z(this.H0);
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
            cc2 cc2Var = this.V;
            if (cc2Var != null) {
                cc2Var.i(d7c.v0(null, d7c.xj, false), d7c.v0(null, d7c.yj, false));
            }
            A0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void p0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        byte b = 1;
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new qh7(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().n1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        cn.g3(new hjb(this, arrayList, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v94 */
    public final void q0(TLObject tLObject) {
        final mkb mkbVar;
        ?? r10;
        String str;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str3;
        int i = 10;
        if (tLObject instanceof TL_stats.TL_broadcastStats) {
            TL_stats.TL_broadcastStats tL_broadcastStats = (TL_stats.TL_broadcastStats) tLObject;
            final zjb[] zjbVarArr = {n0(tL_broadcastStats.iv_interactions_graph, uo6.M0(2131748915, "IVInteractionsChartTitle"), 1, false), n0(tL_broadcastStats.followers_graph, uo6.M0(2131750528, "FollowersChartTitle"), 0, false), n0(tL_broadcastStats.top_hours_graph, uo6.M0(2131743481, "TopHoursChartTitle"), 0, false), n0(tL_broadcastStats.interactions_graph, uo6.M0(2131742976, "ViewsAndSharesChartTitle"), 1, false), n0(tL_broadcastStats.growth_graph, uo6.M0(2131749017, "GrowthChartTitle"), 0, false), n0(tL_broadcastStats.views_by_source_graph, uo6.M0(2131742975, "ViewsBySourceChartTitle"), 2, false), n0(tL_broadcastStats.new_followers_by_source_graph, uo6.M0(2131747908, "NewFollowersBySourceChartTitle"), 2, false), n0(tL_broadcastStats.languages_graph, uo6.M0(2131748680, "LanguagesChartTitle"), 4, true), n0(tL_broadcastStats.mute_graph, uo6.M0(2131747485, "NotificationsChartTitle"), 0, false), n0(tL_broadcastStats.reactions_by_emotion_graph, uo6.M0(2131745949, "ReactionsByEmotionChartTitle"), 2, false), n0(tL_broadcastStats.story_interactions_graph, uo6.M0(2131744109, "StoryInteractionsChartTitle"), 1, false), n0(tL_broadcastStats.story_reactions_by_emotion_graph, uo6.M0(2131743954, "StoryReactionsByEmotionChartTitle"), 2, false)};
            zjb zjbVar = zjbVarArr[2];
            if (zjbVar != null) {
                zjbVar.n = true;
            }
            ikb ikbVar = new ikb();
            fld a = ikb.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            ikbVar.o = uo6.M0(2131745942, "ReactionsPerPost");
            ikbVar.p = (String) a.b;
            ikbVar.q = (String) a.c;
            ikbVar.r = ((Boolean) a.d).booleanValue();
            ikbVar.s = ((Boolean) a.e).booleanValue();
            fld a2 = ikb.a(tL_broadcastStats.reactions_per_story);
            ikbVar.t = uo6.M0(2131745941, "ReactionsPerStory");
            ikbVar.u = (String) a2.b;
            ikbVar.v = (String) a2.c;
            ikbVar.w = ((Boolean) a2.d).booleanValue();
            ikbVar.x = ((Boolean) a2.e).booleanValue();
            fld a3 = ikb.a(tL_broadcastStats.views_per_story);
            ikbVar.y = uo6.M0(2131742973, "ViewsPerStory");
            ikbVar.z = (String) a3.b;
            ikbVar.A = (String) a3.c;
            ikbVar.B = ((Boolean) a3.d).booleanValue();
            ikbVar.C = ((Boolean) a3.e).booleanValue();
            fld a4 = ikb.a(tL_broadcastStats.shares_per_story);
            ikbVar.D = uo6.M0(2131744953, "SharesPerStory");
            ikbVar.E = (String) a4.b;
            ikbVar.F = (String) a4.c;
            ikbVar.G = ((Boolean) a4.d).booleanValue();
            ikbVar.H = ((Boolean) a4.e).booleanValue();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev = tL_broadcastStats.followers;
            String str4 = "TopHoursChartTitle";
            double d = tL_statsAbsValueAndPrev.current;
            double d2 = tL_statsAbsValueAndPrev.previous;
            int i2 = (int) (d - d2);
            float abs = d2 == 0.0d ? 0.0f : Math.abs((i2 / ((float) d2)) * 100.0f);
            ikbVar.a = uo6.M0(2131750528, "FollowersChartTitle");
            ikbVar.b = cn.p0((int) tL_broadcastStats.followers.current, 0);
            if (i2 == 0 || abs == 0.0f) {
                ikbVar.c = "";
            } else {
                int i3 = (int) abs;
                if (abs == i3) {
                    Locale locale = Locale.ENGLISH;
                    ikbVar.c = ((i2 > 0 ? str2 : "") + cn.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    ikbVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i2 > 0 ? str2 : "") + cn.p0(i2, 0), Float.valueOf(abs), "%");
                }
            }
            ikbVar.d = i2 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev2 = tL_broadcastStats.shares_per_post;
            double d3 = tL_statsAbsValueAndPrev2.current;
            double d4 = tL_statsAbsValueAndPrev2.previous;
            int i4 = (int) (d3 - d4);
            float abs2 = d4 == 0.0d ? 0.0f : Math.abs((i4 / ((float) d4)) * 100.0f);
            ikbVar.i = uo6.M0(2131744954, "SharesPerPost");
            ikbVar.j = cn.p0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 == 0 || abs2 == 0.0f) {
                ikbVar.k = "";
            } else {
                int i5 = (int) abs2;
                if (abs2 == i5) {
                    Locale locale2 = Locale.ENGLISH;
                    ikbVar.k = ((i4 > 0 ? str2 : "") + cn.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    ikbVar.k = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i4 > 0 ? str2 : "") + cn.p0(i4, 0), Float.valueOf(abs2), "%");
                }
            }
            ikbVar.l = i4 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev3 = tL_broadcastStats.views_per_post;
            double d5 = tL_statsAbsValueAndPrev3.current;
            double d6 = tL_statsAbsValueAndPrev3.previous;
            int i6 = (int) (d5 - d6);
            float abs3 = d6 == 0.0d ? 0.0f : Math.abs((i6 / ((float) d6)) * 100.0f);
            ikbVar.e = uo6.M0(2131742974, "ViewsPerPost");
            ikbVar.f = cn.p0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 == 0 || abs3 == 0.0f) {
                ikbVar.g = "";
            } else {
                int i7 = (int) abs3;
                if (abs3 == i7) {
                    Locale locale3 = Locale.ENGLISH;
                    ikbVar.g = ((i6 > 0 ? str2 : "") + cn.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    ikbVar.g = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i6 > 0 ? str2 : "") + cn.p0(i6, 0), Float.valueOf(abs3), "%");
                }
            }
            ikbVar.h = i6 >= 0;
            TL_stats.TL_statsPercentValue tL_statsPercentValue = tL_broadcastStats.enabled_notifications;
            float f = (float) ((tL_statsPercentValue.part / tL_statsPercentValue.total) * 100.0d);
            ikbVar.m = uo6.M0(2131751066, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale4 = Locale.ENGLISH;
                ikbVar.n = bs1.o(i8, "%");
            } else {
                ikbVar.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            mkbVar = this;
            mkbVar.f = ikbVar;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            mkbVar.i0 = tL_statsDateRangeDays.max_date * 1000;
            mkbVar.j0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = mkbVar.y0;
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
                kkb kkbVar = new kkb();
                kkbVar.a = postInteractionCounters2;
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersMessage) {
                    arrayList3.add(kkbVar);
                    str3 = str4;
                    mkbVar.w0.put(kkbVar.b(), i9);
                    i9++;
                } else {
                    str3 = str4;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(kkbVar.b()));
                    mkbVar.A0.add(kkbVar);
                    mkbVar.x0.put(kkbVar.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str4 = str3;
            }
            str = str4;
            cn.g3(new hjb(mkbVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((kkb) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                qs7 messagesStorage = mkbVar.getMessagesStorage();
                long j = -mkbVar.b;
                int i14 = mkbVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new cr7(messagesStorage, gcc.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, j, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            final Object[] objArr = 0 == true ? 1 : 0;
            cn.g3(new Runnable(mkbVar) { // from class: ijb
                public final /* synthetic */ mkb b;

                {
                    this.b = mkbVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr;
                    zjb[] zjbVarArr2 = zjbVarArr;
                    mkb mkbVar2 = this.b;
                    mkbVar2.getClass();
                    switch (b2) {
                        case 0:
                            mkbVar2.r = zjbVarArr2[0];
                            mkbVar2.h = zjbVarArr2[1];
                            mkbVar2.e = zjbVarArr2[2];
                            mkbVar2.n = zjbVarArr2[3];
                            mkbVar2.d = zjbVarArr2[4];
                            mkbVar2.s = zjbVarArr2[5];
                            mkbVar2.w = zjbVarArr2[6];
                            mkbVar2.x = zjbVarArr2[7];
                            mkbVar2.y = zjbVarArr2[8];
                            mkbVar2.H = zjbVarArr2[9];
                            mkbVar2.I = zjbVarArr2[10];
                            mkbVar2.J = zjbVarArr2[11];
                            mkbVar2.o0(zjbVarArr2);
                            break;
                        default:
                            mkbVar2.d = zjbVarArr2[0];
                            mkbVar2.L = zjbVarArr2[1];
                            mkbVar2.M = zjbVarArr2[2];
                            mkbVar2.N = zjbVarArr2[3];
                            mkbVar2.O = zjbVarArr2[4];
                            mkbVar2.P = zjbVarArr2[5];
                            mkbVar2.e = zjbVarArr2[6];
                            mkbVar2.Q = zjbVarArr2[7];
                            mkbVar2.o0(zjbVarArr2);
                            break;
                    }
                }
            });
        } else {
            mkbVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            zjb n0 = n0(tL_megagroupStats.growth_graph, uo6.M0(2131749017, "GrowthChartTitle"), r10, r10);
            zjb n02 = n0(tL_megagroupStats.members_graph, uo6.M0(2131749069, "GroupMembersChartTitle"), r10, r10);
            zjb n03 = n0(tL_megagroupStats.new_members_by_source_graph, uo6.M0(2131747905, "NewMembersBySourceChartTitle"), 2, r10);
            zjb n04 = n0(tL_megagroupStats.languages_graph, uo6.M0(2131748257, "MembersLanguageChartTitle"), 4, true);
            zjb n05 = n0(tL_megagroupStats.messages_graph, uo6.M0(2131748096, "MessagesChartTitle"), 2, r10);
            zjb n06 = n0(tL_megagroupStats.actions_graph, uo6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            zjb n07 = n0(tL_megagroupStats.top_hours_graph, uo6.M0(2131743481, str), r10, r10);
            zjb n08 = n0(tL_megagroupStats.weekdays_graph, uo6.M0(2131743482, "TopDaysOfWeekChartTitle"), 4, r10);
            final zjb[] zjbVarArr2 = new zjb[8];
            zjbVarArr2[r10] = n0;
            zjbVarArr2[1] = n02;
            zjbVarArr2[2] = n03;
            zjbVarArr2[3] = n04;
            zjbVarArr2[4] = n05;
            zjbVarArr2[5] = n06;
            zjbVarArr2[6] = n07;
            zjbVarArr2[7] = n08;
            zjb zjbVar2 = zjbVarArr2[6];
            if (zjbVar2 != null) {
                zjbVar2.n = true;
            }
            zjb zjbVar3 = zjbVarArr2[7];
            if (zjbVar3 != null) {
                zjbVar3.o = true;
            }
            jkb jkbVar = new jkb();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev4 = tL_megagroupStats.members;
            double d7 = tL_statsAbsValueAndPrev4.current;
            double d8 = tL_statsAbsValueAndPrev4.previous;
            int i15 = (int) (d7 - d8);
            float abs4 = d8 == 0.0d ? 0.0f : Math.abs((i15 / ((float) d8)) * 100.0f);
            jkbVar.a = uo6.M0(2131748256, "MembersOverviewTitle");
            jkbVar.b = cn.p0((int) tL_megagroupStats.members.current, 0);
            if (i15 == 0 || abs4 == 0.0f) {
                jkbVar.c = "";
            } else {
                int i16 = (int) abs4;
                if (abs4 == i16) {
                    Locale locale5 = Locale.ENGLISH;
                    jkbVar.c = ((i15 > 0 ? str2 : "") + cn.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    jkbVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i15 > 0 ? str2 : "") + cn.p0(i15, 0), Float.valueOf(abs4), "%");
                }
            }
            jkbVar.d = i15 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev5 = tL_megagroupStats.viewers;
            double d9 = tL_statsAbsValueAndPrev5.current;
            double d10 = tL_statsAbsValueAndPrev5.previous;
            int i17 = (int) (d9 - d10);
            float abs5 = d10 == 0.0d ? 0.0f : Math.abs((i17 / ((float) d10)) * 100.0f);
            jkbVar.i = uo6.M0(2131742978, "ViewingMembers");
            jkbVar.j = cn.p0((int) tL_megagroupStats.viewers.current, 0);
            if (i17 == 0 || abs5 == 0.0f) {
                jkbVar.k = "";
            } else {
                Locale locale6 = Locale.ENGLISH;
                jkbVar.k = (i17 > 0 ? str2 : "") + cn.p0(i17, 0);
            }
            jkbVar.l = i17 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev6 = tL_megagroupStats.posters;
            double d11 = tL_statsAbsValueAndPrev6.current;
            double d12 = tL_statsAbsValueAndPrev6.previous;
            int i18 = (int) (d11 - d12);
            float abs6 = d12 == 0.0d ? 0.0f : Math.abs((i18 / ((float) d12)) * 100.0f);
            jkbVar.m = uo6.M0(2131746633, "PostingMembers");
            jkbVar.n = cn.p0((int) tL_megagroupStats.posters.current, 0);
            if (i18 == 0 || abs6 == 0.0f) {
                jkbVar.o = "";
            } else {
                Locale locale7 = Locale.ENGLISH;
                jkbVar.o = (i18 > 0 ? str2 : "") + cn.p0(i18, 0);
            }
            jkbVar.p = i18 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev7 = tL_megagroupStats.messages;
            double d13 = tL_statsAbsValueAndPrev7.current;
            double d14 = tL_statsAbsValueAndPrev7.previous;
            int i19 = (int) (d13 - d14);
            float abs7 = d14 == 0.0d ? 0.0f : Math.abs((i19 / ((float) d14)) * 100.0f);
            jkbVar.e = uo6.M0(2131748087, "MessagesOverview");
            jkbVar.f = cn.p0((int) tL_megagroupStats.messages.current, 0);
            if (i19 == 0 || abs7 == 0.0f) {
                jkbVar.g = "";
            } else {
                Locale locale8 = Locale.ENGLISH;
                jkbVar.g = (i19 > 0 ? str2 : "") + cn.p0(i19, 0);
            }
            jkbVar.h = i19 >= 0;
            mkbVar.K = jkbVar;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            mkbVar.i0 = tL_statsDateRangeDays2.max_date * 1000;
            mkbVar.j0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = mkbVar.R;
                    arrayList2 = mkbVar.S;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    gkb gkbVar = new gkb();
                    gkbVar.a = gkb.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(uo6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(uo6.a0("CharactersPerMessage", null, 2131752178, uo6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
                    }
                    gkbVar.b = sb.toString();
                    int i22 = i;
                    if (arrayList2.size() < i22) {
                        arrayList2.add(gkbVar);
                    }
                    arrayList.add(gkbVar);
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
                    gkb gkbVar2 = new gkb();
                    gkbVar2.a = gkb.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(uo6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(uo6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(uo6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    gkbVar2.b = sb2.toString();
                    mkbVar.U.add(gkbVar2);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    gkb gkbVar3 = new gkb();
                    gkbVar3.a = gkb.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        gkbVar3.b = uo6.G(i26, "Invitations", new Object[0]);
                    } else {
                        gkbVar3.b = "";
                    }
                    mkbVar.T.add(gkbVar3);
                }
            }
            final byte b2 = 1;
            cn.g3(new Runnable(mkbVar) { // from class: ijb
                public final /* synthetic */ mkb b;

                {
                    this.b = mkbVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    zjb[] zjbVarArr22 = zjbVarArr2;
                    mkb mkbVar2 = this.b;
                    mkbVar2.getClass();
                    switch (b22) {
                        case 0:
                            mkbVar2.r = zjbVarArr22[0];
                            mkbVar2.h = zjbVarArr22[1];
                            mkbVar2.e = zjbVarArr22[2];
                            mkbVar2.n = zjbVarArr22[3];
                            mkbVar2.d = zjbVarArr22[4];
                            mkbVar2.s = zjbVarArr22[5];
                            mkbVar2.w = zjbVarArr22[6];
                            mkbVar2.x = zjbVarArr22[7];
                            mkbVar2.y = zjbVarArr22[8];
                            mkbVar2.H = zjbVarArr22[9];
                            mkbVar2.I = zjbVarArr22[10];
                            mkbVar2.J = zjbVarArr22[11];
                            mkbVar2.o0(zjbVarArr22);
                            break;
                        default:
                            mkbVar2.d = zjbVarArr22[0];
                            mkbVar2.L = zjbVarArr22[1];
                            mkbVar2.M = zjbVarArr22[2];
                            mkbVar2.N = zjbVarArr22[3];
                            mkbVar2.O = zjbVarArr22[4];
                            mkbVar2.P = zjbVarArr22[5];
                            mkbVar2.e = zjbVarArr22[6];
                            mkbVar2.Q = zjbVarArr22[7];
                            mkbVar2.o0(zjbVarArr22);
                            break;
                    }
                }
            });
        }
    }

    public final void r0() {
        TLMethod_channels_getMessages tLMethod_channels_getMessages = new TLMethod_channels_getMessages();
        tLMethod_channels_getMessages.id = new ArrayList<>();
        ArrayList arrayList = this.y0;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = this.w0.get(this.v0); i2 < size; i2++) {
            if (((kkb) arrayList.get(i2)).b == null) {
                tLMethod_channels_getMessages.id.add(cq7.l1(((kkb) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tLMethod_channels_getMessages.channel = cq7.w1(this.currentAccount).j1(this.b);
        this.D0 = true;
        getConnectionsManager().sendRequest(tLMethod_channels_getMessages, new gjb(this, (byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0() {
        TLMethod_stats_getBroadcastStats tLMethod_stats_getBroadcastStats;
        if (this.r0) {
            return;
        }
        boolean z = this.f0;
        long j = this.b;
        if (z) {
            TLMethod_stats_getMegagroupStats tLMethod_stats_getMegagroupStats = new TLMethod_stats_getMegagroupStats();
            tLMethod_stats_getMegagroupStats.channel = cq7.w1(this.currentAccount).j1(j);
            tLMethod_stats_getBroadcastStats = tLMethod_stats_getMegagroupStats;
        } else {
            TLMethod_stats_getBroadcastStats tLMethod_stats_getBroadcastStats2 = new TLMethod_stats_getBroadcastStats();
            tLMethod_stats_getBroadcastStats2.channel = cq7.w1(this.currentAccount).j1(j);
            tLMethod_stats_getBroadcastStats = tLMethod_stats_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_stats_getBroadcastStats, new gjb(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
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
            kkb kkbVar = (kkb) obj;
            qh7 f = this.G0.f(kkbVar.b());
            if (f != null) {
                kkbVar.b = f;
                arrayList.add(kkbVar);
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
        if (view instanceof yjb) {
            return;
        }
        if (!(view instanceof qua) || this.W.h1()) {
            if (view instanceof un1) {
                ((un1) view).a();
                return;
            }
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof qr2) {
            qr2 qr2Var = (qr2) background;
            if ((qr2Var.a instanceof ColorDrawable) && qr2Var.b != null) {
                int v0 = d7c.v0(null, d7c.V6, false);
                if (this.K0 == null || this.L0 != v0) {
                    this.L0 = v0;
                    this.K0 = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                ((ColorDrawable) qr2Var.a).setColor(d7c.v0(null, d7c.U6, false));
                qr2Var.b.setColorFilter(this.K0);
                view.invalidate();
                return;
            }
        }
        qr2 qr2Var2 = new qr2(new ColorDrawable(d7c.v0(null, d7c.U6, false)), d7c.Y0(org.telegram.messenger.a.b, R.drawable.greydivider, d7c.V6), 0, 0);
        qr2Var2.x = true;
        view.setBackground(qr2Var2);
    }

    public final void x0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            mb5[] mb5VarArr = this.u0;
            if (i2 >= mb5VarArr.length) {
                return;
            }
            mb5VarArr[i2].f(i2 == i, z);
            i2++;
        }
    }

    public final void y0(boolean z, float f) {
        for (int i = 0; i < this.u0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            mb5 mb5Var = this.u0[i];
            mb5Var.N = max;
            mb5Var.M = z;
            mb5Var.invalidate();
        }
        this.s0.invalidate();
    }

    public final void z0() {
        ArrayList arrayList = this.C0;
        arrayList.clear();
        arrayList.addAll(this.z0);
        arrayList.addAll(this.B0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$-CC.comparingLong(new aj((byte) 4))));
    }
}
