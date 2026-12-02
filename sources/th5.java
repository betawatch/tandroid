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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class th5 extends e implements kr7 {
    public boolean E;
    public float F;
    public ValueAnimator G;
    public final String a;
    public final String b;
    public final String c;
    public final sab d;
    public b6 e;
    public wr1 f;
    public FrameLayout h;
    public qh5 n;
    public ig7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public th5(String str, atb atbVar) {
        super(null);
        setResourceProvider(atbVar);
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
        this.d = new sab(this.currentAccount, this.c, trim);
    }

    public final int Z() {
        return a.getCurrentActionBarHeight() + (this.simpleActionBar.getOccupyStatusBar() ? gl.m : 0);
    }

    public final void a0(boolean z, boolean z2) {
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
            ofFloat.addUpdateListener(new rh5(this, b));
            this.G.addListener(new sh5(this, z, b));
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

    public final void b0(boolean z, boolean z2) {
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ig7 ig7Var = this.r;
        byte b = 0;
        if (!z2) {
            ig7Var.setVisibility(z ? 0 : 8);
            this.r.setTranslationY(z ? 0.0f : -gl.M(48.0f));
            this.e.setTranslationY(z ? gl.M(48.0f) : 0.0f);
            this.e.setPadding(0, 0, 0, z ? gl.M(48.0f) : 0);
            return;
        }
        ig7Var.setVisibility(0);
        ViewPropertyAnimator duration = this.r.animate().translationY(z ? 0.0f : -gl.M(48.0f)).withEndAction(new cgc((byte) 22, this, z)).setDuration(320L);
        q53 q53Var = q53.h;
        duration.setInterpolator(q53Var).start();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new rh5(this, b));
        this.y.addListener(new sh5(this, z, b));
        this.y.setDuration(320L);
        this.y.setInterpolator(q53Var);
        this.y.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        lqa lqaVar = this.simpleActionBar;
        String str = this.a;
        lqaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = etb.d6;
        cub.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, vxe.e(-1, -1, or7.D1));
        gl.w3(this.e, 0, Z(), 0, 0);
        ci5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        wr1 wr1Var = new wr1(context, getParentLayout(), bundle, (byte) 1);
        wr1Var.h = false;
        this.f = wr1Var;
        this.e.addView(wr1Var, vxe.e(-1, -1, or7.D1));
        qh5 qh5Var = new qh5(this, context, new xna(null), this, new ph5(), this.resourceProvider);
        this.n = qh5Var;
        if (qh5Var.getSearchOptionsItem() != null) {
            cub.s(this.n.getSearchOptionsItem(), etb.G6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.u0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        qh5 qh5Var2 = this.n;
        sab sabVar = this.d;
        qh5Var2.X1 = sabVar;
        oma omaVar = qh5Var2.f0;
        omaVar.s = sabVar;
        omaVar.f();
        coa coaVar = qh5Var2.g0;
        coaVar.s = sabVar;
        coaVar.f();
        this.n.i1(0, pg0.g(gl.m) + gl.M(48.0f) + Z(), gl.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, vxe.d(-1, -1.0f, or7.D1, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        cub.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(gl.o());
        this.w.setTextSize(1, 15.0f);
        cub.X(this.w, etb.qf, getResourceProvider());
        this.w.setText(ue6.G(sabVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, vxe.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        cub.h(etb.d7, this.resourceProvider, view);
        this.s.addView(view, vxe.a(-1.0f, 1.0f / gl.p, 55));
        this.h.addView(this.s, vxe.e(-1, 49, 87));
        this.e.addView(this.h, vxe.e(-1, -1, or7.D1));
        ig7 ig7Var = new ig7(context, this.resourceProvider);
        this.r = ig7Var;
        int themedColor = getThemedColor(i);
        int i2 = etb.i6;
        rf0 g0 = etb.g0(themedColor, getThemedColor(i2));
        ytb M = cub.M(i);
        ytb M2 = cub.M(i2);
        atb resourceProvider = getResourceProvider();
        ig7Var.setBackground(g0);
        cub.j(ig7Var, g0, M, M2, resourceProvider);
        this.r.setOnClickListener(new sd5(this, (byte) 8));
        b0(this.r.a(sabVar), false);
        this.r.b(ci5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, vxe.e(-1, 48, 55));
        gl.w3(this.r, 0, Z(), 0, 0);
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new og0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        lqa lqaVar2 = this.simpleActionBar;
        lqaVar2.setBackground(baseSimpleGlass.b(lqaVar2));
        a0(false, false);
        return this.fragmentView;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wr1 wr1Var;
        if (i != or7.A5) {
            if (i != or7.I0 || (wr1Var = this.f) == null || wr1Var.a == null || ((Integer) objArr[0]).intValue() != this.f.a.getClassGuid()) {
                return;
            }
            int intValue = ((Integer) objArr[1]).intValue();
            ig7 ig7Var = this.r;
            if (ig7Var != null) {
                ig7Var.b(intValue, this.b, this.c);
                return;
            }
            return;
        }
        Object obj = objArr[0];
        sab sabVar = this.d;
        if (obj == sabVar) {
            ig7 ig7Var2 = this.r;
            if (ig7Var2 != null) {
                b0(ig7Var2.a(sabVar), true);
            }
            TextView textView = this.w;
            if (textView != null) {
                textView.setText(ue6.G(sabVar.J, "FoundStories", new Object[0]));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return yn2.h(etb.w0(null, etb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().O1().I;
        sab sabVar = this.d;
        arrayList.add(sabVar);
        or7.f(this.currentAccount).b(this, or7.A5);
        or7.f(this.currentAccount).b(this, or7.I0);
        sabVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getMessagesController().O1().I.remove(this.d);
        or7.f(this.currentAccount).n(this, or7.A5);
        or7.f(this.currentAccount).n(this, or7.I0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
