// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class aii implements dii {
    public final dii[] a;

    public aii(dii... diiVarArr) {
        this.a = diiVarArr;
    }

    @Override // dii
    public final sii zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            dii diiVar = this.a[i];
            if (diiVar.zzc(cls)) {
                return diiVar.zzb(cls);
            }
        }
        qwf.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // dii
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
