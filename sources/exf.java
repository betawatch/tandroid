// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class exf implements lwf {
    public final nf6 a;
    public final uvf b;

    public exf(Context context, uvf uvfVar) {
        this.b = uvfVar;
        t81 t81Var = t81.e;
        oqc.b(context);
        mqc c = oqc.a().c(t81Var);
        if (t81.d.contains(new ra4("json"))) {
            new nf6(new xqf(c, (byte) 4));
        }
        this.a = new nf6(new xqf(c, (byte) 5));
    }

    @Override // lwf
    public final void a(tz tzVar) {
        this.b.getClass();
        ((nqc) this.a.get()).a(tzVar.b ? jc0.a(tzVar.l()) : new jc0(null, tzVar.l(), v39.b, null), new w5c((byte) 12));
    }
}
