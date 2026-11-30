// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fpf implements ipf {
    public final ipf[] a;

    public fpf(ipf... ipfVarArr) {
        this.a = ipfVarArr;
    }

    @Override // ipf
    public final xpf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            ipf ipfVar = this.a[i];
            if (ipfVar.zzc(cls)) {
                return ipfVar.zzb(cls);
            }
        }
        fhc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // ipf
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
