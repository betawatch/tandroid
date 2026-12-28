// default package

/* loaded from: classes.dex */
public final class arg implements ssg {
    public ssg[] a;

    @Override // ssg
    public final boolean zza(Class cls) {
        for (ssg ssgVar : this.a) {
            if (ssgVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // ssg
    public final jwg zzb(Class cls) {
        for (ssg ssgVar : this.a) {
            if (ssgVar.zza(cls)) {
                return ssgVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
