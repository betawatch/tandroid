// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
