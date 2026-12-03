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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class pi5 extends e implements as7 {
    public boolean E;
    public float F;
    public ValueAnimator G;
    public final String a;
    public final String b;
    public final String c;
    public final lbb d;
    public b6 e;
    public ks1 f;
    public FrameLayout h;
    public mi5 n;
    public dh7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public pi5(String str, stb stbVar) {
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
        return a.getCurrentActionBarHeight() + (this.simpleActionBar.getOccupyStatusBar() ? pl.m : 0);
    }

    public final void a0(boolean z, boolean z2) {
        jw1 jw1Var;
        su suVar;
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
            ofFloat.addUpdateListener(new ni5(this, b));
            this.G.addListener(new oi5(this, z, b));
            this.G.setDuration(320L);
            this.G.setInterpolator(k63.h);
            this.G.start();
            return;
        }
        this.E = z;
        this.F = z ? 1.0f : 0.0f;
        this.n.setScaleX(z ? 1.0f : 0.95f);
        this.n.setScaleY(z ? 1.0f : 0.95f);
        this.h.setAlpha(z ? 1.0f : 0.0f);
        this.h.setVisibility(z ? 0 : 8);
        ks1 ks1Var = this.f;
        if (ks1Var == null || (jw1Var = ks1Var.a) == null || (suVar = jw1Var.a4) == null) {
            return;
        }
        suVar.setScaleX(pl.T1(1.0f, 0.95f, this.F));
        this.f.a.a4.setScaleY(pl.T1(1.0f, 0.95f, this.F));
    }

    public final void b0(boolean z, boolean z2) {
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        dh7 dh7Var = this.r;
        byte b = 0;
        if (!z2) {
            dh7Var.setVisibility(z ? 0 : 8);
            this.r.setTranslationY(z ? 0.0f : -pl.M(48.0f));
            this.e.setTranslationY(z ? pl.M(48.0f) : 0.0f);
            this.e.setPadding(0, 0, 0, z ? pl.M(48.0f) : 0);
            return;
        }
        dh7Var.setVisibility(0);
        ViewPropertyAnimator duration = this.r.animate().translationY(z ? 0.0f : -pl.M(48.0f)).withEndAction(new xgc((byte) 22, this, z)).setDuration(320L);
        k63 k63Var = k63.h;
        duration.setInterpolator(k63Var).start();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new ni5(this, b));
        this.y.addListener(new oi5(this, z, b));
        this.y.setDuration(320L);
        this.y.setInterpolator(k63Var);
        this.y.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        bra braVar = this.simpleActionBar;
        String str = this.a;
        braVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = wtb.d6;
        uub.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, sye.e(-1, -1, es7.D1));
        pl.x3(this.e, 0, Z(), 0, 0);
        yi5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        ks1 ks1Var = new ks1(context, getParentLayout(), bundle, (byte) 1);
        ks1Var.h = false;
        this.f = ks1Var;
        this.e.addView(ks1Var, sye.e(-1, -1, es7.D1));
        mi5 mi5Var = new mi5(this, context, new moa(null), this, new li5(), this.resourceProvider);
        this.n = mi5Var;
        if (mi5Var.getSearchOptionsItem() != null) {
            uub.s(this.n.getSearchOptionsItem(), wtb.G6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.u0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        mi5 mi5Var2 = this.n;
        lbb lbbVar = this.d;
        mi5Var2.Z1 = lbbVar;
        ena enaVar = mi5Var2.f0;
        enaVar.s = lbbVar;
        enaVar.f();
        roa roaVar = mi5Var2.g0;
        roaVar.s = lbbVar;
        roaVar.f();
        this.n.m1(0, dh0.g(pl.m) + pl.M(48.0f) + Z(), pl.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, sye.d(-1, -1.0f, es7.D1, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        uub.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(pl.o());
        this.w.setTextSize(1, 15.0f);
        uub.X(this.w, wtb.qf, getResourceProvider());
        this.w.setText(qf6.G(lbbVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, sye.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        uub.h(wtb.d7, this.resourceProvider, view);
        this.s.addView(view, sye.a(-1.0f, 1.0f / pl.p, 55));
        this.h.addView(this.s, sye.e(-1, 49, 87));
        this.e.addView(this.h, sye.e(-1, -1, es7.D1));
        dh7 dh7Var = new dh7(context, this.resourceProvider);
        this.r = dh7Var;
        int themedColor = getThemedColor(i);
        int i2 = wtb.i6;
        fg0 g0 = wtb.g0(themedColor, getThemedColor(i2));
        qub M = uub.M(i);
        qub M2 = uub.M(i2);
        stb resourceProvider = getResourceProvider();
        dh7Var.setBackground(g0);
        uub.j(dh7Var, g0, M, M2, resourceProvider);
        this.r.setOnClickListener(new oe5(this, (byte) 8));
        b0(this.r.a(lbbVar), false);
        this.r.b(yi5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, sye.e(-1, 48, 55));
        pl.x3(this.r, 0, Z(), 0, 0);
        dh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new ch0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        bra braVar2 = this.simpleActionBar;
        braVar2.setBackground(baseSimpleGlass.b(braVar2));
        a0(false, false);
        return this.fragmentView;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ks1 ks1Var;
        if (i != es7.A5) {
            if (i != es7.I0 || (ks1Var = this.f) == null || ks1Var.a == null || ((Integer) objArr[0]).intValue() != this.f.a.getClassGuid()) {
                return;
            }
            int intValue = ((Integer) objArr[1]).intValue();
            dh7 dh7Var = this.r;
            if (dh7Var != null) {
                dh7Var.b(intValue, this.b, this.c);
                return;
            }
            return;
        }
        Object obj = objArr[0];
        lbb lbbVar = this.d;
        if (obj == lbbVar) {
            dh7 dh7Var2 = this.r;
            if (dh7Var2 != null) {
                b0(dh7Var2.a(lbbVar), true);
            }
            TextView textView = this.w;
            if (textView != null) {
                textView.setText(qf6.G(lbbVar.J, "FoundStories", new Object[0]));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return mo2.h(wtb.w0(null, wtb.d6, true)) > 0.699999988079071d;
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
