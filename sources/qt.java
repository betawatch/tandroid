// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qt implements rcb {
    public final /* synthetic */ View a;
    public final /* synthetic */ rrc b;
    public final /* synthetic */ st c;

    public qt(st stVar, View view, rrc rrcVar) {
        this.c = stVar;
        this.a = view;
        this.b = rrcVar;
    }

    @Override // rcb
    public final void a() {
        l49 l49Var = ((pt) this.a).f;
        if (l49Var != null) {
            l49Var.a(true, true);
        }
        xo6 xo6Var = this.c.a;
        rrc rrcVar = this.b;
        xo6Var.k(rrcVar.set.id, rrcVar);
    }
}
