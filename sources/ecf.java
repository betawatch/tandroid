// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ecf implements lbf {
    public final k36 a;
    public final vaf b;

    public ecf(Context context, vaf vafVar) {
        this.b = vafVar;
        r51 r51Var = r51.e;
        y7c.b(context);
        w7c c = y7c.a().c(r51Var);
        if (r51.d.contains(new w34("json"))) {
            new k36(new x5f(c, (byte) 4));
        }
        this.a = new k36(new x5f(c, (byte) 5));
    }

    @Override // lbf
    public final void a(qx qxVar) {
        this.b.getClass();
        ((x7c) this.a.get()).a(qxVar.b ? p90.a(qxVar.k()) : new p90(null, qxVar.k(), uo8.b, null), new wtb((byte) 10));
    }
}
