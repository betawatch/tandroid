// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class sif {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final ive a(xve xveVar) {
        try {
            eoc d = xveVar.d();
            if (d == null) {
                throw new fue("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = d.b;
                byte b2 = d.a;
                ?? r6 = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = xveVar.a();
                    if (a > 1000) {
                        throw new fue("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    ive[] iveVarArr = new ive[(int) a];
                    while (((long) r6) < a) {
                        iveVarArr[r6] = a(xveVar);
                        r6++;
                    }
                    return new nte(oxd.B(iveVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new fue("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new ste(xveVar.e());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = xveVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new kue(b3);
                    }
                    if (b2 == 64) {
                        xveVar.h((byte) 64);
                        byte[] j = xveVar.j();
                        int length = j.length;
                        b(b, length);
                        return new tte(gqe.o(length, j));
                    }
                    if (b2 != 96) {
                        throw new fue("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    xveVar.h((byte) 96);
                    String str = new String(xveVar.j(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new xue(str);
                }
                long c = xveVar.c();
                if (c > 1000) {
                    throw new fue("Parser being asked to read a large CBOR map");
                }
                b(b, c);
                int i = (int) c;
                qgc[] qgcVarArr = new qgc[i];
                ive iveVar = null;
                int i2 = 0;
                while (i2 < c) {
                    ive a2 = a(xveVar);
                    if (iveVar != null && a2.compareTo(iveVar) <= 0) {
                        throw new in2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + iveVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    qgcVarArr[i2] = new qgc(a2, a(xveVar), r6, (byte) 17);
                    i2++;
                    iveVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                for (int i3 = 0; i3 < i; i3++) {
                    qgc qgcVar = qgcVarArr[i3];
                    if (treeMap.containsKey((ive) qgcVar.b)) {
                        throw new in2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((ive) qgcVar.b, (ive) qgcVar.c);
                }
                return new tue(fzd.c(treeMap));
            } catch (IOException | RuntimeException e) {
                throw new fue(e);
            }
        } catch (IOException e2) {
            throw new fue(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new in2(ct8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new in2(ct8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new in2(ct8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new in2(ct8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
