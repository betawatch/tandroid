// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ehe extends jte {
    private static final ehe zzb;
    private hue zzd = u1f.e;

    static {
        ehe eheVar = new ehe();
        zzb = eheVar;
        jte.k(ehe.class, eheVar);
    }

    public static xge n() {
        return (xge) zzb.f();
    }

    public static void o(ehe eheVar, ArrayList arrayList) {
        hue hueVar = eheVar.zzd;
        if (!((jje) hueVar).a) {
            hueVar = hueVar.zzd(hueVar.size() << 1);
            eheVar.zzd = hueVar;
        }
        Charset charset = oue.a;
        int size = arrayList.size();
        if (hueVar instanceof ArrayList) {
            ((ArrayList) hueVar).ensureCapacity(hueVar.size() + size);
        } else if (hueVar instanceof u1f) {
            u1f u1fVar = (u1f) hueVar;
            int i = u1fVar.c + size;
            int length = u1fVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    u1fVar.b = Arrays.copyOf(u1fVar.b, length);
                } else {
                    u1fVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = hueVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String p = pl4.p(hueVar.size() - size2, "Element at index ", " is null.");
                int size4 = hueVar.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        pod.j(p);
                        return;
                    }
                    hueVar.remove(size4);
                }
            } else {
                hueVar.add(obj);
            }
        }
    }

    @Override // jte
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a2f(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", qge.class});
        }
        if (i2 == 3) {
            return new ehe();
        }
        if (i2 == 4) {
            return new xge(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
