// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cqa extends vjb implements kt4 {
    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        return new cqa(2, kx2Var);
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        cqa cqaVar = (cqa) create((pn4) obj, (kx2) obj2);
        edc edcVar = edc.a;
        cqaVar.invokeSuspend(edcVar);
        return edcVar;
    }
}
