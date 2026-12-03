// default package

import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class qce extends vye {
    private static final qce zzl;
    private static volatile l7f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private s0f zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private s0f zzk;

    static {
        qce qceVar = new qce();
        zzl = qceVar;
        vye.g(qce.class, qceVar);
    }

    public qce() {
        c8f c8fVar = c8f.d;
        this.zzf = c8fVar;
        this.zzh = "";
        this.zzk = c8fVar;
    }

    public static pce m() {
        return (pce) ((rye) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l7f] */
    @Override // vye
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new qce();
            case 2:
                return new pce(zzl);
            case 3:
                return new a8f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", kee.c, "zzh", "zzi", "zzj", "zzk", ede.class});
            case 4:
                return zzl;
            case 5:
                l7f l7fVar2 = zzm;
                if (l7fVar2 != null) {
                    return l7fVar2;
                }
                synchronized (qce.class) {
                    l7f l7fVar3 = zzm;
                    l7fVar = l7fVar3;
                    if (l7fVar3 == null) {
                        ?? qyeVar = new qye();
                        zzm = qyeVar;
                        l7fVar = qyeVar;
                    }
                }
                return l7fVar;
            case 6:
                return (byte) 1;
            default:
                h7d.b();
            case 7:
                return null;
        }
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        s0f s0fVar = this.zzk;
        if (!s0fVar.zza()) {
            int size = s0fVar.size();
            this.zzk = s0fVar.zza(size == 0 ? 10 : size << 1);
        }
        yoe.a(list, this.zzk);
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
