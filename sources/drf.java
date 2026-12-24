// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class drf extends xxf {
    private static final drf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        drf drfVar = new drf();
        zzb = drfVar;
        xxf.e(drf.class, drfVar);
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", nm5.s, "zzf", "zzg", eyf.F});
        }
        if (i2 == 3) {
            return new drf();
        }
        if (i2 == 4) {
            return new xre(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = xxfVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
