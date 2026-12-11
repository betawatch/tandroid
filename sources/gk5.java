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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gk5 extends e implements nu7 {
    public boolean E;
    public float F;
    public ValueAnimator G;
    public final String a;
    public final String b;
    public final String c;
    public final aeb d;
    public b6 e;
    public ss1 f;
    public FrameLayout h;
    public dk5 n;
    public oi7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public gk5(String str, ewb ewbVar) {
        super(null);
        setResourceProvider(ewbVar);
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
        this.d = new aeb(this.currentAccount, this.c, trim);
    }

    public final int a0() {
        return a.getCurrentActionBarHeight() + (this.simpleActionBar.getOccupyStatusBar() ? am.m : 0);
    }

    public final void b0(boolean z, boolean z2) {
        ow1 ow1Var;
        bv bvVar;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z2) {
            if (this.E == z) {
                return;
            }
            this.E = z;
            this.h.setVisibility(0);
            byte b = 1;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
            this.G = ofFloat;
            ofFloat.addUpdateListener(new ek5(this, b));
            this.G.addListener(new fk5(this, z, b));
            this.G.setDuration(320L);
            this.G.setInterpolator(r63.h);
            this.G.start();
            return;
        }
        this.E = z;
        this.F = z ? 1.0f : 0.0f;
        this.n.setScaleX(z ? 1.0f : 0.95f);
        this.n.setScaleY(z ? 1.0f : 0.95f);
        this.h.setAlpha(z ? 1.0f : 0.0f);
        this.h.setVisibility(z ? 0 : 8);
        ss1 ss1Var = this.f;
        if (ss1Var == null || (ow1Var = ss1Var.a) == null || (bvVar = ow1Var.a4) == null) {
            return;
        }
        bvVar.setScaleX(am.U1(1.0f, 0.95f, this.F));
        this.f.a.a4.setScaleY(am.U1(1.0f, 0.95f, this.F));
    }

    public final void c0(boolean z, boolean z2) {
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        oi7 oi7Var = this.r;
        byte b = 0;
        if (!z2) {
            oi7Var.setVisibility(z ? 0 : 8);
            this.r.setTranslationY(z ? 0.0f : -am.M(48.0f));
            this.e.setTranslationY(z ? am.M(48.0f) : 0.0f);
            this.e.setPadding(0, 0, 0, z ? am.M(48.0f) : 0);
            return;
        }
        oi7Var.setVisibility(0);
        ViewPropertyAnimator duration = this.r.animate().translationY(z ? 0.0f : -am.M(48.0f)).withEndAction(new cjc((byte) 22, this, z)).setDuration(320L);
        r63 r63Var = r63.h;
        duration.setInterpolator(r63Var).start();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new ek5(this, b));
        this.y.addListener(new fk5(this, z, b));
        this.y.setDuration(320L);
        this.y.setInterpolator(r63Var);
        this.y.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        qta qtaVar = this.simpleActionBar;
        String str = this.a;
        qtaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 28));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = jwb.d6;
        hxb.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, b1f.e(-1, -1, ru7.D1));
        am.y3(this.e, 0, a0(), 0, 0);
        pk5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        ss1 ss1Var = new ss1(context, getParentLayout(), bundle, (byte) 1);
        ss1Var.h = false;
        this.f = ss1Var;
        this.e.addView(ss1Var, b1f.e(-1, -1, ru7.D1));
        dk5 dk5Var = new dk5(this, context, new wqa(null), this, new ck5(), this.resourceProvider);
        this.n = dk5Var;
        if (dk5Var.getSearchOptionsItem() != null) {
            hxb.s(this.n.getSearchOptionsItem(), jwb.G6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.u0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        dk5 dk5Var2 = this.n;
        aeb aebVar = this.d;
        dk5Var2.Z1 = aebVar;
        mpa mpaVar = dk5Var2.f0;
        mpaVar.s = aebVar;
        mpaVar.f();
        bra braVar = dk5Var2.g0;
        braVar.s = aebVar;
        braVar.f();
        this.n.m1(0, oh0.g(am.m) + am.M(48.0f) + a0(), am.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        hxb.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(am.o());
        this.w.setTextSize(1, 15.0f);
        hxb.X(this.w, jwb.qf, getResourceProvider());
        this.w.setText(jh6.G(aebVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, b1f.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        hxb.h(jwb.d7, this.resourceProvider, view);
        this.s.addView(view, b1f.a(-1.0f, 1.0f / am.p, 55));
        this.h.addView(this.s, b1f.e(-1, 49, 87));
        this.e.addView(this.h, b1f.e(-1, -1, ru7.D1));
        oi7 oi7Var = new oi7(context, this.resourceProvider);
        this.r = oi7Var;
        int themedColor = getThemedColor(i);
        int i2 = jwb.i6;
        pg0 g0 = jwb.g0(themedColor, getThemedColor(i2));
        dxb M = hxb.M(i);
        dxb M2 = hxb.M(i2);
        ewb resourceProvider = getResourceProvider();
        oi7Var.setBackground(g0);
        hxb.j(oi7Var, g0, M, M2, resourceProvider);
        this.r.setOnClickListener(new tf5(this, (byte) 11));
        c0(this.r.a(aebVar), false);
        this.r.b(pk5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, b1f.e(-1, 48, 55));
        am.y3(this.r, 0, a0(), 0, 0);
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new nh0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        qta qtaVar2 = this.simpleActionBar;
        qtaVar2.setBackground(baseSimpleGlass.b(qtaVar2));
        b0(false, false);
        return this.fragmentView;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ss1 ss1Var;
        if (i != ru7.C5) {
            if (i != ru7.K0 || (ss1Var = this.f) == null || ss1Var.a == null || ((Integer) objArr[0]).intValue() != this.f.a.getClassGuid()) {
                return;
            }
            int intValue = ((Integer) objArr[1]).intValue();
            oi7 oi7Var = this.r;
            if (oi7Var != null) {
                oi7Var.b(intValue, this.b, this.c);
                return;
            }
            return;
        }
        Object obj = objArr[0];
        aeb aebVar = this.d;
        if (obj == aebVar) {
            oi7 oi7Var2 = this.r;
            if (oi7Var2 != null) {
                c0(oi7Var2.a(aebVar), true);
            }
            TextView textView = this.w;
            if (textView != null) {
                textView.setText(jh6.G(aebVar.J, "FoundStories", new Object[0]));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return vo2.h(jwb.x0(null, jwb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().O1().I;
        aeb aebVar = this.d;
        arrayList.add(aebVar);
        ru7.f(this.currentAccount).b(this, ru7.C5);
        ru7.f(this.currentAccount).b(this, ru7.K0);
        aebVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getMessagesController().O1().I.remove(this.d);
        ru7.f(this.currentAccount).n(this, ru7.C5);
        ru7.f(this.currentAccount).n(this, ru7.K0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
