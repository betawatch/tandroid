// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
