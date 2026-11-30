// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qca implements View.OnClickListener {
    public final /* synthetic */ yca a;

    public qca(yca ycaVar) {
        this.a = ycaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        s59 s59Var = this.a.n1;
        if (s59Var.b() || s59Var.getAnimatedDrawable() == null) {
            return;
        }
        s59Var.getAnimatedDrawable().H(40);
        s59Var.d();
    }
}
