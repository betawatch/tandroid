// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class l8f implements u9f {
    public u9f[] a;

    @Override // u9f
    public final boolean zza(Class cls) {
        for (u9f u9fVar : this.a) {
            if (u9fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // u9f
    public final icf zzb(Class cls) {
        for (u9f u9fVar : this.a) {
            if (u9fVar.zza(cls)) {
                return u9fVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
