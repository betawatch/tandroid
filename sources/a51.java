// default package

import org.telegram.messenger.support.SparseLongArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a51 extends w41 implements m28 {
    public final x41 d;
    public SparseLongArray e;
    public final e f;
    public final int h;
    public p51 n;

    public a51(int i, e eVar) {
        super(eVar.getContext(), eVar.getResourceProvider());
        this.f = eVar;
        this.h = i;
        this.b.setLayoutParams(hyg.i(-2.0f, -2.0f, 8388659, 56.0f, 6.0f, 8.0f, 0.0f));
        this.a.setLayoutParams(hyg.h(56.0f, 48.0f, 8388659));
        x41 x41Var = new x41(this, eVar, getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider());
        this.d = x41Var;
        x41Var.setPadding(an.M(4.0f), an.M(24.0f), an.M(4.0f), an.M(0.0f));
        this.d.setDelegate(new z41(this));
        this.d.setTop(true);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        this.d.setVisibility(0);
        this.d.setBubbleOffset(-an.M(80.0f));
        this.d.setHint(oo6.M0(2131745437, null));
        addView(this.d, hyg.d(-2, 92.5f, 1, 0.0f, 36.0f, 0.0f, 0.0f));
        this.d.m(null, null, true);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.q3) {
            this.e = (SparseLongArray) objArr[0];
        }
    }

    @Override // t41
    public int getMeasuredBackgroundHeight() {
        return an.M(30.0f) + this.b.getMeasuredHeight();
    }

    public final void j() {
        if (this.d.getReactionsWindow() != null) {
            this.d.b();
            if (this.d.getReactionsWindow().a != null) {
                this.d.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.f(aee.w0).b(this, q28.q3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(aee.w0).n(this, q28.q3);
    }

    public void setBulletin(p51 p51Var) {
        this.n = p51Var;
    }
}
