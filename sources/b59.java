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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class b59 extends FrameLayout implements tw7 {
    public static final HashMap a0 = new HashMap();
    public byte E;
    public final LinearLayout F;
    public final TextView G;
    public final yi2 H;
    public final FrameLayout I;
    public int J;
    public g16 K;
    public SpannableStringBuilder L;
    public int M;
    public int N;
    public int O;
    public x45 P;
    public boolean Q;
    public int R;
    public final d49 S;
    public ArrayList T;
    public final mn0 U;
    public int V;
    public int W;
    public final e a;
    public final int b;
    public final long c;
    public final r8b d;
    public final q8b e;
    public final k0c f;
    public final bs0 h;
    public final nwc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final l61 x;
    public final y19 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b59(e eVar, Context context, int i, long j, k0c k0cVar, sm0 sm0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.J = -1;
        mra mraVar = (mra) this;
        this.S = new d49(mraVar, (byte) 0);
        this.U = new mn0(0, new h49(mraVar), a73.h, 380L, true);
        this.W = bm.q.y;
        this.a = eVar;
        this.b = i;
        if (qi3.B(j2)) {
            TLRPC.EncryptedChat a1 = pk7.u1(i).a1(Integer.valueOf((int) (4294967295L & j2)));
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
        a9b.v(i, false).M(j3);
        r8b D = a9b.v(i, false).D(j3, true);
        this.d = D;
        q8b C = a9b.v(i, false).C(j3, true);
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
        this.f = k0cVar;
        bs0 bs0Var = new bs0(mraVar, context, k0cVar, eVar, (byte) 1);
        this.h = bs0Var;
        bs0Var.setAllowDisallowInterceptTouch(true);
        bs0Var.setAdapter(new k49(mraVar, i, k0cVar));
        addView(bs0Var, n6f.e(-1, -1, xw7.D1));
        nwc n = bs0Var.n(10, true);
        this.n = n;
        n.i(p0c.pi, p0c.A6, p0c.ni, p0c.qi, p0c.m8);
        n.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        n.setClipToPadding(false);
        n.r = 12;
        n.setPreTabClick(new h49(mraVar));
        n.setOnTabLongClick(new yg(mraVar, eVar, i, context, k0cVar));
        addView(n, n6f.e(-1, 42, 48));
        y19 y19Var = new y19(context);
        this.y = y19Var;
        qm0 c = sm0Var.c(y19Var, new jm0(p0c.X5, k0cVar), false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        y19Var.setBackground(c);
        bdf.b(y19Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = n6f.e(-1, 60, 87);
        e.bottomMargin += bm.n;
        addView(frameLayout, e);
        frameLayout.addView(y19Var, n6f.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.F = linearLayout;
        linearLayout.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = p0c.c6;
        tx9 W = p0c.W(p0c.u0(i3, k0cVar), 24, 24);
        n1c M = r1c.M(i3);
        linearLayout.setBackground(W);
        r1c.j(linearLayout, W, null, M, k0cVar);
        yi2 yi2Var = new yi2(24, k0cVar, context);
        this.H = yi2Var;
        yi2Var.b(p0c.b7, p0c.d7, p0c.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(yi2Var, n6f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.G = textView;
        r1c.X(textView, p0c.d5, k0cVar);
        xu2.p(14.0f, 1, 2131750169, textView, null);
        linearLayout.addView(textView, n6f.t(-2, -2, 16, 9, 0, 0, 0));
        y19Var.addView(linearLayout, n6f.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        bdf.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new ue((Object) mraVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            yi2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j3));
        boolean z = j3 < 0 || !(Z1 == null || moc.D(Z1) || moc.v(Z1));
        if (!z) {
            str = null;
            i2 = 2131746260;
        } else {
            if (j3 >= 0) {
                str2 = wi6.a0(null, null, 2131746258, qi3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new gp2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(wi6.M0(2131746267, null)));
                spannableStringBuilder2.setSpan(new gp2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                l61 l61Var = new l61(k0cVar, context, true);
                this.x = l61Var;
                l61Var.setUseWrapContent(true);
                l61Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                l61Var.setRoundRadius(bm.M(19.0f));
                l61Var.i(spannableStringBuilder, false, true);
                l61Var.setStateListAnimator(null);
                y19Var.addView(l61Var, n6f.e(-2, -1, 17));
                y19Var.setOnClickListener(new i49(mraVar, z, i, (byte) 0));
                l61Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
                this.E = (byte) 60;
                addView(frameLayout2, n6f.e(-1, xw7.d3, 87));
                p();
                r();
            }
            i2 = 2131746259;
            str = null;
        }
        str2 = wi6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new gp2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(wi6.M0(2131746267, null)));
        spannableStringBuilder22.setSpan(new gp2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        l61 l61Var2 = new l61(k0cVar, context, true);
        this.x = l61Var2;
        l61Var2.setUseWrapContent(true);
        l61Var2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        l61Var2.setRoundRadius(bm.M(19.0f));
        l61Var2.i(spannableStringBuilder3, false, true);
        l61Var2.setStateListAnimator(null);
        y19Var.addView(l61Var2, n6f.e(-2, -1, 17));
        y19Var.setOnClickListener(new i49(mraVar, z, i, (byte) 0));
        l61Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
        this.E = (byte) 60;
        addView(frameLayout2, n6f.e(-1, xw7.d3, 87));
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

    public static void l(c8 c8Var, final r8b r8bVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() { // from class: e49
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r8b r8bVar2 = r8b.this;
                r8bVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(r8bVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = r8bVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    r8bVar2.g = i4;
                    r8bVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: f49
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                r8b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        r8b r8bVar;
        x49 currentPage = getCurrentPage();
        if (currentPage == null || (r8bVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = r8bVar.d;
        new dda(this.a, this.c, i, new r71((Object) this, i, (Object) currentPage, (byte) 4)).show();
    }

    public final boolean b() {
        q8b q8bVar = this.e;
        return q8bVar.h() && q8bVar.d().size() < pk7.u1(this.b).n4.G.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == znc.h(i).e() : bf2.w(5, pk7.u1(i).M0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.M3;
        LinearLayout linearLayout = this.F;
        l61 l61Var = this.x;
        long j = this.c;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                l61Var.setVisibility(d() ? 8 : 0);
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
        if (i == xw7.N3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                r();
                return;
            }
            return;
        }
        if (i == 2) {
            l61Var.setVisibility(d() ? 8 : 0);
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
        bs0 bs0Var = this.h;
        if (bs0Var == null || this.n == null) {
            return;
        }
        bs0Var.o(z);
        e();
    }

    public final boolean g() {
        ArrayList arrayList;
        r8b r8bVar;
        x49 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (r8bVar = currentPage.e) == null || !r8bVar.l(currentPage.I)) {
            return (!this.Q || (arrayList = this.T) == null || arrayList.equals(getCollectionIds())) ? false : true;
        }
        return true;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - j47.x(this.E, Math.max(bm.M(240.0f), this.W) + (-r0.getTop()), 1);
        if (this.W < bm.M(240.0f)) {
            translationY += Math.min(bm.M(240.0f) - this.W, bm.M(this.E));
        }
        return (int) (bm.M(this.E) - translationY);
    }

    public r8b getCurrentList() {
        x49 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public bi9 getCurrentListView() {
        x49 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public x49 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (x49) currentView;
    }

    public int getGiftsCount() {
        int i;
        r8b r8bVar;
        int i2;
        x49 currentPage = getCurrentPage();
        r8b r8bVar2 = this.d;
        if (currentPage == null || (r8bVar = currentPage.e) == r8bVar2) {
            if (r8bVar2 != null && (i = r8bVar2.n) > 0) {
                return i;
            }
        } else if (r8bVar != null && (i2 = r8bVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            TLRPC.UserFull a2 = pk7.u1(i3).a2(j);
            if (a2 != null) {
                return a2.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull N0 = pk7.u1(i3).N0(-j);
        if (N0 != null) {
            return N0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        r8b r8bVar = this.d;
        if (r8bVar != null && !r8bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < r8bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) r8bVar.l.get(i2)).gift.getDocument();
                if (document != null && hashSet.add(Long.valueOf(document.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(document.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        bs0 bs0Var = this.h;
        float f = 0.0f;
        if (bs0Var.getViewPages() != null) {
            for (View view : bs0Var.getViewPages()) {
                if (view instanceof x49) {
                    f = (((x49) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        nwc nwcVar = this.n;
        if (nwcVar != null) {
            return nwcVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.Q) {
            return true;
        }
        x49 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public final void i(cqc cqcVar, String str) {
        z06 z06Var;
        g16 g16Var = this.K;
        if (g16Var != null && (z06Var = g16Var.m) != null) {
            z06Var.setSoftInputMode(48);
        }
        dk.O(getContext(), this.a, wi6.M0(str != null ? 2131750127 : 2131750007, null), str != null ? null : wi6.M0(2131750008, null), wi6.M0(2131750009, null), str, 12, wi6.M0(str != null ? 2131751291 : 2131751709, null), this.f, new u72(cqcVar, (byte) 2));
    }

    public final void j() {
        x49 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(sm0 sm0Var, vm0 vm0Var) {
        y19 y19Var = this.y;
        if (y19Var == null) {
            return;
        }
        qm0 c = sm0Var.c(y19Var, vm0Var, false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        y19Var.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.Q != z) {
            nwc nwcVar = this.n;
            if (z) {
                this.T = getCollectionIds();
            } else if (!z2 && (arrayList = this.T) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.T;
                q8b q8bVar = this.e;
                q8bVar.l(arrayList3);
                f(false);
                x49 currentPage = getCurrentPage();
                if (currentPage != null) {
                    int f = currentPage.d ? q8bVar.f(currentPage.e.d) + 1 : 0;
                    nwcVar.g(0.0f, f, f);
                }
            }
            this.Q = z;
            boolean h = h();
            kua kuaVar = ((mra) this).b0;
            kuaVar.setReorderSaveShown(h);
            kuaVar.L1(true);
            kuaVar.W0();
            nwcVar.setReordering(z);
            if (z) {
                return;
            }
            d49 d49Var = this.S;
            bm.r(d49Var);
            if (z2 && ((arrayList2 = this.T) == null || !arrayList2.equals(getCollectionIds()))) {
                bm.g3(d49Var);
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
            q8b q8bVar = this.e;
            if (i2 < q8bVar.d().size()) {
                r8b e = (i2 < 0 || i2 >= q8bVar.d().size()) ? null : q8bVar.e(((TL_stars.TL_starGiftCollection) q8bVar.d().get(i2)).collection_id);
                if (e != null) {
                    return e.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void o() {
        float nextPositionAlpha;
        f31 f31Var;
        bs0 bs0Var = this.h;
        if (bs0Var != null) {
            if (bs0Var.getCurrentPosition() == bs0Var.getNextPosition()) {
                nextPositionAlpha = n(bs0Var.getCurrentPosition()) ? 1.0f : 0.0f;
            } else {
                nextPositionAlpha = (bs0Var.getNextPositionAlpha() * (n(bs0Var.getNextPosition()) ? 1.0f : 0.0f)) + (bs0Var.getCurrentPositionAlpha() * (n(bs0Var.getCurrentPosition()) ? 1.0f : 0.0f));
            }
            FrameLayout frameLayout = this.r;
            float x = j47.x(this.E, (-frameLayout.getTop()) + this.W, 1);
            float M = ((bm.M(68.0f) + 2) * nextPositionAlpha) + x;
            boolean z = this.W > bm.M(184.0f);
            mn0 mn0Var = this.U;
            mn0Var.a(z, true);
            float f = mn0Var.e;
            float V1 = bm.V1(bm.M(60.0f) + x, (bm.M(16.0f) * nextPositionAlpha) + x, f);
            float f2 = (1.0f - nextPositionAlpha) * f;
            this.I.setTranslationY(bm.V1(bm.M(60.0f) + M, M, f) - bm.M(200.0f));
            frameLayout.setTranslationY(V1 - this.V);
            frameLayout.setAlpha(f2);
            frameLayout.setVisibility(f2 <= 0.0f ? 4 : 0);
            this.x.i((!this.e.h() || bs0Var.getPositionAnimated() < 0.5f) ? this.s : this.w, true, true);
            b41 b41Var = b41.x;
            if (b41Var == null || (f31Var = b41Var.e) == null) {
                return;
            }
            f31Var.updatePosition();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        xw7.f(i).b(this, xw7.M3);
        xw7.f(i).b(this, xw7.N3);
        xw7.f(i).b(this, 2);
        x49 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        r8b r8bVar = this.d;
        if (r8bVar != null) {
            r8bVar.o = true;
            r8bVar.a();
        }
        q8b q8bVar = this.e;
        if (q8bVar != null) {
            q8bVar.j = true;
            q8bVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        x49 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        xw7.f(i).n(this, xw7.M3);
        xw7.f(i).n(this, xw7.N3);
        xw7.f(i).n(this, 2);
        r8b r8bVar = this.d;
        if (r8bVar != null) {
            r8bVar.o = false;
        }
        q8b q8bVar = this.e;
        if (q8bVar != null) {
            q8bVar.j = false;
        }
    }

    public final void p() {
        l61 l61Var = this.x;
        l61Var.updateColors();
        int i = p0c.xi;
        k0c k0cVar = this.f;
        int i1 = ((mra) this).b0.i1(p0c.u0(i, k0cVar));
        if (!(l61Var.getBackground() instanceof ShapeDrawable)) {
            l61Var.setBackground(p0c.Z(bm.M(19.0f), i1));
        } else if (((ShapeDrawable) l61Var.getBackground()).getPaint().getColor() != i1) {
            p0c.A1(i1, l61Var.getBackground());
            l61Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    x49 x49Var = (x49) view;
                    k0c k0cVar2 = x49Var.c;
                    if (x49Var.r != null) {
                        x49Var.w.setTextColor(p0c.u0(p0c.A6, k0cVar2));
                        x49Var.x.setTextColor(p0c.u0(p0c.xi, k0cVar2));
                    } else {
                        x49Var.F.setTextColor(p0c.u0(p0c.A6, k0cVar2));
                        x49Var.G.setTextColor(p0c.u0(p0c.s6, k0cVar2));
                        x49Var.H.updateColors();
                    }
                }
            }
        }
        this.G.setTextColor(p0c.u0(p0c.d5, k0cVar));
    }

    public final void q() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof x49) {
                x49 x49Var = (x49) view;
                za zaVar = x49Var.f;
                int paddingTop = zaVar.getPaddingTop();
                x49Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(zaVar, new j49(x49Var, paddingTop2, b));
                }
            }
        }
    }

    public final void r() {
        boolean z = !this.e.d().isEmpty() || b();
        bs0 bs0Var = this.h;
        if (bs0Var.getViewPages() != null) {
            for (View view : bs0Var.getViewPages()) {
                if (view instanceof x49) {
                    ((x49) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        nwc nwcVar = this.n;
        if (nwcVar == null) {
            return;
        }
        float min = Math.min(this.M, getTabsHeight() - bm.M(42.0f));
        float l = Utilities.l(bm.B1(min - this.M, -bm.M(42.0f), 0.0f));
        float V1 = bm.V1(0.9f, 1.0f, l);
        nwcVar.setTranslationY(min);
        nwcVar.setScaleX(V1);
        nwcVar.setScaleY(V1);
        bs0 bs0Var = this.h;
        if (bs0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : bs0Var.getViewPages()) {
                if (view instanceof x49) {
                    f += ((x49) view).J ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        nwcVar.setAlpha(t7f.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.V != i) {
            this.V = i;
            o();
        }
    }

    public void setGlassEngine(x45 x45Var) {
        this.P = x45Var;
        bs0 bs0Var = this.h;
        x45Var.c(bs0Var);
        for (View view : bs0Var.getViewPages()) {
            if (view instanceof x49) {
                x45Var.b(((x49) view).f);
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
        x49 currentPage = getCurrentPage();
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
        bs0 bs0Var = this.h;
        if (bs0Var != null) {
            for (View view : bs0Var.getViewPages()) {
                if (view instanceof x49) {
                    ((x49) view).setVisibleHeight(this.W);
                }
            }
        }
    }
}
