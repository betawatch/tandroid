// default package

import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class lke extends q6f {
    private static final lke zzl;
    private static volatile gff zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private n8f zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private n8f zzk;

    static {
        lke lkeVar = new lke();
        zzl = lkeVar;
        q6f.g(lke.class, lkeVar);
    }

    public lke() {
        xff xffVar = xff.d;
        this.zzf = xffVar;
        this.zzh = "";
        this.zzk = xffVar;
    }

    public static kke m() {
        return (kke) ((m6f) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [gff, java.lang.Object] */
    @Override // q6f
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new lke();
            case 2:
                return new kke(zzl);
            case 3:
                return new vff(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", fme.c, "zzh", "zzi", "zzj", "zzk", zke.class});
            case 4:
                return zzl;
            case 5:
                gff gffVar2 = zzm;
                if (gffVar2 != null) {
                    return gffVar2;
                }
                synchronized (lke.class) {
                    gff gffVar3 = zzm;
                    gffVar = gffVar3;
                    if (gffVar3 == null) {
                        ?? l6fVar = new l6f();
                        zzm = l6fVar;
                        gffVar = l6fVar;
                    }
                }
                return gffVar;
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
        n8f n8fVar = this.zzk;
        if (!n8fVar.zza()) {
            int size = n8fVar.size();
            this.zzk = n8fVar.zza(size == 0 ? 10 : size << 1);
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
