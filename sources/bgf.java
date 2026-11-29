// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bgf extends umf {
    private static final bgf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        bgf bgfVar = new bgf();
        zzb = bgfVar;
        umf.e(bgf.class, bgfVar);
    }

    @Override // umf
    public final Object h(int i, umf umfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new rof(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", jh5.s, "zzf", "zzg", bnf.F});
        }
        if (i2 == 3) {
            return new bgf();
        }
        if (i2 == 4) {
            return new vge(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = umfVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
