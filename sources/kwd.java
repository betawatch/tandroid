// default package

/* loaded from: classes.dex */
public final class kwd implements cyd {
    public cyd[] a;

    @Override // cyd
    public final boolean zza(Class cls) {
        for (cyd cydVar : this.a) {
            if (cydVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // cyd
    public final s1e zzb(Class cls) {
        for (cyd cydVar : this.a) {
            if (cydVar.zza(cls)) {
                return cydVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
