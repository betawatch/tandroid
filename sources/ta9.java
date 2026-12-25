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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class ta9 extends FrameLayout implements r28 {
    public static final HashMap d0 = new HashMap();
    public byte H;
    public final LinearLayout I;
    public final TextView J;
    public final dl2 K;
    public final FrameLayout L;
    public int M;
    public d76 N;
    public SpannableStringBuilder O;
    public int P;
    public int Q;
    public int R;
    public ia5 S;
    public boolean T;
    public int U;
    public final v99 V;
    public ArrayList W;
    public final e a;
    public final ep0 a0;
    public final int b;
    public int b0;
    public final long c;
    public int c0;
    public final qfb d;
    public final pfb e;
    public final z6c f;
    public final st0 h;
    public final n4d n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final d81 x;
    public final s79 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ta9(e eVar, Context context, int i, long j, z6c z6cVar, jo0 jo0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.M = -1;
        dya dyaVar = (dya) this;
        this.V = new v99(dyaVar, (byte) 0);
        this.a0 = new ep0(0, new z99(dyaVar), k93.h, 380L, true);
        this.c0 = cn.q.y;
        this.a = eVar;
        this.b = i;
        if (im3.B(j2)) {
            TLRPC.EncryptedChat c1 = cq7.w1(i).c1(Integer.valueOf((int) (4294967295L & j2)));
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
        zfb.v(i, false).M(j3);
        qfb D = zfb.v(i, false).D(j3, true);
        this.d = D;
        pfb C = zfb.v(i, false).C(j3, true);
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
        this.f = z6cVar;
        st0 st0Var = new st0(dyaVar, context, z6cVar, eVar, (byte) 1);
        this.h = st0Var;
        st0Var.setAllowDisallowInterceptTouch(true);
        st0Var.setAdapter(new ca9(dyaVar, i, z6cVar));
        addView(st0Var, eff.e(-1, -1, v28.D1));
        n4d m = st0Var.m(10, true);
        this.n = m;
        m.i(d7c.pi, d7c.A6, d7c.ni, d7c.qi, d7c.m8);
        m.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        m.setClipToPadding(false);
        m.r = 12;
        m.setPreTabClick(new z99(dyaVar));
        m.setOnTabLongClick(new zh(dyaVar, eVar, i, context, z6cVar));
        addView(m, eff.e(-1, 42, 48));
        s79 s79Var = new s79(context);
        this.y = s79Var;
        ho0 c = jo0Var.c(s79Var, new ao0(d7c.X5, z6cVar), false);
        c.r(cn.M(8.0f));
        c.s(cn.M(22.0f));
        s79Var.setBackground(c);
        slf.b(s79Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = eff.e(-1, 60, 87);
        e.bottomMargin += cn.n;
        addView(frameLayout, e);
        frameLayout.addView(s79Var, eff.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = d7c.c6;
        k3a W = d7c.W(d7c.u0(i3, z6cVar), 24, 24);
        b8c M = f8c.M(i3);
        linearLayout.setBackground(W);
        f8c.j(linearLayout, W, null, M, z6cVar);
        dl2 dl2Var = new dl2(24, z6cVar, context);
        this.K = dl2Var;
        dl2Var.b(d7c.b7, d7c.d7, d7c.e7);
        dl2Var.setDrawUnchecked(true);
        dl2Var.a(false, false);
        dl2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(dl2Var, eff.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.J = textView;
        f8c.X(textView, d7c.d5, z6cVar);
        yw2.q(14.0f, 1, 2131750135, textView, null);
        linearLayout.addView(textView, eff.t(-2, -2, 16, 9, 0, 0, 0));
        s79Var.addView(linearLayout, eff.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        slf.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new wf((Object) dyaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            dl2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(j3));
        boolean z = j3 < 0 || !(b2 == null || lvc.D(b2) || lvc.v(b2));
        if (!z) {
            str = null;
            i2 = 2131746232;
        } else {
            if (j3 >= 0) {
                str2 = uo6.a0(null, null, 2131746230, im3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new nr2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(uo6.M0(2131746239, null)));
                spannableStringBuilder2.setSpan(new nr2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                d81 d81Var = new d81(z6cVar, context, true);
                this.x = d81Var;
                d81Var.setUseWrapContent(true);
                d81Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
                d81Var.setRoundRadius(cn.M(19.0f));
                d81Var.i(spannableStringBuilder, false, true);
                d81Var.setStateListAnimator(null);
                s79Var.addView(d81Var, eff.e(-2, -1, 17));
                s79Var.setOnClickListener(new aa9(dyaVar, z, i, (byte) 0));
                d81Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
                this.H = (byte) 60;
                addView(frameLayout2, eff.e(-1, v28.d3, 87));
                p();
                r();
            }
            i2 = 2131746231;
            str = null;
        }
        str2 = uo6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new nr2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(uo6.M0(2131746239, null)));
        spannableStringBuilder22.setSpan(new nr2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        d81 d81Var2 = new d81(z6cVar, context, true);
        this.x = d81Var2;
        d81Var2.setUseWrapContent(true);
        d81Var2.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        d81Var2.setRoundRadius(cn.M(19.0f));
        d81Var2.i(spannableStringBuilder3, false, true);
        d81Var2.setStateListAnimator(null);
        s79Var.addView(d81Var2, eff.e(-2, -1, 17));
        s79Var.setOnClickListener(new aa9(dyaVar, z, i, (byte) 0));
        d81Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
        this.H = (byte) 60;
        addView(frameLayout2, eff.e(-1, v28.d3, 87));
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

    public static void l(c8 c8Var, final qfb qfbVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() { // from class: w99
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                qfb qfbVar2 = qfb.this;
                qfbVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(qfbVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = qfbVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    qfbVar2.g = i4;
                    qfbVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: x99
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                qfb.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        qfb qfbVar;
        pa9 currentPage = getCurrentPage();
        if (currentPage == null || (qfbVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = qfbVar.d;
        new sja(this.a, this.c, i, new j91((Object) this, i, (Object) currentPage, (byte) 4)).show();
    }

    public final boolean b() {
        pfb pfbVar = this.e;
        return pfbVar.h() && pfbVar.d().size() < cq7.w1(this.b).r4.G.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == yuc.h(i).e() : fh2.w(5, cq7.w1(i).O0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.M3;
        LinearLayout linearLayout = this.I;
        d81 d81Var = this.x;
        long j = this.c;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                d81Var.setVisibility(d() ? 8 : 0);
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
        if (i == v28.N3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                r();
                return;
            }
            return;
        }
        if (i == 2) {
            d81Var.setVisibility(d() ? 8 : 0);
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
        st0 st0Var = this.h;
        if (st0Var == null || this.n == null) {
            return;
        }
        st0Var.n(z);
        e();
    }

    public final boolean g() {
        ArrayList arrayList;
        qfb qfbVar;
        pa9 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (qfbVar = currentPage.e) == null || !qfbVar.l(currentPage.L)) {
            return (!this.T || (arrayList = this.W) == null || arrayList.equals(getCollectionIds())) ? false : true;
        }
        return true;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - jz6.z(this.H, Math.max(cn.M(240.0f), this.c0) + (-r0.getTop()), 1);
        if (this.c0 < cn.M(240.0f)) {
            translationY += Math.min(cn.M(240.0f) - this.c0, cn.M(this.H));
        }
        return (int) (cn.M(this.H) - translationY);
    }

    public qfb getCurrentList() {
        pa9 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public un9 getCurrentListView() {
        pa9 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public pa9 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (pa9) currentView;
    }

    public int getGiftsCount() {
        int i;
        qfb qfbVar;
        int i2;
        pa9 currentPage = getCurrentPage();
        qfb qfbVar2 = this.d;
        if (currentPage == null || (qfbVar = currentPage.e) == qfbVar2) {
            if (qfbVar2 != null && (i = qfbVar2.n) > 0) {
                return i;
            }
        } else if (qfbVar != null && (i2 = qfbVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            TLRPC.UserFull c2 = cq7.w1(i3).c2(j);
            if (c2 != null) {
                return c2.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull P0 = cq7.w1(i3).P0(-j);
        if (P0 != null) {
            return P0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        qfb qfbVar = this.d;
        if (qfbVar != null && !qfbVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < qfbVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) qfbVar.l.get(i2)).gift.getDocument();
                if (document != null && hashSet.add(Long.valueOf(document.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(document.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        st0 st0Var = this.h;
        float f = 0.0f;
        if (st0Var.getViewPages() != null) {
            for (View view : st0Var.getViewPages()) {
                if (view instanceof pa9) {
                    f = (((pa9) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        n4d n4dVar = this.n;
        if (n4dVar != null) {
            return n4dVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.T) {
            return true;
        }
        pa9 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public final void i(cxc cxcVar, String str) {
        w66 w66Var;
        d76 d76Var = this.N;
        if (d76Var != null && (w66Var = d76Var.m) != null) {
            w66Var.setSoftInputMode(48);
        }
        el.O(getContext(), this.a, uo6.M0(str != null ? 2131750093 : 2131749973, null), str != null ? null : uo6.M0(2131749974, null), uo6.M0(2131749975, null), str, 12, uo6.M0(str != null ? 2131751258 : 2131751676, null), this.f, new x92(cxcVar, (byte) 2));
    }

    public final void j() {
        pa9 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(jo0 jo0Var, mo0 mo0Var) {
        s79 s79Var = this.y;
        if (s79Var == null) {
            return;
        }
        ho0 c = jo0Var.c(s79Var, mo0Var, false);
        c.r(cn.M(8.0f));
        c.s(cn.M(22.0f));
        s79Var.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.T != z) {
            n4d n4dVar = this.n;
            if (z) {
                this.W = getCollectionIds();
            } else if (!z2 && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.W;
                pfb pfbVar = this.e;
                pfbVar.l(arrayList3);
                f(false);
                pa9 currentPage = getCurrentPage();
                if (currentPage != null) {
                    int f = currentPage.d ? pfbVar.f(currentPage.e.d) + 1 : 0;
                    n4dVar.g(0.0f, f, f);
                }
            }
            this.T = z;
            boolean h = h();
            a1b a1bVar = ((dya) this).e0;
            a1bVar.setReorderSaveShown(h);
            a1bVar.L1(true);
            a1bVar.W0();
            n4dVar.setReordering(z);
            if (z) {
                return;
            }
            v99 v99Var = this.V;
            cn.r(v99Var);
            if (z2 && ((arrayList2 = this.W) == null || !arrayList2.equals(getCollectionIds()))) {
                cn.g3(v99Var);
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
            pfb pfbVar = this.e;
            if (i2 < pfbVar.d().size()) {
                qfb e = (i2 < 0 || i2 >= pfbVar.d().size()) ? null : pfbVar.e(((TL_stars.TL_starGiftCollection) pfbVar.d().get(i2)).collection_id);
                if (e != null) {
                    return e.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void o() {
        float nextPositionAlpha;
        y41 y41Var;
        st0 st0Var = this.h;
        if (st0Var != null) {
            if (st0Var.getCurrentPosition() == st0Var.getNextPosition()) {
                nextPositionAlpha = n(st0Var.getCurrentPosition()) ? 1.0f : 0.0f;
            } else {
                nextPositionAlpha = (st0Var.getNextPositionAlpha() * (n(st0Var.getNextPosition()) ? 1.0f : 0.0f)) + (st0Var.getCurrentPositionAlpha() * (n(st0Var.getCurrentPosition()) ? 1.0f : 0.0f));
            }
            FrameLayout frameLayout = this.r;
            float z = jz6.z(this.H, (-frameLayout.getTop()) + this.c0, 1);
            float M = ((cn.M(68.0f) + 2) * nextPositionAlpha) + z;
            boolean z2 = this.c0 > cn.M(184.0f);
            ep0 ep0Var = this.a0;
            ep0Var.a(z2, true);
            float f = ep0Var.e;
            float V1 = cn.V1(cn.M(60.0f) + z, (cn.M(16.0f) * nextPositionAlpha) + z, f);
            float f2 = (1.0f - nextPositionAlpha) * f;
            this.L.setTranslationY(cn.V1(cn.M(60.0f) + M, M, f) - cn.M(200.0f));
            frameLayout.setTranslationY(V1 - this.b0);
            frameLayout.setAlpha(f2);
            frameLayout.setVisibility(f2 <= 0.0f ? 4 : 0);
            this.x.i((!this.e.h() || st0Var.getPositionAnimated() < 0.5f) ? this.s : this.w, true, true);
            u51 u51Var = u51.x;
            if (u51Var == null || (y41Var = u51Var.e) == null) {
                return;
            }
            y41Var.updatePosition();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        v28.f(i).b(this, v28.M3);
        v28.f(i).b(this, v28.N3);
        v28.f(i).b(this, 2);
        pa9 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        qfb qfbVar = this.d;
        if (qfbVar != null) {
            qfbVar.o = true;
            qfbVar.a();
        }
        pfb pfbVar = this.e;
        if (pfbVar != null) {
            pfbVar.j = true;
            pfbVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        pa9 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        v28.f(i).n(this, v28.M3);
        v28.f(i).n(this, v28.N3);
        v28.f(i).n(this, 2);
        qfb qfbVar = this.d;
        if (qfbVar != null) {
            qfbVar.o = false;
        }
        pfb pfbVar = this.e;
        if (pfbVar != null) {
            pfbVar.j = false;
        }
    }

    public final void p() {
        d81 d81Var = this.x;
        d81Var.updateColors();
        int i = d7c.xi;
        z6c z6cVar = this.f;
        int i1 = ((dya) this).e0.i1(d7c.u0(i, z6cVar));
        if (!(d81Var.getBackground() instanceof ShapeDrawable)) {
            d81Var.setBackground(d7c.Z(cn.M(19.0f), i1));
        } else if (((ShapeDrawable) d81Var.getBackground()).getPaint().getColor() != i1) {
            d7c.B1(i1, d81Var.getBackground());
            d81Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    pa9 pa9Var = (pa9) view;
                    z6c z6cVar2 = pa9Var.c;
                    if (pa9Var.r != null) {
                        pa9Var.w.setTextColor(d7c.u0(d7c.A6, z6cVar2));
                        pa9Var.x.setTextColor(d7c.u0(d7c.xi, z6cVar2));
                    } else {
                        pa9Var.I.setTextColor(d7c.u0(d7c.A6, z6cVar2));
                        pa9Var.J.setTextColor(d7c.u0(d7c.s6, z6cVar2));
                        pa9Var.K.updateColors();
                    }
                }
            }
        }
        this.J.setTextColor(d7c.u0(d7c.d5, z6cVar));
    }

    public final void q() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof pa9) {
                pa9 pa9Var = (pa9) view;
                za zaVar = pa9Var.f;
                int paddingTop = zaVar.getPaddingTop();
                pa9Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    cn.K(zaVar, new ba9(pa9Var, paddingTop2, b));
                }
            }
        }
    }

    public final void r() {
        boolean z = !this.e.d().isEmpty() || b();
        st0 st0Var = this.h;
        if (st0Var.getViewPages() != null) {
            for (View view : st0Var.getViewPages()) {
                if (view instanceof pa9) {
                    ((pa9) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        n4d n4dVar = this.n;
        if (n4dVar == null) {
            return;
        }
        float min = Math.min(this.P, getTabsHeight() - cn.M(42.0f));
        float l = Utilities.l(cn.B1(min - this.P, -cn.M(42.0f), 0.0f));
        float V1 = cn.V1(0.9f, 1.0f, l);
        n4dVar.setTranslationY(min);
        n4dVar.setScaleX(V1);
        n4dVar.setScaleY(V1);
        st0 st0Var = this.h;
        if (st0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : st0Var.getViewPages()) {
                if (view instanceof pa9) {
                    f += ((pa9) view).M ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        n4dVar.setAlpha(igf.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.b0 != i) {
            this.b0 = i;
            o();
        }
    }

    public void setGlassEngine(ia5 ia5Var) {
        this.S = ia5Var;
        st0 st0Var = this.h;
        ia5Var.c(st0Var);
        for (View view : st0Var.getViewPages()) {
            if (view instanceof pa9) {
                ia5Var.b(((pa9) view).f);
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
        pa9 currentPage = getCurrentPage();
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
        st0 st0Var = this.h;
        if (st0Var != null) {
            for (View view : st0Var.getViewPages()) {
                if (view instanceof pa9) {
                    ((pa9) view).setVisibleHeight(this.c0);
                }
            }
        }
    }
}
