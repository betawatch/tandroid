// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
