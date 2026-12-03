// default package

/* loaded from: classes.dex */
public final class f0e implements x1e {
    public x1e[] a;

    @Override // x1e
    public final boolean zza(Class cls) {
        for (x1e x1eVar : this.a) {
            if (x1eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // x1e
    public final n5e zzb(Class cls) {
        for (x1e x1eVar : this.a) {
            if (x1eVar.zza(cls)) {
                return x1eVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
