// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ble extends p6f {
    private static final ble zzi;
    private static volatile fff zzj;
    private int zzc;
    private ike zzd;
    private wke zze;
    private ske zzf;
    private int zzg;
    private boolean zzh;

    static {
        ble bleVar = new ble();
        zzi = bleVar;
        p6f.g(ble.class, bleVar);
    }

    public static ale k() {
        return (ale) ((l6f) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [fff, java.lang.Object] */
    @Override // p6f
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new ble();
            case 2:
                return new ale(zzi);
            case 3:
                return new uff(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                fff fffVar2 = zzj;
                if (fffVar2 != null) {
                    return fffVar2;
                }
                synchronized (ble.class) {
                    fff fffVar3 = zzj;
                    fffVar = fffVar3;
                    if (fffVar3 == null) {
                        ?? k6fVar = new k6f();
                        zzj = k6fVar;
                        fffVar = k6fVar;
                    }
                }
                return fffVar;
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
