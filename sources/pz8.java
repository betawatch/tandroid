// default package

import android.app.Activity;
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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class pz8 extends FrameLayout implements as7 {
    public static final HashMap W = new HashMap();
    public final LinearLayout E;
    public final TextView F;
    public final ei2 G;
    public final FrameLayout H;
    public int I;
    public dy5 J;
    public SpannableStringBuilder K;
    public int L;
    public int M;
    public int N;
    public f25 O;
    public boolean P;
    public int Q;
    public final qy8 R;
    public ArrayList S;
    public final dn0 T;
    public int U;
    public int V;
    public final e a;
    public final int b;
    public final long c;
    public final t2b d;
    public final s2b e;
    public final stb f;
    public final sr0 h;
    public final voc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final b61 x;
    public byte y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pz8(e eVar, Context context, int i, long j, stb stbVar, jm0 jm0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.I = -1;
        sla slaVar = (sla) this;
        this.R = new qy8(slaVar, (byte) 0);
        this.T = new dn0(0, new ty8(slaVar), k63.h, 380L, true);
        this.V = pl.q.y;
        this.a = eVar;
        this.b = i;
        if (vh3.B(j2)) {
            TLRPC.EncryptedChat a1 = ah7.s1(i).a1(Integer.valueOf((int) (4294967295L & j2)));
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
        c3b.v(i, false).M(j3);
        byte b = 1;
        t2b D = c3b.v(i, false).D(j3, true);
        this.d = D;
        s2b C = c3b.v(i, false).C(j3, true);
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
        this.f = stbVar;
        sr0 sr0Var = new sr0(slaVar, context, eVar, b);
        this.h = sr0Var;
        sr0Var.setAllowDisallowInterceptTouch(true);
        sr0Var.setAdapter(new xy8(slaVar, i, stbVar));
        addView(sr0Var, sye.e(-1, -1, es7.D1));
        voc k = sr0Var.k(10, true);
        this.n = k;
        k.h(wtb.xi, wtb.G6, wtb.vi, wtb.yi, wtb.s8);
        k.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        k.setClipToPadding(false);
        k.r = 12;
        k.setPreTabClick(new ty8(slaVar));
        k.setOnTabLongClick(new mg(slaVar, eVar, i, context, stbVar));
        addView(k, sye.e(-1, 42, 48));
        sw8 sw8Var = new sw8(context);
        hm0 c = jm0Var.c(sw8Var, new am0(wtb.d6, stbVar), false);
        c.r(pl.M(8.0f));
        c.s(pl.M(22.0f));
        sw8Var.setBackground(c);
        d5f.b(sw8Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = sye.e(-1, 60, 87);
        e.bottomMargin += pl.n;
        addView(frameLayout, e);
        frameLayout.addView(sw8Var, sye.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.H = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.E = linearLayout;
        linearLayout.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(12.0f), pl.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = wtb.i6;
        fg0 Y = wtb.Y(wtb.v0(i3, stbVar), 24, 24);
        qub M = uub.M(i3);
        linearLayout.setBackground(Y);
        uub.j(linearLayout, Y, null, M, stbVar);
        ei2 ei2Var = new ei2(24, stbVar, context);
        this.G = ei2Var;
        ei2Var.b(wtb.h7, wtb.j7, wtb.k7);
        ei2Var.setDrawUnchecked(true);
        ei2Var.a(false, false);
        ei2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(ei2Var, sye.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.F = textView;
        uub.X(textView, wtb.j5, stbVar);
        zt2.q(14.0f, 1, 2131750208, textView, null);
        linearLayout.addView(textView, sye.t(-2, -2, 16, 9, 0, 0, 0));
        sw8Var.addView(linearLayout, sye.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        d5f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new ie((Object) slaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            ei2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(j3));
        boolean z = j3 < 0 || !(X1 == null || mhc.D(X1) || mhc.v(X1));
        if (!z) {
            str = null;
            i2 = 2131746382;
        } else {
            if (j3 >= 0) {
                str2 = qf6.a0(null, null, 2131746380, vh3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new no2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(qf6.M0(2131746389, null)));
                spannableStringBuilder2.setSpan(new no2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                b61 b61Var = new b61(stbVar, context, true);
                this.x = b61Var;
                b61Var.setUseWrapContent(true);
                b61Var.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
                b61Var.setRoundRadius(pl.M(19.0f));
                b61Var.i(spannableStringBuilder, false, true);
                b61Var.setStateListAnimator(null);
                sw8Var.addView(b61Var, sye.e(-2, -1, 17));
                sw8Var.setOnClickListener(new vy8(slaVar, z, i, (byte) 0));
                b61Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(!d() ? 0 : 8);
                this.y = (byte) 60;
                addView(frameLayout2, sye.e(-1, es7.d3, 87));
                o();
                q();
            }
            i2 = 2131746381;
            str = null;
        }
        str2 = qf6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new no2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(qf6.M0(2131746389, null)));
        spannableStringBuilder22.setSpan(new no2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        b61 b61Var2 = new b61(stbVar, context, true);
        this.x = b61Var2;
        b61Var2.setUseWrapContent(true);
        b61Var2.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        b61Var2.setRoundRadius(pl.M(19.0f));
        b61Var2.i(spannableStringBuilder3, false, true);
        b61Var2.setStateListAnimator(null);
        sw8Var.addView(b61Var2, sye.e(-2, -1, 17));
        sw8Var.setOnClickListener(new vy8(slaVar, z, i, (byte) 0));
        b61Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(!d() ? 0 : 8);
        this.y = (byte) 60;
        addView(frameLayout2, sye.e(-1, es7.d3, 87));
        o();
        q();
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

    public static void k(a8 a8Var, final t2b t2bVar, final Runnable runnable, final int i) {
        a8Var.setOnClickListener(new View.OnClickListener() { // from class: ry8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t2b t2bVar2 = t2b.this;
                t2bVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(t2bVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = t2bVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    t2bVar2.g = i4;
                    t2bVar2.k(true);
                }
                runnable.run();
            }
        });
        a8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: sy8
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                t2b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        t2b t2bVar;
        lz8 currentPage = getCurrentPage();
        if (currentPage == null || (t2bVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = t2bVar.d;
        new s7a(this.a, this.c, i, new h71((Object) this, i, (Object) currentPage, (byte) 4)).show();
    }

    public final boolean b() {
        s2b s2bVar = this.e;
        return s2bVar.h() && s2bVar.d().size() < ah7.s1(this.b).n4.A.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == ygc.h(i).e() : oe2.w(5, ah7.s1(i).M0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.H3;
        LinearLayout linearLayout = this.E;
        b61 b61Var = this.x;
        long j = this.c;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                b61Var.setVisibility(d() ? 8 : 0);
                linearLayout.setVisibility(d() ? 0 : 8);
                this.y = (byte) 60;
                Boolean bool = this.d.h;
                if (bool != null) {
                    this.G.a(bool.booleanValue(), true);
                    return;
                }
                return;
            }
            return;
        }
        if (i == es7.I3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                q();
                return;
            }
            return;
        }
        if (i == 2) {
            b61Var.setVisibility(d() ? 8 : 0);
            linearLayout.setVisibility(d() ? 0 : 8);
            this.y = (byte) 60;
            setVisibleHeight(this.V);
        }
    }

    public final void e() {
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        if (this.Q > 0) {
            ArrayList d = this.e.d();
            int i = 0;
            while (true) {
                if (i >= d.size()) {
                    i = -1;
                    tL_starGiftCollection = null;
                    break;
                } else {
                    if (((TL_stars.TL_starGiftCollection) d.get(i)).collection_id == this.Q) {
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i < 0 || tL_starGiftCollection == null) {
                return;
            }
            this.Q = 0;
            this.n.e(tL_starGiftCollection.collection_id, i + 1);
        }
    }

    public final void f(boolean z) {
        sr0 sr0Var = this.h;
        if (sr0Var == null || this.n == null) {
            return;
        }
        sr0Var.l(z);
        e();
    }

    public final boolean g() {
        ArrayList arrayList;
        t2b t2bVar;
        lz8 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (t2bVar = currentPage.e) == null || !t2bVar.l(currentPage.I)) {
            return (!this.P || (arrayList = this.S) == null || arrayList.equals(getCollectionIds())) ? false : true;
        }
        return true;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - x07.x(this.y, Math.max(pl.M(240.0f), this.V) + (-r0.getTop()), 1);
        if (this.V < pl.M(240.0f)) {
            translationY += Math.min(pl.M(240.0f) - this.V, pl.M(this.y));
        }
        return (int) (pl.M(this.y) - translationY);
    }

    public t2b getCurrentList() {
        lz8 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public mc9 getCurrentListView() {
        lz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public lz8 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (lz8) currentView;
    }

    public int getGiftsCount() {
        int i;
        t2b t2bVar;
        int i2;
        lz8 currentPage = getCurrentPage();
        t2b t2bVar2 = this.d;
        if (currentPage == null || (t2bVar = currentPage.e) == t2bVar2) {
            if (t2bVar2 != null && (i = t2bVar2.n) > 0) {
                return i;
            }
        } else if (t2bVar != null && (i2 = t2bVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            TLRPC.UserFull Y1 = ah7.s1(i3).Y1(j);
            if (Y1 != null) {
                return Y1.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull N0 = ah7.s1(i3).N0(-j);
        if (N0 != null) {
            return N0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        t2b t2bVar = this.d;
        if (t2bVar != null && !t2bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < t2bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) t2bVar.l.get(i2)).gift.getDocument();
                if (document != null && hashSet.add(Long.valueOf(document.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(document.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        sr0 sr0Var = this.h;
        float f = 0.0f;
        if (sr0Var.getViewPages() != null) {
            for (View view : sr0Var.getViewPages()) {
                if (view instanceof lz8) {
                    f = (((lz8) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        voc vocVar = this.n;
        if (vocVar != null) {
            return vocVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.P) {
            return true;
        }
        lz8 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public final void i(qic qicVar, String str) {
        xx5 xx5Var;
        Context context = getContext();
        Activity X = pl.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        qd[] qdVarArr = new qd[1];
        stb stbVar = this.f;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        qd qdVar = alertDialog$Builder.a;
        if (str != null) {
            qdVar.S = qf6.M0(2131750166, null);
        } else {
            qdVar.S = qf6.M0(2131750046, null);
            qdVar.U = qf6.M0(2131750047, null);
        }
        az8 az8Var = new az8(this, context, stbVar);
        az8Var.s0 = true;
        az8Var.setOnEditorActionListener(new gw0(az8Var, qicVar, qdVarArr, currentFocus, (byte) 1));
        iw6.d0(this.b).O(pl.G0(), true);
        az8Var.setTextSize(1, 18.0f);
        uub.X(az8Var, wtb.j5, stbVar);
        uub.l(az8Var, 34, wtb.Oi, stbVar);
        az8Var.setHintText(qf6.M0(2131750048, null));
        az8Var.setFocusable(true);
        az8Var.setInputType(147457);
        uub.F(az8Var, wtb.k6, wtb.l6, wtb.p7, stbVar);
        az8Var.setImeOptions(6);
        az8Var.setBackgroundDrawable(null);
        az8Var.setPadding(0, pl.M(6.0f), 0, pl.M(6.0f));
        az8Var.addTextChangedListener(new zy1((View) az8Var, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        az8Var.setText(str);
        linearLayout.addView(az8Var, sye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        qdVar.a = pl.M(292.0f);
        alertDialog$Builder.j(qf6.M0(str != null ? 2131751292 : 2131751710, null), new md8((Object) az8Var, (Object) qicVar, (byte) 14));
        byte b = 7;
        alertDialog$Builder.g(qf6.M0(2131752562, null), new zf8((byte) 7));
        qdVarArr[0] = qdVar;
        dy5 dy5Var = this.J;
        if (dy5Var != null && (xx5Var = dy5Var.m) != null) {
            xx5Var.setSoftInputMode(48);
        }
        pl.W2(X, this.a.getClassGuid());
        qdVarArr[0].setOnDismissListener(new lf(this, az8Var, X, b));
        qdVarArr[0].setOnShowListener(new qg(az8Var, (byte) 5));
        qdVarArr[0].show();
        qd qdVar2 = qdVarArr[0];
        qdVar2.k0 = false;
        qdVar2.c(-1);
        az8Var.setSelection(az8Var.getText().length());
    }

    public final void j() {
        lz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void l(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.P != z) {
            voc vocVar = this.n;
            if (z) {
                this.S = getCollectionIds();
            } else if (!z2 && (arrayList = this.S) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.S;
                s2b s2bVar = this.e;
                s2bVar.l(arrayList3);
                f(false);
                lz8 currentPage = getCurrentPage();
                if (currentPage != null) {
                    int f = currentPage.d ? s2bVar.f(currentPage.e.d) + 1 : 0;
                    vocVar.f(0.0f, f, f);
                }
            }
            this.P = z;
            boolean h = h();
            uoa uoaVar = ((sla) this).a0;
            uoaVar.setReorderSaveShown(h);
            uoaVar.L1(true);
            uoaVar.U0();
            vocVar.setReordering(z);
            if (z) {
                return;
            }
            qy8 qy8Var = this.R;
            pl.r(qy8Var);
            if (z2 && ((arrayList2 = this.S) == null || !arrayList2.equals(getCollectionIds()))) {
                pl.e3(qy8Var);
            }
            this.S = null;
        }
    }

    public final boolean m(int i) {
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            s2b s2bVar = this.e;
            if (i2 < s2bVar.d().size()) {
                t2b e = (i2 < 0 || i2 >= s2bVar.d().size()) ? null : s2bVar.e(((TL_stars.TL_starGiftCollection) s2bVar.d().get(i2)).collection_id);
                if (e != null) {
                    return e.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void n() {
        float nextPositionAlpha;
        y21 y21Var;
        sr0 sr0Var = this.h;
        if (sr0Var != null) {
            if (sr0Var.getCurrentPosition() == sr0Var.getNextPosition()) {
                nextPositionAlpha = m(sr0Var.getCurrentPosition()) ? 1.0f : 0.0f;
            } else {
                nextPositionAlpha = (sr0Var.getNextPositionAlpha() * (m(sr0Var.getNextPosition()) ? 1.0f : 0.0f)) + (sr0Var.getCurrentPositionAlpha() * (m(sr0Var.getCurrentPosition()) ? 1.0f : 0.0f));
            }
            FrameLayout frameLayout = this.r;
            float x = x07.x(this.y, (-frameLayout.getTop()) + this.V, 1);
            float M = ((pl.M(68.0f) + 2) * nextPositionAlpha) + x;
            boolean z = this.V > pl.M(184.0f);
            dn0 dn0Var = this.T;
            dn0Var.a(z, true);
            float f = dn0Var.e;
            float T1 = pl.T1(pl.M(60.0f) + x, (pl.M(16.0f) * nextPositionAlpha) + x, f);
            float f2 = (1.0f - nextPositionAlpha) * f;
            this.H.setTranslationY(pl.T1(pl.M(60.0f) + M, M, f) - pl.M(200.0f));
            frameLayout.setTranslationY(T1 - this.U);
            frameLayout.setAlpha(f2);
            frameLayout.setVisibility(f2 <= 0.0f ? 4 : 0);
            this.x.i((!this.e.h() || sr0Var.getPositionAnimated() < 0.5f) ? this.s : this.w, true, true);
            u31 u31Var = u31.x;
            if (u31Var == null || (y21Var = u31Var.e) == null) {
                return;
            }
            y21Var.updatePosition();
        }
    }

    public final void o() {
        b61 b61Var = this.x;
        b61Var.updateColors();
        int i = wtb.Fi;
        stb stbVar = this.f;
        int g1 = ((sla) this).a0.g1(wtb.v0(i, stbVar));
        if (!(b61Var.getBackground() instanceof ShapeDrawable)) {
            b61Var.setBackground(wtb.b0(pl.M(19.0f), g1));
        } else if (((ShapeDrawable) b61Var.getBackground()).getPaint().getColor() != g1) {
            wtb.A1(g1, b61Var.getBackground());
            b61Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    lz8 lz8Var = (lz8) view;
                    stb stbVar2 = lz8Var.c;
                    if (lz8Var.r != null) {
                        lz8Var.w.setTextColor(wtb.v0(wtb.G6, stbVar2));
                        lz8Var.x.setTextColor(wtb.v0(wtb.Fi, stbVar2));
                    } else {
                        lz8Var.F.setTextColor(wtb.v0(wtb.G6, stbVar2));
                        lz8Var.G.setTextColor(wtb.v0(wtb.y6, stbVar2));
                        lz8Var.H.updateColors();
                    }
                }
            }
        }
        this.F.setTextColor(wtb.v0(wtb.j5, stbVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        es7.f(i).b(this, es7.H3);
        es7.f(i).b(this, es7.I3);
        es7.f(i).b(this, 2);
        lz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        q();
        t2b t2bVar = this.d;
        if (t2bVar != null) {
            t2bVar.o = true;
            t2bVar.a();
        }
        s2b s2bVar = this.e;
        if (s2bVar != null) {
            s2bVar.j = true;
            s2bVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        lz8 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        es7.f(i).n(this, es7.H3);
        es7.f(i).n(this, es7.I3);
        es7.f(i).n(this, 2);
        t2b t2bVar = this.d;
        if (t2bVar != null) {
            t2bVar.o = false;
        }
        s2b s2bVar = this.e;
        if (s2bVar != null) {
            s2bVar.j = false;
        }
    }

    public final void p() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof lz8) {
                lz8 lz8Var = (lz8) view;
                wa waVar = lz8Var.f;
                int paddingTop = waVar.getPaddingTop();
                lz8Var.h();
                int paddingTop2 = paddingTop - waVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    pl.K(waVar, new wy8(lz8Var, paddingTop2, b));
                }
            }
        }
    }

    public final void q() {
        boolean z = !this.e.d().isEmpty() || b();
        sr0 sr0Var = this.h;
        if (sr0Var.getViewPages() != null) {
            for (View view : sr0Var.getViewPages()) {
                if (view instanceof lz8) {
                    ((lz8) view).setHasTabs(z);
                }
            }
        }
    }

    public final void r() {
        float f;
        voc vocVar = this.n;
        if (vocVar == null) {
            return;
        }
        float min = Math.min(this.L, getTabsHeight() - pl.M(42.0f));
        float l = Utilities.l(pl.z1(min - this.L, -pl.M(42.0f), 0.0f));
        float T1 = pl.T1(0.9f, 1.0f, l);
        vocVar.setTranslationY(min);
        vocVar.setScaleX(T1);
        vocVar.setScaleY(T1);
        sr0 sr0Var = this.h;
        if (sr0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : sr0Var.getViewPages()) {
                if (view instanceof lz8) {
                    f += ((lz8) view).J ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        vocVar.setAlpha(yze.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.U != i) {
            this.U = i;
            n();
        }
    }

    public void setGlassEngine(f25 f25Var) {
        this.O = f25Var;
        sr0 sr0Var = this.h;
        f25Var.c(sr0Var);
        for (View view : sr0Var.getViewPages()) {
            if (view instanceof lz8) {
                f25Var.b(((lz8) view).f);
            }
        }
    }

    public void setPaddingTop(int i) {
        if (this.L != i) {
            this.L = i;
            p();
            r();
            n();
        }
    }

    public void setReordering(boolean z) {
        lz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.setReordering(z);
        }
    }

    public void setReorderingCollections(boolean z) {
        l(z, true);
    }

    public void setVisibleHeight(int i) {
        this.V = i;
        n();
        sr0 sr0Var = this.h;
        if (sr0Var != null) {
            for (View view : sr0Var.getViewPages()) {
                if (view instanceof lz8) {
                    ((lz8) view).setVisibleHeight(this.V);
                }
            }
        }
    }
}
