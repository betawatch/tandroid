// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class hrf implements krf {
    public final krf[] a;

    public hrf(krf... krfVarArr) {
        this.a = krfVarArr;
    }

    @Override // krf
    public final zrf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            krf krfVar = this.a[i];
            if (krfVar.zzc(cls)) {
                return krfVar.zzb(cls);
            }
        }
        rkc.e("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // krf
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
