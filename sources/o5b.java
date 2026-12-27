// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class o5b extends b0c implements k15 {
    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        return new o5b(2, p13Var);
    }

    @Override // k15
    public final Object invoke(Object obj, Object obj2) {
        o5b o5bVar = (o5b) create((dv4) obj, (p13) obj2);
        rde rdeVar = rde.a;
        o5bVar.invokeSuspend(rdeVar);
        return rdeVar;
    }
}
