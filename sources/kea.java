// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kea implements View.OnClickListener {
    public final /* synthetic */ sea a;

    public kea(sea seaVar) {
        this.a = seaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        o79 o79Var = this.a.j1;
        if (o79Var.b() || o79Var.getAnimatedDrawable() == null) {
            return;
        }
        o79Var.getAnimatedDrawable().I(40);
        o79Var.d();
    }
}
