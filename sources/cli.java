// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cli extends tri {
    private static final cli zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        cli cliVar = new cli();
        zzb = cliVar;
        tri.e(cli.class, cliVar);
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", hjh.s, "zzf", "zzg", fh5.H});
        }
        if (i2 == 3) {
            return new cli();
        }
        if (i2 == 4) {
            return new ylh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = triVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
