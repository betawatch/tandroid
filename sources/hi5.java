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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hi5 extends e implements ss7 {
    public boolean H;
    public float I;
    public ValueAnimator J;
    public final String a;
    public final String b;
    public final String c;
    public final g8b d;
    public c6 e;
    public ur1 f;
    public FrameLayout h;
    public ei5 n;
    public jg7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public hi5(String str, wue wueVar) {
        super(null);
        setResourceProvider(wueVar);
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
        this.d = new g8b(this.currentAccount, this.c, trim);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        poa poaVar = this.simpleActionBar;
        String str = this.a;
        poaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 28));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = ave.X5;
        bwe.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        byte b = 21;
        c6 c6Var = new c6(context, b);
        this.e = c6Var;
        c6Var.setClipChildren(false);
        frameLayout.addView(this.e, g2i.e(-1, -1, ws7.D1));
        pm.A3(this.e, 0, e0(), 0, 0);
        qi5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        ur1 ur1Var = new ur1(context, getParentLayout(), bundle, (byte) 1);
        ur1Var.h = false;
        this.f = ur1Var;
        this.e.addView(ur1Var, g2i.e(-1, -1, ws7.D1));
        ei5 ei5Var = new ei5(this, context, new nla(null), this, new jri(b), this.resourceProvider);
        this.n = ei5Var;
        if (ei5Var.getSearchOptionsItem() != null) {
            bwe.s(this.n.getSearchOptionsItem(), ave.A6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.i0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        ei5 ei5Var2 = this.n;
        g8b g8bVar = this.d;
        ei5Var2.K1 = g8bVar;
        lka lkaVar = ei5Var2.S;
        lkaVar.s = g8bVar;
        lkaVar.f();
        this.n.p1(0, xh0.g(pm.m) + pm.M(48.0f) + e0(), pm.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, g2i.d(-1, -1.0f, ws7.D1, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        bwe.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(pm.o());
        this.w.setTextSize(1, 15.0f);
        bwe.X(this.w, ave.kf, getResourceProvider());
        this.w.setText(rf6.G(g8bVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, g2i.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        bwe.h(ave.X6, this.resourceProvider, view);
        this.s.addView(view, g2i.a(-1.0f, 1.0f / pm.p, 55));
        this.h.addView(this.s, g2i.e(-1, 49, 87));
        this.e.addView(this.h, g2i.e(-1, -1, ws7.D1));
        jg7 jg7Var = new jg7(context, this.resourceProvider);
        this.r = jg7Var;
        int themedColor = getThemedColor(i);
        int i2 = ave.c6;
        rq9 e0 = ave.e0(themedColor, getThemedColor(i2));
        xve M = bwe.M(i);
        xve M2 = bwe.M(i2);
        wue resourceProvider = getResourceProvider();
        jg7Var.setBackground(e0);
        bwe.j(jg7Var, e0, M, M2, resourceProvider);
        this.r.setOnClickListener(new c15(this, (byte) 14));
        i0(this.r.a(g8bVar), false);
        this.r.b(qi5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, g2i.e(-1, 48, 55));
        pm.A3(this.r, 0, e0(), 0, 0);
        xh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new wh0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        poa poaVar2 = this.simpleActionBar;
        poaVar2.setBackground(baseSimpleGlass.b(poaVar2));
        f0(false, false);
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ur1 ur1Var;
        if (i != ws7.G5) {
            if (i != ws7.K0 || (ur1Var = this.f) == null || ur1Var.a == null || ((Integer) objArr[0]).intValue() != this.f.a.getClassGuid()) {
                return;
            }
            int intValue = ((Integer) objArr[1]).intValue();
            jg7 jg7Var = this.r;
            if (jg7Var != null) {
                jg7Var.b(intValue, this.b, this.c);
                return;
            }
            return;
        }
        Object obj = objArr[0];
        g8b g8bVar = this.d;
        if (obj == g8bVar) {
            jg7 jg7Var2 = this.r;
            if (jg7Var2 != null) {
                i0(jg7Var2.a(g8bVar), true);
            }
            TextView textView = this.w;
            if (textView != null) {
                textView.setText(rf6.G(g8bVar.J, "FoundStories", new Object[0]));
            }
        }
    }

    public final int e0() {
        return a.getCurrentActionBarHeight() + (this.simpleActionBar.getOccupyStatusBar() ? pm.m : 0);
    }

    public final void f0(boolean z, boolean z2) {
        hh1 hh1Var;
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
            ofFloat.addUpdateListener(new fi5(this, b));
            this.J.addListener(new gi5(this, z, b));
            this.J.setDuration(320L);
            this.J.setInterpolator(t43.h);
            this.J.start();
            return;
        }
        this.H = z;
        this.I = z ? 1.0f : 0.0f;
        this.n.setScaleX(z ? 1.0f : 0.95f);
        this.n.setScaleY(z ? 1.0f : 0.95f);
        this.h.setAlpha(z ? 1.0f : 0.0f);
        this.h.setVisibility(z ? 0 : 8);
        ur1 ur1Var = this.f;
        if (ur1Var == null || (hh1Var = ur1Var.a) == null || (pvVar = hh1Var.e4) == null) {
            return;
        }
        pvVar.setScaleX(pm.V1(1.0f, 0.95f, this.I));
        this.f.a.e4.setScaleY(pm.V1(1.0f, 0.95f, this.I));
    }

    public final void i0(boolean z, boolean z2) {
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        jg7 jg7Var = this.r;
        byte b = 0;
        if (!z2) {
            jg7Var.setVisibility(z ? 0 : 8);
            this.r.setTranslationY(z ? 0.0f : -pm.M(48.0f));
            this.e.setTranslationY(z ? pm.M(48.0f) : 0.0f);
            this.e.setPadding(0, 0, 0, z ? pm.M(48.0f) : 0);
            return;
        }
        jg7Var.setVisibility(0);
        ViewPropertyAnimator duration = this.r.animate().translationY(z ? 0.0f : -pm.M(48.0f)).withEndAction(new yhf(this, z, (byte) 22)).setDuration(320L);
        t43 t43Var = t43.h;
        duration.setInterpolator(t43Var).start();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new fi5(this, b));
        this.y.addListener(new gi5(this, z, b));
        this.y.setDuration(320L);
        this.y.setInterpolator(t43Var);
        this.y.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return en2.h(ave.v0(null, ave.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().S1().I;
        g8b g8bVar = this.d;
        arrayList.add(g8bVar);
        ws7.f(this.currentAccount).b(this, ws7.G5);
        ws7.f(this.currentAccount).b(this, ws7.K0);
        g8bVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getMessagesController().S1().I.remove(this.d);
        ws7.f(this.currentAccount).n(this, ws7.G5);
        ws7.f(this.currentAccount).n(this, ws7.K0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
