// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class p8f implements y9f {
    public y9f[] a;

    @Override // y9f
    public final boolean zza(Class cls) {
        for (y9f y9fVar : this.a) {
            if (y9fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // y9f
    public final mcf zzb(Class cls) {
        for (y9f y9fVar : this.a) {
            if (y9fVar.zza(cls)) {
                return y9fVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
