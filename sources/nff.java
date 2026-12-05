// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class nff extends rrf {
    private static final vrf zzb = new ipd();
    private static final nff zzd;
    private int zze;
    private ggf zzf;
    private blf zzg;
    private zrf zzh = ntf.d;
    private urf zzi = srf.d;

    static {
        nff nffVar = new nff();
        zzd = nffVar;
        rrf.e(nff.class, nffVar);
    }

    public static kff l() {
        return (kff) zzd.j();
    }

    public static /* synthetic */ void m(nff nffVar, ggf ggfVar) {
        nffVar.zzf = ggfVar;
        nffVar.zze |= 1;
    }

    public static void n(nff nffVar, ArrayList arrayList) {
        List list = nffVar.zzi;
        if (!((hqf) list).a) {
            int size = list.size();
            int i = size == 0 ? 10 : size << 1;
            srf srfVar = (srf) list;
            if (i < srfVar.c) {
                ab8.i();
                return;
            }
            nffVar.zzi = new srf(Arrays.copyOf(srfVar.b, i), srfVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((srf) nffVar.zzi).zzh(((hef) obj).a);
        }
    }

    @Override // rrf
    public final Object h(int i, rrf rrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new otf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", vkf.class, "zzi", fcf.E});
        }
        if (i2 == 3) {
            return new nff();
        }
        if (i2 == 4) {
            return new kff(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
