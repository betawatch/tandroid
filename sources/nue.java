// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nue extends bgf {
    private static final nue zzi;
    private static volatile qof zzj;
    private int zzc;
    private ute zzd;
    private iue zze;
    private eue zzf;
    private int zzg;
    private boolean zzh;

    static {
        nue nueVar = new nue();
        zzi = nueVar;
        bgf.g(nue.class, nueVar);
    }

    public static mue k() {
        return (mue) ((xff) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, qof] */
    @Override // bgf
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new nue();
            case 2:
                return new mue(zzi);
            case 3:
                return new fpf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                qof qofVar2 = zzj;
                if (qofVar2 != null) {
                    return qofVar2;
                }
                synchronized (nue.class) {
                    qof qofVar3 = zzj;
                    qofVar = qofVar3;
                    if (qofVar3 == null) {
                        ?? wffVar = new wff();
                        zzj = wffVar;
                        qofVar = wffVar;
                    }
                }
                return qofVar;
            case 6:
                return (byte) 1;
            default:
                uod.b();
            case 7:
                return null;
        }
    }

    public final void j(eue eueVar) {
        this.zzf = eueVar;
        this.zzc |= 4;
    }
}
