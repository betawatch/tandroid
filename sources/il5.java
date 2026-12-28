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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class il5 extends e implements uv7 {
    public boolean H;
    public float I;
    public ValueAnimator J;
    public final String a;
    public final String b;
    public final String c;
    public final rdb d;
    public a6 e;
    public ns1 f;
    public FrameLayout h;
    public fl5 n;
    public jj7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public il5(String str, wie wieVar) {
        super(null);
        setResourceProvider(wieVar);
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
        this.d = new rdb(this.currentAccount, this.c, trim);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        mta mtaVar = this.simpleActionBar;
        String str = this.a;
        mtaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 28));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = aje.X5;
        cke.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        a6 a6Var = new a6(context, (byte) 21);
        this.e = a6Var;
        a6Var.setClipChildren(false);
        frameLayout.addView(this.e, nqh.e(-1, -1, yv7.D1));
        nm.A3(this.e, 0, h0(), 0, 0);
        rl5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        ns1 ns1Var = new ns1(context, getParentLayout(), bundle, (byte) 1);
        ns1Var.h = false;
        this.f = ns1Var;
        this.e.addView(ns1Var, nqh.e(-1, -1, yv7.D1));
        fl5 fl5Var = new fl5(this, context, new nqa(null), this, new el5(), this.resourceProvider);
        this.n = fl5Var;
        if (fl5Var.getSearchOptionsItem() != null) {
            cke.s(this.n.getSearchOptionsItem(), aje.A6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.i0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        fl5 fl5Var2 = this.n;
        rdb rdbVar = this.d;
        fl5Var2.K1 = rdbVar;
        hpa hpaVar = fl5Var2.S;
        hpaVar.s = rdbVar;
        hpaVar.f();
        this.n.p1(0, di0.g(nm.m) + nm.M(48.0f) + h0(), nm.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, nqh.d(-1, -1.0f, yv7.D1, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        cke.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(nm.o());
        this.w.setTextSize(1, 15.0f);
        cke.X(this.w, aje.kf, getResourceProvider());
        this.w.setText(ki6.G(rdbVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, nqh.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        cke.h(aje.X6, this.resourceProvider, view);
        this.s.addView(view, nqh.a(-1.0f, 1.0f / nm.p, 55));
        this.h.addView(this.s, nqh.e(-1, 49, 87));
        this.e.addView(this.h, nqh.e(-1, -1, yv7.D1));
        jj7 jj7Var = new jj7(context, this.resourceProvider);
        this.r = jj7Var;
        int themedColor = getThemedColor(i);
        int i2 = aje.c6;
        wu9 e0 = aje.e0(themedColor, getThemedColor(i2));
        yje M = cke.M(i);
        yje M2 = cke.M(i2);
        wie resourceProvider = getResourceProvider();
        jj7Var.setBackground(e0);
        cke.j(jj7Var, e0, M, M2, resourceProvider);
        this.r.setOnClickListener(new s35(this, (byte) 14));
        j0(this.r.a(rdbVar), false);
        this.r.b(rl5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, nqh.e(-1, 48, 55));
        nm.A3(this.r, 0, h0(), 0, 0);
        di0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new ci0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        mta mtaVar2 = this.simpleActionBar;
        mtaVar2.setBackground(baseSimpleGlass.b(mtaVar2));
        i0(false, false);
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ns1 ns1Var;
        if (i != yv7.G5) {
            if (i != yv7.K0 || (ns1Var = this.f) == null || ns1Var.a == null || ((Integer) objArr[0]).intValue() != this.f.a.getClassGuid()) {
                return;
            }
            int intValue = ((Integer) objArr[1]).intValue();
            jj7 jj7Var = this.r;
            if (jj7Var != null) {
                jj7Var.b(intValue, this.b, this.c);
                return;
            }
            return;
        }
        Object obj = objArr[0];
        rdb rdbVar = this.d;
        if (obj == rdbVar) {
            jj7 jj7Var2 = this.r;
            if (jj7Var2 != null) {
                j0(jj7Var2.a(rdbVar), true);
            }
            TextView textView = this.w;
            if (textView != null) {
                textView.setText(ki6.G(rdbVar.J, "FoundStories", new Object[0]));
            }
        }
    }

    public final int h0() {
        return a.getCurrentActionBarHeight() + (this.simpleActionBar.getOccupyStatusBar() ? nm.m : 0);
    }

    public final void i0(boolean z, boolean z2) {
        vh1 vh1Var;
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
            ofFloat.addUpdateListener(new gl5(this, b));
            this.J.addListener(new hl5(this, z, b));
            this.J.setDuration(320L);
            this.J.setInterpolator(h63.h);
            this.J.start();
            return;
        }
        this.H = z;
        this.I = z ? 1.0f : 0.0f;
        this.n.setScaleX(z ? 1.0f : 0.95f);
        this.n.setScaleY(z ? 1.0f : 0.95f);
        this.h.setAlpha(z ? 1.0f : 0.0f);
        this.h.setVisibility(z ? 0 : 8);
        ns1 ns1Var = this.f;
        if (ns1Var == null || (vh1Var = ns1Var.a) == null || (ovVar = vh1Var.e4) == null) {
            return;
        }
        ovVar.setScaleX(nm.V1(1.0f, 0.95f, this.I));
        this.f.a.e4.setScaleY(nm.V1(1.0f, 0.95f, this.I));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return ro2.h(aje.v0(null, aje.X5, true)) > 0.699999988079071d;
    }

    public final void j0(boolean z, boolean z2) {
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        jj7 jj7Var = this.r;
        byte b = 0;
        if (!z2) {
            jj7Var.setVisibility(z ? 0 : 8);
            this.r.setTranslationY(z ? 0.0f : -nm.M(48.0f));
            this.e.setTranslationY(z ? nm.M(48.0f) : 0.0f);
            this.e.setPadding(0, 0, 0, z ? nm.M(48.0f) : 0);
            return;
        }
        jj7Var.setVisibility(0);
        ViewPropertyAnimator duration = this.r.animate().translationY(z ? 0.0f : -nm.M(48.0f)).withEndAction(new a6f(this, z, (byte) 22)).setDuration(320L);
        h63 h63Var = h63.h;
        duration.setInterpolator(h63Var).start();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new gl5(this, b));
        this.y.addListener(new hl5(this, z, b));
        this.y.setDuration(320L);
        this.y.setInterpolator(h63Var);
        this.y.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().S1().I;
        rdb rdbVar = this.d;
        arrayList.add(rdbVar);
        yv7.f(this.currentAccount).b(this, yv7.G5);
        yv7.f(this.currentAccount).b(this, yv7.K0);
        rdbVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getMessagesController().S1().I.remove(this.d);
        yv7.f(this.currentAccount).n(this, yv7.G5);
        yv7.f(this.currentAccount).n(this, yv7.K0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
