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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class kw8 extends FrameLayout implements ap7 {
    public static final HashMap V = new HashMap();
    public final LinearLayout E;
    public final TextView F;
    public final xg2 G;
    public final FrameLayout H;
    public int I;
    public gv5 J;
    public SpannableStringBuilder K;
    public int L;
    public int M;
    public int N;
    public sz4 O;
    public boolean P;
    public int Q;
    public final lv8 R;
    public final fm0 S;
    public int T;
    public int U;
    public final e a;
    public final int b;
    public final long c;
    public final nza d;
    public final mza e;
    public final kqb f;
    public final uq0 h;
    public final llc n;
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
    public kw8(e eVar, Context context, int i, long j, kqb kqbVar, ll0 ll0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.I = -1;
        pia piaVar = (pia) this;
        this.R = new lv8(piaVar, (byte) 0);
        this.S = new fm0(0, new ov8(piaVar), t43.h, 380L, true);
        this.U = gl.q.y;
        this.a = eVar;
        this.b = i;
        if (fg3.B(j2)) {
            TLRPC.EncryptedChat a1 = ce7.s1(i).a1(Integer.valueOf((int) (4294967295L & j2)));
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
        wza.v(i, false).M(j3);
        byte b = 1;
        nza D = wza.v(i, false).D(j3, true);
        this.d = D;
        mza C = wza.v(i, false).C(j3, true);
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
        this.f = kqbVar;
        uq0 uq0Var = new uq0(piaVar, context, eVar, b);
        this.h = uq0Var;
        uq0Var.setAllowDisallowInterceptTouch(true);
        uq0Var.setAdapter(new sv8(piaVar, i, kqbVar));
        addView(uq0Var, que.e(-1, -1, ep7.D1));
        llc l = uq0Var.l(10, true);
        this.n = l;
        l.h(pqb.xi, pqb.G6, pqb.vi, pqb.yi, pqb.s8);
        l.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        l.setClipToPadding(false);
        l.r = 12;
        l.setPreTabClick(new ov8(piaVar));
        l.setOnTabLongClick(new dg(piaVar, eVar, i, context, kqbVar));
        addView(l, que.e(-1, 42, 48));
        ot8 ot8Var = new ot8(context);
        jl0 c = ll0Var.c(ot8Var, new cl0(pqb.d6, kqbVar), false);
        c.r(gl.M(8.0f));
        c.s(gl.M(22.0f));
        ot8Var.setBackground(c);
        g1f.b(ot8Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = que.e(-1, 60, 87);
        e.bottomMargin += gl.n;
        addView(frameLayout, e);
        frameLayout.addView(ot8Var, que.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.H = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.E = linearLayout;
        linearLayout.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = pqb.i6;
        hf0 Y = pqb.Y(pqb.v0(i3, kqbVar), 24, 24);
        jrb M = nrb.M(i3);
        linearLayout.setBackground(Y);
        nrb.j(linearLayout, Y, null, M, kqbVar);
        xg2 xg2Var = new xg2(24, kqbVar, context);
        this.G = xg2Var;
        xg2Var.b(pqb.h7, pqb.j7, pqb.k7);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(false, false);
        xg2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(xg2Var, que.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.F = textView;
        nrb.X(textView, pqb.j5, kqbVar);
        ks2.r(14.0f, 1, 2131750208, textView, null);
        linearLayout.addView(textView, que.t(-2, -2, 16, 9, 0, 0, 0));
        ot8Var.addView(linearLayout, que.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        g1f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new zd((Object) piaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            xg2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(j3));
        boolean z = j3 < 0 || !(X1 == null || cec.D(X1) || cec.v(X1));
        if (!z) {
            str = null;
            i2 = 2131746387;
        } else {
            if (j3 >= 0) {
                str2 = sc6.a0(null, null, 2131746385, fg3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new fn2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(sc6.M0(2131746394, null)));
                spannableStringBuilder2.setSpan(new fn2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                d51 d51Var = new d51(kqbVar, context, true);
                this.x = d51Var;
                d51Var.setUseWrapContent(true);
                d51Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
                d51Var.setRoundRadius(gl.M(19.0f));
                d51Var.i(spannableStringBuilder, false, true);
                d51Var.setStateListAnimator(null);
                ot8Var.addView(d51Var, que.e(-2, -1, 17));
                ot8Var.setOnClickListener(new qv8(piaVar, z, i, (byte) 0));
                d51Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(!d() ? 0 : 8);
                this.y = (byte) 60;
                addView(frameLayout2, que.e(-1, ep7.d3, 87));
                m();
                o();
            }
            i2 = 2131746386;
            str = null;
        }
        str2 = sc6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new fn2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(sc6.M0(2131746394, null)));
        spannableStringBuilder22.setSpan(new fn2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        d51 d51Var2 = new d51(kqbVar, context, true);
        this.x = d51Var2;
        d51Var2.setUseWrapContent(true);
        d51Var2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        d51Var2.setRoundRadius(gl.M(19.0f));
        d51Var2.i(spannableStringBuilder3, false, true);
        d51Var2.setStateListAnimator(null);
        ot8Var.addView(d51Var2, que.e(-2, -1, 17));
        ot8Var.setOnClickListener(new qv8(piaVar, z, i, (byte) 0));
        d51Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(!d() ? 0 : 8);
        this.y = (byte) 60;
        addView(frameLayout2, que.e(-1, ep7.d3, 87));
        m();
        o();
    }

    public static void j(a8 a8Var, final nza nzaVar, final Runnable runnable, final int i) {
        a8Var.setOnClickListener(new View.OnClickListener() { // from class: mv8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                nza nzaVar2 = nza.this;
                nzaVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(nzaVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = nzaVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    nzaVar2.g = i4;
                    nzaVar2.k(true);
                }
                runnable.run();
            }
        });
        a8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: nv8
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                nza.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        nza nzaVar;
        gw8 currentPage = getCurrentPage();
        if (currentPage == null || (nzaVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = nzaVar.d;
        new s4a(this.a, this.c, i, new j61((Object) this, i, (Object) currentPage, (byte) 3)).show();
    }

    public final boolean b() {
        mza mzaVar = this.e;
        return mzaVar.h() && mzaVar.d().size() < ce7.s1(this.b).l4.z.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == pdc.h(i).e() : fd2.w(5, ce7.s1(i).M0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.I3;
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
        if (i == ep7.J3) {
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
        gw8 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - uv6.x(this.y, Math.max(gl.M(240.0f), this.U) + (-r0.getTop()), 1);
        if (this.U < gl.M(240.0f)) {
            translationY += Math.min(gl.M(240.0f) - this.U, gl.M(this.y));
        }
        return (int) (gl.M(this.y) - translationY);
    }

    public nza getCurrentList() {
        gw8 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public l99 getCurrentListView() {
        gw8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public gw8 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (gw8) currentView;
    }

    public int getGiftsCount() {
        int i;
        nza nzaVar;
        int i2;
        gw8 currentPage = getCurrentPage();
        nza nzaVar2 = this.d;
        if (currentPage == null || (nzaVar = currentPage.e) == nzaVar2) {
            if (nzaVar2 != null && (i = nzaVar2.n) > 0) {
                return i;
            }
        } else if (nzaVar != null && (i2 = nzaVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            TLRPC.UserFull Y1 = ce7.s1(i3).Y1(j);
            if (Y1 != null) {
                return Y1.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull N0 = ce7.s1(i3).N0(-j);
        if (N0 != null) {
            return N0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        nza nzaVar = this.d;
        if (nzaVar != null && !nzaVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < nzaVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) nzaVar.l.get(i2)).gift.getDocument();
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
                if (view instanceof gw8) {
                    f = (((gw8) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        llc llcVar = this.n;
        if (llcVar != null) {
            return llcVar.getAlpha();
        }
        return 0.0f;
    }

    public final void h(gfc gfcVar, String str) {
        av5 av5Var;
        Context context = getContext();
        Activity X = gl.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        hd[] hdVarArr = new hd[1];
        kqb kqbVar = this.f;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        hd hdVar = alertDialog$Builder.a;
        if (str != null) {
            hdVar.S = sc6.M0(2131750166, null);
        } else {
            hdVar.S = sc6.M0(2131750046, null);
            hdVar.U = sc6.M0(2131750047, null);
        }
        vv8 vv8Var = new vv8(this, context, kqbVar);
        vv8Var.s0 = true;
        vv8Var.setOnEditorActionListener(new iv0(vv8Var, gfcVar, hdVarArr, currentFocus, (byte) 1));
        ot6.d0(this.b).O(gl.G0(), true);
        vv8Var.setTextSize(1, 18.0f);
        nrb.X(vv8Var, pqb.j5, kqbVar);
        nrb.l(vv8Var, 34, pqb.Oi, kqbVar);
        vv8Var.setHintText(sc6.M0(2131750048, null));
        vv8Var.setFocusable(true);
        vv8Var.setInputType(147457);
        nrb.F(vv8Var, pqb.k6, pqb.l6, pqb.p7, kqbVar);
        vv8Var.setImeOptions(6);
        vv8Var.setBackgroundDrawable(null);
        vv8Var.setPadding(0, gl.M(6.0f), 0, gl.M(6.0f));
        vv8Var.addTextChangedListener(new zx1((View) vv8Var, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        vv8Var.setText(str);
        linearLayout.addView(vv8Var, que.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        hdVar.a = gl.M(292.0f);
        alertDialog$Builder.j(sc6.M0(str != null ? 2131751292 : 2131751710, null), new ka8((Object) vv8Var, (Object) gfcVar, (byte) 14));
        alertDialog$Builder.g(sc6.M0(2131752562, null), new gw7((byte) 27));
        hdVarArr[0] = hdVar;
        gv5 gv5Var = this.J;
        if (gv5Var != null && (av5Var = gv5Var.m) != null) {
            av5Var.setSoftInputMode(48);
        }
        gl.V2(X, this.a.getClassGuid());
        hdVarArr[0].setOnDismissListener(new bf(this, vv8Var, X, (byte) 7));
        hdVarArr[0].setOnShowListener(new hg(vv8Var, (byte) 5));
        hdVarArr[0].show();
        hd hdVar2 = hdVarArr[0];
        hdVar2.k0 = false;
        hdVar2.c(-1);
        vv8Var.setSelection(vv8Var.getText().length());
    }

    public final void i() {
        gw8 currentPage = getCurrentPage();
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
            mza mzaVar = this.e;
            if (i2 < mzaVar.d().size()) {
                nza e = (i2 < 0 || i2 >= mzaVar.d().size()) ? null : mzaVar.e(((TL_stars.TL_starGiftCollection) mzaVar.d().get(i2)).collection_id);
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
            float x = uv6.x(this.y, (-frameLayout.getTop()) + this.U, 1);
            float M = ((gl.M(68.0f) + 2) * nextPositionAlpha) + x;
            boolean z = this.U > gl.M(184.0f);
            fm0 fm0Var = this.S;
            fm0Var.a(z, true);
            float f = fm0Var.e;
            float S1 = gl.S1(gl.M(60.0f) + x, (gl.M(16.0f) * nextPositionAlpha) + x, f);
            float f2 = (1.0f - nextPositionAlpha) * f;
            this.H.setTranslationY(gl.S1(gl.M(60.0f) + M, M, f) - gl.M(200.0f));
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
        int i = pqb.Fi;
        kqb kqbVar = this.f;
        int c1 = ((pia) this).W.c1(pqb.v0(i, kqbVar));
        if (!(d51Var.getBackground() instanceof ShapeDrawable)) {
            d51Var.setBackground(pqb.b0(gl.M(19.0f), c1));
        } else if (((ShapeDrawable) d51Var.getBackground()).getPaint().getColor() != c1) {
            pqb.A1(c1, d51Var.getBackground());
            d51Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    gw8 gw8Var = (gw8) view;
                    kqb kqbVar2 = gw8Var.c;
                    if (gw8Var.r != null) {
                        gw8Var.w.setTextColor(pqb.v0(pqb.G6, kqbVar2));
                        gw8Var.x.setTextColor(pqb.v0(pqb.Fi, kqbVar2));
                    } else {
                        gw8Var.F.setTextColor(pqb.v0(pqb.G6, kqbVar2));
                        gw8Var.G.setTextColor(pqb.v0(pqb.y6, kqbVar2));
                        gw8Var.H.updateColors();
                    }
                }
            }
        }
        this.F.setTextColor(pqb.v0(pqb.j5, kqbVar));
    }

    public final void n() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof gw8) {
                gw8 gw8Var = (gw8) view;
                va vaVar = gw8Var.f;
                int paddingTop = vaVar.getPaddingTop();
                gw8Var.g();
                int paddingTop2 = paddingTop - vaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    gl.K(vaVar, new rv8(gw8Var, paddingTop2, b));
                }
            }
        }
    }

    public final void o() {
        boolean z = !this.e.d().isEmpty() || b();
        uq0 uq0Var = this.h;
        if (uq0Var.getViewPages() != null) {
            for (View view : uq0Var.getViewPages()) {
                if (view instanceof gw8) {
                    ((gw8) view).setHasTabs(z);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        ep7.f(i).b(this, ep7.I3);
        ep7.f(i).b(this, ep7.J3);
        ep7.f(i).b(this, 2);
        gw8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f(false);
        }
        f(false);
        o();
        nza nzaVar = this.d;
        if (nzaVar != null) {
            nzaVar.o = true;
            nzaVar.a();
        }
        mza mzaVar = this.e;
        if (mzaVar != null) {
            mzaVar.j = true;
            mzaVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        gw8 currentPage = getCurrentPage();
        i();
        if (currentPage != null) {
            currentPage.e();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        ep7.f(i).n(this, ep7.I3);
        ep7.f(i).n(this, ep7.J3);
        ep7.f(i).n(this, 2);
        nza nzaVar = this.d;
        if (nzaVar != null) {
            nzaVar.o = false;
        }
        mza mzaVar = this.e;
        if (mzaVar != null) {
            mzaVar.j = false;
        }
    }

    public final void p() {
        float f;
        llc llcVar = this.n;
        if (llcVar == null) {
            return;
        }
        float min = Math.min(this.L, getTabsHeight() - gl.M(42.0f));
        float l = Utilities.l(gl.y1(min - this.L, -gl.M(42.0f), 0.0f));
        float S1 = gl.S1(0.9f, 1.0f, l);
        llcVar.setTranslationY(min);
        llcVar.setScaleX(S1);
        llcVar.setScaleY(S1);
        uq0 uq0Var = this.h;
        if (uq0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : uq0Var.getViewPages()) {
                if (view instanceof gw8) {
                    f += ((gw8) view).I ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        llcVar.setAlpha(bwe.a(f, 0.0f, 1.0f) * l);
    }

    public abstract void q(boolean z);

    public void setButtonOffset(int i) {
        if (this.T != i) {
            this.T = i;
            l();
        }
    }

    public void setGlassEngine(sz4 sz4Var) {
        this.O = sz4Var;
        uq0 uq0Var = this.h;
        sz4Var.c(uq0Var);
        for (View view : uq0Var.getViewPages()) {
            if (view instanceof gw8) {
                sz4Var.b(((gw8) view).f);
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
        gw8 currentPage = getCurrentPage();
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
                    gl.d3(new b76(profileActivity, (byte) 28));
                }
            }
            if (z) {
                return;
            }
            lv8 lv8Var = this.R;
            gl.r(lv8Var);
            gl.d3(lv8Var);
        }
    }

    public void setVisibleHeight(int i) {
        this.U = i;
        l();
        uq0 uq0Var = this.h;
        if (uq0Var != null) {
            for (View view : uq0Var.getViewPages()) {
                if (view instanceof gw8) {
                    ((gw8) view).setVisibleHeight(this.U);
                }
            }
        }
    }
}
