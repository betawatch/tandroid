// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class r6f implements a8f {
    public a8f[] a;

    @Override // a8f
    public final boolean zza(Class cls) {
        for (a8f a8fVar : this.a) {
            if (a8fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // a8f
    public final oaf zzb(Class cls) {
        for (a8f a8fVar : this.a) {
            if (a8fVar.zza(cls)) {
                return a8fVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
