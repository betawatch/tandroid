// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fhh extends zoh {
    private static final fhh zzb;
    private int zzd;
    private int zze;

    static {
        fhh fhhVar = new fhh();
        zzb = fhhVar;
        zoh.e(fhh.class, fhhVar);
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wqh(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", hoh.s});
        }
        if (i2 == 3) {
            return new fhh();
        }
        if (i2 == 4) {
            return new ajg(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
