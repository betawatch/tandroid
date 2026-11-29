// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dpa extends yib implements kt4 {
    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        return new dpa(2, fy2Var);
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        dpa dpaVar = (dpa) create((qn4) obj, (fy2) obj2);
        icc iccVar = icc.a;
        dpaVar.invokeSuspend(iccVar);
        return iccVar;
    }
}
