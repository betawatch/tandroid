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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bl5 extends e implements kv7 {
    public boolean E;
    public float F;
    public ValueAnimator G;
    public final String a;
    public final String b;
    public final String c;
    public final mfb d;
    public b6 e;
    public ss1 f;
    public FrameLayout h;
    public yk5 n;
    public lj7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public bl5(String str, rxb rxbVar) {
        super(null);
        setResourceProvider(rxbVar);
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
        this.d = new mfb(this.currentAccount, this.c, trim);
    }

    public final int a0() {
        return a.getCurrentActionBarHeight() + (this.simpleActionBar.getOccupyStatusBar() ? bm.m : 0);
    }

    public final void b0(boolean z, boolean z2) {
        ow1 ow1Var;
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
            ofFloat.addUpdateListener(new zk5(this, b));
            this.G.addListener(new al5(this, z, b));
            this.G.setDuration(320L);
            this.G.setInterpolator(f73.h);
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
        if (ss1Var == null || (ow1Var = ss1Var.a) == null || (cvVar = ow1Var.a4) == null) {
            return;
        }
        cvVar.setScaleX(bm.U1(1.0f, 0.95f, this.F));
        this.f.a.a4.setScaleY(bm.U1(1.0f, 0.95f, this.F));
    }

    public final void c0(boolean z, boolean z2) {
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        lj7 lj7Var = this.r;
        byte b = 0;
        if (!z2) {
            lj7Var.setVisibility(z ? 0 : 8);
            this.r.setTranslationY(z ? 0.0f : -bm.M(48.0f));
            this.e.setTranslationY(z ? bm.M(48.0f) : 0.0f);
            this.e.setPadding(0, 0, 0, z ? bm.M(48.0f) : 0);
            return;
        }
        lj7Var.setVisibility(0);
        ViewPropertyAnimator duration = this.r.animate().translationY(z ? 0.0f : -bm.M(48.0f)).withEndAction(new vkc((byte) 22, this, z)).setDuration(320L);
        f73 f73Var = f73.h;
        duration.setInterpolator(f73Var).start();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new zk5(this, b));
        this.y.addListener(new al5(this, z, b));
        this.y.setDuration(320L);
        this.y.setInterpolator(f73Var);
        this.y.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        yua yuaVar = this.simpleActionBar;
        String str = this.a;
        yuaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 28));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = vxb.X5;
        xyb.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, x2f.e(-1, -1, ov7.D1));
        bm.y3(this.e, 0, a0(), 0, 0);
        kl5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        ss1 ss1Var = new ss1(context, getParentLayout(), bundle, (byte) 1);
        ss1Var.h = false;
        this.f = ss1Var;
        this.e.addView(ss1Var, x2f.e(-1, -1, ov7.D1));
        yk5 yk5Var = new yk5(this, context, new fsa(null), this, new xk5(), this.resourceProvider);
        this.n = yk5Var;
        if (yk5Var.getSearchOptionsItem() != null) {
            xyb.s(this.n.getSearchOptionsItem(), vxb.A6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.u0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        yk5 yk5Var2 = this.n;
        mfb mfbVar = this.d;
        yk5Var2.Z1 = mfbVar;
        vqa vqaVar = yk5Var2.f0;
        vqaVar.s = mfbVar;
        vqaVar.f();
        ksa ksaVar = yk5Var2.g0;
        ksaVar.s = mfbVar;
        ksaVar.f();
        this.n.m1(0, oh0.g(bm.m) + bm.M(48.0f) + a0(), bm.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, x2f.d(-1, -1.0f, ov7.D1, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        xyb.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(bm.o());
        this.w.setTextSize(1, 15.0f);
        xyb.X(this.w, vxb.kf, getResourceProvider());
        this.w.setText(fi6.G(mfbVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, x2f.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        xyb.h(vxb.X6, this.resourceProvider, view);
        this.s.addView(view, x2f.a(-1.0f, 1.0f / bm.p, 55));
        this.h.addView(this.s, x2f.e(-1, 49, 87));
        this.e.addView(this.h, x2f.e(-1, -1, ov7.D1));
        lj7 lj7Var = new lj7(context, this.resourceProvider);
        this.r = lj7Var;
        int themedColor = getThemedColor(i);
        int i2 = vxb.c6;
        tv9 d0 = vxb.d0(themedColor, getThemedColor(i2));
        tyb M = xyb.M(i);
        tyb M2 = xyb.M(i2);
        rxb resourceProvider = getResourceProvider();
        lj7Var.setBackground(d0);
        xyb.j(lj7Var, d0, M, M2, resourceProvider);
        this.r.setOnClickListener(new og5(this, (byte) 11));
        c0(this.r.a(mfbVar), false);
        this.r.b(kl5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, x2f.e(-1, 48, 55));
        bm.y3(this.r, 0, a0(), 0, 0);
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new nh0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        yua yuaVar2 = this.simpleActionBar;
        yuaVar2.setBackground(baseSimpleGlass.b(yuaVar2));
        b0(false, false);
        return this.fragmentView;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ss1 ss1Var;
        if (i != ov7.C5) {
            if (i != ov7.K0 || (ss1Var = this.f) == null || ss1Var.a == null || ((Integer) objArr[0]).intValue() != this.f.a.getClassGuid()) {
                return;
            }
            int intValue = ((Integer) objArr[1]).intValue();
            lj7 lj7Var = this.r;
            if (lj7Var != null) {
                lj7Var.b(intValue, this.b, this.c);
                return;
            }
            return;
        }
        Object obj = objArr[0];
        mfb mfbVar = this.d;
        if (obj == mfbVar) {
            lj7 lj7Var2 = this.r;
            if (lj7Var2 != null) {
                c0(lj7Var2.a(mfbVar), true);
            }
            TextView textView = this.w;
            if (textView != null) {
                textView.setText(fi6.G(mfbVar.J, "FoundStories", new Object[0]));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return hp2.h(vxb.v0(null, vxb.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().O1().I;
        mfb mfbVar = this.d;
        arrayList.add(mfbVar);
        ov7.f(this.currentAccount).b(this, ov7.C5);
        ov7.f(this.currentAccount).b(this, ov7.K0);
        mfbVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getMessagesController().O1().I.remove(this.d);
        ov7.f(this.currentAccount).n(this, ov7.C5);
        ov7.f(this.currentAccount).n(this, ov7.K0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
