// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class czf implements fzf {
    public final fzf[] a;

    public czf(fzf... fzfVarArr) {
        this.a = fzfVarArr;
    }

    @Override // fzf
    public final uzf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            fzf fzfVar = this.a[i];
            if (fzfVar.zzc(cls)) {
                return fzfVar.zzb(cls);
            }
        }
        gic.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // fzf
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
