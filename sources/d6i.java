// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class d6i implements m7i {
    public m7i[] a;

    @Override // m7i
    public final boolean zza(Class cls) {
        for (m7i m7iVar : this.a) {
            if (m7iVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // m7i
    public final bai zzb(Class cls) {
        for (m7i m7iVar : this.a) {
            if (m7iVar.zza(cls)) {
                return m7iVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
