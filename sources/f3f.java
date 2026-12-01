// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class f3f implements n4f {
    public n4f[] a;

    @Override // n4f
    public final boolean zza(Class cls) {
        for (n4f n4fVar : this.a) {
            if (n4fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // n4f
    public final b7f zzb(Class cls) {
        for (n4f n4fVar : this.a) {
            if (n4fVar.zza(cls)) {
                return n4fVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
