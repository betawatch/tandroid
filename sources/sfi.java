// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sfi extends tri {
    private static final xri zzb = new wof(5);
    private static final sfi zzd;
    private int zze;
    private kgi zzf;
    private fli zzg;
    private bsi zzh = pti.d;
    private wri zzi = uri.d;

    static {
        sfi sfiVar = new sfi();
        zzd = sfiVar;
        tri.e(sfi.class, sfiVar);
    }

    public static pfi l() {
        return (pfi) zzd.j();
    }

    public static /* synthetic */ void m(sfi sfiVar, kgi kgiVar) {
        sfiVar.zzf = kgiVar;
        sfiVar.zze |= 1;
    }

    public static void n(sfi sfiVar, ArrayList arrayList) {
        List list = sfiVar.zzi;
        if (!((jqi) list).a) {
            int size = list.size();
            int i = size == 0 ? 10 : size << 1;
            uri uriVar = (uri) list;
            if (i < uriVar.c) {
                r28.d();
                return;
            }
            sfiVar.zzi = new uri(Arrays.copyOf(uriVar.b, i), uriVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((uri) sfiVar.zzi).zzh(((mei) obj).a);
        }
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", zki.class, "zzi", qii.H});
        }
        if (i2 == 3) {
            return new sfi();
        }
        if (i2 == 4) {
            return new pfi(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
