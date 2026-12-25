// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class nvf {
    public static final x6f a(m7f m7fVar) {
        try {
            jyc e = m7fVar.e();
            if (e == null) {
                throw new u5f("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = e.b;
                byte b2 = e.a;
                int i = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = m7fVar.a();
                    if (a > 1000) {
                        throw new u5f("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    x6f[] x6fVarArr = new x6f[(int) a];
                    while (i < a) {
                        x6fVarArr[i] = a(m7fVar);
                        i++;
                    }
                    return new c5f(f9e.B(x6fVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new u5f("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new h5f(m7fVar.f());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = m7fVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new z5f(b3);
                    }
                    if (b2 == 64) {
                        m7fVar.l((byte) 64);
                        byte[] n = m7fVar.n();
                        int length = n.length;
                        b(b, length);
                        return new i5f(v1f.o(length, n));
                    }
                    if (b2 != 96) {
                        throw new u5f("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    m7fVar.l((byte) 96);
                    String str = new String(m7fVar.n(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new m6f(str);
                }
                long d = m7fVar.d();
                if (d > 1000) {
                    throw new u5f("Parser being asked to read a large CBOR map");
                }
                b(b, d);
                int i2 = (int) d;
                t7b[] t7bVarArr = new t7b[i2];
                x6f x6fVar = null;
                int i3 = 0;
                while (i3 < d) {
                    x6f a2 = a(m7fVar);
                    if (x6fVar != null && a2.compareTo(x6fVar) <= 0) {
                        throw new lp2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + x6fVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    t7bVarArr[i3] = new t7b(a2, a(m7fVar), (byte) 22);
                    i3++;
                    x6fVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                while (i < i2) {
                    t7b t7bVar = t7bVarArr[i];
                    if (treeMap.containsKey((x6f) t7bVar.b)) {
                        throw new lp2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((x6f) t7bVar.b, (x6f) t7bVar.c);
                    i++;
                }
                return new i6f(wae.c(treeMap));
            } catch (IOException | RuntimeException e2) {
                throw new u5f(e2);
            }
        } catch (IOException e3) {
            throw new u5f(e3);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new lp2(k09.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new lp2(k09.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new lp2(k09.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new lp2(k09.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
