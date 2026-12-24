// default package

/* loaded from: classes.dex */
public final class nhe implements fje {
    public fje[] a;

    @Override // fje
    public final boolean zza(Class cls) {
        for (fje fjeVar : this.a) {
            if (fjeVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // fje
    public final vme zzb(Class cls) {
        for (fje fjeVar : this.a) {
            if (fjeVar.zza(cls)) {
                return fjeVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
