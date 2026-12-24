// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ble extends q6f {
    private static final ble zzi;
    private static volatile gff zzj;
    private int zzc;
    private ike zzd;
    private wke zze;
    private ske zzf;
    private int zzg;
    private boolean zzh;

    static {
        ble bleVar = new ble();
        zzi = bleVar;
        q6f.g(ble.class, bleVar);
    }

    public static ale k() {
        return (ale) ((m6f) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [gff, java.lang.Object] */
    @Override // q6f
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new ble();
            case 2:
                return new ale(zzi);
            case 3:
                return new vff(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                gff gffVar2 = zzj;
                if (gffVar2 != null) {
                    return gffVar2;
                }
                synchronized (ble.class) {
                    gff gffVar3 = zzj;
                    gffVar = gffVar3;
                    if (gffVar3 == null) {
                        ?? l6fVar = new l6f();
                        zzj = l6fVar;
                        gffVar = l6fVar;
                    }
                }
                return gffVar;
            case 6:
                return (byte) 1;
            default:
                hed.b();
            case 7:
                return null;
        }
    }

    public final void j(ske skeVar) {
        this.zzf = skeVar;
        this.zzc |= 4;
    }
}
