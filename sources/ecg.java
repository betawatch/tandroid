// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ecg extends sxg {
    private static final ecg zzi;
    private static volatile i6h zzj;
    private int zzc;
    private lbg zzd;
    private zbg zze;
    private vbg zzf;
    private int zzg;
    private boolean zzh;

    static {
        ecg ecgVar = new ecg();
        zzi = ecgVar;
        sxg.g(ecg.class, ecgVar);
    }

    public static dcg k() {
        return (dcg) ((oxg) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [i6h, java.lang.Object] */
    @Override // sxg
    public final Object d(int i) {
        i6h i6hVar;
        switch (scg.a[i - 1]) {
            case 1:
                return new ecg();
            case 2:
                return new dcg(zzi);
            case 3:
                return new x6h(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                i6h i6hVar2 = zzj;
                if (i6hVar2 != null) {
                    return i6hVar2;
                }
                synchronized (ecg.class) {
                    i6h i6hVar3 = zzj;
                    i6hVar = i6hVar3;
                    if (i6hVar3 == null) {
                        ?? nxgVar = new nxg();
                        zzj = nxgVar;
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

    public final void j(vbg vbgVar) {
        this.zzf = vbgVar;
        this.zzc |= 4;
    }
}
