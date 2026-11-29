// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qaf extends umf {
    private static final ymf zzb = new jkd();
    private static final qaf zzd;
    private int zze;
    private jbf zzf;
    private egf zzg;
    private cnf zzh = qof.d;
    private xmf zzi = vmf.d;

    static {
        qaf qafVar = new qaf();
        zzd = qafVar;
        umf.e(qaf.class, qafVar);
    }

    public static naf l() {
        return (naf) zzd.j();
    }

    public static /* synthetic */ void m(qaf qafVar, jbf jbfVar) {
        qafVar.zzf = jbfVar;
        qafVar.zze |= 1;
    }

    public static void n(qaf qafVar, ArrayList arrayList) {
        List list = qafVar.zzi;
        if (!((klf) list).a) {
            int size = list.size();
            int i = size == 0 ? 10 : size << 1;
            vmf vmfVar = (vmf) list;
            if (i < vmfVar.c) {
                vr8.c();
                return;
            }
            qafVar.zzi = new vmf(Arrays.copyOf(vmfVar.b, i), vmfVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((vmf) qafVar.zzi).zzh(((k9f) obj).a);
        }
    }

    @Override // umf
    public final Object h(int i, umf umfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rof(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", yff.class, "zzi", i7f.E});
        }
        if (i2 == 3) {
            return new qaf();
        }
        if (i2 == 4) {
            return new naf(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
