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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dj5 extends e implements ut7 {
    public boolean E;
    public float F;
    public ValueAnimator G;
    public final String a;
    public final String b;
    public final String c;
    public final jdb d;
    public b6 e;
    public ps1 f;
    public FrameLayout h;
    public aj5 n;
    public th7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public dj5(String str, nvb nvbVar) {
        super(null);
        setResourceProvider(nvbVar);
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
        this.d = new jdb(this.currentAccount, this.c, trim);
    }

    public final int Z() {
        return a.getCurrentActionBarHeight() + (this.simpleActionBar.getOccupyStatusBar() ? ul.m : 0);
    }

    public final void a0(boolean z, boolean z2) {
        nw1 nw1Var;
        xu xuVar;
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
            ofFloat.addUpdateListener(new bj5(this, b));
            this.G.addListener(new cj5(this, z, b));
            this.G.setDuration(320L);
            this.G.setInterpolator(n63.h);
            this.G.start();
            return;
        }
        this.E = z;
        this.F = z ? 1.0f : 0.0f;
        this.n.setScaleX(z ? 1.0f : 0.95f);
        this.n.setScaleY(z ? 1.0f : 0.95f);
        this.h.setAlpha(z ? 1.0f : 0.0f);
        this.h.setVisibility(z ? 0 : 8);
        ps1 ps1Var = this.f;
        if (ps1Var == null || (nw1Var = ps1Var.a) == null || (xuVar = nw1Var.a4) == null) {
            return;
        }
        xuVar.setScaleX(ul.T1(1.0f, 0.95f, this.F));
        this.f.a.a4.setScaleY(ul.T1(1.0f, 0.95f, this.F));
    }

    public final void b0(boolean z, boolean z2) {
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        th7 th7Var = this.r;
        byte b = 0;
        if (!z2) {
            th7Var.setVisibility(z ? 0 : 8);
            this.r.setTranslationY(z ? 0.0f : -ul.M(48.0f));
            this.e.setTranslationY(z ? ul.M(48.0f) : 0.0f);
            this.e.setPadding(0, 0, 0, z ? ul.M(48.0f) : 0);
            return;
        }
        th7Var.setVisibility(0);
        ViewPropertyAnimator duration = this.r.animate().translationY(z ? 0.0f : -ul.M(48.0f)).withEndAction(new tic((byte) 22, this, z)).setDuration(320L);
        n63 n63Var = n63.h;
        duration.setInterpolator(n63Var).start();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new bj5(this, b));
        this.y.addListener(new cj5(this, z, b));
        this.y.setDuration(320L);
        this.y.setInterpolator(n63Var);
        this.y.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        ata ataVar = this.simpleActionBar;
        String str = this.a;
        ataVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new jp2(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = svb.d6;
        qwb.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, n0f.e(-1, -1, yt7.D1));
        ul.x3(this.e, 0, Z(), 0, 0);
        mj5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        ps1 ps1Var = new ps1(context, getParentLayout(), bundle, (byte) 1);
        ps1Var.h = false;
        this.f = ps1Var;
        this.e.addView(ps1Var, n0f.e(-1, -1, yt7.D1));
        aj5 aj5Var = new aj5(this, context, new gqa(null), this, new zi5(), this.resourceProvider);
        this.n = aj5Var;
        if (aj5Var.getSearchOptionsItem() != null) {
            qwb.s(this.n.getSearchOptionsItem(), svb.G6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.u0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        aj5 aj5Var2 = this.n;
        jdb jdbVar = this.d;
        aj5Var2.Z1 = jdbVar;
        yoa yoaVar = aj5Var2.f0;
        yoaVar.s = jdbVar;
        yoaVar.f();
        lqa lqaVar = aj5Var2.g0;
        lqaVar.s = jdbVar;
        lqaVar.f();
        this.n.m1(0, hh0.g(ul.m) + ul.M(48.0f) + Z(), ul.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, n0f.d(-1, -1.0f, yt7.D1, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        qwb.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(ul.o());
        this.w.setTextSize(1, 15.0f);
        qwb.X(this.w, svb.qf, getResourceProvider());
        this.w.setText(fg6.G(jdbVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, n0f.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        qwb.h(svb.d7, this.resourceProvider, view);
        this.s.addView(view, n0f.a(-1.0f, 1.0f / ul.p, 55));
        this.h.addView(this.s, n0f.e(-1, 49, 87));
        this.e.addView(this.h, n0f.e(-1, -1, yt7.D1));
        th7 th7Var = new th7(context, this.resourceProvider);
        this.r = th7Var;
        int themedColor = getThemedColor(i);
        int i2 = svb.i6;
        kg0 g0 = svb.g0(themedColor, getThemedColor(i2));
        mwb M = qwb.M(i);
        mwb M2 = qwb.M(i2);
        nvb resourceProvider = getResourceProvider();
        th7Var.setBackground(g0);
        qwb.j(th7Var, g0, M, M2, resourceProvider);
        this.r.setOnClickListener(new bf5(this, (byte) 8));
        b0(this.r.a(jdbVar), false);
        this.r.b(mj5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, n0f.e(-1, 48, 55));
        ul.x3(this.r, 0, Z(), 0, 0);
        hh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new gh0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        ata ataVar2 = this.simpleActionBar;
        ataVar2.setBackground(baseSimpleGlass.b(ataVar2));
        a0(false, false);
        return this.fragmentView;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ps1 ps1Var;
        if (i != yt7.C5) {
            if (i != yt7.K0 || (ps1Var = this.f) == null || ps1Var.a == null || ((Integer) objArr[0]).intValue() != this.f.a.getClassGuid()) {
                return;
            }
            int intValue = ((Integer) objArr[1]).intValue();
            th7 th7Var = this.r;
            if (th7Var != null) {
                th7Var.b(intValue, this.b, this.c);
                return;
            }
            return;
        }
        Object obj = objArr[0];
        jdb jdbVar = this.d;
        if (obj == jdbVar) {
            th7 th7Var2 = this.r;
            if (th7Var2 != null) {
                b0(th7Var2.a(jdbVar), true);
            }
            TextView textView = this.w;
            if (textView != null) {
                textView.setText(fg6.G(jdbVar.J, "FoundStories", new Object[0]));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return qo2.h(svb.x0(null, svb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().O1().I;
        jdb jdbVar = this.d;
        arrayList.add(jdbVar);
        yt7.f(this.currentAccount).b(this, yt7.C5);
        yt7.f(this.currentAccount).b(this, yt7.K0);
        jdbVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getMessagesController().O1().I.remove(this.d);
        yt7.f(this.currentAccount).n(this, yt7.C5);
        yt7.f(this.currentAccount).n(this, yt7.K0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
