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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kl5 extends e implements ax7 {
    public boolean H;
    public float I;
    public ValueAnimator J;
    public final String a;
    public final String b;
    public final String c;
    public final kfb d;
    public a6 e;
    public ps1 f;
    public FrameLayout h;
    public hl5 n;
    public pk7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public kl5(String str, ule uleVar) {
        super(null);
        setResourceProvider(uleVar);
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
        this.d = new kfb(this.currentAccount, this.c, trim);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        gva gvaVar = this.simpleActionBar;
        String str = this.a;
        gvaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 28));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = yle.X5;
        ane.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        a6 a6Var = new a6(context, (byte) 21);
        this.e = a6Var;
        a6Var.setClipChildren(false);
        frameLayout.addView(this.e, euh.e(-1, -1, ex7.D1));
        nm.A3(this.e, 0, h0(), 0, 0);
        tl5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        ps1 ps1Var = new ps1(context, getParentLayout(), bundle, (byte) 1);
        ps1Var.h = false;
        this.f = ps1Var;
        this.e.addView(ps1Var, euh.e(-1, -1, ex7.D1));
        hl5 hl5Var = new hl5(this, context, new gsa(null), this, new gl5(), this.resourceProvider);
        this.n = hl5Var;
        if (hl5Var.getSearchOptionsItem() != null) {
            ane.s(this.n.getSearchOptionsItem(), yle.A6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.i0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        hl5 hl5Var2 = this.n;
        kfb kfbVar = this.d;
        hl5Var2.K1 = kfbVar;
        ara araVar = hl5Var2.S;
        araVar.s = kfbVar;
        araVar.f();
        this.n.p1(0, di0.g(nm.m) + nm.M(48.0f) + h0(), nm.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, euh.d(-1, -1.0f, ex7.D1, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        ane.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(nm.o());
        this.w.setTextSize(1, 15.0f);
        ane.X(this.w, yle.kf, getResourceProvider());
        this.w.setText(fj6.G(kfbVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, euh.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        ane.h(yle.X6, this.resourceProvider, view);
        this.s.addView(view, euh.a(-1.0f, 1.0f / nm.p, 55));
        this.h.addView(this.s, euh.e(-1, 49, 87));
        this.e.addView(this.h, euh.e(-1, -1, ex7.D1));
        pk7 pk7Var = new pk7(context, this.resourceProvider);
        this.r = pk7Var;
        int themedColor = getThemedColor(i);
        int i2 = yle.c6;
        qw9 e0 = yle.e0(themedColor, getThemedColor(i2));
        wme M = ane.M(i);
        wme M2 = ane.M(i2);
        ule resourceProvider = getResourceProvider();
        pk7Var.setBackground(e0);
        ane.j(pk7Var, e0, M, M2, resourceProvider);
        this.r.setOnClickListener(new t35(this, (byte) 14));
        j0(this.r.a(kfbVar), false);
        this.r.b(tl5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, euh.e(-1, 48, 55));
        nm.A3(this.r, 0, h0(), 0, 0);
        di0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new ci0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        gva gvaVar2 = this.simpleActionBar;
        gvaVar2.setBackground(baseSimpleGlass.b(gvaVar2));
        i0(false, false);
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ps1 ps1Var;
        if (i != ex7.G5) {
            if (i != ex7.K0 || (ps1Var = this.f) == null || ps1Var.a == null || ((Integer) objArr[0]).intValue() != this.f.a.getClassGuid()) {
                return;
            }
            int intValue = ((Integer) objArr[1]).intValue();
            pk7 pk7Var = this.r;
            if (pk7Var != null) {
                pk7Var.b(intValue, this.b, this.c);
                return;
            }
            return;
        }
        Object obj = objArr[0];
        kfb kfbVar = this.d;
        if (obj == kfbVar) {
            pk7 pk7Var2 = this.r;
            if (pk7Var2 != null) {
                j0(pk7Var2.a(kfbVar), true);
            }
            TextView textView = this.w;
            if (textView != null) {
                textView.setText(fj6.G(kfbVar.J, "FoundStories", new Object[0]));
            }
        }
    }

    public final int h0() {
        return a.getCurrentActionBarHeight() + (this.simpleActionBar.getOccupyStatusBar() ? nm.m : 0);
    }

    public final void i0(boolean z, boolean z2) {
        wh1 wh1Var;
        ov ovVar;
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
            ofFloat.addUpdateListener(new il5(this, b));
            this.J.addListener(new jl5(this, z, b));
            this.J.setDuration(320L);
            this.J.setInterpolator(i63.h);
            this.J.start();
            return;
        }
        this.H = z;
        this.I = z ? 1.0f : 0.0f;
        this.n.setScaleX(z ? 1.0f : 0.95f);
        this.n.setScaleY(z ? 1.0f : 0.95f);
        this.h.setAlpha(z ? 1.0f : 0.0f);
        this.h.setVisibility(z ? 0 : 8);
        ps1 ps1Var = this.f;
        if (ps1Var == null || (wh1Var = ps1Var.a) == null || (ovVar = wh1Var.e4) == null) {
            return;
        }
        ovVar.setScaleX(nm.V1(1.0f, 0.95f, this.I));
        this.f.a.e4.setScaleY(nm.V1(1.0f, 0.95f, this.I));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return so2.h(yle.v0(null, yle.X5, true)) > 0.699999988079071d;
    }

    public final void j0(boolean z, boolean z2) {
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        pk7 pk7Var = this.r;
        byte b = 0;
        if (!z2) {
            pk7Var.setVisibility(z ? 0 : 8);
            this.r.setTranslationY(z ? 0.0f : -nm.M(48.0f));
            this.e.setTranslationY(z ? nm.M(48.0f) : 0.0f);
            this.e.setPadding(0, 0, 0, z ? nm.M(48.0f) : 0);
            return;
        }
        pk7Var.setVisibility(0);
        ViewPropertyAnimator duration = this.r.animate().translationY(z ? 0.0f : -nm.M(48.0f)).withEndAction(new s9f(this, z, (byte) 22)).setDuration(320L);
        i63 i63Var = i63.h;
        duration.setInterpolator(i63Var).start();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new il5(this, b));
        this.y.addListener(new jl5(this, z, b));
        this.y.setDuration(320L);
        this.y.setInterpolator(i63Var);
        this.y.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().S1().I;
        kfb kfbVar = this.d;
        arrayList.add(kfbVar);
        ex7.f(this.currentAccount).b(this, ex7.G5);
        ex7.f(this.currentAccount).b(this, ex7.K0);
        kfbVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getMessagesController().S1().I.remove(this.d);
        ex7.f(this.currentAccount).n(this, ex7.G5);
        ex7.f(this.currentAccount).n(this, ex7.K0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
