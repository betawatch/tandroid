// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pyh implements yzh {
    public yzh[] a;

    @Override // yzh
    public final boolean zza(Class cls) {
        for (yzh yzhVar : this.a) {
            if (yzhVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // yzh
    public final n2i zzb(Class cls) {
        for (yzh yzhVar : this.a) {
            if (yzhVar.zza(cls)) {
                return yzhVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
