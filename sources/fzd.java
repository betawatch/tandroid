// default package

/* loaded from: classes.dex */
public final class fzd implements x0e {
    public x0e[] a;

    @Override // x0e
    public final boolean zza(Class cls) {
        for (x0e x0eVar : this.a) {
            if (x0eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // x0e
    public final o4e zzb(Class cls) {
        for (x0e x0eVar : this.a) {
            if (x0eVar.zza(cls)) {
                return x0eVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
