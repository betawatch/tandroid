// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hz5 extends hnb implements jv4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ oq8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz5(oq8 oq8Var, Long l, wy2 wy2Var) {
        super(2, wy2Var);
        this.b = oq8Var;
        this.c = l;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        hz5 hz5Var = new hz5(this.b, this.c, wy2Var);
        hz5Var.a = obj;
        return hz5Var;
    }

    @Override // jv4
    public final Object invoke(Object obj, Object obj2) {
        hz5 hz5Var = (hz5) create((eo7) obj, (wy2) obj2);
        vgc vgcVar = vgc.a;
        hz5Var.invokeSuspend(vgcVar);
        return vgcVar;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        e6f.b(obj);
        eo7 eo7Var = (eo7) this.a;
        eo7Var.getClass();
        eo7Var.d(this.b, this.c);
        return vgc.a;
    }
}
