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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class uw8 extends FrameLayout implements kp7 {
    public static final HashMap V = new HashMap();
    public final LinearLayout E;
    public final TextView F;
    public final vh2 G;
    public final FrameLayout H;
    public int I;
    public bw5 J;
    public SpannableStringBuilder K;
    public int L;
    public int M;
    public int N;
    public o05 O;
    public boolean P;
    public int Q;
    public final uv8 R;
    public final fn0 S;
    public int T;
    public int U;
    public final e a;
    public final int b;
    public final long c;
    public final vza d;
    public final uza e;
    public final wqb f;
    public final ur0 h;
    public final wlc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final c61 x;
    public byte y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public uw8(e eVar, Context context, int i, long j, wqb wqbVar, lm0 lm0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.I = -1;
        xia xiaVar = (xia) this;
        this.R = new uv8(xiaVar, (byte) 0);
        this.S = new fn0(0, new xv8(xiaVar), r53.h, 380L, true);
        this.U = hm.q.y;
        this.a = eVar;
        this.b = i;
        if (fh3.B(j2)) {
            TLRPC.EncryptedChat b1 = ye7.t1(i).b1(Integer.valueOf((int) (4294967295L & j2)));
            if (b1 != null) {
                j2 = b1.user_id;
                this.c = j2;
            } else {
                this.c = j2;
            }
        } else {
            this.c = j2;
        }
        long j3 = j2;
        e0b.v(i, false).M(j3);
        byte b = 1;
        vza D = e0b.v(i, false).D(j3, true);
        this.d = D;
        uza C = e0b.v(i, false).C(j3, true);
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
        this.f = wqbVar;
        ur0 ur0Var = new ur0(xiaVar, context, eVar, b);
        this.h = ur0Var;
        ur0Var.setAllowDisallowInterceptTouch(true);
        ur0Var.setAdapter(new bw8(xiaVar, i, wqbVar));
        addView(ur0Var, dve.e(-1, -1, op7.D1));
        wlc l = ur0Var.l(10, true);
        this.n = l;
        l.h(brb.xi, brb.G6, brb.vi, brb.yi, brb.s8);
        l.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        l.setClipToPadding(false);
        l.r = 12;
        l.setPreTabClick(new xv8(xiaVar));
        l.setOnTabLongClick(new eh(xiaVar, eVar, i, context, wqbVar));
        addView(l, dve.e(-1, 42, 48));
        xt8 xt8Var = new xt8(context);
        jm0 c = lm0Var.c(xt8Var, new cm0(brb.d6, wqbVar), false);
        c.r(hm.L(8.0f));
        c.s(hm.L(22.0f));
        xt8Var.setBackground(c);
        s1f.b(xt8Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = dve.e(-1, 60, 87);
        e.bottomMargin += hm.n;
        addView(frameLayout, e);
        frameLayout.addView(xt8Var, dve.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.H = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.E = linearLayout;
        linearLayout.setPadding(hm.L(12.0f), hm.L(8.0f), hm.L(12.0f), hm.L(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = brb.i6;
        hg0 Y = brb.Y(brb.v0(i3, wqbVar), 24, 24);
        wrb M = asb.M(i3);
        linearLayout.setBackground(Y);
        asb.j(linearLayout, Y, null, M, wqbVar);
        vh2 vh2Var = new vh2(24, wqbVar, context);
        this.G = vh2Var;
        vh2Var.b(brb.h7, brb.j7, brb.k7);
        vh2Var.setDrawUnchecked(true);
        vh2Var.a(false, false);
        vh2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(vh2Var, dve.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.F = textView;
        asb.X(textView, brb.j5, wqbVar);
        ht2.r(14.0f, 1, 2131750184, textView, null);
        linearLayout.addView(textView, dve.t(-2, -2, 16, 9, 0, 0, 0));
        xt8Var.addView(linearLayout, dve.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        s1f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new af((Object) xiaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            vh2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j3));
        boolean z = j3 < 0 || !(Y1 == null || nec.D(Y1) || nec.v(Y1));
        if (!z) {
            str = null;
            i2 = 2131746363;
        } else {
            if (j3 >= 0) {
                str2 = nd6.a0(null, null, 2131746361, fh3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new do2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(nd6.M0(2131746370, null)));
                spannableStringBuilder2.setSpan(new do2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                c61 c61Var = new c61(wqbVar, context, true);
                this.x = c61Var;
                c61Var.setUseWrapContent(true);
                c61Var.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
                c61Var.setRoundRadius(hm.L(19.0f));
                c61Var.i(spannableStringBuilder, false, true);
                c61Var.setStateListAnimator(null);
                xt8Var.addView(c61Var, dve.e(-2, -1, 17));
                xt8Var.setOnClickListener(new zv8(xiaVar, z, i, (byte) 0));
                c61Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(!d() ? 0 : 8);
                this.y = (byte) 60;
                addView(frameLayout2, dve.e(-1, op7.d3, 87));
                m();
                o();
            }
            i2 = 2131746362;
            str = null;
        }
        str2 = nd6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new do2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(nd6.M0(2131746370, null)));
        spannableStringBuilder22.setSpan(new do2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        c61 c61Var2 = new c61(wqbVar, context, true);
        this.x = c61Var2;
        c61Var2.setUseWrapContent(true);
        c61Var2.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        c61Var2.setRoundRadius(hm.L(19.0f));
        c61Var2.i(spannableStringBuilder3, false, true);
        c61Var2.setStateListAnimator(null);
        xt8Var.addView(c61Var2, dve.e(-2, -1, 17));
        xt8Var.setOnClickListener(new zv8(xiaVar, z, i, (byte) 0));
        c61Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(!d() ? 0 : 8);
        this.y = (byte) 60;
        addView(frameLayout2, dve.e(-1, op7.d3, 87));
        m();
        o();
    }

    public static void j(a8 a8Var, final vza vzaVar, final Runnable runnable, final int i) {
        a8Var.setOnClickListener(new View.OnClickListener() { // from class: vv8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                vza vzaVar2 = vza.this;
                vzaVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(vzaVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = vzaVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    vzaVar2.g = i4;
                    vzaVar2.k(true);
                }
                runnable.run();
            }
        });
        a8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: wv8
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                vza.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        vza vzaVar;
        qw8 currentPage = getCurrentPage();
        if (currentPage == null || (vzaVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = vzaVar.d;
        new z4a(this.a, this.c, i, new i71((Object) this, i, (Object) currentPage, (byte) 3)).show();
    }

    public final boolean b() {
        uza uzaVar = this.e;
        return uzaVar.h() && uzaVar.d().size() < ye7.t1(this.b).m4.z.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == aec.h(i).e() : de2.w(5, ye7.t1(i).N0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.H3;
        LinearLayout linearLayout = this.E;
        c61 c61Var = this.x;
        long j = this.c;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                c61Var.setVisibility(d() ? 8 : 0);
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
        if (i == op7.I3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                o();
                return;
            }
            return;
        }
        if (i == 2) {
            c61Var.setVisibility(d() ? 8 : 0);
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
        ur0 ur0Var = this.h;
        if (ur0Var == null || this.n == null) {
            return;
        }
        ur0Var.m(z);
        e();
    }

    public final boolean g() {
        if (this.P) {
            return true;
        }
        qw8 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - ow6.x(this.y, Math.max(hm.L(240.0f), this.U) + (-r0.getTop()), 1);
        if (this.U < hm.L(240.0f)) {
            translationY += Math.min(hm.L(240.0f) - this.U, hm.L(this.y));
        }
        return (int) (hm.L(this.y) - translationY);
    }

    public vza getCurrentList() {
        qw8 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public u99 getCurrentListView() {
        qw8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public qw8 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (qw8) currentView;
    }

    public int getGiftsCount() {
        int i;
        vza vzaVar;
        int i2;
        qw8 currentPage = getCurrentPage();
        vza vzaVar2 = this.d;
        if (currentPage == null || (vzaVar = currentPage.e) == vzaVar2) {
            if (vzaVar2 != null && (i = vzaVar2.n) > 0) {
                return i;
            }
        } else if (vzaVar != null && (i2 = vzaVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            TLRPC.UserFull Z1 = ye7.t1(i3).Z1(j);
            if (Z1 != null) {
                return Z1.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull O0 = ye7.t1(i3).O0(-j);
        if (O0 != null) {
            return O0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        vza vzaVar = this.d;
        if (vzaVar != null && !vzaVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < vzaVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) vzaVar.l.get(i2)).gift.getDocument();
                if (document != null && hashSet.add(Long.valueOf(document.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(document.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        ur0 ur0Var = this.h;
        float f = 0.0f;
        if (ur0Var.getViewPages() != null) {
            for (View view : ur0Var.getViewPages()) {
                if (view instanceof qw8) {
                    f = (((qw8) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        wlc wlcVar = this.n;
        if (wlcVar != null) {
            return wlcVar.getAlpha();
        }
        return 0.0f;
    }

    public final void h(rfc rfcVar, String str) {
        vv5 vv5Var;
        Context context = getContext();
        Activity W = hm.W(context);
        View currentFocus = W != null ? W.getCurrentFocus() : null;
        ie[] ieVarArr = new ie[1];
        wqb wqbVar = this.f;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        ie ieVar = alertDialog$Builder.a;
        if (str != null) {
            ieVar.S = nd6.M0(2131750142, null);
        } else {
            ieVar.S = nd6.M0(2131750022, null);
            ieVar.U = nd6.M0(2131750023, null);
        }
        ew8 ew8Var = new ew8(this, context, wqbVar);
        ew8Var.s0 = true;
        ew8Var.setOnEditorActionListener(new hw0(ew8Var, rfcVar, ieVarArr, currentFocus, (byte) 1));
        iu6.d0(this.b).O(hm.F0(), true);
        ew8Var.setTextSize(1, 18.0f);
        asb.X(ew8Var, brb.j5, wqbVar);
        asb.l(ew8Var, 34, brb.Oi, wqbVar);
        ew8Var.setHintText(nd6.M0(2131750024, null));
        ew8Var.setFocusable(true);
        ew8Var.setInputType(147457);
        asb.F(ew8Var, brb.k6, brb.l6, brb.p7, wqbVar);
        ew8Var.setImeOptions(6);
        ew8Var.setBackgroundDrawable(null);
        ew8Var.setPadding(0, hm.L(6.0f), 0, hm.L(6.0f));
        ew8Var.addTextChangedListener(new wy1((View) ew8Var, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        ew8Var.setText(str);
        linearLayout.addView(ew8Var, dve.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        ieVar.a = hm.L(292.0f);
        alertDialog$Builder.j(nd6.M0(str != null ? 2131751268 : 2131751686, null), new va8((Object) ew8Var, (Object) rfcVar, (byte) 14));
        alertDialog$Builder.g(nd6.M0(2131752538, null), new vr8((byte) 3));
        ieVarArr[0] = ieVar;
        bw5 bw5Var = this.J;
        if (bw5Var != null && (vv5Var = bw5Var.m) != null) {
            vv5Var.setSoftInputMode(48);
        }
        hm.U2(W, this.a.getClassGuid());
        ieVarArr[0].setOnDismissListener(new dg(this, ew8Var, W, (byte) 7));
        ieVarArr[0].setOnShowListener(new ih(ew8Var, (byte) 5));
        ieVarArr[0].show();
        ie ieVar2 = ieVarArr[0];
        ieVar2.k0 = false;
        ieVar2.c(-1);
        ew8Var.setSelection(ew8Var.getText().length());
    }

    public final void i() {
        qw8 currentPage = getCurrentPage();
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
            uza uzaVar = this.e;
            if (i2 < uzaVar.d().size()) {
                vza e = (i2 < 0 || i2 >= uzaVar.d().size()) ? null : uzaVar.e(((TL_stars.TL_starGiftCollection) uzaVar.d().get(i2)).collection_id);
                if (e != null) {
                    return e.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void l() {
        float nextPositionAlpha;
        z21 z21Var;
        ur0 ur0Var = this.h;
        if (ur0Var != null) {
            if (ur0Var.getCurrentPosition() == ur0Var.getNextPosition()) {
                nextPositionAlpha = k(ur0Var.getCurrentPosition()) ? 1.0f : 0.0f;
            } else {
                nextPositionAlpha = (ur0Var.getNextPositionAlpha() * (k(ur0Var.getNextPosition()) ? 1.0f : 0.0f)) + (ur0Var.getCurrentPositionAlpha() * (k(ur0Var.getCurrentPosition()) ? 1.0f : 0.0f));
            }
            FrameLayout frameLayout = this.r;
            float x = ow6.x(this.y, (-frameLayout.getTop()) + this.U, 1);
            float L = ((hm.L(68.0f) + 2) * nextPositionAlpha) + x;
            boolean z = this.U > hm.L(184.0f);
            fn0 fn0Var = this.S;
            fn0Var.a(z, true);
            float f = fn0Var.e;
            float R1 = hm.R1(hm.L(60.0f) + x, (hm.L(16.0f) * nextPositionAlpha) + x, f);
            float f2 = (1.0f - nextPositionAlpha) * f;
            this.H.setTranslationY(hm.R1(hm.L(60.0f) + L, L, f) - hm.L(200.0f));
            frameLayout.setTranslationY(R1 - this.T);
            frameLayout.setAlpha(f2);
            frameLayout.setVisibility(f2 <= 0.0f ? 4 : 0);
            this.x.i((!this.e.h() || ur0Var.getPositionAnimated() < 0.5f) ? this.s : this.w, true, true);
            v31 v31Var = v31.x;
            if (v31Var == null || (z21Var = v31Var.e) == null) {
                return;
            }
            z21Var.updatePosition();
        }
    }

    public final void m() {
        c61 c61Var = this.x;
        c61Var.updateColors();
        int i = brb.Fi;
        wqb wqbVar = this.f;
        int c1 = ((xia) this).W.c1(brb.v0(i, wqbVar));
        if (!(c61Var.getBackground() instanceof ShapeDrawable)) {
            c61Var.setBackground(brb.b0(hm.L(19.0f), c1));
        } else if (((ShapeDrawable) c61Var.getBackground()).getPaint().getColor() != c1) {
            brb.A1(c1, c61Var.getBackground());
            c61Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    qw8 qw8Var = (qw8) view;
                    wqb wqbVar2 = qw8Var.c;
                    if (qw8Var.r != null) {
                        qw8Var.w.setTextColor(brb.v0(brb.G6, wqbVar2));
                        qw8Var.x.setTextColor(brb.v0(brb.Fi, wqbVar2));
                    } else {
                        qw8Var.F.setTextColor(brb.v0(brb.G6, wqbVar2));
                        qw8Var.G.setTextColor(brb.v0(brb.y6, wqbVar2));
                        qw8Var.H.updateColors();
                    }
                }
            }
        }
        this.F.setTextColor(brb.v0(brb.j5, wqbVar));
    }

    public final void n() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof qw8) {
                qw8 qw8Var = (qw8) view;
                wa waVar = qw8Var.f;
                int paddingTop = waVar.getPaddingTop();
                qw8Var.g();
                int paddingTop2 = paddingTop - waVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    hm.J(waVar, new aw8(qw8Var, paddingTop2, b));
                }
            }
        }
    }

    public final void o() {
        boolean z = !this.e.d().isEmpty() || b();
        ur0 ur0Var = this.h;
        if (ur0Var.getViewPages() != null) {
            for (View view : ur0Var.getViewPages()) {
                if (view instanceof qw8) {
                    ((qw8) view).setHasTabs(z);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        op7.f(i).b(this, op7.H3);
        op7.f(i).b(this, op7.I3);
        op7.f(i).b(this, 2);
        qw8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f(false);
        }
        f(false);
        o();
        vza vzaVar = this.d;
        if (vzaVar != null) {
            vzaVar.o = true;
            vzaVar.a();
        }
        uza uzaVar = this.e;
        if (uzaVar != null) {
            uzaVar.j = true;
            uzaVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        qw8 currentPage = getCurrentPage();
        i();
        if (currentPage != null) {
            currentPage.e();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        op7.f(i).n(this, op7.H3);
        op7.f(i).n(this, op7.I3);
        op7.f(i).n(this, 2);
        vza vzaVar = this.d;
        if (vzaVar != null) {
            vzaVar.o = false;
        }
        uza uzaVar = this.e;
        if (uzaVar != null) {
            uzaVar.j = false;
        }
    }

    public final void p() {
        float f;
        wlc wlcVar = this.n;
        if (wlcVar == null) {
            return;
        }
        float min = Math.min(this.L, getTabsHeight() - hm.L(42.0f));
        float l = Utilities.l(hm.x1(min - this.L, -hm.L(42.0f), 0.0f));
        float R1 = hm.R1(0.9f, 1.0f, l);
        wlcVar.setTranslationY(min);
        wlcVar.setScaleX(R1);
        wlcVar.setScaleY(R1);
        ur0 ur0Var = this.h;
        if (ur0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : ur0Var.getViewPages()) {
                if (view instanceof qw8) {
                    f += ((qw8) view).I ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        wlcVar.setAlpha(owe.a(f, 0.0f, 1.0f) * l);
    }

    public abstract void q(boolean z);

    public void setButtonOffset(int i) {
        if (this.T != i) {
            this.T = i;
            l();
        }
    }

    public void setGlassEngine(o05 o05Var) {
        this.O = o05Var;
        ur0 ur0Var = this.h;
        o05Var.c(ur0Var);
        for (View view : ur0Var.getViewPages()) {
            if (view instanceof qw8) {
                o05Var.b(((qw8) view).f);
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
        qw8 currentPage = getCurrentPage();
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
                    profileActivity.n3(false);
                    hm.c3(new w76(profileActivity, (byte) 29));
                }
            }
            if (z) {
                return;
            }
            uv8 uv8Var = this.R;
            hm.r(uv8Var);
            hm.c3(uv8Var);
        }
    }

    public void setVisibleHeight(int i) {
        this.U = i;
        l();
        ur0 ur0Var = this.h;
        if (ur0Var != null) {
            for (View view : ur0Var.getViewPages()) {
                if (view instanceof qw8) {
                    ((qw8) view).setVisibleHeight(this.U);
                }
            }
        }
    }
}
