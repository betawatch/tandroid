// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class m8g implements p8g {
    public final p8g[] a;

    public m8g(p8g... p8gVarArr) {
        this.a = p8gVarArr;
    }

    @Override // p8g
    public final e9g zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            p8g p8gVar = this.a[i];
            if (p8gVar.zzc(cls)) {
                return p8gVar.zzb(cls);
            }
        }
        yid.d("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // p8g
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
