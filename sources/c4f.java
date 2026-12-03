// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class c4f implements k5f {
    public k5f[] a;

    @Override // k5f
    public final boolean zza(Class cls) {
        for (k5f k5fVar : this.a) {
            if (k5fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // k5f
    public final z7f zzb(Class cls) {
        for (k5f k5fVar : this.a) {
            if (k5fVar.zza(cls)) {
                return k5fVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
