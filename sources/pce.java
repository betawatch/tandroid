// default package

import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pce extends uye {
    private static final pce zzl;
    private static volatile k7f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private r0f zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private r0f zzk;

    static {
        pce pceVar = new pce();
        zzl = pceVar;
        uye.g(pce.class, pceVar);
    }

    public pce() {
        b8f b8fVar = b8f.d;
        this.zzf = b8fVar;
        this.zzh = "";
        this.zzk = b8fVar;
    }

    public static oce m() {
        return (oce) ((qye) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, k7f] */
    @Override // uye
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new pce();
            case 2:
                return new oce(zzl);
            case 3:
                return new z7f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", jee.c, "zzh", "zzi", "zzj", "zzk", dde.class});
            case 4:
                return zzl;
            case 5:
                k7f k7fVar2 = zzm;
                if (k7fVar2 != null) {
                    return k7fVar2;
                }
                synchronized (pce.class) {
                    k7f k7fVar3 = zzm;
                    k7fVar = k7fVar3;
                    if (k7fVar3 == null) {
                        ?? pyeVar = new pye();
                        zzm = pyeVar;
                        k7fVar = pyeVar;
                    }
                }
                return k7fVar;
            case 6:
                return (byte) 1;
            default:
                g7d.b();
            case 7:
                return null;
        }
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        r0f r0fVar = this.zzk;
        if (!r0fVar.zza()) {
            int size = r0fVar.size();
            this.zzk = r0fVar.zza(size == 0 ? 10 : size << 1);
        }
        xoe.a(list, this.zzk);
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
