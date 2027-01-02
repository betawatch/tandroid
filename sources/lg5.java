// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lg5 extends e implements fq7 {
    public boolean H;
    public float I;
    public ValueAnimator J;
    public final String a;
    public final String b;
    public final String c;
    public final b3b d;
    public c6 e;
    public mr1 f;
    public FrameLayout h;
    public ig5 n;
    public ud7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public lg5(String str, ave aveVar) {
        super(null);
        setResourceProvider(aveVar);
        String str2 = "";
        String trim = (str == null ? "" : str).trim();
        if (!trim.startsWith("#") && !trim.startsWith("$")) {
            trim = "#".concat(trim);
        }
        int indexOf = trim.indexOf("@");
        if (indexOf > 0) {
            String substring = trim.substring(0, indexOf);
            this.b = substring;
            this.c = trim.substring(indexOf + 1);
            trim = substring;
        } else {
            this.b = trim;
            this.c = null;
        }
        if (!TextUtils.isEmpty(this.c)) {
            str2 = "@" + this.c;
        }
        this.a = trim.concat(str2);
        this.d = new b3b(this.currentAccount, this.c, trim);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        sja sjaVar = this.simpleActionBar;
        String str = this.a;
        sjaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new yf2(this, (byte) 29));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = eve.X5;
        fwe.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        byte b = 21;
        c6 c6Var = new c6(context, b);
        this.e = c6Var;
        c6Var.setClipChildren(false);
        frameLayout.addView(this.e, f2i.e(-1, -1, jq7.D1));
        pm.A3(this.e, 0, e0(), 0, 0);
        ug5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        mr1 mr1Var = new mr1(context, getParentLayout(), bundle, (byte) 1);
        mr1Var.h = false;
        this.f = mr1Var;
        this.e.addView(mr1Var, f2i.e(-1, -1, jq7.D1));
        ig5 ig5Var = new ig5(this, context, new sga(null), this, new cri(b), this.resourceProvider);
        this.n = ig5Var;
        if (ig5Var.getSearchOptionsItem() != null) {
            fwe.s(this.n.getSearchOptionsItem(), eve.A6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.i0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        ig5 ig5Var2 = this.n;
        b3b b3bVar = this.d;
        ig5Var2.K1 = b3bVar;
        vfa vfaVar = ig5Var2.S;
        vfaVar.s = b3bVar;
        vfaVar.f();
        this.n.p1(0, wh0.g(pm.m) + pm.M(48.0f) + e0(), pm.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, f2i.d(-1, -1.0f, jq7.D1, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        fwe.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(pm.o());
        this.w.setTextSize(1, 15.0f);
        fwe.X(this.w, eve.kf, getResourceProvider());
        this.w.setText(md6.G(b3bVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, f2i.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        fwe.h(eve.X6, this.resourceProvider, view);
        this.s.addView(view, f2i.a(-1.0f, 1.0f / pm.p, 55));
        this.h.addView(this.s, f2i.e(-1, 49, 87));
        this.e.addView(this.h, f2i.e(-1, -1, jq7.D1));
        ud7 ud7Var = new ud7(context, this.resourceProvider);
        this.r = ud7Var;
        int themedColor = getThemedColor(i);
        int i2 = eve.c6;
        km9 e0 = eve.e0(themedColor, getThemedColor(i2));
        bwe M = fwe.M(i);
        bwe M2 = fwe.M(i2);
        ave resourceProvider = getResourceProvider();
        ud7Var.setBackground(e0);
        fwe.j(ud7Var, e0, M, M2, resourceProvider);
        this.r.setOnClickListener(new gz4(this, (byte) 14));
        h0(this.r.a(b3bVar), false);
        this.r.b(ug5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, f2i.e(-1, 48, 55));
        pm.A3(this.r, 0, e0(), 0, 0);
        wh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new vh0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        sja sjaVar2 = this.simpleActionBar;
        sjaVar2.setBackground(baseSimpleGlass.b(sjaVar2));
        g0(false, false);
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mr1 mr1Var;
        if (i != jq7.G5) {
            if (i != jq7.K0 || (mr1Var = this.f) == null || mr1Var.a == null || ((Integer) objArr[0]).intValue() != this.f.a.getClassGuid()) {
                return;
            }
            int intValue = ((Integer) objArr[1]).intValue();
            ud7 ud7Var = this.r;
            if (ud7Var != null) {
                ud7Var.b(intValue, this.b, this.c);
                return;
            }
            return;
        }
        Object obj = objArr[0];
        b3b b3bVar = this.d;
        if (obj == b3bVar) {
            ud7 ud7Var2 = this.r;
            if (ud7Var2 != null) {
                h0(ud7Var2.a(b3bVar), true);
            }
            TextView textView = this.w;
            if (textView != null) {
                textView.setText(md6.G(b3bVar.J, "FoundStories", new Object[0]));
            }
        }
    }

    public final int e0() {
        return a.getCurrentActionBarHeight() + (this.simpleActionBar.getOccupyStatusBar() ? pm.m : 0);
    }

    public final void g0(boolean z, boolean z2) {
        bh1 bh1Var;
        pv pvVar;
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z2) {
            if (this.H == z) {
                return;
            }
            this.H = z;
            this.h.setVisibility(0);
            byte b = 1;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, z ? 1.0f : 0.0f);
            this.J = ofFloat;
            ofFloat.addUpdateListener(new jg5(this, b));
            this.J.addListener(new kg5(this, z, b));
            this.J.setDuration(320L);
            this.J.setInterpolator(q33.h);
            this.J.start();
            return;
        }
        this.H = z;
        this.I = z ? 1.0f : 0.0f;
        this.n.setScaleX(z ? 1.0f : 0.95f);
        this.n.setScaleY(z ? 1.0f : 0.95f);
        this.h.setAlpha(z ? 1.0f : 0.0f);
        this.h.setVisibility(z ? 0 : 8);
        mr1 mr1Var = this.f;
        if (mr1Var == null || (bh1Var = mr1Var.a) == null || (pvVar = bh1Var.e4) == null) {
            return;
        }
        pvVar.setScaleX(pm.V1(1.0f, 0.95f, this.I));
        this.f.a.e4.setScaleY(pm.V1(1.0f, 0.95f, this.I));
    }

    public final void h0(boolean z, boolean z2) {
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ud7 ud7Var = this.r;
        byte b = 0;
        if (!z2) {
            ud7Var.setVisibility(z ? 0 : 8);
            this.r.setTranslationY(z ? 0.0f : -pm.M(48.0f));
            this.e.setTranslationY(z ? pm.M(48.0f) : 0.0f);
            this.e.setPadding(0, 0, 0, z ? pm.M(48.0f) : 0);
            return;
        }
        ud7Var.setVisibility(0);
        ViewPropertyAnimator duration = this.r.animate().translationY(z ? 0.0f : -pm.M(48.0f)).withEndAction(new xhf(this, z, (byte) 22)).setDuration(320L);
        q33 q33Var = q33.h;
        duration.setInterpolator(q33Var).start();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new jg5(this, b));
        this.y.addListener(new kg5(this, z, b));
        this.y.setDuration(320L);
        this.y.setInterpolator(q33Var);
        this.y.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return im2.h(eve.v0(null, eve.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().S1().I;
        b3b b3bVar = this.d;
        arrayList.add(b3bVar);
        jq7.f(this.currentAccount).b(this, jq7.G5);
        jq7.f(this.currentAccount).b(this, jq7.K0);
        b3bVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getMessagesController().S1().I.remove(this.d);
        jq7.f(this.currentAccount).n(this, jq7.G5);
        jq7.f(this.currentAccount).n(this, jq7.K0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
