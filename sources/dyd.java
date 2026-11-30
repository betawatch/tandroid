// default package

/* loaded from: classes.dex */
public final class dyd implements vzd {
    public vzd[] a;

    @Override // vzd
    public final boolean zza(Class cls) {
        for (vzd vzdVar : this.a) {
            if (vzdVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // vzd
    public final l3e zzb(Class cls) {
        for (vzd vzdVar : this.a) {
            if (vzdVar.zza(cls)) {
                return vzdVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
