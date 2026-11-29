// default package

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class i9e extends nve {
    private static final i9e zzl;
    private static volatile d4f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private kxe zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private kxe zzk;

    static {
        i9e i9eVar = new i9e();
        zzl = i9eVar;
        nve.g(i9e.class, i9eVar);
    }

    public i9e() {
        u4f u4fVar = u4f.d;
        this.zzf = u4fVar;
        this.zzh = "";
        this.zzk = u4fVar;
    }

    public static h9e m() {
        return (h9e) ((jve) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [d4f, java.lang.Object] */
    @Override // nve
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new i9e();
            case 2:
                return new h9e(zzl);
            case 3:
                return new s4f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", cbe.c, "zzh", "zzi", "zzj", "zzk", w9e.class});
            case 4:
                return zzl;
            case 5:
                d4f d4fVar2 = zzm;
                if (d4fVar2 != null) {
                    return d4fVar2;
                }
                synchronized (i9e.class) {
                    d4f d4fVar3 = zzm;
                    d4fVar = d4fVar3;
                    if (d4fVar3 == null) {
                        ?? iveVar = new ive();
                        zzm = iveVar;
                        d4fVar = iveVar;
                    }
                }
                return d4fVar;
            case 6:
                return (byte) 1;
            default:
                w3d.b();
            case 7:
                return null;
        }
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        kxe kxeVar = this.zzk;
        if (!kxeVar.zza()) {
            int size = kxeVar.size();
            this.zzk = kxeVar.zza(size == 0 ? 10 : size << 1);
        }
        qle.a(list, this.zzk);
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
