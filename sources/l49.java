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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class l49 extends FrameLayout implements ax7 {
    public static final HashMap d0 = new HashMap();
    public byte H;
    public final LinearLayout I;
    public final TextView J;
    public final ki2 K;
    public final FrameLayout L;
    public int M;
    public h16 N;
    public SpannableStringBuilder O;
    public int P;
    public int Q;
    public int R;
    public d65 S;
    public boolean T;
    public int U;
    public final o39 V;
    public ArrayList W;
    public final e a;
    public final fo0 a0;
    public final int b;
    public int b0;
    public final long c;
    public int c0;
    public final y6b d;
    public final x6b e;
    public final ule f;
    public final qs0 h;
    public final pjf n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final w61 x;
    public final sn8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l49(e eVar, Context context, int i, long j, ule uleVar, kn0 kn0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.M = -1;
        eqa eqaVar = (eqa) this;
        this.V = new o39(eqaVar, (byte) 0);
        this.a0 = new fo0(0, new s39(eqaVar), i63.h, 380L, true);
        this.c0 = nm.q.y;
        this.a = eVar;
        this.b = i;
        if (gj3.B(j2)) {
            TLRPC.EncryptedChat c1 = mk7.w1(i).c1(Integer.valueOf((int) (4294967295L & j2)));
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
        h7b.v(i, false).M(j3);
        y6b D = h7b.v(i, false).D(j3, true);
        this.d = D;
        x6b C = h7b.v(i, false).C(j3, true);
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
        this.f = uleVar;
        qs0 qs0Var = new qs0(eqaVar, context, uleVar, eVar, (byte) 1);
        this.h = qs0Var;
        qs0Var.setAllowDisallowInterceptTouch(true);
        qs0Var.setAdapter(new v39(eqaVar, i, uleVar));
        addView(qs0Var, euh.e(-1, -1, ex7.D1));
        pjf l = qs0Var.l(10, true);
        this.n = l;
        l.i(yle.pi, yle.A6, yle.ni, yle.qi, yle.m8);
        l.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        l.setClipToPadding(false);
        l.r = 12;
        l.setPreTabClick(new s39(eqaVar));
        l.setOnTabLongClick(new wh(eqaVar, eVar, i, context, uleVar));
        addView(l, euh.e(-1, 42, 48));
        sn8 sn8Var = new sn8(context);
        this.y = sn8Var;
        in0 c = kn0Var.c(sn8Var, new bn0(yle.X5, uleVar), false);
        c.r(nm.M(8.0f));
        c.s(nm.M(22.0f));
        sn8Var.setBackground(c);
        u0i.b(sn8Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = euh.e(-1, 60, 87);
        e.bottomMargin += nm.n;
        addView(frameLayout, e);
        frameLayout.addView(sn8Var, euh.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = yle.c6;
        qw9 W = yle.W(yle.u0(i3, uleVar), 24, 24);
        wme M = ane.M(i3);
        linearLayout.setBackground(W);
        ane.j(linearLayout, W, null, M, uleVar);
        ki2 ki2Var = new ki2(24, uleVar, context);
        this.K = ki2Var;
        ki2Var.b(yle.b7, yle.d7, yle.e7);
        ki2Var.setDrawUnchecked(true);
        ki2Var.a(false, false);
        ki2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(ki2Var, euh.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.J = textView;
        ane.X(textView, yle.d5, uleVar);
        eu2.q(14.0f, 1, 2131750135, textView, null);
        linearLayout.addView(textView, euh.t(-2, -2, 16, 9, 0, 0, 0));
        sn8Var.addView(linearLayout, euh.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        u0i.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new yf((Object) eqaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            ki2Var.a(bool.booleanValue(), false);
        }
        k2d b2 = mk7.w1(i).b2(Long.valueOf(j3));
        boolean z = j3 < 0 || !(b2 == null || faf.D(b2) || faf.v(b2));
        if (!z) {
            str = null;
            i2 = 2131746199;
        } else {
            if (j3 >= 0) {
                str2 = fj6.a0(null, null, 2131746197, gj3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new to2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(fj6.M0(2131746206, null)));
                spannableStringBuilder2.setSpan(new to2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                w61 w61Var = new w61(uleVar, context, true);
                this.x = w61Var;
                w61Var.setUseWrapContent(true);
                w61Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                w61Var.setRoundRadius(nm.M(19.0f));
                w61Var.i(spannableStringBuilder, false, true);
                w61Var.setStateListAnimator(null);
                sn8Var.addView(w61Var, euh.e(-2, -1, 17));
                sn8Var.setOnClickListener(new t39(eqaVar, z, i, (byte) 0));
                w61Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
                this.H = (byte) 60;
                addView(frameLayout2, euh.e(-1, ex7.d3, 87));
                p();
                r();
            }
            i2 = 2131746198;
            str = null;
        }
        str2 = fj6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new to2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(fj6.M0(2131746206, null)));
        spannableStringBuilder22.setSpan(new to2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        w61 w61Var2 = new w61(uleVar, context, true);
        this.x = w61Var2;
        w61Var2.setUseWrapContent(true);
        w61Var2.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        w61Var2.setRoundRadius(nm.M(19.0f));
        w61Var2.i(spannableStringBuilder3, false, true);
        w61Var2.setStateListAnimator(null);
        sn8Var.addView(w61Var2, euh.e(-2, -1, 17));
        sn8Var.setOnClickListener(new t39(eqaVar, z, i, (byte) 0));
        w61Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
        this.H = (byte) 60;
        addView(frameLayout2, euh.e(-1, ex7.d3, 87));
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
            arrayList.add(Integer.valueOf(((atc) obj).collection_id));
        }
        return arrayList;
    }

    public static void l(a8 a8Var, final y6b y6bVar, final Runnable runnable, final int i) {
        a8Var.setOnClickListener(new View.OnClickListener() { // from class: p39
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                y6b y6bVar2 = y6b.this;
                y6bVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(y6bVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = y6bVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    y6bVar2.g = i4;
                    y6bVar2.k(true);
                }
                runnable.run();
            }
        });
        a8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: q39
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                y6b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        y6b y6bVar;
        i49 currentPage = getCurrentPage();
        if (currentPage == null || (y6bVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = y6bVar.d;
        new dca(this.a, this.c, i, new b81((Object) this, i, (Object) currentPage, (byte) 4)).show();
    }

    public final boolean b() {
        x6b x6bVar = this.e;
        return x6bVar.h() && x6bVar.d().size() < mk7.w1(this.b).r4.G.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == t9f.h(i).e() : qe2.w(5, mk7.w1(i).O0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.M3;
        LinearLayout linearLayout = this.I;
        w61 w61Var = this.x;
        long j = this.c;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                w61Var.setVisibility(d() ? 8 : 0);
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
        if (i == ex7.N3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                r();
                return;
            }
            return;
        }
        if (i == 2) {
            w61Var.setVisibility(d() ? 8 : 0);
            linearLayout.setVisibility(d() ? 0 : 8);
            this.H = (byte) 60;
            setVisibleHeight(this.c0);
        }
    }

    public final void e() {
        atc atcVar;
        if (this.U > 0) {
            ArrayList d = this.e.d();
            int i = 0;
            while (true) {
                if (i >= d.size()) {
                    i = -1;
                    atcVar = null;
                    break;
                } else {
                    if (((atc) d.get(i)).collection_id == this.U) {
                        atcVar = (atc) d.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i < 0 || atcVar == null) {
                return;
            }
            this.U = 0;
            this.n.f(atcVar.collection_id, i + 1);
        }
    }

    public final void f(boolean z) {
        qs0 qs0Var = this.h;
        if (qs0Var == null || this.n == null) {
            return;
        }
        qs0Var.n(z);
        e();
    }

    public final boolean g() {
        ArrayList arrayList;
        y6b y6bVar;
        i49 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (y6bVar = currentPage.e) == null || !y6bVar.l(currentPage.L)) {
            return (!this.T || (arrayList = this.W) == null || arrayList.equals(getCollectionIds())) ? false : true;
        }
        return true;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - zt6.A(this.H, Math.max(nm.M(240.0f), this.c0) + (-r0.getTop()), 1);
        if (this.c0 < nm.M(240.0f)) {
            translationY += Math.min(nm.M(240.0f) - this.c0, nm.M(this.H));
        }
        return (int) (nm.M(this.H) - translationY);
    }

    public y6b getCurrentList() {
        i49 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public ch9 getCurrentListView() {
        i49 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public i49 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (i49) currentView;
    }

    public int getGiftsCount() {
        int i;
        y6b y6bVar;
        int i2;
        i49 currentPage = getCurrentPage();
        y6b y6bVar2 = this.d;
        if (currentPage == null || (y6bVar = currentPage.e) == y6bVar2) {
            if (y6bVar2 != null && (i = y6bVar2.n) > 0) {
                return i;
            }
        } else if (y6bVar != null && (i2 = y6bVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            l2d c2 = mk7.w1(i3).c2(j);
            if (c2 != null) {
                return c2.stargifts_count;
            }
            return 0;
        }
        dxb P0 = mk7.w1(i3).P0(-j);
        if (P0 != null) {
            return P0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        y6b y6bVar = this.d;
        if (y6bVar != null && !y6bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < y6bVar.l.size(); i2++) {
                TLRPC.Document document = ((voc) y6bVar.l.get(i2)).gift.getDocument();
                if (document != null && hashSet.add(Long.valueOf(document.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(document.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        qs0 qs0Var = this.h;
        float f = 0.0f;
        if (qs0Var.getViewPages() != null) {
            for (View view : qs0Var.getViewPages()) {
                if (view instanceof i49) {
                    f = (((i49) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        pjf pjfVar = this.n;
        if (pjfVar != null) {
            return pjfVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.T) {
            return true;
        }
        i49 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public final void i(ubf ubfVar, String str) {
        a16 a16Var;
        h16 h16Var = this.N;
        if (h16Var != null && (a16Var = h16Var.m) != null) {
            a16Var.setSoftInputMode(48);
        }
        qk.O(getContext(), this.a, fj6.M0(str != null ? 2131750093 : 2131749973, null), str != null ? null : fj6.M0(2131749974, null), fj6.M0(2131749975, null), str, 12, fj6.M0(str != null ? 2131751258 : 2131751676, null), this.f, new t72(ubfVar, (byte) 2));
    }

    public final void j() {
        i49 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(kn0 kn0Var, nn0 nn0Var) {
        sn8 sn8Var = this.y;
        if (sn8Var == null) {
            return;
        }
        in0 c = kn0Var.c(sn8Var, nn0Var, false);
        c.r(nm.M(8.0f));
        c.s(nm.M(22.0f));
        sn8Var.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.T != z) {
            pjf pjfVar = this.n;
            if (z) {
                this.W = getCollectionIds();
            } else if (!z2 && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.W;
                x6b x6bVar = this.e;
                x6bVar.l(arrayList3);
                f(false);
                i49 currentPage = getCurrentPage();
                if (currentPage != null) {
                    int f = currentPage.d ? x6bVar.f(currentPage.e.d) + 1 : 0;
                    pjfVar.g(0.0f, f, f);
                }
            }
            this.T = z;
            boolean h = h();
            nsa nsaVar = ((eqa) this).e0;
            nsaVar.setReorderSaveShown(h);
            nsaVar.M1(true);
            nsaVar.X0();
            pjfVar.setReordering(z);
            if (z) {
                return;
            }
            o39 o39Var = this.V;
            nm.r(o39Var);
            if (z2 && ((arrayList2 = this.W) == null || !arrayList2.equals(getCollectionIds()))) {
                nm.h3(o39Var);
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
            x6b x6bVar = this.e;
            if (i2 < x6bVar.d().size()) {
                y6b e = (i2 < 0 || i2 >= x6bVar.d().size()) ? null : x6bVar.e(((atc) x6bVar.d().get(i2)).collection_id);
                if (e != null) {
                    return e.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void o() {
        float nextPositionAlpha;
        t31 t31Var;
        qs0 qs0Var = this.h;
        if (qs0Var != null) {
            if (qs0Var.getCurrentPosition() == qs0Var.getNextPosition()) {
                nextPositionAlpha = n(qs0Var.getCurrentPosition()) ? 1.0f : 0.0f;
            } else {
                nextPositionAlpha = (qs0Var.getNextPositionAlpha() * (n(qs0Var.getNextPosition()) ? 1.0f : 0.0f)) + (qs0Var.getCurrentPositionAlpha() * (n(qs0Var.getCurrentPosition()) ? 1.0f : 0.0f));
            }
            FrameLayout frameLayout = this.r;
            float A = zt6.A(this.H, (-frameLayout.getTop()) + this.c0, 1);
            float M = ((nm.M(68.0f) + 2) * nextPositionAlpha) + A;
            boolean z = this.c0 > nm.M(184.0f);
            fo0 fo0Var = this.a0;
            fo0Var.a(z, true);
            float f = fo0Var.e;
            float V1 = nm.V1(nm.M(60.0f) + A, (nm.M(16.0f) * nextPositionAlpha) + A, f);
            float f2 = (1.0f - nextPositionAlpha) * f;
            this.L.setTranslationY(nm.V1(nm.M(60.0f) + M, M, f) - nm.M(200.0f));
            frameLayout.setTranslationY(V1 - this.b0);
            frameLayout.setAlpha(f2);
            frameLayout.setVisibility(f2 <= 0.0f ? 4 : 0);
            this.x.i((!this.e.h() || qs0Var.getPositionAnimated() < 0.5f) ? this.s : this.w, true, true);
            o41 o41Var = o41.x;
            if (o41Var == null || (t31Var = o41Var.e) == null) {
                return;
            }
            t31Var.updatePosition();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        ex7.f(i).b(this, ex7.M3);
        ex7.f(i).b(this, ex7.N3);
        ex7.f(i).b(this, 2);
        i49 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        y6b y6bVar = this.d;
        if (y6bVar != null) {
            y6bVar.o = true;
            y6bVar.a();
        }
        x6b x6bVar = this.e;
        if (x6bVar != null) {
            x6bVar.j = true;
            x6bVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        i49 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        ex7.f(i).n(this, ex7.M3);
        ex7.f(i).n(this, ex7.N3);
        ex7.f(i).n(this, 2);
        y6b y6bVar = this.d;
        if (y6bVar != null) {
            y6bVar.o = false;
        }
        x6b x6bVar = this.e;
        if (x6bVar != null) {
            x6bVar.j = false;
        }
    }

    public final void p() {
        w61 w61Var = this.x;
        w61Var.updateColors();
        int i = yle.xi;
        ule uleVar = this.f;
        int j1 = ((eqa) this).e0.j1(yle.u0(i, uleVar));
        if (!(w61Var.getBackground() instanceof ShapeDrawable)) {
            w61Var.setBackground(yle.Z(nm.M(19.0f), j1));
        } else if (((ShapeDrawable) w61Var.getBackground()).getPaint().getColor() != j1) {
            yle.B1(j1, w61Var.getBackground());
            w61Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    i49 i49Var = (i49) view;
                    ule uleVar2 = i49Var.c;
                    if (i49Var.r != null) {
                        i49Var.w.setTextColor(yle.u0(yle.A6, uleVar2));
                        i49Var.x.setTextColor(yle.u0(yle.xi, uleVar2));
                    } else {
                        i49Var.I.setTextColor(yle.u0(yle.A6, uleVar2));
                        i49Var.J.setTextColor(yle.u0(yle.s6, uleVar2));
                        i49Var.K.updateColors();
                    }
                }
            }
        }
        this.J.setTextColor(yle.u0(yle.d5, uleVar));
    }

    public final void q() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof i49) {
                i49 i49Var = (i49) view;
                xa xaVar = i49Var.f;
                int paddingTop = xaVar.getPaddingTop();
                i49Var.h();
                int paddingTop2 = paddingTop - xaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    nm.K(xaVar, new u39(i49Var, paddingTop2, b));
                }
            }
        }
    }

    public final void r() {
        boolean z = !this.e.d().isEmpty() || b();
        qs0 qs0Var = this.h;
        if (qs0Var.getViewPages() != null) {
            for (View view : qs0Var.getViewPages()) {
                if (view instanceof i49) {
                    ((i49) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        pjf pjfVar = this.n;
        if (pjfVar == null) {
            return;
        }
        float min = Math.min(this.P, getTabsHeight() - nm.M(42.0f));
        float l = Utilities.l(nm.B1(min - this.P, -nm.M(42.0f), 0.0f));
        float V1 = nm.V1(0.9f, 1.0f, l);
        pjfVar.setTranslationY(min);
        pjfVar.setScaleX(V1);
        pjfVar.setScaleY(V1);
        qs0 qs0Var = this.h;
        if (qs0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : qs0Var.getViewPages()) {
                if (view instanceof i49) {
                    f += ((i49) view).M ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        pjfVar.setAlpha(mvh.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.b0 != i) {
            this.b0 = i;
            o();
        }
    }

    public void setGlassEngine(d65 d65Var) {
        this.S = d65Var;
        qs0 qs0Var = this.h;
        d65Var.c(qs0Var);
        for (View view : qs0Var.getViewPages()) {
            if (view instanceof i49) {
                d65Var.b(((i49) view).f);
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
        i49 currentPage = getCurrentPage();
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
        qs0 qs0Var = this.h;
        if (qs0Var != null) {
            for (View view : qs0Var.getViewPages()) {
                if (view instanceof i49) {
                    ((i49) view).setVisibleHeight(this.c0);
                }
            }
        }
    }
}
