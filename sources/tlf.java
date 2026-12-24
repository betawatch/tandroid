// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class tlf extends xxf {
    private static final byf zzb = new nvd();
    private static final tlf zzd;
    private int zze;
    private mmf zzf;
    private hrf zzg;
    private fyf zzh = tzf.d;
    private ayf zzi = yxf.d;

    static {
        tlf tlfVar = new tlf();
        zzd = tlfVar;
        xxf.e(tlf.class, tlfVar);
    }

    public static qlf l() {
        return (qlf) zzd.j();
    }

    public static /* synthetic */ void m(tlf tlfVar, mmf mmfVar) {
        tlfVar.zzf = mmfVar;
        tlfVar.zze |= 1;
    }

    public static void n(tlf tlfVar, ArrayList arrayList) {
        fyf fyfVar = tlfVar.zzi;
        if (!((nwf) fyfVar).a) {
            int size = fyfVar.size();
            int i = size == 0 ? 10 : size << 1;
            yxf yxfVar = (yxf) fyfVar;
            if (i < yxfVar.c) {
                ze8.h();
                return;
            }
            tlfVar.zzi = new yxf(Arrays.copyOf(yxfVar.b, i), yxfVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((yxf) tlfVar.zzi).zzh(((nkf) obj).a);
        }
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", brf.class, "zzi", lif.E});
        }
        if (i2 == 3) {
            return new tlf();
        }
        if (i2 == 4) {
            return new qlf(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
