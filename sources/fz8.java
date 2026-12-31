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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class fz8 extends FrameLayout implements ss7 {
    public static final HashMap d0 = new HashMap();
    public byte H;
    public final LinearLayout I;
    public final TextView J;
    public final xg2 K;
    public final FrameLayout L;
    public int M;
    public wx5 N;
    public SpannableStringBuilder O;
    public int P;
    public int Q;
    public int R;
    public j35 S;
    public boolean T;
    public int U;
    public final jy8 V;
    public ArrayList W;
    public final e a;
    public final zn0 a0;
    public final int b;
    public int b0;
    public final long c;
    public int c0;
    public final c0b d;
    public final b0b e;
    public final wue f;
    public final hs0 h;
    public final trf n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final k61 x;
    public final yi8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fz8(e eVar, Context context, int i, long j, wue wueVar, en0 en0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.M = -1;
        sja sjaVar = (sja) this;
        this.V = new jy8(sjaVar, (byte) 0);
        this.a0 = new zn0(0, new my8(sjaVar), t43.h, 380L, true);
        this.c0 = pm.q.y;
        this.a = eVar;
        this.b = i;
        if (nth.B(j2)) {
            TLRPC.EncryptedChat c1 = gg7.w1(i).c1(Integer.valueOf((int) (4294967295L & j2)));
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
        l0b.v(i, false).M(j3);
        c0b D = l0b.v(i, false).D(j3, true);
        this.d = D;
        b0b C = l0b.v(i, false).C(j3, true);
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
        this.f = wueVar;
        hs0 hs0Var = new hs0(sjaVar, context, wueVar, eVar, (byte) 1);
        this.h = hs0Var;
        hs0Var.setAllowDisallowInterceptTouch(true);
        hs0Var.setAdapter(new qy8(sjaVar, i, wueVar));
        addView(hs0Var, g2i.e(-1, -1, ws7.D1));
        trf k = hs0Var.k(10, true);
        this.n = k;
        k.i(ave.pi, ave.A6, ave.ni, ave.qi, ave.m8);
        k.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        k.setClipToPadding(false);
        k.r = 12;
        k.setPreTabClick(new my8(sjaVar));
        k.setOnTabLongClick(new yh(sjaVar, eVar, i, context, wueVar));
        addView(k, g2i.e(-1, 42, 48));
        yi8 yi8Var = new yi8(context);
        this.y = yi8Var;
        cn0 c = en0Var.c(yi8Var, new vm0(ave.X5, wueVar), false);
        c.r(pm.M(8.0f));
        c.s(pm.M(22.0f));
        yi8Var.setBackground(c);
        u8i.b(yi8Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = g2i.e(-1, 60, 87);
        e.bottomMargin += pm.n;
        addView(frameLayout, e);
        frameLayout.addView(yi8Var, g2i.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = ave.c6;
        rq9 W = ave.W(ave.u0(i3, wueVar), 24, 24);
        xve M = bwe.M(i3);
        linearLayout.setBackground(W);
        bwe.j(linearLayout, W, null, M, wueVar);
        xg2 xg2Var = new xg2(24, wueVar, context);
        this.K = xg2Var;
        xg2Var.b(ave.b7, ave.d7, ave.e7);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(false, false);
        xg2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(xg2Var, g2i.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.J = textView;
        bwe.X(textView, ave.d5, wueVar);
        os2.q(14.0f, 1, 2131750135, textView, null);
        linearLayout.addView(textView, g2i.t(-2, -2, 16, 9, 0, 0, 0));
        yi8Var.addView(linearLayout, g2i.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        u8i.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new ag((Object) sjaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            xg2Var.a(bool.booleanValue(), false);
        }
        s8d b2 = gg7.w1(i).b2(Long.valueOf(j3));
        boolean z = j3 < 0 || !(b2 == null || iif.D(b2) || iif.v(b2));
        if (!z) {
            str = null;
            i2 = 2131746199;
        } else {
            if (j3 >= 0) {
                str2 = rf6.a0(null, null, 2131746197, nth.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new fn2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(rf6.M0(2131746206, null)));
                spannableStringBuilder2.setSpan(new fn2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                k61 k61Var = new k61(wueVar, context, true);
                this.x = k61Var;
                k61Var.setUseWrapContent(true);
                k61Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                k61Var.setRoundRadius(pm.M(19.0f));
                k61Var.i(spannableStringBuilder, false, true);
                k61Var.setStateListAnimator(null);
                yi8Var.addView(k61Var, g2i.e(-2, -1, 17));
                yi8Var.setOnClickListener(new oy8(sjaVar, z, i, (byte) 0));
                k61Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
                this.H = (byte) 60;
                addView(frameLayout2, g2i.e(-1, ws7.d3, 87));
                p();
                r();
            }
            i2 = 2131746198;
            str = null;
        }
        str2 = rf6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new fn2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(rf6.M0(2131746206, null)));
        spannableStringBuilder22.setSpan(new fn2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        k61 k61Var2 = new k61(wueVar, context, true);
        this.x = k61Var2;
        k61Var2.setUseWrapContent(true);
        k61Var2.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        k61Var2.setRoundRadius(pm.M(19.0f));
        k61Var2.i(spannableStringBuilder3, false, true);
        k61Var2.setStateListAnimator(null);
        yi8Var.addView(k61Var2, g2i.e(-2, -1, 17));
        yi8Var.setOnClickListener(new oy8(sjaVar, z, i, (byte) 0));
        k61Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
        this.H = (byte) 60;
        addView(frameLayout2, g2i.e(-1, ws7.d3, 87));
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
            arrayList.add(Integer.valueOf(((kxc) obj).collection_id));
        }
        return arrayList;
    }

    public static void l(c8 c8Var, final c0b c0bVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() { // from class: ky8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c0b c0bVar2 = c0b.this;
                c0bVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(c0bVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = c0bVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    c0bVar2.g = i4;
                    c0bVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: ly8
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                c0b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        c0b c0bVar;
        cz8 currentPage = getCurrentPage();
        if (currentPage == null || (c0bVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = c0bVar.d;
        new d6a(this.a, this.c, i, new p71((Object) this, i, (Object) currentPage, (byte) 4)).show();
    }

    public final boolean b() {
        b0b b0bVar = this.e;
        return b0bVar.h() && b0bVar.d().size() < gg7.w1(this.b).r4.G.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == zhf.h(i).e() : gd2.w(5, gg7.w1(i).O0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.M3;
        LinearLayout linearLayout = this.I;
        k61 k61Var = this.x;
        long j = this.c;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                k61Var.setVisibility(d() ? 8 : 0);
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
        if (i == ws7.N3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                r();
                return;
            }
            return;
        }
        if (i == 2) {
            k61Var.setVisibility(d() ? 8 : 0);
            linearLayout.setVisibility(d() ? 0 : 8);
            this.H = (byte) 60;
            setVisibleHeight(this.c0);
        }
    }

    public final void e() {
        kxc kxcVar;
        if (this.U > 0) {
            ArrayList d = this.e.d();
            int i = 0;
            while (true) {
                if (i >= d.size()) {
                    i = -1;
                    kxcVar = null;
                    break;
                } else {
                    if (((kxc) d.get(i)).collection_id == this.U) {
                        kxcVar = (kxc) d.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i < 0 || kxcVar == null) {
                return;
            }
            this.U = 0;
            this.n.f(kxcVar.collection_id, i + 1);
        }
    }

    public final void f(boolean z) {
        hs0 hs0Var = this.h;
        if (hs0Var == null || this.n == null) {
            return;
        }
        hs0Var.l(z);
        e();
    }

    public final boolean g() {
        ArrayList arrayList;
        c0b c0bVar;
        cz8 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (c0bVar = currentPage.e) == null || !c0bVar.l(currentPage.L)) {
            return (!this.T || (arrayList = this.W) == null || arrayList.equals(getCollectionIds())) ? false : true;
        }
        return true;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - zo6.A(this.H, Math.max(pm.M(240.0f), this.c0) + (-r0.getTop()), 1);
        if (this.c0 < pm.M(240.0f)) {
            translationY += Math.min(pm.M(240.0f) - this.c0, pm.M(this.H));
        }
        return (int) (pm.M(this.H) - translationY);
    }

    public c0b getCurrentList() {
        cz8 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public rb9 getCurrentListView() {
        cz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public cz8 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (cz8) currentView;
    }

    public int getGiftsCount() {
        int i;
        c0b c0bVar;
        int i2;
        cz8 currentPage = getCurrentPage();
        c0b c0bVar2 = this.d;
        if (currentPage == null || (c0bVar = currentPage.e) == c0bVar2) {
            if (c0bVar2 != null && (i = c0bVar2.n) > 0) {
                return i;
            }
        } else if (c0bVar != null && (i2 = c0bVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            t8d c2 = gg7.w1(i3).c2(j);
            if (c2 != null) {
                return c2.stargifts_count;
            }
            return 0;
        }
        lqb P0 = gg7.w1(i3).P0(-j);
        if (P0 != null) {
            return P0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        c0b c0bVar = this.d;
        if (c0bVar != null && !c0bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < c0bVar.l.size(); i2++) {
                TLRPC.Document b = roe.b(((etc) c0bVar.l.get(i2)).gift);
                if (b != null && hashSet.add(Long.valueOf(b.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(b.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        hs0 hs0Var = this.h;
        float f = 0.0f;
        if (hs0Var.getViewPages() != null) {
            for (View view : hs0Var.getViewPages()) {
                if (view instanceof cz8) {
                    f = (((cz8) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        trf trfVar = this.n;
        if (trfVar != null) {
            return trfVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.T) {
            return true;
        }
        cz8 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public final void i(yjf yjfVar, String str) {
        px5 px5Var;
        wx5 wx5Var = this.N;
        if (wx5Var != null && (px5Var = wx5Var.m) != null) {
            px5Var.setSoftInputMode(48);
        }
        sk.O(getContext(), this.a, rf6.M0(str != null ? 2131750093 : 2131749973, null), str != null ? null : rf6.M0(2131749974, null), rf6.M0(2131749975, null), str, 12, rf6.M0(str != null ? 2131751258 : 2131751676, null), this.f, new o62(yjfVar, (byte) 2));
    }

    public final void j() {
        cz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(en0 en0Var, hn0 hn0Var) {
        yi8 yi8Var = this.y;
        if (yi8Var == null) {
            return;
        }
        cn0 c = en0Var.c(yi8Var, hn0Var, false);
        c.r(pm.M(8.0f));
        c.s(pm.M(22.0f));
        yi8Var.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.T != z) {
            trf trfVar = this.n;
            if (z) {
                this.W = getCollectionIds();
            } else if (!z2 && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.W;
                b0b b0bVar = this.e;
                b0bVar.l(arrayList3);
                f(false);
                cz8 currentPage = getCurrentPage();
                if (currentPage != null) {
                    int f = currentPage.d ? b0bVar.f(currentPage.e.d) + 1 : 0;
                    trfVar.g(0.0f, f, f);
                }
            }
            this.T = z;
            boolean h = h();
            tla tlaVar = ((sja) this).e0;
            tlaVar.setReorderSaveShown(h);
            tlaVar.M1(true);
            tlaVar.X0();
            trfVar.setReordering(z);
            if (z) {
                return;
            }
            jy8 jy8Var = this.V;
            pm.r(jy8Var);
            if (z2 && ((arrayList2 = this.W) == null || !arrayList2.equals(getCollectionIds()))) {
                pm.h3(jy8Var);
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
            b0b b0bVar = this.e;
            if (i2 < b0bVar.d().size()) {
                c0b e = (i2 < 0 || i2 >= b0bVar.d().size()) ? null : b0bVar.e(((kxc) b0bVar.d().get(i2)).collection_id);
                if (e != null) {
                    return e.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void o() {
        float nextPositionAlpha;
        h31 h31Var;
        hs0 hs0Var = this.h;
        if (hs0Var != null) {
            if (hs0Var.getCurrentPosition() == hs0Var.getNextPosition()) {
                nextPositionAlpha = n(hs0Var.getCurrentPosition()) ? 1.0f : 0.0f;
            } else {
                nextPositionAlpha = (hs0Var.getNextPositionAlpha() * (n(hs0Var.getNextPosition()) ? 1.0f : 0.0f)) + (hs0Var.getCurrentPositionAlpha() * (n(hs0Var.getCurrentPosition()) ? 1.0f : 0.0f));
            }
            FrameLayout frameLayout = this.r;
            float A = zo6.A(this.H, (-frameLayout.getTop()) + this.c0, 1);
            float M = ((pm.M(68.0f) + 2) * nextPositionAlpha) + A;
            boolean z = this.c0 > pm.M(184.0f);
            zn0 zn0Var = this.a0;
            zn0Var.a(z, true);
            float f = zn0Var.e;
            float V1 = pm.V1(pm.M(60.0f) + A, (pm.M(16.0f) * nextPositionAlpha) + A, f);
            float f2 = (1.0f - nextPositionAlpha) * f;
            this.L.setTranslationY(pm.V1(pm.M(60.0f) + M, M, f) - pm.M(200.0f));
            frameLayout.setTranslationY(V1 - this.b0);
            frameLayout.setAlpha(f2);
            frameLayout.setVisibility(f2 <= 0.0f ? 4 : 0);
            this.x.i((!this.e.h() || hs0Var.getPositionAnimated() < 0.5f) ? this.s : this.w, true, true);
            c41 c41Var = c41.x;
            if (c41Var == null || (h31Var = c41Var.e) == null) {
                return;
            }
            h31Var.updatePosition();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        ws7.f(i).b(this, ws7.M3);
        ws7.f(i).b(this, ws7.N3);
        ws7.f(i).b(this, 2);
        cz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        c0b c0bVar = this.d;
        if (c0bVar != null) {
            c0bVar.o = true;
            c0bVar.a();
        }
        b0b b0bVar = this.e;
        if (b0bVar != null) {
            b0bVar.j = true;
            b0bVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        cz8 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        ws7.f(i).n(this, ws7.M3);
        ws7.f(i).n(this, ws7.N3);
        ws7.f(i).n(this, 2);
        c0b c0bVar = this.d;
        if (c0bVar != null) {
            c0bVar.o = false;
        }
        b0b b0bVar = this.e;
        if (b0bVar != null) {
            b0bVar.j = false;
        }
    }

    public final void p() {
        k61 k61Var = this.x;
        k61Var.updateColors();
        int i = ave.xi;
        wue wueVar = this.f;
        int j1 = ((sja) this).e0.j1(ave.u0(i, wueVar));
        if (!(k61Var.getBackground() instanceof ShapeDrawable)) {
            k61Var.setBackground(ave.Z(pm.M(19.0f), j1));
        } else if (((ShapeDrawable) k61Var.getBackground()).getPaint().getColor() != j1) {
            ave.B1(j1, k61Var.getBackground());
            k61Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    cz8 cz8Var = (cz8) view;
                    wue wueVar2 = cz8Var.c;
                    if (cz8Var.r != null) {
                        cz8Var.w.setTextColor(ave.u0(ave.A6, wueVar2));
                        cz8Var.x.setTextColor(ave.u0(ave.xi, wueVar2));
                    } else {
                        cz8Var.I.setTextColor(ave.u0(ave.A6, wueVar2));
                        cz8Var.J.setTextColor(ave.u0(ave.s6, wueVar2));
                        cz8Var.K.updateColors();
                    }
                }
            }
        }
        this.J.setTextColor(ave.u0(ave.d5, wueVar));
    }

    public final void q() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof cz8) {
                cz8 cz8Var = (cz8) view;
                za zaVar = cz8Var.f;
                int paddingTop = zaVar.getPaddingTop();
                cz8Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    pm.K(zaVar, new py8(cz8Var, paddingTop2, b));
                }
            }
        }
    }

    public final void r() {
        boolean z = !this.e.d().isEmpty() || b();
        hs0 hs0Var = this.h;
        if (hs0Var.getViewPages() != null) {
            for (View view : hs0Var.getViewPages()) {
                if (view instanceof cz8) {
                    ((cz8) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        trf trfVar = this.n;
        if (trfVar == null) {
            return;
        }
        float min = Math.min(this.P, getTabsHeight() - pm.M(42.0f));
        float l = Utilities.l(pm.B1(min - this.P, -pm.M(42.0f), 0.0f));
        float V1 = pm.V1(0.9f, 1.0f, l);
        trfVar.setTranslationY(min);
        trfVar.setScaleX(V1);
        trfVar.setScaleY(V1);
        hs0 hs0Var = this.h;
        if (hs0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : hs0Var.getViewPages()) {
                if (view instanceof cz8) {
                    f += ((cz8) view).M ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        trfVar.setAlpha(o3i.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.b0 != i) {
            this.b0 = i;
            o();
        }
    }

    public void setGlassEngine(j35 j35Var) {
        this.S = j35Var;
        hs0 hs0Var = this.h;
        j35Var.c(hs0Var);
        for (View view : hs0Var.getViewPages()) {
            if (view instanceof cz8) {
                j35Var.b(((cz8) view).f);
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
        cz8 currentPage = getCurrentPage();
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
        hs0 hs0Var = this.h;
        if (hs0Var != null) {
            for (View view : hs0Var.getViewPages()) {
                if (view instanceof cz8) {
                    ((cz8) view).setVisibleHeight(this.c0);
                }
            }
        }
    }
}
