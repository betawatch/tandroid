// default package

/* loaded from: classes.dex */
public final class q4e implements i6e {
    public i6e[] a;

    @Override // i6e
    public final boolean zza(Class cls) {
        for (i6e i6eVar : this.a) {
            if (i6eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // i6e
    public final y9e zzb(Class cls) {
        for (i6e i6eVar : this.a) {
            if (i6eVar.zza(cls)) {
                return i6eVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
