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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class t29 extends FrameLayout implements uv7 {
    public static final HashMap d0 = new HashMap();
    public byte H;
    public final LinearLayout I;
    public final TextView J;
    public final ji2 K;
    public final FrameLayout L;
    public int M;
    public g16 N;
    public SpannableStringBuilder O;
    public int P;
    public int Q;
    public int R;
    public c65 S;
    public boolean T;
    public int U;
    public final x19 V;
    public ArrayList W;
    public final e a;
    public final fo0 a0;
    public final int b;
    public int b0;
    public final long c;
    public int c0;
    public final f5b d;
    public final e5b e;
    public final wie f;
    public final qs0 h;
    public final sff n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final v61 x;
    public final am8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t29(e eVar, Context context, int i, long j, wie wieVar, kn0 kn0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.M = -1;
        loa loaVar = (loa) this;
        this.V = new x19(loaVar, (byte) 0);
        this.a0 = new fo0(0, new b29(loaVar), h63.h, 380L, true);
        this.c0 = nm.q.y;
        this.a = eVar;
        this.b = i;
        if (fj3.B(j2)) {
            TLRPC.EncryptedChat c1 = gj7.w1(i).c1(Integer.valueOf((int) (4294967295L & j2)));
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
        o5b.v(i, false).M(j3);
        f5b D = o5b.v(i, false).D(j3, true);
        this.d = D;
        e5b C = o5b.v(i, false).C(j3, true);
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
        this.f = wieVar;
        qs0 qs0Var = new qs0(loaVar, context, wieVar, eVar, (byte) 1);
        this.h = qs0Var;
        qs0Var.setAllowDisallowInterceptTouch(true);
        qs0Var.setAdapter(new e29(loaVar, i, wieVar));
        addView(qs0Var, nqh.e(-1, -1, yv7.D1));
        sff l = qs0Var.l(10, true);
        this.n = l;
        l.i(aje.pi, aje.A6, aje.ni, aje.qi, aje.m8);
        l.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        l.setClipToPadding(false);
        l.r = 12;
        l.setPreTabClick(new b29(loaVar));
        l.setOnTabLongClick(new wh(loaVar, eVar, i, context, wieVar));
        addView(l, nqh.e(-1, 42, 48));
        am8 am8Var = new am8(context);
        this.y = am8Var;
        in0 c = kn0Var.c(am8Var, new bn0(aje.X5, wieVar), false);
        c.r(nm.M(8.0f));
        c.s(nm.M(22.0f));
        am8Var.setBackground(c);
        cxh.b(am8Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = nqh.e(-1, 60, 87);
        e.bottomMargin += nm.n;
        addView(frameLayout, e);
        frameLayout.addView(am8Var, nqh.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = aje.c6;
        wu9 W = aje.W(aje.u0(i3, wieVar), 24, 24);
        yje M = cke.M(i3);
        linearLayout.setBackground(W);
        cke.j(linearLayout, W, null, M, wieVar);
        ji2 ji2Var = new ji2(24, wieVar, context);
        this.K = ji2Var;
        ji2Var.b(aje.b7, aje.d7, aje.e7);
        ji2Var.setDrawUnchecked(true);
        ji2Var.a(false, false);
        ji2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(ji2Var, nqh.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.J = textView;
        cke.X(textView, aje.d5, wieVar);
        du2.q(14.0f, 1, 2131750135, textView, null);
        linearLayout.addView(textView, nqh.t(-2, -2, 16, 9, 0, 0, 0));
        am8Var.addView(linearLayout, nqh.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        cxh.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new yf((Object) loaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            ji2Var.a(bool.booleanValue(), false);
        }
        qzc b2 = gj7.w1(i).b2(Long.valueOf(j3));
        boolean z = j3 < 0 || !(b2 == null || n6f.D(b2) || n6f.v(b2));
        if (!z) {
            str = null;
            i2 = 2131746232;
        } else {
            if (j3 >= 0) {
                str2 = ki6.a0(null, null, 2131746230, fj3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new so2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(ki6.M0(2131746239, null)));
                spannableStringBuilder2.setSpan(new so2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                v61 v61Var = new v61(wieVar, context, true);
                this.x = v61Var;
                v61Var.setUseWrapContent(true);
                v61Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                v61Var.setRoundRadius(nm.M(19.0f));
                v61Var.i(spannableStringBuilder, false, true);
                v61Var.setStateListAnimator(null);
                am8Var.addView(v61Var, nqh.e(-2, -1, 17));
                am8Var.setOnClickListener(new c29(loaVar, z, i, (byte) 0));
                v61Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
                this.H = (byte) 60;
                addView(frameLayout2, nqh.e(-1, yv7.d3, 87));
                p();
                r();
            }
            i2 = 2131746231;
            str = null;
        }
        str2 = ki6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new so2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(ki6.M0(2131746239, null)));
        spannableStringBuilder22.setSpan(new so2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        v61 v61Var2 = new v61(wieVar, context, true);
        this.x = v61Var2;
        v61Var2.setUseWrapContent(true);
        v61Var2.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        v61Var2.setRoundRadius(nm.M(19.0f));
        v61Var2.i(spannableStringBuilder3, false, true);
        v61Var2.setStateListAnimator(null);
        am8Var.addView(v61Var2, nqh.e(-2, -1, 17));
        am8Var.setOnClickListener(new c29(loaVar, z, i, (byte) 0));
        v61Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
        this.H = (byte) 60;
        addView(frameLayout2, nqh.e(-1, yv7.d3, 87));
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
            arrayList.add(Integer.valueOf(((iqc) obj).collection_id));
        }
        return arrayList;
    }

    public static void l(a8 a8Var, final f5b f5bVar, final Runnable runnable, final int i) {
        a8Var.setOnClickListener(new View.OnClickListener() { // from class: y19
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
        a8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: z19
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
        q29 currentPage = getCurrentPage();
        if (currentPage == null || (f5bVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = f5bVar.d;
        new iaa(this.a, this.c, i, new a81((Object) this, i, (Object) currentPage, (byte) 4)).show();
    }

    public final boolean b() {
        e5b e5bVar = this.e;
        return e5bVar.h() && e5bVar.d().size() < gj7.w1(this.b).r4.F.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == b6f.h(i).e() : pe2.w(5, gj7.w1(i).O0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.M3;
        LinearLayout linearLayout = this.I;
        v61 v61Var = this.x;
        long j = this.c;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                v61Var.setVisibility(d() ? 8 : 0);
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
        if (i == yv7.N3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                r();
                return;
            }
            return;
        }
        if (i == 2) {
            v61Var.setVisibility(d() ? 8 : 0);
            linearLayout.setVisibility(d() ? 0 : 8);
            this.H = (byte) 60;
            setVisibleHeight(this.c0);
        }
    }

    public final void e() {
        iqc iqcVar;
        if (this.U > 0) {
            ArrayList d = this.e.d();
            int i = 0;
            while (true) {
                if (i >= d.size()) {
                    i = -1;
                    iqcVar = null;
                    break;
                } else {
                    if (((iqc) d.get(i)).collection_id == this.U) {
                        iqcVar = (iqc) d.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i < 0 || iqcVar == null) {
                return;
            }
            this.U = 0;
            this.n.f(iqcVar.collection_id, i + 1);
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
        f5b f5bVar;
        q29 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (f5bVar = currentPage.e) == null || !f5bVar.l(currentPage.L)) {
            return (!this.T || (arrayList = this.W) == null || arrayList.equals(getCollectionIds())) ? false : true;
        }
        return true;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - ss6.A(this.H, Math.max(nm.M(240.0f), this.c0) + (-r0.getTop()), 1);
        if (this.c0 < nm.M(240.0f)) {
            translationY += Math.min(nm.M(240.0f) - this.c0, nm.M(this.H));
        }
        return (int) (nm.M(this.H) - translationY);
    }

    public f5b getCurrentList() {
        q29 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public kf9 getCurrentListView() {
        q29 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public q29 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (q29) currentView;
    }

    public int getGiftsCount() {
        int i;
        f5b f5bVar;
        int i2;
        q29 currentPage = getCurrentPage();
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
            rzc c2 = gj7.w1(i3).c2(j);
            if (c2 != null) {
                return c2.stargifts_count;
            }
            return 0;
        }
        vub P0 = gj7.w1(i3).P0(-j);
        if (P0 != null) {
            return P0.stargifts_count;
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
                TLRPC.Document document = ((dmc) f5bVar.l.get(i2)).gift.getDocument();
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
                if (view instanceof q29) {
                    f = (((q29) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        sff sffVar = this.n;
        if (sffVar != null) {
            return sffVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.T) {
            return true;
        }
        q29 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public final void i(d8f d8fVar, String str) {
        z06 z06Var;
        g16 g16Var = this.N;
        if (g16Var != null && (z06Var = g16Var.m) != null) {
            z06Var.setSoftInputMode(48);
        }
        qk.O(getContext(), this.a, ki6.M0(str != null ? 2131750093 : 2131749973, null), str != null ? null : ki6.M0(2131749974, null), ki6.M0(2131749975, null), str, 12, ki6.M0(str != null ? 2131751258 : 2131751676, null), this.f, new s72(d8fVar, (byte) 2));
    }

    public final void j() {
        q29 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(kn0 kn0Var, nn0 nn0Var) {
        am8 am8Var = this.y;
        if (am8Var == null) {
            return;
        }
        in0 c = kn0Var.c(am8Var, nn0Var, false);
        c.r(nm.M(8.0f));
        c.s(nm.M(22.0f));
        am8Var.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.T != z) {
            sff sffVar = this.n;
            if (z) {
                this.W = getCollectionIds();
            } else if (!z2 && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.W;
                e5b e5bVar = this.e;
                e5bVar.l(arrayList3);
                f(false);
                q29 currentPage = getCurrentPage();
                if (currentPage != null) {
                    int f = currentPage.d ? e5bVar.f(currentPage.e.d) + 1 : 0;
                    sffVar.g(0.0f, f, f);
                }
            }
            this.T = z;
            boolean h = h();
            uqa uqaVar = ((loa) this).e0;
            uqaVar.setReorderSaveShown(h);
            uqaVar.M1(true);
            uqaVar.X0();
            sffVar.setReordering(z);
            if (z) {
                return;
            }
            x19 x19Var = this.V;
            nm.r(x19Var);
            if (z2 && ((arrayList2 = this.W) == null || !arrayList2.equals(getCollectionIds()))) {
                nm.h3(x19Var);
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
            e5b e5bVar = this.e;
            if (i2 < e5bVar.d().size()) {
                f5b e = (i2 < 0 || i2 >= e5bVar.d().size()) ? null : e5bVar.e(((iqc) e5bVar.d().get(i2)).collection_id);
                if (e != null) {
                    return e.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void o() {
        float nextPositionAlpha;
        s31 s31Var;
        qs0 qs0Var = this.h;
        if (qs0Var != null) {
            if (qs0Var.getCurrentPosition() == qs0Var.getNextPosition()) {
                nextPositionAlpha = n(qs0Var.getCurrentPosition()) ? 1.0f : 0.0f;
            } else {
                nextPositionAlpha = (qs0Var.getNextPositionAlpha() * (n(qs0Var.getNextPosition()) ? 1.0f : 0.0f)) + (qs0Var.getCurrentPositionAlpha() * (n(qs0Var.getCurrentPosition()) ? 1.0f : 0.0f));
            }
            FrameLayout frameLayout = this.r;
            float A = ss6.A(this.H, (-frameLayout.getTop()) + this.c0, 1);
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
            n41 n41Var = n41.x;
            if (n41Var == null || (s31Var = n41Var.e) == null) {
                return;
            }
            s31Var.updatePosition();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        yv7.f(i).b(this, yv7.M3);
        yv7.f(i).b(this, yv7.N3);
        yv7.f(i).b(this, 2);
        q29 currentPage = getCurrentPage();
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
        q29 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        yv7.f(i).n(this, yv7.M3);
        yv7.f(i).n(this, yv7.N3);
        yv7.f(i).n(this, 2);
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
        v61 v61Var = this.x;
        v61Var.updateColors();
        int i = aje.xi;
        wie wieVar = this.f;
        int j1 = ((loa) this).e0.j1(aje.u0(i, wieVar));
        if (!(v61Var.getBackground() instanceof ShapeDrawable)) {
            v61Var.setBackground(aje.Z(nm.M(19.0f), j1));
        } else if (((ShapeDrawable) v61Var.getBackground()).getPaint().getColor() != j1) {
            aje.B1(j1, v61Var.getBackground());
            v61Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    q29 q29Var = (q29) view;
                    wie wieVar2 = q29Var.c;
                    if (q29Var.r != null) {
                        q29Var.w.setTextColor(aje.u0(aje.A6, wieVar2));
                        q29Var.x.setTextColor(aje.u0(aje.xi, wieVar2));
                    } else {
                        q29Var.I.setTextColor(aje.u0(aje.A6, wieVar2));
                        q29Var.J.setTextColor(aje.u0(aje.s6, wieVar2));
                        q29Var.K.updateColors();
                    }
                }
            }
        }
        this.J.setTextColor(aje.u0(aje.d5, wieVar));
    }

    public final void q() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof q29) {
                q29 q29Var = (q29) view;
                xa xaVar = q29Var.f;
                int paddingTop = xaVar.getPaddingTop();
                q29Var.h();
                int paddingTop2 = paddingTop - xaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    nm.K(xaVar, new d29(q29Var, paddingTop2, b));
                }
            }
        }
    }

    public final void r() {
        boolean z = !this.e.d().isEmpty() || b();
        qs0 qs0Var = this.h;
        if (qs0Var.getViewPages() != null) {
            for (View view : qs0Var.getViewPages()) {
                if (view instanceof q29) {
                    ((q29) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        sff sffVar = this.n;
        if (sffVar == null) {
            return;
        }
        float min = Math.min(this.P, getTabsHeight() - nm.M(42.0f));
        float l = Utilities.l(nm.B1(min - this.P, -nm.M(42.0f), 0.0f));
        float V1 = nm.V1(0.9f, 1.0f, l);
        sffVar.setTranslationY(min);
        sffVar.setScaleX(V1);
        sffVar.setScaleY(V1);
        qs0 qs0Var = this.h;
        if (qs0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : qs0Var.getViewPages()) {
                if (view instanceof q29) {
                    f += ((q29) view).M ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        sffVar.setAlpha(trh.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.b0 != i) {
            this.b0 = i;
            o();
        }
    }

    public void setGlassEngine(c65 c65Var) {
        this.S = c65Var;
        qs0 qs0Var = this.h;
        c65Var.c(qs0Var);
        for (View view : qs0Var.getViewPages()) {
            if (view instanceof q29) {
                c65Var.b(((q29) view).f);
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
        q29 currentPage = getCurrentPage();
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
                if (view instanceof q29) {
                    ((q29) view).setVisibleHeight(this.c0);
                }
            }
        }
    }
}
