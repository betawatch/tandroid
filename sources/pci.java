// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pci extends pki {
    private static final tki zzb = new jif();
    private static final pci zzd;
    private int zze;
    private boolean zzg;
    private boolean zzh;
    private chi zzi;
    private boolean zzj;
    private long zzl;
    private long zzm;
    private String zzf = "";
    private ski zzk = qki.d;

    static {
        pci pciVar = new pci();
        zzd = pciVar;
        pki.e(pci.class, pciVar);
    }

    @Override // pki
    public final Object h(int i, pki pkiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mmi(zzd, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဉ\u0003\u0004ဇ\u0004\u0005ࠬ\u0006ဇ\u0002\u0007ဂ\u0005\bဂ\u0006", new Object[]{"zze", "zzf", "zzg", "zzi", "zzj", "zzk", d5i.H, "zzh", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new pci();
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
