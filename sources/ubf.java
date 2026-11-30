// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class ubf {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final yoe a(npe npeVar) {
        try {
            vhc d = npeVar.d();
            if (d == null) {
                throw new vne("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = d.b;
                byte b2 = d.a;
                ?? r6 = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = npeVar.a();
                    if (a > 1000) {
                        throw new vne("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    yoe[] yoeVarArr = new yoe[(int) a];
                    while (((long) r6) < a) {
                        yoeVarArr[r6] = a(npeVar);
                        r6++;
                    }
                    return new dne(drd.B(yoeVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new vne("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new ine(npeVar.e());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = npeVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new aoe(b3);
                    }
                    if (b2 == 64) {
                        npeVar.h((byte) 64);
                        byte[] j = npeVar.j();
                        int length = j.length;
                        b(b, length);
                        return new jne(wje.o(length, j));
                    }
                    if (b2 != 96) {
                        throw new vne("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    npeVar.h((byte) 96);
                    String str = new String(npeVar.j(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new noe(str);
                }
                long c = npeVar.c();
                if (c > 1000) {
                    throw new vne("Parser being asked to read a large CBOR map");
                }
                b(b, c);
                int i = (int) c;
                ylc[] ylcVarArr = new ylc[i];
                yoe yoeVar = null;
                int i2 = 0;
                while (i2 < c) {
                    yoe a2 = a(npeVar);
                    if (yoeVar != null && a2.compareTo(yoeVar) <= 0) {
                        throw new gl2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + yoeVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    ylcVarArr[i2] = new ylc(a2, a(npeVar), r6, (byte) 15);
                    i2++;
                    yoeVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                for (int i3 = 0; i3 < i; i3++) {
                    ylc ylcVar = ylcVarArr[i3];
                    if (treeMap.containsKey((yoe) ylcVar.b)) {
                        throw new gl2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((yoe) ylcVar.b, (yoe) ylcVar.c);
                }
                return new joe(tsd.c(treeMap));
            } catch (IOException | RuntimeException e) {
                throw new vne(e);
            }
        } catch (IOException e2) {
            throw new vne(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new gl2(tn8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new gl2(tn8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new gl2(tn8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new gl2(tn8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
