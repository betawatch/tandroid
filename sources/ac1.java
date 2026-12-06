// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ac1 implements qv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ac1(qo7 qo7Var, po7 po7Var) {
        this.a = (byte) 1;
        this.b = qo7Var;
    }

    @Override // qv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        chc chcVar = chc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((a2) obj4).invoke((Throwable) obj);
                break;
            case 1:
                qo7 qo7Var = (qo7) obj4;
                qo7.h.set(qo7Var, null);
                qo7Var.f(null);
                break;
            default:
                ((oba) obj4).b();
                break;
        }
        return chcVar;
    }

    public /* synthetic */ ac1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
