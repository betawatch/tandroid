// default package

import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qbe extends wxe {
    private static final qbe zzl;
    private static volatile l6f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private tze zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private tze zzk;

    static {
        qbe qbeVar = new qbe();
        zzl = qbeVar;
        wxe.g(qbe.class, qbeVar);
    }

    public qbe() {
        c7f c7fVar = c7f.d;
        this.zzf = c7fVar;
        this.zzh = "";
        this.zzk = c7fVar;
    }

    public static pbe m() {
        return (pbe) ((sxe) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l6f] */
    @Override // wxe
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new qbe();
            case 2:
                return new pbe(zzl);
            case 3:
                return new a7f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", kde.c, "zzh", "zzi", "zzj", "zzk", ece.class});
            case 4:
                return zzl;
            case 5:
                l6f l6fVar2 = zzm;
                if (l6fVar2 != null) {
                    return l6fVar2;
                }
                synchronized (qbe.class) {
                    l6f l6fVar3 = zzm;
                    l6fVar = l6fVar3;
                    if (l6fVar3 == null) {
                        ?? rxeVar = new rxe();
                        zzm = rxeVar;
                        l6fVar = rxeVar;
                    }
                }
                return l6fVar;
            case 6:
                return (byte) 1;
            default:
                s5d.b();
            case 7:
                return null;
        }
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        tze tzeVar = this.zzk;
        if (!tzeVar.zza()) {
            int size = tzeVar.size();
            this.zzk = tzeVar.zza(size == 0 ? 10 : size << 1);
        }
        yne.a(list, this.zzk);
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
