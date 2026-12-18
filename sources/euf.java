// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class euf extends v4g {
    private static final euf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        euf eufVar = new euf();
        zzb = eufVar;
        v4g.e(euf.class, eufVar);
    }

    public static cuf l() {
        return (cuf) zzb.j();
    }

    public static /* synthetic */ void m(euf eufVar, int i) {
        eufVar.zzd |= 2;
        eufVar.zzf = i;
    }

    public static /* synthetic */ void n(euf eufVar, int i) {
        eufVar.zzd |= 4;
        eufVar.zzg = i;
    }

    public static /* synthetic */ void o(euf eufVar, int i) {
        eufVar.zzd |= 8;
        eufVar.zzh = i;
    }

    public static /* synthetic */ void p(euf eufVar, int i) {
        eufVar.zzd |= 16;
        eufVar.zzi = i;
    }

    public static /* synthetic */ void q(euf eufVar, int i) {
        eufVar.zze = i - 1;
        eufVar.zzd |= 1;
    }

    @Override // v4g
    public final Object h(int i, v4g v4gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new s6g(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", uq5.w, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new euf();
        }
        if (i2 == 4) {
            return new cuf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
