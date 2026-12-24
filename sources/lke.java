// default package

import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class lke extends p6f {
    private static final lke zzl;
    private static volatile fff zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private m8f zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private m8f zzk;

    static {
        lke lkeVar = new lke();
        zzl = lkeVar;
        p6f.g(lke.class, lkeVar);
    }

    public lke() {
        wff wffVar = wff.d;
        this.zzf = wffVar;
        this.zzh = "";
        this.zzk = wffVar;
    }

    public static kke m() {
        return (kke) ((l6f) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [fff, java.lang.Object] */
    @Override // p6f
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new lke();
            case 2:
                return new kke(zzl);
            case 3:
                return new uff(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", fme.c, "zzh", "zzi", "zzj", "zzk", zke.class});
            case 4:
                return zzl;
            case 5:
                fff fffVar2 = zzm;
                if (fffVar2 != null) {
                    return fffVar2;
                }
                synchronized (lke.class) {
                    fff fffVar3 = zzm;
                    fffVar = fffVar3;
                    if (fffVar3 == null) {
                        ?? k6fVar = new k6f();
                        zzm = k6fVar;
                        fffVar = k6fVar;
                    }
                }
                return fffVar;
            case 6:
                return (byte) 1;
            default:
                hed.b();
            case 7:
                return null;
        }
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        m8f m8fVar = this.zzk;
        if (!m8fVar.zza()) {
            int size = m8fVar.size();
            this.zzk = m8fVar.zza(size == 0 ? 10 : size << 1);
        }
        swe.a(list, this.zzk);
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
