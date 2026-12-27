// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class trh implements wrh {
    public final wrh[] a;

    public trh(wrh... wrhVarArr) {
        this.a = wrhVarArr;
    }

    @Override // wrh
    public final lsh zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            wrh wrhVar = this.a[i];
            if (wrhVar.zzc(cls)) {
                return wrhVar.zzb(cls);
            }
        }
        y5f.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // wrh
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
