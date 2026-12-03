// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class irf implements lrf {
    public final lrf[] a;

    public irf(lrf... lrfVarArr) {
        this.a = lrfVarArr;
    }

    @Override // lrf
    public final asf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            lrf lrfVar = this.a[i];
            if (lrfVar.zzc(cls)) {
                return lrfVar.zzb(cls);
            }
        }
        rkc.e("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // lrf
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
