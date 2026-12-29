// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qt implements keb {
    public final /* synthetic */ View a;
    public final /* synthetic */ juc b;
    public final /* synthetic */ st c;

    public qt(st stVar, View view, juc jucVar) {
        this.c = stVar;
        this.a = view;
        this.b = jucVar;
    }

    @Override // keb
    public final void a() {
        d69 d69Var = ((pt) this.a).f;
        if (d69Var != null) {
            d69Var.a(true, true);
        }
        sp6 sp6Var = this.c.a;
        juc jucVar = this.b;
        sp6Var.k(jucVar.set.id, jucVar);
    }
}
