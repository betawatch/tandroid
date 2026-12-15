// default package

/* loaded from: classes.dex */
public final class o4e implements g6e {
    public g6e[] a;

    @Override // g6e
    public final boolean zza(Class cls) {
        for (g6e g6eVar : this.a) {
            if (g6eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // g6e
    public final w9e zzb(Class cls) {
        for (g6e g6eVar : this.a) {
            if (g6eVar.zza(cls)) {
                return g6eVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
