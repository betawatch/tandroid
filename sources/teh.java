// default package

import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class teh extends w0i {
    private static final teh zzl;
    private static volatile m9i zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private u2i zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private u2i zzk;

    static {
        teh tehVar = new teh();
        zzl = tehVar;
        w0i.g(teh.class, tehVar);
    }

    public teh() {
        dai daiVar = dai.d;
        this.zzf = daiVar;
        this.zzh = "";
        this.zzk = daiVar;
    }

    public static seh m() {
        return (seh) ((s0i) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m9i] */
    @Override // w0i
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new teh();
            case 2:
                return new seh(zzl);
            case 3:
                return new bai(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", ngh.c, "zzh", "zzi", "zzj", "zzk", hfh.class});
            case 4:
                return zzl;
            case 5:
                m9i m9iVar2 = zzm;
                if (m9iVar2 != null) {
                    return m9iVar2;
                }
                synchronized (teh.class) {
                    m9i m9iVar3 = zzm;
                    m9iVar = m9iVar3;
                    if (m9iVar3 == null) {
                        ?? r0iVar = new r0i();
                        zzm = r0iVar;
                        m9iVar = r0iVar;
                    }
                }
                return m9iVar;
            case 6:
                return (byte) 1;
            default:
                scg.a();
            case 7:
                return null;
        }
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        u2i u2iVar = this.zzk;
        if (!u2iVar.zza()) {
            int size = u2iVar.size();
            this.zzk = u2iVar.zza(size == 0 ? 10 : size << 1);
        }
        zqh.a(list, this.zzk);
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
