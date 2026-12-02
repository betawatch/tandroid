// default package

/* loaded from: classes.dex */
public final class g0e implements y1e {
    public y1e[] a;

    @Override // y1e
    public final boolean zza(Class cls) {
        for (y1e y1eVar : this.a) {
            if (y1eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // y1e
    public final o5e zzb(Class cls) {
        for (y1e y1eVar : this.a) {
            if (y1eVar.zza(cls)) {
                return y1eVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
