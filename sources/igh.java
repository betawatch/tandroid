// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class igh {
    public static final mrg a(bsg bsgVar) {
        try {
            aje e = bsgVar.e();
            if (e == null) {
                throw new jqg("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = e.b;
                byte b2 = e.a;
                int i = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = bsgVar.a();
                    if (a > 1000) {
                        throw new jqg("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    mrg[] mrgVarArr = new mrg[(int) a];
                    while (i < a) {
                        mrgVarArr[i] = a(bsgVar);
                        i++;
                    }
                    return new rpg(vtf.B(mrgVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new jqg("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new wpg(bsgVar.f());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = bsgVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new oqg(b3);
                    }
                    if (b2 == 64) {
                        bsgVar.l((byte) 64);
                        byte[] n = bsgVar.n();
                        int length = n.length;
                        b(b, length);
                        return new xpg(kmg.o(length, n));
                    }
                    if (b2 != 96) {
                        throw new jqg("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    bsgVar.l((byte) 96);
                    String str = new String(bsgVar.n(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new brg(str);
                }
                long d = bsgVar.d();
                if (d > 1000) {
                    throw new jqg("Parser being asked to read a large CBOR map");
                }
                b(b, d);
                int i2 = (int) d;
                l8b[] l8bVarArr = new l8b[i2];
                mrg mrgVar = null;
                int i3 = 0;
                while (i3 < d) {
                    mrg a2 = a(bsgVar);
                    if (mrgVar != null && a2.compareTo(mrgVar) <= 0) {
                        throw new fp2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + mrgVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    l8bVarArr[i3] = new l8b(a2, a(bsgVar), (byte) 22);
                    i3++;
                    mrgVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                while (i < i2) {
                    l8b l8bVar = l8bVarArr[i];
                    if (treeMap.containsKey((mrg) l8bVar.b)) {
                        throw new fp2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((mrg) l8bVar.b, (mrg) l8bVar.c);
                    i++;
                }
                return new xqg(mvf.c(treeMap));
            } catch (IOException | RuntimeException e2) {
                throw new jqg(e2);
            }
        } catch (IOException e3) {
            throw new jqg(e3);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new fp2(g19.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new fp2(g19.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new fp2(g19.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new fp2(g19.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
