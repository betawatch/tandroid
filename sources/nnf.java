// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nnf implements qnf {
    public final qnf[] a;

    public nnf(qnf... qnfVarArr) {
        this.a = qnfVarArr;
    }

    @Override // qnf
    public final fof zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            qnf qnfVar = this.a[i];
            if (qnfVar.zzc(cls)) {
                return qnfVar.zzb(cls);
            }
        }
        n1d.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // qnf
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
