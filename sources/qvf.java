// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qvf implements tvf {
    public final tvf[] a;

    public qvf(tvf... tvfVarArr) {
        this.a = tvfVarArr;
    }

    @Override // tvf
    public final iwf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            tvf tvfVar = this.a[i];
            if (tvfVar.zzc(cls)) {
                return tvfVar.zzb(cls);
            }
        }
        nfc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // tvf
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
