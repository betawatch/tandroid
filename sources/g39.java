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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class g39 extends FrameLayout implements kv7 {
    public static final HashMap a0 = new HashMap();
    public byte E;
    public final LinearLayout F;
    public final TextView G;
    public final yi2 H;
    public final FrameLayout I;
    public int J;
    public q06 K;
    public SpannableStringBuilder L;
    public int M;
    public int N;
    public int O;
    public j45 P;
    public boolean Q;
    public int R;
    public final i29 S;
    public ArrayList T;
    public final on0 U;
    public int V;
    public int W;
    public final e a;
    public final int b;
    public final long c;
    public final r6b d;
    public final q6b e;
    public final rxb f;
    public final ds0 h;
    public final usc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final o61 x;
    public final e09 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g39(e eVar, Context context, int i, long j, rxb rxbVar, tm0 tm0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.J = -1;
        ipa ipaVar = (ipa) this;
        this.S = new i29(ipaVar, (byte) 0);
        this.U = new on0(0, new m29(ipaVar), f73.h, 380L, true);
        this.W = bm.q.y;
        this.a = eVar;
        this.b = i;
        if (ri3.B(j2)) {
            TLRPC.EncryptedChat a1 = ij7.s1(i).a1(Integer.valueOf((int) (4294967295L & j2)));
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
        a7b.v(i, false).M(j3);
        r6b D = a7b.v(i, false).D(j3, true);
        this.d = D;
        q6b C = a7b.v(i, false).C(j3, true);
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
        this.f = rxbVar;
        ds0 ds0Var = new ds0(ipaVar, context, rxbVar, eVar, (byte) 1);
        this.h = ds0Var;
        ds0Var.setAllowDisallowInterceptTouch(true);
        ds0Var.setAdapter(new p29(ipaVar, i, rxbVar));
        addView(ds0Var, x2f.e(-1, -1, ov7.D1));
        usc l = ds0Var.l(10, true);
        this.n = l;
        l.i(vxb.pi, vxb.A6, vxb.t6, vxb.qi, vxb.m8);
        l.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l.setClipToPadding(false);
        l.r = 12;
        l.setPreTabClick(new m29(ipaVar));
        l.setOnTabLongClick(new yg(ipaVar, eVar, i, context, rxbVar));
        addView(l, x2f.e(-1, 42, 48));
        e09 e09Var = new e09(context);
        this.y = e09Var;
        rm0 c = tm0Var.c(e09Var, new km0(vxb.X5, rxbVar), false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        e09Var.setBackground(c);
        h9f.b(e09Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = x2f.e(-1, 60, 87);
        e.bottomMargin += bm.n;
        addView(frameLayout, e);
        frameLayout.addView(e09Var, x2f.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.F = linearLayout;
        linearLayout.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = vxb.c6;
        tv9 V = vxb.V(vxb.u0(i3, rxbVar), 24, 24);
        tyb M = xyb.M(i3);
        linearLayout.setBackground(V);
        xyb.j(linearLayout, V, null, M, rxbVar);
        yi2 yi2Var = new yi2(24, rxbVar, context);
        this.H = yi2Var;
        yi2Var.b(vxb.b7, vxb.d7, vxb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(yi2Var, x2f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.G = textView;
        xyb.X(textView, vxb.d5, rxbVar);
        zu2.p(14.0f, 1, 2131750206, textView, null);
        linearLayout.addView(textView, x2f.t(-2, -2, 16, 9, 0, 0, 0));
        e09Var.addView(linearLayout, x2f.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        h9f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new ue((Object) ipaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            yi2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(j3));
        boolean z = j3 < 0 || !(X1 == null || klc.D(X1) || klc.v(X1));
        if (!z) {
            str = null;
            i2 = 2131746310;
        } else {
            if (j3 >= 0) {
                str2 = fi6.a0(null, null, 2131746308, ri3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new ip2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(fi6.M0(2131746317, null)));
                spannableStringBuilder2.setSpan(new ip2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                o61 o61Var = new o61(rxbVar, context, true);
                this.x = o61Var;
                o61Var.setUseWrapContent(true);
                o61Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                o61Var.setRoundRadius(bm.M(19.0f));
                o61Var.i(spannableStringBuilder, false, true);
                o61Var.setStateListAnimator(null);
                e09Var.addView(o61Var, x2f.e(-2, -1, 17));
                e09Var.setOnClickListener(new n29(ipaVar, z, i, (byte) 0));
                o61Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
                this.E = (byte) 60;
                addView(frameLayout2, x2f.e(-1, ov7.d3, 87));
                p();
                r();
            }
            i2 = 2131746309;
            str = null;
        }
        str2 = fi6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new ip2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(fi6.M0(2131746317, null)));
        spannableStringBuilder22.setSpan(new ip2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        o61 o61Var2 = new o61(rxbVar, context, true);
        this.x = o61Var2;
        o61Var2.setUseWrapContent(true);
        o61Var2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        o61Var2.setRoundRadius(bm.M(19.0f));
        o61Var2.i(spannableStringBuilder3, false, true);
        o61Var2.setStateListAnimator(null);
        e09Var.addView(o61Var2, x2f.e(-2, -1, 17));
        e09Var.setOnClickListener(new n29(ipaVar, z, i, (byte) 0));
        o61Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
        this.E = (byte) 60;
        addView(frameLayout2, x2f.e(-1, ov7.d3, 87));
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

    public static void l(c8 c8Var, final r6b r6bVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() { // from class: j29
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r6b r6bVar2 = r6b.this;
                r6bVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(r6bVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = r6bVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    r6bVar2.g = i4;
                    r6bVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: k29
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                r6b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        r6b r6bVar;
        c39 currentPage = getCurrentPage();
        if (currentPage == null || (r6bVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = r6bVar.d;
        new cba(this.a, this.c, i, new u71((Object) this, i, (Object) currentPage, (byte) 3)).show();
    }

    public final boolean b() {
        q6b q6bVar = this.e;
        return q6bVar.h() && q6bVar.d().size() < ij7.s1(this.b).n4.B.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == wkc.h(i).e() : bf2.w(5, ij7.s1(i).M0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ov7.J3;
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
        if (i == ov7.K3) {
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
        r6b r6bVar;
        c39 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (r6bVar = currentPage.e) == null || !r6bVar.l(currentPage.I)) {
            return (!this.Q || (arrayList = this.T) == null || arrayList.equals(getCollectionIds())) ? false : true;
        }
        return true;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - a37.x(this.E, Math.max(bm.M(240.0f), this.W) + (-r0.getTop()), 1);
        if (this.W < bm.M(240.0f)) {
            translationY += Math.min(bm.M(240.0f) - this.W, bm.M(this.E));
        }
        return (int) (bm.M(this.E) - translationY);
    }

    public r6b getCurrentList() {
        c39 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public ag9 getCurrentListView() {
        c39 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public c39 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (c39) currentView;
    }

    public int getGiftsCount() {
        int i;
        r6b r6bVar;
        int i2;
        c39 currentPage = getCurrentPage();
        r6b r6bVar2 = this.d;
        if (currentPage == null || (r6bVar = currentPage.e) == r6bVar2) {
            if (r6bVar2 != null && (i = r6bVar2.n) > 0) {
                return i;
            }
        } else if (r6bVar != null && (i2 = r6bVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            TLRPC.UserFull Y1 = ij7.s1(i3).Y1(j);
            if (Y1 != null) {
                return Y1.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull N0 = ij7.s1(i3).N0(-j);
        if (N0 != null) {
            return N0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        r6b r6bVar = this.d;
        if (r6bVar != null && !r6bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < r6bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) r6bVar.l.get(i2)).gift.getDocument();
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
                if (view instanceof c39) {
                    f = (((c39) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        usc uscVar = this.n;
        if (uscVar != null) {
            return uscVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.Q) {
            return true;
        }
        c39 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public final void i(qmc qmcVar, String str) {
        j06 j06Var;
        q06 q06Var = this.K;
        if (q06Var != null && (j06Var = q06Var.m) != null) {
            j06Var.setSoftInputMode(48);
        }
        dk.O(getContext(), this.a, fi6.M0(str != null ? 2131750164 : 2131750044, null), str != null ? null : fi6.M0(2131750045, null), fi6.M0(2131750046, null), str, 12, fi6.M0(str != null ? 2131751294 : 2131751712, null), this.f, new z72(qmcVar, (byte) 2));
    }

    public final void j() {
        c39 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(tm0 tm0Var, mz8 mz8Var) {
        e09 e09Var = this.y;
        if (e09Var == null) {
            return;
        }
        rm0 c = tm0Var.c(e09Var, mz8Var, false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        e09Var.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.Q != z) {
            usc uscVar = this.n;
            if (z) {
                this.T = getCollectionIds();
            } else if (!z2 && (arrayList = this.T) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.T;
                q6b q6bVar = this.e;
                q6bVar.l(arrayList3);
                f(false);
                c39 currentPage = getCurrentPage();
                if (currentPage != null) {
                    int f = currentPage.d ? q6bVar.f(currentPage.e.d) + 1 : 0;
                    uscVar.g(0.0f, f, f);
                }
            }
            this.Q = z;
            boolean h = h();
            nsa nsaVar = ((ipa) this).b0;
            nsaVar.setReorderSaveShown(h);
            nsaVar.L1(true);
            nsaVar.U0();
            uscVar.setReordering(z);
            if (z) {
                return;
            }
            i29 i29Var = this.S;
            bm.r(i29Var);
            if (z2 && ((arrayList2 = this.T) == null || !arrayList2.equals(getCollectionIds()))) {
                bm.f3(i29Var);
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
            q6b q6bVar = this.e;
            if (i2 < q6bVar.d().size()) {
                r6b e = (i2 < 0 || i2 >= q6bVar.d().size()) ? null : q6bVar.e(((TL_stars.TL_starGiftCollection) q6bVar.d().get(i2)).collection_id);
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
            float x = a37.x(this.E, (-frameLayout.getTop()) + this.W, 1);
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
        ov7.f(i).b(this, ov7.J3);
        ov7.f(i).b(this, ov7.K3);
        ov7.f(i).b(this, 2);
        c39 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        r6b r6bVar = this.d;
        if (r6bVar != null) {
            r6bVar.o = true;
            r6bVar.a();
        }
        q6b q6bVar = this.e;
        if (q6bVar != null) {
            q6bVar.j = true;
            q6bVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        c39 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        ov7.f(i).n(this, ov7.J3);
        ov7.f(i).n(this, ov7.K3);
        ov7.f(i).n(this, 2);
        r6b r6bVar = this.d;
        if (r6bVar != null) {
            r6bVar.o = false;
        }
        q6b q6bVar = this.e;
        if (q6bVar != null) {
            q6bVar.j = false;
        }
    }

    public final void p() {
        o61 o61Var = this.x;
        o61Var.updateColors();
        int i = vxb.xi;
        rxb rxbVar = this.f;
        int g1 = ((ipa) this).b0.g1(vxb.u0(i, rxbVar));
        if (!(o61Var.getBackground() instanceof ShapeDrawable)) {
            o61Var.setBackground(vxb.Y(bm.M(19.0f), g1));
        } else if (((ShapeDrawable) o61Var.getBackground()).getPaint().getColor() != g1) {
            vxb.A1(g1, o61Var.getBackground());
            o61Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    c39 c39Var = (c39) view;
                    rxb rxbVar2 = c39Var.c;
                    if (c39Var.r != null) {
                        c39Var.w.setTextColor(vxb.u0(vxb.A6, rxbVar2));
                        c39Var.x.setTextColor(vxb.u0(vxb.xi, rxbVar2));
                    } else {
                        c39Var.F.setTextColor(vxb.u0(vxb.A6, rxbVar2));
                        c39Var.G.setTextColor(vxb.u0(vxb.s6, rxbVar2));
                        c39Var.H.updateColors();
                    }
                }
            }
        }
        this.G.setTextColor(vxb.u0(vxb.d5, rxbVar));
    }

    public final void q() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof c39) {
                c39 c39Var = (c39) view;
                za zaVar = c39Var.f;
                int paddingTop = zaVar.getPaddingTop();
                c39Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(zaVar, new o29(c39Var, paddingTop2, b));
                }
            }
        }
    }

    public final void r() {
        boolean z = !this.e.d().isEmpty() || b();
        ds0 ds0Var = this.h;
        if (ds0Var.getViewPages() != null) {
            for (View view : ds0Var.getViewPages()) {
                if (view instanceof c39) {
                    ((c39) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        usc uscVar = this.n;
        if (uscVar == null) {
            return;
        }
        float min = Math.min(this.M, getTabsHeight() - bm.M(42.0f));
        float l = Utilities.l(bm.A1(min - this.M, -bm.M(42.0f), 0.0f));
        float U1 = bm.U1(0.9f, 1.0f, l);
        uscVar.setTranslationY(min);
        uscVar.setScaleX(U1);
        uscVar.setScaleY(U1);
        ds0 ds0Var = this.h;
        if (ds0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : ds0Var.getViewPages()) {
                if (view instanceof c39) {
                    f += ((c39) view).J ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        uscVar.setAlpha(c4f.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.V != i) {
            this.V = i;
            o();
        }
    }

    public void setGlassEngine(j45 j45Var) {
        this.P = j45Var;
        ds0 ds0Var = this.h;
        j45Var.c(ds0Var);
        for (View view : ds0Var.getViewPages()) {
            if (view instanceof c39) {
                j45Var.b(((c39) view).f);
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
        c39 currentPage = getCurrentPage();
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
                if (view instanceof c39) {
                    ((c39) view).setVisibleHeight(this.W);
                }
            }
        }
    }
}
