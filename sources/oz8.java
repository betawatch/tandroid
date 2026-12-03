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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract class oz8 extends FrameLayout implements as7 {
    public static final HashMap V = new HashMap();
    public final LinearLayout E;
    public final TextView F;
    public final di2 G;
    public final FrameLayout H;
    public int I;
    public cy5 J;
    public SpannableStringBuilder K;
    public int L;
    public int M;
    public int N;
    public e25 O;
    public boolean P;
    public int Q;
    public final py8 R;
    public final cn0 S;
    public int T;
    public int U;
    public final e a;
    public final int b;
    public final long c;
    public final t2b d;
    public final s2b e;
    public final stb f;
    public final rr0 h;
    public final voc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final a61 x;
    public byte y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oz8(e eVar, Context context, int i, long j, stb stbVar, im0 im0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.I = -1;
        rla rlaVar = (rla) this;
        this.R = new py8(rlaVar, (byte) 0);
        this.S = new cn0(0, new sy8(rlaVar), j63.h, 380L, true);
        this.U = ol.q.y;
        this.a = eVar;
        this.b = i;
        if (uh3.B(j2)) {
            TLRPC.EncryptedChat a1 = zg7.s1(i).a1(Integer.valueOf((int) (4294967295L & j2)));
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
        rr0 rr0Var = new rr0(rlaVar, context, eVar, b);
        this.h = rr0Var;
        rr0Var.setAllowDisallowInterceptTouch(true);
        rr0Var.setAdapter(new wy8(rlaVar, i, stbVar));
        addView(rr0Var, tye.e(-1, -1, es7.D1));
        voc k = rr0Var.k(10, true);
        this.n = k;
        k.h(xtb.xi, xtb.G6, xtb.vi, xtb.yi, xtb.s8);
        k.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        k.setClipToPadding(false);
        k.r = 12;
        k.setPreTabClick(new sy8(rlaVar));
        k.setOnTabLongClick(new lg(rlaVar, eVar, i, context, stbVar));
        addView(k, tye.e(-1, 42, 48));
        sw8 sw8Var = new sw8(context);
        gm0 c = im0Var.c(sw8Var, new zl0(xtb.d6, stbVar), false);
        c.r(ol.M(8.0f));
        c.s(ol.M(22.0f));
        sw8Var.setBackground(c);
        e5f.b(sw8Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = tye.e(-1, 60, 87);
        e.bottomMargin += ol.n;
        addView(frameLayout, e);
        frameLayout.addView(sw8Var, tye.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.H = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.E = linearLayout;
        linearLayout.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(12.0f), ol.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = xtb.i6;
        eg0 Y = xtb.Y(xtb.v0(i3, stbVar), 24, 24);
        rub M = vub.M(i3);
        linearLayout.setBackground(Y);
        vub.j(linearLayout, Y, null, M, stbVar);
        di2 di2Var = new di2(24, stbVar, context);
        this.G = di2Var;
        di2Var.b(xtb.h7, xtb.j7, xtb.k7);
        di2Var.setDrawUnchecked(true);
        di2Var.a(false, false);
        di2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(di2Var, tye.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.F = textView;
        vub.X(textView, xtb.j5, stbVar);
        wt2.r(14.0f, 1, 2131750208, textView, null);
        linearLayout.addView(textView, tye.t(-2, -2, 16, 9, 0, 0, 0));
        sw8Var.addView(linearLayout, tye.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        e5f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new he((Object) rlaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            di2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(j3));
        boolean z = j3 < 0 || !(X1 == null || mhc.D(X1) || mhc.v(X1));
        if (!z) {
            str = null;
            i2 = 2131746382;
        } else {
            if (j3 >= 0) {
                str2 = pf6.a0(null, null, 2131746380, uh3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new mo2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(pf6.M0(2131746389, null)));
                spannableStringBuilder2.setSpan(new mo2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                a61 a61Var = new a61(stbVar, context, true);
                this.x = a61Var;
                a61Var.setUseWrapContent(true);
                a61Var.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
                a61Var.setRoundRadius(ol.M(19.0f));
                a61Var.i(spannableStringBuilder, false, true);
                a61Var.setStateListAnimator(null);
                sw8Var.addView(a61Var, tye.e(-2, -1, 17));
                sw8Var.setOnClickListener(new uy8(rlaVar, z, i, (byte) 0));
                a61Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(!d() ? 0 : 8);
                this.y = (byte) 60;
                addView(frameLayout2, tye.e(-1, es7.d3, 87));
                m();
                o();
            }
            i2 = 2131746381;
            str = null;
        }
        str2 = pf6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new mo2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(pf6.M0(2131746389, null)));
        spannableStringBuilder22.setSpan(new mo2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        a61 a61Var2 = new a61(stbVar, context, true);
        this.x = a61Var2;
        a61Var2.setUseWrapContent(true);
        a61Var2.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        a61Var2.setRoundRadius(ol.M(19.0f));
        a61Var2.i(spannableStringBuilder3, false, true);
        a61Var2.setStateListAnimator(null);
        sw8Var.addView(a61Var2, tye.e(-2, -1, 17));
        sw8Var.setOnClickListener(new uy8(rlaVar, z, i, (byte) 0));
        a61Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(!d() ? 0 : 8);
        this.y = (byte) 60;
        addView(frameLayout2, tye.e(-1, es7.d3, 87));
        m();
        o();
    }

    public static void j(a8 a8Var, final t2b t2bVar, final Runnable runnable, final int i) {
        a8Var.setOnClickListener(new View.OnClickListener() { // from class: qy8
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
        a8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: ry8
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
        kz8 currentPage = getCurrentPage();
        if (currentPage == null || (t2bVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = t2bVar.d;
        new s7a(this.a, this.c, i, new g71((Object) this, i, (Object) currentPage, (byte) 4)).show();
    }

    public final boolean b() {
        s2b s2bVar = this.e;
        return s2bVar.h() && s2bVar.d().size() < zg7.s1(this.b).l4.z.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == ygc.h(i).e() : ne2.w(5, zg7.s1(i).M0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.H3;
        LinearLayout linearLayout = this.E;
        a61 a61Var = this.x;
        long j = this.c;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                a61Var.setVisibility(d() ? 8 : 0);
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
                o();
                return;
            }
            return;
        }
        if (i == 2) {
            a61Var.setVisibility(d() ? 8 : 0);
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
        rr0 rr0Var = this.h;
        if (rr0Var == null || this.n == null) {
            return;
        }
        rr0Var.l(z);
        e();
    }

    public final boolean g() {
        if (this.P) {
            return true;
        }
        kz8 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - ny6.x(this.y, Math.max(ol.M(240.0f), this.U) + (-r0.getTop()), 1);
        if (this.U < ol.M(240.0f)) {
            translationY += Math.min(ol.M(240.0f) - this.U, ol.M(this.y));
        }
        return (int) (ol.M(this.y) - translationY);
    }

    public t2b getCurrentList() {
        kz8 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public mc9 getCurrentListView() {
        kz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public kz8 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (kz8) currentView;
    }

    public int getGiftsCount() {
        int i;
        t2b t2bVar;
        int i2;
        kz8 currentPage = getCurrentPage();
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
            TLRPC.UserFull Y1 = zg7.s1(i3).Y1(j);
            if (Y1 != null) {
                return Y1.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull N0 = zg7.s1(i3).N0(-j);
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
        rr0 rr0Var = this.h;
        float f = 0.0f;
        if (rr0Var.getViewPages() != null) {
            for (View view : rr0Var.getViewPages()) {
                if (view instanceof kz8) {
                    f = (((kz8) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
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

    public final void h(qic qicVar, String str) {
        wx5 wx5Var;
        Context context = getContext();
        Activity X = ol.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        pd[] pdVarArr = new pd[1];
        stb stbVar = this.f;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        pd pdVar = alertDialog$Builder.a;
        if (str != null) {
            pdVar.S = pf6.M0(2131750166, null);
        } else {
            pdVar.S = pf6.M0(2131750046, null);
            pdVar.U = pf6.M0(2131750047, null);
        }
        zy8 zy8Var = new zy8(this, context, stbVar);
        zy8Var.s0 = true;
        zy8Var.setOnEditorActionListener(new fw0(zy8Var, qicVar, pdVarArr, currentFocus, (byte) 1));
        hw6.d0(this.b).O(ol.G0(), true);
        zy8Var.setTextSize(1, 18.0f);
        vub.X(zy8Var, xtb.j5, stbVar);
        vub.l(zy8Var, 34, xtb.Oi, stbVar);
        zy8Var.setHintText(pf6.M0(2131750048, null));
        zy8Var.setFocusable(true);
        zy8Var.setInputType(147457);
        vub.F(zy8Var, xtb.k6, xtb.l6, xtb.p7, stbVar);
        zy8Var.setImeOptions(6);
        zy8Var.setBackgroundDrawable(null);
        zy8Var.setPadding(0, ol.M(6.0f), 0, ol.M(6.0f));
        zy8Var.addTextChangedListener(new yy1((View) zy8Var, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        zy8Var.setText(str);
        linearLayout.addView(zy8Var, tye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        pdVar.a = ol.M(292.0f);
        alertDialog$Builder.j(pf6.M0(str != null ? 2131751292 : 2131751710, null), new md8((Object) zy8Var, (Object) qicVar, (byte) 14));
        byte b = 7;
        alertDialog$Builder.g(pf6.M0(2131752562, null), new zf8((byte) 7));
        pdVarArr[0] = pdVar;
        cy5 cy5Var = this.J;
        if (cy5Var != null && (wx5Var = cy5Var.m) != null) {
            wx5Var.setSoftInputMode(48);
        }
        ol.V2(X, this.a.getClassGuid());
        pdVarArr[0].setOnDismissListener(new kf(this, zy8Var, X, b));
        pdVarArr[0].setOnShowListener(new pg(zy8Var, (byte) 5));
        pdVarArr[0].show();
        pd pdVar2 = pdVarArr[0];
        pdVar2.k0 = false;
        pdVar2.c(-1);
        zy8Var.setSelection(zy8Var.getText().length());
    }

    public final void i() {
        kz8 currentPage = getCurrentPage();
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

    public final void l() {
        float nextPositionAlpha;
        x21 x21Var;
        rr0 rr0Var = this.h;
        if (rr0Var != null) {
            if (rr0Var.getCurrentPosition() == rr0Var.getNextPosition()) {
                nextPositionAlpha = k(rr0Var.getCurrentPosition()) ? 1.0f : 0.0f;
            } else {
                nextPositionAlpha = (rr0Var.getNextPositionAlpha() * (k(rr0Var.getNextPosition()) ? 1.0f : 0.0f)) + (rr0Var.getCurrentPositionAlpha() * (k(rr0Var.getCurrentPosition()) ? 1.0f : 0.0f));
            }
            FrameLayout frameLayout = this.r;
            float x = ny6.x(this.y, (-frameLayout.getTop()) + this.U, 1);
            float M = ((ol.M(68.0f) + 2) * nextPositionAlpha) + x;
            boolean z = this.U > ol.M(184.0f);
            cn0 cn0Var = this.S;
            cn0Var.a(z, true);
            float f = cn0Var.e;
            float S1 = ol.S1(ol.M(60.0f) + x, (ol.M(16.0f) * nextPositionAlpha) + x, f);
            float f2 = (1.0f - nextPositionAlpha) * f;
            this.H.setTranslationY(ol.S1(ol.M(60.0f) + M, M, f) - ol.M(200.0f));
            frameLayout.setTranslationY(S1 - this.T);
            frameLayout.setAlpha(f2);
            frameLayout.setVisibility(f2 <= 0.0f ? 4 : 0);
            this.x.i((!this.e.h() || rr0Var.getPositionAnimated() < 0.5f) ? this.s : this.w, true, true);
            t31 t31Var = t31.x;
            if (t31Var == null || (x21Var = t31Var.e) == null) {
                return;
            }
            x21Var.updatePosition();
        }
    }

    public final void m() {
        a61 a61Var = this.x;
        a61Var.updateColors();
        int i = xtb.Fi;
        stb stbVar = this.f;
        int c1 = ((rla) this).W.c1(xtb.v0(i, stbVar));
        if (!(a61Var.getBackground() instanceof ShapeDrawable)) {
            a61Var.setBackground(xtb.b0(ol.M(19.0f), c1));
        } else if (((ShapeDrawable) a61Var.getBackground()).getPaint().getColor() != c1) {
            xtb.A1(c1, a61Var.getBackground());
            a61Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    kz8 kz8Var = (kz8) view;
                    stb stbVar2 = kz8Var.c;
                    if (kz8Var.r != null) {
                        kz8Var.w.setTextColor(xtb.v0(xtb.G6, stbVar2));
                        kz8Var.x.setTextColor(xtb.v0(xtb.Fi, stbVar2));
                    } else {
                        kz8Var.F.setTextColor(xtb.v0(xtb.G6, stbVar2));
                        kz8Var.G.setTextColor(xtb.v0(xtb.y6, stbVar2));
                        kz8Var.H.updateColors();
                    }
                }
            }
        }
        this.F.setTextColor(xtb.v0(xtb.j5, stbVar));
    }

    public final void n() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof kz8) {
                kz8 kz8Var = (kz8) view;
                wa waVar = kz8Var.f;
                int paddingTop = waVar.getPaddingTop();
                kz8Var.g();
                int paddingTop2 = paddingTop - waVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    ol.K(waVar, new vy8(kz8Var, paddingTop2, b));
                }
            }
        }
    }

    public final void o() {
        boolean z = !this.e.d().isEmpty() || b();
        rr0 rr0Var = this.h;
        if (rr0Var.getViewPages() != null) {
            for (View view : rr0Var.getViewPages()) {
                if (view instanceof kz8) {
                    ((kz8) view).setHasTabs(z);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        es7.f(i).b(this, es7.H3);
        es7.f(i).b(this, es7.I3);
        es7.f(i).b(this, 2);
        kz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f(false);
        }
        f(false);
        o();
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
        kz8 currentPage = getCurrentPage();
        i();
        if (currentPage != null) {
            currentPage.e();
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
        float f;
        voc vocVar = this.n;
        if (vocVar == null) {
            return;
        }
        float min = Math.min(this.L, getTabsHeight() - ol.M(42.0f));
        float l = Utilities.l(ol.y1(min - this.L, -ol.M(42.0f), 0.0f));
        float S1 = ol.S1(0.9f, 1.0f, l);
        vocVar.setTranslationY(min);
        vocVar.setScaleX(S1);
        vocVar.setScaleY(S1);
        rr0 rr0Var = this.h;
        if (rr0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : rr0Var.getViewPages()) {
                if (view instanceof kz8) {
                    f += ((kz8) view).I ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        vocVar.setAlpha(zze.a(f, 0.0f, 1.0f) * l);
    }

    public abstract void q(boolean z);

    public void setButtonOffset(int i) {
        if (this.T != i) {
            this.T = i;
            l();
        }
    }

    public void setGlassEngine(e25 e25Var) {
        this.O = e25Var;
        rr0 rr0Var = this.h;
        e25Var.c(rr0Var);
        for (View view : rr0Var.getViewPages()) {
            if (view instanceof kz8) {
                e25Var.b(((kz8) view).f);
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
        kz8 currentPage = getCurrentPage();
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
                    profileActivity.k3(false);
                    ol.d3(new w96(profileActivity, (byte) 28));
                }
            }
            if (z) {
                return;
            }
            py8 py8Var = this.R;
            ol.r(py8Var);
            ol.d3(py8Var);
        }
    }

    public void setVisibleHeight(int i) {
        this.U = i;
        l();
        rr0 rr0Var = this.h;
        if (rr0Var != null) {
            for (View view : rr0Var.getViewPages()) {
                if (view instanceof kz8) {
                    ((kz8) view).setVisibleHeight(this.U);
                }
            }
        }
    }
}
