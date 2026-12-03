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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class oi5 extends e implements as7 {
    public boolean E;
    public float F;
    public ValueAnimator G;
    public final String a;
    public final String b;
    public final String c;
    public final lbb d;
    public b6 e;
    public js1 f;
    public FrameLayout h;
    public li5 n;
    public ch7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public oi5(String str, stb stbVar) {
        super(null);
        setResourceProvider(stbVar);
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
        this.d = new lbb(this.currentAccount, this.c, trim);
    }

    public final int Z() {
        return a.getCurrentActionBarHeight() + (this.simpleActionBar.getOccupyStatusBar() ? ol.m : 0);
    }

    public final void a0(boolean z, boolean z2) {
        iw1 iw1Var;
        ru ruVar;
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
            ofFloat.addUpdateListener(new mi5(this, b));
            this.G.addListener(new ni5(this, z, b));
            this.G.setDuration(320L);
            this.G.setInterpolator(j63.h);
            this.G.start();
            return;
        }
        this.E = z;
        this.F = z ? 1.0f : 0.0f;
        this.n.setScaleX(z ? 1.0f : 0.95f);
        this.n.setScaleY(z ? 1.0f : 0.95f);
        this.h.setAlpha(z ? 1.0f : 0.0f);
        this.h.setVisibility(z ? 0 : 8);
        js1 js1Var = this.f;
        if (js1Var == null || (iw1Var = js1Var.a) == null || (ruVar = iw1Var.a4) == null) {
            return;
        }
        ruVar.setScaleX(ol.S1(1.0f, 0.95f, this.F));
        this.f.a.a4.setScaleY(ol.S1(1.0f, 0.95f, this.F));
    }

    public final void b0(boolean z, boolean z2) {
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ch7 ch7Var = this.r;
        byte b = 0;
        if (!z2) {
            ch7Var.setVisibility(z ? 0 : 8);
            this.r.setTranslationY(z ? 0.0f : -ol.M(48.0f));
            this.e.setTranslationY(z ? ol.M(48.0f) : 0.0f);
            this.e.setPadding(0, 0, 0, z ? ol.M(48.0f) : 0);
            return;
        }
        ch7Var.setVisibility(0);
        ViewPropertyAnimator duration = this.r.animate().translationY(z ? 0.0f : -ol.M(48.0f)).withEndAction(new xgc((byte) 22, this, z)).setDuration(320L);
        j63 j63Var = j63.h;
        duration.setInterpolator(j63Var).start();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new mi5(this, b));
        this.y.addListener(new ni5(this, z, b));
        this.y.setDuration(320L);
        this.y.setInterpolator(j63Var);
        this.y.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        bra braVar = this.simpleActionBar;
        String str = this.a;
        braVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = xtb.d6;
        vub.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, tye.e(-1, -1, es7.D1));
        ol.w3(this.e, 0, Z(), 0, 0);
        xi5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        js1 js1Var = new js1(context, getParentLayout(), bundle, (byte) 1);
        js1Var.h = false;
        this.f = js1Var;
        this.e.addView(js1Var, tye.e(-1, -1, es7.D1));
        li5 li5Var = new li5(this, context, new moa(null), this, new ki5(), this.resourceProvider);
        this.n = li5Var;
        if (li5Var.getSearchOptionsItem() != null) {
            vub.s(this.n.getSearchOptionsItem(), xtb.G6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.u0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        li5 li5Var2 = this.n;
        lbb lbbVar = this.d;
        li5Var2.X1 = lbbVar;
        dna dnaVar = li5Var2.f0;
        dnaVar.s = lbbVar;
        dnaVar.f();
        roa roaVar = li5Var2.g0;
        roaVar.s = lbbVar;
        roaVar.f();
        this.n.i1(0, ch0.g(ol.m) + ol.M(48.0f) + Z(), ol.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, tye.d(-1, -1.0f, es7.D1, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        vub.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(ol.o());
        this.w.setTextSize(1, 15.0f);
        vub.X(this.w, xtb.qf, getResourceProvider());
        this.w.setText(pf6.G(lbbVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, tye.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        vub.h(xtb.d7, this.resourceProvider, view);
        this.s.addView(view, tye.a(-1.0f, 1.0f / ol.p, 55));
        this.h.addView(this.s, tye.e(-1, 49, 87));
        this.e.addView(this.h, tye.e(-1, -1, es7.D1));
        ch7 ch7Var = new ch7(context, this.resourceProvider);
        this.r = ch7Var;
        int themedColor = getThemedColor(i);
        int i2 = xtb.i6;
        eg0 g0 = xtb.g0(themedColor, getThemedColor(i2));
        rub M = vub.M(i);
        rub M2 = vub.M(i2);
        stb resourceProvider = getResourceProvider();
        ch7Var.setBackground(g0);
        vub.j(ch7Var, g0, M, M2, resourceProvider);
        this.r.setOnClickListener(new ne5(this, (byte) 8));
        b0(this.r.a(lbbVar), false);
        this.r.b(xi5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, tye.e(-1, 48, 55));
        ol.w3(this.r, 0, Z(), 0, 0);
        ch0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new bh0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        bra braVar2 = this.simpleActionBar;
        braVar2.setBackground(baseSimpleGlass.b(braVar2));
        a0(false, false);
        return this.fragmentView;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        js1 js1Var;
        if (i != es7.A5) {
            if (i != es7.I0 || (js1Var = this.f) == null || js1Var.a == null || ((Integer) objArr[0]).intValue() != this.f.a.getClassGuid()) {
                return;
            }
            int intValue = ((Integer) objArr[1]).intValue();
            ch7 ch7Var = this.r;
            if (ch7Var != null) {
                ch7Var.b(intValue, this.b, this.c);
                return;
            }
            return;
        }
        Object obj = objArr[0];
        lbb lbbVar = this.d;
        if (obj == lbbVar) {
            ch7 ch7Var2 = this.r;
            if (ch7Var2 != null) {
                b0(ch7Var2.a(lbbVar), true);
            }
            TextView textView = this.w;
            if (textView != null) {
                textView.setText(pf6.G(lbbVar.J, "FoundStories", new Object[0]));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return lo2.h(xtb.w0(null, xtb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().O1().I;
        lbb lbbVar = this.d;
        arrayList.add(lbbVar);
        es7.f(this.currentAccount).b(this, es7.A5);
        es7.f(this.currentAccount).b(this, es7.I0);
        lbbVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getMessagesController().O1().I.remove(this.d);
        es7.f(this.currentAccount).n(this, es7.A5);
        es7.f(this.currentAccount).n(this, es7.I0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
