// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class obg extends sxg {
    private static final obg zzl;
    private static volatile i6h zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private pzg zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private pzg zzk;

    static {
        obg obgVar = new obg();
        zzl = obgVar;
        sxg.g(obg.class, obgVar);
    }

    public obg() {
        z6h z6hVar = z6h.d;
        this.zzf = z6hVar;
        this.zzh = "";
        this.zzk = z6hVar;
    }

    public static nbg m() {
        return (nbg) ((oxg) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [i6h, java.lang.Object] */
    @Override // sxg
    public final Object d(int i) {
        i6h i6hVar;
        switch (scg.a[i - 1]) {
            case 1:
                return new obg();
            case 2:
                return new nbg(zzl);
            case 3:
                return new x6h(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", idg.c, "zzh", "zzi", "zzj", "zzk", ccg.class});
            case 4:
                return zzl;
            case 5:
                i6h i6hVar2 = zzm;
                if (i6hVar2 != null) {
                    return i6hVar2;
                }
                synchronized (obg.class) {
                    i6h i6hVar3 = zzm;
                    i6hVar = i6hVar3;
                    if (i6hVar3 == null) {
                        ?? nxgVar = new nxg();
                        zzm = nxgVar;
                        i6hVar = nxgVar;
                    }
                }
                return i6hVar;
            case 6:
                return (byte) 1;
            default:
                j9f.a();
            case 7:
                return null;
        }
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        pzg pzgVar = this.zzk;
        if (!pzgVar.zza()) {
            int size = pzgVar.size();
            this.zzk = pzgVar.zza(size == 0 ? 10 : size << 1);
        }
        vng.a(list, this.zzk);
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
