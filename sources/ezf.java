// default package

/* loaded from: classes.dex */
public final class ezf implements w0g {
    public w0g[] a;

    @Override // w0g
    public final boolean zza(Class cls) {
        for (w0g w0gVar : this.a) {
            if (w0gVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // w0g
    public final n4g zzb(Class cls) {
        for (w0g w0gVar : this.a) {
            if (w0gVar.zza(cls)) {
                return w0gVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
