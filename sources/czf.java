// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
        xhc.g("No factory is available for message type: ".concat(cls.getName()));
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
