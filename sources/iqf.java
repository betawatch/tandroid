// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
