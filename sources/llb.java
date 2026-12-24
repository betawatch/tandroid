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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class llb extends e implements f38 {
    public final ArrayList A0;
    public final ArrayList B0;
    public final ArrayList C0;
    public boolean D0;
    public boolean E0;
    public zkb F0;
    public mpb G0;
    public ykb H;
    public int H0;
    public ykb I;
    public final l3b I0;
    public ykb J;
    public qra J0;
    public ilb K;
    public PorterDuffColorFilter K0;
    public ykb L;
    public int L0;
    public ykb M;
    public ykb N;
    public ykb O;
    public ykb P;
    public ykb Q;
    public final ArrayList R;
    public final ArrayList S;
    public final ArrayList T;
    public final ArrayList U;
    public ec2 V;
    public mkb W;
    public di6 X;
    public final js Y;
    public yj9 Z;
    public TLRPC.ChatFull a;
    public rkb a0;
    public final long b;
    public nkb b0;
    public boolean c;
    public lz c0;
    public ykb d;
    public ii0 d0;
    public ykb e;
    public LinearLayout e0;
    public hlb f;
    public final boolean f0;
    public final boolean g0;
    public ykb h;
    public final boolean h0;
    public long i0;
    public long j0;
    public final ef[] k0;
    public kkb l0;
    public xj1 m0;
    public ykb n;
    public pm1 n0;
    public View o0;
    public FrameLayout p0;
    public fp0 q0;
    public ykb r;
    public final boolean r0;
    public ykb s;
    public uw6 s0;
    public FrameLayout t0;
    public ob5[] u0;
    public int v0;
    public ykb w;
    public final SparseIntArray w0;
    public ykb x;
    public final SparseIntArray x0;
    public ykb y;
    public final ArrayList y0;
    public final ArrayList z0;

    public llb(Bundle bundle) {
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
        this.I0 = new l3b((Object) this, (byte) 2);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.f0 = bundle.getBoolean("is_megagroup", false);
        this.g0 = bundle.getBoolean("start_from_boosts", false);
        this.h0 = bundle.getBoolean("start_from_monetization", false);
        this.r0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().O0(j);
    }

    public static e l0(TLRPC.Chat chat, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        bundle.putBoolean("is_megagroup", chat.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        TLRPC.ChatFull O0 = pq7.v1(hwc.w0).O0(chat.id);
        return (O0 == null || !(O0.can_view_stats || O0.can_view_stars_revenue)) ? new kr0(-chat.id) : new llb(bundle);
    }

    public static un1 m0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new un1(jSONObject);
        }
        if (i == 1) {
            return new pw3(jSONObject);
        }
        if (i == 2) {
            p9b p9bVar = new p9b(jSONObject);
            int length = ((tn1) p9bVar.d.get(0)).a.length;
            int size = p9bVar.d.size();
            p9bVar.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = p9bVar.l;
                if (i2 >= length) {
                    p9bVar.m = new aj4(jArr);
                    return p9bVar;
                }
                jArr[i2] = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    long[] jArr2 = p9bVar.l;
                    jArr2[i2] = jArr2[i2] + ((tn1) p9bVar.d.get(i3)).a[i2];
                }
                i2++;
            }
        } else {
            if (i != 4) {
                return null;
            }
            t9b t9bVar = new t9b(jSONObject);
            if (z) {
                long[] jArr3 = new long[t9bVar.d.size()];
                int[] iArr = new int[t9bVar.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < t9bVar.d.size(); i4++) {
                    int length2 = t9bVar.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((tn1) t9bVar.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < t9bVar.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > t9bVar.a.length / 2.0f) {
                        arrayList.add((tn1) t9bVar.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    t9bVar.d.remove((tn1) obj);
                }
            }
            int length3 = ((tn1) t9bVar.d.get(0)).a.length;
            int size3 = t9bVar.d.size();
            t9bVar.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = t9bVar.l;
                if (i8 >= length3) {
                    new aj4(jArr4);
                    return t9bVar;
                }
                jArr4[i8] = 0;
                for (int i9 = 0; i9 < size3; i9++) {
                    long[] jArr5 = t9bVar.l;
                    jArr5[i8] = jArr5[i8] + ((tn1) t9bVar.d.get(i9)).a[i8];
                }
                i8++;
            }
        }
    }

    public static ykb n0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        ykb ykbVar = new ykb(str, i);
        ykbVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                un1 m0 = m0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                ykbVar.d = m0;
                if (m0 != null) {
                    m0.h = statsGraph.rate;
                }
                ykbVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (m0 == null || (jArr2 = m0.a) == null || jArr2.length < 2) {
                    ykbVar.l = true;
                }
                if (i == 4 && m0 != null && (jArr = m0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    ykbVar.e = new t9b(m0, j);
                    ykbVar.c = j;
                    return ykbVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            ykbVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return ykbVar;
    }

    public static void u0(ykb ykbVar, ArrayList arrayList, o9c o9cVar) {
        un1 un1Var;
        if (ykbVar == null || (un1Var = ykbVar.d) == null) {
            return;
        }
        ArrayList arrayList2 = un1Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            tn1 tn1Var = (tn1) obj;
            int i2 = tn1Var.g;
            if (i2 >= 0) {
                if (!l8c.e1(i2)) {
                    l8c.z1(tn1Var.g, l8c.I == l8c.J ? tn1Var.i : tn1Var.h, false);
                    l8c.Zl[tn1Var.g] = tn1Var.h;
                }
                arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, o9cVar, tn1Var.g));
            }
        }
    }

    public final void A0() {
        mkb mkbVar;
        mkb mkbVar2;
        mkb mkbVar3;
        mkb mkbVar4;
        mkb mkbVar5 = this.W;
        if (mkbVar5 != null) {
            int childCount = mkbVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                mkbVar = this.W;
                if (i2 >= childCount) {
                    break;
                }
                w0(mkbVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = mkbVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                mkbVar2 = this.W;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                w0(mkbVar2.Z(i3));
                i3++;
            }
            int cachedChildCount = mkbVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                mkbVar3 = this.W;
                if (i4 >= cachedChildCount) {
                    break;
                }
                w0(mkbVar3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = mkbVar3.getAttachedScrapChildCount();
            while (true) {
                mkbVar4 = this.W;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                w0(mkbVar4.R(i));
                i++;
            }
            mkbVar4.getRecycledViewPool().a();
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
        pm1 pm1Var = this.n0;
        if (pm1Var != null && pm1Var.getParent() == this.l0) {
            pm1 pm1Var2 = this.n0;
            if (pm1Var2.getVisibility() == 0 && pm1Var2.b1.getVisibility() != 0) {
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
                fp0 fp0Var = this.q0;
                this.o0.setTranslationY((-(1.0f - ((fp0Var != null ? fp0Var.e : 0.0f) * f))) * cn.M(44.0f));
            }
        }
        z = false;
        if (z) {
        }
        this.p0.setVisibility((z || f <= 0.0f) ? 4 : 0);
        fp0 fp0Var2 = this.q0;
        this.o0.setTranslationY((-(1.0f - ((fp0Var2 != null ? fp0Var2.e : 0.0f) * f))) * cn.M(44.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.j7));
        hashSet.add(Integer.valueOf(l8c.p6));
        hashSet.add(Integer.valueOf(l8c.o6));
        hashSet.add(Integer.valueOf(l8c.g6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.ak));
        hashSet.add(Integer.valueOf(l8c.r6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.b5));
        hashSet.add(Integer.valueOf(l8c.Mj));
        hashSet.add(Integer.valueOf(l8c.Lj));
        hashSet.add(Integer.valueOf(l8c.Kj));
        hashSet.add(Integer.valueOf(l8c.Jj));
        hashSet.add(Integer.valueOf(l8c.Ij));
        hashSet.add(Integer.valueOf(l8c.Hj));
        hashSet.add(Integer.valueOf(l8c.d5));
        hashSet.add(Integer.valueOf(l8c.u6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        int i2;
        boolean z;
        llb llbVar = this;
        byte b = 1;
        llbVar.setHasOwnBackground(true);
        llbVar.d0 = new ii0((h8c) null);
        pq7 v1 = pq7.v1(llbVar.currentAccount);
        long j = llbVar.b;
        TLRPC.Chat N0 = v1.N0(Long.valueOf(j));
        TLRPC.ChatFull O0 = pq7.v1(llbVar.currentAccount).O0(j);
        boolean z2 = O0 != null && O0.can_view_stats;
        boolean R = hh2.R(N0);
        boolean z3 = O0 != null && (O0.can_view_revenue || O0.can_view_stars_revenue);
        ArrayList arrayList = new ArrayList(3);
        if (z2) {
            arrayList.add(ob5.c(context, llbVar.resourceProvider, nb5.N, 2131744342));
        }
        arrayList.add(ob5.c(context, llbVar.resourceProvider, nb5.T, 2131753118));
        if (z3) {
            arrayList.add(ob5.c(context, llbVar.resourceProvider, nb5.U, 2131748038));
        }
        llbVar.u0 = (ob5[]) arrayList.toArray(new ob5[0]);
        uw6 uw6Var = new uw6(context, llbVar.resourceProvider);
        llbVar.s0 = uw6Var;
        uw6Var.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
        llbVar.s0.setMaxWidth(cn.M(344.0f));
        llbVar.s0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        llbVar.t0 = frameLayout2;
        frameLayout2.setOnClickListener(new q30(b));
        llbVar.t0.addView(llbVar.s0, mgf.e(-1, 72, 81));
        llbVar.t0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            ob5[] ob5VarArr = llbVar.u0;
            if (i3 >= ob5VarArr.length) {
                break;
            }
            ob5 ob5Var = ob5VarArr[i3];
            ob5Var.setOnClickListener(new v0(llbVar, i3, (byte) 28));
            llbVar.s0.addView(llbVar.u0[i3]);
            llbVar.s0.j(ob5Var, true, false);
            i3++;
        }
        llbVar.l0 = new kkb(llbVar, llbVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            xj1 xj1Var = new xj1(llbVar, -j, llbVar.getResourceProvider());
            llbVar.m0 = xj1Var;
            xj1Var.J.setCaptureSectionsDecoratorAllowed(true);
            llbVar.glassEngine.b(llbVar.m0.J);
        }
        if (z3) {
            Activity parentActivity = llbVar.getParentActivity();
            int i4 = llbVar.currentAccount;
            long j2 = -j;
            h8c resourceProvider = llbVar.getResourceProvider();
            frameLayout = frameLayout3;
            ka5 ka5Var = llbVar.glassEngine;
            if (hh2.V(N0) && O0.can_view_revenue) {
                i2 = -1;
                z = true;
            } else {
                i2 = -1;
                z = false;
            }
            i = i2;
            pm1 pm1Var = new pm1(parentActivity, llbVar, i4, j2, resourceProvider, ka5Var, z, O0.can_view_stars_revenue);
            llbVar = llbVar;
            llbVar.n0 = pm1Var;
            pm1Var.a1.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z4 = z2;
        FrameLayout frameLayout4 = frameLayout;
        llbVar.l0.setAdapter(new lkb(llbVar, z4, R, z3, frameLayout4));
        boolean z5 = llbVar.r0;
        boolean z6 = R && !z5;
        llbVar.c = z6;
        if (z6) {
            if (llbVar.g0) {
                llbVar.l0.setPosition(z4 ? 1 : 0);
            } else if (llbVar.h0) {
                llbVar.l0.setPosition(((z5 || !R) ? 0 : 1) + (z4 ? 1 : 0));
            }
        }
        llbVar.x0(llbVar.l0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(llbVar.getParentActivity());
        frameLayout5.addView(llbVar.l0, mgf.g());
        View view = new View(context);
        llbVar.o0 = view;
        frameLayout5.addView(view, mgf.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        llbVar.p0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(llbVar.p0, mgf.g());
        frameLayout5.addView(llbVar.simpleActionBar);
        if (llbVar.c) {
            llbVar.setBulletinDelegate(new f10((byte) 12));
            llbVar.t0.setBackground(llbVar.getBaseSimpleGlass().d(llbVar.t0));
            frameLayout5.addView(llbVar.t0, mgf.e(i, -2, 80));
        }
        llbVar.fragmentView = frameLayout5;
        mkb mkbVar = new mkb(llbVar, context);
        llbVar.W = mkbVar;
        mkbVar.setCaptureSectionsDecoratorAllowed(true);
        llbVar.W.setSections(true);
        llbVar.W.setClipToPadding(false);
        llbVar.glassEngine.b(llbVar.W);
        llbVar.W.z1();
        LinearLayout linearLayout = new LinearLayout(context);
        llbVar.e0 = linearLayout;
        linearLayout.setOrientation(1);
        yj9 yj9Var = new yj9(context);
        llbVar.Z = yj9Var;
        yj9Var.setAutoRepeat(true);
        llbVar.Z.f(R.raw.statistic_preload, j38.E1, j38.E1, null);
        llbVar.Z.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        int i5 = l8c.xj;
        n9c.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(xo6.M0(2131748413, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = l8c.yj;
        n9c.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(xo6.M0(2131748412, null));
        textView2.setGravity(1);
        llbVar.e0.addView(llbVar.Z, mgf.t(j38.E1, j38.E1, 1, 0, 0, 0, 20));
        llbVar.e0.addView(textView, mgf.t(-2, -2, 1, 0, 0, 0, 10));
        llbVar.e0.addView(textView2, mgf.r(-2, -2, 1));
        frameLayout4.addView(llbVar.e0, mgf.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        rkb rkbVar = llbVar.a0;
        if (rkbVar == null) {
            rkbVar = new rkb(llbVar);
            llbVar.a0 = rkbVar;
        }
        llbVar.W.setAdapter(rkbVar);
        di6 di6Var = new di6();
        llbVar.X = di6Var;
        llbVar.W.setLayoutManager(di6Var);
        llbVar.b0 = new nkb();
        llbVar.W.setItemAnimator(null);
        llbVar.W.l(new ucb(llbVar, (byte) 3));
        byte b2 = 17;
        llbVar.W.setOnItemClickListener(new ng9(llbVar, b2));
        llbVar.W.setOnItemLongClickListener(new jkb(llbVar));
        frameLayout4.addView(llbVar.W);
        llbVar.V = new ec2(context, null, false, null);
        TLRPC.Chat N02 = llbVar.getMessagesController().N0(Long.valueOf(j));
        llbVar.V.setChatAvatar(N02);
        llbVar.simpleActionBar.setBackButtonDrawable(new ag0(false));
        llbVar.simpleActionBar.setTitle(N02 == null ? "" : N02.title);
        llbVar.simpleActionBar.setActionBarMenuOnItemClick(new v49(llbVar, b2));
        llbVar.V.i(l8c.v0(null, i5, false), l8c.v0(null, i6, false));
        boolean z7 = llbVar.E0;
        l3b l3bVar = llbVar.I0;
        if (z7) {
            llbVar.e0.setAlpha(0.0f);
            cn.h3(l3bVar, 500L);
            llbVar.e0.setVisibility(0);
            llbVar.W.setVisibility(8);
        } else {
            cn.r(l3bVar);
            llbVar.e0.setVisibility(8);
            llbVar.W.setVisibility(0);
        }
        io0 c = llbVar.getBaseSimpleGlass().c.c(llbVar.s0, fie.g(llbVar.resourceProvider), false);
        j19.s(c, cn.M(28.0f), 7.666f);
        llbVar.s0.setBackground(c);
        llbVar.glassEngine.c(llbVar.l0);
        zi0 baseSimpleGlass = llbVar.getBaseSimpleGlass();
        kkb kkbVar = llbVar.l0;
        v4b v4bVar = llbVar.simpleActionBar;
        h8c h8cVar = llbVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = kkbVar;
        baseSimpleGlass.a.c(kkbVar);
        baseSimpleGlass.l(frameLayout5, v4bVar, h8cVar);
        llbVar.q0 = new fp0(0, new jkb(llbVar), m93.h, 380L, false);
        pm1 pm1Var2 = llbVar.n0;
        byte b3 = 11;
        if (pm1Var2 != null) {
            zi0 baseSimpleGlass2 = llbVar.getBaseSimpleGlass();
            View view2 = pm1Var2.d1.e;
            io0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(fie.m(pm1Var2.q0));
            c2.r(cn.M(9.66f));
            c2.s(cn.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = llbVar.n0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            cn.F2(transactionTabs);
            llbVar.p0.addView(transactionTabs, layoutParams);
            llbVar.n0.setTabsPinnedChangedListener(new adb(llbVar, b3));
            llbVar.q0.a(llbVar.n0.i0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new gc(llbVar, b3));
        llbVar.getBaseSimpleGlass().p = new yn3(llbVar, frameLayout5, new gf(frameLayout5, (byte) 2), b);
        llbVar.getBaseSimpleGlass().o = null;
        llbVar.simpleActionBar.setBackground(null);
        llbVar.o0.setBackground(llbVar.getBaseSimpleGlass().b(llbVar.o0));
        cn.F2(llbVar.V.e);
        frameLayout5.addView(llbVar.V.e, mgf.e(42, 42, 53));
        llbVar.k0();
        llbVar.fragmentView.setBackgroundColor(llbVar.getThemedColor(l8c.U6));
        llbVar.F0 = new zkb(llbVar.a0, llbVar.X);
        return llbVar.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        int i3 = 0;
        if (i == j38.G5) {
            if (((mpb) objArr[0]) == this.G0) {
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
        if (i == j38.Y2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                e eVar = fragmentStack.size() >= 2 ? (e) ds1.n(2, fragmentStack) : null;
                if (eVar instanceof jd2) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                e eVar2 = fragmentStack2.size() >= 2 ? (e) ds1.n(2, fragmentStack2) : null;
                if (!booleanValue) {
                    finishFragment();
                    if (eVar2 instanceof ProfileActivity) {
                        xp0.f(eVar2, chat, false);
                        return;
                    }
                    return;
                }
                e eVar3 = fragmentStack2.size() >= 3 ? (e) ds1.n(3, fragmentStack2) : null;
                if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                }
                finishFragment();
                if (eVar3 instanceof yx1) {
                    xp0.f(eVar3, chat, true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != j38.C) {
            if (i == j38.V) {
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
                fi7 fi7Var = (fi7) arrayList2.get(i4);
                int i5 = this.w0.get(fi7Var.i1(), -1);
                if (i5 >= 0 && ((jlb) arrayList.get(i5)).b() == fi7Var.i1()) {
                    if (fi7Var.Z) {
                        arrayList3.add((jlb) arrayList.get(i5));
                    } else {
                        ((jlb) arrayList.get(i5)).b = fi7Var;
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
                jlb jlbVar = (jlb) arrayList.get(i3);
                if (jlbVar.b == null) {
                    this.v0 = jlbVar.b();
                    break;
                } else {
                    arrayList4.add(jlbVar);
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
        arrayList.add(new p9c(this.W, 0, new Class[]{wn1.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.d5));
        if (this.f0) {
            while (i < 6) {
                u0(i == 0 ? this.d : i == 1 ? this.L : i == 2 ? this.M : i == 3 ? this.N : i == 4 ? this.O : this.P, arrayList, m30Var);
                i++;
            }
        } else {
            while (i < 12) {
                u0(i == 0 ? this.d : i == 1 ? this.h : i == 2 ? this.n : i == 3 ? this.r : i == 4 ? this.s : i == 5 ? this.w : i == 6 ? this.y : i == 7 ? this.e : i == 8 ? this.x : i == 9 ? this.H : i == 10 ? this.I : this.J, arrayList, m30Var);
                i++;
            }
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return or2.h(l8c.v0(null, l8c.X5, false)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        kkb kkbVar;
        if (motionEvent != null && this.n0 != null && (kkbVar = this.l0) != null) {
            View currentView = kkbVar.getCurrentView();
            pm1 pm1Var = this.n0;
            if (currentView == pm1Var && pm1Var.H((motionEvent.getX() - this.l0.getX()) - this.n0.getX(), (motionEvent.getY() - this.l0.getY()) - this.n0.getY())) {
                return false;
            }
        }
        kkb kkbVar2 = this.l0;
        if (kkbVar2 == null || (kkbVar2.b == 0 && kkbVar2.c == 1.0f)) {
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
            if (childAt instanceof xkb) {
                ((xkb) childAt).b.x0.d(false, true);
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
        mkb mkbVar = this.W;
        if (mkbVar != null) {
            b36 b36Var = this.mSystemInsets;
            zi0.i(mkbVar, b36Var.b, b36Var.d, currentActionBarHeight, M2);
        }
        xj1 xj1Var = this.m0;
        if (xj1Var != null) {
            uo9 uo9Var = xj1Var.J;
            b36 b36Var2 = this.mSystemInsets;
            zi0.i(uo9Var, b36Var2.b, b36Var2.d, currentActionBarHeight, M2);
        }
        pm1 pm1Var = this.n0;
        if (pm1Var != null) {
            b36 b36Var3 = this.mSystemInsets;
            int i = b36Var3.b;
            int i2 = b36Var3.d;
            pm1Var.X0 = i;
            pm1Var.Y0 = i2;
            pm1Var.Z0 = M2;
            int z = y50.z(48.0f, i, -cn.M(8.0f));
            int z2 = y50.z(48.0f, i2, -cn.M(8.0f));
            yuc yucVar = pm1Var.a1;
            cn.z3(yucVar, 0, z, 0, z2);
            yucVar.setPadding(yucVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i) - z, yucVar.getPaddingRight(), (i2 + M2) - z2);
            pm1Var.A(-z, -z2);
            pm1Var.C();
            pm1Var.requestLayout();
            pm1Var.invalidate();
        }
    }

    public final void o0(ykb[] ykbVarArr) {
        rkb rkbVar = this.a0;
        if (rkbVar != null) {
            rkbVar.E();
            this.W.setItemAnimator(null);
            this.a0.f();
        }
        this.E0 = false;
        LinearLayout linearLayout = this.e0;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        cn.r(this.I0);
        this.e0.animate().alpha(0.0f).setDuration(230L).setListener(new qib(this, (byte) 1));
        this.W.setVisibility(0);
        this.W.setAlpha(0.0f);
        this.W.animate().alpha(1.0f).setDuration(230L).start();
        for (ykb ykbVar : ykbVarArr) {
            if (ykbVar != null && ykbVar.d == null && ykbVar.f != null) {
                ykbVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new yr1(this, ykbVar, (byte) 1));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        qra qraVar = this.J0;
        if (qraVar != null) {
            qraVar.a();
            this.J0 = null;
        }
        j38 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        qra qraVar2 = new qra(notificationCenter, this);
        qraVar2.b(j38.C);
        qraVar2.b(j38.V);
        qraVar2.b(j38.Y2);
        qraVar2.b(j38.G5);
        this.J0 = qraVar2;
        upb R1 = getMessagesController().R1();
        long j = this.b;
        mpb z = R1.z(2, -1, -j, true);
        this.G0 = z;
        if (z != null) {
            this.H0 = z.o();
        }
        if (this.a != null) {
            s0();
        } else {
            pq7.v1(this.currentAccount).i3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        qra qraVar = this.J0;
        if (qraVar != null) {
            qraVar.a();
            this.J0 = null;
        }
        ef[] efVarArr = this.k0;
        ef efVar = efVarArr[0];
        if (efVar != null) {
            efVar.dismiss();
            efVarArr[0] = null;
        }
        mpb mpbVar = this.G0;
        if (mpbVar != null) {
            mpbVar.z(this.H0);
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
            ec2 ec2Var = this.V;
            if (ec2Var != null) {
                ec2Var.i(l8c.v0(null, l8c.xj, false), l8c.v0(null, l8c.yj, false));
            }
            A0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void p0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        byte b = 1;
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new fi7(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().n1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        cn.g3(new gkb(this, arrayList, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v94 */
    public final void q0(TLObject tLObject) {
        final llb llbVar;
        ?? r10;
        String str;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str3;
        int i = 10;
        if (tLObject instanceof TL_stats.TL_broadcastStats) {
            TL_stats.TL_broadcastStats tL_broadcastStats = (TL_stats.TL_broadcastStats) tLObject;
            final ykb[] ykbVarArr = {n0(tL_broadcastStats.iv_interactions_graph, xo6.M0(2131748912, "IVInteractionsChartTitle"), 1, false), n0(tL_broadcastStats.followers_graph, xo6.M0(2131750528, "FollowersChartTitle"), 0, false), n0(tL_broadcastStats.top_hours_graph, xo6.M0(2131743478, "TopHoursChartTitle"), 0, false), n0(tL_broadcastStats.interactions_graph, xo6.M0(2131742973, "ViewsAndSharesChartTitle"), 1, false), n0(tL_broadcastStats.growth_graph, xo6.M0(2131749014, "GrowthChartTitle"), 0, false), n0(tL_broadcastStats.views_by_source_graph, xo6.M0(2131742972, "ViewsBySourceChartTitle"), 2, false), n0(tL_broadcastStats.new_followers_by_source_graph, xo6.M0(2131747905, "NewFollowersBySourceChartTitle"), 2, false), n0(tL_broadcastStats.languages_graph, xo6.M0(2131748677, "LanguagesChartTitle"), 4, true), n0(tL_broadcastStats.mute_graph, xo6.M0(2131747482, "NotificationsChartTitle"), 0, false), n0(tL_broadcastStats.reactions_by_emotion_graph, xo6.M0(2131745946, "ReactionsByEmotionChartTitle"), 2, false), n0(tL_broadcastStats.story_interactions_graph, xo6.M0(2131744106, "StoryInteractionsChartTitle"), 1, false), n0(tL_broadcastStats.story_reactions_by_emotion_graph, xo6.M0(2131743951, "StoryReactionsByEmotionChartTitle"), 2, false)};
            ykb ykbVar = ykbVarArr[2];
            if (ykbVar != null) {
                ykbVar.n = true;
            }
            hlb hlbVar = new hlb();
            omd a = hlb.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            hlbVar.o = xo6.M0(2131745939, "ReactionsPerPost");
            hlbVar.p = (String) a.b;
            hlbVar.q = (String) a.c;
            hlbVar.r = ((Boolean) a.d).booleanValue();
            hlbVar.s = ((Boolean) a.e).booleanValue();
            omd a2 = hlb.a(tL_broadcastStats.reactions_per_story);
            hlbVar.t = xo6.M0(2131745938, "ReactionsPerStory");
            hlbVar.u = (String) a2.b;
            hlbVar.v = (String) a2.c;
            hlbVar.w = ((Boolean) a2.d).booleanValue();
            hlbVar.x = ((Boolean) a2.e).booleanValue();
            omd a3 = hlb.a(tL_broadcastStats.views_per_story);
            hlbVar.y = xo6.M0(2131742970, "ViewsPerStory");
            hlbVar.z = (String) a3.b;
            hlbVar.A = (String) a3.c;
            hlbVar.B = ((Boolean) a3.d).booleanValue();
            hlbVar.C = ((Boolean) a3.e).booleanValue();
            omd a4 = hlb.a(tL_broadcastStats.shares_per_story);
            hlbVar.D = xo6.M0(2131744950, "SharesPerStory");
            hlbVar.E = (String) a4.b;
            hlbVar.F = (String) a4.c;
            hlbVar.G = ((Boolean) a4.d).booleanValue();
            hlbVar.H = ((Boolean) a4.e).booleanValue();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev = tL_broadcastStats.followers;
            String str4 = "TopHoursChartTitle";
            double d = tL_statsAbsValueAndPrev.current;
            double d2 = tL_statsAbsValueAndPrev.previous;
            int i2 = (int) (d - d2);
            float abs = d2 == 0.0d ? 0.0f : Math.abs((i2 / ((float) d2)) * 100.0f);
            hlbVar.a = xo6.M0(2131750528, "FollowersChartTitle");
            hlbVar.b = cn.p0((int) tL_broadcastStats.followers.current, 0);
            if (i2 == 0 || abs == 0.0f) {
                hlbVar.c = "";
            } else {
                int i3 = (int) abs;
                if (abs == i3) {
                    Locale locale = Locale.ENGLISH;
                    hlbVar.c = ((i2 > 0 ? str2 : "") + cn.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    hlbVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i2 > 0 ? str2 : "") + cn.p0(i2, 0), Float.valueOf(abs), "%");
                }
            }
            hlbVar.d = i2 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev2 = tL_broadcastStats.shares_per_post;
            double d3 = tL_statsAbsValueAndPrev2.current;
            double d4 = tL_statsAbsValueAndPrev2.previous;
            int i4 = (int) (d3 - d4);
            float abs2 = d4 == 0.0d ? 0.0f : Math.abs((i4 / ((float) d4)) * 100.0f);
            hlbVar.i = xo6.M0(2131744951, "SharesPerPost");
            hlbVar.j = cn.p0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 == 0 || abs2 == 0.0f) {
                hlbVar.k = "";
            } else {
                int i5 = (int) abs2;
                if (abs2 == i5) {
                    Locale locale2 = Locale.ENGLISH;
                    hlbVar.k = ((i4 > 0 ? str2 : "") + cn.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    hlbVar.k = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i4 > 0 ? str2 : "") + cn.p0(i4, 0), Float.valueOf(abs2), "%");
                }
            }
            hlbVar.l = i4 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev3 = tL_broadcastStats.views_per_post;
            double d5 = tL_statsAbsValueAndPrev3.current;
            double d6 = tL_statsAbsValueAndPrev3.previous;
            int i6 = (int) (d5 - d6);
            float abs3 = d6 == 0.0d ? 0.0f : Math.abs((i6 / ((float) d6)) * 100.0f);
            hlbVar.e = xo6.M0(2131742971, "ViewsPerPost");
            hlbVar.f = cn.p0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 == 0 || abs3 == 0.0f) {
                hlbVar.g = "";
            } else {
                int i7 = (int) abs3;
                if (abs3 == i7) {
                    Locale locale3 = Locale.ENGLISH;
                    hlbVar.g = ((i6 > 0 ? str2 : "") + cn.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    hlbVar.g = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i6 > 0 ? str2 : "") + cn.p0(i6, 0), Float.valueOf(abs3), "%");
                }
            }
            hlbVar.h = i6 >= 0;
            TL_stats.TL_statsPercentValue tL_statsPercentValue = tL_broadcastStats.enabled_notifications;
            float f = (float) ((tL_statsPercentValue.part / tL_statsPercentValue.total) * 100.0d);
            hlbVar.m = xo6.M0(2131751066, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale4 = Locale.ENGLISH;
                hlbVar.n = ds1.o(i8, "%");
            } else {
                hlbVar.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            llbVar = this;
            llbVar.f = hlbVar;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            llbVar.i0 = tL_statsDateRangeDays.max_date * 1000;
            llbVar.j0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = llbVar.y0;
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
                jlb jlbVar = new jlb();
                jlbVar.a = postInteractionCounters2;
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersMessage) {
                    arrayList3.add(jlbVar);
                    str3 = str4;
                    llbVar.w0.put(jlbVar.b(), i9);
                    i9++;
                } else {
                    str3 = str4;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(jlbVar.b()));
                    llbVar.A0.add(jlbVar);
                    llbVar.x0.put(jlbVar.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str4 = str3;
            }
            str = str4;
            cn.g3(new gkb(llbVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((jlb) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                et7 messagesStorage = llbVar.getMessagesStorage();
                long j = -llbVar.b;
                int i14 = llbVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new qr7(messagesStorage, qdc.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, j, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            final Object[] objArr = 0 == true ? 1 : 0;
            cn.g3(new Runnable(llbVar) { // from class: hkb
                public final /* synthetic */ llb b;

                {
                    this.b = llbVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr;
                    ykb[] ykbVarArr2 = ykbVarArr;
                    llb llbVar2 = this.b;
                    llbVar2.getClass();
                    switch (b2) {
                        case 0:
                            llbVar2.r = ykbVarArr2[0];
                            llbVar2.h = ykbVarArr2[1];
                            llbVar2.e = ykbVarArr2[2];
                            llbVar2.n = ykbVarArr2[3];
                            llbVar2.d = ykbVarArr2[4];
                            llbVar2.s = ykbVarArr2[5];
                            llbVar2.w = ykbVarArr2[6];
                            llbVar2.x = ykbVarArr2[7];
                            llbVar2.y = ykbVarArr2[8];
                            llbVar2.H = ykbVarArr2[9];
                            llbVar2.I = ykbVarArr2[10];
                            llbVar2.J = ykbVarArr2[11];
                            llbVar2.o0(ykbVarArr2);
                            break;
                        default:
                            llbVar2.d = ykbVarArr2[0];
                            llbVar2.L = ykbVarArr2[1];
                            llbVar2.M = ykbVarArr2[2];
                            llbVar2.N = ykbVarArr2[3];
                            llbVar2.O = ykbVarArr2[4];
                            llbVar2.P = ykbVarArr2[5];
                            llbVar2.e = ykbVarArr2[6];
                            llbVar2.Q = ykbVarArr2[7];
                            llbVar2.o0(ykbVarArr2);
                            break;
                    }
                }
            });
        } else {
            llbVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            ykb n0 = n0(tL_megagroupStats.growth_graph, xo6.M0(2131749014, "GrowthChartTitle"), r10, r10);
            ykb n02 = n0(tL_megagroupStats.members_graph, xo6.M0(2131749066, "GroupMembersChartTitle"), r10, r10);
            ykb n03 = n0(tL_megagroupStats.new_members_by_source_graph, xo6.M0(2131747902, "NewMembersBySourceChartTitle"), 2, r10);
            ykb n04 = n0(tL_megagroupStats.languages_graph, xo6.M0(2131748254, "MembersLanguageChartTitle"), 4, true);
            ykb n05 = n0(tL_megagroupStats.messages_graph, xo6.M0(2131748093, "MessagesChartTitle"), 2, r10);
            ykb n06 = n0(tL_megagroupStats.actions_graph, xo6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            ykb n07 = n0(tL_megagroupStats.top_hours_graph, xo6.M0(2131743478, str), r10, r10);
            ykb n08 = n0(tL_megagroupStats.weekdays_graph, xo6.M0(2131743479, "TopDaysOfWeekChartTitle"), 4, r10);
            final ykb[] ykbVarArr2 = new ykb[8];
            ykbVarArr2[r10] = n0;
            ykbVarArr2[1] = n02;
            ykbVarArr2[2] = n03;
            ykbVarArr2[3] = n04;
            ykbVarArr2[4] = n05;
            ykbVarArr2[5] = n06;
            ykbVarArr2[6] = n07;
            ykbVarArr2[7] = n08;
            ykb ykbVar2 = ykbVarArr2[6];
            if (ykbVar2 != null) {
                ykbVar2.n = true;
            }
            ykb ykbVar3 = ykbVarArr2[7];
            if (ykbVar3 != null) {
                ykbVar3.o = true;
            }
            ilb ilbVar = new ilb();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev4 = tL_megagroupStats.members;
            double d7 = tL_statsAbsValueAndPrev4.current;
            double d8 = tL_statsAbsValueAndPrev4.previous;
            int i15 = (int) (d7 - d8);
            float abs4 = d8 == 0.0d ? 0.0f : Math.abs((i15 / ((float) d8)) * 100.0f);
            ilbVar.a = xo6.M0(2131748253, "MembersOverviewTitle");
            ilbVar.b = cn.p0((int) tL_megagroupStats.members.current, 0);
            if (i15 == 0 || abs4 == 0.0f) {
                ilbVar.c = "";
            } else {
                int i16 = (int) abs4;
                if (abs4 == i16) {
                    Locale locale5 = Locale.ENGLISH;
                    ilbVar.c = ((i15 > 0 ? str2 : "") + cn.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    ilbVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i15 > 0 ? str2 : "") + cn.p0(i15, 0), Float.valueOf(abs4), "%");
                }
            }
            ilbVar.d = i15 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev5 = tL_megagroupStats.viewers;
            double d9 = tL_statsAbsValueAndPrev5.current;
            double d10 = tL_statsAbsValueAndPrev5.previous;
            int i17 = (int) (d9 - d10);
            float abs5 = d10 == 0.0d ? 0.0f : Math.abs((i17 / ((float) d10)) * 100.0f);
            ilbVar.i = xo6.M0(2131742975, "ViewingMembers");
            ilbVar.j = cn.p0((int) tL_megagroupStats.viewers.current, 0);
            if (i17 == 0 || abs5 == 0.0f) {
                ilbVar.k = "";
            } else {
                Locale locale6 = Locale.ENGLISH;
                ilbVar.k = (i17 > 0 ? str2 : "") + cn.p0(i17, 0);
            }
            ilbVar.l = i17 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev6 = tL_megagroupStats.posters;
            double d11 = tL_statsAbsValueAndPrev6.current;
            double d12 = tL_statsAbsValueAndPrev6.previous;
            int i18 = (int) (d11 - d12);
            float abs6 = d12 == 0.0d ? 0.0f : Math.abs((i18 / ((float) d12)) * 100.0f);
            ilbVar.m = xo6.M0(2131746630, "PostingMembers");
            ilbVar.n = cn.p0((int) tL_megagroupStats.posters.current, 0);
            if (i18 == 0 || abs6 == 0.0f) {
                ilbVar.o = "";
            } else {
                Locale locale7 = Locale.ENGLISH;
                ilbVar.o = (i18 > 0 ? str2 : "") + cn.p0(i18, 0);
            }
            ilbVar.p = i18 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev7 = tL_megagroupStats.messages;
            double d13 = tL_statsAbsValueAndPrev7.current;
            double d14 = tL_statsAbsValueAndPrev7.previous;
            int i19 = (int) (d13 - d14);
            float abs7 = d14 == 0.0d ? 0.0f : Math.abs((i19 / ((float) d14)) * 100.0f);
            ilbVar.e = xo6.M0(2131748084, "MessagesOverview");
            ilbVar.f = cn.p0((int) tL_megagroupStats.messages.current, 0);
            if (i19 == 0 || abs7 == 0.0f) {
                ilbVar.g = "";
            } else {
                Locale locale8 = Locale.ENGLISH;
                ilbVar.g = (i19 > 0 ? str2 : "") + cn.p0(i19, 0);
            }
            ilbVar.h = i19 >= 0;
            llbVar.K = ilbVar;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            llbVar.i0 = tL_statsDateRangeDays2.max_date * 1000;
            llbVar.j0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = llbVar.R;
                    arrayList2 = llbVar.S;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    flb flbVar = new flb();
                    flbVar.a = flb.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(xo6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(xo6.a0("CharactersPerMessage", null, 2131752178, xo6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
                    }
                    flbVar.b = sb.toString();
                    int i22 = i;
                    if (arrayList2.size() < i22) {
                        arrayList2.add(flbVar);
                    }
                    arrayList.add(flbVar);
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
                    flb flbVar2 = new flb();
                    flbVar2.a = flb.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(xo6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(xo6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(xo6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    flbVar2.b = sb2.toString();
                    llbVar.U.add(flbVar2);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    flb flbVar3 = new flb();
                    flbVar3.a = flb.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        flbVar3.b = xo6.G(i26, "Invitations", new Object[0]);
                    } else {
                        flbVar3.b = "";
                    }
                    llbVar.T.add(flbVar3);
                }
            }
            final byte b2 = 1;
            cn.g3(new Runnable(llbVar) { // from class: hkb
                public final /* synthetic */ llb b;

                {
                    this.b = llbVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    ykb[] ykbVarArr22 = ykbVarArr2;
                    llb llbVar2 = this.b;
                    llbVar2.getClass();
                    switch (b22) {
                        case 0:
                            llbVar2.r = ykbVarArr22[0];
                            llbVar2.h = ykbVarArr22[1];
                            llbVar2.e = ykbVarArr22[2];
                            llbVar2.n = ykbVarArr22[3];
                            llbVar2.d = ykbVarArr22[4];
                            llbVar2.s = ykbVarArr22[5];
                            llbVar2.w = ykbVarArr22[6];
                            llbVar2.x = ykbVarArr22[7];
                            llbVar2.y = ykbVarArr22[8];
                            llbVar2.H = ykbVarArr22[9];
                            llbVar2.I = ykbVarArr22[10];
                            llbVar2.J = ykbVarArr22[11];
                            llbVar2.o0(ykbVarArr22);
                            break;
                        default:
                            llbVar2.d = ykbVarArr22[0];
                            llbVar2.L = ykbVarArr22[1];
                            llbVar2.M = ykbVarArr22[2];
                            llbVar2.N = ykbVarArr22[3];
                            llbVar2.O = ykbVarArr22[4];
                            llbVar2.P = ykbVarArr22[5];
                            llbVar2.e = ykbVarArr22[6];
                            llbVar2.Q = ykbVarArr22[7];
                            llbVar2.o0(ykbVarArr22);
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
            if (((jlb) arrayList.get(i2)).b == null) {
                tLMethod_channels_getMessages.id.add(pq7.k1(((jlb) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tLMethod_channels_getMessages.channel = pq7.v1(this.currentAccount).i1(this.b);
        this.D0 = true;
        getConnectionsManager().sendRequest(tLMethod_channels_getMessages, new fkb(this, (byte) 0));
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
            tLMethod_stats_getMegagroupStats.channel = pq7.v1(this.currentAccount).i1(j);
            tLMethod_stats_getBroadcastStats = tLMethod_stats_getMegagroupStats;
        } else {
            TLMethod_stats_getBroadcastStats tLMethod_stats_getBroadcastStats2 = new TLMethod_stats_getBroadcastStats();
            tLMethod_stats_getBroadcastStats2.channel = pq7.v1(this.currentAccount).i1(j);
            tLMethod_stats_getBroadcastStats = tLMethod_stats_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_stats_getBroadcastStats, new fkb(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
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
            jlb jlbVar = (jlb) obj;
            fi7 f = this.G0.f(jlbVar.b());
            if (f != null) {
                jlbVar.b = f;
                arrayList.add(jlbVar);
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
        if (view instanceof xkb) {
            return;
        }
        if (!(view instanceof qva) || this.W.h1()) {
            if (view instanceof wn1) {
                ((wn1) view).a();
                return;
            }
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof sr2) {
            sr2 sr2Var = (sr2) background;
            if ((sr2Var.a instanceof ColorDrawable) && sr2Var.b != null) {
                int v0 = l8c.v0(null, l8c.V6, false);
                if (this.K0 == null || this.L0 != v0) {
                    this.L0 = v0;
                    this.K0 = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                ((ColorDrawable) sr2Var.a).setColor(l8c.v0(null, l8c.U6, false));
                sr2Var.b.setColorFilter(this.K0);
                view.invalidate();
                return;
            }
        }
        sr2 sr2Var2 = new sr2(new ColorDrawable(l8c.v0(null, l8c.U6, false)), l8c.Y0(org.telegram.messenger.a.b, R.drawable.greydivider, l8c.V6), 0, 0);
        sr2Var2.x = true;
        view.setBackground(sr2Var2);
    }

    public final void x0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            ob5[] ob5VarArr = this.u0;
            if (i2 >= ob5VarArr.length) {
                return;
            }
            ob5VarArr[i2].f(i2 == i, z);
            i2++;
        }
    }

    public final void y0(boolean z, float f) {
        for (int i = 0; i < this.u0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            ob5 ob5Var = this.u0[i];
            ob5Var.N = max;
            ob5Var.M = z;
            ob5Var.invalidate();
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
