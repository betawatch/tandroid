// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ovh extends ofh {
    private static final ovh zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        ovh ovhVar = new ovh();
        zzb = ovhVar;
        ofh.k(ovh.class, ovhVar);
    }

    public static void o(ovh ovhVar, mxh mxhVar) {
        ovhVar.zzh = mxhVar.a;
        ovhVar.zzd |= 2;
    }

    public static /* synthetic */ void p(ovh ovhVar, o1i o1iVar) {
        ovhVar.zzf = o1iVar;
        ovhVar.zze = 4;
    }

    public static /* synthetic */ void q(ovh ovhVar, m4i m4iVar) {
        ovhVar.zzf = m4iVar;
        ovhVar.zze = 3;
    }

    public static /* synthetic */ void r(ovh ovhVar, int i) {
        ovhVar.zzg = i - 1;
        ovhVar.zzd |= 1;
    }

    public static wuh s() {
        return (wuh) zzb.f();
    }

    @Override // ofh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new eoh(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", k4h.c, uzh.class, m4i.class, o1i.class, "zzh", k4h.e});
        }
        if (i2 == 3) {
            return new ovh();
        }
        if (i2 == 4) {
            return new wuh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final o1i n() {
        return this.zze == 4 ? (o1i) this.zzf : o1i.o();
    }
}
