// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jif extends cpf {
    private static final jif zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        jif jifVar = new jif();
        zzb = jifVar;
        cpf.e(jif.class, jifVar);
    }

    @Override // cpf
    public final Object h(int i, cpf cpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new zqf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", qi5.s, "zzf", "zzg", jpf.F});
        }
        if (i2 == 3) {
            return new jif();
        }
        if (i2 == 4) {
            return new dje(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = cpfVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
