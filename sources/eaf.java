// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class eaf extends imf {
    private static final mmf zzb = new xjd();
    private static final eaf zzd;
    private int zze;
    private xaf zzf;
    private sff zzg;
    private qmf zzh = eof.d;
    private lmf zzi = jmf.d;

    static {
        eaf eafVar = new eaf();
        zzd = eafVar;
        imf.e(eaf.class, eafVar);
    }

    public static baf l() {
        return (baf) zzd.j();
    }

    public static /* synthetic */ void m(eaf eafVar, xaf xafVar) {
        eafVar.zzf = xafVar;
        eafVar.zze |= 1;
    }

    public static void n(eaf eafVar, ArrayList arrayList) {
        List list = eafVar.zzi;
        if (!((ykf) list).a) {
            int size = list.size();
            int i = size == 0 ? 10 : size << 1;
            jmf jmfVar = (jmf) list;
            if (i < jmfVar.c) {
                q09.c();
                return;
            }
            eafVar.zzi = new jmf(Arrays.copyOf(jmfVar.b, i), jmfVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((jmf) eafVar.zzi).zzh(((y8f) obj).a);
        }
    }

    @Override // imf
    public final Object h(int i, imf imfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fof(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", mff.class, "zzi", w6f.E});
        }
        if (i2 == 3) {
            return new eaf();
        }
        if (i2 == 4) {
            return new baf(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
