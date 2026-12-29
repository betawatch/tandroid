// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class aoh extends a8h {
    private static final aoh zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        aoh aohVar = new aoh();
        zzb = aohVar;
        a8h.k(aoh.class, aohVar);
    }

    public static void o(aoh aohVar, yph yphVar) {
        aohVar.zzh = yphVar.a;
        aohVar.zzd |= 2;
    }

    public static /* synthetic */ void p(aoh aohVar, auh auhVar) {
        aohVar.zzf = auhVar;
        aohVar.zze = 4;
    }

    public static /* synthetic */ void q(aoh aohVar, ywh ywhVar) {
        aohVar.zzf = ywhVar;
        aohVar.zze = 3;
    }

    public static /* synthetic */ void r(aoh aohVar, int i) {
        aohVar.zzg = i - 1;
        aohVar.zzd |= 1;
    }

    public static inh s() {
        return (inh) zzb.f();
    }

    @Override // a8h
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qgh(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", wwg.c, gsh.class, ywh.class, auh.class, "zzh", wwg.e});
        }
        if (i2 == 3) {
            return new aoh();
        }
        if (i2 == 4) {
            return new inh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final auh n() {
        return this.zze == 4 ? (auh) this.zzf : auh.o();
    }
}
