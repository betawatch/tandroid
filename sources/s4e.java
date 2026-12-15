// default package

/* loaded from: classes.dex */
public final class s4e implements k6e {
    public k6e[] a;

    @Override // k6e
    public final boolean zza(Class cls) {
        for (k6e k6eVar : this.a) {
            if (k6eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // k6e
    public final aae zzb(Class cls) {
        for (k6e k6eVar : this.a) {
            if (k6eVar.zza(cls)) {
                return k6eVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
