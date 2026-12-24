// default package

import org.telegram.messenger.support.SparseLongArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class m31 extends i31 implements tw7 {
    public final j31 d;
    public SparseLongArray e;
    public final e f;
    public final int h;
    public b41 n;

    public m31(int i, e eVar) {
        super(eVar.getContext(), eVar.getResourceProvider());
        this.f = eVar;
        this.h = i;
        this.b.setLayoutParams(n6f.i(-2.0f, -2.0f, 8388659, 56.0f, 6.0f, 8.0f, 0.0f));
        this.a.setLayoutParams(n6f.h(56.0f, 48.0f, 8388659));
        j31 j31Var = new j31(this, eVar, getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider());
        this.d = j31Var;
        j31Var.setPadding(bm.M(4.0f), bm.M(24.0f), bm.M(4.0f), bm.M(0.0f));
        this.d.setDelegate(new l31(this));
        this.d.setTop(true);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        this.d.setVisibility(0);
        this.d.setBubbleOffset(-bm.M(80.0f));
        this.d.setHint(wi6.M0(2131745465, null));
        addView(this.d, n6f.d(-2, 92.5f, 1, 0.0f, 36.0f, 0.0f, 0.0f));
        this.d.m(null, null, true);
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.q3) {
            this.e = (SparseLongArray) objArr[0];
        }
    }

    @Override // f31
    public int getMeasuredBackgroundHeight() {
        return bm.M(30.0f) + this.b.getMeasuredHeight();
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
        xw7.f(znc.t0).b(this, xw7.q3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(znc.t0).n(this, xw7.q3);
    }

    public void setBulletin(b41 b41Var) {
        this.n = b41Var;
    }
}
