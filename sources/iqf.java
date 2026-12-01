// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class iqf implements lqf {
    public final lqf[] a;

    public iqf(lqf... lqfVarArr) {
        this.a = lqfVarArr;
    }

    @Override // lqf
    public final arf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            lqf lqfVar = this.a[i];
            if (lqfVar.zzc(cls)) {
                return lqfVar.zzb(cls);
            }
        }
        nic.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // lqf
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
