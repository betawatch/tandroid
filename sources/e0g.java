// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class e0g extends jcg {
    private static final e0g zzb;
    private hdg zzd = ukg.e;

    static {
        e0g e0gVar = new e0g();
        zzb = e0gVar;
        jcg.k(e0g.class, e0gVar);
    }

    public static xzf n() {
        return (xzf) zzb.f();
    }

    public static void o(e0g e0gVar, ArrayList arrayList) {
        hdg hdgVar = e0gVar.zzd;
        if (!((j2g) hdgVar).a) {
            hdgVar = hdgVar.zzd(hdgVar.size() << 1);
            e0gVar.zzd = hdgVar;
        }
        Charset charset = odg.a;
        int size = arrayList.size();
        if (hdgVar instanceof ArrayList) {
            ((ArrayList) hdgVar).ensureCapacity(hdgVar.size() + size);
        } else if (hdgVar instanceof ukg) {
            ukg ukgVar = (ukg) hdgVar;
            int i = ukgVar.c + size;
            int length = ukgVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    ukgVar.b = Arrays.copyOf(ukgVar.b, length);
                } else {
                    ukgVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = hdgVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String p = jl4.p(hdgVar.size() - size2, "Element at index ", " is null.");
                int size4 = hdgVar.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        j9f.i(p);
                        return;
                    }
                    hdgVar.remove(size4);
                }
            } else {
                hdgVar.add(obj);
            }
        }
    }

    @Override // jcg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new alg(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", qzf.class});
        }
        if (i2 == 3) {
            return new e0g();
        }
        if (i2 == 4) {
            return new xzf(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
