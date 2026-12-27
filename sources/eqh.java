// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class eqh implements hqh {
    public final hqh[] a;

    public eqh(hqh... hqhVarArr) {
        this.a = hqhVarArr;
    }

    @Override // hqh
    public final wqh zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            hqh hqhVar = this.a[i];
            if (hqhVar.zzc(cls)) {
                return hqhVar.zzb(cls);
            }
        }
        j4f.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // hqh
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
