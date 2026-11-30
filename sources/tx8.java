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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class tx8 extends FrameLayout implements hq7 {
    public static final HashMap V = new HashMap();
    public final LinearLayout E;
    public final TextView F;
    public final yg2 G;
    public final FrameLayout H;
    public int I;
    public jw5 J;
    public SpannableStringBuilder K;
    public int L;
    public int M;
    public int N;
    public n05 O;
    public boolean P;
    public int Q;
    public final uw8 R;
    public final fm0 S;
    public int T;
    public int U;
    public final e a;
    public final int b;
    public final long c;
    public final v0b d;
    public final t0b e;
    public final trb f;
    public final uq0 h;
    public final tmc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final d51 x;
    public byte y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tx8(e eVar, Context context, int i, long j, trb trbVar, ll0 ll0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.I = -1;
        wja wjaVar = (wja) this;
        this.R = new uw8(wjaVar, (byte) 0);
        this.S = new fm0(0, new xw8(wjaVar), v43.h, 380L, true);
        this.U = hl.q.y;
        this.a = eVar;
        this.b = i;
        if (ig3.B(j2)) {
            TLRPC.EncryptedChat a1 = ef7.s1(i).a1(Integer.valueOf((int) (4294967295L & j2)));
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
        e1b.v(i, false).M(j3);
        byte b = 1;
        v0b D = e1b.v(i, false).D(j3, true);
        this.d = D;
        t0b C = e1b.v(i, false).C(j3, true);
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
        this.f = trbVar;
        uq0 uq0Var = new uq0(wjaVar, context, eVar, b);
        this.h = uq0Var;
        uq0Var.setAllowDisallowInterceptTouch(true);
        uq0Var.setAdapter(new bx8(wjaVar, i, trbVar));
        addView(uq0Var, rwe.e(-1, -1, lq7.D1));
        tmc l = uq0Var.l(10, true);
        this.n = l;
        l.h(xrb.xi, xrb.G6, xrb.vi, xrb.yi, xrb.s8);
        l.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        l.setClipToPadding(false);
        l.r = 12;
        l.setPreTabClick(new xw8(wjaVar));
        l.setOnTabLongClick(new eg(wjaVar, eVar, i, context, trbVar));
        addView(l, rwe.e(-1, 42, 48));
        xu8 xu8Var = new xu8(context);
        jl0 c = ll0Var.c(xu8Var, new cl0(xrb.d6, trbVar), false);
        c.r(hl.M(8.0f));
        c.s(hl.M(22.0f));
        xu8Var.setBackground(c);
        c3f.b(xu8Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = rwe.e(-1, 60, 87);
        e.bottomMargin += hl.n;
        addView(frameLayout, e);
        frameLayout.addView(xu8Var, rwe.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.H = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.E = linearLayout;
        linearLayout.setPadding(hl.M(12.0f), hl.M(8.0f), hl.M(12.0f), hl.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = xrb.i6;
        hf0 Y = xrb.Y(xrb.v0(i3, trbVar), 24, 24);
        rsb M = vsb.M(i3);
        linearLayout.setBackground(Y);
        vsb.j(linearLayout, Y, null, M, trbVar);
        yg2 yg2Var = new yg2(24, trbVar, context);
        this.G = yg2Var;
        yg2Var.b(xrb.h7, xrb.j7, xrb.k7);
        yg2Var.setDrawUnchecked(true);
        yg2Var.a(false, false);
        yg2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(yg2Var, rwe.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.F = textView;
        vsb.X(textView, xrb.j5, trbVar);
        ls2.q(14.0f, 1, 2131750208, textView, null);
        linearLayout.addView(textView, rwe.t(-2, -2, 16, 9, 0, 0, 0));
        xu8Var.addView(linearLayout, rwe.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        c3f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new ae((Object) wjaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            yg2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(j3));
        boolean z = j3 < 0 || !(X1 == null || jfc.D(X1) || jfc.v(X1));
        if (!z) {
            str = null;
            i2 = 2131746387;
        } else {
            if (j3 >= 0) {
                str2 = xd6.a0(null, null, 2131746385, ig3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new gn2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(xd6.M0(2131746394, null)));
                spannableStringBuilder2.setSpan(new gn2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                d51 d51Var = new d51(trbVar, context, true);
                this.x = d51Var;
                d51Var.setUseWrapContent(true);
                d51Var.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
                d51Var.setRoundRadius(hl.M(19.0f));
                d51Var.i(spannableStringBuilder, false, true);
                d51Var.setStateListAnimator(null);
                xu8Var.addView(d51Var, rwe.e(-2, -1, 17));
                xu8Var.setOnClickListener(new zw8(wjaVar, z, i, (byte) 0));
                d51Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(!d() ? 0 : 8);
                this.y = (byte) 60;
                addView(frameLayout2, rwe.e(-1, lq7.d3, 87));
                m();
                o();
            }
            i2 = 2131746386;
            str = null;
        }
        str2 = xd6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new gn2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(xd6.M0(2131746394, null)));
        spannableStringBuilder22.setSpan(new gn2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        d51 d51Var2 = new d51(trbVar, context, true);
        this.x = d51Var2;
        d51Var2.setUseWrapContent(true);
        d51Var2.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        d51Var2.setRoundRadius(hl.M(19.0f));
        d51Var2.i(spannableStringBuilder3, false, true);
        d51Var2.setStateListAnimator(null);
        xu8Var.addView(d51Var2, rwe.e(-2, -1, 17));
        xu8Var.setOnClickListener(new zw8(wjaVar, z, i, (byte) 0));
        d51Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(!d() ? 0 : 8);
        this.y = (byte) 60;
        addView(frameLayout2, rwe.e(-1, lq7.d3, 87));
        m();
        o();
    }

    public static void j(a8 a8Var, final v0b v0bVar, final Runnable runnable, final int i) {
        a8Var.setOnClickListener(new View.OnClickListener() { // from class: vw8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                v0b v0bVar2 = v0b.this;
                v0bVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(v0bVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = v0bVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    v0bVar2.g = i4;
                    v0bVar2.k(true);
                }
                runnable.run();
            }
        });
        a8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: ww8
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                v0b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        v0b v0bVar;
        px8 currentPage = getCurrentPage();
        if (currentPage == null || (v0bVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = v0bVar.d;
        new z5a(this.a, this.c, i, new j61((Object) this, i, (Object) currentPage, (byte) 3)).show();
    }

    public final boolean b() {
        t0b t0bVar = this.e;
        return t0bVar.h() && t0bVar.d().size() < ef7.s1(this.b).l4.z.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == wec.h(i).e() : gd2.w(5, ef7.s1(i).M0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.H3;
        LinearLayout linearLayout = this.E;
        d51 d51Var = this.x;
        long j = this.c;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                d51Var.setVisibility(d() ? 8 : 0);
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
        if (i == lq7.I3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                o();
                return;
            }
            return;
        }
        if (i == 2) {
            d51Var.setVisibility(d() ? 8 : 0);
            linearLayout.setVisibility(d() ? 0 : 8);
            this.y = (byte) 60;
            setVisibleHeight(this.U);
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
        uq0 uq0Var = this.h;
        if (uq0Var == null || this.n == null) {
            return;
        }
        uq0Var.m(z);
        e();
    }

    public final boolean g() {
        if (this.P) {
            return true;
        }
        px8 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - uv6.y(this.y, Math.max(hl.M(240.0f), this.U) + (-r0.getTop()), 1);
        if (this.U < hl.M(240.0f)) {
            translationY += Math.min(hl.M(240.0f) - this.U, hl.M(this.y));
        }
        return (int) (hl.M(this.y) - translationY);
    }

    public v0b getCurrentList() {
        px8 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public ra9 getCurrentListView() {
        px8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public px8 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (px8) currentView;
    }

    public int getGiftsCount() {
        int i;
        v0b v0bVar;
        int i2;
        px8 currentPage = getCurrentPage();
        v0b v0bVar2 = this.d;
        if (currentPage == null || (v0bVar = currentPage.e) == v0bVar2) {
            if (v0bVar2 != null && (i = v0bVar2.n) > 0) {
                return i;
            }
        } else if (v0bVar != null && (i2 = v0bVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            TLRPC.UserFull Y1 = ef7.s1(i3).Y1(j);
            if (Y1 != null) {
                return Y1.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull N0 = ef7.s1(i3).N0(-j);
        if (N0 != null) {
            return N0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        v0b v0bVar = this.d;
        if (v0bVar != null && !v0bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < v0bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) v0bVar.l.get(i2)).gift.getDocument();
                if (document != null && hashSet.add(Long.valueOf(document.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(document.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        uq0 uq0Var = this.h;
        float f = 0.0f;
        if (uq0Var.getViewPages() != null) {
            for (View view : uq0Var.getViewPages()) {
                if (view instanceof px8) {
                    f = (((px8) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        tmc tmcVar = this.n;
        if (tmcVar != null) {
            return tmcVar.getAlpha();
        }
        return 0.0f;
    }

    public final void h(ngc ngcVar, String str) {
        dw5 dw5Var;
        Context context = getContext();
        Activity X = hl.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        id[] idVarArr = new id[1];
        trb trbVar = this.f;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        id idVar = alertDialog$Builder.a;
        if (str != null) {
            idVar.S = xd6.M0(2131750166, null);
        } else {
            idVar.S = xd6.M0(2131750046, null);
            idVar.U = xd6.M0(2131750047, null);
        }
        ex8 ex8Var = new ex8(this, context, trbVar);
        ex8Var.s0 = true;
        ex8Var.setOnEditorActionListener(new iv0(ex8Var, ngcVar, idVarArr, currentFocus, (byte) 1));
        qu6.d0(this.b).O(hl.G0(), true);
        ex8Var.setTextSize(1, 18.0f);
        vsb.X(ex8Var, xrb.j5, trbVar);
        vsb.l(ex8Var, 34, xrb.Oi, trbVar);
        ex8Var.setHintText(xd6.M0(2131750048, null));
        ex8Var.setFocusable(true);
        ex8Var.setInputType(147457);
        vsb.F(ex8Var, xrb.k6, xrb.l6, xrb.p7, trbVar);
        ex8Var.setImeOptions(6);
        ex8Var.setBackgroundDrawable(null);
        ex8Var.setPadding(0, hl.M(6.0f), 0, hl.M(6.0f));
        ex8Var.addTextChangedListener(new zx1((View) ex8Var, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        ex8Var.setText(str);
        linearLayout.addView(ex8Var, rwe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        idVar.a = hl.M(292.0f);
        alertDialog$Builder.j(xd6.M0(str != null ? 2131751292 : 2131751710, null), new rb8((Object) ex8Var, (Object) ngcVar, (byte) 14));
        alertDialog$Builder.g(xd6.M0(2131752562, null), new vd8((byte) 8));
        idVarArr[0] = idVar;
        jw5 jw5Var = this.J;
        if (jw5Var != null && (dw5Var = jw5Var.m) != null) {
            dw5Var.setSoftInputMode(48);
        }
        hl.V2(X, this.a.getClassGuid());
        idVarArr[0].setOnDismissListener(new cf(this, ex8Var, X, (byte) 7));
        idVarArr[0].setOnShowListener(new ig(ex8Var, (byte) 5));
        idVarArr[0].show();
        id idVar2 = idVarArr[0];
        idVar2.k0 = false;
        idVar2.c(-1);
        ex8Var.setSelection(ex8Var.getText().length());
    }

    public final void i() {
        px8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.e();
        }
        setReorderingCollections(false);
    }

    public final boolean k(int i) {
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            t0b t0bVar = this.e;
            if (i2 < t0bVar.d().size()) {
                v0b e = (i2 < 0 || i2 >= t0bVar.d().size()) ? null : t0bVar.e(((TL_stars.TL_starGiftCollection) t0bVar.d().get(i2)).collection_id);
                if (e != null) {
                    return e.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void l() {
        float nextPositionAlpha;
        a21 a21Var;
        uq0 uq0Var = this.h;
        if (uq0Var != null) {
            if (uq0Var.getCurrentPosition() == uq0Var.getNextPosition()) {
                nextPositionAlpha = k(uq0Var.getCurrentPosition()) ? 1.0f : 0.0f;
            } else {
                nextPositionAlpha = (uq0Var.getNextPositionAlpha() * (k(uq0Var.getNextPosition()) ? 1.0f : 0.0f)) + (uq0Var.getCurrentPositionAlpha() * (k(uq0Var.getCurrentPosition()) ? 1.0f : 0.0f));
            }
            FrameLayout frameLayout = this.r;
            float y = uv6.y(this.y, (-frameLayout.getTop()) + this.U, 1);
            float M = ((hl.M(68.0f) + 2) * nextPositionAlpha) + y;
            boolean z = this.U > hl.M(184.0f);
            fm0 fm0Var = this.S;
            fm0Var.a(z, true);
            float f = fm0Var.e;
            float S1 = hl.S1(hl.M(60.0f) + y, (hl.M(16.0f) * nextPositionAlpha) + y, f);
            float f2 = (1.0f - nextPositionAlpha) * f;
            this.H.setTranslationY(hl.S1(hl.M(60.0f) + M, M, f) - hl.M(200.0f));
            frameLayout.setTranslationY(S1 - this.T);
            frameLayout.setAlpha(f2);
            frameLayout.setVisibility(f2 <= 0.0f ? 4 : 0);
            this.x.i((!this.e.h() || uq0Var.getPositionAnimated() < 0.5f) ? this.s : this.w, true, true);
            w21 w21Var = w21.x;
            if (w21Var == null || (a21Var = w21Var.e) == null) {
                return;
            }
            a21Var.updatePosition();
        }
    }

    public final void m() {
        d51 d51Var = this.x;
        d51Var.updateColors();
        int i = xrb.Fi;
        trb trbVar = this.f;
        int c1 = ((wja) this).W.c1(xrb.v0(i, trbVar));
        if (!(d51Var.getBackground() instanceof ShapeDrawable)) {
            d51Var.setBackground(xrb.b0(hl.M(19.0f), c1));
        } else if (((ShapeDrawable) d51Var.getBackground()).getPaint().getColor() != c1) {
            xrb.A1(c1, d51Var.getBackground());
            d51Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    px8 px8Var = (px8) view;
                    trb trbVar2 = px8Var.c;
                    if (px8Var.r != null) {
                        px8Var.w.setTextColor(xrb.v0(xrb.G6, trbVar2));
                        px8Var.x.setTextColor(xrb.v0(xrb.Fi, trbVar2));
                    } else {
                        px8Var.F.setTextColor(xrb.v0(xrb.G6, trbVar2));
                        px8Var.G.setTextColor(xrb.v0(xrb.y6, trbVar2));
                        px8Var.H.updateColors();
                    }
                }
            }
        }
        this.F.setTextColor(xrb.v0(xrb.j5, trbVar));
    }

    public final void n() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof px8) {
                px8 px8Var = (px8) view;
                wa waVar = px8Var.f;
                int paddingTop = waVar.getPaddingTop();
                px8Var.g();
                int paddingTop2 = paddingTop - waVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    hl.K(waVar, new ax8(px8Var, paddingTop2, b));
                }
            }
        }
    }

    public final void o() {
        boolean z = !this.e.d().isEmpty() || b();
        uq0 uq0Var = this.h;
        if (uq0Var.getViewPages() != null) {
            for (View view : uq0Var.getViewPages()) {
                if (view instanceof px8) {
                    ((px8) view).setHasTabs(z);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        lq7.f(i).b(this, lq7.H3);
        lq7.f(i).b(this, lq7.I3);
        lq7.f(i).b(this, 2);
        px8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f(false);
        }
        f(false);
        o();
        v0b v0bVar = this.d;
        if (v0bVar != null) {
            v0bVar.o = true;
            v0bVar.a();
        }
        t0b t0bVar = this.e;
        if (t0bVar != null) {
            t0bVar.j = true;
            t0bVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        px8 currentPage = getCurrentPage();
        i();
        if (currentPage != null) {
            currentPage.e();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        lq7.f(i).n(this, lq7.H3);
        lq7.f(i).n(this, lq7.I3);
        lq7.f(i).n(this, 2);
        v0b v0bVar = this.d;
        if (v0bVar != null) {
            v0bVar.o = false;
        }
        t0b t0bVar = this.e;
        if (t0bVar != null) {
            t0bVar.j = false;
        }
    }

    public final void p() {
        float f;
        tmc tmcVar = this.n;
        if (tmcVar == null) {
            return;
        }
        float min = Math.min(this.L, getTabsHeight() - hl.M(42.0f));
        float l = Utilities.l(hl.y1(min - this.L, -hl.M(42.0f), 0.0f));
        float S1 = hl.S1(0.9f, 1.0f, l);
        tmcVar.setTranslationY(min);
        tmcVar.setScaleX(S1);
        tmcVar.setScaleY(S1);
        uq0 uq0Var = this.h;
        if (uq0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : uq0Var.getViewPages()) {
                if (view instanceof px8) {
                    f += ((px8) view).I ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        tmcVar.setAlpha(xxe.a(f, 0.0f, 1.0f) * l);
    }

    public abstract void q(boolean z);

    public void setButtonOffset(int i) {
        if (this.T != i) {
            this.T = i;
            l();
        }
    }

    public void setGlassEngine(n05 n05Var) {
        this.O = n05Var;
        uq0 uq0Var = this.h;
        n05Var.c(uq0Var);
        for (View view : uq0Var.getViewPages()) {
            if (view instanceof px8) {
                n05Var.b(((px8) view).f);
            }
        }
    }

    public void setPaddingTop(int i) {
        if (this.L != i) {
            this.L = i;
            n();
            p();
            l();
        }
    }

    public void setReordering(boolean z) {
        px8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.setReordering(z);
        }
    }

    public void setReorderingCollections(boolean z) {
        if (this.P != z) {
            this.P = z;
            q(g());
            this.n.setReordering(z);
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.j3(false);
                    hl.d3(new f86(profileActivity, (byte) 28));
                }
            }
            if (z) {
                return;
            }
            uw8 uw8Var = this.R;
            hl.r(uw8Var);
            hl.d3(uw8Var);
        }
    }

    public void setVisibleHeight(int i) {
        this.U = i;
        l();
        uq0 uq0Var = this.h;
        if (uq0Var != null) {
            for (View view : uq0Var.getViewPages()) {
                if (view instanceof px8) {
                    ((px8) view).setVisibleHeight(this.U);
                }
            }
        }
    }
}
