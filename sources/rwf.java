// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rwf extends h7g {
    private static final rwf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        rwf rwfVar = new rwf();
        zzb = rwfVar;
        h7g.e(rwf.class, rwfVar);
    }

    public static pwf l() {
        return (pwf) zzb.j();
    }

    public static /* synthetic */ void m(rwf rwfVar, int i) {
        rwfVar.zzd |= 2;
        rwfVar.zzf = i;
    }

    public static /* synthetic */ void n(rwf rwfVar, int i) {
        rwfVar.zzd |= 4;
        rwfVar.zzg = i;
    }

    public static /* synthetic */ void o(rwf rwfVar, int i) {
        rwfVar.zzd |= 8;
        rwfVar.zzh = i;
    }

    public static /* synthetic */ void p(rwf rwfVar, int i) {
        rwfVar.zzd |= 16;
        rwfVar.zzi = i;
    }

    public static /* synthetic */ void q(rwf rwfVar, int i) {
        rwfVar.zze = i - 1;
        rwfVar.zzd |= 1;
    }

    @Override // h7g
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new e9g(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", bs5.w, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new rwf();
        }
        if (i2 == 4) {
            return new pwf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
