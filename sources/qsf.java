// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qsf extends v4g {
    private static final z4g zzb = new xtd((byte) 4);
    private static final qsf zzd;
    private int zze;
    private jtf zzf;
    private eyf zzg;
    private d5g zzh = r6g.d;
    private y4g zzi = w4g.d;

    static {
        qsf qsfVar = new qsf();
        zzd = qsfVar;
        v4g.e(qsf.class, qsfVar);
    }

    public static osf l() {
        return (osf) zzd.j();
    }

    public static /* synthetic */ void m(qsf qsfVar, jtf jtfVar) {
        qsfVar.zzf = jtfVar;
        qsfVar.zze |= 1;
    }

    public static void n(qsf qsfVar, ArrayList arrayList) {
        List list = qsfVar.zzi;
        if (!((l3g) list).a) {
            int size = list.size();
            int i = size == 0 ? 10 : size << 1;
            w4g w4gVar = (w4g) list;
            if (i < w4gVar.c) {
                ce8.d();
                return;
            }
            qsfVar.zzi = new w4g(Arrays.copyOf(w4gVar.b, i), w4gVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((w4g) qsfVar.zzi).zzh(((krf) obj).a);
        }
    }

    @Override // v4g
    public final Object h(int i, v4g v4gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new s6g(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", yxf.class, "zzi", pvf.H});
        }
        if (i2 == 3) {
            return new qsf();
        }
        if (i2 == 4) {
            return new osf(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
