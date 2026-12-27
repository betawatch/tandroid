// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class keh extends oqh {
    private static final sqh zzb = new qff((byte) 4);
    private static final keh zzd;
    private int zze;
    private cfh zzf;
    private xjh zzg;
    private wqh zzh = ksh.d;
    private rqh zzi = pqh.d;

    static {
        keh kehVar = new keh();
        zzd = kehVar;
        oqh.e(keh.class, kehVar);
    }

    public static heh l() {
        return (heh) zzd.j();
    }

    public static /* synthetic */ void m(keh kehVar, cfh cfhVar) {
        kehVar.zzf = cfhVar;
        kehVar.zze |= 1;
    }

    public static void n(keh kehVar, ArrayList arrayList) {
        List list = kehVar.zzi;
        if (!((dph) list).a) {
            int size = list.size();
            int i = size == 0 ? 10 : size << 1;
            pqh pqhVar = (pqh) list;
            if (i < pqhVar.c) {
                lf8.d();
                return;
            }
            kehVar.zzi = new pqh(Arrays.copyOf(pqhVar.b, i), pqhVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((pqh) kehVar.zzi).zzh(((edh) obj).a);
        }
    }

    @Override // oqh
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lsh(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", rjh.class, "zzi", ihh.H});
        }
        if (i2 == 3) {
            return new keh();
        }
        if (i2 == 4) {
            return new heh(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
