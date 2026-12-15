// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class iif extends nuf {
    private static final ruf zzb = new dsd();
    private static final iif zzd;
    private int zze;
    private bjf zzf;
    private wnf zzg;
    private vuf zzh = jwf.d;
    private quf zzi = ouf.d;

    static {
        iif iifVar = new iif();
        zzd = iifVar;
        nuf.e(iif.class, iifVar);
    }

    public static fif l() {
        return (fif) zzd.j();
    }

    public static /* synthetic */ void m(iif iifVar, bjf bjfVar) {
        iifVar.zzf = bjfVar;
        iifVar.zze |= 1;
    }

    public static void n(iif iifVar, ArrayList arrayList) {
        List list = iifVar.zzi;
        if (!((dtf) list).a) {
            int size = list.size();
            int i = size == 0 ? 10 : size << 1;
            ouf oufVar = (ouf) list;
            if (i < oufVar.c) {
                jd8.h();
                return;
            }
            iifVar.zzi = new ouf(Arrays.copyOf(oufVar.b, i), oufVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((ouf) iifVar.zzi).zzh(((chf) obj).a);
        }
    }

    @Override // nuf
    public final Object h(int i, nuf nufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kwf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", qnf.class, "zzi", aff.E});
        }
        if (i2 == 3) {
            return new iif();
        }
        if (i2 == 4) {
            return new fif(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
