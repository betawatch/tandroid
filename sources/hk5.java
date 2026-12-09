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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hk5 extends e implements zu7 {
    public boolean E;
    public float F;
    public ValueAnimator G;
    public final String a;
    public final String b;
    public final String c;
    public final feb d;
    public b6 e;
    public us1 f;
    public FrameLayout h;
    public ek5 n;
    public aj7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public hk5(String str, iwb iwbVar) {
        super(null);
        setResourceProvider(iwbVar);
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
        this.d = new feb(this.currentAccount, this.c, trim);
    }

    public final int Z() {
        return a.getCurrentActionBarHeight() + (this.simpleActionBar.getOccupyStatusBar() ? bm.m : 0);
    }

    public final void a0(boolean z, boolean z2) {
        rw1 rw1Var;
        cv cvVar;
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
            ofFloat.addUpdateListener(new fk5(this, b));
            this.G.addListener(new gk5(this, z, b));
            this.G.setDuration(320L);
            this.G.setInterpolator(t63.h);
            this.G.start();
            return;
        }
        this.E = z;
        this.F = z ? 1.0f : 0.0f;
        this.n.setScaleX(z ? 1.0f : 0.95f);
        this.n.setScaleY(z ? 1.0f : 0.95f);
        this.h.setAlpha(z ? 1.0f : 0.0f);
        this.h.setVisibility(z ? 0 : 8);
        us1 us1Var = this.f;
        if (us1Var == null || (rw1Var = us1Var.a) == null || (cvVar = rw1Var.a4) == null) {
            return;
        }
        cvVar.setScaleX(bm.U1(1.0f, 0.95f, this.F));
        this.f.a.a4.setScaleY(bm.U1(1.0f, 0.95f, this.F));
    }

    public final void b0(boolean z, boolean z2) {
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        aj7 aj7Var = this.r;
        byte b = 0;
        if (!z2) {
            aj7Var.setVisibility(z ? 0 : 8);
            this.r.setTranslationY(z ? 0.0f : -bm.M(48.0f));
            this.e.setTranslationY(z ? bm.M(48.0f) : 0.0f);
            this.e.setPadding(0, 0, 0, z ? bm.M(48.0f) : 0);
            return;
        }
        aj7Var.setVisibility(0);
        ViewPropertyAnimator duration = this.r.animate().translationY(z ? 0.0f : -bm.M(48.0f)).withEndAction(new mjc((byte) 22, this, z)).setDuration(320L);
        t63 t63Var = t63.h;
        duration.setInterpolator(t63Var).start();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new fk5(this, b));
        this.y.addListener(new gk5(this, z, b));
        this.y.setDuration(320L);
        this.y.setInterpolator(t63Var);
        this.y.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        xta xtaVar = this.simpleActionBar;
        String str = this.a;
        xtaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new op2(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = nwb.d6;
        lxb.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, k1f.e(-1, -1, dv7.D1));
        bm.y3(this.e, 0, Z(), 0, 0);
        qk5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        us1 us1Var = new us1(context, getParentLayout(), bundle, (byte) 1);
        us1Var.h = false;
        this.f = us1Var;
        this.e.addView(us1Var, k1f.e(-1, -1, dv7.D1));
        ek5 ek5Var = new ek5(this, context, new cra(null), this, new dk5(), this.resourceProvider);
        this.n = ek5Var;
        if (ek5Var.getSearchOptionsItem() != null) {
            lxb.s(this.n.getSearchOptionsItem(), nwb.G6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.u0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        ek5 ek5Var2 = this.n;
        feb febVar = this.d;
        ek5Var2.Z1 = febVar;
        tpa tpaVar = ek5Var2.f0;
        tpaVar.s = febVar;
        tpaVar.f();
        hra hraVar = ek5Var2.g0;
        hraVar.s = febVar;
        hraVar.f();
        this.n.m1(0, nh0.g(bm.m) + bm.M(48.0f) + Z(), bm.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, k1f.d(-1, -1.0f, dv7.D1, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        lxb.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(bm.o());
        this.w.setTextSize(1, 15.0f);
        lxb.X(this.w, nwb.qf, getResourceProvider());
        this.w.setText(kh6.G(febVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, k1f.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        lxb.h(nwb.d7, this.resourceProvider, view);
        this.s.addView(view, k1f.a(-1.0f, 1.0f / bm.p, 55));
        this.h.addView(this.s, k1f.e(-1, 49, 87));
        this.e.addView(this.h, k1f.e(-1, -1, dv7.D1));
        aj7 aj7Var = new aj7(context, this.resourceProvider);
        this.r = aj7Var;
        int themedColor = getThemedColor(i);
        int i2 = nwb.i6;
        pg0 g0 = nwb.g0(themedColor, getThemedColor(i2));
        hxb M = lxb.M(i);
        hxb M2 = lxb.M(i2);
        iwb resourceProvider = getResourceProvider();
        aj7Var.setBackground(g0);
        lxb.j(aj7Var, g0, M, M2, resourceProvider);
        this.r.setOnClickListener(new tf5(this, (byte) 10));
        b0(this.r.a(febVar), false);
        this.r.b(qk5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, k1f.e(-1, 48, 55));
        bm.y3(this.r, 0, Z(), 0, 0);
        nh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new mh0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        xta xtaVar2 = this.simpleActionBar;
        xtaVar2.setBackground(baseSimpleGlass.b(xtaVar2));
        a0(false, false);
        return this.fragmentView;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        us1 us1Var;
        if (i != dv7.C5) {
            if (i != dv7.K0 || (us1Var = this.f) == null || us1Var.a == null || ((Integer) objArr[0]).intValue() != this.f.a.getClassGuid()) {
                return;
            }
            int intValue = ((Integer) objArr[1]).intValue();
            aj7 aj7Var = this.r;
            if (aj7Var != null) {
                aj7Var.b(intValue, this.b, this.c);
                return;
            }
            return;
        }
        Object obj = objArr[0];
        feb febVar = this.d;
        if (obj == febVar) {
            aj7 aj7Var2 = this.r;
            if (aj7Var2 != null) {
                b0(aj7Var2.a(febVar), true);
            }
            TextView textView = this.w;
            if (textView != null) {
                textView.setText(kh6.G(febVar.J, "FoundStories", new Object[0]));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return vo2.h(nwb.x0(null, nwb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().O1().I;
        feb febVar = this.d;
        arrayList.add(febVar);
        dv7.f(this.currentAccount).b(this, dv7.C5);
        dv7.f(this.currentAccount).b(this, dv7.K0);
        febVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getMessagesController().O1().I.remove(this.d);
        dv7.f(this.currentAccount).n(this, dv7.C5);
        dv7.f(this.currentAccount).n(this, dv7.K0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
