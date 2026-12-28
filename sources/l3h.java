// default package

import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class l3h extends oph {
    private static final l3h zzl;
    private static volatile eyh zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private mrh zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private mrh zzk;

    static {
        l3h l3hVar = new l3h();
        zzl = l3hVar;
        oph.g(l3h.class, l3hVar);
    }

    public l3h() {
        wyh wyhVar = wyh.d;
        this.zzf = wyhVar;
        this.zzh = "";
        this.zzk = wyhVar;
    }

    public static k3h m() {
        return (k3h) ((kph) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [eyh, java.lang.Object] */
    @Override // oph
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new l3h();
            case 2:
                return new k3h(zzl);
            case 3:
                return new tyh(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", f5h.c, "zzh", "zzi", "zzj", "zzk", z3h.class});
            case 4:
                return zzl;
            case 5:
                eyh eyhVar2 = zzm;
                if (eyhVar2 != null) {
                    return eyhVar2;
                }
                synchronized (l3h.class) {
                    eyh eyhVar3 = zzm;
                    eyhVar = eyhVar3;
                    if (eyhVar3 == null) {
                        ?? jphVar = new jph();
                        zzm = jphVar;
                        eyhVar = jphVar;
                    }
                }
                return eyhVar;
            case 6:
                return (byte) 1;
            default:
                i1g.a();
            case 7:
                return null;
        }
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        mrh mrhVar = this.zzk;
        if (!mrhVar.zza()) {
            int size = mrhVar.size();
            this.zzk = mrhVar.zza(size == 0 ? 10 : size << 1);
        }
        rfh.a(list, this.zzk);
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
