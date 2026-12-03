// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
