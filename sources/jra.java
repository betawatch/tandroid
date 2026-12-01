// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
