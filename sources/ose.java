// default package

import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ose extends sef {
    private static final ose zzl;
    private static volatile hnf zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private pgf zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private pgf zzk;

    static {
        ose oseVar = new ose();
        zzl = oseVar;
        sef.g(ose.class, oseVar);
    }

    public ose() {
        ynf ynfVar = ynf.d;
        this.zzf = ynfVar;
        this.zzh = "";
        this.zzk = ynfVar;
    }

    public static nse m() {
        return (nse) ((oef) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [hnf, java.lang.Object] */
    @Override // sef
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new ose();
            case 2:
                return new nse(zzl);
            case 3:
                return new wnf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", iue.c, "zzh", "zzi", "zzj", "zzk", cte.class});
            case 4:
                return zzl;
            case 5:
                hnf hnfVar2 = zzm;
                if (hnfVar2 != null) {
                    return hnfVar2;
                }
                synchronized (ose.class) {
                    hnf hnfVar3 = zzm;
                    hnfVar = hnfVar3;
                    if (hnfVar3 == null) {
                        ?? nefVar = new nef();
                        zzm = nefVar;
                        hnfVar = nefVar;
                    }
                }
                return hnfVar;
            case 6:
                return (byte) 1;
            default:
                pod.b();
            case 7:
                return null;
        }
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        pgf pgfVar = this.zzk;
        if (!pgfVar.zza()) {
            int size = pgfVar.size();
            this.zzk = pgfVar.zza(size == 0 ? 10 : size << 1);
        }
        v4f.a(list, this.zzk);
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
