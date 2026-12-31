// default package

/* loaded from: classes.dex */
public final class j2h implements b4h {
    public b4h[] a;

    @Override // b4h
    public final boolean zza(Class cls) {
        for (b4h b4hVar : this.a) {
            if (b4hVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // b4h
    public final r7h zzb(Class cls) {
        for (b4h b4hVar : this.a) {
            if (b4hVar.zza(cls)) {
                return b4hVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
