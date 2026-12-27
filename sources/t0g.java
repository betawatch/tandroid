// default package

/* loaded from: classes.dex */
public final class t0g implements l2g {
    public l2g[] a;

    @Override // l2g
    public final boolean zza(Class cls) {
        for (l2g l2gVar : this.a) {
            if (l2gVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // l2g
    public final c6g zzb(Class cls) {
        for (l2g l2gVar : this.a) {
            if (l2gVar.zza(cls)) {
                return l2gVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
