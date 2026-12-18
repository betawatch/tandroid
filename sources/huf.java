// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class huf {
    public static final t5f a(i6f i6fVar) {
        try {
            ixc d = i6fVar.d();
            if (d == null) {
                throw new q4f("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = d.b;
                byte b2 = d.a;
                int i = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = i6fVar.a();
                    if (a > 1000) {
                        throw new q4f("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    t5f[] t5fVarArr = new t5f[(int) a];
                    while (i < a) {
                        t5fVarArr[i] = a(i6fVar);
                        i++;
                    }
                    return new y3f(z7e.B(t5fVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new q4f("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new d4f(i6fVar.e());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = i6fVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new v4f(b3);
                    }
                    if (b2 == 64) {
                        i6fVar.k((byte) 64);
                        byte[] m = i6fVar.m();
                        int length = m.length;
                        b(b, length);
                        return new e4f(q0f.o(length, m));
                    }
                    if (b2 != 96) {
                        throw new q4f("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    i6fVar.k((byte) 96);
                    String str = new String(i6fVar.m(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new i5f(str);
                }
                long c = i6fVar.c();
                if (c > 1000) {
                    throw new q4f("Parser being asked to read a large CBOR map");
                }
                b(b, c);
                int i2 = (int) c;
                iga[] igaVarArr = new iga[i2];
                t5f t5fVar = null;
                int i3 = 0;
                while (i3 < c) {
                    t5f a2 = a(i6fVar);
                    if (t5fVar != null && a2.compareTo(t5fVar) <= 0) {
                        throw new lo2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + t5fVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    igaVarArr[i3] = new iga(a2, a(i6fVar), (byte) 25);
                    i3++;
                    t5fVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                while (i < i2) {
                    iga igaVar = igaVarArr[i];
                    if (treeMap.containsKey((t5f) igaVar.b)) {
                        throw new lo2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((t5f) igaVar.b, (t5f) igaVar.c);
                    i++;
                }
                return new e5f(p9e.c(treeMap));
            } catch (IOException | RuntimeException e) {
                throw new q4f(e);
            }
        } catch (IOException e2) {
            throw new q4f(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new lo2(wz8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new lo2(wz8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new lo2(wz8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new lo2(wz8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
