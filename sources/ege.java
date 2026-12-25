// default package

/* loaded from: classes.dex */
public final class ege implements whe {
    public whe[] a;

    @Override // whe
    public final boolean zza(Class cls) {
        for (whe wheVar : this.a) {
            if (wheVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // whe
    public final nle zzb(Class cls) {
        for (whe wheVar : this.a) {
            if (wheVar.zza(cls)) {
                return wheVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
