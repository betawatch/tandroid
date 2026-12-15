// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kif extends puf {
    private static final tuf zzb = new fsd();
    private static final kif zzd;
    private int zze;
    private djf zzf;
    private ynf zzg;
    private xuf zzh = lwf.d;
    private suf zzi = quf.d;

    static {
        kif kifVar = new kif();
        zzd = kifVar;
        puf.e(kif.class, kifVar);
    }

    public static hif l() {
        return (hif) zzd.j();
    }

    public static /* synthetic */ void m(kif kifVar, djf djfVar) {
        kifVar.zzf = djfVar;
        kifVar.zze |= 1;
    }

    public static void n(kif kifVar, ArrayList arrayList) {
        List list = kifVar.zzi;
        if (!((ftf) list).a) {
            int size = list.size();
            int i = size == 0 ? 10 : size << 1;
            quf qufVar = (quf) list;
            if (i < qufVar.c) {
                ld8.h();
                return;
            }
            kifVar.zzi = new quf(Arrays.copyOf(qufVar.b, i), qufVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((quf) kifVar.zzi).zzh(((ehf) obj).a);
        }
    }

    @Override // puf
    public final Object h(int i, puf pufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mwf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", snf.class, "zzi", cff.E});
        }
        if (i2 == 3) {
            return new kif();
        }
        if (i2 == 4) {
            return new hif(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
