// default package

/* loaded from: classes.dex */
public final class e4e implements w5e {
    public w5e[] a;

    @Override // w5e
    public final boolean zza(Class cls) {
        for (w5e w5eVar : this.a) {
            if (w5eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // w5e
    public final m9e zzb(Class cls) {
        for (w5e w5eVar : this.a) {
            if (w5eVar.zza(cls)) {
                return w5eVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
