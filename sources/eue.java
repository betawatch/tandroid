// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class eue extends bgf {
    private static final eue zzg;
    private static volatile qof zzh;
    private int zzc;
    private hue zzd;
    private jue zze;
    private yhf zzf = hpf.d;

    static {
        eue eueVar = new eue();
        zzg = eueVar;
        bgf.g(eue.class, eueVar);
    }

    public static due l() {
        return (due) ((xff) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, qof] */
    @Override // bgf
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new eue();
            case 2:
                return new due(zzg);
            case 3:
                return new fpf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", xte.class});
            case 4:
                return zzg;
            case 5:
                qof qofVar2 = zzh;
                if (qofVar2 != null) {
                    return qofVar2;
                }
                synchronized (eue.class) {
                    qof qofVar3 = zzh;
                    qofVar = qofVar3;
                    if (qofVar3 == null) {
                        ?? wffVar = new wff();
                        zzh = wffVar;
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

    public final void j(hue hueVar) {
        this.zzd = hueVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        yhf yhfVar = this.zzf;
        if (!yhfVar.zza()) {
            int size = yhfVar.size();
            this.zzf = yhfVar.zza(size == 0 ? 10 : size << 1);
        }
        e6f.a(arrayList, this.zzf);
    }
}
