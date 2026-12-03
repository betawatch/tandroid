// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class jjf extends cqf {
    private static final jjf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        jjf jjfVar = new jjf();
        zzb = jjfVar;
        cqf.e(jjf.class, jjfVar);
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new zrf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", lj5.s, "zzf", "zzg", jqf.F});
        }
        if (i2 == 3) {
            return new jjf();
        }
        if (i2 == 4) {
            return new cke(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = cqfVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
