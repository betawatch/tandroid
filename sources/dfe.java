// default package

import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dfe extends j1f {
    private static final dfe zzl;
    private static volatile z9f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private g3f zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private g3f zzk;

    static {
        dfe dfeVar = new dfe();
        zzl = dfeVar;
        j1f.g(dfe.class, dfeVar);
    }

    public dfe() {
        qaf qafVar = qaf.d;
        this.zzf = qafVar;
        this.zzh = "";
        this.zzk = qafVar;
    }

    public static cfe m() {
        return (cfe) ((f1f) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, z9f] */
    @Override // j1f
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new dfe();
            case 2:
                return new cfe(zzl);
            case 3:
                return new oaf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", xge.c, "zzh", "zzi", "zzj", "zzk", rfe.class});
            case 4:
                return zzl;
            case 5:
                z9f z9fVar2 = zzm;
                if (z9fVar2 != null) {
                    return z9fVar2;
                }
                synchronized (dfe.class) {
                    z9f z9fVar3 = zzm;
                    z9fVar = z9fVar3;
                    if (z9fVar3 == null) {
                        ?? e1fVar = new e1f();
                        zzm = e1fVar;
                        z9fVar = e1fVar;
                    }
                }
                return z9fVar;
            case 6:
                return (byte) 1;
            default:
                c9d.b();
            case 7:
                return null;
        }
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        g3f g3fVar = this.zzk;
        if (!g3fVar.zza()) {
            int size = g3fVar.size();
            this.zzk = g3fVar.zza(size == 0 ? 10 : size << 1);
        }
        lre.a(list, this.zzk);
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
