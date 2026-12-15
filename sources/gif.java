// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gif extends luf {
    private static final puf zzb = new bsd();
    private static final gif zzd;
    private int zze;
    private zif zzf;
    private unf zzg;
    private tuf zzh = hwf.d;
    private ouf zzi = muf.d;

    static {
        gif gifVar = new gif();
        zzd = gifVar;
        luf.e(gif.class, gifVar);
    }

    public static dif l() {
        return (dif) zzd.j();
    }

    public static /* synthetic */ void m(gif gifVar, zif zifVar) {
        gifVar.zzf = zifVar;
        gifVar.zze |= 1;
    }

    public static void n(gif gifVar, ArrayList arrayList) {
        List list = gifVar.zzi;
        if (!((btf) list).a) {
            int size = list.size();
            int i = size == 0 ? 10 : size << 1;
            muf mufVar = (muf) list;
            if (i < mufVar.c) {
                id8.h();
                return;
            }
            gifVar.zzi = new muf(Arrays.copyOf(mufVar.b, i), mufVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((muf) gifVar.zzi).zzh(((ahf) obj).a);
        }
    }

    @Override // luf
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iwf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", onf.class, "zzi", yef.E});
        }
        if (i2 == 3) {
            return new gif();
        }
        if (i2 == 4) {
            return new dif(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
