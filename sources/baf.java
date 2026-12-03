// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class baf implements x8f {
    public final e66 a;
    public final o7f b;

    public baf(Context context, o7f o7fVar) {
        this.b = o7fVar;
        o61 o61Var = o61.e;
        fbc.b(context);
        dbc c = fbc.a().c(o61Var);
        if (o61.d.contains(new q54("json"))) {
            new e66(new r9f(c, (byte) 0));
        }
        this.a = new e66(new r9f(c, (byte) 1));
    }

    @Override // x8f
    public final void a(dy dyVar) {
        this.b.getClass();
        ((ebc) this.a.get()).a(dyVar.b ? ma0.a(dyVar.k()) : new ma0(null, dyVar.k(), vr8.b, null), new jnb((byte) 20));
    }
}
