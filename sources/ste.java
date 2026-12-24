// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ste extends bgf {
    private static final ste zzd;
    private static volatile qof zze;
    private yhf zzc = hpf.d;

    static {
        ste steVar = new ste();
        zzd = steVar;
        bgf.g(ste.class, steVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, qof] */
    @Override // bgf
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new ste();
            case 2:
                return new pte(zzd);
            case 3:
                return new fpf(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", kue.class});
            case 4:
                return zzd;
            case 5:
                qof qofVar2 = zze;
                if (qofVar2 != null) {
                    return qofVar2;
                }
                synchronized (ste.class) {
                    qof qofVar3 = zze;
                    qofVar = qofVar3;
                    if (qofVar3 == null) {
                        ?? wffVar = new wff();
                        zze = wffVar;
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
}
