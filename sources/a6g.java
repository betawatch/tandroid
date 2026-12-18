// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class a6g implements d6g {
    public final d6g[] a;

    public a6g(d6g... d6gVarArr) {
        this.a = d6gVarArr;
    }

    @Override // d6g
    public final s6g zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            d6g d6gVar = this.a[i];
            if (d6gVar.zzc(cls)) {
                return d6gVar.zzb(cls);
            }
        }
        nhc.i("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // d6g
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
