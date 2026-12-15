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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class m39 extends FrameLayout implements qv7 {
    public static final HashMap a0 = new HashMap();
    public byte E;
    public final LinearLayout F;
    public final TextView G;
    public final yi2 H;
    public final FrameLayout I;
    public int J;
    public v06 K;
    public SpannableStringBuilder L;
    public int M;
    public int N;
    public int O;
    public o45 P;
    public boolean Q;
    public int R;
    public final o29 S;
    public ArrayList T;
    public final on0 U;
    public int V;
    public int W;
    public final e a;
    public final int b;
    public final long c;
    public final x6b d;
    public final w6b e;
    public final cyb f;
    public final ds0 h;
    public final gtc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final o61 x;
    public final m09 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m39(e eVar, Context context, int i, long j, cyb cybVar, tm0 tm0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.J = -1;
        opa opaVar = (opa) this;
        this.S = new o29(opaVar, (byte) 0);
        this.U = new on0(0, new s29(opaVar), f73.h, 380L, true);
        this.W = bm.q.y;
        this.a = eVar;
        this.b = i;
        if (si3.B(j2)) {
            TLRPC.EncryptedChat a1 = oj7.s1(i).a1(Integer.valueOf((int) (4294967295L & j2)));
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
        g7b.v(i, false).M(j3);
        x6b D = g7b.v(i, false).D(j3, true);
        this.d = D;
        w6b C = g7b.v(i, false).C(j3, true);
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
        this.f = cybVar;
        ds0 ds0Var = new ds0(opaVar, context, cybVar, eVar, (byte) 1);
        this.h = ds0Var;
        ds0Var.setAllowDisallowInterceptTouch(true);
        ds0Var.setAdapter(new v29(opaVar, i, cybVar));
        addView(ds0Var, l3f.e(-1, -1, uv7.D1));
        gtc l = ds0Var.l(10, true);
        this.n = l;
        l.i(gyb.pi, gyb.A6, gyb.t6, gyb.qi, gyb.m8);
        l.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l.setClipToPadding(false);
        l.r = 12;
        l.setPreTabClick(new s29(opaVar));
        l.setOnTabLongClick(new yg(opaVar, eVar, i, context, cybVar));
        addView(l, l3f.e(-1, 42, 48));
        m09 m09Var = new m09(context);
        this.y = m09Var;
        rm0 c = tm0Var.c(m09Var, new km0(gyb.X5, cybVar), false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        m09Var.setBackground(c);
        v9f.b(m09Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = l3f.e(-1, 60, 87);
        e.bottomMargin += bm.n;
        addView(frameLayout, e);
        frameLayout.addView(m09Var, l3f.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.F = linearLayout;
        linearLayout.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = gyb.c6;
        zv9 V = gyb.V(gyb.u0(i3, cybVar), 24, 24);
        ezb M = izb.M(i3);
        linearLayout.setBackground(V);
        izb.j(linearLayout, V, null, M, cybVar);
        yi2 yi2Var = new yi2(24, cybVar, context);
        this.H = yi2Var;
        yi2Var.b(gyb.b7, gyb.d7, gyb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(yi2Var, l3f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.G = textView;
        izb.X(textView, gyb.d5, cybVar);
        zu2.p(14.0f, 1, 2131750206, textView, null);
        linearLayout.addView(textView, l3f.t(-2, -2, 16, 9, 0, 0, 0));
        m09Var.addView(linearLayout, l3f.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        v9f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new ue((Object) opaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            yi2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(j3));
        boolean z = j3 < 0 || !(X1 == null || wlc.D(X1) || wlc.v(X1));
        if (!z) {
            str = null;
            i2 = 2131746310;
        } else {
            if (j3 >= 0) {
                str2 = ki6.a0(null, null, 2131746308, si3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new ip2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(ki6.M0(2131746317, null)));
                spannableStringBuilder2.setSpan(new ip2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                o61 o61Var = new o61(cybVar, context, true);
                this.x = o61Var;
                o61Var.setUseWrapContent(true);
                o61Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                o61Var.setRoundRadius(bm.M(19.0f));
                o61Var.i(spannableStringBuilder, false, true);
                o61Var.setStateListAnimator(null);
                m09Var.addView(o61Var, l3f.e(-2, -1, 17));
                m09Var.setOnClickListener(new t29(opaVar, z, i, (byte) 0));
                o61Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
                this.E = (byte) 60;
                addView(frameLayout2, l3f.e(-1, uv7.d3, 87));
                p();
                r();
            }
            i2 = 2131746309;
            str = null;
        }
        str2 = ki6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new ip2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(ki6.M0(2131746317, null)));
        spannableStringBuilder22.setSpan(new ip2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        o61 o61Var2 = new o61(cybVar, context, true);
        this.x = o61Var2;
        o61Var2.setUseWrapContent(true);
        o61Var2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        o61Var2.setRoundRadius(bm.M(19.0f));
        o61Var2.i(spannableStringBuilder3, false, true);
        o61Var2.setStateListAnimator(null);
        m09Var.addView(o61Var2, l3f.e(-2, -1, 17));
        m09Var.setOnClickListener(new t29(opaVar, z, i, (byte) 0));
        o61Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
        this.E = (byte) 60;
        addView(frameLayout2, l3f.e(-1, uv7.d3, 87));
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

    public static void l(c8 c8Var, final x6b x6bVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() { // from class: p29
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x6b x6bVar2 = x6b.this;
                x6bVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(x6bVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = x6bVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    x6bVar2.g = i4;
                    x6bVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: q29
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                x6b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        x6b x6bVar;
        i39 currentPage = getCurrentPage();
        if (currentPage == null || (x6bVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = x6bVar.d;
        new iba(this.a, this.c, i, new u71((Object) this, i, (Object) currentPage, (byte) 3)).show();
    }

    public final boolean b() {
        w6b w6bVar = this.e;
        return w6bVar.h() && w6bVar.d().size() < oj7.s1(this.b).n4.B.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == ilc.h(i).e() : bf2.w(5, oj7.s1(i).M0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = uv7.J3;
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
        if (i == uv7.K3) {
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
        x6b x6bVar;
        i39 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (x6bVar = currentPage.e) == null || !x6bVar.l(currentPage.I)) {
            return (!this.Q || (arrayList = this.T) == null || arrayList.equals(getCollectionIds())) ? false : true;
        }
        return true;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - g37.x(this.E, Math.max(bm.M(240.0f), this.W) + (-r0.getTop()), 1);
        if (this.W < bm.M(240.0f)) {
            translationY += Math.min(bm.M(240.0f) - this.W, bm.M(this.E));
        }
        return (int) (bm.M(this.E) - translationY);
    }

    public x6b getCurrentList() {
        i39 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public gg9 getCurrentListView() {
        i39 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public i39 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (i39) currentView;
    }

    public int getGiftsCount() {
        int i;
        x6b x6bVar;
        int i2;
        i39 currentPage = getCurrentPage();
        x6b x6bVar2 = this.d;
        if (currentPage == null || (x6bVar = currentPage.e) == x6bVar2) {
            if (x6bVar2 != null && (i = x6bVar2.n) > 0) {
                return i;
            }
        } else if (x6bVar != null && (i2 = x6bVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            TLRPC.UserFull Y1 = oj7.s1(i3).Y1(j);
            if (Y1 != null) {
                return Y1.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull N0 = oj7.s1(i3).N0(-j);
        if (N0 != null) {
            return N0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        x6b x6bVar = this.d;
        if (x6bVar != null && !x6bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < x6bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) x6bVar.l.get(i2)).gift.getDocument();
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
                if (view instanceof i39) {
                    f = (((i39) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        gtc gtcVar = this.n;
        if (gtcVar != null) {
            return gtcVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.Q) {
            return true;
        }
        i39 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public final void i(cnc cncVar, String str) {
        o06 o06Var;
        v06 v06Var = this.K;
        if (v06Var != null && (o06Var = v06Var.m) != null) {
            o06Var.setSoftInputMode(48);
        }
        dk.O(getContext(), this.a, ki6.M0(str != null ? 2131750164 : 2131750044, null), str != null ? null : ki6.M0(2131750045, null), ki6.M0(2131750046, null), str, 12, ki6.M0(str != null ? 2131751294 : 2131751712, null), this.f, new z72(cncVar, (byte) 2));
    }

    public final void j() {
        i39 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(tm0 tm0Var, tz8 tz8Var) {
        m09 m09Var = this.y;
        if (m09Var == null) {
            return;
        }
        rm0 c = tm0Var.c(m09Var, tz8Var, false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        m09Var.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.Q != z) {
            gtc gtcVar = this.n;
            if (z) {
                this.T = getCollectionIds();
            } else if (!z2 && (arrayList = this.T) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.T;
                w6b w6bVar = this.e;
                w6bVar.l(arrayList3);
                f(false);
                i39 currentPage = getCurrentPage();
                if (currentPage != null) {
                    int f = currentPage.d ? w6bVar.f(currentPage.e.d) + 1 : 0;
                    gtcVar.g(0.0f, f, f);
                }
            }
            this.Q = z;
            boolean h = h();
            tsa tsaVar = ((opa) this).b0;
            tsaVar.setReorderSaveShown(h);
            tsaVar.L1(true);
            tsaVar.U0();
            gtcVar.setReordering(z);
            if (z) {
                return;
            }
            o29 o29Var = this.S;
            bm.r(o29Var);
            if (z2 && ((arrayList2 = this.T) == null || !arrayList2.equals(getCollectionIds()))) {
                bm.f3(o29Var);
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
            w6b w6bVar = this.e;
            if (i2 < w6bVar.d().size()) {
                x6b e = (i2 < 0 || i2 >= w6bVar.d().size()) ? null : w6bVar.e(((TL_stars.TL_starGiftCollection) w6bVar.d().get(i2)).collection_id);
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
            float x = g37.x(this.E, (-frameLayout.getTop()) + this.W, 1);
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
        uv7.f(i).b(this, uv7.J3);
        uv7.f(i).b(this, uv7.K3);
        uv7.f(i).b(this, 2);
        i39 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        x6b x6bVar = this.d;
        if (x6bVar != null) {
            x6bVar.o = true;
            x6bVar.a();
        }
        w6b w6bVar = this.e;
        if (w6bVar != null) {
            w6bVar.j = true;
            w6bVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        i39 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        uv7.f(i).n(this, uv7.J3);
        uv7.f(i).n(this, uv7.K3);
        uv7.f(i).n(this, 2);
        x6b x6bVar = this.d;
        if (x6bVar != null) {
            x6bVar.o = false;
        }
        w6b w6bVar = this.e;
        if (w6bVar != null) {
            w6bVar.j = false;
        }
    }

    public final void p() {
        o61 o61Var = this.x;
        o61Var.updateColors();
        int i = gyb.xi;
        cyb cybVar = this.f;
        int g1 = ((opa) this).b0.g1(gyb.u0(i, cybVar));
        if (!(o61Var.getBackground() instanceof ShapeDrawable)) {
            o61Var.setBackground(gyb.Y(bm.M(19.0f), g1));
        } else if (((ShapeDrawable) o61Var.getBackground()).getPaint().getColor() != g1) {
            gyb.A1(g1, o61Var.getBackground());
            o61Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    i39 i39Var = (i39) view;
                    cyb cybVar2 = i39Var.c;
                    if (i39Var.r != null) {
                        i39Var.w.setTextColor(gyb.u0(gyb.A6, cybVar2));
                        i39Var.x.setTextColor(gyb.u0(gyb.xi, cybVar2));
                    } else {
                        i39Var.F.setTextColor(gyb.u0(gyb.A6, cybVar2));
                        i39Var.G.setTextColor(gyb.u0(gyb.s6, cybVar2));
                        i39Var.H.updateColors();
                    }
                }
            }
        }
        this.G.setTextColor(gyb.u0(gyb.d5, cybVar));
    }

    public final void q() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof i39) {
                i39 i39Var = (i39) view;
                za zaVar = i39Var.f;
                int paddingTop = zaVar.getPaddingTop();
                i39Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(zaVar, new u29(i39Var, paddingTop2, b));
                }
            }
        }
    }

    public final void r() {
        boolean z = !this.e.d().isEmpty() || b();
        ds0 ds0Var = this.h;
        if (ds0Var.getViewPages() != null) {
            for (View view : ds0Var.getViewPages()) {
                if (view instanceof i39) {
                    ((i39) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        gtc gtcVar = this.n;
        if (gtcVar == null) {
            return;
        }
        float min = Math.min(this.M, getTabsHeight() - bm.M(42.0f));
        float l = Utilities.l(bm.A1(min - this.M, -bm.M(42.0f), 0.0f));
        float U1 = bm.U1(0.9f, 1.0f, l);
        gtcVar.setTranslationY(min);
        gtcVar.setScaleX(U1);
        gtcVar.setScaleY(U1);
        ds0 ds0Var = this.h;
        if (ds0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : ds0Var.getViewPages()) {
                if (view instanceof i39) {
                    f += ((i39) view).J ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        gtcVar.setAlpha(q4f.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.V != i) {
            this.V = i;
            o();
        }
    }

    public void setGlassEngine(o45 o45Var) {
        this.P = o45Var;
        ds0 ds0Var = this.h;
        o45Var.c(ds0Var);
        for (View view : ds0Var.getViewPages()) {
            if (view instanceof i39) {
                o45Var.b(((i39) view).f);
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
        i39 currentPage = getCurrentPage();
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
                if (view instanceof i39) {
                    ((i39) view).setVisibleHeight(this.W);
                }
            }
        }
    }
}
