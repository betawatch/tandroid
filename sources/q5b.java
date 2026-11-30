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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q5b extends e implements hq7 {
    public boolean A0;
    public boolean B0;
    public d5b C0;
    public s9b D0;
    public c5b E;
    public int E0;
    public c5b F;
    public final mqa F0;
    public c5b G;
    public nca G0;
    public m5b H;
    public PorterDuffColorFilter H0;
    public c5b I;
    public int I0;
    public c5b J;
    public c5b K;
    public c5b L;
    public c5b M;
    public c5b N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public m82 S;
    public q4b T;
    public e76 U;
    public final iq V;
    public s59 W;
    public v4b X;
    public r4b Y;
    public p5b Z;
    public TLRPC.ChatFull a;
    public of0 a0;
    public final long b;
    public LinearLayout b0;
    public boolean c;
    public final boolean c0;
    public c5b d;
    public final boolean d0;
    public c5b e;
    public final boolean e0;
    public l5b f;
    public long f0;
    public long g0;
    public c5b h;
    public final id[] h0;
    public o4b i0;
    public vg1 j0;
    public kj1 k0;
    public View l0;
    public FrameLayout m0;
    public c5b n;
    public fm0 n0;
    public final boolean o0;
    public ql6 p0;
    public FrameLayout q0;
    public c5b r;
    public m15[] r0;
    public c5b s;
    public int s0;
    public final SparseIntArray t0;
    public final SparseIntArray u0;
    public final ArrayList v0;
    public c5b w;
    public final ArrayList w0;
    public c5b x;
    public final ArrayList x0;
    public c5b y;
    public final ArrayList y0;
    public final ArrayList z0;

    public q5b(Bundle bundle) {
        super(bundle);
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.V = new iq(50);
        this.h0 = new id[1];
        this.s0 = -1;
        this.t0 = new SparseIntArray();
        this.u0 = new SparseIntArray();
        this.v0 = new ArrayList();
        this.w0 = new ArrayList();
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.B0 = true;
        this.F0 = new mqa((Object) this, (byte) 2);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.c0 = bundle.getBoolean("is_megagroup", false);
        this.d0 = bundle.getBoolean("start_from_boosts", false);
        this.e0 = bundle.getBoolean("start_from_monetization", false);
        this.o0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().N0(j);
    }

    public static e d0(TLRPC.Chat chat, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        bundle.putBoolean("is_megagroup", chat.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        TLRPC.ChatFull N0 = ef7.s1(wec.t0).N0(chat.id);
        return (N0 == null || !(N0.can_view_stats || N0.can_view_stars_revenue)) ? new lo0(-chat.id) : new q5b(bundle);
    }

    public static qk1 e0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new qk1(jSONObject);
        }
        if (i == 1) {
            return new fq3(jSONObject);
        }
        if (i == 2) {
            yta ytaVar = new yta(jSONObject);
            int length = ((pk1) ytaVar.d.get(0)).a.length;
            int size = ytaVar.d.size();
            ytaVar.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = ytaVar.l;
                if (i2 >= length) {
                    ytaVar.m = new ao4(jArr);
                    return ytaVar;
                }
                jArr[i2] = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    long[] jArr2 = ytaVar.l;
                    jArr2[i2] = jArr2[i2] + ((pk1) ytaVar.d.get(i3)).a[i2];
                }
                i2++;
            }
        } else {
            if (i != 4) {
                return null;
            }
            cua cuaVar = new cua(jSONObject);
            if (z) {
                long[] jArr3 = new long[cuaVar.d.size()];
                int[] iArr = new int[cuaVar.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < cuaVar.d.size(); i4++) {
                    int length2 = cuaVar.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((pk1) cuaVar.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < cuaVar.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > cuaVar.a.length / 2.0f) {
                        arrayList.add((pk1) cuaVar.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    cuaVar.d.remove((pk1) obj);
                }
            }
            int length3 = ((pk1) cuaVar.d.get(0)).a.length;
            int size3 = cuaVar.d.size();
            cuaVar.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = cuaVar.l;
                if (i8 >= length3) {
                    new ao4(jArr4);
                    return cuaVar;
                }
                jArr4[i8] = 0;
                for (int i9 = 0; i9 < size3; i9++) {
                    long[] jArr5 = cuaVar.l;
                    jArr5[i8] = jArr5[i8] + ((pk1) cuaVar.d.get(i9)).a[i8];
                }
                i8++;
            }
        }
    }

    public static c5b f0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        c5b c5bVar = new c5b(str, i);
        c5bVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                qk1 e0 = e0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                c5bVar.d = e0;
                if (e0 != null) {
                    e0.h = statsGraph.rate;
                }
                c5bVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (e0 == null || (jArr2 = e0.a) == null || jArr2.length < 2) {
                    c5bVar.l = true;
                }
                if (i == 4 && e0 != null && (jArr = e0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    c5bVar.e = new cua(e0, j);
                    c5bVar.c = j;
                    return c5bVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            c5bVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return c5bVar;
    }

    public static void m0(c5b c5bVar, ArrayList arrayList, wsb wsbVar) {
        qk1 qk1Var;
        if (c5bVar == null || (qk1Var = c5bVar.d) == null) {
            return;
        }
        ArrayList arrayList2 = qk1Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            pk1 pk1Var = (pk1) obj;
            int i2 = pk1Var.g;
            if (i2 >= 0) {
                if (!xrb.d1(i2)) {
                    xrb.y1(pk1Var.g, xrb.I == xrb.J ? pk1Var.i : pk1Var.h, false);
                    xrb.hm[pk1Var.g] = pk1Var.h;
                }
                arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wsbVar, pk1Var.g));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.p7));
        hashSet.add(Integer.valueOf(xrb.v6));
        hashSet.add(Integer.valueOf(xrb.u6));
        hashSet.add(Integer.valueOf(xrb.m6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.ik));
        hashSet.add(Integer.valueOf(xrb.x6));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.h5));
        hashSet.add(Integer.valueOf(xrb.Uj));
        hashSet.add(Integer.valueOf(xrb.Tj));
        hashSet.add(Integer.valueOf(xrb.Sj));
        hashSet.add(Integer.valueOf(xrb.Rj));
        hashSet.add(Integer.valueOf(xrb.Qj));
        hashSet.add(Integer.valueOf(xrb.Pj));
        hashSet.add(Integer.valueOf(xrb.j5));
        hashSet.add(Integer.valueOf(xrb.A6));
    }

    public final void b0() {
        p5b p5bVar = this.Z;
        if (p5bVar != null) {
            p5bVar.b = true;
        }
        int childCount = this.T.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.T.getChildAt(i);
            if (childAt instanceof b5b) {
                ((b5b) childAt).b.u0.d(false, true);
            }
        }
    }

    public final void c0() {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.l0 != null) {
            int M = hl.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.l0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.l0.setLayoutParams(layoutParams);
            }
            s0();
        }
        int M2 = this.c ? hl.M(72.0f) : 0;
        hl.w3(this.S.e, 0, ((a.getCurrentActionBarHeight() - hl.M(42.0f)) / 2) + this.mSystemInsets.b, hl.M(6.0f), 0);
        this.q0.setPadding(0, 0, 0, this.mSystemInsets.d);
        q4b q4bVar = this.T;
        if (q4bVar != null) {
            os5 os5Var = this.mSystemInsets;
            eg0.g(q4bVar, os5Var.b, os5Var.d, currentActionBarHeight, M2);
        }
        vg1 vg1Var = this.j0;
        if (vg1Var != null) {
            ra9 ra9Var = vg1Var.G;
            os5 os5Var2 = this.mSystemInsets;
            eg0.g(ra9Var, os5Var2.b, os5Var2.d, currentActionBarHeight, M2);
        }
        kj1 kj1Var = this.k0;
        if (kj1Var != null) {
            os5 os5Var3 = this.mSystemInsets;
            int i = os5Var3.b;
            int i2 = os5Var3.d;
            kj1Var.U0 = i;
            kj1Var.V0 = i2;
            kj1Var.W0 = M2;
            int y = b00.y(48.0f, i, -hl.M(8.0f));
            int y2 = b00.y(48.0f, i2, -hl.M(8.0f));
            odc odcVar = kj1Var.X0;
            hl.w3(odcVar, 0, y, 0, y2);
            odcVar.setPadding(odcVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i) - y, odcVar.getPaddingRight(), (i2 + M2) - y2);
            kj1Var.A(-y, -y2);
            kj1Var.C();
            kj1Var.requestLayout();
            kj1Var.invalidate();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        q5b q5bVar = this;
        byte b = 1;
        q5bVar.setHasOwnBackground(true);
        q5bVar.a0 = new of0((trb) null);
        ef7 s1 = ef7.s1(q5bVar.currentAccount);
        long j = q5bVar.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = ef7.s1(q5bVar.currentAccount).N0(j);
        boolean z = N0 != null && N0.can_view_stats;
        boolean R = gd2.R(M0);
        boolean z2 = N0 != null && (N0.can_view_revenue || N0.can_view_stars_revenue);
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(m15.c(context, q5bVar.resourceProvider, l15.K, 2131744541));
        }
        arrayList.add(m15.c(context, q5bVar.resourceProvider, l15.Q, 2131753148));
        if (z2) {
            arrayList.add(m15.c(context, q5bVar.resourceProvider, l15.R, 2131748153));
        }
        q5bVar.r0 = (m15[]) arrayList.toArray(new m15[0]);
        ql6 ql6Var = new ql6(context, q5bVar.resourceProvider);
        q5bVar.p0 = ql6Var;
        ql6Var.setPadding(hl.M(12.0f), hl.M(12.0f), hl.M(12.0f), hl.M(12.0f));
        q5bVar.p0.setMaxWidth(hl.M(344.0f));
        q5bVar.p0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        q5bVar.q0 = frameLayout2;
        frameLayout2.setOnClickListener(new x00(b));
        q5bVar.q0.addView(q5bVar.p0, rwe.e(-1, 72, 81));
        q5bVar.q0.setClipToPadding(false);
        int i2 = 0;
        while (true) {
            m15[] m15VarArr = q5bVar.r0;
            if (i2 >= m15VarArr.length) {
                break;
            }
            m15 m15Var = m15VarArr[i2];
            m15Var.setOnClickListener(new w0(q5bVar, i2, (byte) 26));
            q5bVar.p0.addView(q5bVar.r0[i2]);
            q5bVar.p0.j(m15Var, true, false);
            i2++;
        }
        q5bVar.i0 = new o4b(q5bVar, q5bVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            vg1 vg1Var = new vg1(q5bVar, -j, q5bVar.getResourceProvider());
            q5bVar.j0 = vg1Var;
            vg1Var.G.setCaptureSectionsDecoratorAllowed(true);
            q5bVar.glassEngine.b(q5bVar.j0.G);
        }
        if (z2) {
            frameLayout = frameLayout3;
            i = -1;
            kj1 kj1Var = new kj1(q5bVar.getParentActivity(), q5bVar, q5bVar.currentAccount, -j, q5bVar.getResourceProvider(), q5bVar.glassEngine, gd2.V(M0) && N0.can_view_revenue, N0.can_view_stars_revenue);
            q5bVar = q5bVar;
            q5bVar.k0 = kj1Var;
            kj1Var.X0.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z3 = z;
        FrameLayout frameLayout4 = frameLayout;
        q5bVar.i0.setAdapter(new p4b(q5bVar, z3, R, z2, frameLayout4));
        boolean z4 = q5bVar.o0;
        boolean z5 = R && !z4;
        q5bVar.c = z5;
        if (z5) {
            if (q5bVar.d0) {
                q5bVar.i0.setPosition(z3 ? 1 : 0);
            } else if (q5bVar.e0) {
                q5bVar.i0.setPosition(((z4 || !R) ? 0 : 1) + (z3 ? 1 : 0));
            }
        }
        q5bVar.o0(q5bVar.i0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(q5bVar.getParentActivity());
        frameLayout5.addView(q5bVar.i0, rwe.g());
        View view = new View(context);
        q5bVar.l0 = view;
        frameLayout5.addView(view, rwe.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        q5bVar.m0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(q5bVar.m0, rwe.g());
        frameLayout5.addView(q5bVar.simpleActionBar);
        if (q5bVar.c) {
            q5bVar.setBulletinDelegate(new oy((byte) 12));
            q5bVar.q0.setBackground(q5bVar.getBaseSimpleGlass().b(q5bVar.q0));
            frameLayout5.addView(q5bVar.q0, rwe.e(i, -2, 80));
        }
        q5bVar.fragmentView = frameLayout5;
        q4b q4bVar = new q4b(q5bVar, context);
        q5bVar.T = q4bVar;
        q4bVar.setCaptureSectionsDecoratorAllowed(true);
        q5bVar.T.setSections(true);
        q5bVar.T.setClipToPadding(false);
        q5bVar.glassEngine.b(q5bVar.T);
        q5bVar.T.u1();
        LinearLayout linearLayout = new LinearLayout(context);
        q5bVar.b0 = linearLayout;
        linearLayout.setOrientation(1);
        s59 s59Var = new s59(context);
        q5bVar.W = s59Var;
        s59Var.setAutoRepeat(true);
        q5bVar.W.f(R.raw.statistic_preload, lq7.E1, lq7.E1, null);
        q5bVar.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        int i3 = xrb.Fj;
        vsb.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        textView.setText(xd6.M0(2131748523, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i4 = xrb.Gj;
        vsb.X(textView2, i4, null);
        textView2.setTag(Integer.valueOf(i4));
        textView2.setText(xd6.M0(2131748522, null));
        textView2.setGravity(1);
        q5bVar.b0.addView(q5bVar.W, rwe.t(lq7.E1, lq7.E1, 1, 0, 0, 0, 20));
        q5bVar.b0.addView(textView, rwe.t(-2, -2, 1, 0, 0, 0, 10));
        q5bVar.b0.addView(textView2, rwe.r(-2, -2, 1));
        frameLayout4.addView(q5bVar.b0, rwe.d(lq7.O3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        v4b v4bVar = q5bVar.X;
        if (v4bVar == null) {
            v4bVar = new v4b(q5bVar);
            q5bVar.X = v4bVar;
        }
        q5bVar.T.setAdapter(v4bVar);
        e76 e76Var = new e76();
        q5bVar.U = e76Var;
        q5bVar.T.setLayoutManager(e76Var);
        q5bVar.Y = new r4b();
        q5bVar.T.setItemAnimator(null);
        q5bVar.T.j(new jc8(q5bVar, (byte) 29));
        q5bVar.T.setOnItemClickListener(new h79(q5bVar, (byte) 15));
        q5bVar.T.setOnItemLongClickListener(new n4b(q5bVar));
        frameLayout4.addView(q5bVar.T);
        q5bVar.S = new m82(context, null, false, null);
        TLRPC.Chat M02 = q5bVar.getMessagesController().M0(Long.valueOf(j));
        q5bVar.S.setChatAvatar(M02);
        q5bVar.simpleActionBar.setBackButtonDrawable(new gd0(false));
        q5bVar.simpleActionBar.setTitle(M02 == null ? "" : M02.title);
        byte b2 = 17;
        q5bVar.simpleActionBar.setActionBarMenuOnItemClick(new fr8(q5bVar, b2));
        q5bVar.S.i(xrb.w0(null, i3, false), xrb.w0(null, i4, false));
        boolean z6 = q5bVar.B0;
        mqa mqaVar = q5bVar.F0;
        if (z6) {
            q5bVar.b0.setAlpha(0.0f);
            hl.e3(mqaVar, 500L);
            q5bVar.b0.setVisibility(0);
            q5bVar.T.setVisibility(8);
        } else {
            hl.r(mqaVar);
            q5bVar.b0.setVisibility(8);
            q5bVar.T.setVisibility(0);
        }
        jl0 c = q5bVar.getBaseSimpleGlass().c.c(q5bVar.p0, cyd.g(q5bVar.resourceProvider), false);
        tn8.r(c, hl.M(28.0f), 7.666f);
        q5bVar.p0.setBackground(c);
        q5bVar.glassEngine.c(q5bVar.i0);
        eg0 baseSimpleGlass = q5bVar.getBaseSimpleGlass();
        o4b o4bVar = q5bVar.i0;
        cpa cpaVar = q5bVar.simpleActionBar;
        trb trbVar = q5bVar.resourceProvider;
        baseSimpleGlass.m = frameLayout5;
        baseSimpleGlass.n = o4bVar;
        baseSimpleGlass.a.c(o4bVar);
        baseSimpleGlass.j(frameLayout5, cpaVar, trbVar);
        q5bVar.n0 = new fm0(0, new n4b(q5bVar), v43.h, 380L, false);
        kj1 kj1Var2 = q5bVar.k0;
        if (kj1Var2 != null) {
            eg0 baseSimpleGlass2 = q5bVar.getBaseSimpleGlass();
            View view2 = kj1Var2.a1.d;
            jl0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(cyd.l(kj1Var2.n0));
            c2.r(hl.M(9.66f));
            c2.s(hl.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = q5bVar.k0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            hl.C2(transactionTabs);
            q5bVar.m0.addView(transactionTabs, layoutParams);
            q5bVar.k0.setTabsPinnedChangedListener(new lqa(q5bVar, b2));
            q5bVar.n0.a(q5bVar.k0.f0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new gs1(q5bVar, (byte) 6));
        q5bVar.getBaseSimpleGlass().o = new wh3(q5bVar, frameLayout5, new kd(frameLayout5, (byte) 2), b);
        q5bVar.getBaseSimpleGlass().n = null;
        q5bVar.simpleActionBar.setBackground(null);
        q5bVar.l0.setBackground(q5bVar.getBaseSimpleGlass().a(q5bVar.l0));
        hl.C2(q5bVar.S.e);
        frameLayout5.addView(q5bVar.S.e, rwe.e(42, 42, 53));
        q5bVar.c0();
        q5bVar.fragmentView.setBackgroundColor(q5bVar.getThemedColor(xrb.a7));
        q5bVar.C0 = new d5b(q5bVar.X, q5bVar.U);
        return q5bVar.fragmentView;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        int i3 = 0;
        if (i == lq7.A5) {
            if (((s9b) objArr[0]) == this.D0) {
                l0();
                q0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                    return;
                }
                return;
            }
            return;
        }
        if (i == lq7.W2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                e eVar = fragmentStack.size() >= 2 ? (e) dp1.m(2, fragmentStack) : null;
                if (eVar instanceof n92) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                e eVar2 = fragmentStack2.size() >= 2 ? (e) dp1.m(2, fragmentStack2) : null;
                if (!booleanValue) {
                    finishFragment();
                    if (eVar2 instanceof ProfileActivity) {
                        ym0.f(eVar2, chat, false);
                        return;
                    }
                    return;
                }
                e eVar3 = fragmentStack2.size() >= 3 ? (e) dp1.m(3, fragmentStack2) : null;
                if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                }
                finishFragment();
                if (eVar3 instanceof cv1) {
                    ym0.f(eVar3, chat, true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != lq7.C) {
            if (i == lq7.T) {
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
                if (chatFull.id == this.b && this.a == null) {
                    this.a = chatFull;
                    k0();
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
                a77 a77Var = (a77) arrayList2.get(i4);
                int i5 = this.t0.get(a77Var.e1(), -1);
                if (i5 >= 0 && ((n5b) arrayList.get(i5)).b() == a77Var.e1()) {
                    if (a77Var.Z) {
                        arrayList3.add((n5b) arrayList.get(i5));
                    } else {
                        ((n5b) arrayList.get(i5)).b = a77Var;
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
                n5b n5bVar = (n5b) arrayList.get(i3);
                if (n5bVar.b == null) {
                    this.s0 = n5bVar.b();
                    break;
                } else {
                    arrayList4.add(n5bVar);
                    i3++;
                }
            }
            if (arrayList4.size() < 20) {
                j0();
            }
            q0();
            if (this.X != null) {
                this.T.setItemAnimator(null);
                this.C0.e();
            }
        }
    }

    public final void g0(c5b[] c5bVarArr) {
        v4b v4bVar = this.X;
        if (v4bVar != null) {
            v4bVar.E();
            this.T.setItemAnimator(null);
            this.X.f();
        }
        this.B0 = false;
        LinearLayout linearLayout = this.b0;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        hl.r(this.F0);
        this.b0.animate().alpha(0.0f).setDuration(230L).setListener(new gs9((Object) this, (byte) 20));
        this.T.setVisibility(0);
        this.T.setAlpha(0.0f);
        this.T.animate().alpha(1.0f).setDuration(230L).start();
        for (c5b c5bVar : c5bVarArr) {
            if (c5bVar != null && c5bVar.d == null && c5bVar.f != null) {
                c5bVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new xo1(this, c5bVar, (byte) 1));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        t00 t00Var = new t00(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new xsb(this.T, 0, new Class[]{sk1.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.j5));
        if (this.c0) {
            while (i < 6) {
                m0(i == 0 ? this.d : i == 1 ? this.I : i == 2 ? this.J : i == 3 ? this.K : i == 4 ? this.L : this.M, arrayList, t00Var);
                i++;
            }
        } else {
            while (i < 12) {
                m0(i == 0 ? this.d : i == 1 ? this.h : i == 2 ? this.n : i == 3 ? this.r : i == 4 ? this.s : i == 5 ? this.w : i == 6 ? this.y : i == 7 ? this.e : i == 8 ? this.x : i == 9 ? this.E : i == 10 ? this.F : this.G, arrayList, t00Var);
                i++;
            }
        }
        return arrayList;
    }

    public final void h0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        byte b = 1;
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new a77(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().k1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        hl.d3(new k4b(this, arrayList, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v94 */
    public final void i0(TLObject tLObject) {
        final q5b q5bVar;
        ?? r10;
        String str;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str3;
        int i = 10;
        if (tLObject instanceof TL_stats.TL_broadcastStats) {
            TL_stats.TL_broadcastStats tL_broadcastStats = (TL_stats.TL_broadcastStats) tLObject;
            final c5b[] c5bVarArr = {f0(tL_broadcastStats.iv_interactions_graph, xd6.M0(2131749019, "IVInteractionsChartTitle"), 1, false), f0(tL_broadcastStats.followers_graph, xd6.M0(2131750562, "FollowersChartTitle"), 0, false), f0(tL_broadcastStats.top_hours_graph, xd6.M0(2131743679, "TopHoursChartTitle"), 0, false), f0(tL_broadcastStats.interactions_graph, xd6.M0(2131743174, "ViewsAndSharesChartTitle"), 1, false), f0(tL_broadcastStats.growth_graph, xd6.M0(2131749121, "GrowthChartTitle"), 0, false), f0(tL_broadcastStats.views_by_source_graph, xd6.M0(2131743173, "ViewsBySourceChartTitle"), 2, false), f0(tL_broadcastStats.new_followers_by_source_graph, xd6.M0(2131748020, "NewFollowersBySourceChartTitle"), 2, false), f0(tL_broadcastStats.languages_graph, xd6.M0(2131748787, "LanguagesChartTitle"), 4, true), f0(tL_broadcastStats.mute_graph, xd6.M0(2131747639, "NotificationsChartTitle"), 0, false), f0(tL_broadcastStats.reactions_by_emotion_graph, xd6.M0(2131746104, "ReactionsByEmotionChartTitle"), 2, false), f0(tL_broadcastStats.story_interactions_graph, xd6.M0(2131744305, "StoryInteractionsChartTitle"), 1, false), f0(tL_broadcastStats.story_reactions_by_emotion_graph, xd6.M0(2131744150, "StoryReactionsByEmotionChartTitle"), 2, false)};
            c5b c5bVar = c5bVarArr[2];
            if (c5bVar != null) {
                c5bVar.n = true;
            }
            l5b l5bVar = new l5b();
            a3d a = l5b.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            l5bVar.o = xd6.M0(2131746097, "ReactionsPerPost");
            l5bVar.p = (String) a.b;
            l5bVar.q = (String) a.c;
            l5bVar.r = ((Boolean) a.d).booleanValue();
            l5bVar.s = ((Boolean) a.e).booleanValue();
            a3d a2 = l5b.a(tL_broadcastStats.reactions_per_story);
            l5bVar.t = xd6.M0(2131746096, "ReactionsPerStory");
            l5bVar.u = (String) a2.b;
            l5bVar.v = (String) a2.c;
            l5bVar.w = ((Boolean) a2.d).booleanValue();
            l5bVar.x = ((Boolean) a2.e).booleanValue();
            a3d a3 = l5b.a(tL_broadcastStats.views_per_story);
            l5bVar.y = xd6.M0(2131743171, "ViewsPerStory");
            l5bVar.z = (String) a3.b;
            l5bVar.A = (String) a3.c;
            l5bVar.B = ((Boolean) a3.d).booleanValue();
            l5bVar.C = ((Boolean) a3.e).booleanValue();
            a3d a4 = l5b.a(tL_broadcastStats.shares_per_story);
            l5bVar.D = xd6.M0(2131745117, "SharesPerStory");
            l5bVar.E = (String) a4.b;
            l5bVar.F = (String) a4.c;
            l5bVar.G = ((Boolean) a4.d).booleanValue();
            l5bVar.H = ((Boolean) a4.e).booleanValue();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev = tL_broadcastStats.followers;
            String str4 = "TopHoursChartTitle";
            double d = tL_statsAbsValueAndPrev.current;
            double d2 = tL_statsAbsValueAndPrev.previous;
            int i2 = (int) (d - d2);
            float abs = d2 == 0.0d ? 0.0f : Math.abs((i2 / ((float) d2)) * 100.0f);
            l5bVar.a = xd6.M0(2131750562, "FollowersChartTitle");
            l5bVar.b = hl.p0((int) tL_broadcastStats.followers.current, 0);
            if (i2 == 0 || abs == 0.0f) {
                l5bVar.c = "";
            } else {
                int i3 = (int) abs;
                if (abs == i3) {
                    Locale locale = Locale.ENGLISH;
                    l5bVar.c = ((i2 > 0 ? str2 : "") + hl.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    l5bVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i2 > 0 ? str2 : "") + hl.p0(i2, 0), Float.valueOf(abs), "%");
                }
            }
            l5bVar.d = i2 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev2 = tL_broadcastStats.shares_per_post;
            double d3 = tL_statsAbsValueAndPrev2.current;
            double d4 = tL_statsAbsValueAndPrev2.previous;
            int i4 = (int) (d3 - d4);
            float abs2 = d4 == 0.0d ? 0.0f : Math.abs((i4 / ((float) d4)) * 100.0f);
            l5bVar.i = xd6.M0(2131745118, "SharesPerPost");
            l5bVar.j = hl.p0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 == 0 || abs2 == 0.0f) {
                l5bVar.k = "";
            } else {
                int i5 = (int) abs2;
                if (abs2 == i5) {
                    Locale locale2 = Locale.ENGLISH;
                    l5bVar.k = ((i4 > 0 ? str2 : "") + hl.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    l5bVar.k = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i4 > 0 ? str2 : "") + hl.p0(i4, 0), Float.valueOf(abs2), "%");
                }
            }
            l5bVar.l = i4 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev3 = tL_broadcastStats.views_per_post;
            double d5 = tL_statsAbsValueAndPrev3.current;
            double d6 = tL_statsAbsValueAndPrev3.previous;
            int i6 = (int) (d5 - d6);
            float abs3 = d6 == 0.0d ? 0.0f : Math.abs((i6 / ((float) d6)) * 100.0f);
            l5bVar.e = xd6.M0(2131743172, "ViewsPerPost");
            l5bVar.f = hl.p0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 == 0 || abs3 == 0.0f) {
                l5bVar.g = "";
            } else {
                int i7 = (int) abs3;
                if (abs3 == i7) {
                    Locale locale3 = Locale.ENGLISH;
                    l5bVar.g = ((i6 > 0 ? str2 : "") + hl.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    l5bVar.g = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i6 > 0 ? str2 : "") + hl.p0(i6, 0), Float.valueOf(abs3), "%");
                }
            }
            l5bVar.h = i6 >= 0;
            TL_stats.TL_statsPercentValue tL_statsPercentValue = tL_broadcastStats.enabled_notifications;
            float f = (float) ((tL_statsPercentValue.part / tL_statsPercentValue.total) * 100.0d);
            l5bVar.m = xd6.M0(2131751100, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale4 = Locale.ENGLISH;
                l5bVar.n = dp1.n(i8, "%");
            } else {
                l5bVar.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            q5bVar = this;
            q5bVar.f = l5bVar;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            q5bVar.f0 = tL_statsDateRangeDays.max_date * 1000;
            q5bVar.g0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = q5bVar.v0;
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
                n5b n5bVar = new n5b();
                n5bVar.a = postInteractionCounters2;
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersMessage) {
                    arrayList3.add(n5bVar);
                    str3 = str4;
                    q5bVar.t0.put(n5bVar.b(), i9);
                    i9++;
                } else {
                    str3 = str4;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(n5bVar.b()));
                    q5bVar.x0.add(n5bVar);
                    q5bVar.u0.put(n5bVar.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str4 = str3;
            }
            str = str4;
            hl.d3(new k4b(q5bVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((n5b) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                uh7 messagesStorage = q5bVar.getMessagesStorage();
                long j = -q5bVar.b;
                int i14 = q5bVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.c(new ng7(messagesStorage, nwb.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, j, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            final Object[] objArr = 0 == true ? 1 : 0;
            hl.d3(new Runnable(q5bVar) { // from class: l4b
                public final /* synthetic */ q5b b;

                {
                    this.b = q5bVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr;
                    c5b[] c5bVarArr2 = c5bVarArr;
                    q5b q5bVar2 = this.b;
                    q5bVar2.getClass();
                    switch (b2) {
                        case 0:
                            q5bVar2.r = c5bVarArr2[0];
                            q5bVar2.h = c5bVarArr2[1];
                            q5bVar2.e = c5bVarArr2[2];
                            q5bVar2.n = c5bVarArr2[3];
                            q5bVar2.d = c5bVarArr2[4];
                            q5bVar2.s = c5bVarArr2[5];
                            q5bVar2.w = c5bVarArr2[6];
                            q5bVar2.x = c5bVarArr2[7];
                            q5bVar2.y = c5bVarArr2[8];
                            q5bVar2.E = c5bVarArr2[9];
                            q5bVar2.F = c5bVarArr2[10];
                            q5bVar2.G = c5bVarArr2[11];
                            q5bVar2.g0(c5bVarArr2);
                            break;
                        default:
                            q5bVar2.d = c5bVarArr2[0];
                            q5bVar2.I = c5bVarArr2[1];
                            q5bVar2.J = c5bVarArr2[2];
                            q5bVar2.K = c5bVarArr2[3];
                            q5bVar2.L = c5bVarArr2[4];
                            q5bVar2.M = c5bVarArr2[5];
                            q5bVar2.e = c5bVarArr2[6];
                            q5bVar2.N = c5bVarArr2[7];
                            q5bVar2.g0(c5bVarArr2);
                            break;
                    }
                }
            });
        } else {
            q5bVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            c5b f0 = f0(tL_megagroupStats.growth_graph, xd6.M0(2131749121, "GrowthChartTitle"), r10, r10);
            c5b f02 = f0(tL_megagroupStats.members_graph, xd6.M0(2131749173, "GroupMembersChartTitle"), r10, r10);
            c5b f03 = f0(tL_megagroupStats.new_members_by_source_graph, xd6.M0(2131748017, "NewMembersBySourceChartTitle"), 2, r10);
            c5b f04 = f0(tL_megagroupStats.languages_graph, xd6.M0(2131748364, "MembersLanguageChartTitle"), 4, true);
            c5b f05 = f0(tL_megagroupStats.messages_graph, xd6.M0(2131748208, "MessagesChartTitle"), 2, r10);
            c5b f06 = f0(tL_megagroupStats.actions_graph, xd6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            c5b f07 = f0(tL_megagroupStats.top_hours_graph, xd6.M0(2131743679, str), r10, r10);
            c5b f08 = f0(tL_megagroupStats.weekdays_graph, xd6.M0(2131743680, "TopDaysOfWeekChartTitle"), 4, r10);
            final c5b[] c5bVarArr2 = new c5b[8];
            c5bVarArr2[r10] = f0;
            c5bVarArr2[1] = f02;
            c5bVarArr2[2] = f03;
            c5bVarArr2[3] = f04;
            c5bVarArr2[4] = f05;
            c5bVarArr2[5] = f06;
            c5bVarArr2[6] = f07;
            c5bVarArr2[7] = f08;
            c5b c5bVar2 = c5bVarArr2[6];
            if (c5bVar2 != null) {
                c5bVar2.n = true;
            }
            c5b c5bVar3 = c5bVarArr2[7];
            if (c5bVar3 != null) {
                c5bVar3.o = true;
            }
            m5b m5bVar = new m5b();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev4 = tL_megagroupStats.members;
            double d7 = tL_statsAbsValueAndPrev4.current;
            double d8 = tL_statsAbsValueAndPrev4.previous;
            int i15 = (int) (d7 - d8);
            float abs4 = d8 == 0.0d ? 0.0f : Math.abs((i15 / ((float) d8)) * 100.0f);
            m5bVar.a = xd6.M0(2131748363, "MembersOverviewTitle");
            m5bVar.b = hl.p0((int) tL_megagroupStats.members.current, 0);
            if (i15 == 0 || abs4 == 0.0f) {
                m5bVar.c = "";
            } else {
                int i16 = (int) abs4;
                if (abs4 == i16) {
                    Locale locale5 = Locale.ENGLISH;
                    m5bVar.c = ((i15 > 0 ? str2 : "") + hl.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    m5bVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i15 > 0 ? str2 : "") + hl.p0(i15, 0), Float.valueOf(abs4), "%");
                }
            }
            m5bVar.d = i15 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev5 = tL_megagroupStats.viewers;
            double d9 = tL_statsAbsValueAndPrev5.current;
            double d10 = tL_statsAbsValueAndPrev5.previous;
            int i17 = (int) (d9 - d10);
            float abs5 = d10 == 0.0d ? 0.0f : Math.abs((i17 / ((float) d10)) * 100.0f);
            m5bVar.i = xd6.M0(2131743176, "ViewingMembers");
            m5bVar.j = hl.p0((int) tL_megagroupStats.viewers.current, 0);
            if (i17 == 0 || abs5 == 0.0f) {
                m5bVar.k = "";
            } else {
                Locale locale6 = Locale.ENGLISH;
                m5bVar.k = (i17 > 0 ? str2 : "") + hl.p0(i17, 0);
            }
            m5bVar.l = i17 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev6 = tL_megagroupStats.posters;
            double d11 = tL_statsAbsValueAndPrev6.current;
            double d12 = tL_statsAbsValueAndPrev6.previous;
            int i18 = (int) (d11 - d12);
            float abs6 = d12 == 0.0d ? 0.0f : Math.abs((i18 / ((float) d12)) * 100.0f);
            m5bVar.m = xd6.M0(2131746788, "PostingMembers");
            m5bVar.n = hl.p0((int) tL_megagroupStats.posters.current, 0);
            if (i18 == 0 || abs6 == 0.0f) {
                m5bVar.o = "";
            } else {
                Locale locale7 = Locale.ENGLISH;
                m5bVar.o = (i18 > 0 ? str2 : "") + hl.p0(i18, 0);
            }
            m5bVar.p = i18 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev7 = tL_megagroupStats.messages;
            double d13 = tL_statsAbsValueAndPrev7.current;
            double d14 = tL_statsAbsValueAndPrev7.previous;
            int i19 = (int) (d13 - d14);
            float abs7 = d14 == 0.0d ? 0.0f : Math.abs((i19 / ((float) d14)) * 100.0f);
            m5bVar.e = xd6.M0(2131748199, "MessagesOverview");
            m5bVar.f = hl.p0((int) tL_megagroupStats.messages.current, 0);
            if (i19 == 0 || abs7 == 0.0f) {
                m5bVar.g = "";
            } else {
                Locale locale8 = Locale.ENGLISH;
                m5bVar.g = (i19 > 0 ? str2 : "") + hl.p0(i19, 0);
            }
            m5bVar.h = i19 >= 0;
            q5bVar.H = m5bVar;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            q5bVar.f0 = tL_statsDateRangeDays2.max_date * 1000;
            q5bVar.g0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = q5bVar.O;
                    arrayList2 = q5bVar.P;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    j5b j5bVar = new j5b();
                    j5bVar.a = j5b.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(xd6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(xd6.a0("CharactersPerMessage", null, 2131752211, xd6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
                    }
                    j5bVar.b = sb.toString();
                    int i22 = i;
                    if (arrayList2.size() < i22) {
                        arrayList2.add(j5bVar);
                    }
                    arrayList.add(j5bVar);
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
                    j5b j5bVar2 = new j5b();
                    j5bVar2.a = j5b.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(xd6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(xd6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(xd6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    j5bVar2.b = sb2.toString();
                    q5bVar.R.add(j5bVar2);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    j5b j5bVar3 = new j5b();
                    j5bVar3.a = j5b.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        j5bVar3.b = xd6.G(i26, "Invitations", new Object[0]);
                    } else {
                        j5bVar3.b = "";
                    }
                    q5bVar.Q.add(j5bVar3);
                }
            }
            final byte b2 = 1;
            hl.d3(new Runnable(q5bVar) { // from class: l4b
                public final /* synthetic */ q5b b;

                {
                    this.b = q5bVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    c5b[] c5bVarArr22 = c5bVarArr2;
                    q5b q5bVar2 = this.b;
                    q5bVar2.getClass();
                    switch (b22) {
                        case 0:
                            q5bVar2.r = c5bVarArr22[0];
                            q5bVar2.h = c5bVarArr22[1];
                            q5bVar2.e = c5bVarArr22[2];
                            q5bVar2.n = c5bVarArr22[3];
                            q5bVar2.d = c5bVarArr22[4];
                            q5bVar2.s = c5bVarArr22[5];
                            q5bVar2.w = c5bVarArr22[6];
                            q5bVar2.x = c5bVarArr22[7];
                            q5bVar2.y = c5bVarArr22[8];
                            q5bVar2.E = c5bVarArr22[9];
                            q5bVar2.F = c5bVarArr22[10];
                            q5bVar2.G = c5bVarArr22[11];
                            q5bVar2.g0(c5bVarArr22);
                            break;
                        default:
                            q5bVar2.d = c5bVarArr22[0];
                            q5bVar2.I = c5bVarArr22[1];
                            q5bVar2.J = c5bVarArr22[2];
                            q5bVar2.K = c5bVarArr22[3];
                            q5bVar2.L = c5bVarArr22[4];
                            q5bVar2.M = c5bVarArr22[5];
                            q5bVar2.e = c5bVarArr22[6];
                            q5bVar2.N = c5bVarArr22[7];
                            q5bVar2.g0(c5bVarArr22);
                            break;
                    }
                }
            });
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return fn2.h(xrb.w0(null, xrb.d6, false)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        o4b o4bVar;
        if (motionEvent != null && this.k0 != null && (o4bVar = this.i0) != null) {
            View currentView = o4bVar.getCurrentView();
            kj1 kj1Var = this.k0;
            if (currentView == kj1Var && kj1Var.H((motionEvent.getX() - this.i0.getX()) - this.k0.getX(), (motionEvent.getY() - this.i0.getY()) - this.k0.getY())) {
                return false;
            }
        }
        o4b o4bVar2 = this.i0;
        if (o4bVar2 == null || (o4bVar2.b == 0 && o4bVar2.c == 1.0f)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void j0() {
        TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
        tL_channels_getMessages.id = new ArrayList<>();
        ArrayList arrayList = this.v0;
        int size = arrayList.size();
        byte b = 0;
        int i = 0;
        for (int i2 = this.t0.get(this.s0); i2 < size; i2++) {
            if (((n5b) arrayList.get(i2)).b == null) {
                tL_channels_getMessages.id.add(Integer.valueOf(((n5b) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tL_channels_getMessages.channel = ef7.s1(this.currentAccount).h1(this.b);
        this.A0 = true;
        getConnectionsManager().sendRequest(tL_channels_getMessages, new j4b(this, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0() {
        TL_stats.TL_getBroadcastStats tL_getBroadcastStats;
        if (this.o0) {
            return;
        }
        boolean z = this.c0;
        long j = this.b;
        if (z) {
            TL_stats.TL_getMegagroupStats tL_getMegagroupStats = new TL_stats.TL_getMegagroupStats();
            tL_getMegagroupStats.channel = ef7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getMegagroupStats;
        } else {
            TL_stats.TL_getBroadcastStats tL_getBroadcastStats2 = new TL_stats.TL_getBroadcastStats();
            tL_getBroadcastStats2.channel = ef7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getBroadcastStats, new j4b(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void l0() {
        ArrayList arrayList = this.y0;
        arrayList.clear();
        ArrayList arrayList2 = this.x0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            n5b n5bVar = (n5b) obj;
            a77 f = this.D0.f(n5bVar.b());
            if (f != null) {
                n5bVar.b = f;
                arrayList.add(n5bVar);
            }
        }
        this.u0.clear();
        arrayList2.clear();
    }

    public final void n0(View view) {
        if (view instanceof b5b) {
            return;
        }
        if (!(view instanceof kga) || this.T.f1()) {
            if (view instanceof sk1) {
                ((sk1) view).a();
                return;
            }
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof jn2) {
            jn2 jn2Var = (jn2) background;
            if ((jn2Var.a instanceof ColorDrawable) && jn2Var.b != null) {
                int w0 = xrb.w0(null, xrb.b7, false);
                if (this.H0 == null || this.I0 != w0) {
                    this.I0 = w0;
                    this.H0 = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                }
                ((ColorDrawable) jn2Var.a).setColor(xrb.w0(null, xrb.a7, false));
                jn2Var.b.setColorFilter(this.H0);
                view.invalidate();
                return;
            }
        }
        jn2 jn2Var2 = new jn2(new ColorDrawable(xrb.w0(null, xrb.a7, false)), xrb.W0(org.telegram.messenger.a.b, R.drawable.greydivider, xrb.b7), 0, 0);
        jn2Var2.x = true;
        view.setBackground(jn2Var2);
    }

    public final void o0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            m15[] m15VarArr = this.r0;
            if (i2 >= m15VarArr.length) {
                return;
            }
            m15VarArr[i2].f(i2 == i, z);
            i2++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        nca ncaVar = this.G0;
        if (ncaVar != null) {
            ncaVar.a();
            this.G0 = null;
        }
        lq7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        nca ncaVar2 = new nca(notificationCenter, this);
        ncaVar2.b(lq7.C);
        ncaVar2.b(lq7.T);
        ncaVar2.b(lq7.W2);
        ncaVar2.b(lq7.A5);
        this.G0 = ncaVar2;
        z9b O1 = getMessagesController().O1();
        long j = this.b;
        s9b z = O1.z(2, -1, -j, true);
        this.D0 = z;
        if (z != null) {
            this.E0 = z.o();
        }
        if (this.a != null) {
            k0();
        } else {
            ef7.s1(this.currentAccount).e3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        nca ncaVar = this.G0;
        if (ncaVar != null) {
            ncaVar.a();
            this.G0 = null;
        }
        id[] idVarArr = this.h0;
        id idVar = idVarArr[0];
        if (idVar != null) {
            idVar.dismiss();
            idVarArr[0] = null;
        }
        s9b s9bVar = this.D0;
        if (s9bVar != null) {
            s9bVar.z(this.E0);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            m82 m82Var = this.S;
            if (m82Var != null) {
                m82Var.i(xrb.w0(null, xrb.Fj, false), xrb.w0(null, xrb.Gj, false));
            }
            r0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void p0(boolean z, float f) {
        for (int i = 0; i < this.r0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            m15 m15Var = this.r0[i];
            m15Var.K = max;
            m15Var.J = z;
            m15Var.invalidate();
        }
        this.p0.invalidate();
    }

    public final void q0() {
        ArrayList arrayList = this.z0;
        arrayList.clear();
        arrayList.addAll(this.w0);
        arrayList.addAll(this.y0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$-CC.comparingLong(new fh((byte) 4))));
    }

    public final void r0() {
        q4b q4bVar;
        q4b q4bVar2;
        q4b q4bVar3;
        q4b q4bVar4;
        q4b q4bVar5 = this.T;
        if (q4bVar5 != null) {
            int childCount = q4bVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                q4bVar = this.T;
                if (i2 >= childCount) {
                    break;
                }
                n0(q4bVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = q4bVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                q4bVar2 = this.T;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                n0(q4bVar2.X(i3));
                i3++;
            }
            int cachedChildCount = q4bVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                q4bVar3 = this.T;
                if (i4 >= cachedChildCount) {
                    break;
                }
                n0(q4bVar3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = q4bVar3.getAttachedScrapChildCount();
            while (true) {
                q4bVar4 = this.T;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                n0(q4bVar4.P(i));
                i++;
            }
            q4bVar4.getRecycledViewPool().a();
        }
        of0 of0Var = this.a0;
        if (of0Var != null) {
            of0Var.b = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0() {
        boolean z;
        float f;
        if (this.l0 == null || this.m0 == null) {
            return;
        }
        kj1 kj1Var = this.k0;
        if (kj1Var != null && kj1Var.getParent() == this.i0) {
            kj1 kj1Var2 = this.k0;
            if (kj1Var2.getVisibility() == 0 && kj1Var2.Y0.getVisibility() != 0) {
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
                fm0 fm0Var = this.n0;
                this.l0.setTranslationY((-(1.0f - ((fm0Var != null ? fm0Var.e : 0.0f) * f))) * hl.M(44.0f));
            }
        }
        z = false;
        if (z) {
        }
        this.m0.setVisibility((z || f <= 0.0f) ? 4 : 0);
        fm0 fm0Var2 = this.n0;
        this.l0.setTranslationY((-(1.0f - ((fm0Var2 != null ? fm0Var2.e : 0.0f) * f))) * hl.M(44.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
