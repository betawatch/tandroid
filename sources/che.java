// default package

import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class che extends h3f {
    private static final che zzl;
    private static volatile xbf zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private e5f zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private e5f zzk;

    static {
        che cheVar = new che();
        zzl = cheVar;
        h3f.g(che.class, cheVar);
    }

    public che() {
        ocf ocfVar = ocf.d;
        this.zzf = ocfVar;
        this.zzh = "";
        this.zzk = ocfVar;
    }

    public static bhe m() {
        return (bhe) ((d3f) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, xbf] */
    @Override // h3f
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new che();
            case 2:
                return new bhe(zzl);
            case 3:
                return new mcf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", wie.c, "zzh", "zzi", "zzj", "zzk", qhe.class});
            case 4:
                return zzl;
            case 5:
                xbf xbfVar2 = zzm;
                if (xbfVar2 != null) {
                    return xbfVar2;
                }
                synchronized (che.class) {
                    xbf xbfVar3 = zzm;
                    xbfVar = xbfVar3;
                    if (xbfVar3 == null) {
                        ?? c3fVar = new c3f();
                        zzm = c3fVar;
                        xbfVar = c3fVar;
                    }
                }
                return xbfVar;
            case 6:
                return (byte) 1;
            default:
                bbd.b();
            case 7:
                return null;
        }
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        e5f e5fVar = this.zzk;
        if (!e5fVar.zza()) {
            int size = e5fVar.size();
            this.zzk = e5fVar.zza(size == 0 ? 10 : size << 1);
        }
        kte.a(list, this.zzk);
    }

    public final void l(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void n(long j) {
        this.zzc |= 32;
        this.zzj = j;
    }
}
