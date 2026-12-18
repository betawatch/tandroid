// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tof implements pnf {
    public final ee6 a;
    public final hmf b;

    public tof(Context context, hmf hmfVar) {
        this.b = hmfVar;
        t71 t71Var = t71.e;
        ioc.b(context);
        goc c = ioc.a().c(t71Var);
        if (t71.d.contains(new k94("json"))) {
            new ee6(new kof(c, (byte) 0));
        }
        this.a = new ee6(new kof(c, (byte) 1));
    }

    @Override // pnf
    public final void a(ty tyVar) {
        this.b.getClass();
        ((hoc) this.a.get()).a(tyVar.b ? jb0.a(tyVar.l()) : new jb0(null, tyVar.l(), i29.b, null), new nhc((byte) 7));
    }
}
