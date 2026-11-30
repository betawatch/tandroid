// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class oae extends uwe {
    private static final oae zzl;
    private static volatile j5f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private rye zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private rye zzk;

    static {
        oae oaeVar = new oae();
        zzl = oaeVar;
        uwe.g(oae.class, oaeVar);
    }

    public oae() {
        a6f a6fVar = a6f.d;
        this.zzf = a6fVar;
        this.zzh = "";
        this.zzk = a6fVar;
    }

    public static nae m() {
        return (nae) ((qwe) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [j5f, java.lang.Object] */
    @Override // uwe
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new oae();
            case 2:
                return new nae(zzl);
            case 3:
                return new y5f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", ice.c, "zzh", "zzi", "zzj", "zzk", cbe.class});
            case 4:
                return zzl;
            case 5:
                j5f j5fVar2 = zzm;
                if (j5fVar2 != null) {
                    return j5fVar2;
                }
                synchronized (oae.class) {
                    j5f j5fVar3 = zzm;
                    j5fVar = j5fVar3;
                    if (j5fVar3 == null) {
                        ?? pweVar = new pwe();
                        zzm = pweVar;
                        j5fVar = pweVar;
                    }
                }
                return j5fVar;
            case 6:
                return (byte) 1;
            default:
                p4d.b();
            case 7:
                return null;
        }
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        rye ryeVar = this.zzk;
        if (!ryeVar.zza()) {
            int size = ryeVar.size();
            this.zzk = ryeVar.zza(size == 0 ? 10 : size << 1);
        }
        wme.a(list, this.zzk);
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
