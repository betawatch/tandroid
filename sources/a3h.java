// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class a3h implements j4h {
    public j4h[] a;

    @Override // j4h
    public final boolean zza(Class cls) {
        for (j4h j4hVar : this.a) {
            if (j4hVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // j4h
    public final x6h zzb(Class cls) {
        for (j4h j4hVar : this.a) {
            if (j4hVar.zza(cls)) {
                return j4hVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
