// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tff extends xrf {
    private static final bsf zzb = new npd();
    private static final tff zzd;
    private int zze;
    private mgf zzf;
    private hlf zzg;
    private fsf zzh = ttf.d;
    private asf zzi = yrf.d;

    static {
        tff tffVar = new tff();
        zzd = tffVar;
        xrf.e(tff.class, tffVar);
    }

    public static qff l() {
        return (qff) zzd.j();
    }

    public static /* synthetic */ void m(tff tffVar, mgf mgfVar) {
        tffVar.zzf = mgfVar;
        tffVar.zze |= 1;
    }

    public static void n(tff tffVar, ArrayList arrayList) {
        List list = tffVar.zzi;
        if (!((nqf) list).a) {
            int size = list.size();
            int i = size == 0 ? 10 : size << 1;
            yrf yrfVar = (yrf) list;
            if (i < yrfVar.c) {
                hb8.i();
                return;
            }
            tffVar.zzi = new yrf(Arrays.copyOf(yrfVar.b, i), yrfVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((yrf) tffVar.zzi).zzh(((nef) obj).a);
        }
    }

    @Override // xrf
    public final Object h(int i, xrf xrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new utf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", blf.class, "zzi", lcf.E});
        }
        if (i2 == 3) {
            return new tff();
        }
        if (i2 == 4) {
            return new qff(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
