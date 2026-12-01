// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hqf implements kqf {
    public final kqf[] a;

    public hqf(kqf... kqfVarArr) {
        this.a = kqfVarArr;
    }

    @Override // kqf
    public final zqf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            kqf kqfVar = this.a[i];
            if (kqfVar.zzc(cls)) {
                return kqfVar.zzb(cls);
            }
        }
        kic.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // kqf
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
