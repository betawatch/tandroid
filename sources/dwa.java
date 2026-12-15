// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class dwa extends fqb implements jw4 {
    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new dwa(2, qz2Var);
    }

    @Override // jw4
    public final Object invoke(Object obj, Object obj2) {
        dwa dwaVar = (dwa) create((lq4) obj, (qz2) obj2);
        qjc qjcVar = qjc.a;
        dwaVar.invokeSuspend(qjcVar);
        return qjcVar;
    }
}
