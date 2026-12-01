// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ira extends alb implements hu4 {
    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        return new ira(2, dy2Var);
    }

    @Override // hu4
    public final Object invoke(Object obj, Object obj2) {
        ira iraVar = (ira) create((no4) obj, (dy2) obj2);
        jec jecVar = jec.a;
        iraVar.invokeSuspend(jecVar);
        return jecVar;
    }
}
