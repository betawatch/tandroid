// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kgh implements rfh {
    public final ff6 a;
    public final afh b;

    public kgh(Context context, afh afhVar) {
        this.b = afhVar;
        n81 n81Var = n81.e;
        s9e.b(context);
        q9e c = s9e.a().c(n81Var);
        if (n81.d.contains(new la4("json"))) {
            new ff6(new dah(c, (byte) 4));
        }
        this.a = new ff6(new dah(c, (byte) 5));
    }

    @Override // rfh
    public final void a(rz rzVar) {
        this.b.getClass();
        ((r9e) this.a.get()).a(rzVar.b ? hc0.a(rzVar.k()) : new hc0(null, rzVar.k(), q39.b, null), new zwd((byte) 8));
    }
}
