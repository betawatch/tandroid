// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class n8f implements w9f {
    public w9f[] a;

    @Override // w9f
    public final boolean zza(Class cls) {
        for (w9f w9fVar : this.a) {
            if (w9fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // w9f
    public final kcf zzb(Class cls) {
        for (w9f w9fVar : this.a) {
            if (w9fVar.zza(cls)) {
                return w9fVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
