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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class pa9 extends FrameLayout implements m28 {
    public static final HashMap d0 = new HashMap();
    public byte H;
    public final LinearLayout I;
    public final TextView J;
    public final vk2 K;
    public final FrameLayout L;
    public int M;
    public w66 N;
    public SpannableStringBuilder O;
    public int P;
    public int Q;
    public int R;
    public da5 S;
    public boolean T;
    public int U;
    public final r99 V;
    public ArrayList W;
    public final e a;
    public final bp0 a0;
    public final int b;
    public int b0;
    public final long c;
    public int c0;
    public final kfb d;
    public final jfb e;
    public final bqd f;
    public final ot0 h;
    public final pne n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final y71 x;
    public final l69 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pa9(e eVar, Context context, int i, long j, bqd bqdVar, go0 go0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.M = -1;
        vxa vxaVar = (vxa) this;
        this.V = new r99(vxaVar, (byte) 0);
        this.a0 = new bp0(0, new v99(vxaVar), c93.h, 380L, true);
        this.c0 = an.q.y;
        this.a = eVar;
        this.b = i;
        if (cm3.B(j2)) {
            TLRPC.EncryptedChat c1 = wp7.w1(i).c1(Integer.valueOf((int) (4294967295L & j2)));
            if (c1 != null) {
                j2 = c1.user_id;
                this.c = j2;
            } else {
                this.c = j2;
            }
        } else {
            this.c = j2;
        }
        long j3 = j2;
        tfb.v(i, false).M(j3);
        kfb D = tfb.v(i, false).D(j3, true);
        this.d = D;
        jfb C = tfb.v(i, false).C(j3, true);
        this.e = C;
        C.g = D;
        D.o = true;
        if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).y1) {
            D.g = 4;
            D.e = true;
            D.k(true);
        } else if (!D.e || D.g != 783) {
            D.g = 783;
            D.e = true;
            D.k(true);
        }
        D.a();
        this.f = bqdVar;
        ot0 ot0Var = new ot0(vxaVar, context, bqdVar, eVar, (byte) 1);
        this.h = ot0Var;
        ot0Var.setAllowDisallowInterceptTouch(true);
        ot0Var.setAdapter(new y99(vxaVar, i, bqdVar));
        addView(ot0Var, hyg.e(-1, -1, q28.D1));
        pne k = ot0Var.k(10, true);
        this.n = k;
        k.i(fqd.pi, fqd.A6, fqd.ni, fqd.qi, fqd.m8);
        k.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        k.setClipToPadding(false);
        k.r = 12;
        k.setPreTabClick(new v99(vxaVar));
        k.setOnTabLongClick(new yh(vxaVar, eVar, i, context, bqdVar));
        addView(k, hyg.e(-1, 42, 48));
        l69 l69Var = new l69(context);
        this.y = l69Var;
        eo0 c = go0Var.c(l69Var, new xn0(fqd.X5, bqdVar), false);
        c.r(an.M(8.0f));
        c.s(an.M(22.0f));
        l69Var.setBackground(c);
        y4h.b(l69Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = hyg.e(-1, 60, 87);
        e.bottomMargin += an.n;
        addView(frameLayout, e);
        frameLayout.addView(l69Var, hyg.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = fqd.c6;
        f3a W = fqd.W(fqd.u0(i3, bqdVar), 24, 24);
        drd M = hrd.M(i3);
        linearLayout.setBackground(W);
        hrd.j(linearLayout, W, null, M, bqdVar);
        vk2 vk2Var = new vk2(24, bqdVar, context);
        this.K = vk2Var;
        vk2Var.b(fqd.b7, fqd.d7, fqd.e7);
        vk2Var.setDrawUnchecked(true);
        vk2Var.a(false, false);
        vk2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(vk2Var, hyg.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.J = textView;
        hrd.X(textView, fqd.d5, bqdVar);
        rw2.q(14.0f, 1, 2131750135, textView, null);
        linearLayout.addView(textView, hyg.t(-2, -2, 16, 9, 0, 0, 0));
        l69Var.addView(linearLayout, hyg.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        y4h.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new vf((Object) vxaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            vk2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(j3));
        boolean z = j3 < 0 || !(b2 == null || nee.D(b2) || nee.v(b2));
        if (!z) {
            str = null;
            i2 = 2131746232;
        } else {
            if (j3 >= 0) {
                str2 = oo6.a0(null, null, 2131746230, cm3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new gr2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(oo6.M0(2131746239, null)));
                spannableStringBuilder2.setSpan(new gr2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                y71 y71Var = new y71(bqdVar, context, true);
                this.x = y71Var;
                y71Var.setUseWrapContent(true);
                y71Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
                y71Var.setRoundRadius(an.M(19.0f));
                y71Var.i(spannableStringBuilder, false, true);
                y71Var.setStateListAnimator(null);
                l69Var.addView(y71Var, hyg.e(-2, -1, 17));
                l69Var.setOnClickListener(new w99(vxaVar, z, i, (byte) 0));
                y71Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
                this.H = (byte) 60;
                addView(frameLayout2, hyg.e(-1, q28.d3, 87));
                p();
                r();
            }
            i2 = 2131746231;
            str = null;
        }
        str2 = oo6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new gr2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(oo6.M0(2131746239, null)));
        spannableStringBuilder22.setSpan(new gr2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        y71 y71Var2 = new y71(bqdVar, context, true);
        this.x = y71Var2;
        y71Var2.setUseWrapContent(true);
        y71Var2.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        y71Var2.setRoundRadius(an.M(19.0f));
        y71Var2.i(spannableStringBuilder3, false, true);
        y71Var2.setStateListAnimator(null);
        l69Var.addView(y71Var2, hyg.e(-2, -1, 17));
        l69Var.setOnClickListener(new w99(vxaVar, z, i, (byte) 0));
        y71Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
        this.H = (byte) 60;
        addView(frameLayout2, hyg.e(-1, q28.d3, 87));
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

    public static void l(c8 c8Var, final kfb kfbVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() { // from class: s99
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kfb kfbVar2 = kfb.this;
                kfbVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(kfbVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = kfbVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    kfbVar2.g = i4;
                    kfbVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: t99
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                kfb.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        kfb kfbVar;
        la9 currentPage = getCurrentPage();
        if (currentPage == null || (kfbVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = kfbVar.d;
        new lja(this.a, this.c, i, new e91((Object) this, i, (Object) currentPage, (byte) 4)).show();
    }

    public final boolean b() {
        jfb jfbVar = this.e;
        return jfbVar.h() && jfbVar.d().size() < wp7.w1(this.b).r4.F.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == aee.h(i).e() : xg2.w(5, wp7.w1(i).O0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = q28.M3;
        LinearLayout linearLayout = this.I;
        y71 y71Var = this.x;
        long j = this.c;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                y71Var.setVisibility(d() ? 8 : 0);
                linearLayout.setVisibility(d() ? 0 : 8);
                this.H = (byte) 60;
                Boolean bool = this.d.h;
                if (bool != null) {
                    this.K.a(bool.booleanValue(), true);
                    return;
                }
                return;
            }
            return;
        }
        if (i == q28.N3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                r();
                return;
            }
            return;
        }
        if (i == 2) {
            y71Var.setVisibility(d() ? 8 : 0);
            linearLayout.setVisibility(d() ? 0 : 8);
            this.H = (byte) 60;
            setVisibleHeight(this.c0);
        }
    }

    public final void e() {
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        if (this.U > 0) {
            ArrayList d = this.e.d();
            int i = 0;
            while (true) {
                if (i >= d.size()) {
                    i = -1;
                    tL_starGiftCollection = null;
                    break;
                } else {
                    if (((TL_stars.TL_starGiftCollection) d.get(i)).collection_id == this.U) {
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i < 0 || tL_starGiftCollection == null) {
                return;
            }
            this.U = 0;
            this.n.f(tL_starGiftCollection.collection_id, i + 1);
        }
    }

    public final void f(boolean z) {
        ot0 ot0Var = this.h;
        if (ot0Var == null || this.n == null) {
            return;
        }
        ot0Var.m(z);
        e();
    }

    public final boolean g() {
        ArrayList arrayList;
        kfb kfbVar;
        la9 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (kfbVar = currentPage.e) == null || !kfbVar.l(currentPage.L)) {
            return (!this.T || (arrayList = this.W) == null || arrayList.equals(getCollectionIds())) ? false : true;
        }
        return true;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - cz6.z(this.H, Math.max(an.M(240.0f), this.c0) + (-r0.getTop()), 1);
        if (this.c0 < an.M(240.0f)) {
            translationY += Math.min(an.M(240.0f) - this.c0, an.M(this.H));
        }
        return (int) (an.M(this.H) - translationY);
    }

    public kfb getCurrentList() {
        la9 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public pn9 getCurrentListView() {
        la9 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public la9 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (la9) currentView;
    }

    public int getGiftsCount() {
        int i;
        kfb kfbVar;
        int i2;
        la9 currentPage = getCurrentPage();
        kfb kfbVar2 = this.d;
        if (currentPage == null || (kfbVar = currentPage.e) == kfbVar2) {
            if (kfbVar2 != null && (i = kfbVar2.n) > 0) {
                return i;
            }
        } else if (kfbVar != null && (i2 = kfbVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            TLRPC.UserFull c2 = wp7.w1(i3).c2(j);
            if (c2 != null) {
                return c2.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull P0 = wp7.w1(i3).P0(-j);
        if (P0 != null) {
            return P0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        kfb kfbVar = this.d;
        if (kfbVar != null && !kfbVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < kfbVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) kfbVar.l.get(i2)).gift.getDocument();
                if (document != null && hashSet.add(Long.valueOf(document.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(document.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        ot0 ot0Var = this.h;
        float f = 0.0f;
        if (ot0Var.getViewPages() != null) {
            for (View view : ot0Var.getViewPages()) {
                if (view instanceof la9) {
                    f = (((la9) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        pne pneVar = this.n;
        if (pneVar != null) {
            return pneVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.T) {
            return true;
        }
        la9 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public final void i(ege egeVar, String str) {
        p66 p66Var;
        w66 w66Var = this.N;
        if (w66Var != null && (p66Var = w66Var.m) != null) {
            p66Var.setSoftInputMode(48);
        }
        dl.O(getContext(), this.a, oo6.M0(str != null ? 2131750093 : 2131749973, null), str != null ? null : oo6.M0(2131749974, null), oo6.M0(2131749975, null), str, 12, oo6.M0(str != null ? 2131751258 : 2131751676, null), this.f, new r92(egeVar, (byte) 2));
    }

    public final void j() {
        la9 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(go0 go0Var, jo0 jo0Var) {
        l69 l69Var = this.y;
        if (l69Var == null) {
            return;
        }
        eo0 c = go0Var.c(l69Var, jo0Var, false);
        c.r(an.M(8.0f));
        c.s(an.M(22.0f));
        l69Var.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.T != z) {
            pne pneVar = this.n;
            if (z) {
                this.W = getCollectionIds();
            } else if (!z2 && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.W;
                jfb jfbVar = this.e;
                jfbVar.l(arrayList3);
                f(false);
                la9 currentPage = getCurrentPage();
                if (currentPage != null) {
                    int f = currentPage.d ? jfbVar.f(currentPage.e.d) + 1 : 0;
                    pneVar.g(0.0f, f, f);
                }
            }
            this.T = z;
            boolean h = h();
            t0b t0bVar = ((vxa) this).e0;
            t0bVar.setReorderSaveShown(h);
            t0bVar.L1(true);
            t0bVar.W0();
            pneVar.setReordering(z);
            if (z) {
                return;
            }
            r99 r99Var = this.V;
            an.r(r99Var);
            if (z2 && ((arrayList2 = this.W) == null || !arrayList2.equals(getCollectionIds()))) {
                an.h3(r99Var);
            }
            this.W = null;
        }
    }

    public final boolean n(int i) {
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            jfb jfbVar = this.e;
            if (i2 < jfbVar.d().size()) {
                kfb e = (i2 < 0 || i2 >= jfbVar.d().size()) ? null : jfbVar.e(((TL_stars.TL_starGiftCollection) jfbVar.d().get(i2)).collection_id);
                if (e != null) {
                    return e.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void o() {
        float nextPositionAlpha;
        t41 t41Var;
        ot0 ot0Var = this.h;
        if (ot0Var != null) {
            if (ot0Var.getCurrentPosition() == ot0Var.getNextPosition()) {
                nextPositionAlpha = n(ot0Var.getCurrentPosition()) ? 1.0f : 0.0f;
            } else {
                nextPositionAlpha = (ot0Var.getNextPositionAlpha() * (n(ot0Var.getNextPosition()) ? 1.0f : 0.0f)) + (ot0Var.getCurrentPositionAlpha() * (n(ot0Var.getCurrentPosition()) ? 1.0f : 0.0f));
            }
            FrameLayout frameLayout = this.r;
            float z = cz6.z(this.H, (-frameLayout.getTop()) + this.c0, 1);
            float M = ((an.M(68.0f) + 2) * nextPositionAlpha) + z;
            boolean z2 = this.c0 > an.M(184.0f);
            bp0 bp0Var = this.a0;
            bp0Var.a(z2, true);
            float f = bp0Var.e;
            float V1 = an.V1(an.M(60.0f) + z, (an.M(16.0f) * nextPositionAlpha) + z, f);
            float f2 = (1.0f - nextPositionAlpha) * f;
            this.L.setTranslationY(an.V1(an.M(60.0f) + M, M, f) - an.M(200.0f));
            frameLayout.setTranslationY(V1 - this.b0);
            frameLayout.setAlpha(f2);
            frameLayout.setVisibility(f2 <= 0.0f ? 4 : 0);
            this.x.i((!this.e.h() || ot0Var.getPositionAnimated() < 0.5f) ? this.s : this.w, true, true);
            p51 p51Var = p51.x;
            if (p51Var == null || (t41Var = p51Var.e) == null) {
                return;
            }
            t41Var.updatePosition();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        q28.f(i).b(this, q28.M3);
        q28.f(i).b(this, q28.N3);
        q28.f(i).b(this, 2);
        la9 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        kfb kfbVar = this.d;
        if (kfbVar != null) {
            kfbVar.o = true;
            kfbVar.a();
        }
        jfb jfbVar = this.e;
        if (jfbVar != null) {
            jfbVar.j = true;
            jfbVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        la9 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        q28.f(i).n(this, q28.M3);
        q28.f(i).n(this, q28.N3);
        q28.f(i).n(this, 2);
        kfb kfbVar = this.d;
        if (kfbVar != null) {
            kfbVar.o = false;
        }
        jfb jfbVar = this.e;
        if (jfbVar != null) {
            jfbVar.j = false;
        }
    }

    public final void p() {
        y71 y71Var = this.x;
        y71Var.updateColors();
        int i = fqd.xi;
        bqd bqdVar = this.f;
        int i1 = ((vxa) this).e0.i1(fqd.u0(i, bqdVar));
        if (!(y71Var.getBackground() instanceof ShapeDrawable)) {
            y71Var.setBackground(fqd.Z(an.M(19.0f), i1));
        } else if (((ShapeDrawable) y71Var.getBackground()).getPaint().getColor() != i1) {
            fqd.B1(i1, y71Var.getBackground());
            y71Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    la9 la9Var = (la9) view;
                    bqd bqdVar2 = la9Var.c;
                    if (la9Var.r != null) {
                        la9Var.w.setTextColor(fqd.u0(fqd.A6, bqdVar2));
                        la9Var.x.setTextColor(fqd.u0(fqd.xi, bqdVar2));
                    } else {
                        la9Var.I.setTextColor(fqd.u0(fqd.A6, bqdVar2));
                        la9Var.J.setTextColor(fqd.u0(fqd.s6, bqdVar2));
                        la9Var.K.updateColors();
                    }
                }
            }
        }
        this.J.setTextColor(fqd.u0(fqd.d5, bqdVar));
    }

    public final void q() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof la9) {
                la9 la9Var = (la9) view;
                za zaVar = la9Var.f;
                int paddingTop = zaVar.getPaddingTop();
                la9Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    an.K(zaVar, new x99(la9Var, paddingTop2, b));
                }
            }
        }
    }

    public final void r() {
        boolean z = !this.e.d().isEmpty() || b();
        ot0 ot0Var = this.h;
        if (ot0Var.getViewPages() != null) {
            for (View view : ot0Var.getViewPages()) {
                if (view instanceof la9) {
                    ((la9) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        pne pneVar = this.n;
        if (pneVar == null) {
            return;
        }
        float min = Math.min(this.P, getTabsHeight() - an.M(42.0f));
        float l = Utilities.l(an.B1(min - this.P, -an.M(42.0f), 0.0f));
        float V1 = an.V1(0.9f, 1.0f, l);
        pneVar.setTranslationY(min);
        pneVar.setScaleX(V1);
        pneVar.setScaleY(V1);
        ot0 ot0Var = this.h;
        if (ot0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : ot0Var.getViewPages()) {
                if (view instanceof la9) {
                    f += ((la9) view).M ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        pneVar.setAlpha(lzg.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.b0 != i) {
            this.b0 = i;
            o();
        }
    }

    public void setGlassEngine(da5 da5Var) {
        this.S = da5Var;
        ot0 ot0Var = this.h;
        da5Var.c(ot0Var);
        for (View view : ot0Var.getViewPages()) {
            if (view instanceof la9) {
                da5Var.b(((la9) view).f);
            }
        }
    }

    public void setPaddingTop(int i) {
        if (this.P != i) {
            this.P = i;
            q();
            s();
            o();
        }
    }

    public void setReordering(boolean z) {
        la9 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.setReordering(z);
        }
    }

    public void setReorderingCollections(boolean z) {
        m(z, true);
    }

    public void setVisibleHeight(int i) {
        this.c0 = i;
        o();
        ot0 ot0Var = this.h;
        if (ot0Var != null) {
            for (View view : ot0Var.getViewPages()) {
                if (view instanceof la9) {
                    ((la9) view).setVisibleHeight(this.c0);
                }
            }
        }
    }
}
