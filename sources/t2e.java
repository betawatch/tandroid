// default package

/* loaded from: classes.dex */
public final class t2e implements l4e {
    public l4e[] a;

    @Override // l4e
    public final boolean zza(Class cls) {
        for (l4e l4eVar : this.a) {
            if (l4eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // l4e
    public final b8e zzb(Class cls) {
        for (l4e l4eVar : this.a) {
            if (l4eVar.zza(cls)) {
                return l4eVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
