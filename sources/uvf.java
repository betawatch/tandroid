// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class uvf implements xvf {
    public final xvf[] a;

    public uvf(xvf... xvfVarArr) {
        this.a = xvfVarArr;
    }

    @Override // xvf
    public final mwf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            xvf xvfVar = this.a[i];
            if (xvfVar.zzc(cls)) {
                return xvfVar.zzb(cls);
            }
        }
        rfc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // xvf
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
