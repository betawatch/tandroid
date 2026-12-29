// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hwa extends lqb implements lx4 {
    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new hwa(2, wy2Var);
    }

    @Override // lx4
    public final Object invoke(Object obj, Object obj2) {
        hwa hwaVar = (hwa) create((gr4) obj, (wy2) obj2);
        a8f a8fVar = a8f.a;
        hwaVar.invokeSuspend(a8fVar);
        return a8fVar;
    }
}
