// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jlf implements smf {
    public smf[] a;

    @Override // smf
    public final boolean zza(Class cls) {
        for (smf smfVar : this.a) {
            if (smfVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // smf
    public final fpf zzb(Class cls) {
        for (smf smfVar : this.a) {
            if (smfVar.zza(cls)) {
                return smfVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
