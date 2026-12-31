// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class j3i extends ofh {
    private static final j3i zzb;
    private int zzd;
    private owh zze;
    private long zzf;

    static {
        j3i j3iVar = new j3i();
        zzb = j3iVar;
        ofh.k(j3i.class, j3iVar);
    }

    public static /* synthetic */ void n(j3i j3iVar, owh owhVar) {
        j3iVar.zze = owhVar;
        j3iVar.zzd |= 1;
    }

    public static /* synthetic */ void o(j3i j3iVar, long j) {
        j3iVar.zzd |= 2;
        j3iVar.zzf = j;
    }

    public static y2i p() {
        return (y2i) zzb.f();
    }

    @Override // ofh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new eoh(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new j3i();
        }
        if (i2 == 4) {
            return new y2i(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
