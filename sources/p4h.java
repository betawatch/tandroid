// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class p4h implements y5h {
    public y5h[] a;

    @Override // y5h
    public final boolean zza(Class cls) {
        for (y5h y5hVar : this.a) {
            if (y5hVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // y5h
    public final m8h zzb(Class cls) {
        for (y5h y5hVar : this.a) {
            if (y5hVar.zza(cls)) {
                return y5hVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
