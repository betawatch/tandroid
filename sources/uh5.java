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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class uh5 extends e implements jr7 {
    public boolean E;
    public float F;
    public ValueAnimator G;
    public final String a;
    public final String b;
    public final String c;
    public final rab d;
    public b6 e;
    public wr1 f;
    public FrameLayout h;
    public rh5 n;
    public jg7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public uh5(String str, ysb ysbVar) {
        super(null);
        setResourceProvider(ysbVar);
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
        this.d = new rab(this.currentAccount, this.c, trim);
    }

    public final int Y() {
        return a.getCurrentActionBarHeight() + (this.simpleActionBar.getOccupyStatusBar() ? gl.m : 0);
    }

    public final void Z(boolean z, boolean z2) {
        vv1 vv1Var;
        eu euVar;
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
            ofFloat.addUpdateListener(new sh5(this, b));
            this.G.addListener(new th5(this, z, b));
            this.G.setDuration(320L);
            this.G.setInterpolator(q53.h);
            this.G.start();
            return;
        }
        this.E = z;
        this.F = z ? 1.0f : 0.0f;
        this.n.setScaleX(z ? 1.0f : 0.95f);
        this.n.setScaleY(z ? 1.0f : 0.95f);
        this.h.setAlpha(z ? 1.0f : 0.0f);
        this.h.setVisibility(z ? 0 : 8);
        wr1 wr1Var = this.f;
        if (wr1Var == null || (vv1Var = wr1Var.a) == null || (euVar = vv1Var.a4) == null) {
            return;
        }
        euVar.setScaleX(gl.S1(1.0f, 0.95f, this.F));
        this.f.a.a4.setScaleY(gl.S1(1.0f, 0.95f, this.F));
    }

    public final void a0(boolean z, boolean z2) {
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        jg7 jg7Var = this.r;
        byte b = 0;
        if (!z2) {
            jg7Var.setVisibility(z ? 0 : 8);
            this.r.setTranslationY(z ? 0.0f : -gl.M(48.0f));
            this.e.setTranslationY(z ? gl.M(48.0f) : 0.0f);
            this.e.setPadding(0, 0, 0, z ? gl.M(48.0f) : 0);
            return;
        }
        jg7Var.setVisibility(0);
        ViewPropertyAnimator duration = this.r.animate().translationY(z ? 0.0f : -gl.M(48.0f)).withEndAction(new agc((byte) 22, this, z)).setDuration(320L);
        q53 q53Var = q53.h;
        duration.setInterpolator(q53Var).start();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new sh5(this, b));
        this.y.addListener(new th5(this, z, b));
        this.y.setDuration(320L);
        this.y.setInterpolator(q53Var);
        this.y.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        kqa kqaVar = this.simpleActionBar;
        String str = this.a;
        kqaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = ctb.d6;
        aub.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, uxe.e(-1, -1, nr7.D1));
        gl.w3(this.e, 0, Y(), 0, 0);
        di5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        wr1 wr1Var = new wr1(context, getParentLayout(), bundle, (byte) 1);
        wr1Var.h = false;
        this.f = wr1Var;
        this.e.addView(wr1Var, uxe.e(-1, -1, nr7.D1));
        rh5 rh5Var = new rh5(this, context, new wna(null), this, new qh5(), this.resourceProvider);
        this.n = rh5Var;
        if (rh5Var.getSearchOptionsItem() != null) {
            aub.s(this.n.getSearchOptionsItem(), ctb.G6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.u0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        rh5 rh5Var2 = this.n;
        rab rabVar = this.d;
        rh5Var2.X1 = rabVar;
        oma omaVar = rh5Var2.f0;
        omaVar.s = rabVar;
        omaVar.f();
        boa boaVar = rh5Var2.g0;
        boaVar.s = rabVar;
        boaVar.f();
        this.n.i1(0, pg0.g(gl.m) + gl.M(48.0f) + Y(), gl.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, uxe.d(-1, -1.0f, nr7.D1, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        aub.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(gl.o());
        this.w.setTextSize(1, 15.0f);
        aub.X(this.w, ctb.qf, getResourceProvider());
        this.w.setText(ve6.G(rabVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, uxe.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        aub.h(ctb.d7, this.resourceProvider, view);
        this.s.addView(view, uxe.a(-1.0f, 1.0f / gl.p, 55));
        this.h.addView(this.s, uxe.e(-1, 49, 87));
        this.e.addView(this.h, uxe.e(-1, -1, nr7.D1));
        jg7 jg7Var = new jg7(context, this.resourceProvider);
        this.r = jg7Var;
        int themedColor = getThemedColor(i);
        int i2 = ctb.i6;
        rf0 g0 = ctb.g0(themedColor, getThemedColor(i2));
        wtb M = aub.M(i);
        wtb M2 = aub.M(i2);
        ysb resourceProvider = getResourceProvider();
        jg7Var.setBackground(g0);
        aub.j(jg7Var, g0, M, M2, resourceProvider);
        this.r.setOnClickListener(new td5(this, (byte) 8));
        a0(this.r.a(rabVar), false);
        this.r.b(di5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, uxe.e(-1, 48, 55));
        gl.w3(this.r, 0, Y(), 0, 0);
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new og0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        kqa kqaVar2 = this.simpleActionBar;
        kqaVar2.setBackground(baseSimpleGlass.b(kqaVar2));
        Z(false, false);
        return this.fragmentView;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wr1 wr1Var;
        if (i != nr7.A5) {
            if (i != nr7.I0 || (wr1Var = this.f) == null || wr1Var.a == null || ((Integer) objArr[0]).intValue() != this.f.a.getClassGuid()) {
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
        rab rabVar = this.d;
        if (obj == rabVar) {
            jg7 jg7Var2 = this.r;
            if (jg7Var2 != null) {
                a0(jg7Var2.a(rabVar), true);
            }
            TextView textView = this.w;
            if (textView != null) {
                textView.setText(ve6.G(rabVar.J, "FoundStories", new Object[0]));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return yn2.h(ctb.w0(null, ctb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().O1().I;
        rab rabVar = this.d;
        arrayList.add(rabVar);
        nr7.f(this.currentAccount).b(this, nr7.A5);
        nr7.f(this.currentAccount).b(this, nr7.I0);
        rabVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getMessagesController().O1().I.remove(this.d);
        nr7.f(this.currentAccount).n(this, nr7.A5);
        nr7.f(this.currentAccount).n(this, nr7.I0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
