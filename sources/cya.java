// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class cya extends lsb implements ow4 {
    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        return new cya(2, nz2Var);
    }

    @Override // ow4
    public final Object invoke(Object obj, Object obj2) {
        cya cyaVar = (cya) create((kq4) obj, (nz2) obj2);
        emc emcVar = emc.a;
        cyaVar.invokeSuspend(emcVar);
        return emcVar;
    }
}
