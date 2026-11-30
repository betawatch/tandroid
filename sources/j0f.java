// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class j0f implements r1f {
    public r1f[] a;

    @Override // r1f
    public final boolean zza(Class cls) {
        for (r1f r1fVar : this.a) {
            if (r1fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // r1f
    public final g4f zzb(Class cls) {
        for (r1f r1fVar : this.a) {
            if (r1fVar.zza(cls)) {
                return r1fVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
