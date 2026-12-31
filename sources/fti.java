// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fti implements iti {
    public final iti[] a;

    public fti(iti... itiVarArr) {
        this.a = itiVarArr;
    }

    @Override // iti
    public final xti zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            iti itiVar = this.a[i];
            if (itiVar.zzc(cls)) {
                return itiVar.zzb(cls);
            }
        }
        w7g.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // iti
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
