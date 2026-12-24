// default package

/* loaded from: classes.dex */
public final class a8e implements s9e {
    public s9e[] a;

    @Override // s9e
    public final boolean zza(Class cls) {
        for (s9e s9eVar : this.a) {
            if (s9eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // s9e
    public final ide zzb(Class cls) {
        for (s9e s9eVar : this.a) {
            if (s9eVar.zza(cls)) {
                return s9eVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
