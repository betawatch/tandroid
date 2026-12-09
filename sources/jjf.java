// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jjf extends qsf {
    private static final jjf zzb;
    private int zzd;
    private String zze = "";
    private long zzf;

    static {
        jjf jjfVar = new jjf();
        zzb = jjfVar;
        qsf.e(jjf.class, jjfVar);
    }

    @Override // qsf
    public final Object h(int i, qsf qsfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nuf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new jjf();
        }
        if (i2 == 4) {
            return new qme(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
