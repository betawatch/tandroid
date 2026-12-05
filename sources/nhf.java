// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class nhf implements vgf {
    public final p66 a;
    public final egf b;

    public nhf(Context context, egf egfVar) {
        this.b = egfVar;
        p61 p61Var = p61.e;
        vcc.b(context);
        scc c = vcc.a().c(p61Var);
        if (p61.d.contains(new r54("json"))) {
            new p66(new gbf(c, (byte) 4));
        }
        this.a = new p66(new gbf(c, (byte) 5));
    }

    @Override // vgf
    public final void a(ey eyVar) {
        this.b.getClass();
        ((tcc) this.a.get()).a(eyVar.b ? na0.a(eyVar.k()) : new na0(null, eyVar.k(), gt8.b, null), new xob((byte) 27));
    }
}
