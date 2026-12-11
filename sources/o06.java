// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class o06 extends hob implements rv4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ qr8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o06(qr8 qr8Var, Long l, dz2 dz2Var) {
        super(2, dz2Var);
        this.b = qr8Var;
        this.c = l;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        o06 o06Var = new o06(this.b, this.c, dz2Var);
        o06Var.a = obj;
        return o06Var;
    }

    @Override // rv4
    public final Object invoke(Object obj, Object obj2) {
        o06 o06Var = (o06) create((ep7) obj, (dz2) obj2);
        mhc mhcVar = mhc.a;
        o06Var.invokeSuspend(mhcVar);
        return mhcVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        w6f.b(obj);
        ep7 ep7Var = (ep7) this.a;
        ep7Var.getClass();
        ep7Var.d(this.b, this.c);
        return mhc.a;
    }
}
