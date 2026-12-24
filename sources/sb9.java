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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class sb9 extends FrameLayout implements f38 {
    public static final HashMap d0 = new HashMap();
    public byte H;
    public final LinearLayout I;
    public final TextView J;
    public final fl2 K;
    public final FrameLayout L;
    public int M;
    public g76 N;
    public SpannableStringBuilder O;
    public int P;
    public int Q;
    public int R;
    public ka5 S;
    public boolean T;
    public int U;
    public final ua9 V;
    public ArrayList W;
    public final e a;
    public final fp0 a0;
    public final int b;
    public int b0;
    public final long c;
    public int c0;
    public final pgb d;
    public final ogb e;
    public final h8c f;
    public final tt0 h;
    public final y5d n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final f81 x;
    public final p89 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sb9(e eVar, Context context, int i, long j, h8c h8cVar, ko0 ko0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.M = -1;
        dza dzaVar = (dza) this;
        this.V = new ua9(dzaVar, (byte) 0);
        this.a0 = new fp0(0, new ya9(dzaVar), m93.h, 380L, true);
        this.c0 = cn.q.y;
        this.a = eVar;
        this.b = i;
        if (km3.B(j2)) {
            TLRPC.EncryptedChat b1 = pq7.v1(i).b1(Integer.valueOf((int) (4294967295L & j2)));
            if (b1 != null) {
                j2 = b1.user_id;
                this.c = j2;
            } else {
                this.c = j2;
            }
        } else {
            this.c = j2;
        }
        long j3 = j2;
        ygb.v(i, false).M(j3);
        pgb D = ygb.v(i, false).D(j3, true);
        this.d = D;
        ogb C = ygb.v(i, false).C(j3, true);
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
        this.f = h8cVar;
        tt0 tt0Var = new tt0(dzaVar, context, h8cVar, eVar, (byte) 1);
        this.h = tt0Var;
        tt0Var.setAllowDisallowInterceptTouch(true);
        tt0Var.setAdapter(new bb9(dzaVar, i, h8cVar));
        addView(tt0Var, mgf.e(-1, -1, j38.D1));
        y5d m = tt0Var.m(10, true);
        this.n = m;
        m.i(l8c.pi, l8c.A6, l8c.ni, l8c.qi, l8c.m8);
        m.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        m.setClipToPadding(false);
        m.r = 12;
        m.setPreTabClick(new ya9(dzaVar));
        m.setOnTabLongClick(new zh(dzaVar, eVar, i, context, h8cVar));
        addView(m, mgf.e(-1, 42, 48));
        p89 p89Var = new p89(context);
        this.y = p89Var;
        io0 c = ko0Var.c(p89Var, new bo0(l8c.X5, h8cVar), false);
        c.r(cn.M(8.0f));
        c.s(cn.M(22.0f));
        p89Var.setBackground(c);
        anf.b(p89Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = mgf.e(-1, 60, 87);
        e.bottomMargin += cn.n;
        addView(frameLayout, e);
        frameLayout.addView(p89Var, mgf.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = l8c.c6;
        l4a W = l8c.W(l8c.u0(i3, h8cVar), 24, 24);
        j9c M = n9c.M(i3);
        linearLayout.setBackground(W);
        n9c.j(linearLayout, W, null, M, h8cVar);
        fl2 fl2Var = new fl2(24, h8cVar, context);
        this.K = fl2Var;
        fl2Var.b(l8c.b7, l8c.d7, l8c.e7);
        fl2Var.setDrawUnchecked(true);
        fl2Var.a(false, false);
        fl2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(fl2Var, mgf.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.J = textView;
        n9c.X(textView, l8c.d5, h8cVar);
        ax2.q(14.0f, 1, 2131750136, textView, null);
        linearLayout.addView(textView, mgf.t(-2, -2, 16, 9, 0, 0, 0));
        p89Var.addView(linearLayout, mgf.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        anf.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new wf((Object) dzaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            fl2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(j3));
        boolean z = j3 < 0 || !(a2 == null || uwc.D(a2) || uwc.v(a2));
        if (!z) {
            str = null;
            i2 = 2131746229;
        } else {
            if (j3 >= 0) {
                str2 = xo6.a0(null, null, 2131746227, km3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new pr2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(xo6.M0(2131746236, null)));
                spannableStringBuilder2.setSpan(new pr2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                f81 f81Var = new f81(h8cVar, context, true);
                this.x = f81Var;
                f81Var.setUseWrapContent(true);
                f81Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
                f81Var.setRoundRadius(cn.M(19.0f));
                f81Var.i(spannableStringBuilder, false, true);
                f81Var.setStateListAnimator(null);
                p89Var.addView(f81Var, mgf.e(-2, -1, 17));
                p89Var.setOnClickListener(new za9(dzaVar, z, i, (byte) 0));
                f81Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
                this.H = (byte) 60;
                addView(frameLayout2, mgf.e(-1, j38.d3, 87));
                p();
                r();
            }
            i2 = 2131746228;
            str = null;
        }
        str2 = xo6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new pr2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(xo6.M0(2131746236, null)));
        spannableStringBuilder22.setSpan(new pr2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        f81 f81Var2 = new f81(h8cVar, context, true);
        this.x = f81Var2;
        f81Var2.setUseWrapContent(true);
        f81Var2.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        f81Var2.setRoundRadius(cn.M(19.0f));
        f81Var2.i(spannableStringBuilder3, false, true);
        f81Var2.setStateListAnimator(null);
        p89Var.addView(f81Var2, mgf.e(-2, -1, 17));
        p89Var.setOnClickListener(new za9(dzaVar, z, i, (byte) 0));
        f81Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
        this.H = (byte) 60;
        addView(frameLayout2, mgf.e(-1, j38.d3, 87));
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

    public static void l(c8 c8Var, final pgb pgbVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() { // from class: va9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                pgb pgbVar2 = pgb.this;
                pgbVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(pgbVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = pgbVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    pgbVar2.g = i4;
                    pgbVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: wa9
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                pgb.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        pgb pgbVar;
        ob9 currentPage = getCurrentPage();
        if (currentPage == null || (pgbVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = pgbVar.d;
        new tka(this.a, this.c, i, new l91((Object) this, i, (Object) currentPage, (byte) 4)).show();
    }

    public final boolean b() {
        ogb ogbVar = this.e;
        return ogbVar.h() && ogbVar.d().size() < pq7.v1(this.b).r4.G.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == hwc.h(i).e() : hh2.w(5, pq7.v1(i).N0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.M3;
        LinearLayout linearLayout = this.I;
        f81 f81Var = this.x;
        long j = this.c;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                f81Var.setVisibility(d() ? 8 : 0);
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
        if (i == j38.N3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                r();
                return;
            }
            return;
        }
        if (i == 2) {
            f81Var.setVisibility(d() ? 8 : 0);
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
        tt0 tt0Var = this.h;
        if (tt0Var == null || this.n == null) {
            return;
        }
        tt0Var.n(z);
        e();
    }

    public final boolean g() {
        ArrayList arrayList;
        pgb pgbVar;
        ob9 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (pgbVar = currentPage.e) == null || !pgbVar.l(currentPage.L)) {
            return (!this.T || (arrayList = this.W) == null || arrayList.equals(getCollectionIds())) ? false : true;
        }
        return true;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - yz6.y(this.H, Math.max(cn.M(240.0f), this.c0) + (-r0.getTop()), 1);
        if (this.c0 < cn.M(240.0f)) {
            translationY += Math.min(cn.M(240.0f) - this.c0, cn.M(this.H));
        }
        return (int) (cn.M(this.H) - translationY);
    }

    public pgb getCurrentList() {
        ob9 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public uo9 getCurrentListView() {
        ob9 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public ob9 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (ob9) currentView;
    }

    public int getGiftsCount() {
        int i;
        pgb pgbVar;
        int i2;
        ob9 currentPage = getCurrentPage();
        pgb pgbVar2 = this.d;
        if (currentPage == null || (pgbVar = currentPage.e) == pgbVar2) {
            if (pgbVar2 != null && (i = pgbVar2.n) > 0) {
                return i;
            }
        } else if (pgbVar != null && (i2 = pgbVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            TLRPC.UserFull b2 = pq7.v1(i3).b2(j);
            if (b2 != null) {
                return b2.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull O0 = pq7.v1(i3).O0(-j);
        if (O0 != null) {
            return O0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        pgb pgbVar = this.d;
        if (pgbVar != null && !pgbVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < pgbVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) pgbVar.l.get(i2)).gift.getDocument();
                if (document != null && hashSet.add(Long.valueOf(document.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(document.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        tt0 tt0Var = this.h;
        float f = 0.0f;
        if (tt0Var.getViewPages() != null) {
            for (View view : tt0Var.getViewPages()) {
                if (view instanceof ob9) {
                    f = (((ob9) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        y5d y5dVar = this.n;
        if (y5dVar != null) {
            return y5dVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.T) {
            return true;
        }
        ob9 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public final void i(kyc kycVar, String str) {
        z66 z66Var;
        g76 g76Var = this.N;
        if (g76Var != null && (z66Var = g76Var.m) != null) {
            z66Var.setSoftInputMode(48);
        }
        el.O(getContext(), this.a, xo6.M0(str != null ? 2131750094 : 2131749974, null), str != null ? null : xo6.M0(2131749975, null), xo6.M0(2131749976, null), str, 12, xo6.M0(str != null ? 2131751258 : 2131751676, null), this.f, new z92(kycVar, (byte) 2));
    }

    public final void j() {
        ob9 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(ko0 ko0Var, no0 no0Var) {
        p89 p89Var = this.y;
        if (p89Var == null) {
            return;
        }
        io0 c = ko0Var.c(p89Var, no0Var, false);
        c.r(cn.M(8.0f));
        c.s(cn.M(22.0f));
        p89Var.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.T != z) {
            y5d y5dVar = this.n;
            if (z) {
                this.W = getCollectionIds();
            } else if (!z2 && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.W;
                ogb ogbVar = this.e;
                ogbVar.l(arrayList3);
                f(false);
                ob9 currentPage = getCurrentPage();
                if (currentPage != null) {
                    int f = currentPage.d ? ogbVar.f(currentPage.e.d) + 1 : 0;
                    y5dVar.g(0.0f, f, f);
                }
            }
            this.T = z;
            boolean h = h();
            a2b a2bVar = ((dza) this).e0;
            a2bVar.setReorderSaveShown(h);
            a2bVar.L1(true);
            a2bVar.W0();
            y5dVar.setReordering(z);
            if (z) {
                return;
            }
            ua9 ua9Var = this.V;
            cn.r(ua9Var);
            if (z2 && ((arrayList2 = this.W) == null || !arrayList2.equals(getCollectionIds()))) {
                cn.g3(ua9Var);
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
            ogb ogbVar = this.e;
            if (i2 < ogbVar.d().size()) {
                pgb e = (i2 < 0 || i2 >= ogbVar.d().size()) ? null : ogbVar.e(((TL_stars.TL_starGiftCollection) ogbVar.d().get(i2)).collection_id);
                if (e != null) {
                    return e.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void o() {
        float nextPositionAlpha;
        a51 a51Var;
        tt0 tt0Var = this.h;
        if (tt0Var != null) {
            if (tt0Var.getCurrentPosition() == tt0Var.getNextPosition()) {
                nextPositionAlpha = n(tt0Var.getCurrentPosition()) ? 1.0f : 0.0f;
            } else {
                nextPositionAlpha = (tt0Var.getNextPositionAlpha() * (n(tt0Var.getNextPosition()) ? 1.0f : 0.0f)) + (tt0Var.getCurrentPositionAlpha() * (n(tt0Var.getCurrentPosition()) ? 1.0f : 0.0f));
            }
            FrameLayout frameLayout = this.r;
            float y = yz6.y(this.H, (-frameLayout.getTop()) + this.c0, 1);
            float M = ((cn.M(68.0f) + 2) * nextPositionAlpha) + y;
            boolean z = this.c0 > cn.M(184.0f);
            fp0 fp0Var = this.a0;
            fp0Var.a(z, true);
            float f = fp0Var.e;
            float V1 = cn.V1(cn.M(60.0f) + y, (cn.M(16.0f) * nextPositionAlpha) + y, f);
            float f2 = (1.0f - nextPositionAlpha) * f;
            this.L.setTranslationY(cn.V1(cn.M(60.0f) + M, M, f) - cn.M(200.0f));
            frameLayout.setTranslationY(V1 - this.b0);
            frameLayout.setAlpha(f2);
            frameLayout.setVisibility(f2 <= 0.0f ? 4 : 0);
            this.x.i((!this.e.h() || tt0Var.getPositionAnimated() < 0.5f) ? this.s : this.w, true, true);
            w51 w51Var = w51.x;
            if (w51Var == null || (a51Var = w51Var.e) == null) {
                return;
            }
            a51Var.updatePosition();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        j38.f(i).b(this, j38.M3);
        j38.f(i).b(this, j38.N3);
        j38.f(i).b(this, 2);
        ob9 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        pgb pgbVar = this.d;
        if (pgbVar != null) {
            pgbVar.o = true;
            pgbVar.a();
        }
        ogb ogbVar = this.e;
        if (ogbVar != null) {
            ogbVar.j = true;
            ogbVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ob9 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        j38.f(i).n(this, j38.M3);
        j38.f(i).n(this, j38.N3);
        j38.f(i).n(this, 2);
        pgb pgbVar = this.d;
        if (pgbVar != null) {
            pgbVar.o = false;
        }
        ogb ogbVar = this.e;
        if (ogbVar != null) {
            ogbVar.j = false;
        }
    }

    public final void p() {
        f81 f81Var = this.x;
        f81Var.updateColors();
        int i = l8c.xi;
        h8c h8cVar = this.f;
        int i1 = ((dza) this).e0.i1(l8c.u0(i, h8cVar));
        if (!(f81Var.getBackground() instanceof ShapeDrawable)) {
            f81Var.setBackground(l8c.Z(cn.M(19.0f), i1));
        } else if (((ShapeDrawable) f81Var.getBackground()).getPaint().getColor() != i1) {
            l8c.B1(i1, f81Var.getBackground());
            f81Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    ob9 ob9Var = (ob9) view;
                    h8c h8cVar2 = ob9Var.c;
                    if (ob9Var.r != null) {
                        ob9Var.w.setTextColor(l8c.u0(l8c.A6, h8cVar2));
                        ob9Var.x.setTextColor(l8c.u0(l8c.xi, h8cVar2));
                    } else {
                        ob9Var.I.setTextColor(l8c.u0(l8c.A6, h8cVar2));
                        ob9Var.J.setTextColor(l8c.u0(l8c.s6, h8cVar2));
                        ob9Var.K.updateColors();
                    }
                }
            }
        }
        this.J.setTextColor(l8c.u0(l8c.d5, h8cVar));
    }

    public final void q() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof ob9) {
                ob9 ob9Var = (ob9) view;
                za zaVar = ob9Var.f;
                int paddingTop = zaVar.getPaddingTop();
                ob9Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    cn.K(zaVar, new ab9(ob9Var, paddingTop2, b));
                }
            }
        }
    }

    public final void r() {
        boolean z = !this.e.d().isEmpty() || b();
        tt0 tt0Var = this.h;
        if (tt0Var.getViewPages() != null) {
            for (View view : tt0Var.getViewPages()) {
                if (view instanceof ob9) {
                    ((ob9) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        y5d y5dVar = this.n;
        if (y5dVar == null) {
            return;
        }
        float min = Math.min(this.P, getTabsHeight() - cn.M(42.0f));
        float l = Utilities.l(cn.B1(min - this.P, -cn.M(42.0f), 0.0f));
        float V1 = cn.V1(0.9f, 1.0f, l);
        y5dVar.setTranslationY(min);
        y5dVar.setScaleX(V1);
        y5dVar.setScaleY(V1);
        tt0 tt0Var = this.h;
        if (tt0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : tt0Var.getViewPages()) {
                if (view instanceof ob9) {
                    f += ((ob9) view).M ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        y5dVar.setAlpha(qhf.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.b0 != i) {
            this.b0 = i;
            o();
        }
    }

    public void setGlassEngine(ka5 ka5Var) {
        this.S = ka5Var;
        tt0 tt0Var = this.h;
        ka5Var.c(tt0Var);
        for (View view : tt0Var.getViewPages()) {
            if (view instanceof ob9) {
                ka5Var.b(((ob9) view).f);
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
        ob9 currentPage = getCurrentPage();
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
        tt0 tt0Var = this.h;
        if (tt0Var != null) {
            for (View view : tt0Var.getViewPages()) {
                if (view instanceof ob9) {
                    ((ob9) view).setVisibleHeight(this.c0);
                }
            }
        }
    }
}
