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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class ob9 extends FrameLayout implements a38 {
    public static final HashMap d0 = new HashMap();
    public byte H;
    public final LinearLayout I;
    public final TextView J;
    public final wk2 K;
    public final FrameLayout L;
    public int M;
    public y66 N;
    public SpannableStringBuilder O;
    public int P;
    public int Q;
    public int R;
    public ea5 S;
    public boolean T;
    public int U;
    public final qa9 V;
    public ArrayList W;
    public final e a;
    public final bp0 a0;
    public final int b;
    public int b0;
    public final long c;
    public int c0;
    public final jgb d;
    public final igb e;
    public final krd f;
    public final ot0 h;
    public final epe n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final z71 x;
    public final k79 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ob9(e eVar, Context context, int i, long j, krd krdVar, go0 go0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.M = -1;
        uya uyaVar = (uya) this;
        this.V = new qa9(uyaVar, (byte) 0);
        this.a0 = new bp0(0, new ua9(uyaVar), d93.h, 380L, true);
        this.c0 = an.q.y;
        this.a = eVar;
        this.b = i;
        if (dm3.B(j2)) {
            TLRPC.EncryptedChat c1 = kq7.w1(i).c1(Integer.valueOf((int) (4294967295L & j2)));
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
        sgb.v(i, false).M(j3);
        jgb D = sgb.v(i, false).D(j3, true);
        this.d = D;
        igb C = sgb.v(i, false).C(j3, true);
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
        this.f = krdVar;
        ot0 ot0Var = new ot0(uyaVar, context, krdVar, eVar, (byte) 1);
        this.h = ot0Var;
        ot0Var.setAllowDisallowInterceptTouch(true);
        ot0Var.setAdapter(new xa9(uyaVar, i, krdVar));
        addView(ot0Var, tzg.e(-1, -1, e38.D1));
        epe k = ot0Var.k(10, true);
        this.n = k;
        k.i(ord.pi, ord.A6, ord.ni, ord.qi, ord.m8);
        k.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        k.setClipToPadding(false);
        k.r = 12;
        k.setPreTabClick(new ua9(uyaVar));
        k.setOnTabLongClick(new yh(uyaVar, eVar, i, context, krdVar));
        addView(k, tzg.e(-1, 42, 48));
        k79 k79Var = new k79(context);
        this.y = k79Var;
        eo0 c = go0Var.c(k79Var, new xn0(ord.X5, krdVar), false);
        c.r(an.M(8.0f));
        c.s(an.M(22.0f));
        k79Var.setBackground(c);
        m6h.b(k79Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = tzg.e(-1, 60, 87);
        e.bottomMargin += an.n;
        addView(frameLayout, e);
        frameLayout.addView(k79Var, tzg.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = ord.c6;
        e4a W = ord.W(ord.u0(i3, krdVar), 24, 24);
        msd M = qsd.M(i3);
        linearLayout.setBackground(W);
        qsd.j(linearLayout, W, null, M, krdVar);
        wk2 wk2Var = new wk2(24, krdVar, context);
        this.K = wk2Var;
        wk2Var.b(ord.b7, ord.d7, ord.e7);
        wk2Var.setDrawUnchecked(true);
        wk2Var.a(false, false);
        wk2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(wk2Var, tzg.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.J = textView;
        qsd.X(textView, ord.d5, krdVar);
        sw2.q(14.0f, 1, 2131750135, textView, null);
        linearLayout.addView(textView, tzg.t(-2, -2, 16, 9, 0, 0, 0));
        k79Var.addView(linearLayout, tzg.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        m6h.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new vf((Object) uyaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            wk2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j3));
        boolean z = j3 < 0 || !(b2 == null || zfe.D(b2) || zfe.v(b2));
        if (!z) {
            str = null;
            i2 = 2131746232;
        } else {
            if (j3 >= 0) {
                str2 = qo6.a0(null, null, 2131746230, dm3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new hr2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(qo6.M0(2131746239, null)));
                spannableStringBuilder2.setSpan(new hr2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                z71 z71Var = new z71(krdVar, context, true);
                this.x = z71Var;
                z71Var.setUseWrapContent(true);
                z71Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
                z71Var.setRoundRadius(an.M(19.0f));
                z71Var.i(spannableStringBuilder, false, true);
                z71Var.setStateListAnimator(null);
                k79Var.addView(z71Var, tzg.e(-2, -1, 17));
                k79Var.setOnClickListener(new va9(uyaVar, z, i, (byte) 0));
                z71Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
                this.H = (byte) 60;
                addView(frameLayout2, tzg.e(-1, e38.d3, 87));
                p();
                r();
            }
            i2 = 2131746231;
            str = null;
        }
        str2 = qo6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new hr2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(qo6.M0(2131746239, null)));
        spannableStringBuilder22.setSpan(new hr2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        z71 z71Var2 = new z71(krdVar, context, true);
        this.x = z71Var2;
        z71Var2.setUseWrapContent(true);
        z71Var2.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        z71Var2.setRoundRadius(an.M(19.0f));
        z71Var2.i(spannableStringBuilder3, false, true);
        z71Var2.setStateListAnimator(null);
        k79Var.addView(z71Var2, tzg.e(-2, -1, 17));
        k79Var.setOnClickListener(new va9(uyaVar, z, i, (byte) 0));
        z71Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
        this.H = (byte) 60;
        addView(frameLayout2, tzg.e(-1, e38.d3, 87));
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

    public static void l(c8 c8Var, final jgb jgbVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() { // from class: ra9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jgb jgbVar2 = jgb.this;
                jgbVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(jgbVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = jgbVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    jgbVar2.g = i4;
                    jgbVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: sa9
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                jgb.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        jgb jgbVar;
        kb9 currentPage = getCurrentPage();
        if (currentPage == null || (jgbVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = jgbVar.d;
        new mka(this.a, this.c, i, new f91((Object) this, i, (Object) currentPage, (byte) 4)).show();
    }

    public final boolean b() {
        igb igbVar = this.e;
        return igbVar.h() && igbVar.d().size() < kq7.w1(this.b).r4.G.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == mfe.h(i).e() : yg2.w(5, kq7.w1(i).O0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.M3;
        LinearLayout linearLayout = this.I;
        z71 z71Var = this.x;
        long j = this.c;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                z71Var.setVisibility(d() ? 8 : 0);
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
        if (i == e38.N3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                r();
                return;
            }
            return;
        }
        if (i == 2) {
            z71Var.setVisibility(d() ? 8 : 0);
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
        jgb jgbVar;
        kb9 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (jgbVar = currentPage.e) == null || !jgbVar.l(currentPage.L)) {
            return (!this.T || (arrayList = this.W) == null || arrayList.equals(getCollectionIds())) ? false : true;
        }
        return true;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - qz6.z(this.H, Math.max(an.M(240.0f), this.c0) + (-r0.getTop()), 1);
        if (this.c0 < an.M(240.0f)) {
            translationY += Math.min(an.M(240.0f) - this.c0, an.M(this.H));
        }
        return (int) (an.M(this.H) - translationY);
    }

    public jgb getCurrentList() {
        kb9 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public oo9 getCurrentListView() {
        kb9 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public kb9 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (kb9) currentView;
    }

    public int getGiftsCount() {
        int i;
        jgb jgbVar;
        int i2;
        kb9 currentPage = getCurrentPage();
        jgb jgbVar2 = this.d;
        if (currentPage == null || (jgbVar = currentPage.e) == jgbVar2) {
            if (jgbVar2 != null && (i = jgbVar2.n) > 0) {
                return i;
            }
        } else if (jgbVar != null && (i2 = jgbVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            TLRPC.UserFull c2 = kq7.w1(i3).c2(j);
            if (c2 != null) {
                return c2.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull P0 = kq7.w1(i3).P0(-j);
        if (P0 != null) {
            return P0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        jgb jgbVar = this.d;
        if (jgbVar != null && !jgbVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < jgbVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) jgbVar.l.get(i2)).gift.getDocument();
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
                if (view instanceof kb9) {
                    f = (((kb9) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        epe epeVar = this.n;
        if (epeVar != null) {
            return epeVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.T) {
            return true;
        }
        kb9 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public final void i(qhe qheVar, String str) {
        r66 r66Var;
        y66 y66Var = this.N;
        if (y66Var != null && (r66Var = y66Var.m) != null) {
            r66Var.setSoftInputMode(48);
        }
        dl.O(getContext(), this.a, qo6.M0(str != null ? 2131750093 : 2131749973, null), str != null ? null : qo6.M0(2131749974, null), qo6.M0(2131749975, null), str, 12, qo6.M0(str != null ? 2131751258 : 2131751676, null), this.f, new s92(qheVar, (byte) 2));
    }

    public final void j() {
        kb9 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(go0 go0Var, jo0 jo0Var) {
        k79 k79Var = this.y;
        if (k79Var == null) {
            return;
        }
        eo0 c = go0Var.c(k79Var, jo0Var, false);
        c.r(an.M(8.0f));
        c.s(an.M(22.0f));
        k79Var.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.T != z) {
            epe epeVar = this.n;
            if (z) {
                this.W = getCollectionIds();
            } else if (!z2 && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.W;
                igb igbVar = this.e;
                igbVar.l(arrayList3);
                f(false);
                kb9 currentPage = getCurrentPage();
                if (currentPage != null) {
                    int f = currentPage.d ? igbVar.f(currentPage.e.d) + 1 : 0;
                    epeVar.g(0.0f, f, f);
                }
            }
            this.T = z;
            boolean h = h();
            s1b s1bVar = ((uya) this).e0;
            s1bVar.setReorderSaveShown(h);
            s1bVar.L1(true);
            s1bVar.W0();
            epeVar.setReordering(z);
            if (z) {
                return;
            }
            qa9 qa9Var = this.V;
            an.r(qa9Var);
            if (z2 && ((arrayList2 = this.W) == null || !arrayList2.equals(getCollectionIds()))) {
                an.h3(qa9Var);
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
            igb igbVar = this.e;
            if (i2 < igbVar.d().size()) {
                jgb e = (i2 < 0 || i2 >= igbVar.d().size()) ? null : igbVar.e(((TL_stars.TL_starGiftCollection) igbVar.d().get(i2)).collection_id);
                if (e != null) {
                    return e.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void o() {
        float nextPositionAlpha;
        u41 u41Var;
        ot0 ot0Var = this.h;
        if (ot0Var != null) {
            if (ot0Var.getCurrentPosition() == ot0Var.getNextPosition()) {
                nextPositionAlpha = n(ot0Var.getCurrentPosition()) ? 1.0f : 0.0f;
            } else {
                nextPositionAlpha = (ot0Var.getNextPositionAlpha() * (n(ot0Var.getNextPosition()) ? 1.0f : 0.0f)) + (ot0Var.getCurrentPositionAlpha() * (n(ot0Var.getCurrentPosition()) ? 1.0f : 0.0f));
            }
            FrameLayout frameLayout = this.r;
            float z = qz6.z(this.H, (-frameLayout.getTop()) + this.c0, 1);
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
            q51 q51Var = q51.x;
            if (q51Var == null || (u41Var = q51Var.e) == null) {
                return;
            }
            u41Var.updatePosition();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        e38.f(i).b(this, e38.M3);
        e38.f(i).b(this, e38.N3);
        e38.f(i).b(this, 2);
        kb9 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        jgb jgbVar = this.d;
        if (jgbVar != null) {
            jgbVar.o = true;
            jgbVar.a();
        }
        igb igbVar = this.e;
        if (igbVar != null) {
            igbVar.j = true;
            igbVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        kb9 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        e38.f(i).n(this, e38.M3);
        e38.f(i).n(this, e38.N3);
        e38.f(i).n(this, 2);
        jgb jgbVar = this.d;
        if (jgbVar != null) {
            jgbVar.o = false;
        }
        igb igbVar = this.e;
        if (igbVar != null) {
            igbVar.j = false;
        }
    }

    public final void p() {
        z71 z71Var = this.x;
        z71Var.updateColors();
        int i = ord.xi;
        krd krdVar = this.f;
        int i1 = ((uya) this).e0.i1(ord.u0(i, krdVar));
        if (!(z71Var.getBackground() instanceof ShapeDrawable)) {
            z71Var.setBackground(ord.Z(an.M(19.0f), i1));
        } else if (((ShapeDrawable) z71Var.getBackground()).getPaint().getColor() != i1) {
            ord.B1(i1, z71Var.getBackground());
            z71Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    kb9 kb9Var = (kb9) view;
                    krd krdVar2 = kb9Var.c;
                    if (kb9Var.r != null) {
                        kb9Var.w.setTextColor(ord.u0(ord.A6, krdVar2));
                        kb9Var.x.setTextColor(ord.u0(ord.xi, krdVar2));
                    } else {
                        kb9Var.I.setTextColor(ord.u0(ord.A6, krdVar2));
                        kb9Var.J.setTextColor(ord.u0(ord.s6, krdVar2));
                        kb9Var.K.updateColors();
                    }
                }
            }
        }
        this.J.setTextColor(ord.u0(ord.d5, krdVar));
    }

    public final void q() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof kb9) {
                kb9 kb9Var = (kb9) view;
                za zaVar = kb9Var.f;
                int paddingTop = zaVar.getPaddingTop();
                kb9Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    an.K(zaVar, new wa9(kb9Var, paddingTop2, b));
                }
            }
        }
    }

    public final void r() {
        boolean z = !this.e.d().isEmpty() || b();
        ot0 ot0Var = this.h;
        if (ot0Var.getViewPages() != null) {
            for (View view : ot0Var.getViewPages()) {
                if (view instanceof kb9) {
                    ((kb9) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        epe epeVar = this.n;
        if (epeVar == null) {
            return;
        }
        float min = Math.min(this.P, getTabsHeight() - an.M(42.0f));
        float l = Utilities.l(an.B1(min - this.P, -an.M(42.0f), 0.0f));
        float V1 = an.V1(0.9f, 1.0f, l);
        epeVar.setTranslationY(min);
        epeVar.setScaleX(V1);
        epeVar.setScaleY(V1);
        ot0 ot0Var = this.h;
        if (ot0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : ot0Var.getViewPages()) {
                if (view instanceof kb9) {
                    f += ((kb9) view).M ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        epeVar.setAlpha(x0h.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.b0 != i) {
            this.b0 = i;
            o();
        }
    }

    public void setGlassEngine(ea5 ea5Var) {
        this.S = ea5Var;
        ot0 ot0Var = this.h;
        ea5Var.c(ot0Var);
        for (View view : ot0Var.getViewPages()) {
            if (view instanceof kb9) {
                ea5Var.b(((kb9) view).f);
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
        kb9 currentPage = getCurrentPage();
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
                if (view instanceof kb9) {
                    ((kb9) view).setVisibleHeight(this.c0);
                }
            }
        }
    }
}
