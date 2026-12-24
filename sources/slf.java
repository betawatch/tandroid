// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class slf extends xxf {
    private static final byf zzb = new nvd();
    private static final slf zzd;
    private int zze;
    private lmf zzf;
    private grf zzg;
    private fyf zzh = tzf.d;
    private ayf zzi = yxf.d;

    static {
        slf slfVar = new slf();
        zzd = slfVar;
        xxf.e(slf.class, slfVar);
    }

    public static plf l() {
        return (plf) zzd.j();
    }

    public static /* synthetic */ void m(slf slfVar, lmf lmfVar) {
        slfVar.zzf = lmfVar;
        slfVar.zze |= 1;
    }

    public static void n(slf slfVar, ArrayList arrayList) {
        fyf fyfVar = slfVar.zzi;
        if (!((nwf) fyfVar).a) {
            int size = fyfVar.size();
            int i = size == 0 ? 10 : size << 1;
            yxf yxfVar = (yxf) fyfVar;
            if (i < yxfVar.c) {
                ze8.h();
                return;
            }
            slfVar.zzi = new yxf(Arrays.copyOf(yxfVar.b, i), yxfVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((yxf) slfVar.zzi).zzh(((mkf) obj).a);
        }
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", arf.class, "zzi", kif.E});
        }
        if (i2 == 3) {
            return new slf();
        }
        if (i2 == 4) {
            return new plf(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
