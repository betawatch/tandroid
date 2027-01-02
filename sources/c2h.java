// default package

/* loaded from: classes.dex */
public final class c2h implements u3h {
    public u3h[] a;

    @Override // u3h
    public final boolean zza(Class cls) {
        for (u3h u3hVar : this.a) {
            if (u3hVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // u3h
    public final k7h zzb(Class cls) {
        for (u3h u3hVar : this.a) {
            if (u3hVar.zza(cls)) {
                return u3hVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
