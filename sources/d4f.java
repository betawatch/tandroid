// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class d4f implements l5f {
    public l5f[] a;

    @Override // l5f
    public final boolean zza(Class cls) {
        for (l5f l5fVar : this.a) {
            if (l5fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // l5f
    public final a8f zzb(Class cls) {
        for (l5f l5fVar : this.a) {
            if (l5fVar.zza(cls)) {
                return l5fVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
