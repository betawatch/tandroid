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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class o29 extends FrameLayout implements zu7 {
    public static final HashMap a0 = new HashMap();
    public byte E;
    public final LinearLayout F;
    public final TextView G;
    public final mi2 H;
    public final FrameLayout I;
    public int J;
    public wz5 K;
    public SpannableStringBuilder L;
    public int M;
    public int N;
    public int O;
    public y35 P;
    public boolean Q;
    public int R;
    public final q19 S;
    public ArrayList T;
    public final nn0 U;
    public int V;
    public int W;
    public final e a;
    public final int b;
    public final long c;
    public final j5b d;
    public final i5b e;
    public final iwb f;
    public final cs0 h;
    public final lrc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final l61 x;
    public final mz8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o29(e eVar, Context context, int i, long j, iwb iwbVar, sm0 sm0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.J = -1;
        goa goaVar = (goa) this;
        this.S = new q19(goaVar, (byte) 0);
        this.U = new nn0(0, new u19(goaVar), t63.h, 380L, true);
        this.W = bm.q.y;
        this.a = eVar;
        this.b = i;
        if (gi3.B(j2)) {
            TLRPC.EncryptedChat a1 = xi7.s1(i).a1(Integer.valueOf((int) (4294967295L & j2)));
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
        s5b.v(i, false).M(j3);
        j5b D = s5b.v(i, false).D(j3, true);
        this.d = D;
        i5b C = s5b.v(i, false).C(j3, true);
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
        this.f = iwbVar;
        cs0 cs0Var = new cs0(goaVar, context, iwbVar, eVar, (byte) 1);
        this.h = cs0Var;
        cs0Var.setAllowDisallowInterceptTouch(true);
        cs0Var.setAdapter(new x19(goaVar, i, iwbVar));
        addView(cs0Var, k1f.e(-1, -1, dv7.D1));
        lrc k = cs0Var.k(10, true);
        this.n = k;
        k.h(nwb.vi, nwb.G6, nwb.z6, nwb.wi, nwb.s8);
        k.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        k.setClipToPadding(false);
        k.r = 12;
        k.setPreTabClick(new u19(goaVar));
        k.setOnTabLongClick(new yg(goaVar, eVar, i, context, iwbVar));
        addView(k, k1f.e(-1, 42, 48));
        mz8 mz8Var = new mz8(context);
        this.y = mz8Var;
        qm0 c = sm0Var.c(mz8Var, new jm0(nwb.d6, iwbVar), false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        mz8Var.setBackground(c);
        w7f.b(mz8Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = k1f.e(-1, 60, 87);
        e.bottomMargin += bm.n;
        addView(frameLayout, e);
        frameLayout.addView(mz8Var, k1f.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.F = linearLayout;
        linearLayout.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = nwb.i6;
        pg0 Y = nwb.Y(nwb.w0(i3, iwbVar), 24, 24);
        hxb M = lxb.M(i3);
        linearLayout.setBackground(Y);
        lxb.j(linearLayout, Y, null, M, iwbVar);
        mi2 mi2Var = new mi2(24, iwbVar, context);
        this.H = mi2Var;
        mi2Var.b(nwb.h7, nwb.j7, nwb.k7);
        mi2Var.setDrawUnchecked(true);
        mi2Var.a(false, false);
        mi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(mi2Var, k1f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.G = textView;
        lxb.X(textView, nwb.j5, iwbVar);
        lu2.q(14.0f, 1, 2131750209, textView, null);
        linearLayout.addView(textView, k1f.t(-2, -2, 16, 9, 0, 0, 0));
        mz8Var.addView(linearLayout, k1f.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        w7f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new ue((Object) goaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            mi2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(j3));
        boolean z = j3 < 0 || !(X1 == null || bkc.D(X1) || bkc.v(X1));
        if (!z) {
            str = null;
            i2 = 2131746334;
        } else {
            if (j3 >= 0) {
                str2 = kh6.a0(null, null, 2131746332, gi3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new wo2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(kh6.M0(2131746341, null)));
                spannableStringBuilder2.setSpan(new wo2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                l61 l61Var = new l61(iwbVar, context, true);
                this.x = l61Var;
                l61Var.setUseWrapContent(true);
                l61Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                l61Var.setRoundRadius(bm.M(19.0f));
                l61Var.i(spannableStringBuilder, false, true);
                l61Var.setStateListAnimator(null);
                mz8Var.addView(l61Var, k1f.e(-2, -1, 17));
                mz8Var.setOnClickListener(new v19(goaVar, z, i, (byte) 0));
                l61Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
                this.E = (byte) 60;
                addView(frameLayout2, k1f.e(-1, dv7.d3, 87));
                p();
                r();
            }
            i2 = 2131746333;
            str = null;
        }
        str2 = kh6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new wo2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(kh6.M0(2131746341, null)));
        spannableStringBuilder22.setSpan(new wo2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        l61 l61Var2 = new l61(iwbVar, context, true);
        this.x = l61Var2;
        l61Var2.setUseWrapContent(true);
        l61Var2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        l61Var2.setRoundRadius(bm.M(19.0f));
        l61Var2.i(spannableStringBuilder3, false, true);
        l61Var2.setStateListAnimator(null);
        mz8Var.addView(l61Var2, k1f.e(-2, -1, 17));
        mz8Var.setOnClickListener(new v19(goaVar, z, i, (byte) 0));
        l61Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
        this.E = (byte) 60;
        addView(frameLayout2, k1f.e(-1, dv7.d3, 87));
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

    public static void l(c8 c8Var, final j5b j5bVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() { // from class: r19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j5b j5bVar2 = j5b.this;
                j5bVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(j5bVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = j5bVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    j5bVar2.g = i4;
                    j5bVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: s19
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                j5b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        j5b j5bVar;
        k29 currentPage = getCurrentPage();
        if (currentPage == null || (j5bVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = j5bVar.d;
        new faa(this.a, this.c, i, new r71((Object) this, i, (Object) currentPage, (byte) 3)).show();
    }

    public final boolean b() {
        i5b i5bVar = this.e;
        return i5bVar.h() && i5bVar.d().size() < xi7.s1(this.b).n4.B.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == njc.h(i).e() : we2.w(5, xi7.s1(i).M0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.J3;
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
        if (i == dv7.K3) {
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
            this.n.e(tL_starGiftCollection.collection_id, i + 1);
        }
    }

    public final void f(boolean z) {
        cs0 cs0Var = this.h;
        if (cs0Var == null || this.n == null) {
            return;
        }
        cs0Var.l(z);
        e();
    }

    public final boolean g() {
        ArrayList arrayList;
        j5b j5bVar;
        k29 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (j5bVar = currentPage.e) == null || !j5bVar.l(currentPage.I)) {
            return (!this.Q || (arrayList = this.T) == null || arrayList.equals(getCollectionIds())) ? false : true;
        }
        return true;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - j07.x(this.E, Math.max(bm.M(240.0f), this.W) + (-r0.getTop()), 1);
        if (this.W < bm.M(240.0f)) {
            translationY += Math.min(bm.M(240.0f) - this.W, bm.M(this.E));
        }
        return (int) (bm.M(this.E) - translationY);
    }

    public j5b getCurrentList() {
        k29 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public hf9 getCurrentListView() {
        k29 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public k29 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (k29) currentView;
    }

    public int getGiftsCount() {
        int i;
        j5b j5bVar;
        int i2;
        k29 currentPage = getCurrentPage();
        j5b j5bVar2 = this.d;
        if (currentPage == null || (j5bVar = currentPage.e) == j5bVar2) {
            if (j5bVar2 != null && (i = j5bVar2.n) > 0) {
                return i;
            }
        } else if (j5bVar != null && (i2 = j5bVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            TLRPC.UserFull Y1 = xi7.s1(i3).Y1(j);
            if (Y1 != null) {
                return Y1.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull N0 = xi7.s1(i3).N0(-j);
        if (N0 != null) {
            return N0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        j5b j5bVar = this.d;
        if (j5bVar != null && !j5bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < j5bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) j5bVar.l.get(i2)).gift.getDocument();
                if (document != null && hashSet.add(Long.valueOf(document.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(document.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        cs0 cs0Var = this.h;
        float f = 0.0f;
        if (cs0Var.getViewPages() != null) {
            for (View view : cs0Var.getViewPages()) {
                if (view instanceof k29) {
                    f = (((k29) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        lrc lrcVar = this.n;
        if (lrcVar != null) {
            return lrcVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.Q) {
            return true;
        }
        k29 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public final void i(glc glcVar, String str) {
        pz5 pz5Var;
        wz5 wz5Var = this.K;
        if (wz5Var != null && (pz5Var = wz5Var.m) != null) {
            pz5Var.setSoftInputMode(48);
        }
        dk.O(getContext(), this.a, kh6.M0(str != null ? 2131750167 : 2131750047, null), str != null ? null : kh6.M0(2131750048, null), kh6.M0(2131750049, null), str, 12, kh6.M0(str != null ? 2131751293 : 2131751711, null), this.f, new c82(glcVar, (byte) 2));
    }

    public final void j() {
        k29 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(sm0 sm0Var, vy8 vy8Var) {
        mz8 mz8Var = this.y;
        if (mz8Var == null) {
            return;
        }
        qm0 c = sm0Var.c(mz8Var, vy8Var, false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        mz8Var.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.Q != z) {
            lrc lrcVar = this.n;
            if (z) {
                this.T = getCollectionIds();
            } else if (!z2 && (arrayList = this.T) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.T;
                i5b i5bVar = this.e;
                i5bVar.l(arrayList3);
                f(false);
                k29 currentPage = getCurrentPage();
                if (currentPage != null) {
                    int f = currentPage.d ? i5bVar.f(currentPage.e.d) + 1 : 0;
                    lrcVar.f(0.0f, f, f);
                }
            }
            this.Q = z;
            boolean h = h();
            kra kraVar = ((goa) this).b0;
            kraVar.setReorderSaveShown(h);
            kraVar.L1(true);
            kraVar.U0();
            lrcVar.setReordering(z);
            if (z) {
                return;
            }
            q19 q19Var = this.S;
            bm.r(q19Var);
            if (z2 && ((arrayList2 = this.T) == null || !arrayList2.equals(getCollectionIds()))) {
                bm.f3(q19Var);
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
            i5b i5bVar = this.e;
            if (i2 < i5bVar.d().size()) {
                j5b e = (i2 < 0 || i2 >= i5bVar.d().size()) ? null : i5bVar.e(((TL_stars.TL_starGiftCollection) i5bVar.d().get(i2)).collection_id);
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
        cs0 cs0Var = this.h;
        if (cs0Var != null) {
            if (cs0Var.getCurrentPosition() == cs0Var.getNextPosition()) {
                nextPositionAlpha = n(cs0Var.getCurrentPosition()) ? 1.0f : 0.0f;
            } else {
                nextPositionAlpha = (cs0Var.getNextPositionAlpha() * (n(cs0Var.getNextPosition()) ? 1.0f : 0.0f)) + (cs0Var.getCurrentPositionAlpha() * (n(cs0Var.getCurrentPosition()) ? 1.0f : 0.0f));
            }
            FrameLayout frameLayout = this.r;
            float x = j07.x(this.E, (-frameLayout.getTop()) + this.W, 1);
            float M = ((bm.M(68.0f) + 2) * nextPositionAlpha) + x;
            boolean z = this.W > bm.M(184.0f);
            nn0 nn0Var = this.U;
            nn0Var.a(z, true);
            float f = nn0Var.e;
            float U1 = bm.U1(bm.M(60.0f) + x, (bm.M(16.0f) * nextPositionAlpha) + x, f);
            float f2 = (1.0f - nextPositionAlpha) * f;
            this.I.setTranslationY(bm.U1(bm.M(60.0f) + M, M, f) - bm.M(200.0f));
            frameLayout.setTranslationY(U1 - this.V);
            frameLayout.setAlpha(f2);
            frameLayout.setVisibility(f2 <= 0.0f ? 4 : 0);
            this.x.i((!this.e.h() || cs0Var.getPositionAnimated() < 0.5f) ? this.s : this.w, true, true);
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
        dv7.f(i).b(this, dv7.J3);
        dv7.f(i).b(this, dv7.K3);
        dv7.f(i).b(this, 2);
        k29 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        j5b j5bVar = this.d;
        if (j5bVar != null) {
            j5bVar.o = true;
            j5bVar.a();
        }
        i5b i5bVar = this.e;
        if (i5bVar != null) {
            i5bVar.j = true;
            i5bVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        k29 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        dv7.f(i).n(this, dv7.J3);
        dv7.f(i).n(this, dv7.K3);
        dv7.f(i).n(this, 2);
        j5b j5bVar = this.d;
        if (j5bVar != null) {
            j5bVar.o = false;
        }
        i5b i5bVar = this.e;
        if (i5bVar != null) {
            i5bVar.j = false;
        }
    }

    public final void p() {
        l61 l61Var = this.x;
        l61Var.updateColors();
        int i = nwb.Di;
        iwb iwbVar = this.f;
        int g1 = ((goa) this).b0.g1(nwb.w0(i, iwbVar));
        if (!(l61Var.getBackground() instanceof ShapeDrawable)) {
            l61Var.setBackground(nwb.b0(bm.M(19.0f), g1));
        } else if (((ShapeDrawable) l61Var.getBackground()).getPaint().getColor() != g1) {
            nwb.C1(g1, l61Var.getBackground());
            l61Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    k29 k29Var = (k29) view;
                    iwb iwbVar2 = k29Var.c;
                    if (k29Var.r != null) {
                        k29Var.w.setTextColor(nwb.w0(nwb.G6, iwbVar2));
                        k29Var.x.setTextColor(nwb.w0(nwb.Di, iwbVar2));
                    } else {
                        k29Var.F.setTextColor(nwb.w0(nwb.G6, iwbVar2));
                        k29Var.G.setTextColor(nwb.w0(nwb.y6, iwbVar2));
                        k29Var.H.updateColors();
                    }
                }
            }
        }
        this.G.setTextColor(nwb.w0(nwb.j5, iwbVar));
    }

    public final void q() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof k29) {
                k29 k29Var = (k29) view;
                za zaVar = k29Var.f;
                int paddingTop = zaVar.getPaddingTop();
                k29Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(zaVar, new w19(k29Var, paddingTop2, b));
                }
            }
        }
    }

    public final void r() {
        boolean z = !this.e.d().isEmpty() || b();
        cs0 cs0Var = this.h;
        if (cs0Var.getViewPages() != null) {
            for (View view : cs0Var.getViewPages()) {
                if (view instanceof k29) {
                    ((k29) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        lrc lrcVar = this.n;
        if (lrcVar == null) {
            return;
        }
        float min = Math.min(this.M, getTabsHeight() - bm.M(42.0f));
        float l = Utilities.l(bm.A1(min - this.M, -bm.M(42.0f), 0.0f));
        float U1 = bm.U1(0.9f, 1.0f, l);
        lrcVar.setTranslationY(min);
        lrcVar.setScaleX(U1);
        lrcVar.setScaleY(U1);
        cs0 cs0Var = this.h;
        if (cs0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : cs0Var.getViewPages()) {
                if (view instanceof k29) {
                    f += ((k29) view).J ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        lrcVar.setAlpha(r2f.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.V != i) {
            this.V = i;
            o();
        }
    }

    public void setGlassEngine(y35 y35Var) {
        this.P = y35Var;
        cs0 cs0Var = this.h;
        y35Var.c(cs0Var);
        for (View view : cs0Var.getViewPages()) {
            if (view instanceof k29) {
                y35Var.b(((k29) view).f);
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
        k29 currentPage = getCurrentPage();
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
        cs0 cs0Var = this.h;
        if (cs0Var != null) {
            for (View view : cs0Var.getViewPages()) {
                if (view instanceof k29) {
                    ((k29) view).setVisibleHeight(this.W);
                }
            }
        }
    }
}
