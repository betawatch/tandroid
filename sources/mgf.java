// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mgf extends qsf {
    private static final usf zzb = new gqd();
    private static final mgf zzd;
    private int zze;
    private fhf zzf;
    private amf zzg;
    private ysf zzh = muf.d;
    private tsf zzi = rsf.d;

    static {
        mgf mgfVar = new mgf();
        zzd = mgfVar;
        qsf.e(mgf.class, mgfVar);
    }

    public static jgf l() {
        return (jgf) zzd.j();
    }

    public static /* synthetic */ void m(mgf mgfVar, fhf fhfVar) {
        mgfVar.zzf = fhfVar;
        mgfVar.zze |= 1;
    }

    public static void n(mgf mgfVar, ArrayList arrayList) {
        List list = mgfVar.zzi;
        if (!((grf) list).a) {
            int size = list.size();
            int i = size == 0 ? 10 : size << 1;
            rsf rsfVar = (rsf) list;
            if (i < rsfVar.c) {
                mc8.i();
                return;
            }
            mgfVar.zzi = new rsf(Arrays.copyOf(rsfVar.b, i), rsfVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((rsf) mgfVar.zzi).zzh(((gff) obj).a);
        }
    }

    @Override // qsf
    public final Object h(int i, qsf qsfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nuf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", ulf.class, "zzi", edf.E});
        }
        if (i2 == 3) {
            return new mgf();
        }
        if (i2 == 4) {
            return new jgf(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
