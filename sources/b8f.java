// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class b8f implements k9f {
    public k9f[] a;

    @Override // k9f
    public final boolean zza(Class cls) {
        for (k9f k9fVar : this.a) {
            if (k9fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // k9f
    public final ybf zzb(Class cls) {
        for (k9f k9fVar : this.a) {
            if (k9fVar.zza(cls)) {
                return k9fVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
