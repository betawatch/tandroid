// default package

/* loaded from: classes.dex */
public final class v1e implements n3e {
    public n3e[] a;

    @Override // n3e
    public final boolean zza(Class cls) {
        for (n3e n3eVar : this.a) {
            if (n3eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // n3e
    public final d7e zzb(Class cls) {
        for (n3e n3eVar : this.a) {
            if (n3eVar.zza(cls)) {
                return n3eVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
