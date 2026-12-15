// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class n16 extends dqb implements hw4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ us8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n16(us8 us8Var, Long l, qz2 qz2Var) {
        super(2, qz2Var);
        this.b = us8Var;
        this.c = l;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        n16 n16Var = new n16(this.b, this.c, qz2Var);
        n16Var.a = obj;
        return n16Var;
    }

    @Override // hw4
    public final Object invoke(Object obj, Object obj2) {
        n16 n16Var = (n16) create((eq7) obj, (qz2) obj2);
        ojc ojcVar = ojc.a;
        n16Var.invokeSuspend(ojcVar);
        return ojcVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        c9f.b(obj);
        eq7 eq7Var = (eq7) this.a;
        eq7Var.getClass();
        eq7Var.d(this.b, this.c);
        return ojc.a;
    }
}
