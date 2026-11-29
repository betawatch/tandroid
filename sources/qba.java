// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qba implements View.OnClickListener {
    public final /* synthetic */ yba a;

    public qba(yba ybaVar) {
        this.a = ybaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        t49 t49Var = this.a.n1;
        if (t49Var.b() || t49Var.getAnimatedDrawable() == null) {
            return;
        }
        t49Var.getAnimatedDrawable().H(40);
        t49Var.d();
    }
}
