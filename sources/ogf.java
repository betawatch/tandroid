// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class ogf {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final fte a(ute uteVar) {
        try {
            emc d = uteVar.d();
            if (d == null) {
                throw new cse("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = d.b;
                byte b2 = d.a;
                ?? r6 = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = uteVar.a();
                    if (a > 1000) {
                        throw new cse("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    fte[] fteVarArr = new fte[(int) a];
                    while (((long) r6) < a) {
                        fteVarArr[r6] = a(uteVar);
                        r6++;
                    }
                    return new kre(nvd.B(fteVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new cse("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new pre(uteVar.e());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = uteVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new hse(b3);
                    }
                    if (b2 == 64) {
                        uteVar.h((byte) 64);
                        byte[] j = uteVar.j();
                        int length = j.length;
                        b(b, length);
                        return new qre(doe.o(length, j));
                    }
                    if (b2 != 96) {
                        throw new cse("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    uteVar.h((byte) 96);
                    String str = new String(uteVar.j(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new use(str);
                }
                long c = uteVar.c();
                if (c > 1000) {
                    throw new cse("Parser being asked to read a large CBOR map");
                }
                b(b, c);
                int i = (int) c;
                qec[] qecVarArr = new qec[i];
                fte fteVar = null;
                int i2 = 0;
                while (i2 < c) {
                    fte a2 = a(uteVar);
                    if (fteVar != null && a2.compareTo(fteVar) <= 0) {
                        throw new wm2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + fteVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    qecVarArr[i2] = new qec(a2, a(uteVar), r6, (byte) 17);
                    i2++;
                    fteVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                for (int i3 = 0; i3 < i; i3++) {
                    qec qecVar = qecVarArr[i3];
                    if (treeMap.containsKey((fte) qecVar.b)) {
                        throw new wm2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((fte) qecVar.b, (fte) qecVar.c);
                }
                return new qse(dxd.c(treeMap));
            } catch (IOException | RuntimeException e) {
                throw new cse(e);
            }
        } catch (IOException e2) {
            throw new cse(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new wm2(zr8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new wm2(zr8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new wm2(zr8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new wm2(zr8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
