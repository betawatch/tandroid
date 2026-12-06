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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class f19 extends FrameLayout implements ut7 {
    public static final HashMap a0 = new HashMap();
    public byte E;
    public final LinearLayout F;
    public final TextView G;
    public final ii2 H;
    public final FrameLayout I;
    public int J;
    public sy5 K;
    public SpannableStringBuilder L;
    public int M;
    public int N;
    public int O;
    public t25 P;
    public boolean Q;
    public int R;
    public final h09 S;
    public ArrayList T;
    public final in0 U;
    public int V;
    public int W;
    public final e a;
    public final int b;
    public final long c;
    public final o4b d;
    public final n4b e;
    public final nvb f;
    public final xr0 h;
    public final sqc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final g61 x;
    public final gy8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f19(e eVar, Context context, int i, long j, nvb nvbVar, nm0 nm0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.J = -1;
        mna mnaVar = (mna) this;
        this.S = new h09(mnaVar, (byte) 0);
        this.U = new in0(0, new l09(mnaVar), n63.h, 380L, true);
        this.W = ul.q.y;
        this.a = eVar;
        this.b = i;
        if (ai3.B(j2)) {
            TLRPC.EncryptedChat a1 = qh7.s1(i).a1(Integer.valueOf((int) (4294967295L & j2)));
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
        x4b.v(i, false).M(j3);
        o4b D = x4b.v(i, false).D(j3, true);
        this.d = D;
        n4b C = x4b.v(i, false).C(j3, true);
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
        this.f = nvbVar;
        xr0 xr0Var = new xr0(mnaVar, context, nvbVar, eVar, (byte) 1);
        this.h = xr0Var;
        xr0Var.setAllowDisallowInterceptTouch(true);
        xr0Var.setAdapter(new o09(mnaVar, i, nvbVar));
        addView(xr0Var, n0f.e(-1, -1, yt7.D1));
        sqc k = xr0Var.k(10, true);
        this.n = k;
        k.h(svb.vi, svb.G6, svb.z6, svb.wi, svb.s8);
        k.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        k.setClipToPadding(false);
        k.r = 12;
        k.setPreTabClick(new l09(mnaVar));
        k.setOnTabLongClick(new sg(mnaVar, eVar, i, context, nvbVar));
        addView(k, n0f.e(-1, 42, 48));
        gy8 gy8Var = new gy8(context);
        this.y = gy8Var;
        lm0 c = nm0Var.c(gy8Var, new em0(svb.d6, nvbVar), false);
        c.r(ul.M(8.0f));
        c.s(ul.M(22.0f));
        gy8Var.setBackground(c);
        b7f.b(gy8Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = n0f.e(-1, 60, 87);
        e.bottomMargin += ul.n;
        addView(frameLayout, e);
        frameLayout.addView(gy8Var, n0f.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.F = linearLayout;
        linearLayout.setPadding(ul.M(12.0f), ul.M(8.0f), ul.M(12.0f), ul.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = svb.i6;
        kg0 Y = svb.Y(svb.w0(i3, nvbVar), 24, 24);
        mwb M = qwb.M(i3);
        linearLayout.setBackground(Y);
        qwb.j(linearLayout, Y, null, M, nvbVar);
        ii2 ii2Var = new ii2(24, nvbVar, context);
        this.H = ii2Var;
        ii2Var.b(svb.h7, svb.j7, svb.k7);
        ii2Var.setDrawUnchecked(true);
        ii2Var.a(false, false);
        ii2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(ii2Var, n0f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.G = textView;
        qwb.X(textView, svb.j5, nvbVar);
        gu2.q(14.0f, 1, 2131750209, textView, null);
        linearLayout.addView(textView, n0f.t(-2, -2, 16, 9, 0, 0, 0));
        gy8Var.addView(linearLayout, n0f.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        b7f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new oe((Object) mnaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            ii2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j3));
        boolean z = j3 < 0 || !(X1 == null || ijc.D(X1) || ijc.v(X1));
        if (!z) {
            str = null;
            i2 = 2131746343;
        } else {
            if (j3 >= 0) {
                str2 = fg6.a0(null, null, 2131746341, ai3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new ro2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(fg6.M0(2131746350, null)));
                spannableStringBuilder2.setSpan(new ro2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                g61 g61Var = new g61(nvbVar, context, true);
                this.x = g61Var;
                g61Var.setUseWrapContent(true);
                g61Var.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
                g61Var.setRoundRadius(ul.M(19.0f));
                g61Var.i(spannableStringBuilder, false, true);
                g61Var.setStateListAnimator(null);
                gy8Var.addView(g61Var, n0f.e(-2, -1, 17));
                gy8Var.setOnClickListener(new m09(mnaVar, z, i, (byte) 0));
                g61Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
                this.E = (byte) 60;
                addView(frameLayout2, n0f.e(-1, yt7.d3, 87));
                p();
                r();
            }
            i2 = 2131746342;
            str = null;
        }
        str2 = fg6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new ro2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(fg6.M0(2131746350, null)));
        spannableStringBuilder22.setSpan(new ro2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        g61 g61Var2 = new g61(nvbVar, context, true);
        this.x = g61Var2;
        g61Var2.setUseWrapContent(true);
        g61Var2.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        g61Var2.setRoundRadius(ul.M(19.0f));
        g61Var2.i(spannableStringBuilder3, false, true);
        g61Var2.setStateListAnimator(null);
        gy8Var.addView(g61Var2, n0f.e(-2, -1, 17));
        gy8Var.setOnClickListener(new m09(mnaVar, z, i, (byte) 0));
        g61Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
        this.E = (byte) 60;
        addView(frameLayout2, n0f.e(-1, yt7.d3, 87));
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

    public static void l(c8 c8Var, final o4b o4bVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() { // from class: i09
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o4b o4bVar2 = o4b.this;
                o4bVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(o4bVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = o4bVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    o4bVar2.g = i4;
                    o4bVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: j09
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                o4b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        o4b o4bVar;
        b19 currentPage = getCurrentPage();
        if (currentPage == null || (o4bVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = o4bVar.d;
        new k9a(this.a, this.c, i, new m71((Object) this, i, (Object) currentPage, (byte) 4)).show();
    }

    public final boolean b() {
        n4b n4bVar = this.e;
        return n4bVar.h() && n4bVar.d().size() < qh7.s1(this.b).n4.B.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == uic.h(i).e() : se2.w(5, qh7.s1(i).M0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.J3;
        LinearLayout linearLayout = this.F;
        g61 g61Var = this.x;
        long j = this.c;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                g61Var.setVisibility(d() ? 8 : 0);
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
        if (i == yt7.K3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                r();
                return;
            }
            return;
        }
        if (i == 2) {
            g61Var.setVisibility(d() ? 8 : 0);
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
            this.n.e(tL_starGiftCollection.collection_id, i + 1);
        }
    }

    public final void f(boolean z) {
        xr0 xr0Var = this.h;
        if (xr0Var == null || this.n == null) {
            return;
        }
        xr0Var.l(z);
        e();
    }

    public final boolean g() {
        ArrayList arrayList;
        o4b o4bVar;
        b19 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (o4bVar = currentPage.e) == null || !o4bVar.l(currentPage.I)) {
            return (!this.Q || (arrayList = this.T) == null || arrayList.equals(getCollectionIds())) ? false : true;
        }
        return true;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - ez6.x(this.E, Math.max(ul.M(240.0f), this.W) + (-r0.getTop()), 1);
        if (this.W < ul.M(240.0f)) {
            translationY += Math.min(ul.M(240.0f) - this.W, ul.M(this.E));
        }
        return (int) (ul.M(this.E) - translationY);
    }

    public o4b getCurrentList() {
        b19 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public ce9 getCurrentListView() {
        b19 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public b19 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (b19) currentView;
    }

    public int getGiftsCount() {
        int i;
        o4b o4bVar;
        int i2;
        b19 currentPage = getCurrentPage();
        o4b o4bVar2 = this.d;
        if (currentPage == null || (o4bVar = currentPage.e) == o4bVar2) {
            if (o4bVar2 != null && (i = o4bVar2.n) > 0) {
                return i;
            }
        } else if (o4bVar != null && (i2 = o4bVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            TLRPC.UserFull Y1 = qh7.s1(i3).Y1(j);
            if (Y1 != null) {
                return Y1.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull N0 = qh7.s1(i3).N0(-j);
        if (N0 != null) {
            return N0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        o4b o4bVar = this.d;
        if (o4bVar != null && !o4bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < o4bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) o4bVar.l.get(i2)).gift.getDocument();
                if (document != null && hashSet.add(Long.valueOf(document.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(document.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        xr0 xr0Var = this.h;
        float f = 0.0f;
        if (xr0Var.getViewPages() != null) {
            for (View view : xr0Var.getViewPages()) {
                if (view instanceof b19) {
                    f = (((b19) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        sqc sqcVar = this.n;
        if (sqcVar != null) {
            return sqcVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.Q) {
            return true;
        }
        b19 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public final void i(mkc mkcVar, String str) {
        ly5 ly5Var;
        sy5 sy5Var = this.K;
        if (sy5Var != null && (ly5Var = sy5Var.m) != null) {
            ly5Var.setSoftInputMode(48);
        }
        xj.O(getContext(), this.a, fg6.M0(str != null ? 2131750167 : 2131750047, null), str != null ? null : fg6.M0(2131750048, null), fg6.M0(2131750049, null), str, 12, fg6.M0(str != null ? 2131751293 : 2131751711, null), this.f, new y72(mkcVar, (byte) 2));
    }

    public final void j() {
        b19 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(nm0 nm0Var, px8 px8Var) {
        gy8 gy8Var = this.y;
        if (gy8Var == null) {
            return;
        }
        lm0 c = nm0Var.c(gy8Var, px8Var, false);
        c.r(ul.M(8.0f));
        c.s(ul.M(22.0f));
        gy8Var.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.Q != z) {
            sqc sqcVar = this.n;
            if (z) {
                this.T = getCollectionIds();
            } else if (!z2 && (arrayList = this.T) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.T;
                n4b n4bVar = this.e;
                n4bVar.l(arrayList3);
                f(false);
                b19 currentPage = getCurrentPage();
                if (currentPage != null) {
                    int f = currentPage.d ? n4bVar.f(currentPage.e.d) + 1 : 0;
                    sqcVar.f(0.0f, f, f);
                }
            }
            this.Q = z;
            boolean h = h();
            oqa oqaVar = ((mna) this).b0;
            oqaVar.setReorderSaveShown(h);
            oqaVar.L1(true);
            oqaVar.U0();
            sqcVar.setReordering(z);
            if (z) {
                return;
            }
            h09 h09Var = this.S;
            ul.r(h09Var);
            if (z2 && ((arrayList2 = this.T) == null || !arrayList2.equals(getCollectionIds()))) {
                ul.e3(h09Var);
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
            n4b n4bVar = this.e;
            if (i2 < n4bVar.d().size()) {
                o4b e = (i2 < 0 || i2 >= n4bVar.d().size()) ? null : n4bVar.e(((TL_stars.TL_starGiftCollection) n4bVar.d().get(i2)).collection_id);
                if (e != null) {
                    return e.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void o() {
        float nextPositionAlpha;
        d31 d31Var;
        xr0 xr0Var = this.h;
        if (xr0Var != null) {
            if (xr0Var.getCurrentPosition() == xr0Var.getNextPosition()) {
                nextPositionAlpha = n(xr0Var.getCurrentPosition()) ? 1.0f : 0.0f;
            } else {
                nextPositionAlpha = (xr0Var.getNextPositionAlpha() * (n(xr0Var.getNextPosition()) ? 1.0f : 0.0f)) + (xr0Var.getCurrentPositionAlpha() * (n(xr0Var.getCurrentPosition()) ? 1.0f : 0.0f));
            }
            FrameLayout frameLayout = this.r;
            float x = ez6.x(this.E, (-frameLayout.getTop()) + this.W, 1);
            float M = ((ul.M(68.0f) + 2) * nextPositionAlpha) + x;
            boolean z = this.W > ul.M(184.0f);
            in0 in0Var = this.U;
            in0Var.a(z, true);
            float f = in0Var.e;
            float T1 = ul.T1(ul.M(60.0f) + x, (ul.M(16.0f) * nextPositionAlpha) + x, f);
            float f2 = (1.0f - nextPositionAlpha) * f;
            this.I.setTranslationY(ul.T1(ul.M(60.0f) + M, M, f) - ul.M(200.0f));
            frameLayout.setTranslationY(T1 - this.V);
            frameLayout.setAlpha(f2);
            frameLayout.setVisibility(f2 <= 0.0f ? 4 : 0);
            this.x.i((!this.e.h() || xr0Var.getPositionAnimated() < 0.5f) ? this.s : this.w, true, true);
            z31 z31Var = z31.x;
            if (z31Var == null || (d31Var = z31Var.e) == null) {
                return;
            }
            d31Var.updatePosition();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        yt7.f(i).b(this, yt7.J3);
        yt7.f(i).b(this, yt7.K3);
        yt7.f(i).b(this, 2);
        b19 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        o4b o4bVar = this.d;
        if (o4bVar != null) {
            o4bVar.o = true;
            o4bVar.a();
        }
        n4b n4bVar = this.e;
        if (n4bVar != null) {
            n4bVar.j = true;
            n4bVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        b19 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        yt7.f(i).n(this, yt7.J3);
        yt7.f(i).n(this, yt7.K3);
        yt7.f(i).n(this, 2);
        o4b o4bVar = this.d;
        if (o4bVar != null) {
            o4bVar.o = false;
        }
        n4b n4bVar = this.e;
        if (n4bVar != null) {
            n4bVar.j = false;
        }
    }

    public final void p() {
        g61 g61Var = this.x;
        g61Var.updateColors();
        int i = svb.Di;
        nvb nvbVar = this.f;
        int g1 = ((mna) this).b0.g1(svb.w0(i, nvbVar));
        if (!(g61Var.getBackground() instanceof ShapeDrawable)) {
            g61Var.setBackground(svb.b0(ul.M(19.0f), g1));
        } else if (((ShapeDrawable) g61Var.getBackground()).getPaint().getColor() != g1) {
            svb.C1(g1, g61Var.getBackground());
            g61Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    b19 b19Var = (b19) view;
                    nvb nvbVar2 = b19Var.c;
                    if (b19Var.r != null) {
                        b19Var.w.setTextColor(svb.w0(svb.G6, nvbVar2));
                        b19Var.x.setTextColor(svb.w0(svb.Di, nvbVar2));
                    } else {
                        b19Var.F.setTextColor(svb.w0(svb.G6, nvbVar2));
                        b19Var.G.setTextColor(svb.w0(svb.y6, nvbVar2));
                        b19Var.H.updateColors();
                    }
                }
            }
        }
        this.G.setTextColor(svb.w0(svb.j5, nvbVar));
    }

    public final void q() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof b19) {
                b19 b19Var = (b19) view;
                ya yaVar = b19Var.f;
                int paddingTop = yaVar.getPaddingTop();
                b19Var.h();
                int paddingTop2 = paddingTop - yaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    ul.K(yaVar, new n09(b19Var, paddingTop2, b));
                }
            }
        }
    }

    public final void r() {
        boolean z = !this.e.d().isEmpty() || b();
        xr0 xr0Var = this.h;
        if (xr0Var.getViewPages() != null) {
            for (View view : xr0Var.getViewPages()) {
                if (view instanceof b19) {
                    ((b19) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        sqc sqcVar = this.n;
        if (sqcVar == null) {
            return;
        }
        float min = Math.min(this.M, getTabsHeight() - ul.M(42.0f));
        float l = Utilities.l(ul.z1(min - this.M, -ul.M(42.0f), 0.0f));
        float T1 = ul.T1(0.9f, 1.0f, l);
        sqcVar.setTranslationY(min);
        sqcVar.setScaleX(T1);
        sqcVar.setScaleY(T1);
        xr0 xr0Var = this.h;
        if (xr0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : xr0Var.getViewPages()) {
                if (view instanceof b19) {
                    f += ((b19) view).J ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        sqcVar.setAlpha(t1f.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.V != i) {
            this.V = i;
            o();
        }
    }

    public void setGlassEngine(t25 t25Var) {
        this.P = t25Var;
        xr0 xr0Var = this.h;
        t25Var.c(xr0Var);
        for (View view : xr0Var.getViewPages()) {
            if (view instanceof b19) {
                t25Var.b(((b19) view).f);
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
        b19 currentPage = getCurrentPage();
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
        xr0 xr0Var = this.h;
        if (xr0Var != null) {
            for (View view : xr0Var.getViewPages()) {
                if (view instanceof b19) {
                    ((b19) view).setVisibleHeight(this.W);
                }
            }
        }
    }
}
