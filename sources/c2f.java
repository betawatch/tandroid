// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class c2f implements k3f {
    public k3f[] a;

    @Override // k3f
    public final boolean zza(Class cls) {
        for (k3f k3fVar : this.a) {
            if (k3fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // k3f
    public final y5f zzb(Class cls) {
        for (k3f k3fVar : this.a) {
            if (k3fVar.zza(cls)) {
                return k3fVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
