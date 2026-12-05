// default package

import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fee extends l0f {
    private static final fee zzl;
    private static volatile a9f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private i2f zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private i2f zzk;

    static {
        fee feeVar = new fee();
        zzl = feeVar;
        l0f.g(fee.class, feeVar);
    }

    public fee() {
        r9f r9fVar = r9f.d;
        this.zzf = r9fVar;
        this.zzh = "";
        this.zzk = r9fVar;
    }

    public static eee m() {
        return (eee) ((h0f) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [a9f, java.lang.Object] */
    @Override // l0f
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new fee();
            case 2:
                return new eee(zzl);
            case 3:
                return new p9f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", zfe.c, "zzh", "zzi", "zzj", "zzk", tee.class});
            case 4:
                return zzl;
            case 5:
                a9f a9fVar2 = zzm;
                if (a9fVar2 != null) {
                    return a9fVar2;
                }
                synchronized (fee.class) {
                    a9f a9fVar3 = zzm;
                    a9fVar = a9fVar3;
                    if (a9fVar3 == null) {
                        ?? g0fVar = new g0f();
                        zzm = g0fVar;
                        a9fVar = g0fVar;
                    }
                }
                return a9fVar;
            case 6:
                return (byte) 1;
            default:
                b8d.b();
            case 7:
                return null;
        }
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        i2f i2fVar = this.zzk;
        if (!i2fVar.zza()) {
            int size = i2fVar.size();
            this.zzk = i2fVar.zza(size == 0 ? 10 : size << 1);
        }
        nqe.a(list, this.zzk);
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
