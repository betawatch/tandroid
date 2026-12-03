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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class nz8 extends FrameLayout implements zr7 {
    public static final HashMap V = new HashMap();
    public final LinearLayout E;
    public final TextView F;
    public final di2 G;
    public final FrameLayout H;
    public int I;
    public by5 J;
    public SpannableStringBuilder K;
    public int L;
    public int M;
    public int N;
    public d25 O;
    public boolean P;
    public int Q;
    public final oy8 R;
    public final cn0 S;
    public int T;
    public int U;
    public final e a;
    public final int b;
    public final long c;
    public final s2b d;
    public final r2b e;
    public final rtb f;
    public final rr0 h;
    public final uoc n;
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
    public nz8(e eVar, Context context, int i, long j, rtb rtbVar, im0 im0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.I = -1;
        qla qlaVar = (qla) this;
        this.R = new oy8(qlaVar, (byte) 0);
        this.S = new cn0(0, new ry8(qlaVar), j63.h, 380L, true);
        this.U = ol.q.y;
        this.a = eVar;
        this.b = i;
        if (uh3.B(j2)) {
            TLRPC.EncryptedChat a1 = yg7.s1(i).a1(Integer.valueOf((int) (4294967295L & j2)));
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
        b3b.v(i, false).M(j3);
        byte b = 1;
        s2b D = b3b.v(i, false).D(j3, true);
        this.d = D;
        r2b C = b3b.v(i, false).C(j3, true);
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
        this.f = rtbVar;
        rr0 rr0Var = new rr0(qlaVar, context, eVar, b);
        this.h = rr0Var;
        rr0Var.setAllowDisallowInterceptTouch(true);
        rr0Var.setAdapter(new vy8(qlaVar, i, rtbVar));
        addView(rr0Var, sye.e(-1, -1, ds7.D1));
        uoc k = rr0Var.k(10, true);
        this.n = k;
        k.h(wtb.xi, wtb.G6, wtb.vi, wtb.yi, wtb.s8);
        k.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        k.setClipToPadding(false);
        k.r = 12;
        k.setPreTabClick(new ry8(qlaVar));
        k.setOnTabLongClick(new lg(qlaVar, eVar, i, context, rtbVar));
        addView(k, sye.e(-1, 42, 48));
        rw8 rw8Var = new rw8(context);
        gm0 c = im0Var.c(rw8Var, new zl0(wtb.d6, rtbVar), false);
        c.r(ol.M(8.0f));
        c.s(ol.M(22.0f));
        rw8Var.setBackground(c);
        d5f.b(rw8Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = sye.e(-1, 60, 87);
        e.bottomMargin += ol.n;
        addView(frameLayout, e);
        frameLayout.addView(rw8Var, sye.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.H = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.E = linearLayout;
        linearLayout.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(12.0f), ol.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = wtb.i6;
        eg0 Y = wtb.Y(wtb.v0(i3, rtbVar), 24, 24);
        qub M = uub.M(i3);
        linearLayout.setBackground(Y);
        uub.j(linearLayout, Y, null, M, rtbVar);
        di2 di2Var = new di2(24, rtbVar, context);
        this.G = di2Var;
        di2Var.b(wtb.h7, wtb.j7, wtb.k7);
        di2Var.setDrawUnchecked(true);
        di2Var.a(false, false);
        di2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(di2Var, sye.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.F = textView;
        uub.X(textView, wtb.j5, rtbVar);
        wt2.r(14.0f, 1, 2131750208, textView, null);
        linearLayout.addView(textView, sye.t(-2, -2, 16, 9, 0, 0, 0));
        rw8Var.addView(linearLayout, sye.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        d5f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new he((Object) qlaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            di2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(j3));
        boolean z = j3 < 0 || !(X1 == null || lhc.D(X1) || lhc.v(X1));
        if (!z) {
            str = null;
            i2 = 2131746382;
        } else {
            if (j3 >= 0) {
                str2 = of6.a0(null, null, 2131746380, uh3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new mo2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(of6.M0(2131746389, null)));
                spannableStringBuilder2.setSpan(new mo2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                a61 a61Var = new a61(rtbVar, context, true);
                this.x = a61Var;
                a61Var.setUseWrapContent(true);
                a61Var.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
                a61Var.setRoundRadius(ol.M(19.0f));
                a61Var.i(spannableStringBuilder, false, true);
                a61Var.setStateListAnimator(null);
                rw8Var.addView(a61Var, sye.e(-2, -1, 17));
                rw8Var.setOnClickListener(new ty8(qlaVar, z, i, (byte) 0));
                a61Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(!d() ? 0 : 8);
                this.y = (byte) 60;
                addView(frameLayout2, sye.e(-1, ds7.d3, 87));
                m();
                o();
            }
            i2 = 2131746381;
            str = null;
        }
        str2 = of6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new mo2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(of6.M0(2131746389, null)));
        spannableStringBuilder22.setSpan(new mo2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        a61 a61Var2 = new a61(rtbVar, context, true);
        this.x = a61Var2;
        a61Var2.setUseWrapContent(true);
        a61Var2.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        a61Var2.setRoundRadius(ol.M(19.0f));
        a61Var2.i(spannableStringBuilder3, false, true);
        a61Var2.setStateListAnimator(null);
        rw8Var.addView(a61Var2, sye.e(-2, -1, 17));
        rw8Var.setOnClickListener(new ty8(qlaVar, z, i, (byte) 0));
        a61Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(!d() ? 0 : 8);
        this.y = (byte) 60;
        addView(frameLayout2, sye.e(-1, ds7.d3, 87));
        m();
        o();
    }

    public static void j(a8 a8Var, final s2b s2bVar, final Runnable runnable, final int i) {
        a8Var.setOnClickListener(new View.OnClickListener() { // from class: py8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s2b s2bVar2 = s2b.this;
                s2bVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(s2bVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = s2bVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    s2bVar2.g = i4;
                    s2bVar2.k(true);
                }
                runnable.run();
            }
        });
        a8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: qy8
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                s2b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        s2b s2bVar;
        jz8 currentPage = getCurrentPage();
        if (currentPage == null || (s2bVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = s2bVar.d;
        new r7a(this.a, this.c, i, new g71((Object) this, i, (Object) currentPage, (byte) 4)).show();
    }

    public final boolean b() {
        r2b r2bVar = this.e;
        return r2bVar.h() && r2bVar.d().size() < yg7.s1(this.b).l4.A.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == xgc.h(i).e() : ne2.w(5, yg7.s1(i).M0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.H3;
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
        if (i == ds7.I3) {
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
        jz8 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - my6.x(this.y, Math.max(ol.M(240.0f), this.U) + (-r0.getTop()), 1);
        if (this.U < ol.M(240.0f)) {
            translationY += Math.min(ol.M(240.0f) - this.U, ol.M(this.y));
        }
        return (int) (ol.M(this.y) - translationY);
    }

    public s2b getCurrentList() {
        jz8 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public lc9 getCurrentListView() {
        jz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public jz8 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (jz8) currentView;
    }

    public int getGiftsCount() {
        int i;
        s2b s2bVar;
        int i2;
        jz8 currentPage = getCurrentPage();
        s2b s2bVar2 = this.d;
        if (currentPage == null || (s2bVar = currentPage.e) == s2bVar2) {
            if (s2bVar2 != null && (i = s2bVar2.n) > 0) {
                return i;
            }
        } else if (s2bVar != null && (i2 = s2bVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            TLRPC.UserFull Y1 = yg7.s1(i3).Y1(j);
            if (Y1 != null) {
                return Y1.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull N0 = yg7.s1(i3).N0(-j);
        if (N0 != null) {
            return N0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        s2b s2bVar = this.d;
        if (s2bVar != null && !s2bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < s2bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) s2bVar.l.get(i2)).gift.getDocument();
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
                if (view instanceof jz8) {
                    f = (((jz8) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        uoc uocVar = this.n;
        if (uocVar != null) {
            return uocVar.getAlpha();
        }
        return 0.0f;
    }

    public final void h(pic picVar, String str) {
        vx5 vx5Var;
        Context context = getContext();
        Activity X = ol.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        pd[] pdVarArr = new pd[1];
        rtb rtbVar = this.f;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        pd pdVar = alertDialog$Builder.a;
        if (str != null) {
            pdVar.S = of6.M0(2131750166, null);
        } else {
            pdVar.S = of6.M0(2131750046, null);
            pdVar.U = of6.M0(2131750047, null);
        }
        yy8 yy8Var = new yy8(this, context, rtbVar);
        yy8Var.s0 = true;
        yy8Var.setOnEditorActionListener(new fw0(yy8Var, picVar, pdVarArr, currentFocus, (byte) 1));
        gw6.d0(this.b).O(ol.G0(), true);
        yy8Var.setTextSize(1, 18.0f);
        uub.X(yy8Var, wtb.j5, rtbVar);
        uub.l(yy8Var, 34, wtb.Oi, rtbVar);
        yy8Var.setHintText(of6.M0(2131750048, null));
        yy8Var.setFocusable(true);
        yy8Var.setInputType(147457);
        uub.F(yy8Var, wtb.k6, wtb.l6, wtb.p7, rtbVar);
        yy8Var.setImeOptions(6);
        yy8Var.setBackgroundDrawable(null);
        yy8Var.setPadding(0, ol.M(6.0f), 0, ol.M(6.0f));
        yy8Var.addTextChangedListener(new yy1((View) yy8Var, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        yy8Var.setText(str);
        linearLayout.addView(yy8Var, sye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        pdVar.a = ol.M(292.0f);
        alertDialog$Builder.j(of6.M0(str != null ? 2131751292 : 2131751710, null), new ld8((Object) yy8Var, (Object) picVar, (byte) 14));
        byte b = 7;
        alertDialog$Builder.g(of6.M0(2131752562, null), new yf8((byte) 7));
        pdVarArr[0] = pdVar;
        by5 by5Var = this.J;
        if (by5Var != null && (vx5Var = by5Var.m) != null) {
            vx5Var.setSoftInputMode(48);
        }
        ol.V2(X, this.a.getClassGuid());
        pdVarArr[0].setOnDismissListener(new kf(this, yy8Var, X, b));
        pdVarArr[0].setOnShowListener(new pg(yy8Var, (byte) 5));
        pdVarArr[0].show();
        pd pdVar2 = pdVarArr[0];
        pdVar2.k0 = false;
        pdVar2.c(-1);
        yy8Var.setSelection(yy8Var.getText().length());
    }

    public final void i() {
        jz8 currentPage = getCurrentPage();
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
            r2b r2bVar = this.e;
            if (i2 < r2bVar.d().size()) {
                s2b e = (i2 < 0 || i2 >= r2bVar.d().size()) ? null : r2bVar.e(((TL_stars.TL_starGiftCollection) r2bVar.d().get(i2)).collection_id);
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
            float x = my6.x(this.y, (-frameLayout.getTop()) + this.U, 1);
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
        int i = wtb.Fi;
        rtb rtbVar = this.f;
        int c1 = ((qla) this).W.c1(wtb.v0(i, rtbVar));
        if (!(a61Var.getBackground() instanceof ShapeDrawable)) {
            a61Var.setBackground(wtb.b0(ol.M(19.0f), c1));
        } else if (((ShapeDrawable) a61Var.getBackground()).getPaint().getColor() != c1) {
            wtb.A1(c1, a61Var.getBackground());
            a61Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    jz8 jz8Var = (jz8) view;
                    rtb rtbVar2 = jz8Var.c;
                    if (jz8Var.r != null) {
                        jz8Var.w.setTextColor(wtb.v0(wtb.G6, rtbVar2));
                        jz8Var.x.setTextColor(wtb.v0(wtb.Fi, rtbVar2));
                    } else {
                        jz8Var.F.setTextColor(wtb.v0(wtb.G6, rtbVar2));
                        jz8Var.G.setTextColor(wtb.v0(wtb.y6, rtbVar2));
                        jz8Var.H.updateColors();
                    }
                }
            }
        }
        this.F.setTextColor(wtb.v0(wtb.j5, rtbVar));
    }

    public final void n() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof jz8) {
                jz8 jz8Var = (jz8) view;
                wa waVar = jz8Var.f;
                int paddingTop = waVar.getPaddingTop();
                jz8Var.g();
                int paddingTop2 = paddingTop - waVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    ol.K(waVar, new uy8(jz8Var, paddingTop2, b));
                }
            }
        }
    }

    public final void o() {
        boolean z = !this.e.d().isEmpty() || b();
        rr0 rr0Var = this.h;
        if (rr0Var.getViewPages() != null) {
            for (View view : rr0Var.getViewPages()) {
                if (view instanceof jz8) {
                    ((jz8) view).setHasTabs(z);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        ds7.f(i).b(this, ds7.H3);
        ds7.f(i).b(this, ds7.I3);
        ds7.f(i).b(this, 2);
        jz8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f(false);
        }
        f(false);
        o();
        s2b s2bVar = this.d;
        if (s2bVar != null) {
            s2bVar.o = true;
            s2bVar.a();
        }
        r2b r2bVar = this.e;
        if (r2bVar != null) {
            r2bVar.j = true;
            r2bVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        jz8 currentPage = getCurrentPage();
        i();
        if (currentPage != null) {
            currentPage.e();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        ds7.f(i).n(this, ds7.H3);
        ds7.f(i).n(this, ds7.I3);
        ds7.f(i).n(this, 2);
        s2b s2bVar = this.d;
        if (s2bVar != null) {
            s2bVar.o = false;
        }
        r2b r2bVar = this.e;
        if (r2bVar != null) {
            r2bVar.j = false;
        }
    }

    public final void p() {
        float f;
        uoc uocVar = this.n;
        if (uocVar == null) {
            return;
        }
        float min = Math.min(this.L, getTabsHeight() - ol.M(42.0f));
        float l = Utilities.l(ol.y1(min - this.L, -ol.M(42.0f), 0.0f));
        float S1 = ol.S1(0.9f, 1.0f, l);
        uocVar.setTranslationY(min);
        uocVar.setScaleX(S1);
        uocVar.setScaleY(S1);
        rr0 rr0Var = this.h;
        if (rr0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : rr0Var.getViewPages()) {
                if (view instanceof jz8) {
                    f += ((jz8) view).I ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        uocVar.setAlpha(yze.a(f, 0.0f, 1.0f) * l);
    }

    public abstract void q(boolean z);

    public void setButtonOffset(int i) {
        if (this.T != i) {
            this.T = i;
            l();
        }
    }

    public void setGlassEngine(d25 d25Var) {
        this.O = d25Var;
        rr0 rr0Var = this.h;
        d25Var.c(rr0Var);
        for (View view : rr0Var.getViewPages()) {
            if (view instanceof jz8) {
                d25Var.b(((jz8) view).f);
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
        jz8 currentPage = getCurrentPage();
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
                    ol.d3(new v96(profileActivity, (byte) 28));
                }
            }
            if (z) {
                return;
            }
            oy8 oy8Var = this.R;
            ol.r(oy8Var);
            ol.d3(oy8Var);
        }
    }

    public void setVisibleHeight(int i) {
        this.U = i;
        l();
        rr0 rr0Var = this.h;
        if (rr0Var != null) {
            for (View view : rr0Var.getViewPages()) {
                if (view instanceof jz8) {
                    ((jz8) view).setVisibleHeight(this.U);
                }
            }
        }
    }
}
