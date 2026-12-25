// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class akf implements jlf {
    public jlf[] a;

    @Override // jlf
    public final boolean zza(Class cls) {
        for (jlf jlfVar : this.a) {
            if (jlfVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // jlf
    public final wnf zzb(Class cls) {
        for (jlf jlfVar : this.a) {
            if (jlfVar.zza(cls)) {
                return jlfVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
