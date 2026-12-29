// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class l8i extends pki {
    private static final tki zzb = new vgf(5);
    private static final l8i zzd;
    private int zze;
    private e9i zzf;
    private ydi zzg;
    private xki zzh = lmi.d;
    private ski zzi = qki.d;

    static {
        l8i l8iVar = new l8i();
        zzd = l8iVar;
        pki.e(l8i.class, l8iVar);
    }

    public static i8i l() {
        return (i8i) zzd.j();
    }

    public static /* synthetic */ void m(l8i l8iVar, e9i e9iVar) {
        l8iVar.zzf = e9iVar;
        l8iVar.zze |= 1;
    }

    public static void n(l8i l8iVar, ArrayList arrayList) {
        List list = l8iVar.zzi;
        if (!((fji) list).a) {
            int size = list.size();
            int i = size == 0 ? 10 : size << 1;
            qki qkiVar = (qki) list;
            if (i < qkiVar.c) {
                s98.d();
                return;
            }
            l8iVar.zzi = new qki(Arrays.copyOf(qkiVar.b, i), qkiVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((qki) l8iVar.zzi).zzh(((f7i) obj).a);
        }
    }

    @Override // pki
    public final Object h(int i, pki pkiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mmi(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", sdi.class, "zzi", jbi.H});
        }
        if (i2 == 3) {
            return new l8i();
        }
        if (i2 == 4) {
            return new i8i(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
