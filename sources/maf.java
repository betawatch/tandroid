// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class maf {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final sne a(hoe hoeVar) {
        try {
            ygc d = hoeVar.d();
            if (d == null) {
                throw new pme("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = d.b;
                byte b2 = d.a;
                ?? r6 = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = hoeVar.a();
                    if (a > 1000) {
                        throw new pme("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    sne[] sneVarArr = new sne[(int) a];
                    while (((long) r6) < a) {
                        sneVarArr[r6] = a(hoeVar);
                        r6++;
                    }
                    return new xle(xpd.B(sneVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new pme("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new cme(hoeVar.e());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = hoeVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new ume(b3);
                    }
                    if (b2 == 64) {
                        hoeVar.h((byte) 64);
                        byte[] j = hoeVar.j();
                        int length = j.length;
                        b(b, length);
                        return new dme(qie.o(length, j));
                    }
                    if (b2 != 96) {
                        throw new pme("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    hoeVar.h((byte) 96);
                    String str = new String(hoeVar.j(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new hne(str);
                }
                long c = hoeVar.c();
                if (c > 1000) {
                    throw new pme("Parser being asked to read a large CBOR map");
                }
                b(b, c);
                int i = (int) c;
                nmb[] nmbVarArr = new nmb[i];
                sne sneVar = null;
                int i2 = 0;
                while (i2 < c) {
                    sne a2 = a(hoeVar);
                    if (sneVar != null && a2.compareTo(sneVar) <= 0) {
                        throw new dm2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + sneVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    nmbVarArr[i2] = new nmb(a2, a(hoeVar), r6, (byte) 17);
                    i2++;
                    sneVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                for (int i3 = 0; i3 < i; i3++) {
                    nmb nmbVar = nmbVarArr[i3];
                    if (treeMap.containsKey((sne) nmbVar.b)) {
                        throw new dm2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((sne) nmbVar.b, (sne) nmbVar.c);
                }
                return new dne(nrd.c(treeMap));
            } catch (IOException | RuntimeException e) {
                throw new pme(e);
            }
        } catch (IOException e2) {
            throw new pme(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new dm2(um8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new dm2(um8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new dm2(um8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new dm2(um8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
