// default package

/* loaded from: classes.dex */
public final class a2e implements s3e {
    public s3e[] a;

    @Override // s3e
    public final boolean zza(Class cls) {
        for (s3e s3eVar : this.a) {
            if (s3eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // s3e
    public final i7e zzb(Class cls) {
        for (s3e s3eVar : this.a) {
            if (s3eVar.zza(cls)) {
                return s3eVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
