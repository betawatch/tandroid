// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class uif {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final kve a(zve zveVar) {
        try {
            goc d = zveVar.d();
            if (d == null) {
                throw new hue("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = d.b;
                byte b2 = d.a;
                ?? r6 = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = zveVar.a();
                    if (a > 1000) {
                        throw new hue("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    kve[] kveVarArr = new kve[(int) a];
                    while (((long) r6) < a) {
                        kveVarArr[r6] = a(zveVar);
                        r6++;
                    }
                    return new pte(qxd.B(kveVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new hue("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new ute(zveVar.e());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = zveVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new mue(b3);
                    }
                    if (b2 == 64) {
                        zveVar.h((byte) 64);
                        byte[] j = zveVar.j();
                        int length = j.length;
                        b(b, length);
                        return new vte(iqe.o(length, j));
                    }
                    if (b2 != 96) {
                        throw new hue("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    zveVar.h((byte) 96);
                    String str = new String(zveVar.j(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new zue(str);
                }
                long c = zveVar.c();
                if (c > 1000) {
                    throw new hue("Parser being asked to read a large CBOR map");
                }
                b(b, c);
                int i = (int) c;
                sgc[] sgcVarArr = new sgc[i];
                kve kveVar = null;
                int i2 = 0;
                while (i2 < c) {
                    kve a2 = a(zveVar);
                    if (kveVar != null && a2.compareTo(kveVar) <= 0) {
                        throw new in2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + kveVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    sgcVarArr[i2] = new sgc(a2, a(zveVar), r6, (byte) 17);
                    i2++;
                    kveVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                for (int i3 = 0; i3 < i; i3++) {
                    sgc sgcVar = sgcVarArr[i3];
                    if (treeMap.containsKey((kve) sgcVar.b)) {
                        throw new in2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((kve) sgcVar.b, (kve) sgcVar.c);
                }
                return new vue(hzd.c(treeMap));
            } catch (IOException | RuntimeException e) {
                throw new hue(e);
            }
        } catch (IOException e2) {
            throw new hue(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new in2(dt8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new in2(dt8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new in2(dt8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new in2(dt8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
