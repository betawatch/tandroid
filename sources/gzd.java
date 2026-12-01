// default package

/* loaded from: classes.dex */
public final class gzd implements y0e {
    public y0e[] a;

    @Override // y0e
    public final boolean zza(Class cls) {
        for (y0e y0eVar : this.a) {
            if (y0eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // y0e
    public final p4e zzb(Class cls) {
        for (y0e y0eVar : this.a) {
            if (y0eVar.zza(cls)) {
                return y0eVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
