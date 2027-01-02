// default package

import org.telegram.messenger.support.SparseLongArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h31 extends e31 implements fq7 {
    public final f31 d;
    public SparseLongArray e;
    public final e f;
    public final int h;
    public w31 n;

    public h31(int i, e eVar) {
        super(eVar.getContext(), eVar.getResourceProvider());
        this.f = eVar;
        this.h = i;
        this.b.setLayoutParams(f2i.i(-2.0f, -2.0f, 8388659, 56.0f, 6.0f, 8.0f, 0.0f));
        this.a.setLayoutParams(f2i.h(56.0f, 48.0f, 8388659));
        f31 f31Var = new f31(this, eVar, getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider());
        this.d = f31Var;
        f31Var.setPadding(pm.M(4.0f), pm.M(24.0f), pm.M(4.0f), pm.M(0.0f));
        this.d.setDelegate(new t25(this));
        this.d.setTop(true);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        this.d.setVisibility(0);
        this.d.setBubbleOffset(-pm.M(80.0f));
        this.d.setHint(md6.M0(2131745404, null));
        addView(this.d, f2i.d(-2, 92.5f, 1, 0.0f, 36.0f, 0.0f, 0.0f));
        this.d.m(null, null, true);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.q3) {
            this.e = (SparseLongArray) objArr[0];
        }
    }

    @Override // c31
    public int getMeasuredBackgroundHeight() {
        return pm.M(30.0f) + this.b.getMeasuredHeight();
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
        jq7.f(yhf.w0).b(this, jq7.q3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(yhf.w0).n(this, jq7.q3);
    }

    public void setBulletin(w31 w31Var) {
        this.n = w31Var;
    }
}
