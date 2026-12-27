// default package

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ddg extends hzg {
    private static final ddg zzl;
    private static volatile x7h zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private e1h zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private e1h zzk;

    static {
        ddg ddgVar = new ddg();
        zzl = ddgVar;
        hzg.g(ddg.class, ddgVar);
    }

    public ddg() {
        o8h o8hVar = o8h.d;
        this.zzf = o8hVar;
        this.zzh = "";
        this.zzk = o8hVar;
    }

    public static cdg m() {
        return (cdg) ((dzg) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, x7h] */
    @Override // hzg
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new ddg();
            case 2:
                return new cdg(zzl);
            case 3:
                return new m8h(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", xeg.c, "zzh", "zzi", "zzj", "zzk", rdg.class});
            case 4:
                return zzl;
            case 5:
                x7h x7hVar2 = zzm;
                if (x7hVar2 != null) {
                    return x7hVar2;
                }
                synchronized (ddg.class) {
                    x7h x7hVar3 = zzm;
                    x7hVar = x7hVar3;
                    if (x7hVar3 == null) {
                        ?? czgVar = new czg();
                        zzm = czgVar;
                        x7hVar = czgVar;
                    }
                }
                return x7hVar;
            case 6:
                return (byte) 1;
            default:
                yaf.a();
            case 7:
                return null;
        }
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        e1h e1hVar = this.zzk;
        if (!e1hVar.zza()) {
            int size = e1hVar.size();
            this.zzk = e1hVar.zza(size == 0 ? 10 : size << 1);
        }
        kpg.a(list, this.zzk);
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
