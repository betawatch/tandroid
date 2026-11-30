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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class k4b extends e implements ap7 {
    public boolean A0;
    public boolean B0;
    public x3b C0;
    public l8b D0;
    public w3b E;
    public int E0;
    public w3b F;
    public final pxa F0;
    public w3b G;
    public hba G0;
    public g4b H;
    public PorterDuffColorFilter H0;
    public w3b I;
    public int I0;
    public w3b J;
    public w3b K;
    public w3b L;
    public w3b M;
    public w3b N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public l82 S;
    public k3b T;
    public a66 U;
    public final iq V;
    public m49 W;
    public p3b X;
    public l3b Y;
    public j4b Z;
    public TLRPC.ChatFull a;
    public of0 a0;
    public final long b;
    public LinearLayout b0;
    public boolean c;
    public final boolean c0;
    public w3b d;
    public final boolean d0;
    public w3b e;
    public final boolean e0;
    public f4b f;
    public long f0;
    public long g0;
    public w3b h;
    public final hd[] h0;
    public i3b i0;
    public vg1 j0;
    public kj1 k0;
    public View l0;
    public FrameLayout m0;
    public w3b n;
    public fm0 n0;
    public final boolean o0;
    public mk6 p0;
    public FrameLayout q0;
    public w3b r;
    public r05[] r0;
    public w3b s;
    public int s0;
    public final SparseIntArray t0;
    public final SparseIntArray u0;
    public final ArrayList v0;
    public w3b w;
    public final ArrayList w0;
    public w3b x;
    public final ArrayList x0;
    public w3b y;
    public final ArrayList y0;
    public final ArrayList z0;

    public k4b(Bundle bundle) {
        super(bundle);
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.V = new iq(50);
        this.h0 = new hd[1];
        this.s0 = -1;
        this.t0 = new SparseIntArray();
        this.u0 = new SparseIntArray();
        this.v0 = new ArrayList();
        this.w0 = new ArrayList();
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.B0 = true;
        this.F0 = new pxa((Object) this, (byte) 1);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.c0 = bundle.getBoolean("is_megagroup", false);
        this.d0 = bundle.getBoolean("start_from_boosts", false);
        this.e0 = bundle.getBoolean("start_from_monetization", false);
        this.o0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().N0(j);
    }

    public static e c0(TLRPC.Chat chat, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        bundle.putBoolean("is_megagroup", chat.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        TLRPC.ChatFull N0 = ce7.s1(pdc.t0).N0(chat.id);
        return (N0 == null || !(N0.can_view_stats || N0.can_view_stars_revenue)) ? new lo0(-chat.id) : new k4b(bundle);
    }

    public static qk1 d0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new qk1(jSONObject);
        }
        if (i == 1) {
            return new cq3(jSONObject);
        }
        if (i == 2) {
            qsa qsaVar = new qsa(jSONObject);
            int length = ((pk1) qsaVar.d.get(0)).a.length;
            int size = qsaVar.d.size();
            qsaVar.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = qsaVar.l;
                if (i2 >= length) {
                    qsaVar.m = new vn4(jArr);
                    return qsaVar;
                }
                jArr[i2] = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    long[] jArr2 = qsaVar.l;
                    jArr2[i2] = jArr2[i2] + ((pk1) qsaVar.d.get(i3)).a[i2];
                }
                i2++;
            }
        } else {
            if (i != 4) {
                return null;
            }
            usa usaVar = new usa(jSONObject);
            if (z) {
                long[] jArr3 = new long[usaVar.d.size()];
                int[] iArr = new int[usaVar.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < usaVar.d.size(); i4++) {
                    int length2 = usaVar.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((pk1) usaVar.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < usaVar.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > usaVar.a.length / 2.0f) {
                        arrayList.add((pk1) usaVar.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    usaVar.d.remove((pk1) obj);
                }
            }
            int length3 = ((pk1) usaVar.d.get(0)).a.length;
            int size3 = usaVar.d.size();
            usaVar.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = usaVar.l;
                if (i8 >= length3) {
                    new vn4(jArr4);
                    return usaVar;
                }
                jArr4[i8] = 0;
                for (int i9 = 0; i9 < size3; i9++) {
                    long[] jArr5 = usaVar.l;
                    jArr5[i8] = jArr5[i8] + ((pk1) usaVar.d.get(i9)).a[i8];
                }
                i8++;
            }
        }
    }

    public static w3b e0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        w3b w3bVar = new w3b(str, i);
        w3bVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                qk1 d0 = d0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                w3bVar.d = d0;
                if (d0 != null) {
                    d0.h = statsGraph.rate;
                }
                w3bVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (d0 == null || (jArr2 = d0.a) == null || jArr2.length < 2) {
                    w3bVar.l = true;
                }
                if (i == 4 && d0 != null && (jArr = d0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    w3bVar.e = new usa(d0, j);
                    w3bVar.c = j;
                    return w3bVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            w3bVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return w3bVar;
    }

    public static void l0(w3b w3bVar, ArrayList arrayList, orb orbVar) {
        qk1 qk1Var;
        if (w3bVar == null || (qk1Var = w3bVar.d) == null) {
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
                if (!pqb.d1(i2)) {
                    pqb.y1(pk1Var.g, pqb.I == pqb.J ? pk1Var.i : pk1Var.h, false);
                    pqb.hm[pk1Var.g] = pk1Var.h;
                }
                arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, orbVar, pk1Var.g));
            }
        }
    }

    public final void a0() {
        j4b j4bVar = this.Z;
        if (j4bVar != null) {
            j4bVar.b = true;
        }
        int childCount = this.T.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.T.getChildAt(i);
            if (childAt instanceof v3b) {
                ((v3b) childAt).b.u0.d(false, true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.p7));
        hashSet.add(Integer.valueOf(pqb.v6));
        hashSet.add(Integer.valueOf(pqb.u6));
        hashSet.add(Integer.valueOf(pqb.m6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.ik));
        hashSet.add(Integer.valueOf(pqb.x6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.h5));
        hashSet.add(Integer.valueOf(pqb.Uj));
        hashSet.add(Integer.valueOf(pqb.Tj));
        hashSet.add(Integer.valueOf(pqb.Sj));
        hashSet.add(Integer.valueOf(pqb.Rj));
        hashSet.add(Integer.valueOf(pqb.Qj));
        hashSet.add(Integer.valueOf(pqb.Pj));
        hashSet.add(Integer.valueOf(pqb.j5));
        hashSet.add(Integer.valueOf(pqb.A6));
    }

    public final void b0() {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.l0 != null) {
            int M = gl.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.l0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.l0.setLayoutParams(layoutParams);
            }
            r0();
        }
        int M2 = this.c ? gl.M(72.0f) : 0;
        gl.w3(this.S.e, 0, ((a.getCurrentActionBarHeight() - gl.M(42.0f)) / 2) + this.mSystemInsets.b, gl.M(6.0f), 0);
        this.q0.setPadding(0, 0, 0, this.mSystemInsets.d);
        k3b k3bVar = this.T;
        if (k3bVar != null) {
            lr5 lr5Var = this.mSystemInsets;
            eg0.g(k3bVar, lr5Var.b, lr5Var.d, currentActionBarHeight, M2);
        }
        vg1 vg1Var = this.j0;
        if (vg1Var != null) {
            l99 l99Var = vg1Var.G;
            lr5 lr5Var2 = this.mSystemInsets;
            eg0.g(l99Var, lr5Var2.b, lr5Var2.d, currentActionBarHeight, M2);
        }
        kj1 kj1Var = this.k0;
        if (kj1Var != null) {
            lr5 lr5Var3 = this.mSystemInsets;
            int i = lr5Var3.b;
            int i2 = lr5Var3.d;
            kj1Var.U0 = i;
            kj1Var.V0 = i2;
            kj1Var.W0 = M2;
            int y = b00.y(48.0f, i, -gl.M(8.0f));
            int y2 = b00.y(48.0f, i2, -gl.M(8.0f));
            hcc hccVar = kj1Var.X0;
            gl.w3(hccVar, 0, y, 0, y2);
            hccVar.setPadding(hccVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i) - y, hccVar.getPaddingRight(), (i2 + M2) - y2);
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
        k4b k4bVar = this;
        byte b = 1;
        k4bVar.setHasOwnBackground(true);
        k4bVar.a0 = new of0((kqb) null);
        ce7 s1 = ce7.s1(k4bVar.currentAccount);
        long j = k4bVar.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = ce7.s1(k4bVar.currentAccount).N0(j);
        boolean z = N0 != null && N0.can_view_stats;
        boolean R = fd2.R(M0);
        boolean z2 = N0 != null && (N0.can_view_revenue || N0.can_view_stars_revenue);
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(r05.c(context, k4bVar.resourceProvider, q05.K, 2131744541));
        }
        arrayList.add(r05.c(context, k4bVar.resourceProvider, q05.Q, 2131753148));
        if (z2) {
            arrayList.add(r05.c(context, k4bVar.resourceProvider, q05.R, 2131748153));
        }
        k4bVar.r0 = (r05[]) arrayList.toArray(new r05[0]);
        mk6 mk6Var = new mk6(context, k4bVar.resourceProvider);
        k4bVar.p0 = mk6Var;
        mk6Var.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        k4bVar.p0.setMaxWidth(gl.M(344.0f));
        k4bVar.p0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        k4bVar.q0 = frameLayout2;
        frameLayout2.setOnClickListener(new x00(b));
        k4bVar.q0.addView(k4bVar.p0, que.e(-1, 72, 81));
        k4bVar.q0.setClipToPadding(false);
        int i2 = 0;
        while (true) {
            r05[] r05VarArr = k4bVar.r0;
            if (i2 >= r05VarArr.length) {
                break;
            }
            r05 r05Var = r05VarArr[i2];
            r05Var.setOnClickListener(new w0(k4bVar, i2, (byte) 26));
            k4bVar.p0.addView(k4bVar.r0[i2]);
            k4bVar.p0.j(r05Var, true, false);
            i2++;
        }
        k4bVar.i0 = new i3b(k4bVar, k4bVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            vg1 vg1Var = new vg1(k4bVar, -j, k4bVar.getResourceProvider());
            k4bVar.j0 = vg1Var;
            vg1Var.G.setCaptureSectionsDecoratorAllowed(true);
            k4bVar.glassEngine.b(k4bVar.j0.G);
        }
        if (z2) {
            frameLayout = frameLayout3;
            i = -1;
            kj1 kj1Var = new kj1(k4bVar.getParentActivity(), k4bVar, k4bVar.currentAccount, -j, k4bVar.getResourceProvider(), k4bVar.glassEngine, fd2.V(M0) && N0.can_view_revenue, N0.can_view_stars_revenue);
            k4bVar = k4bVar;
            k4bVar.k0 = kj1Var;
            kj1Var.X0.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z3 = z;
        FrameLayout frameLayout4 = frameLayout;
        k4bVar.i0.setAdapter(new j3b(k4bVar, z3, R, z2, frameLayout4));
        boolean z4 = k4bVar.o0;
        boolean z5 = R && !z4;
        k4bVar.c = z5;
        if (z5) {
            if (k4bVar.d0) {
                k4bVar.i0.setPosition(z3 ? 1 : 0);
            } else if (k4bVar.e0) {
                k4bVar.i0.setPosition(((z4 || !R) ? 0 : 1) + (z3 ? 1 : 0));
            }
        }
        k4bVar.n0(k4bVar.i0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(k4bVar.getParentActivity());
        frameLayout5.addView(k4bVar.i0, que.g());
        View view = new View(context);
        k4bVar.l0 = view;
        frameLayout5.addView(view, que.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        k4bVar.m0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(k4bVar.m0, que.g());
        frameLayout5.addView(k4bVar.simpleActionBar);
        if (k4bVar.c) {
            k4bVar.setBulletinDelegate(new oy((byte) 12));
            k4bVar.q0.setBackground(k4bVar.getBaseSimpleGlass().b(k4bVar.q0));
            frameLayout5.addView(k4bVar.q0, que.e(i, -2, 80));
        }
        k4bVar.fragmentView = frameLayout5;
        k3b k3bVar = new k3b(k4bVar, context);
        k4bVar.T = k3bVar;
        k3bVar.setCaptureSectionsDecoratorAllowed(true);
        k4bVar.T.setSections(true);
        k4bVar.T.setClipToPadding(false);
        k4bVar.glassEngine.b(k4bVar.T);
        k4bVar.T.u1();
        LinearLayout linearLayout = new LinearLayout(context);
        k4bVar.b0 = linearLayout;
        linearLayout.setOrientation(1);
        m49 m49Var = new m49(context);
        k4bVar.W = m49Var;
        m49Var.setAutoRepeat(true);
        k4bVar.W.f(R.raw.statistic_preload, ep7.E1, ep7.E1, null);
        k4bVar.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        int i3 = pqb.Fj;
        nrb.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        textView.setText(sc6.M0(2131748523, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i4 = pqb.Gj;
        nrb.X(textView2, i4, null);
        textView2.setTag(Integer.valueOf(i4));
        textView2.setText(sc6.M0(2131748522, null));
        textView2.setGravity(1);
        k4bVar.b0.addView(k4bVar.W, que.t(ep7.E1, ep7.E1, 1, 0, 0, 0, 20));
        k4bVar.b0.addView(textView, que.t(-2, -2, 1, 0, 0, 0, 10));
        k4bVar.b0.addView(textView2, que.r(-2, -2, 1));
        frameLayout4.addView(k4bVar.b0, que.d(ep7.O3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        p3b p3bVar = k4bVar.X;
        if (p3bVar == null) {
            p3bVar = new p3b(k4bVar);
            k4bVar.X = p3bVar;
        }
        k4bVar.T.setAdapter(p3bVar);
        a66 a66Var = new a66();
        k4bVar.U = a66Var;
        k4bVar.T.setLayoutManager(a66Var);
        k4bVar.Y = new l3b();
        k4bVar.T.setItemAnimator(null);
        k4bVar.T.j(new cb8(k4bVar, (byte) 29));
        k4bVar.T.setOnItemClickListener(new b69(k4bVar, (byte) 15));
        k4bVar.T.setOnItemLongClickListener(new h3b(k4bVar));
        frameLayout4.addView(k4bVar.T);
        k4bVar.S = new l82(context, null, false, null);
        TLRPC.Chat M02 = k4bVar.getMessagesController().M0(Long.valueOf(j));
        k4bVar.S.setChatAvatar(M02);
        k4bVar.simpleActionBar.setBackButtonDrawable(new gd0(false));
        k4bVar.simpleActionBar.setTitle(M02 == null ? "" : M02.title);
        k4bVar.simpleActionBar.setActionBarMenuOnItemClick(new xp8(k4bVar, (byte) 17));
        k4bVar.S.i(pqb.w0(null, i3, false), pqb.w0(null, i4, false));
        boolean z6 = k4bVar.B0;
        pxa pxaVar = k4bVar.F0;
        if (z6) {
            k4bVar.b0.setAlpha(0.0f);
            gl.e3(pxaVar, 500L);
            k4bVar.b0.setVisibility(0);
            k4bVar.T.setVisibility(8);
        } else {
            gl.r(pxaVar);
            k4bVar.b0.setVisibility(8);
            k4bVar.T.setVisibility(0);
        }
        jl0 c = k4bVar.getBaseSimpleGlass().c.c(k4bVar.p0, awd.g(k4bVar.resourceProvider), false);
        km8.r(c, gl.M(28.0f), 7.666f);
        k4bVar.p0.setBackground(c);
        k4bVar.glassEngine.c(k4bVar.i0);
        eg0 baseSimpleGlass = k4bVar.getBaseSimpleGlass();
        i3b i3bVar = k4bVar.i0;
        vna vnaVar = k4bVar.simpleActionBar;
        kqb kqbVar = k4bVar.resourceProvider;
        baseSimpleGlass.m = frameLayout5;
        baseSimpleGlass.n = i3bVar;
        baseSimpleGlass.a.c(i3bVar);
        baseSimpleGlass.j(frameLayout5, vnaVar, kqbVar);
        k4bVar.n0 = new fm0(0, new h3b(k4bVar), t43.h, 380L, false);
        kj1 kj1Var2 = k4bVar.k0;
        if (kj1Var2 != null) {
            eg0 baseSimpleGlass2 = k4bVar.getBaseSimpleGlass();
            View view2 = kj1Var2.a1.d;
            jl0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(awd.l(kj1Var2.n0));
            c2.r(gl.M(9.66f));
            c2.s(gl.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = k4bVar.k0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            gl.C2(transactionTabs);
            k4bVar.m0.addView(transactionTabs, layoutParams);
            k4bVar.k0.setTabsPinnedChangedListener(new epa((Object) k4bVar, (byte) 16));
            k4bVar.n0.a(k4bVar.k0.f0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new gs1(k4bVar, (byte) 6));
        k4bVar.getBaseSimpleGlass().o = new th3(k4bVar, frameLayout5, new jd(frameLayout5, (byte) 2), b);
        k4bVar.getBaseSimpleGlass().n = null;
        k4bVar.simpleActionBar.setBackground(null);
        k4bVar.l0.setBackground(k4bVar.getBaseSimpleGlass().a(k4bVar.l0));
        gl.C2(k4bVar.S.e);
        frameLayout5.addView(k4bVar.S.e, que.e(42, 42, 53));
        k4bVar.b0();
        k4bVar.fragmentView.setBackgroundColor(k4bVar.getThemedColor(pqb.a7));
        k4bVar.C0 = new x3b(k4bVar.X, k4bVar.U);
        return k4bVar.fragmentView;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        int i3 = 0;
        if (i == ep7.A5) {
            if (((l8b) objArr[0]) == this.D0) {
                k0();
                p0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                    return;
                }
                return;
            }
            return;
        }
        if (i == ep7.X2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                e eVar = fragmentStack.size() >= 2 ? (e) dp1.m(2, fragmentStack) : null;
                if (eVar instanceof m92) {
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
        if (i != ep7.C) {
            if (i == ep7.T) {
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
                if (chatFull.id == this.b && this.a == null) {
                    this.a = chatFull;
                    j0();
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
                y57 y57Var = (y57) arrayList2.get(i4);
                int i5 = this.t0.get(y57Var.e1(), -1);
                if (i5 >= 0 && ((h4b) arrayList.get(i5)).b() == y57Var.e1()) {
                    if (y57Var.Z) {
                        arrayList3.add((h4b) arrayList.get(i5));
                    } else {
                        ((h4b) arrayList.get(i5)).b = y57Var;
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
                h4b h4bVar = (h4b) arrayList.get(i3);
                if (h4bVar.b == null) {
                    this.s0 = h4bVar.b();
                    break;
                } else {
                    arrayList4.add(h4bVar);
                    i3++;
                }
            }
            if (arrayList4.size() < 20) {
                i0();
            }
            p0();
            if (this.X != null) {
                this.T.setItemAnimator(null);
                this.C0.e();
            }
        }
    }

    public final void f0(w3b[] w3bVarArr) {
        p3b p3bVar = this.X;
        if (p3bVar != null) {
            p3bVar.E();
            this.T.setItemAnimator(null);
            this.X.f();
        }
        this.B0 = false;
        LinearLayout linearLayout = this.b0;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        gl.r(this.F0);
        this.b0.animate().alpha(0.0f).setDuration(230L).setListener(new zq9((Object) this, (byte) 20));
        this.T.setVisibility(0);
        this.T.setAlpha(0.0f);
        this.T.animate().alpha(1.0f).setDuration(230L).start();
        for (w3b w3bVar : w3bVarArr) {
            if (w3bVar != null && w3bVar.d == null && w3bVar.f != null) {
                w3bVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new xo1(this, w3bVar, (byte) 1));
            }
        }
    }

    public final void g0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        byte b = 1;
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new y57(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().k1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        gl.d3(new e3b(this, arrayList, b));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        t00 t00Var = new t00(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new prb(this.T, 0, new Class[]{sk1.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.j5));
        if (this.c0) {
            while (i < 6) {
                l0(i == 0 ? this.d : i == 1 ? this.I : i == 2 ? this.J : i == 3 ? this.K : i == 4 ? this.L : this.M, arrayList, t00Var);
                i++;
            }
        } else {
            while (i < 12) {
                l0(i == 0 ? this.d : i == 1 ? this.h : i == 2 ? this.n : i == 3 ? this.r : i == 4 ? this.s : i == 5 ? this.w : i == 6 ? this.y : i == 7 ? this.e : i == 8 ? this.x : i == 9 ? this.E : i == 10 ? this.F : this.G, arrayList, t00Var);
                i++;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v94 */
    public final void h0(TLObject tLObject) {
        final k4b k4bVar;
        ?? r10;
        String str;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str3;
        int i = 10;
        if (tLObject instanceof TL_stats.TL_broadcastStats) {
            TL_stats.TL_broadcastStats tL_broadcastStats = (TL_stats.TL_broadcastStats) tLObject;
            final w3b[] w3bVarArr = {e0(tL_broadcastStats.iv_interactions_graph, sc6.M0(2131749019, "IVInteractionsChartTitle"), 1, false), e0(tL_broadcastStats.followers_graph, sc6.M0(2131750562, "FollowersChartTitle"), 0, false), e0(tL_broadcastStats.top_hours_graph, sc6.M0(2131743679, "TopHoursChartTitle"), 0, false), e0(tL_broadcastStats.interactions_graph, sc6.M0(2131743174, "ViewsAndSharesChartTitle"), 1, false), e0(tL_broadcastStats.growth_graph, sc6.M0(2131749121, "GrowthChartTitle"), 0, false), e0(tL_broadcastStats.views_by_source_graph, sc6.M0(2131743173, "ViewsBySourceChartTitle"), 2, false), e0(tL_broadcastStats.new_followers_by_source_graph, sc6.M0(2131748020, "NewFollowersBySourceChartTitle"), 2, false), e0(tL_broadcastStats.languages_graph, sc6.M0(2131748787, "LanguagesChartTitle"), 4, true), e0(tL_broadcastStats.mute_graph, sc6.M0(2131747639, "NotificationsChartTitle"), 0, false), e0(tL_broadcastStats.reactions_by_emotion_graph, sc6.M0(2131746104, "ReactionsByEmotionChartTitle"), 2, false), e0(tL_broadcastStats.story_interactions_graph, sc6.M0(2131744305, "StoryInteractionsChartTitle"), 1, false), e0(tL_broadcastStats.story_reactions_by_emotion_graph, sc6.M0(2131744150, "StoryReactionsByEmotionChartTitle"), 2, false)};
            w3b w3bVar = w3bVarArr[2];
            if (w3bVar != null) {
                w3bVar.n = true;
            }
            f4b f4bVar = new f4b();
            i1d a = f4b.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            f4bVar.o = sc6.M0(2131746097, "ReactionsPerPost");
            f4bVar.p = (String) a.b;
            f4bVar.q = (String) a.c;
            f4bVar.r = ((Boolean) a.d).booleanValue();
            f4bVar.s = ((Boolean) a.e).booleanValue();
            i1d a2 = f4b.a(tL_broadcastStats.reactions_per_story);
            f4bVar.t = sc6.M0(2131746096, "ReactionsPerStory");
            f4bVar.u = (String) a2.b;
            f4bVar.v = (String) a2.c;
            f4bVar.w = ((Boolean) a2.d).booleanValue();
            f4bVar.x = ((Boolean) a2.e).booleanValue();
            i1d a3 = f4b.a(tL_broadcastStats.views_per_story);
            f4bVar.y = sc6.M0(2131743171, "ViewsPerStory");
            f4bVar.z = (String) a3.b;
            f4bVar.A = (String) a3.c;
            f4bVar.B = ((Boolean) a3.d).booleanValue();
            f4bVar.C = ((Boolean) a3.e).booleanValue();
            i1d a4 = f4b.a(tL_broadcastStats.shares_per_story);
            f4bVar.D = sc6.M0(2131745117, "SharesPerStory");
            f4bVar.E = (String) a4.b;
            f4bVar.F = (String) a4.c;
            f4bVar.G = ((Boolean) a4.d).booleanValue();
            f4bVar.H = ((Boolean) a4.e).booleanValue();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev = tL_broadcastStats.followers;
            String str4 = "TopHoursChartTitle";
            double d = tL_statsAbsValueAndPrev.current;
            double d2 = tL_statsAbsValueAndPrev.previous;
            int i2 = (int) (d - d2);
            float abs = d2 == 0.0d ? 0.0f : Math.abs((i2 / ((float) d2)) * 100.0f);
            f4bVar.a = sc6.M0(2131750562, "FollowersChartTitle");
            f4bVar.b = gl.p0((int) tL_broadcastStats.followers.current, 0);
            if (i2 == 0 || abs == 0.0f) {
                f4bVar.c = "";
            } else {
                int i3 = (int) abs;
                if (abs == i3) {
                    Locale locale = Locale.ENGLISH;
                    f4bVar.c = ((i2 > 0 ? str2 : "") + gl.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    f4bVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i2 > 0 ? str2 : "") + gl.p0(i2, 0), Float.valueOf(abs), "%");
                }
            }
            f4bVar.d = i2 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev2 = tL_broadcastStats.shares_per_post;
            double d3 = tL_statsAbsValueAndPrev2.current;
            double d4 = tL_statsAbsValueAndPrev2.previous;
            int i4 = (int) (d3 - d4);
            float abs2 = d4 == 0.0d ? 0.0f : Math.abs((i4 / ((float) d4)) * 100.0f);
            f4bVar.i = sc6.M0(2131745118, "SharesPerPost");
            f4bVar.j = gl.p0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 == 0 || abs2 == 0.0f) {
                f4bVar.k = "";
            } else {
                int i5 = (int) abs2;
                if (abs2 == i5) {
                    Locale locale2 = Locale.ENGLISH;
                    f4bVar.k = ((i4 > 0 ? str2 : "") + gl.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    f4bVar.k = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i4 > 0 ? str2 : "") + gl.p0(i4, 0), Float.valueOf(abs2), "%");
                }
            }
            f4bVar.l = i4 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev3 = tL_broadcastStats.views_per_post;
            double d5 = tL_statsAbsValueAndPrev3.current;
            double d6 = tL_statsAbsValueAndPrev3.previous;
            int i6 = (int) (d5 - d6);
            float abs3 = d6 == 0.0d ? 0.0f : Math.abs((i6 / ((float) d6)) * 100.0f);
            f4bVar.e = sc6.M0(2131743172, "ViewsPerPost");
            f4bVar.f = gl.p0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 == 0 || abs3 == 0.0f) {
                f4bVar.g = "";
            } else {
                int i7 = (int) abs3;
                if (abs3 == i7) {
                    Locale locale3 = Locale.ENGLISH;
                    f4bVar.g = ((i6 > 0 ? str2 : "") + gl.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    f4bVar.g = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i6 > 0 ? str2 : "") + gl.p0(i6, 0), Float.valueOf(abs3), "%");
                }
            }
            f4bVar.h = i6 >= 0;
            TL_stats.TL_statsPercentValue tL_statsPercentValue = tL_broadcastStats.enabled_notifications;
            float f = (float) ((tL_statsPercentValue.part / tL_statsPercentValue.total) * 100.0d);
            f4bVar.m = sc6.M0(2131751100, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale4 = Locale.ENGLISH;
                f4bVar.n = dp1.n(i8, "%");
            } else {
                f4bVar.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            k4bVar = this;
            k4bVar.f = f4bVar;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            k4bVar.f0 = tL_statsDateRangeDays.max_date * 1000;
            k4bVar.g0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = k4bVar.v0;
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
                h4b h4bVar = new h4b();
                h4bVar.a = postInteractionCounters2;
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersMessage) {
                    arrayList3.add(h4bVar);
                    str3 = str4;
                    k4bVar.t0.put(h4bVar.b(), i9);
                    i9++;
                } else {
                    str3 = str4;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(h4bVar.b()));
                    k4bVar.x0.add(h4bVar);
                    k4bVar.u0.put(h4bVar.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str4 = str3;
            }
            str = str4;
            gl.d3(new e3b(k4bVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((h4b) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                rg7 messagesStorage = k4bVar.getMessagesStorage();
                long j = -k4bVar.b;
                int i14 = k4bVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.c(new lf7(messagesStorage, gvb.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, j, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            final Object[] objArr = 0 == true ? 1 : 0;
            gl.d3(new Runnable(k4bVar) { // from class: f3b
                public final /* synthetic */ k4b b;

                {
                    this.b = k4bVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr;
                    w3b[] w3bVarArr2 = w3bVarArr;
                    k4b k4bVar2 = this.b;
                    k4bVar2.getClass();
                    switch (b2) {
                        case 0:
                            k4bVar2.r = w3bVarArr2[0];
                            k4bVar2.h = w3bVarArr2[1];
                            k4bVar2.e = w3bVarArr2[2];
                            k4bVar2.n = w3bVarArr2[3];
                            k4bVar2.d = w3bVarArr2[4];
                            k4bVar2.s = w3bVarArr2[5];
                            k4bVar2.w = w3bVarArr2[6];
                            k4bVar2.x = w3bVarArr2[7];
                            k4bVar2.y = w3bVarArr2[8];
                            k4bVar2.E = w3bVarArr2[9];
                            k4bVar2.F = w3bVarArr2[10];
                            k4bVar2.G = w3bVarArr2[11];
                            k4bVar2.f0(w3bVarArr2);
                            break;
                        default:
                            k4bVar2.d = w3bVarArr2[0];
                            k4bVar2.I = w3bVarArr2[1];
                            k4bVar2.J = w3bVarArr2[2];
                            k4bVar2.K = w3bVarArr2[3];
                            k4bVar2.L = w3bVarArr2[4];
                            k4bVar2.M = w3bVarArr2[5];
                            k4bVar2.e = w3bVarArr2[6];
                            k4bVar2.N = w3bVarArr2[7];
                            k4bVar2.f0(w3bVarArr2);
                            break;
                    }
                }
            });
        } else {
            k4bVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            w3b e0 = e0(tL_megagroupStats.growth_graph, sc6.M0(2131749121, "GrowthChartTitle"), r10, r10);
            w3b e02 = e0(tL_megagroupStats.members_graph, sc6.M0(2131749173, "GroupMembersChartTitle"), r10, r10);
            w3b e03 = e0(tL_megagroupStats.new_members_by_source_graph, sc6.M0(2131748017, "NewMembersBySourceChartTitle"), 2, r10);
            w3b e04 = e0(tL_megagroupStats.languages_graph, sc6.M0(2131748364, "MembersLanguageChartTitle"), 4, true);
            w3b e05 = e0(tL_megagroupStats.messages_graph, sc6.M0(2131748208, "MessagesChartTitle"), 2, r10);
            w3b e06 = e0(tL_megagroupStats.actions_graph, sc6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            w3b e07 = e0(tL_megagroupStats.top_hours_graph, sc6.M0(2131743679, str), r10, r10);
            w3b e08 = e0(tL_megagroupStats.weekdays_graph, sc6.M0(2131743680, "TopDaysOfWeekChartTitle"), 4, r10);
            final w3b[] w3bVarArr2 = new w3b[8];
            w3bVarArr2[r10] = e0;
            w3bVarArr2[1] = e02;
            w3bVarArr2[2] = e03;
            w3bVarArr2[3] = e04;
            w3bVarArr2[4] = e05;
            w3bVarArr2[5] = e06;
            w3bVarArr2[6] = e07;
            w3bVarArr2[7] = e08;
            w3b w3bVar2 = w3bVarArr2[6];
            if (w3bVar2 != null) {
                w3bVar2.n = true;
            }
            w3b w3bVar3 = w3bVarArr2[7];
            if (w3bVar3 != null) {
                w3bVar3.o = true;
            }
            g4b g4bVar = new g4b();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev4 = tL_megagroupStats.members;
            double d7 = tL_statsAbsValueAndPrev4.current;
            double d8 = tL_statsAbsValueAndPrev4.previous;
            int i15 = (int) (d7 - d8);
            float abs4 = d8 == 0.0d ? 0.0f : Math.abs((i15 / ((float) d8)) * 100.0f);
            g4bVar.a = sc6.M0(2131748363, "MembersOverviewTitle");
            g4bVar.b = gl.p0((int) tL_megagroupStats.members.current, 0);
            if (i15 == 0 || abs4 == 0.0f) {
                g4bVar.c = "";
            } else {
                int i16 = (int) abs4;
                if (abs4 == i16) {
                    Locale locale5 = Locale.ENGLISH;
                    g4bVar.c = ((i15 > 0 ? str2 : "") + gl.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    g4bVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i15 > 0 ? str2 : "") + gl.p0(i15, 0), Float.valueOf(abs4), "%");
                }
            }
            g4bVar.d = i15 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev5 = tL_megagroupStats.viewers;
            double d9 = tL_statsAbsValueAndPrev5.current;
            double d10 = tL_statsAbsValueAndPrev5.previous;
            int i17 = (int) (d9 - d10);
            float abs5 = d10 == 0.0d ? 0.0f : Math.abs((i17 / ((float) d10)) * 100.0f);
            g4bVar.i = sc6.M0(2131743176, "ViewingMembers");
            g4bVar.j = gl.p0((int) tL_megagroupStats.viewers.current, 0);
            if (i17 == 0 || abs5 == 0.0f) {
                g4bVar.k = "";
            } else {
                Locale locale6 = Locale.ENGLISH;
                g4bVar.k = (i17 > 0 ? str2 : "") + gl.p0(i17, 0);
            }
            g4bVar.l = i17 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev6 = tL_megagroupStats.posters;
            double d11 = tL_statsAbsValueAndPrev6.current;
            double d12 = tL_statsAbsValueAndPrev6.previous;
            int i18 = (int) (d11 - d12);
            float abs6 = d12 == 0.0d ? 0.0f : Math.abs((i18 / ((float) d12)) * 100.0f);
            g4bVar.m = sc6.M0(2131746788, "PostingMembers");
            g4bVar.n = gl.p0((int) tL_megagroupStats.posters.current, 0);
            if (i18 == 0 || abs6 == 0.0f) {
                g4bVar.o = "";
            } else {
                Locale locale7 = Locale.ENGLISH;
                g4bVar.o = (i18 > 0 ? str2 : "") + gl.p0(i18, 0);
            }
            g4bVar.p = i18 >= 0;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev7 = tL_megagroupStats.messages;
            double d13 = tL_statsAbsValueAndPrev7.current;
            double d14 = tL_statsAbsValueAndPrev7.previous;
            int i19 = (int) (d13 - d14);
            float abs7 = d14 == 0.0d ? 0.0f : Math.abs((i19 / ((float) d14)) * 100.0f);
            g4bVar.e = sc6.M0(2131748199, "MessagesOverview");
            g4bVar.f = gl.p0((int) tL_megagroupStats.messages.current, 0);
            if (i19 == 0 || abs7 == 0.0f) {
                g4bVar.g = "";
            } else {
                Locale locale8 = Locale.ENGLISH;
                g4bVar.g = (i19 > 0 ? str2 : "") + gl.p0(i19, 0);
            }
            g4bVar.h = i19 >= 0;
            k4bVar.H = g4bVar;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            k4bVar.f0 = tL_statsDateRangeDays2.max_date * 1000;
            k4bVar.g0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = k4bVar.O;
                    arrayList2 = k4bVar.P;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    d4b d4bVar = new d4b();
                    d4bVar.a = d4b.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(sc6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(sc6.a0("CharactersPerMessage", null, 2131752211, sc6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
                    }
                    d4bVar.b = sb.toString();
                    int i22 = i;
                    if (arrayList2.size() < i22) {
                        arrayList2.add(d4bVar);
                    }
                    arrayList.add(d4bVar);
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
                    d4b d4bVar2 = new d4b();
                    d4bVar2.a = d4b.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(sc6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(sc6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(sc6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    d4bVar2.b = sb2.toString();
                    k4bVar.R.add(d4bVar2);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    d4b d4bVar3 = new d4b();
                    d4bVar3.a = d4b.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        d4bVar3.b = sc6.G(i26, "Invitations", new Object[0]);
                    } else {
                        d4bVar3.b = "";
                    }
                    k4bVar.Q.add(d4bVar3);
                }
            }
            final byte b2 = 1;
            gl.d3(new Runnable(k4bVar) { // from class: f3b
                public final /* synthetic */ k4b b;

                {
                    this.b = k4bVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    w3b[] w3bVarArr22 = w3bVarArr2;
                    k4b k4bVar2 = this.b;
                    k4bVar2.getClass();
                    switch (b22) {
                        case 0:
                            k4bVar2.r = w3bVarArr22[0];
                            k4bVar2.h = w3bVarArr22[1];
                            k4bVar2.e = w3bVarArr22[2];
                            k4bVar2.n = w3bVarArr22[3];
                            k4bVar2.d = w3bVarArr22[4];
                            k4bVar2.s = w3bVarArr22[5];
                            k4bVar2.w = w3bVarArr22[6];
                            k4bVar2.x = w3bVarArr22[7];
                            k4bVar2.y = w3bVarArr22[8];
                            k4bVar2.E = w3bVarArr22[9];
                            k4bVar2.F = w3bVarArr22[10];
                            k4bVar2.G = w3bVarArr22[11];
                            k4bVar2.f0(w3bVarArr22);
                            break;
                        default:
                            k4bVar2.d = w3bVarArr22[0];
                            k4bVar2.I = w3bVarArr22[1];
                            k4bVar2.J = w3bVarArr22[2];
                            k4bVar2.K = w3bVarArr22[3];
                            k4bVar2.L = w3bVarArr22[4];
                            k4bVar2.M = w3bVarArr22[5];
                            k4bVar2.e = w3bVarArr22[6];
                            k4bVar2.N = w3bVarArr22[7];
                            k4bVar2.f0(w3bVarArr22);
                            break;
                    }
                }
            });
        }
    }

    public final void i0() {
        TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
        tL_channels_getMessages.id = new ArrayList<>();
        ArrayList arrayList = this.v0;
        int size = arrayList.size();
        byte b = 0;
        int i = 0;
        for (int i2 = this.t0.get(this.s0); i2 < size; i2++) {
            if (((h4b) arrayList.get(i2)).b == null) {
                tL_channels_getMessages.id.add(Integer.valueOf(((h4b) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tL_channels_getMessages.channel = ce7.s1(this.currentAccount).h1(this.b);
        this.A0 = true;
        getConnectionsManager().sendRequest(tL_channels_getMessages, new d3b(this, b));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return en2.h(pqb.w0(null, pqb.d6, false)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        i3b i3bVar;
        if (motionEvent != null && this.k0 != null && (i3bVar = this.i0) != null) {
            View currentView = i3bVar.getCurrentView();
            kj1 kj1Var = this.k0;
            if (currentView == kj1Var && kj1Var.H((motionEvent.getX() - this.i0.getX()) - this.k0.getX(), (motionEvent.getY() - this.i0.getY()) - this.k0.getY())) {
                return false;
            }
        }
        i3b i3bVar2 = this.i0;
        if (i3bVar2 == null || (i3bVar2.b == 0 && i3bVar2.c == 1.0f)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0() {
        TL_stats.TL_getBroadcastStats tL_getBroadcastStats;
        if (this.o0) {
            return;
        }
        boolean z = this.c0;
        long j = this.b;
        if (z) {
            TL_stats.TL_getMegagroupStats tL_getMegagroupStats = new TL_stats.TL_getMegagroupStats();
            tL_getMegagroupStats.channel = ce7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getMegagroupStats;
        } else {
            TL_stats.TL_getBroadcastStats tL_getBroadcastStats2 = new TL_stats.TL_getBroadcastStats();
            tL_getBroadcastStats2.channel = ce7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getBroadcastStats, new d3b(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void k0() {
        ArrayList arrayList = this.y0;
        arrayList.clear();
        ArrayList arrayList2 = this.x0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            h4b h4bVar = (h4b) obj;
            y57 f = this.D0.f(h4bVar.b());
            if (f != null) {
                h4bVar.b = f;
                arrayList.add(h4bVar);
            }
        }
        this.u0.clear();
        arrayList2.clear();
    }

    public final void m0(View view) {
        if (view instanceof v3b) {
            return;
        }
        if (!(view instanceof efa) || this.T.f1()) {
            if (view instanceof sk1) {
                ((sk1) view).a();
                return;
            }
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof in2) {
            in2 in2Var = (in2) background;
            if ((in2Var.a instanceof ColorDrawable) && in2Var.b != null) {
                int w0 = pqb.w0(null, pqb.b7, false);
                if (this.H0 == null || this.I0 != w0) {
                    this.I0 = w0;
                    this.H0 = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                }
                ((ColorDrawable) in2Var.a).setColor(pqb.w0(null, pqb.a7, false));
                in2Var.b.setColorFilter(this.H0);
                view.invalidate();
                return;
            }
        }
        in2 in2Var2 = new in2(new ColorDrawable(pqb.w0(null, pqb.a7, false)), pqb.W0(org.telegram.messenger.a.b, R.drawable.greydivider, pqb.b7), 0, 0);
        in2Var2.x = true;
        view.setBackground(in2Var2);
    }

    public final void n0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            r05[] r05VarArr = this.r0;
            if (i2 >= r05VarArr.length) {
                return;
            }
            r05VarArr[i2].f(i2 == i, z);
            i2++;
        }
    }

    public final void o0(boolean z, float f) {
        for (int i = 0; i < this.r0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            r05 r05Var = this.r0[i];
            r05Var.K = max;
            r05Var.J = z;
            r05Var.invalidate();
        }
        this.p0.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        hba hbaVar = this.G0;
        if (hbaVar != null) {
            hbaVar.a();
            this.G0 = null;
        }
        ep7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        hba hbaVar2 = new hba(notificationCenter, this);
        hbaVar2.b(ep7.C);
        hbaVar2.b(ep7.T);
        hbaVar2.b(ep7.X2);
        hbaVar2.b(ep7.A5);
        this.G0 = hbaVar2;
        s8b O1 = getMessagesController().O1();
        long j = this.b;
        l8b z = O1.z(2, -1, -j, true);
        this.D0 = z;
        if (z != null) {
            this.E0 = z.o();
        }
        if (this.a != null) {
            j0();
        } else {
            ce7.s1(this.currentAccount).e3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        hba hbaVar = this.G0;
        if (hbaVar != null) {
            hbaVar.a();
            this.G0 = null;
        }
        hd[] hdVarArr = this.h0;
        hd hdVar = hdVarArr[0];
        if (hdVar != null) {
            hdVar.dismiss();
            hdVarArr[0] = null;
        }
        l8b l8bVar = this.D0;
        if (l8bVar != null) {
            l8bVar.z(this.E0);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        b0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l82 l82Var = this.S;
            if (l82Var != null) {
                l82Var.i(pqb.w0(null, pqb.Fj, false), pqb.w0(null, pqb.Gj, false));
            }
            q0();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void p0() {
        ArrayList arrayList = this.z0;
        arrayList.clear();
        arrayList.addAll(this.w0);
        arrayList.addAll(this.y0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$-CC.comparingLong(new eh((byte) 4))));
    }

    public final void q0() {
        k3b k3bVar;
        k3b k3bVar2;
        k3b k3bVar3;
        k3b k3bVar4;
        k3b k3bVar5 = this.T;
        if (k3bVar5 != null) {
            int childCount = k3bVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                k3bVar = this.T;
                if (i2 >= childCount) {
                    break;
                }
                m0(k3bVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = k3bVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                k3bVar2 = this.T;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                m0(k3bVar2.X(i3));
                i3++;
            }
            int cachedChildCount = k3bVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                k3bVar3 = this.T;
                if (i4 >= cachedChildCount) {
                    break;
                }
                m0(k3bVar3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = k3bVar3.getAttachedScrapChildCount();
            while (true) {
                k3bVar4 = this.T;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                m0(k3bVar4.P(i));
                i++;
            }
            k3bVar4.getRecycledViewPool().a();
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
    public final void r0() {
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
                this.l0.setTranslationY((-(1.0f - ((fm0Var != null ? fm0Var.e : 0.0f) * f))) * gl.M(44.0f));
            }
        }
        z = false;
        if (z) {
        }
        this.m0.setVisibility((z || f <= 0.0f) ? 4 : 0);
        fm0 fm0Var2 = this.n0;
        this.l0.setTranslationY((-(1.0f - ((fm0Var2 != null ? fm0Var2.e : 0.0f) * f))) * gl.M(44.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
