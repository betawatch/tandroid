// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class irf implements lrf {
    public final lrf[] a;

    public irf(lrf... lrfVarArr) {
        this.a = lrfVarArr;
    }

    @Override // lrf
    public final asf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            lrf lrfVar = this.a[i];
            if (lrfVar.zzc(cls)) {
                return lrfVar.zzb(cls);
            }
        }
        rkc.e("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // lrf
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
