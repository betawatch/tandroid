// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qo7 extends e implements el6, kp7, q4d {
    public static final ib4 f0 = new ib4(null, 0, null);
    public float E;
    public ValueAnimator F;
    public int G;
    public xt8 H;
    public c61 I;
    public Boolean J;
    public ho7 K;
    public moa L;
    public boolean M;
    public boolean N;
    public int O;
    public int P;
    public String Q;
    public bo7 R;
    public loa S;
    public boolean T;
    public final po7 U;
    public final HashMap V;
    public final HashMap W;
    public final ko7[] X;
    public final gb4[] Y;
    public final bo7 Z;
    public h15 a;
    public final qb4 a0;
    public final oo7[] b;
    public String b0;
    public final ArrayList c;
    public boolean c0;
    public final HashSet d;
    public q49 d0;
    public final HashSet e;
    public q49 e0;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public is1 w;
    public go7 x;
    public nk3 y;

    public qo7() {
        super(null);
        byte b = 0;
        byte b2 = 2;
        this.b = new oo7[]{new oo7(), new oo7(), new oo7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.Q = "";
        boolean z = ye7.f1().getBoolean("news_expanded", false);
        this.T = z;
        float f = z ? 1.0f : 0.0f;
        this.U = new po7(this, f, f);
        this.V = new HashMap();
        this.W = new HashMap();
        this.X = new ko7[3];
        this.Y = new gb4[3];
        this.Z = new bo7(this, b2);
        this.a0 = new qb4(new et3((byte) 23), new bb4(hb4.i(this.currentAccount), b));
    }

    public static String C0(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(s67.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void J0(oo7 oo7Var) {
        no7 no7Var = oo7Var.f;
        if (no7Var != null) {
            no7Var.g3.O(true);
        }
    }

    public static void f0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(r53.h).withEndAction(z ? null : new c97(viewGroup, (byte) 10)).start();
    }

    public static void g0(oo7 oo7Var, List list, ib4 ib4Var) {
        HashMap hashMap = oo7Var.d;
        if (ib4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(C0(message))) {
                    hashMap.put(C0(message), ib4Var);
                }
            }
        }
    }

    public static void i0(no7 no7Var) {
        if (no7Var == null) {
            return;
        }
        no7Var.getViewTreeObserver().addOnPreDrawListener(new gb(no7Var, (byte) 7));
        no7Var.invalidate();
    }

    public static String z0(int i, s67 s67Var) {
        return i + "_" + s67.B0(s67Var.k) + "_" + s67Var.e1();
    }

    public final String A0(s67 s67Var) {
        String K = de2.K(getMessagesController().N0(Long.valueOf(-s67.B0(s67Var.k))), false);
        String k = b10.k(new StringBuilder("https://"), getMessagesController().N2, "/");
        if (!TextUtils.isEmpty(K)) {
            StringBuilder p = um8.p(k, K, "/");
            p.append(s67Var.e1());
            return p.toString();
        }
        StringBuilder l = b10.l(k, "c/");
        l.append(-s67.B0(s67Var.k));
        l.append("/");
        l.append(s67Var.e1());
        return l.toString();
    }

    public final void B0(zv1 zv1Var, int i, s67 s67Var) {
        kb4 n0 = n0(i, s67Var, "open_post", null);
        ib4 ib4Var = n0.f;
        if (ib4Var != null) {
            zv1Var.zb = new tz0(ib4Var, new int[]{n0.d}, s67Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        zv1Var.Ab = n0;
    }

    public final void D0(kb4 kb4Var) {
        this.a0.b();
        String i = hb4.i(this.currentAccount);
        if (i != null) {
            hb4.e.postRunnable(new ab4(i, kb4Var, (byte) 0));
        }
    }

    public final void E0() {
        if (this.f) {
            return;
        }
        HashSet hashSet = this.d;
        if (hashSet.isEmpty() || hashSet.equals(this.e)) {
            return;
        }
        this.f = true;
        K0(true);
        TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
        tL_feed_setInterestCategories.category_ids.addAll(hashSet);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new un7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
    }

    @Override // el6
    public final void F() {
        boolean z = this.N;
        oo7[] oo7VarArr = this.b;
        if (z) {
            i0(oo7VarArr[2].f);
            return;
        }
        is1 is1Var = this.w;
        if (is1Var != null) {
            i0(oo7VarArr[is1Var.getCurrentPosition()].f);
        }
    }

    public final void F0(String str) {
        if (str.equals(this.Q)) {
            return;
        }
        this.Q = str;
        oo7[] oo7VarArr = this.b;
        oo7 oo7Var = oo7VarArr[2];
        bo7 bo7Var = this.R;
        if (bo7Var != null) {
            hm.r(bo7Var);
        }
        this.R = null;
        oo7Var.a.clear();
        oo7Var.b.clear();
        oo7Var.c.clear();
        oo7Var.d.clear();
        oo7Var.e.clear();
        oo7Var.i = null;
        byte b = 0;
        oo7Var.l = false;
        oo7Var.n = false;
        oo7Var.m = false;
        oo7Var.o = false;
        J0(oo7Var);
        boolean z = this.M && !TextUtils.isEmpty(this.Q);
        if (this.N != z) {
            this.N = z;
            no7 no7Var = oo7VarArr[2].f;
            f0(this.w, !z);
            f0(no7Var, z);
            if (z) {
                no7Var.x0(0);
            }
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        bo7 bo7Var2 = new bo7(this, b);
        this.R = bo7Var2;
        hm.d3(bo7Var2, 500L);
    }

    public final float G0(int i) {
        no7 no7Var;
        View m;
        int L = hm.L(48.0f);
        if (i < 0 || i >= 2 || (no7Var = this.b[i].f) == null || no7Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (no7Var.f3.K0() > 0 || (m = no7Var.f3.m(0)) == null) ? L : Math.max(0, Math.min(L, no7Var.getPaddingTop() - m.getTop()));
    }

    public final void H0(int i, s67 s67Var, boolean z) {
        D0(n0(i, s67Var, z ? "feed.likePost" : "feed.dislikePost", null));
        if (z) {
            d41.b0(this).M(getParentActivity().getResources().getDrawable(R.drawable.msg_rate_up).mutate(), nd6.M0(2131747958, null)).j();
        } else {
            hm.d3(new kf7((Object) this, (Object) this.b[i], (Object) s67Var, (byte) 11), 420L);
            d41.b0(this).M(getParentActivity().getResources().getDrawable(R.drawable.msg_rate_down).mutate(), nd6.M0(2131747953, null)).j();
        }
    }

    public final void I0(boolean z) {
        if (this.M == z) {
            return;
        }
        this.M = z;
        if (!z) {
            F0("");
        }
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new ah4(this, (byte) 28));
        this.F.setDuration(350L);
        this.F.setInterpolator(r53.h);
        this.F.start();
    }

    public final void K0(boolean z) {
        int q0;
        boolean s0 = s0();
        if (this.H != null) {
            Boolean bool = this.J;
            if (bool == null || bool.booleanValue() != s0) {
                this.J = Boolean.valueOf(s0);
                this.H.animate().cancel();
                xt8 xt8Var = this.H;
                if (!z) {
                    xt8Var.setAlpha(s0 ? 1.0f : 0.0f);
                    this.H.setScaleX(s0 ? 1.0f : 0.7f);
                    this.H.setScaleY(s0 ? 1.0f : 0.7f);
                    this.H.setTranslationY(s0 ? 0.0f : hm.L(10.0f));
                    this.H.setVisibility(s0 ? 0 : 8);
                } else if (s0) {
                    if (xt8Var.getVisibility() != 0) {
                        this.H.setAlpha(0.0f);
                        this.H.setScaleX(0.7f);
                        this.H.setScaleY(0.7f);
                        this.H.setTranslationY(hm.L(10.0f));
                    }
                    this.H.setVisibility(0);
                    this.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(r53.h).withEndAction(null).start();
                } else {
                    xt8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(hm.L(10.0f)).setDuration(320L).setInterpolator(r53.h).withEndAction(new bo7(this, (byte) 3)).start();
                }
            }
            this.H.setEnabled(!this.f);
            this.I.setLoading(this.f);
            c61 c61Var = this.I;
            HashSet hashSet = this.d;
            c61Var.c(hashSet.size(), z);
            this.H.setContentDescription(nd6.M0(2131747951, null) + ", " + hashSet.size());
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.H.getLayoutParams();
            layoutParams.bottomMargin = hm.L(72.0f) + this.G;
            this.H.setLayoutParams(layoutParams);
        }
        int i = 0;
        while (true) {
            oo7[] oo7VarArr = this.b;
            if (i >= oo7VarArr.length) {
                return;
            }
            oo7 oo7Var = oo7VarArr[i];
            if (oo7Var.f != null && oo7Var.f.getPaddingBottom() != (q0 = q0(i))) {
                no7 no7Var = oo7Var.f;
                no7Var.setPadding(0, no7Var.getPaddingTop(), 0, q0);
                ViewGroup viewGroup = oo7Var.i;
                if (viewGroup != null) {
                    viewGroup.requestLayout();
                }
            }
            i++;
        }
    }

    public final void L0(boolean z) {
        moa moaVar = this.L;
        if (moaVar != null) {
            moaVar.setContentDescription(nd6.M0(this.T ? 2131747964 : 2131747961, null));
            t49 iconView = this.L.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.d0 == null) {
                q49 q49Var = new q49(R.raw.media_shrink, hm.L(24.0f), hm.L(24.0f));
                q49Var.M(iconView);
                q49Var.E(true);
                q49Var.h = true;
                q49Var.F(0);
                this.d0 = q49Var;
                q49 q49Var2 = new q49(R.raw.media_enlarge, hm.L(24.0f), hm.L(24.0f));
                q49Var2.M(iconView);
                q49Var2.E(true);
                q49Var2.h = true;
                q49Var2.F(0);
                this.e0 = q49Var2;
            }
            q49 q49Var3 = this.T ? this.e0 : this.d0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                q49Var3.stop();
                q49Var3.I(q49Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(q49Var3);
            } else {
                this.d0.H(0);
                this.e0.H(0);
                iconView.setImageDrawable(q49Var3);
                q49Var3.start();
            }
        }
    }

    public final void M0(int i) {
        oo7 oo7Var;
        String str;
        oo7 oo7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        no7 no7Var = oo7Var2.f;
        int i2 = 0;
        while (no7Var != null && i2 < no7Var.getChildCount()) {
            View childAt = no7Var.getChildAt(i2);
            if (childAt instanceof ya4) {
                ya4 ya4Var = (ya4) childAt;
                if (ya4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    s67 message = ya4Var.getMessage();
                    float y = childAt.getY() + no7Var.getTranslationY();
                    ib4 ib4Var = (ib4) oo7Var2.d.get(C0(message.k));
                    long B0 = s67.B0(message.k);
                    Integer num = (Integer) oo7Var2.e.get(C0(message.k));
                    int intValue = num != null ? num.intValue() : message.e1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = no7Var.getPaddingTop();
                    oo7Var = oo7Var2;
                    float height2 = no7Var.getHeight() - Math.max(no7Var.getPaddingBottom(), this.O);
                    if (ib4Var == null) {
                        ib4Var = f0;
                    }
                    s67 message2 = ya4Var.getMessage();
                    if (t0(i, message2)) {
                        po7 po7Var = (po7) this.W.get(z0(i, message2));
                        str = (!ya4Var.L || ya4Var.a0 <= ya4Var.b0 || (po7Var != null && po7Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    jb4 a = ioe.a(B0, intValue, j, y, height, paddingTop, height2, new ib4(ib4Var.a, ib4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    oo7Var2 = oo7Var;
                }
            }
            oo7Var = oo7Var2;
            i2++;
            oo7Var2 = oo7Var;
        }
        this.Y[i].a.d(arrayList);
    }

    public final void N0() {
        is1 is1Var;
        if (this.y == null || (is1Var = this.w) == null) {
            return;
        }
        int currentPosition = is1Var.getCurrentPosition();
        float positionAnimated = this.w.getPositionAnimated();
        float f = currentPosition;
        float R1 = hm.R1(G0(currentPosition), G0(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float L = hm.L(48.0f);
        float p0 = (p0() - hm.L(9.0f)) - R1;
        float r0 = r0();
        this.y.setTranslationY(hm.R1(p0, r0, this.E));
        this.w.setTranslationY((r0 - p0) * this.E);
        float R12 = hm.R1(1.0f - (R1 / L), 1.0f, this.E);
        this.y.setAlpha(R12);
        this.y.setVisibility(R12 > 0.0f ? 0 : 4);
        this.y.setBlurredBackgroundVisibility(this.E);
        this.y.setTranslationZ(this.E > 0.0f ? hm.L(1.0f) : 0.0f);
        float f2 = 1.0f - this.E;
        go7 go7Var = this.x;
        if (go7Var != null) {
            go7Var.setAlpha(f2);
        }
        loa loaVar = this.S;
        if (loaVar != null) {
            loaVar.setAlpha(f2);
            this.S.setVisibility(f2 > 0.0f ? 0 : 4);
            this.simpleActionBar.setMenuPillAlpha(f2);
        }
    }

    @Override // q4d
    public final void P() {
        int i = this.P;
        if (this.O == i) {
            return;
        }
        this.O = i;
        K0(false);
    }

    @Override // q4d
    public final View R() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, el6
    public final boolean W(MotionEvent motionEvent, boolean z) {
        if (u0(z)) {
            return false;
        }
        if (!this.N) {
            is1 is1Var = this.w;
            if (is1Var == null || is1Var.s()) {
                return false;
            }
            this.simpleActionBar.getLocationOnScreen(new int[2]);
            if (motionEvent.getRawY() >= this.simpleActionBar.getHeight() + r0[1]) {
                if (this.w.canScrollHorizontally(z ? 1 : -1)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.N = false;
        this.M = false;
        this.Q = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new tn5(this, (byte) 12));
        loa v = this.simpleActionBar.v();
        this.S = v;
        byte b = 1;
        this.L = v.a(1, this.T ? R.drawable.news_compact : R.drawable.news_expanded);
        L0(false);
        a46 a46Var = new a46((byte) 5, context, this);
        lh6 lh6Var = new lh6(this, (byte) 21);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(a46Var, lh6Var);
        int i = brb.d6;
        asb.h(i, getResourceProvider(), a46Var);
        this.fragmentView = a46Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        byte b2 = 4;
        is1 is1Var = new is1(b2, context, this);
        this.w = is1Var;
        is1Var.setAllowDisallowInterceptTouch(false);
        this.w.setAdapter(new bo0((byte) 3, context, this));
        a46Var.addView(this.w, dve.e(-1, -1, op7.D1));
        oo7[] oo7VarArr = this.b;
        oo7VarArr[2].f = m0(context, 2);
        oo7VarArr[2].f.setAlpha(0.0f);
        oo7VarArr[2].f.setVisibility(8);
        a46Var.addView(oo7VarArr[2].f, dve.c(-1.0f, -1));
        fh0 baseSimpleGlass = getBaseSimpleGlass();
        is1 is1Var2 = this.w;
        eoa eoaVar = this.simpleActionBar;
        wqb wqbVar = this.resourceProvider;
        baseSimpleGlass.m = a46Var;
        baseSimpleGlass.n = is1Var2;
        baseSimpleGlass.a.c(is1Var2);
        baseSimpleGlass.j(a46Var, eoaVar, wqbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(swd.n(this.resourceProvider));
        getBaseSimpleGlass().o = new eh0(this, a46Var, (byte) 7);
        getBaseSimpleGlass().n = null;
        ho7 ho7Var = new ho7(this, context);
        this.K = ho7Var;
        ho7Var.setImportantForAccessibility(2);
        a46Var.addView(this.K, a46Var.indexOfChild(this.simpleActionBar), dve.e(-1, 0, 48));
        nk3 nk3Var = new nk3(context, this.resourceProvider, b);
        nk3Var.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
        nk3Var.setPivotX(0.0f);
        nk3Var.setPivotY(0.0f);
        String M0 = nd6.M0(2131745532, null);
        l7 l7Var = nk3Var.r;
        l7Var.setHint(M0);
        l7Var.setContentDescription(nd6.M0(2131745532, null));
        jm0 c = getBaseSimpleGlass().c.c(nk3Var, null, false);
        c.q(swd.n(this.resourceProvider));
        nk3Var.setupBlurredBackground(c);
        nk3Var.setBlurredBackgroundVisibility(0.0f);
        l7Var.setOnFocusChangeListener(new ut0(this, (byte) 15));
        nk3Var.setCloseButtonOnClickListener(new bo7(this, b2));
        nk3Var.setCloseButtonHideDuration(80L);
        l7Var.addTextChangedListener(new ti6(this, b2));
        this.y = nk3Var;
        a46Var.addView(nk3Var, a46Var.indexOfChild(this.K), dve.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        go7 go7Var = new go7(context, this.resourceProvider);
        jm0 c2 = getBaseSimpleGlass().c.c(go7Var, null, false);
        c2.q(swd.r(this.resourceProvider));
        c2.s(hm.L(18.0f));
        c2.r(hm.L(6.666f));
        go7Var.setBlurredBackground(c2);
        go7Var.setPadding(0, hm.L(7.0f), 0, hm.L(7.0f));
        go7Var.setDelegate(new tk3((Object) this, (byte) 23));
        go7Var.a(0, 0, nd6.M0(2131747960, null));
        go7Var.a(1, 1, nd6.M0(2131754355, null));
        go7Var.G.setItemAnimator(null);
        go7Var.J.f();
        go7Var.j(1.0f, 0);
        this.x = go7Var;
        this.simpleActionBar.addView(go7Var, dve.e(-2, -2, 1));
        h15 h15Var = new h15();
        this.a = h15Var;
        h15Var.a(getThemedColor(i));
        lm0 lm0Var = new lm0(h15Var, h15Var, h15Var);
        xt8 xt8Var = new xt8(context);
        this.H = xt8Var;
        jm0 c3 = lm0Var.c(xt8Var, new cm0(i, this.resourceProvider), false);
        c3.r(hm.L(8.0f));
        c3.s(hm.L(22.0f));
        this.H.setBackground(c3);
        s1f.b(this.H, 0.02f, 1.2f);
        c61 c61Var = new c61(this.resourceProvider, context, true);
        this.I = c61Var;
        c61Var.setUseWrapContent(true);
        this.I.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        this.I.setRoundRadius(19);
        this.I.i(nd6.M0(2131747951, null), false, true);
        this.I.setShowZero(true);
        this.I.setStateListAnimator(null);
        this.H.addView(this.I, dve.e(-2, -1, 17));
        this.H.setOnClickListener(new b97(this, b));
        a46Var.addView(this.H, dve.e(-2, 60, 81));
        K0(false);
        v0();
        setBulletinDelegate(new s20(this, (byte) 13));
        return a46Var;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.Q) {
            w0(1, true);
            return;
        }
        if (i == 1) {
            long longValue = ((Long) objArr[0]).longValue();
            if (((Boolean) objArr[2]).booleanValue() || ((Integer) objArr[3]).intValue() != 0 || longValue >= 0) {
                return;
            }
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-longValue));
            if (!de2.V(N0) || de2.r0(N0)) {
                return;
            }
            oo7 oo7Var = this.b[1];
            if (oo7Var.l) {
                if (oo7Var.k && oo7Var.p) {
                    return;
                }
                ArrayList arrayList = (ArrayList) objArr[1];
                no7 no7Var = oo7Var.f;
                boolean z = (no7Var == null || no7Var.canScrollVertically(-1)) ? false : true;
                int size = arrayList.size();
                int i3 = 0;
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    TLRPC.Message message = ((s67) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && e0(oo7Var, message, 0)) {
                        i3++;
                    }
                }
                if (i3 > 0) {
                    J0(oo7Var);
                    if (z) {
                        oo7Var.f.x0(0);
                    }
                }
            }
        }
    }

    public final boolean e0(oo7 oo7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = s67.B0(message) + ":" + message.id;
            HashSet hashSet = oo7Var.b;
            ArrayList arrayList = oo7Var.a;
            if (hashSet.add(str)) {
                s67 s67Var = new s67(this.currentAccount, message, false, false);
                if (oo7Var == this.b[2]) {
                    s67Var.J5(this.Q, true);
                }
                HashMap hashMap = oo7Var.e;
                String C0 = C0(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(C0);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(C0, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = s67.B0(s67Var.k);
                    long j = s67Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = oo7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof s67) {
                            s67 s67Var2 = (s67) obj;
                            TLRPC.Message message2 = s67Var2.k;
                            if (message2.grouped_id == j && s67.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(s67Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = te4.t(s67Var2);
                                }
                                arrayList2.add(s67Var);
                                Collections.sort(arrayList2, new cb6((byte) 29));
                                if (!TextUtils.isEmpty(s67Var2.k.message) || TextUtils.isEmpty(s67Var.k.message)) {
                                    s67Var = s67Var2;
                                } else {
                                    identityHashMap.remove(s67Var2);
                                    arrayList.set(i2, s67Var);
                                }
                                identityHashMap.put(s67Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(s67Var);
                    return true;
                }
                arrayList.add(i, s67Var);
                return true;
            }
        }
        return false;
    }

    public final void h0(kb4 kb4Var, boolean z, String str) {
        this.a0.a(kb4Var, z, PhotoViewer.C0() && PhotoViewer.r0().V0());
        hb4.c(this.currentAccount, kb4Var, str);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // el6
    public final k15 j() {
        return getBaseSimpleGlass().c();
    }

    public final void j0() {
        nk3 nk3Var = this.y;
        if (nk3Var == null || !this.M) {
            return;
        }
        nk3Var.post(new c97(nk3Var, (byte) 11));
        this.y.r.getText().clear();
        hm.t1(this.y.r);
        this.y.r.clearFocus();
        this.y.setCloseButtonVisible(false);
        I0(false);
    }

    public final FrameLayout k0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(hm.L(24.0f), hm.L(24.0f), hm.L(24.0f), hm.L(24.0f));
        frameLayout.addView(linearLayout, dve.e(-1, -2, 17));
        df0 df0Var = new df0(context);
        linearLayout.addView(df0Var, dve.r(op7.N1, op7.N1, 1));
        iu6.d0(this.currentAccount).f2(df0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(i == 1 ? 2131747966 : i == 2 ? 2131747967 : 2131747968, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(hm.o());
        asb.X(textView, brb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = um8.m(linearLayout, textView, dve.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        m.setText(nd6.M0(i == 1 ? 2131747969 : i == 2 ? 2131747970 : 2131747971, null));
        m.setTextSize(14.0f);
        asb.X(m, brb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, dve.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final zh2 l0(Context context) {
        t49 t49Var = new t49(context);
        t49Var.f(R.raw.utyan_empty, op7.N1, op7.N1, null);
        t49Var.d();
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(2131745496, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(hm.o());
        asb.X(textView, brb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(nd6.M0(2131745503, null));
        textView2.setTextSize(14.0f);
        asb.X(textView2, brb.y6, getResourceProvider());
        textView2.setGravity(17);
        zh2 zh2Var = new zh2(context, textView, textView2, t49Var);
        zh2Var.setOrientation(1);
        zh2Var.setGravity(17);
        zh2Var.setPadding(hm.L(24.0f), hm.L(12.0f), hm.L(24.0f), hm.L(12.0f));
        zh2Var.addView(t49Var, dve.t(op7.N1, op7.N1, 1, 0, 0, 0, 16));
        zh2Var.addView(textView, dve.o(-1, -2));
        zh2Var.addView(textView2, dve.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return zh2Var;
    }

    public final no7 m0(Context context, int i) {
        oo7 oo7Var = this.b[i];
        no7 no7Var = new no7(this, context, i, new f((Object) this, i, (Object) oo7Var, (Object) context, (byte) 7), new cg((Object) this, i, (Object) oo7Var, (byte) 10), new wh((Object) this, i, (byte) 16));
        no7Var.setClipToPadding(false);
        no7Var.setPadding(0, p0(), 0, q0(i));
        no7Var.j(new io7(this, i, no7Var, oo7Var));
        return no7Var;
    }

    public final kb4 n0(int i, s67 s67Var, String str, String str2) {
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-s67.B0(s67Var.k)));
        long B0 = s67.B0(s67Var.k);
        long j = (N0 == null || N0.min) ? 0L : N0.access_hash;
        oo7[] oo7VarArr = this.b;
        Integer num = (Integer) oo7VarArr[i].e.get(C0(s67Var.k));
        return new kb4(B0, j, num != null ? num.intValue() : s67Var.e1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (ib4) oo7VarArr[i].d.get(C0(s67Var.k)), hb4.g(this.currentAccount), Utilities.b.nextLong());
    }

    @Override // q4d
    public final void o(t5d t5dVar) {
        int i = t5dVar.a.f(8).d;
        if (this.O == i) {
            return;
        }
        this.O = i;
        K0(false);
    }

    public final void o0(int i, s67 s67Var, ArrayList arrayList) {
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-s67.B0(s67Var.k)));
        dha dhaVar = new dha(getParentActivity(), arrayList, null, de2.V(N0), TextUtils.isEmpty(de2.K(N0, false)) ? null : A0(s67Var), false, this.resourceProvider);
        dhaVar.n2 = new kq((Object) this, i, (Object) s67Var, (byte) 11);
        showDialog(dhaVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.M) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        j0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, op7.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        while (true) {
            gb4[] gb4VarArr = this.Y;
            if (i >= gb4VarArr.length) {
                break;
            }
            gb4VarArr[i] = new gb4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        hm.d3(this.Z, 100L);
        String i2 = hb4.i(this.currentAccount);
        if (i2 != null) {
            hb4.e.postRunnable(new wv2(i2, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.h = true;
        hm.r(this.Z);
        qb4 qb4Var = this.a0;
        qb4Var.e &= qb4Var.d;
        qb4Var.b();
        for (gb4 gb4Var : this.Y) {
            gb4Var.a.b(false);
            gb4Var.a();
        }
        qsa qsaVar = this.U.c;
        if (qsaVar != null) {
            qsaVar.d();
        }
        Iterator it = this.V.values().iterator();
        while (it.hasNext()) {
            qsa qsaVar2 = ((po7) it.next()).c;
            if (qsaVar2 != null) {
                qsaVar2.d();
            }
        }
        Iterator it2 = this.W.values().iterator();
        while (it2.hasNext()) {
            qsa qsaVar3 = ((po7) it2.next()).c;
            if (qsaVar3 != null) {
                qsaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        bo7 bo7Var = this.R;
        if (bo7Var != null) {
            hm.r(bo7Var);
        }
        getNotificationCenter().n(this, op7.Q);
        getNotificationCenter().n(this, 1);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (oo7 oo7Var : this.b) {
            do7 do7Var = oo7Var.t;
            if (do7Var != null) {
                hm.r(do7Var);
                oo7Var.t.run();
            }
            oo7Var.f = null;
            oo7Var.g = null;
            oo7Var.h = null;
            oo7Var.i = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            h15 h15Var = this.a;
            if (h15Var != null) {
                h15Var.a(getThemedColor(brb.d6));
            }
            nk3 nk3Var = this.y;
            if (nk3Var != null) {
                nk3Var.updateColors();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final int p0() {
        eoa eoaVar = this.simpleActionBar;
        if (eoaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (eoaVar.getOccupyStatusBar() ? hm.m : 0);
    }

    public final int q0(int i) {
        int L = hm.L((s0() ? 60 : 0) + 72) + this.G;
        return i == 2 ? Math.max(L, this.O) : L;
    }

    public final int r0() {
        eoa eoaVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - hm.L(48.0f)) / 2) + ((eoaVar == null || !eoaVar.getOccupyStatusBar()) ? 0 : hm.m);
    }

    public final boolean s0() {
        if (this.f) {
            return true;
        }
        HashSet hashSet = this.d;
        return (hashSet.isEmpty() || hashSet.equals(this.e)) ? false : true;
    }

    public final boolean t0(int i, s67 s67Var) {
        po7 po7Var = (po7) this.V.get(z0(i, s67Var));
        return (po7Var != null ? po7Var.b : this.U.b) > 0.5f;
    }

    @Override // el6
    public final void u() {
        int currentPosition;
        oo7 oo7Var;
        no7 no7Var;
        if (this.N) {
            currentPosition = 2;
        } else {
            is1 is1Var = this.w;
            currentPosition = is1Var != null ? is1Var.getCurrentPosition() : -1;
        }
        if (currentPosition < 0 || (no7Var = (oo7Var = this.b[currentPosition]).f) == null) {
            return;
        }
        if (no7Var.f3.K0() < 2) {
            oo7Var.f.A0(0);
            return;
        }
        this.X[currentPosition] = null;
        ey6 ey6Var = oo7Var.g;
        if (ey6Var == null) {
            no7 no7Var2 = oo7Var.f;
            ey6Var = new ey6(no7Var2, no7Var2.f3);
            oo7Var.g = ey6Var;
        }
        ey6Var.n(1);
        oo7Var.g.m(0, 0, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u0(boolean z) {
        no7 no7Var;
        oo7 oo7Var;
        if (nd6.a0 != z) {
            return false;
        }
        boolean z2 = this.N;
        oo7[] oo7VarArr = this.b;
        if (z2) {
            oo7Var = oo7VarArr[2];
        } else {
            is1 is1Var = this.w;
            if (is1Var == null) {
                no7Var = null;
                if (um8.A(no7Var)) {
                    return false;
                }
                return no7Var.t3 || no7Var.u3;
            }
            oo7Var = oo7VarArr[is1Var.getCurrentPosition()];
        }
        no7Var = oo7Var.f;
        if (um8.A(no7Var)) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new co7(this, (byte) 0)), this.classGuid);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w0(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        za4 za4Var;
        oo7 oo7Var = this.b[i];
        if (this.h) {
            return;
        }
        if (oo7Var.k) {
            oo7Var.o |= z;
            return;
        }
        if (z || !oo7Var.m) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.Q)) {
                    return;
                }
                if (!z && (this.R != null || !oo7Var.l)) {
                    return;
                }
            }
            String str = this.Q;
            oo7Var.p = z;
            oo7Var.q = z;
            if (z && (za4Var = oo7Var.h) != null) {
                za4Var.setRefreshing(true);
            }
            oo7Var.k = true;
            oo7Var.n = false;
            J0(oo7Var);
            if (i == 0 || i == 2) {
                TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                tL_feed_getForYou2.limit = 30;
                if (i == 2) {
                    tL_feed_getForYou2.query = str;
                }
                tL_feed_getForYou = tL_feed_getForYou2;
            } else {
                TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                tL_feed_getFeed.limit = 30;
                tL_feed_getFeed.offset_position = z ? null : oo7Var.r;
                tL_feed_getForYou = tL_feed_getFeed;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new uc7(this, oo7Var, i, str, z)), this.classGuid);
        }
    }

    public final void x0(oo7 oo7Var) {
        no7 no7Var;
        int i;
        int i2;
        int i3;
        if (this.h || (no7Var = oo7Var.f) == null) {
            return;
        }
        int K0 = no7Var.f3.K0();
        int M0 = oo7Var.f.f3.M0();
        if (K0 >= 0) {
            TLRPC.Message message = null;
            while (K0 <= M0) {
                ebc G = oo7Var.f.g3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof s67) {
                        TLRPC.Message message2 = ((s67) obj).k;
                        if (message == null || (i2 = message2.date) > (i3 = message.date) || (i2 == i3 && message2.id > message.id)) {
                            message = message2;
                        }
                    }
                }
                K0++;
            }
            if (message != null) {
                TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                int i4 = message.date;
                feedPosition.date = i4;
                feedPosition.peer = message.peer_id;
                int i5 = message.id;
                feedPosition.id = i5;
                TL_feed.FeedPosition feedPosition2 = oo7Var.s;
                if (feedPosition2 == null || i4 > (i = feedPosition2.date) || (i4 == i && i5 > feedPosition2.id)) {
                    oo7Var.s = feedPosition;
                    do7 do7Var = oo7Var.t;
                    if (do7Var != null) {
                        hm.r(do7Var);
                    }
                    do7 do7Var2 = new do7(this, oo7Var, (byte) 1);
                    oo7Var.t = do7Var2;
                    hm.d3(do7Var2, 500L);
                }
            }
        }
    }

    public final void y0() {
        View m;
        int round;
        int i = 0;
        while (true) {
            oo7[] oo7VarArr = this.b;
            if (i >= oo7VarArr.length) {
                return;
            }
            no7 no7Var = oo7VarArr[i].f;
            if (no7Var != null) {
                for (int i2 = 0; i2 < no7Var.getChildCount(); i2++) {
                    View childAt = no7Var.getChildAt(i2);
                    if (childAt instanceof ya4) {
                        ((ya4) childAt).p();
                    }
                }
                ko7 ko7Var = this.X[i];
                no7 no7Var2 = oo7VarArr[i].f;
                if (ko7Var != null && no7Var2 != null && (m = no7Var2.f3.m(ko7Var.a)) != null) {
                    po7 po7Var = ko7Var.d;
                    if (po7Var != null) {
                        float f = po7Var.b;
                        float f2 = ko7Var.f;
                        float max = f != f2 ? Math.max(0.0f, Math.min(1.0f, (po7Var.a - f2) / (f - f2))) : 1.0f;
                        int i3 = ko7Var.e;
                        round = Math.round(hm.U1(max, i3, Math.max(0, i3)));
                    } else {
                        round = Math.round((ko7Var.b + ko7Var.c) - ((m instanceof ya4 ? ((ya4) m).getMorphHeight() : m.getHeight()) / 2.0f));
                    }
                    no7Var2.f3.g1(ko7Var.a, round);
                }
            }
            i++;
        }
    }

    @Override // el6
    public final k15 z() {
        return getBaseSimpleGlass().d();
    }

    @Override // q4d
    public final void v() {
    }
}
