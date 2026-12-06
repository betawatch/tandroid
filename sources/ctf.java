// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ctf implements ftf {
    public final ftf[] a;

    public ctf(ftf... ftfVarArr) {
        this.a = ftfVarArr;
    }

    @Override // ftf
    public final utf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            ftf ftfVar = this.a[i];
            if (ftfVar.zzc(cls)) {
                return ftfVar.zzb(cls);
            }
        }
        lec.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // ftf
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
