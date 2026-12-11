// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class egf extends isf {
    private static final msf zzb = new zpd();
    private static final egf zzd;
    private int zze;
    private xgf zzf;
    private slf zzg;
    private qsf zzh = euf.d;
    private lsf zzi = jsf.d;

    static {
        egf egfVar = new egf();
        zzd = egfVar;
        isf.e(egf.class, egfVar);
    }

    public static bgf l() {
        return (bgf) zzd.j();
    }

    public static /* synthetic */ void m(egf egfVar, xgf xgfVar) {
        egfVar.zzf = xgfVar;
        egfVar.zze |= 1;
    }

    public static void n(egf egfVar, ArrayList arrayList) {
        List list = egfVar.zzi;
        if (!((yqf) list).a) {
            int size = list.size();
            int i = size == 0 ? 10 : size << 1;
            jsf jsfVar = (jsf) list;
            if (i < jsfVar.c) {
                dc8.i();
                return;
            }
            egfVar.zzi = new jsf(Arrays.copyOf(jsfVar.b, i), jsfVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((jsf) egfVar.zzi).zzh(((yef) obj).a);
        }
    }

    @Override // isf
    public final Object h(int i, isf isfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fuf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", mlf.class, "zzi", wcf.E});
        }
        if (i2 == 3) {
            return new egf();
        }
        if (i2 == 4) {
            return new bgf(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
