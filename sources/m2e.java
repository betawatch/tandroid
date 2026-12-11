// default package

/* loaded from: classes.dex */
public final class m2e implements e4e {
    public e4e[] a;

    @Override // e4e
    public final boolean zza(Class cls) {
        for (e4e e4eVar : this.a) {
            if (e4eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // e4e
    public final u7e zzb(Class cls) {
        for (e4e e4eVar : this.a) {
            if (e4eVar.zza(cls)) {
                return e4eVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
