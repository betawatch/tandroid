// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class awa extends zpb implements gw4 {
    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new awa(2, qz2Var);
    }

    @Override // gw4
    public final Object invoke(Object obj, Object obj2) {
        awa awaVar = (awa) create((kq4) obj, (qz2) obj2);
        mjc mjcVar = mjc.a;
        awaVar.invokeSuspend(mjcVar);
        return mjcVar;
    }
}
