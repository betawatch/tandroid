// default package

import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ire extends odf {
    private static final ire zzl;
    private static volatile dmf zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private lff zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private lff zzk;

    static {
        ire ireVar = new ire();
        zzl = ireVar;
        odf.g(ire.class, ireVar);
    }

    public ire() {
        umf umfVar = umf.d;
        this.zzf = umfVar;
        this.zzh = "";
        this.zzk = umfVar;
    }

    public static hre m() {
        return (hre) ((kdf) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [dmf, java.lang.Object] */
    @Override // odf
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new ire();
            case 2:
                return new hre(zzl);
            case 3:
                return new smf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", cte.c, "zzh", "zzi", "zzj", "zzk", wre.class});
            case 4:
                return zzl;
            case 5:
                dmf dmfVar2 = zzm;
                if (dmfVar2 != null) {
                    return dmfVar2;
                }
                synchronized (ire.class) {
                    dmf dmfVar3 = zzm;
                    dmfVar = dmfVar3;
                    if (dmfVar3 == null) {
                        ?? jdfVar = new jdf();
                        zzm = jdfVar;
                        dmfVar = jdfVar;
                    }
                }
                return dmfVar;
            case 6:
                return (byte) 1;
            default:
                hpd.a();
            case 7:
                return null;
        }
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        lff lffVar = this.zzk;
        if (!lffVar.zza()) {
            int size = lffVar.size();
            this.zzk = lffVar.zza(size == 0 ? 10 : size << 1);
        }
        r3f.a(list, this.zzk);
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
