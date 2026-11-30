// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kba implements View.OnClickListener {
    public final /* synthetic */ sba a;

    public kba(sba sbaVar) {
        this.a = sbaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        m49 m49Var = this.a.n1;
        if (m49Var.b() || m49Var.getAnimatedDrawable() == null) {
            return;
        }
        m49Var.getAnimatedDrawable().H(40);
        m49Var.d();
    }
}
