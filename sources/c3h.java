// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class c3h extends hfh {
    private static final c3h zzb;
    private fgh zzd = snh.e;

    static {
        c3h c3hVar = new c3h();
        zzb = c3hVar;
        hfh.k(c3h.class, c3hVar);
    }

    public static v2h n() {
        return (v2h) zzb.f();
    }

    public static void o(c3h c3hVar, ArrayList arrayList) {
        fgh fghVar = c3hVar.zzd;
        if (!((h5h) fghVar).a) {
            fghVar = fghVar.zzd(fghVar.size() << 1);
            c3hVar.zzd = fghVar;
        }
        Charset charset = mgh.a;
        int size = arrayList.size();
        if (fghVar instanceof ArrayList) {
            ((ArrayList) fghVar).ensureCapacity(fghVar.size() + size);
        } else if (fghVar instanceof snh) {
            snh snhVar = (snh) fghVar;
            int i = snhVar.c + size;
            int length = snhVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    snhVar.b = Arrays.copyOf(snhVar.b, length);
                } else {
                    snhVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = fghVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String q = vd4.q(fghVar.size() - size2, "Element at index ", " is null.");
                int size4 = fghVar.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        tag.j(q);
                        return;
                    }
                    fghVar.remove(size4);
                }
            } else {
                fghVar.add(obj);
            }
        }
    }

    @Override // hfh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xnh(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", o2h.class});
        }
        if (i2 == 3) {
            return new c3h();
        }
        if (i2 == 4) {
            return new v2h(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
