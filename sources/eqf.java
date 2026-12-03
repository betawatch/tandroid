// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class eqf implements tpf {
    public final g66 a;
    public final npf b;

    public eqf(Context context, npf npfVar) {
        this.b = npfVar;
        p61 p61Var = p61.e;
        gbc.b(context);
        ebc c = gbc.a().c(p61Var);
        if (p61.d.contains(new r54("json"))) {
            new g66(new r9f(c, (byte) 6));
        }
        this.a = new g66(new r9f(c, (byte) 7));
    }

    @Override // tpf
    public final void a(ey eyVar) {
        this.b.getClass();
        ((fbc) this.a.get()).a(eyVar.b ? na0.a(eyVar.k()) : new na0(null, eyVar.k(), wr8.b, null), new knb((byte) 20));
    }
}
