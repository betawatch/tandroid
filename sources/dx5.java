// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dx5 extends vjb implements kt4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ kn8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx5(kn8 kn8Var, Long l, kx2 kx2Var) {
        super(2, kx2Var);
        this.b = kn8Var;
        this.c = l;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        dx5 dx5Var = new dx5(this.b, this.c, kx2Var);
        dx5Var.a = obj;
        return dx5Var;
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        dx5 dx5Var = (dx5) create((dm7) obj, (kx2) obj2);
        edc edcVar = edc.a;
        dx5Var.invokeSuspend(edcVar);
        return edcVar;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        e2f.b(obj);
        dm7 dm7Var = (dm7) this.a;
        dm7Var.getClass();
        dm7Var.d(this.b, this.c);
        return edc.a;
    }
}
