// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class fzf extends y5g {
    private static final fzf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        fzf fzfVar = new fzf();
        zzb = fzfVar;
        y5g.e(fzf.class, fzfVar);
    }

    @Override // y5g
    public final Object h(int i, y5g y5gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new v7g(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", jxe.r, "zzf", "zzg", xr5.y});
        }
        if (i2 == 3) {
            return new fzf();
        }
        if (i2 == 4) {
            return new a0f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = y5gVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
