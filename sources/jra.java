// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class jra extends blb implements gu4 {
    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        return new jra(2, dy2Var);
    }

    @Override // gu4
    public final Object invoke(Object obj, Object obj2) {
        jra jraVar = (jra) create((mo4) obj, (dy2) obj2);
        lec lecVar = lec.a;
        jraVar.invokeSuspend(lecVar);
        return lecVar;
    }
}
