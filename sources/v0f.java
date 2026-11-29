// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class v0f implements d2f {
    public d2f[] a;

    @Override // d2f
    public final boolean zza(Class cls) {
        for (d2f d2fVar : this.a) {
            if (d2fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // d2f
    public final s4f zzb(Class cls) {
        for (d2f d2fVar : this.a) {
            if (d2fVar.zza(cls)) {
                return d2fVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
