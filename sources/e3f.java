// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class e3f implements m4f {
    public m4f[] a;

    @Override // m4f
    public final boolean zza(Class cls) {
        for (m4f m4fVar : this.a) {
            if (m4fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // m4f
    public final a7f zzb(Class cls) {
        for (m4f m4fVar : this.a) {
            if (m4fVar.zza(cls)) {
                return m4fVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
