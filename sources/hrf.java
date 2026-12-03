// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
        qkc.e("No factory is available for message type: ".concat(cls.getName()));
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
