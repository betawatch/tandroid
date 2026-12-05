// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class t5f implements b7f {
    public b7f[] a;

    @Override // b7f
    public final boolean zza(Class cls) {
        for (b7f b7fVar : this.a) {
            if (b7fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // b7f
    public final p9f zzb(Class cls) {
        for (b7f b7fVar : this.a) {
            if (b7fVar.zza(cls)) {
                return b7fVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
