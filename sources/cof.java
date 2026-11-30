// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cof implements rnf {
    public final n46 a;
    public final lnf b;

    public cof(Context context, lnf lnfVar) {
        this.b = lnfVar;
        r51 r51Var = r51.e;
        f9c.b(context);
        d9c c = f9c.a().c(r51Var);
        if (r51.d.contains(new z34("json"))) {
            new n46(new p7f(c, (byte) 6));
        }
        this.a = new n46(new p7f(c, (byte) 7));
    }

    @Override // rnf
    public final void a(qx qxVar) {
        this.b.getClass();
        ((e9c) this.a.get()).a(qxVar.b ? p90.a(qxVar.k()) : new p90(null, qxVar.k(), cq8.b, null), new llb((byte) 21));
    }
}
