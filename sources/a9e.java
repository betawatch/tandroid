// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class a9e extends gle {
    private static final a9e zzb;
    private eme zzd = rte.e;

    static {
        a9e a9eVar = new a9e();
        zzb = a9eVar;
        gle.k(a9e.class, a9eVar);
    }

    public static t8e n() {
        return (t8e) zzb.f();
    }

    public static void o(a9e a9eVar, ArrayList arrayList) {
        eme emeVar = a9eVar.zzd;
        if (!((ebe) emeVar).a) {
            emeVar = emeVar.zzd(emeVar.size() << 1);
            a9eVar.zzd = emeVar;
        }
        Charset charset = lme.a;
        int size = arrayList.size();
        if (emeVar instanceof ArrayList) {
            ((ArrayList) emeVar).ensureCapacity(emeVar.size() + size);
        } else if (emeVar instanceof rte) {
            rte rteVar = (rte) emeVar;
            int i = rteVar.c + size;
            int length = rteVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    rteVar.b = Arrays.copyOf(rteVar.b, length);
                } else {
                    rteVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = emeVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String n = ho4.n(emeVar.size() - size2, "Element at index ", " is null.");
                int size4 = emeVar.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        hed.f(n);
                        return;
                    }
                    emeVar.remove(size4);
                }
            } else {
                emeVar.add(obj);
            }
        }
    }

    @Override // gle
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xte(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", m8e.class});
        }
        if (i2 == 3) {
            return new a9e();
        }
        if (i2 == 4) {
            return new t8e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
