// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kxd extends p9e {
    private static final kxd zzb;
    private nae zzd = cie.e;

    static {
        kxd kxdVar = new kxd();
        zzb = kxdVar;
        p9e.k(kxd.class, kxdVar);
    }

    public static dxd n() {
        return (dxd) zzb.f();
    }

    public static void o(kxd kxdVar, ArrayList arrayList) {
        nae naeVar = kxdVar.zzd;
        if (!((ozd) naeVar).a) {
            naeVar = naeVar.zzd(naeVar.size() << 1);
            kxdVar.zzd = naeVar;
        }
        Charset charset = uae.a;
        int size = arrayList.size();
        if (naeVar instanceof ArrayList) {
            ((ArrayList) naeVar).ensureCapacity(naeVar.size() + size);
        } else if (naeVar instanceof cie) {
            cie cieVar = (cie) naeVar;
            int i = cieVar.c + size;
            int length = cieVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    cieVar.b = Arrays.copyOf(cieVar.b, length);
                } else {
                    cieVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = naeVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String n = me4.n(naeVar.size() - size2, "Element at index ", " is null.");
                int size4 = naeVar.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        m6d.h(n);
                        return;
                    }
                    naeVar.remove(size4);
                }
            } else {
                naeVar.add(obj);
            }
        }
    }

    @Override // p9e
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iie(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", wwd.class});
        }
        if (i2 == 3) {
            return new kxd();
        }
        if (i2 == 4) {
            return new dxd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
