// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hvh extends hfh {
    private static final hvh zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        hvh hvhVar = new hvh();
        zzb = hvhVar;
        hfh.k(hvh.class, hvhVar);
    }

    public static void o(hvh hvhVar, fxh fxhVar) {
        hvhVar.zzh = fxhVar.a;
        hvhVar.zzd |= 2;
    }

    public static /* synthetic */ void p(hvh hvhVar, h1i h1iVar) {
        hvhVar.zzf = h1iVar;
        hvhVar.zze = 4;
    }

    public static /* synthetic */ void q(hvh hvhVar, f4i f4iVar) {
        hvhVar.zzf = f4iVar;
        hvhVar.zze = 3;
    }

    public static /* synthetic */ void r(hvh hvhVar, int i) {
        hvhVar.zzg = i - 1;
        hvhVar.zzd |= 1;
    }

    public static puh s() {
        return (puh) zzb.f();
    }

    @Override // hfh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xnh(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", d4h.c, nzh.class, f4i.class, h1i.class, "zzh", d4h.e});
        }
        if (i2 == 3) {
            return new hvh();
        }
        if (i2 == 4) {
            return new puh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final h1i n() {
        return this.zze == 4 ? (h1i) this.zzf : h1i.o();
    }
}
