// default package

import org.telegram.messenger.support.SparseLongArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class f51 extends b51 implements r28 {
    public final c51 d;
    public SparseLongArray e;
    public final e f;
    public final int h;
    public u51 n;

    public f51(int i, e eVar) {
        super(eVar.getContext(), eVar.getResourceProvider());
        this.f = eVar;
        this.h = i;
        this.b.setLayoutParams(eff.i(-2.0f, -2.0f, 8388659, 56.0f, 6.0f, 8.0f, 0.0f));
        this.a.setLayoutParams(eff.h(56.0f, 48.0f, 8388659));
        c51 c51Var = new c51(this, eVar, getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider());
        this.d = c51Var;
        c51Var.setPadding(cn.M(4.0f), cn.M(24.0f), cn.M(4.0f), cn.M(0.0f));
        this.d.setDelegate(new e51(this));
        this.d.setTop(true);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        this.d.setVisibility(0);
        this.d.setBubbleOffset(-cn.M(80.0f));
        this.d.setHint(uo6.M0(2131745437, null));
        addView(this.d, eff.d(-2, 92.5f, 1, 0.0f, 36.0f, 0.0f, 0.0f));
        this.d.m(null, null, true);
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.q3) {
            this.e = (SparseLongArray) objArr[0];
        }
    }

    @Override // y41
    public int getMeasuredBackgroundHeight() {
        return cn.M(30.0f) + this.b.getMeasuredHeight();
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
        v28.f(yuc.w0).b(this, v28.q3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(yuc.w0).n(this, v28.q3);
    }

    public void setBulletin(u51 u51Var) {
        this.n = u51Var;
    }
}
