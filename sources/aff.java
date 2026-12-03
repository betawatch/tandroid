// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class aff extends cqf {
    private static final aff zzb;
    private int zzd;
    private int zze;

    static {
        aff affVar = new aff();
        zzb = affVar;
        cqf.e(aff.class, affVar);
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zrf(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", jqf.r});
        }
        if (i2 == 3) {
            return new aff();
        }
        if (i2 == 4) {
            return new cke(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
