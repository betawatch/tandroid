// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class j0f extends mce {
    private static final j0f zzb;
    private int zzd;
    private ote zze;
    private long zzf;

    static {
        j0f j0fVar = new j0f();
        zzb = j0fVar;
        mce.k(j0f.class, j0fVar);
    }

    public static /* synthetic */ void n(j0f j0fVar, ote oteVar) {
        j0fVar.zze = oteVar;
        j0fVar.zzd |= 1;
    }

    public static /* synthetic */ void o(j0f j0fVar, long j) {
        j0fVar.zzd |= 2;
        j0fVar.zzf = j;
    }

    public static yze p() {
        return (yze) zzb.f();
    }

    @Override // mce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ele(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new j0f();
        }
        if (i2 == 4) {
            return new yze(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
