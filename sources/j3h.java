// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class j3h extends ofh {
    private static final j3h zzb;
    private mgh zzd = ynh.e;

    static {
        j3h j3hVar = new j3h();
        zzb = j3hVar;
        ofh.k(j3h.class, j3hVar);
    }

    public static c3h n() {
        return (c3h) zzb.f();
    }

    public static void o(j3h j3hVar, ArrayList arrayList) {
        mgh mghVar = j3hVar.zzd;
        if (!((o5h) mghVar).a) {
            mghVar = mghVar.zzd(mghVar.size() << 1);
            j3hVar.zzd = mghVar;
        }
        Charset charset = tgh.a;
        int size = arrayList.size();
        if (mghVar instanceof ArrayList) {
            ((ArrayList) mghVar).ensureCapacity(mghVar.size() + size);
        } else if (mghVar instanceof ynh) {
            ynh ynhVar = (ynh) mghVar;
            int i = ynhVar.c + size;
            int length = ynhVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    ynhVar.b = Arrays.copyOf(ynhVar.b, length);
                } else {
                    ynhVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = mghVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String q = of4.q(mghVar.size() - size2, "Element at index ", " is null.");
                int size4 = mghVar.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        scg.i(q);
                        return;
                    }
                    mghVar.remove(size4);
                }
            } else {
                mghVar.add(obj);
            }
        }
    }

    @Override // ofh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new eoh(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", v2h.class});
        }
        if (i2 == 3) {
            return new j3h();
        }
        if (i2 == 4) {
            return new c3h(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
