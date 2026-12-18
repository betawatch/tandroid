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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ea9 extends FrameLayout implements r18 {
    public static final HashMap d0 = new HashMap();
    public byte H;
    public final LinearLayout I;
    public final TextView J;
    public final ck2 K;
    public final FrameLayout L;
    public int M;
    public y56 N;
    public SpannableStringBuilder O;
    public int P;
    public int Q;
    public int R;
    public b95 S;
    public boolean T;
    public int U;
    public final g99 V;
    public ArrayList W;
    public final e a;
    public final fo0 a0;
    public final int b;
    public int b0;
    public final long c;
    public int c0;
    public final reb d;
    public final qeb e;
    public final f6c f;
    public final ts0 h;
    public final o3d n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final f71 x;
    public final d79 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ea9(e eVar, Context context, int i, long j, f6c f6cVar, jn0 jn0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.M = -1;
        mxa mxaVar = (mxa) this;
        this.V = new g99(mxaVar, (byte) 0);
        this.a0 = new fo0(0, new k99(mxaVar), i83.h, 380L, true);
        this.c0 = cm.q.y;
        this.a = eVar;
        this.b = i;
        if (gl3.B(j2)) {
            TLRPC.EncryptedChat a1 = ep7.s1(i).a1(Integer.valueOf((int) (4294967295L & j2)));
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
        afb.v(i, false).M(j3);
        reb D = afb.v(i, false).D(j3, true);
        this.d = D;
        qeb C = afb.v(i, false).C(j3, true);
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
        this.f = f6cVar;
        ts0 ts0Var = new ts0(mxaVar, context, f6cVar, eVar, (byte) 1);
        this.h = ts0Var;
        ts0Var.setAllowDisallowInterceptTouch(true);
        ts0Var.setAdapter(new n99(mxaVar, i, f6cVar));
        addView(ts0Var, zdf.e(-1, -1, v18.D1));
        o3d n = ts0Var.n(10, true);
        this.n = n;
        n.i(j6c.pi, j6c.A6, j6c.t6, j6c.qi, j6c.m8);
        n.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        n.setClipToPadding(false);
        n.r = 12;
        n.setPreTabClick(new k99(mxaVar));
        n.setOnTabLongClick(new zg(mxaVar, eVar, i, context, f6cVar));
        addView(n, zdf.e(-1, 42, 48));
        d79 d79Var = new d79(context);
        this.y = d79Var;
        hn0 c = jn0Var.c(d79Var, new an0(j6c.X5, f6cVar), false);
        c.r(cm.M(8.0f));
        c.s(cm.M(22.0f));
        d79Var.setBackground(c);
        nkf.b(d79Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = zdf.e(-1, 60, 87);
        e.bottomMargin += cm.n;
        addView(frameLayout, e);
        frameLayout.addView(d79Var, zdf.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setPadding(cm.M(12.0f), cm.M(8.0f), cm.M(12.0f), cm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = j6c.c6;
        w2a V = j6c.V(j6c.u0(i3, f6cVar), 24, 24);
        i7c M = m7c.M(i3);
        linearLayout.setBackground(V);
        m7c.j(linearLayout, V, null, M, f6cVar);
        ck2 ck2Var = new ck2(24, f6cVar, context);
        this.K = ck2Var;
        ck2Var.b(j6c.b7, j6c.d7, j6c.e7);
        ck2Var.setDrawUnchecked(true);
        ck2Var.a(false, false);
        ck2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(ck2Var, zdf.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.J = textView;
        m7c.X(textView, j6c.d5, f6cVar);
        xv2.q(14.0f, 1, 2131750182, textView, null);
        linearLayout.addView(textView, zdf.t(-2, -2, 16, 9, 0, 0, 0));
        d79Var.addView(linearLayout, zdf.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        nkf.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new ve((Object) mxaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            ck2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j3));
        boolean z = j3 < 0 || !(X1 == null || muc.D(X1) || muc.v(X1));
        if (!z) {
            str = null;
            i2 = 2131746274;
        } else {
            if (j3 >= 0) {
                str2 = on6.a0(null, null, 2131746272, gl3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new mq2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(on6.M0(2131746281, null)));
                spannableStringBuilder2.setSpan(new mq2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                f71 f71Var = new f71(f6cVar, context, true);
                this.x = f71Var;
                f71Var.setUseWrapContent(true);
                f71Var.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
                f71Var.setRoundRadius(cm.M(19.0f));
                f71Var.i(spannableStringBuilder, false, true);
                f71Var.setStateListAnimator(null);
                d79Var.addView(f71Var, zdf.e(-2, -1, 17));
                d79Var.setOnClickListener(new l99(mxaVar, z, i, (byte) 0));
                f71Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
                this.H = (byte) 60;
                addView(frameLayout2, zdf.e(-1, v18.d3, 87));
                p();
                r();
            }
            i2 = 2131746273;
            str = null;
        }
        str2 = on6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new mq2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(on6.M0(2131746281, null)));
        spannableStringBuilder22.setSpan(new mq2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        f71 f71Var2 = new f71(f6cVar, context, true);
        this.x = f71Var2;
        f71Var2.setUseWrapContent(true);
        f71Var2.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        f71Var2.setRoundRadius(cm.M(19.0f));
        f71Var2.i(spannableStringBuilder3, false, true);
        f71Var2.setStateListAnimator(null);
        d79Var.addView(f71Var2, zdf.e(-2, -1, 17));
        d79Var.setOnClickListener(new l99(mxaVar, z, i, (byte) 0));
        f71Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
        this.H = (byte) 60;
        addView(frameLayout2, zdf.e(-1, v18.d3, 87));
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

    public static void l(c8 c8Var, final reb rebVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() { // from class: h99
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                reb rebVar2 = reb.this;
                rebVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(rebVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = rebVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    rebVar2.g = i4;
                    rebVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: i99
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                reb.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        reb rebVar;
        aa9 currentPage = getCurrentPage();
        if (currentPage == null || (rebVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = rebVar.d;
        new bja(this.a, this.c, i, new l81((Object) this, i, (Object) currentPage, (byte) 3)).show();
    }

    public final boolean b() {
        qeb qebVar = this.e;
        return qebVar.h() && qebVar.d().size() < ep7.s1(this.b).q4.C.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == ztc.h(i).e() : dg2.w(5, ep7.s1(i).M0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.J3;
        LinearLayout linearLayout = this.I;
        f71 f71Var = this.x;
        long j = this.c;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                f71Var.setVisibility(d() ? 8 : 0);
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
        if (i == v18.K3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                r();
                return;
            }
            return;
        }
        if (i == 2) {
            f71Var.setVisibility(d() ? 8 : 0);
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
        ts0 ts0Var = this.h;
        if (ts0Var == null || this.n == null) {
            return;
        }
        ts0Var.o(z);
        e();
    }

    public final boolean g() {
        ArrayList arrayList;
        reb rebVar;
        aa9 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (rebVar = currentPage.e) == null || !rebVar.l(currentPage.L)) {
            return (!this.T || (arrayList = this.W) == null || arrayList.equals(getCollectionIds())) ? false : true;
        }
        return true;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - ny6.y(this.H, Math.max(cm.M(240.0f), this.c0) + (-r0.getTop()), 1);
        if (this.c0 < cm.M(240.0f)) {
            translationY += Math.min(cm.M(240.0f) - this.c0, cm.M(this.H));
        }
        return (int) (cm.M(this.H) - translationY);
    }

    public reb getCurrentList() {
        aa9 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public bn9 getCurrentListView() {
        aa9 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public aa9 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (aa9) currentView;
    }

    public int getGiftsCount() {
        int i;
        reb rebVar;
        int i2;
        aa9 currentPage = getCurrentPage();
        reb rebVar2 = this.d;
        if (currentPage == null || (rebVar = currentPage.e) == rebVar2) {
            if (rebVar2 != null && (i = rebVar2.n) > 0) {
                return i;
            }
        } else if (rebVar != null && (i2 = rebVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            TLRPC.UserFull Y1 = ep7.s1(i3).Y1(j);
            if (Y1 != null) {
                return Y1.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull N0 = ep7.s1(i3).N0(-j);
        if (N0 != null) {
            return N0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        reb rebVar = this.d;
        if (rebVar != null && !rebVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < rebVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) rebVar.l.get(i2)).gift.getDocument();
                if (document != null && hashSet.add(Long.valueOf(document.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(document.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        ts0 ts0Var = this.h;
        float f = 0.0f;
        if (ts0Var.getViewPages() != null) {
            for (View view : ts0Var.getViewPages()) {
                if (view instanceof aa9) {
                    f = (((aa9) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        o3d o3dVar = this.n;
        if (o3dVar != null) {
            return o3dVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.T) {
            return true;
        }
        aa9 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public final void i(yvc yvcVar, String str) {
        r56 r56Var;
        y56 y56Var = this.N;
        if (y56Var != null && (r56Var = y56Var.m) != null) {
            r56Var.setSoftInputMode(48);
        }
        ek.O(getContext(), this.a, on6.M0(str != null ? 2131750140 : 2131750020, null), str != null ? null : on6.M0(2131750021, null), on6.M0(2131750022, null), str, 12, on6.M0(str != null ? 2131751294 : 2131751712, null), this.f, new c92(yvcVar, (byte) 2));
    }

    public final void j() {
        aa9 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(jn0 jn0Var, m69 m69Var) {
        d79 d79Var = this.y;
        if (d79Var == null) {
            return;
        }
        hn0 c = jn0Var.c(d79Var, m69Var, false);
        c.r(cm.M(8.0f));
        c.s(cm.M(22.0f));
        d79Var.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.T != z) {
            o3d o3dVar = this.n;
            if (z) {
                this.W = getCollectionIds();
            } else if (!z2 && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.W;
                qeb qebVar = this.e;
                qebVar.l(arrayList3);
                f(false);
                aa9 currentPage = getCurrentPage();
                if (currentPage != null) {
                    int f = currentPage.d ? qebVar.f(currentPage.e.d) + 1 : 0;
                    o3dVar.g(0.0f, f, f);
                }
            }
            this.T = z;
            boolean h = h();
            m0b m0bVar = ((mxa) this).e0;
            m0bVar.setReorderSaveShown(h);
            m0bVar.K1(true);
            m0bVar.V0();
            o3dVar.setReordering(z);
            if (z) {
                return;
            }
            g99 g99Var = this.V;
            cm.r(g99Var);
            if (z2 && ((arrayList2 = this.W) == null || !arrayList2.equals(getCollectionIds()))) {
                cm.f3(g99Var);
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
            qeb qebVar = this.e;
            if (i2 < qebVar.d().size()) {
                reb e = (i2 < 0 || i2 >= qebVar.d().size()) ? null : qebVar.e(((TL_stars.TL_starGiftCollection) qebVar.d().get(i2)).collection_id);
                if (e != null) {
                    return e.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void o() {
        float nextPositionAlpha;
        a41 a41Var;
        ts0 ts0Var = this.h;
        if (ts0Var != null) {
            if (ts0Var.getCurrentPosition() == ts0Var.getNextPosition()) {
                nextPositionAlpha = n(ts0Var.getCurrentPosition()) ? 1.0f : 0.0f;
            } else {
                nextPositionAlpha = (ts0Var.getNextPositionAlpha() * (n(ts0Var.getNextPosition()) ? 1.0f : 0.0f)) + (ts0Var.getCurrentPositionAlpha() * (n(ts0Var.getCurrentPosition()) ? 1.0f : 0.0f));
            }
            FrameLayout frameLayout = this.r;
            float y = ny6.y(this.H, (-frameLayout.getTop()) + this.c0, 1);
            float M = ((cm.M(68.0f) + 2) * nextPositionAlpha) + y;
            boolean z = this.c0 > cm.M(184.0f);
            fo0 fo0Var = this.a0;
            fo0Var.a(z, true);
            float f = fo0Var.e;
            float U1 = cm.U1(cm.M(60.0f) + y, (cm.M(16.0f) * nextPositionAlpha) + y, f);
            float f2 = (1.0f - nextPositionAlpha) * f;
            this.L.setTranslationY(cm.U1(cm.M(60.0f) + M, M, f) - cm.M(200.0f));
            frameLayout.setTranslationY(U1 - this.b0);
            frameLayout.setAlpha(f2);
            frameLayout.setVisibility(f2 <= 0.0f ? 4 : 0);
            this.x.i((!this.e.h() || ts0Var.getPositionAnimated() < 0.5f) ? this.s : this.w, true, true);
            w41 w41Var = w41.x;
            if (w41Var == null || (a41Var = w41Var.e) == null) {
                return;
            }
            a41Var.updatePosition();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        v18.f(i).b(this, v18.J3);
        v18.f(i).b(this, v18.K3);
        v18.f(i).b(this, 2);
        aa9 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        reb rebVar = this.d;
        if (rebVar != null) {
            rebVar.o = true;
            rebVar.a();
        }
        qeb qebVar = this.e;
        if (qebVar != null) {
            qebVar.j = true;
            qebVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        aa9 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        v18.f(i).n(this, v18.J3);
        v18.f(i).n(this, v18.K3);
        v18.f(i).n(this, 2);
        reb rebVar = this.d;
        if (rebVar != null) {
            rebVar.o = false;
        }
        qeb qebVar = this.e;
        if (qebVar != null) {
            qebVar.j = false;
        }
    }

    public final void p() {
        f71 f71Var = this.x;
        f71Var.updateColors();
        int i = j6c.xi;
        f6c f6cVar = this.f;
        int h1 = ((mxa) this).e0.h1(j6c.u0(i, f6cVar));
        if (!(f71Var.getBackground() instanceof ShapeDrawable)) {
            f71Var.setBackground(j6c.Y(cm.M(19.0f), h1));
        } else if (((ShapeDrawable) f71Var.getBackground()).getPaint().getColor() != h1) {
            j6c.A1(h1, f71Var.getBackground());
            f71Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    aa9 aa9Var = (aa9) view;
                    f6c f6cVar2 = aa9Var.c;
                    if (aa9Var.r != null) {
                        aa9Var.w.setTextColor(j6c.u0(j6c.A6, f6cVar2));
                        aa9Var.x.setTextColor(j6c.u0(j6c.xi, f6cVar2));
                    } else {
                        aa9Var.I.setTextColor(j6c.u0(j6c.A6, f6cVar2));
                        aa9Var.J.setTextColor(j6c.u0(j6c.s6, f6cVar2));
                        aa9Var.K.updateColors();
                    }
                }
            }
        }
        this.J.setTextColor(j6c.u0(j6c.d5, f6cVar));
    }

    public final void q() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof aa9) {
                aa9 aa9Var = (aa9) view;
                za zaVar = aa9Var.f;
                int paddingTop = zaVar.getPaddingTop();
                aa9Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    cm.K(zaVar, new m99(aa9Var, paddingTop2, b));
                }
            }
        }
    }

    public final void r() {
        boolean z = !this.e.d().isEmpty() || b();
        ts0 ts0Var = this.h;
        if (ts0Var.getViewPages() != null) {
            for (View view : ts0Var.getViewPages()) {
                if (view instanceof aa9) {
                    ((aa9) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        o3d o3dVar = this.n;
        if (o3dVar == null) {
            return;
        }
        float min = Math.min(this.P, getTabsHeight() - cm.M(42.0f));
        float l = Utilities.l(cm.A1(min - this.P, -cm.M(42.0f), 0.0f));
        float U1 = cm.U1(0.9f, 1.0f, l);
        o3dVar.setTranslationY(min);
        o3dVar.setScaleX(U1);
        o3dVar.setScaleY(U1);
        ts0 ts0Var = this.h;
        if (ts0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : ts0Var.getViewPages()) {
                if (view instanceof aa9) {
                    f += ((aa9) view).M ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        o3dVar.setAlpha(dff.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.b0 != i) {
            this.b0 = i;
            o();
        }
    }

    public void setGlassEngine(b95 b95Var) {
        this.S = b95Var;
        ts0 ts0Var = this.h;
        b95Var.c(ts0Var);
        for (View view : ts0Var.getViewPages()) {
            if (view instanceof aa9) {
                b95Var.b(((aa9) view).f);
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
        aa9 currentPage = getCurrentPage();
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
        ts0 ts0Var = this.h;
        if (ts0Var != null) {
            for (View view : ts0Var.getViewPages()) {
                if (view instanceof aa9) {
                    ((aa9) view).setVisibleHeight(this.c0);
                }
            }
        }
    }
}
