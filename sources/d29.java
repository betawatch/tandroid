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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class d29 extends FrameLayout implements nu7 {
    public static final HashMap a0 = new HashMap();
    public byte E;
    public final LinearLayout F;
    public final TextView G;
    public final mi2 H;
    public final FrameLayout I;
    public int J;
    public uz5 K;
    public SpannableStringBuilder L;
    public int M;
    public int N;
    public int O;
    public y35 P;
    public boolean Q;
    public int R;
    public final f19 S;
    public ArrayList T;
    public final on0 U;
    public int V;
    public int W;
    public final e a;
    public final int b;
    public final long c;
    public final f5b d;
    public final e5b e;
    public final ewb f;
    public final ds0 h;
    public final brc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final l61 x;
    public final dz8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d29(e eVar, Context context, int i, long j, ewb ewbVar, tm0 tm0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.J = -1;
        aoa aoaVar = (aoa) this;
        this.S = new f19(aoaVar, (byte) 0);
        this.U = new on0(0, new j19(aoaVar), r63.h, 380L, true);
        this.W = am.q.y;
        this.a = eVar;
        this.b = i;
        if (fi3.B(j2)) {
            TLRPC.EncryptedChat a1 = li7.s1(i).a1(Integer.valueOf((int) (4294967295L & j2)));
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
        o5b.v(i, false).M(j3);
        f5b D = o5b.v(i, false).D(j3, true);
        this.d = D;
        e5b C = o5b.v(i, false).C(j3, true);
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
        this.f = ewbVar;
        ds0 ds0Var = new ds0(aoaVar, context, ewbVar, eVar, (byte) 1);
        this.h = ds0Var;
        ds0Var.setAllowDisallowInterceptTouch(true);
        ds0Var.setAdapter(new m19(aoaVar, i, ewbVar));
        addView(ds0Var, b1f.e(-1, -1, ru7.D1));
        brc k = ds0Var.k(10, true);
        this.n = k;
        k.i(jwb.vi, jwb.G6, jwb.z6, jwb.wi, jwb.s8);
        k.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        k.setClipToPadding(false);
        k.r = 12;
        k.setPreTabClick(new j19(aoaVar));
        k.setOnTabLongClick(new xg(aoaVar, eVar, i, context, ewbVar));
        addView(k, b1f.e(-1, 42, 48));
        dz8 dz8Var = new dz8(context);
        this.y = dz8Var;
        rm0 c = tm0Var.c(dz8Var, new km0(jwb.d6, ewbVar), false);
        c.r(am.M(8.0f));
        c.s(am.M(22.0f));
        dz8Var.setBackground(c);
        n7f.b(dz8Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = b1f.e(-1, 60, 87);
        e.bottomMargin += am.n;
        addView(frameLayout, e);
        frameLayout.addView(dz8Var, b1f.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.F = linearLayout;
        linearLayout.setPadding(am.M(12.0f), am.M(8.0f), am.M(12.0f), am.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = jwb.i6;
        pg0 Y = jwb.Y(jwb.w0(i3, ewbVar), 24, 24);
        dxb M = hxb.M(i3);
        linearLayout.setBackground(Y);
        hxb.j(linearLayout, Y, null, M, ewbVar);
        mi2 mi2Var = new mi2(24, ewbVar, context);
        this.H = mi2Var;
        mi2Var.b(jwb.h7, jwb.j7, jwb.k7);
        mi2Var.setDrawUnchecked(true);
        mi2Var.a(false, false);
        mi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(mi2Var, b1f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.G = textView;
        hxb.X(textView, jwb.j5, ewbVar);
        ku2.q(14.0f, 1, 2131750210, textView, null);
        linearLayout.addView(textView, b1f.t(-2, -2, 16, 9, 0, 0, 0));
        dz8Var.addView(linearLayout, b1f.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        n7f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new te((Object) aoaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            mi2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j3));
        boolean z = j3 < 0 || !(X1 == null || rjc.D(X1) || rjc.v(X1));
        if (!z) {
            str = null;
            i2 = 2131746326;
        } else {
            if (j3 >= 0) {
                str2 = jh6.a0(null, null, 2131746324, fi3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new wo2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(jh6.M0(2131746333, null)));
                spannableStringBuilder2.setSpan(new wo2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                l61 l61Var = new l61(ewbVar, context, true);
                this.x = l61Var;
                l61Var.setUseWrapContent(true);
                l61Var.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
                l61Var.setRoundRadius(am.M(19.0f));
                l61Var.i(spannableStringBuilder, false, true);
                l61Var.setStateListAnimator(null);
                dz8Var.addView(l61Var, b1f.e(-2, -1, 17));
                dz8Var.setOnClickListener(new k19(aoaVar, z, i, (byte) 0));
                l61Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
                this.E = (byte) 60;
                addView(frameLayout2, b1f.e(-1, ru7.d3, 87));
                p();
                r();
            }
            i2 = 2131746325;
            str = null;
        }
        str2 = jh6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new wo2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(jh6.M0(2131746333, null)));
        spannableStringBuilder22.setSpan(new wo2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        l61 l61Var2 = new l61(ewbVar, context, true);
        this.x = l61Var2;
        l61Var2.setUseWrapContent(true);
        l61Var2.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        l61Var2.setRoundRadius(am.M(19.0f));
        l61Var2.i(spannableStringBuilder3, false, true);
        l61Var2.setStateListAnimator(null);
        dz8Var.addView(l61Var2, b1f.e(-2, -1, 17));
        dz8Var.setOnClickListener(new k19(aoaVar, z, i, (byte) 0));
        l61Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
        this.E = (byte) 60;
        addView(frameLayout2, b1f.e(-1, ru7.d3, 87));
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

    public static void l(c8 c8Var, final f5b f5bVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() { // from class: g19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f5b f5bVar2 = f5b.this;
                f5bVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(f5bVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = f5bVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    f5bVar2.g = i4;
                    f5bVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: h19
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                f5b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        f5b f5bVar;
        z19 currentPage = getCurrentPage();
        if (currentPage == null || (f5bVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = f5bVar.d;
        new x9a(this.a, this.c, i, new r71((Object) this, i, (Object) currentPage, (byte) 3)).show();
    }

    public final boolean b() {
        e5b e5bVar = this.e;
        return e5bVar.h() && e5bVar.d().size() < li7.s1(this.b).n4.B.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == djc.h(i).e() : ve2.w(5, li7.s1(i).M0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.J3;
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
        if (i == ru7.K3) {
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
        ds0 ds0Var = this.h;
        if (ds0Var == null || this.n == null) {
            return;
        }
        ds0Var.l(z);
        e();
    }

    public final boolean g() {
        ArrayList arrayList;
        f5b f5bVar;
        z19 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (f5bVar = currentPage.e) == null || !f5bVar.l(currentPage.I)) {
            return (!this.Q || (arrayList = this.T) == null || arrayList.equals(getCollectionIds())) ? false : true;
        }
        return true;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - xz6.x(this.E, Math.max(am.M(240.0f), this.W) + (-r0.getTop()), 1);
        if (this.W < am.M(240.0f)) {
            translationY += Math.min(am.M(240.0f) - this.W, am.M(this.E));
        }
        return (int) (am.M(this.E) - translationY);
    }

    public f5b getCurrentList() {
        z19 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public ye9 getCurrentListView() {
        z19 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public z19 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (z19) currentView;
    }

    public int getGiftsCount() {
        int i;
        f5b f5bVar;
        int i2;
        z19 currentPage = getCurrentPage();
        f5b f5bVar2 = this.d;
        if (currentPage == null || (f5bVar = currentPage.e) == f5bVar2) {
            if (f5bVar2 != null && (i = f5bVar2.n) > 0) {
                return i;
            }
        } else if (f5bVar != null && (i2 = f5bVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            TLRPC.UserFull Y1 = li7.s1(i3).Y1(j);
            if (Y1 != null) {
                return Y1.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull N0 = li7.s1(i3).N0(-j);
        if (N0 != null) {
            return N0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        f5b f5bVar = this.d;
        if (f5bVar != null && !f5bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < f5bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) f5bVar.l.get(i2)).gift.getDocument();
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
                if (view instanceof z19) {
                    f = (((z19) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        brc brcVar = this.n;
        if (brcVar != null) {
            return brcVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.Q) {
            return true;
        }
        z19 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public final void i(xkc xkcVar, String str) {
        nz5 nz5Var;
        uz5 uz5Var = this.K;
        if (uz5Var != null && (nz5Var = uz5Var.m) != null) {
            nz5Var.setSoftInputMode(48);
        }
        ck.O(getContext(), this.a, jh6.M0(str != null ? 2131750168 : 2131750048, null), str != null ? null : jh6.M0(2131750049, null), jh6.M0(2131750050, null), str, 12, jh6.M0(str != null ? 2131751294 : 2131751712, null), this.f, new z72(xkcVar, (byte) 2));
    }

    public final void j() {
        z19 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(tm0 tm0Var, my8 my8Var) {
        dz8 dz8Var = this.y;
        if (dz8Var == null) {
            return;
        }
        rm0 c = tm0Var.c(dz8Var, my8Var, false);
        c.r(am.M(8.0f));
        c.s(am.M(22.0f));
        dz8Var.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.Q != z) {
            brc brcVar = this.n;
            if (z) {
                this.T = getCollectionIds();
            } else if (!z2 && (arrayList = this.T) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.T;
                e5b e5bVar = this.e;
                e5bVar.l(arrayList3);
                f(false);
                z19 currentPage = getCurrentPage();
                if (currentPage != null) {
                    int f = currentPage.d ? e5bVar.f(currentPage.e.d) + 1 : 0;
                    brcVar.g(0.0f, f, f);
                }
            }
            this.Q = z;
            boolean h = h();
            era eraVar = ((aoa) this).b0;
            eraVar.setReorderSaveShown(h);
            eraVar.L1(true);
            eraVar.U0();
            brcVar.setReordering(z);
            if (z) {
                return;
            }
            f19 f19Var = this.S;
            am.r(f19Var);
            if (z2 && ((arrayList2 = this.T) == null || !arrayList2.equals(getCollectionIds()))) {
                am.f3(f19Var);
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
            e5b e5bVar = this.e;
            if (i2 < e5bVar.d().size()) {
                f5b e = (i2 < 0 || i2 >= e5bVar.d().size()) ? null : e5bVar.e(((TL_stars.TL_starGiftCollection) e5bVar.d().get(i2)).collection_id);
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
            float x = xz6.x(this.E, (-frameLayout.getTop()) + this.W, 1);
            float M = ((am.M(68.0f) + 2) * nextPositionAlpha) + x;
            boolean z = this.W > am.M(184.0f);
            on0 on0Var = this.U;
            on0Var.a(z, true);
            float f = on0Var.e;
            float U1 = am.U1(am.M(60.0f) + x, (am.M(16.0f) * nextPositionAlpha) + x, f);
            float f2 = (1.0f - nextPositionAlpha) * f;
            this.I.setTranslationY(am.U1(am.M(60.0f) + M, M, f) - am.M(200.0f));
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
        ru7.f(i).b(this, ru7.J3);
        ru7.f(i).b(this, ru7.K3);
        ru7.f(i).b(this, 2);
        z19 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        f5b f5bVar = this.d;
        if (f5bVar != null) {
            f5bVar.o = true;
            f5bVar.a();
        }
        e5b e5bVar = this.e;
        if (e5bVar != null) {
            e5bVar.j = true;
            e5bVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        z19 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        ru7.f(i).n(this, ru7.J3);
        ru7.f(i).n(this, ru7.K3);
        ru7.f(i).n(this, 2);
        f5b f5bVar = this.d;
        if (f5bVar != null) {
            f5bVar.o = false;
        }
        e5b e5bVar = this.e;
        if (e5bVar != null) {
            e5bVar.j = false;
        }
    }

    public final void p() {
        l61 l61Var = this.x;
        l61Var.updateColors();
        int i = jwb.Di;
        ewb ewbVar = this.f;
        int g1 = ((aoa) this).b0.g1(jwb.w0(i, ewbVar));
        if (!(l61Var.getBackground() instanceof ShapeDrawable)) {
            l61Var.setBackground(jwb.b0(am.M(19.0f), g1));
        } else if (((ShapeDrawable) l61Var.getBackground()).getPaint().getColor() != g1) {
            jwb.C1(g1, l61Var.getBackground());
            l61Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    z19 z19Var = (z19) view;
                    ewb ewbVar2 = z19Var.c;
                    if (z19Var.r != null) {
                        z19Var.w.setTextColor(jwb.w0(jwb.G6, ewbVar2));
                        z19Var.x.setTextColor(jwb.w0(jwb.Di, ewbVar2));
                    } else {
                        z19Var.F.setTextColor(jwb.w0(jwb.G6, ewbVar2));
                        z19Var.G.setTextColor(jwb.w0(jwb.y6, ewbVar2));
                        z19Var.H.updateColors();
                    }
                }
            }
        }
        this.G.setTextColor(jwb.w0(jwb.j5, ewbVar));
    }

    public final void q() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof z19) {
                z19 z19Var = (z19) view;
                ya yaVar = z19Var.f;
                int paddingTop = yaVar.getPaddingTop();
                z19Var.h();
                int paddingTop2 = paddingTop - yaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    am.K(yaVar, new l19(z19Var, paddingTop2, b));
                }
            }
        }
    }

    public final void r() {
        boolean z = !this.e.d().isEmpty() || b();
        ds0 ds0Var = this.h;
        if (ds0Var.getViewPages() != null) {
            for (View view : ds0Var.getViewPages()) {
                if (view instanceof z19) {
                    ((z19) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        brc brcVar = this.n;
        if (brcVar == null) {
            return;
        }
        float min = Math.min(this.M, getTabsHeight() - am.M(42.0f));
        float l = Utilities.l(am.A1(min - this.M, -am.M(42.0f), 0.0f));
        float U1 = am.U1(0.9f, 1.0f, l);
        brcVar.setTranslationY(min);
        brcVar.setScaleX(U1);
        brcVar.setScaleY(U1);
        ds0 ds0Var = this.h;
        if (ds0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : ds0Var.getViewPages()) {
                if (view instanceof z19) {
                    f += ((z19) view).J ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        brcVar.setAlpha(i2f.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.V != i) {
            this.V = i;
            o();
        }
    }

    public void setGlassEngine(y35 y35Var) {
        this.P = y35Var;
        ds0 ds0Var = this.h;
        y35Var.c(ds0Var);
        for (View view : ds0Var.getViewPages()) {
            if (view instanceof z19) {
                y35Var.b(((z19) view).f);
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
        z19 currentPage = getCurrentPage();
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
                if (view instanceof z19) {
                    ((z19) view).setVisibleHeight(this.W);
                }
            }
        }
    }
}
