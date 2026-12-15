// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class j39 extends FrameLayout implements nv7 {
    public static final HashMap a0 = new HashMap();
    public byte E;
    public final LinearLayout F;
    public final TextView G;
    public final yi2 H;
    public final FrameLayout I;
    public int J;
    public s06 K;
    public SpannableStringBuilder L;
    public int M;
    public int N;
    public int O;
    public l45 P;
    public boolean Q;
    public int R;
    public final l29 S;
    public ArrayList T;
    public final on0 U;
    public int V;
    public int W;
    public final e a;
    public final int b;
    public final long c;
    public final u6b d;
    public final t6b e;
    public final yxb f;
    public final ds0 h;
    public final ctc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final o61 x;
    public final j09 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j39(e eVar, Context context, int i, long j, yxb yxbVar, tm0 tm0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.J = -1;
        lpa lpaVar = (lpa) this;
        this.S = new l29(lpaVar, (byte) 0);
        this.U = new on0(0, new p29(lpaVar), f73.h, 380L, true);
        this.W = bm.q.y;
        this.a = eVar;
        this.b = i;
        if (si3.B(j2)) {
            TLRPC.EncryptedChat a1 = lj7.s1(i).a1(Integer.valueOf((int) (4294967295L & j2)));
            if (a1 != null) {
                j2 = a1.user_id;
                this.c = j2;
            } else {
                this.c = j2;
            }
        } else {
            this.c = j2;
        }
        long j3 = j2;
        d7b.v(i, false).M(j3);
        u6b D = d7b.v(i, false).D(j3, true);
        this.d = D;
        t6b C = d7b.v(i, false).C(j3, true);
        this.e = C;
        C.g = D;
        D.o = true;
        if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
            D.g = 4;
            D.e = true;
            D.k(true);
        } else if (!D.e || D.g != 783) {
            D.g = 783;
            D.e = true;
            D.k(true);
        }
        D.a();
        this.f = yxbVar;
        ds0 ds0Var = new ds0(lpaVar, context, yxbVar, eVar, (byte) 1);
        this.h = ds0Var;
        ds0Var.setAllowDisallowInterceptTouch(true);
        ds0Var.setAdapter(new s29(lpaVar, i, yxbVar));
        addView(ds0Var, h3f.e(-1, -1, rv7.D1));
        ctc l = ds0Var.l(10, true);
        this.n = l;
        l.i(cyb.pi, cyb.A6, cyb.t6, cyb.qi, cyb.m8);
        l.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l.setClipToPadding(false);
        l.r = 12;
        l.setPreTabClick(new p29(lpaVar));
        l.setOnTabLongClick(new yg(lpaVar, eVar, i, context, yxbVar));
        addView(l, h3f.e(-1, 42, 48));
        j09 j09Var = new j09(context);
        this.y = j09Var;
        rm0 c = tm0Var.c(j09Var, new km0(cyb.X5, yxbVar), false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        j09Var.setBackground(c);
        r9f.b(j09Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = h3f.e(-1, 60, 87);
        e.bottomMargin += bm.n;
        addView(frameLayout, e);
        frameLayout.addView(j09Var, h3f.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.F = linearLayout;
        linearLayout.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = cyb.c6;
        wv9 V = cyb.V(cyb.u0(i3, yxbVar), 24, 24);
        azb M = ezb.M(i3);
        linearLayout.setBackground(V);
        ezb.j(linearLayout, V, null, M, yxbVar);
        yi2 yi2Var = new yi2(24, yxbVar, context);
        this.H = yi2Var;
        yi2Var.b(cyb.b7, cyb.d7, cyb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(yi2Var, h3f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.G = textView;
        ezb.X(textView, cyb.d5, yxbVar);
        zu2.p(14.0f, 1, 2131750206, textView, null);
        linearLayout.addView(textView, h3f.t(-2, -2, 16, 9, 0, 0, 0));
        j09Var.addView(linearLayout, h3f.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        r9f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new ue((Object) lpaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            yi2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(j3));
        boolean z = j3 < 0 || !(X1 == null || rlc.D(X1) || rlc.v(X1));
        if (!z) {
            str = null;
            i2 = 2131746310;
        } else {
            if (j3 >= 0) {
                str2 = hi6.a0(null, null, 2131746308, si3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new ip2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(hi6.M0(2131746317, null)));
                spannableStringBuilder2.setSpan(new ip2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                o61 o61Var = new o61(yxbVar, context, true);
                this.x = o61Var;
                o61Var.setUseWrapContent(true);
                o61Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                o61Var.setRoundRadius(bm.M(19.0f));
                o61Var.i(spannableStringBuilder, false, true);
                o61Var.setStateListAnimator(null);
                j09Var.addView(o61Var, h3f.e(-2, -1, 17));
                j09Var.setOnClickListener(new q29(lpaVar, z, i, (byte) 0));
                o61Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
                this.E = (byte) 60;
                addView(frameLayout2, h3f.e(-1, rv7.d3, 87));
                p();
                r();
            }
            i2 = 2131746309;
            str = null;
        }
        str2 = hi6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new ip2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(hi6.M0(2131746317, null)));
        spannableStringBuilder22.setSpan(new ip2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        o61 o61Var2 = new o61(yxbVar, context, true);
        this.x = o61Var2;
        o61Var2.setUseWrapContent(true);
        o61Var2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        o61Var2.setRoundRadius(bm.M(19.0f));
        o61Var2.i(spannableStringBuilder3, false, true);
        o61Var2.setStateListAnimator(null);
        j09Var.addView(o61Var2, h3f.e(-2, -1, 17));
        j09Var.setOnClickListener(new q29(lpaVar, z, i, (byte) 0));
        o61Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
        this.E = (byte) 60;
        addView(frameLayout2, h3f.e(-1, rv7.d3, 87));
        p();
        r();
    }

    private ArrayList<Integer> getCollectionIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList d = this.e.d();
        int size = d.size();
        int i = 0;
        while (i < size) {
            Object obj = d.get(i);
            i++;
            arrayList.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
        }
        return arrayList;
    }

    public static void l(c8 c8Var, final u6b u6bVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() { // from class: m29
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                u6b u6bVar2 = u6b.this;
                u6bVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(u6bVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = u6bVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    u6bVar2.g = i4;
                    u6bVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: n29
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                u6b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        u6b u6bVar;
        f39 currentPage = getCurrentPage();
        if (currentPage == null || (u6bVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = u6bVar.d;
        new fba(this.a, this.c, i, new u71((Object) this, i, (Object) currentPage, (byte) 3)).show();
    }

    public final boolean b() {
        t6b t6bVar = this.e;
        return t6bVar.h() && t6bVar.d().size() < lj7.s1(this.b).n4.B.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == dlc.h(i).e() : bf2.w(5, lj7.s1(i).M0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.J3;
        LinearLayout linearLayout = this.F;
        o61 o61Var = this.x;
        long j = this.c;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                o61Var.setVisibility(d() ? 8 : 0);
                linearLayout.setVisibility(d() ? 0 : 8);
                this.E = (byte) 60;
                Boolean bool = this.d.h;
                if (bool != null) {
                    this.H.a(bool.booleanValue(), true);
                    return;
                }
                return;
            }
            return;
        }
        if (i == rv7.K3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                r();
                return;
            }
            return;
        }
        if (i == 2) {
            o61Var.setVisibility(d() ? 8 : 0);
            linearLayout.setVisibility(d() ? 0 : 8);
            this.E = (byte) 60;
            setVisibleHeight(this.W);
        }
    }

    public final void e() {
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        if (this.R > 0) {
            ArrayList d = this.e.d();
            int i = 0;
            while (true) {
                if (i >= d.size()) {
                    i = -1;
                    tL_starGiftCollection = null;
                    break;
                } else {
                    if (((TL_stars.TL_starGiftCollection) d.get(i)).collection_id == this.R) {
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i < 0 || tL_starGiftCollection == null) {
                return;
            }
            this.R = 0;
            this.n.f(tL_starGiftCollection.collection_id, i + 1);
        }
    }

    public final void f(boolean z) {
        ds0 ds0Var = this.h;
        if (ds0Var == null || this.n == null) {
            return;
        }
        ds0Var.m(z);
        e();
    }

    public final boolean g() {
        ArrayList arrayList;
        u6b u6bVar;
        f39 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (u6bVar = currentPage.e) == null || !u6bVar.l(currentPage.I)) {
            return (!this.Q || (arrayList = this.T) == null || arrayList.equals(getCollectionIds())) ? false : true;
        }
        return true;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - d37.x(this.E, Math.max(bm.M(240.0f), this.W) + (-r0.getTop()), 1);
        if (this.W < bm.M(240.0f)) {
            translationY += Math.min(bm.M(240.0f) - this.W, bm.M(this.E));
        }
        return (int) (bm.M(this.E) - translationY);
    }

    public u6b getCurrentList() {
        f39 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public dg9 getCurrentListView() {
        f39 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public f39 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (f39) currentView;
    }

    public int getGiftsCount() {
        int i;
        u6b u6bVar;
        int i2;
        f39 currentPage = getCurrentPage();
        u6b u6bVar2 = this.d;
        if (currentPage == null || (u6bVar = currentPage.e) == u6bVar2) {
            if (u6bVar2 != null && (i = u6bVar2.n) > 0) {
                return i;
            }
        } else if (u6bVar != null && (i2 = u6bVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            TLRPC.UserFull Y1 = lj7.s1(i3).Y1(j);
            if (Y1 != null) {
                return Y1.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull N0 = lj7.s1(i3).N0(-j);
        if (N0 != null) {
            return N0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        u6b u6bVar = this.d;
        if (u6bVar != null && !u6bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < u6bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) u6bVar.l.get(i2)).gift.getDocument();
                if (document != null && hashSet.add(Long.valueOf(document.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(document.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        ds0 ds0Var = this.h;
        float f = 0.0f;
        if (ds0Var.getViewPages() != null) {
            for (View view : ds0Var.getViewPages()) {
                if (view instanceof f39) {
                    f = (((f39) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        ctc ctcVar = this.n;
        if (ctcVar != null) {
            return ctcVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.Q) {
            return true;
        }
        f39 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public final void i(xmc xmcVar, String str) {
        l06 l06Var;
        s06 s06Var = this.K;
        if (s06Var != null && (l06Var = s06Var.m) != null) {
            l06Var.setSoftInputMode(48);
        }
        dk.O(getContext(), this.a, hi6.M0(str != null ? 2131750164 : 2131750044, null), str != null ? null : hi6.M0(2131750045, null), hi6.M0(2131750046, null), str, 12, hi6.M0(str != null ? 2131751294 : 2131751712, null), this.f, new z72(xmcVar, (byte) 2));
    }

    public final void j() {
        f39 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(tm0 tm0Var, qz8 qz8Var) {
        j09 j09Var = this.y;
        if (j09Var == null) {
            return;
        }
        rm0 c = tm0Var.c(j09Var, qz8Var, false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        j09Var.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.Q != z) {
            ctc ctcVar = this.n;
            if (z) {
                this.T = getCollectionIds();
            } else if (!z2 && (arrayList = this.T) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.T;
                t6b t6bVar = this.e;
                t6bVar.l(arrayList3);
                f(false);
                f39 currentPage = getCurrentPage();
                if (currentPage != null) {
                    int f = currentPage.d ? t6bVar.f(currentPage.e.d) + 1 : 0;
                    ctcVar.g(0.0f, f, f);
                }
            }
            this.Q = z;
            boolean h = h();
            qsa qsaVar = ((lpa) this).b0;
            qsaVar.setReorderSaveShown(h);
            qsaVar.L1(true);
            qsaVar.U0();
            ctcVar.setReordering(z);
            if (z) {
                return;
            }
            l29 l29Var = this.S;
            bm.r(l29Var);
            if (z2 && ((arrayList2 = this.T) == null || !arrayList2.equals(getCollectionIds()))) {
                bm.f3(l29Var);
            }
            this.T = null;
        }
    }

    public final boolean n(int i) {
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            t6b t6bVar = this.e;
            if (i2 < t6bVar.d().size()) {
                u6b e = (i2 < 0 || i2 >= t6bVar.d().size()) ? null : t6bVar.e(((TL_stars.TL_starGiftCollection) t6bVar.d().get(i2)).collection_id);
                if (e != null) {
                    return e.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void o() {
        float nextPositionAlpha;
        i31 i31Var;
        ds0 ds0Var = this.h;
        if (ds0Var != null) {
            if (ds0Var.getCurrentPosition() == ds0Var.getNextPosition()) {
                nextPositionAlpha = n(ds0Var.getCurrentPosition()) ? 1.0f : 0.0f;
            } else {
                nextPositionAlpha = (ds0Var.getNextPositionAlpha() * (n(ds0Var.getNextPosition()) ? 1.0f : 0.0f)) + (ds0Var.getCurrentPositionAlpha() * (n(ds0Var.getCurrentPosition()) ? 1.0f : 0.0f));
            }
            FrameLayout frameLayout = this.r;
            float x = d37.x(this.E, (-frameLayout.getTop()) + this.W, 1);
            float M = ((bm.M(68.0f) + 2) * nextPositionAlpha) + x;
            boolean z = this.W > bm.M(184.0f);
            on0 on0Var = this.U;
            on0Var.a(z, true);
            float f = on0Var.e;
            float U1 = bm.U1(bm.M(60.0f) + x, (bm.M(16.0f) * nextPositionAlpha) + x, f);
            float f2 = (1.0f - nextPositionAlpha) * f;
            this.I.setTranslationY(bm.U1(bm.M(60.0f) + M, M, f) - bm.M(200.0f));
            frameLayout.setTranslationY(U1 - this.V);
            frameLayout.setAlpha(f2);
            frameLayout.setVisibility(f2 <= 0.0f ? 4 : 0);
            this.x.i((!this.e.h() || ds0Var.getPositionAnimated() < 0.5f) ? this.s : this.w, true, true);
            e41 e41Var = e41.x;
            if (e41Var == null || (i31Var = e41Var.e) == null) {
                return;
            }
            i31Var.updatePosition();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        rv7.f(i).b(this, rv7.J3);
        rv7.f(i).b(this, rv7.K3);
        rv7.f(i).b(this, 2);
        f39 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        u6b u6bVar = this.d;
        if (u6bVar != null) {
            u6bVar.o = true;
            u6bVar.a();
        }
        t6b t6bVar = this.e;
        if (t6bVar != null) {
            t6bVar.j = true;
            t6bVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        f39 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        rv7.f(i).n(this, rv7.J3);
        rv7.f(i).n(this, rv7.K3);
        rv7.f(i).n(this, 2);
        u6b u6bVar = this.d;
        if (u6bVar != null) {
            u6bVar.o = false;
        }
        t6b t6bVar = this.e;
        if (t6bVar != null) {
            t6bVar.j = false;
        }
    }

    public final void p() {
        o61 o61Var = this.x;
        o61Var.updateColors();
        int i = cyb.xi;
        yxb yxbVar = this.f;
        int g1 = ((lpa) this).b0.g1(cyb.u0(i, yxbVar));
        if (!(o61Var.getBackground() instanceof ShapeDrawable)) {
            o61Var.setBackground(cyb.Y(bm.M(19.0f), g1));
        } else if (((ShapeDrawable) o61Var.getBackground()).getPaint().getColor() != g1) {
            cyb.A1(g1, o61Var.getBackground());
            o61Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    f39 f39Var = (f39) view;
                    yxb yxbVar2 = f39Var.c;
                    if (f39Var.r != null) {
                        f39Var.w.setTextColor(cyb.u0(cyb.A6, yxbVar2));
                        f39Var.x.setTextColor(cyb.u0(cyb.xi, yxbVar2));
                    } else {
                        f39Var.F.setTextColor(cyb.u0(cyb.A6, yxbVar2));
                        f39Var.G.setTextColor(cyb.u0(cyb.s6, yxbVar2));
                        f39Var.H.updateColors();
                    }
                }
            }
        }
        this.G.setTextColor(cyb.u0(cyb.d5, yxbVar));
    }

    public final void q() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof f39) {
                f39 f39Var = (f39) view;
                za zaVar = f39Var.f;
                int paddingTop = zaVar.getPaddingTop();
                f39Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(zaVar, new r29(f39Var, paddingTop2, b));
                }
            }
        }
    }

    public final void r() {
        boolean z = !this.e.d().isEmpty() || b();
        ds0 ds0Var = this.h;
        if (ds0Var.getViewPages() != null) {
            for (View view : ds0Var.getViewPages()) {
                if (view instanceof f39) {
                    ((f39) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        ctc ctcVar = this.n;
        if (ctcVar == null) {
            return;
        }
        float min = Math.min(this.M, getTabsHeight() - bm.M(42.0f));
        float l = Utilities.l(bm.A1(min - this.M, -bm.M(42.0f), 0.0f));
        float U1 = bm.U1(0.9f, 1.0f, l);
        ctcVar.setTranslationY(min);
        ctcVar.setScaleX(U1);
        ctcVar.setScaleY(U1);
        ds0 ds0Var = this.h;
        if (ds0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : ds0Var.getViewPages()) {
                if (view instanceof f39) {
                    f += ((f39) view).J ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        ctcVar.setAlpha(m4f.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.V != i) {
            this.V = i;
            o();
        }
    }

    public void setGlassEngine(l45 l45Var) {
        this.P = l45Var;
        ds0 ds0Var = this.h;
        l45Var.c(ds0Var);
        for (View view : ds0Var.getViewPages()) {
            if (view instanceof f39) {
                l45Var.b(((f39) view).f);
            }
        }
    }

    public void setPaddingTop(int i) {
        if (this.M != i) {
            this.M = i;
            q();
            s();
            o();
        }
    }

    public void setReordering(boolean z) {
        f39 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.setReordering(z);
        }
    }

    public void setReorderingCollections(boolean z) {
        m(z, true);
    }

    public void setVisibleHeight(int i) {
        this.W = i;
        o();
        ds0 ds0Var = this.h;
        if (ds0Var != null) {
            for (View view : ds0Var.getViewPages()) {
                if (view instanceof f39) {
                    ((f39) view).setVisibleHeight(this.W);
                }
            }
        }
    }
}
