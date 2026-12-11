// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pua extends hob implements rv4 {
    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        return new pua(2, dz2Var);
    }

    @Override // rv4
    public final Object invoke(Object obj, Object obj2) {
        pua puaVar = (pua) create((vp4) obj, (dz2) obj2);
        mhc mhcVar = mhc.a;
        puaVar.invokeSuspend(mhcVar);
        return mhcVar;
    }
}
