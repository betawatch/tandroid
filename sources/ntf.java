// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ntf implements qtf {
    public final qtf[] a;

    public ntf(qtf... qtfVarArr) {
        this.a = qtfVarArr;
    }

    @Override // qtf
    public final fuf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            qtf qtfVar = this.a[i];
            if (qtfVar.zzc(cls)) {
                return qtfVar.zzb(cls);
            }
        }
        odc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // qtf
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
