// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class a26 extends lsb implements ow4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ mu8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a26(mu8 mu8Var, Long l, nz2 nz2Var) {
        super(2, nz2Var);
        this.b = mu8Var;
        this.c = l;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        a26 a26Var = new a26(this.b, this.c, nz2Var);
        a26Var.a = obj;
        return a26Var;
    }

    @Override // ow4
    public final Object invoke(Object obj, Object obj2) {
        a26 a26Var = (a26) create((ir7) obj, (nz2) obj2);
        emc emcVar = emc.a;
        a26Var.invokeSuspend(emcVar);
        return emcVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        icf.b(obj);
        ir7 ir7Var = (ir7) this.a;
        ir7Var.getClass();
        ir7Var.d(this.b, this.c);
        return emc.a;
    }
}
