// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class d7g implements g7g {
    public final g7g[] a;

    public d7g(g7g... g7gVarArr) {
        this.a = g7gVarArr;
    }

    @Override // g7g
    public final v7g zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            g7g g7gVar = this.a[i];
            if (g7gVar.zzc(cls)) {
                return g7gVar.zzb(cls);
            }
        }
        bid.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // g7g
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
