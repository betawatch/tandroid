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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uq5 extends e implements m28 {
    public boolean H;
    public float I;
    public ValueAnimator J;
    public final String a;
    public final String b;
    public final String c;
    public final bob d;
    public b6 e;
    public zt1 f;
    public FrameLayout h;
    public rq5 n;
    public zp7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public uq5(String str, bqd bqdVar) {
        super(null);
        setResourceProvider(bqdVar);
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
        this.d = new bob(this.currentAccount, this.c, trim);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        o3b o3bVar = this.simpleActionBar;
        String str = this.a;
        o3bVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new rk2(this, (byte) 28));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = fqd.X5;
        hrd.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 18);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, hyg.e(-1, -1, q28.D1));
        an.A3(this.e, 0, h0(), 0, 0);
        dr5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        zt1 zt1Var = new zt1(context, getParentLayout(), bundle, (byte) 1);
        zt1Var.h = false;
        this.f = zt1Var;
        this.e.addView(zt1Var, hyg.e(-1, -1, q28.D1));
        rq5 rq5Var = new rq5(this, context, new l0b(null), this, new qq5(), this.resourceProvider);
        this.n = rq5Var;
        if (rq5Var.getSearchOptionsItem() != null) {
            hrd.s(this.n.getSearchOptionsItem(), fqd.A6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.i0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        rq5 rq5Var2 = this.n;
        bob bobVar = this.d;
        rq5Var2.K1 = bobVar;
        dza dzaVar = rq5Var2.S;
        dzaVar.s = bobVar;
        dzaVar.f();
        this.n.o1(0, wi0.g(an.m) + an.M(48.0f) + h0(), an.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, hyg.d(-1, -1.0f, q28.D1, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        hrd.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(an.o());
        this.w.setTextSize(1, 15.0f);
        hrd.X(this.w, fqd.kf, getResourceProvider());
        this.w.setText(oo6.G(bobVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, hyg.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        hrd.h(fqd.X6, this.resourceProvider, view);
        this.s.addView(view, hyg.a(-1.0f, 1.0f / an.p, 55));
        this.h.addView(this.s, hyg.e(-1, 49, 87));
        this.e.addView(this.h, hyg.e(-1, -1, q28.D1));
        zp7 zp7Var = new zp7(context, this.resourceProvider);
        this.r = zp7Var;
        int themedColor = getThemedColor(i);
        int i2 = fqd.c6;
        f3a e0 = fqd.e0(themedColor, getThemedColor(i2));
        drd M = hrd.M(i);
        drd M2 = hrd.M(i2);
        bqd resourceProvider = getResourceProvider();
        zp7Var.setBackground(e0);
        hrd.j(zp7Var, e0, M, M2, resourceProvider);
        this.r.setOnClickListener(new s75(this, (byte) 14));
        j0(this.r.a(bobVar), false);
        this.r.b(dr5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, hyg.e(-1, 48, 55));
        an.A3(this.r, 0, h0(), 0, 0);
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new vi0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        o3b o3bVar2 = this.simpleActionBar;
        o3bVar2.setBackground(baseSimpleGlass.b(o3bVar2));
        i0(false, false);
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zt1 zt1Var;
        if (i != q28.G5) {
            if (i != q28.K0 || (zt1Var = this.f) == null || zt1Var.a == null || ((Integer) objArr[0]).intValue() != this.f.a.getClassGuid()) {
                return;
            }
            int intValue = ((Integer) objArr[1]).intValue();
            zp7 zp7Var = this.r;
            if (zp7Var != null) {
                zp7Var.b(intValue, this.b, this.c);
                return;
            }
            return;
        }
        Object obj = objArr[0];
        bob bobVar = this.d;
        if (obj == bobVar) {
            zp7 zp7Var2 = this.r;
            if (zp7Var2 != null) {
                j0(zp7Var2.a(bobVar), true);
            }
            TextView textView = this.w;
            if (textView != null) {
                textView.setText(oo6.G(bobVar.J, "FoundStories", new Object[0]));
            }
        }
    }

    public final int h0() {
        return a.getCurrentActionBarHeight() + (this.simpleActionBar.getOccupyStatusBar() ? an.m : 0);
    }

    public final void i0(boolean z, boolean z2) {
        yx1 yx1Var;
        cw cwVar;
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
            ofFloat.addUpdateListener(new sq5(this, b));
            this.J.addListener(new tq5(this, z, b));
            this.J.setDuration(320L);
            this.J.setInterpolator(c93.h);
            this.J.start();
            return;
        }
        this.H = z;
        this.I = z ? 1.0f : 0.0f;
        this.n.setScaleX(z ? 1.0f : 0.95f);
        this.n.setScaleY(z ? 1.0f : 0.95f);
        this.h.setAlpha(z ? 1.0f : 0.0f);
        this.h.setVisibility(z ? 0 : 8);
        zt1 zt1Var = this.f;
        if (zt1Var == null || (yx1Var = zt1Var.a) == null || (cwVar = yx1Var.e4) == null) {
            return;
        }
        cwVar.setScaleX(an.V1(1.0f, 0.95f, this.I));
        this.f.a.e4.setScaleY(an.V1(1.0f, 0.95f, this.I));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return fr2.h(fqd.v0(null, fqd.X5, true)) > 0.699999988079071d;
    }

    public final void j0(boolean z, boolean z2) {
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        zp7 zp7Var = this.r;
        byte b = 0;
        if (!z2) {
            zp7Var.setVisibility(z ? 0 : 8);
            this.r.setTranslationY(z ? 0.0f : -an.M(48.0f));
            this.e.setTranslationY(z ? an.M(48.0f) : 0.0f);
            this.e.setPadding(0, 0, 0, z ? an.M(48.0f) : 0);
            return;
        }
        zp7Var.setVisibility(0);
        ViewPropertyAnimator duration = this.r.animate().translationY(z ? 0.0f : -an.M(48.0f)).withEndAction(new zde((byte) 22, this, z)).setDuration(320L);
        c93 c93Var = c93.h;
        duration.setInterpolator(c93Var).start();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new sq5(this, b));
        this.y.addListener(new tq5(this, z, b));
        this.y.setDuration(320L);
        this.y.setInterpolator(c93Var);
        this.y.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().S1().I;
        bob bobVar = this.d;
        arrayList.add(bobVar);
        q28.f(this.currentAccount).b(this, q28.G5);
        q28.f(this.currentAccount).b(this, q28.K0);
        bobVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getMessagesController().S1().I.remove(this.d);
        q28.f(this.currentAccount).n(this, q28.G5);
        q28.f(this.currentAccount).n(this, q28.K0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
