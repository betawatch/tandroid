// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
