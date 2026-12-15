// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class svf implements vvf {
    public final vvf[] a;

    public svf(vvf... vvfVarArr) {
        this.a = vvfVarArr;
    }

    @Override // vvf
    public final kwf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            vvf vvfVar = this.a[i];
            if (vvfVar.zzc(cls)) {
                return vvfVar.zzb(cls);
            }
        }
        pfc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // vvf
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
