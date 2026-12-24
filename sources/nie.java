// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nie extends sue {
    private static final nie zzb;
    private qve zzd = d3f.e;

    static {
        nie nieVar = new nie();
        zzb = nieVar;
        sue.k(nie.class, nieVar);
    }

    public static gie n() {
        return (gie) zzb.f();
    }

    public static void o(nie nieVar, ArrayList arrayList) {
        qve qveVar = nieVar.zzd;
        if (!((ske) qveVar).a) {
            qveVar = qveVar.zzd(qveVar.size() << 1);
            nieVar.zzd = qveVar;
        }
        Charset charset = xve.a;
        int size = arrayList.size();
        if (qveVar instanceof ArrayList) {
            ((ArrayList) qveVar).ensureCapacity(qveVar.size() + size);
        } else if (qveVar instanceof d3f) {
            d3f d3fVar = (d3f) qveVar;
            int i = d3fVar.c + size;
            int length = d3fVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    d3fVar.b = Arrays.copyOf(d3fVar.b, length);
                } else {
                    d3fVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = qveVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String p = rl4.p(qveVar.size() - size2, "Element at index ", " is null.");
                int size4 = qveVar.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        uod.j(p);
                        return;
                    }
                    qveVar.remove(size4);
                }
            } else {
                qveVar.add(obj);
            }
        }
    }

    @Override // sue
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new j3f(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", zhe.class});
        }
        if (i2 == 3) {
            return new nie();
        }
        if (i2 == 4) {
            return new gie(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
