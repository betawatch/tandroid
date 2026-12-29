// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class c8i extends pki {
    private static final tki zzb = new rdf();
    private static final c8i zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private ski zzh = qki.d;

    static {
        c8i c8iVar = new c8i();
        zzd = c8iVar;
        pki.e(c8i.class, c8iVar);
    }

    @Override // pki
    public final Object h(int i, pki pkiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mmi(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", jbi.H});
        }
        if (i2 == 3) {
            return new c8i();
        }
        if (i2 == 4) {
            return new reh(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
