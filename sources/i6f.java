// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class i6f implements r7f {
    public r7f[] a;

    @Override // r7f
    public final boolean zza(Class cls) {
        for (r7f r7fVar : this.a) {
            if (r7fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // r7f
    public final faf zzb(Class cls) {
        for (r7f r7fVar : this.a) {
            if (r7fVar.zza(cls)) {
                return r7fVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
