// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s4i extends vgi {
    private static final zgi zzb = new zcf(5);
    private static final s4i zzd;
    private int zze;
    private l5i zzf;
    private fai zzg;
    private dhi zzh = rii.d;
    private ygi zzi = wgi.d;

    static {
        s4i s4iVar = new s4i();
        zzd = s4iVar;
        vgi.e(s4i.class, s4iVar);
    }

    public static p4i l() {
        return (p4i) zzd.j();
    }

    public static /* synthetic */ void m(s4i s4iVar, l5i l5iVar) {
        s4iVar.zzf = l5iVar;
        s4iVar.zze |= 1;
    }

    public static void n(s4i s4iVar, ArrayList arrayList) {
        List list = s4iVar.zzi;
        if (!((lfi) list).a) {
            int size = list.size();
            int i = size == 0 ? 10 : size << 1;
            wgi wgiVar = (wgi) list;
            if (i < wgiVar.c) {
                q78.d();
                return;
            }
            s4iVar.zzi = new wgi(Arrays.copyOf(wgiVar.b, i), wgiVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((wgi) s4iVar.zzi).zzh(((m3i) obj).a);
        }
    }

    @Override // vgi
    public final Object h(int i, vgi vgiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new sii(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", z9i.class, "zzi", q7i.H});
        }
        if (i2 == 3) {
            return new s4i();
        }
        if (i2 == 4) {
            return new p4i(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
