// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class gvf implements jvf {
    public final jvf[] a;

    public gvf(jvf... jvfVarArr) {
        this.a = jvfVarArr;
    }

    @Override // jvf
    public final yvf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            jvf jvfVar = this.a[i];
            if (jvfVar.zzc(cls)) {
                return jvfVar.zzb(cls);
            }
        }
        gfc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // jvf
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
