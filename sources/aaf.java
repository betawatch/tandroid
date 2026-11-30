// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class aaf {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final gne a(vne vneVar) {
        try {
            ngc d = vneVar.d();
            if (d == null) {
                throw new dme("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = d.b;
                byte b2 = d.a;
                ?? r6 = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = vneVar.a();
                    if (a > 1000) {
                        throw new dme("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    gne[] gneVarArr = new gne[(int) a];
                    while (((long) r6) < a) {
                        gneVarArr[r6] = a(vneVar);
                        r6++;
                    }
                    return new lle(lpd.B(gneVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new dme("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new qle(vneVar.e());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = vneVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new ime(b3);
                    }
                    if (b2 == 64) {
                        vneVar.h((byte) 64);
                        byte[] j = vneVar.j();
                        int length = j.length;
                        b(b, length);
                        return new rle(die.o(length, j));
                    }
                    if (b2 != 96) {
                        throw new dme("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    vneVar.h((byte) 96);
                    String str = new String(vneVar.j(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new vme(str);
                }
                long c = vneVar.c();
                if (c > 1000) {
                    throw new dme("Parser being asked to read a large CBOR map");
                }
                b(b, c);
                int i = (int) c;
                qkc[] qkcVarArr = new qkc[i];
                gne gneVar = null;
                int i2 = 0;
                while (i2 < c) {
                    gne a2 = a(vneVar);
                    if (gneVar != null && a2.compareTo(gneVar) <= 0) {
                        throw new fl2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + gneVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    qkcVarArr[i2] = new qkc(a2, a(vneVar), r6, (byte) 15);
                    i2++;
                    gneVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                for (int i3 = 0; i3 < i; i3++) {
                    qkc qkcVar = qkcVarArr[i3];
                    if (treeMap.containsKey((gne) qkcVar.b)) {
                        throw new fl2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((gne) qkcVar.b, (gne) qkcVar.c);
                }
                return new rme(brd.c(treeMap));
            } catch (IOException | RuntimeException e) {
                throw new dme(e);
            }
        } catch (IOException e2) {
            throw new dme(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new fl2(km8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new fl2(km8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new fl2(km8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new fl2(km8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
