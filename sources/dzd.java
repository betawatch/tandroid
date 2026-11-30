// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dzd extends jbe {
    private static final dzd zzb;
    private hce zzd = vje.e;

    static {
        dzd dzdVar = new dzd();
        zzb = dzdVar;
        jbe.k(dzd.class, dzdVar);
    }

    public static wyd n() {
        return (wyd) zzb.f();
    }

    public static void o(dzd dzdVar, ArrayList arrayList) {
        hce hceVar = dzdVar.zzd;
        if (!((h1e) hceVar).a) {
            hceVar = hceVar.zzd(hceVar.size() << 1);
            dzdVar.zzd = hceVar;
        }
        Charset charset = oce.a;
        int size = arrayList.size();
        if (hceVar instanceof ArrayList) {
            ((ArrayList) hceVar).ensureCapacity(hceVar.size() + size);
        } else if (hceVar instanceof vje) {
            vje vjeVar = (vje) hceVar;
            int i = vjeVar.c + size;
            int length = vjeVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    vjeVar.b = Arrays.copyOf(vjeVar.b, length);
                } else {
                    vjeVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = hceVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String o = se4.o(hceVar.size() - size2, "Element at index ", " is null.");
                int size4 = hceVar.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        p4d.j(o);
                        return;
                    }
                    hceVar.remove(size4);
                }
            } else {
                hceVar.add(obj);
            }
        }
    }

    @Override // jbe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new bke(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", pyd.class});
        }
        if (i2 == 3) {
            return new dzd();
        }
        if (i2 == 4) {
            return new wyd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
