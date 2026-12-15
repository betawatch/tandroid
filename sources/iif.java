// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class iif {
    public static final yue a(nve nveVar) {
        try {
            xnc d = nveVar.d();
            if (d == null) {
                throw new vte("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = d.b;
                byte b2 = d.a;
                int i = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = nveVar.a();
                    if (a > 1000) {
                        throw new vte("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    yue[] yueVarArr = new yue[(int) a];
                    while (i < a) {
                        yueVarArr[i] = a(nveVar);
                        i++;
                    }
                    return new dte(exd.B(yueVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new vte("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new ite(nveVar.e());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = nveVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new aue(b3);
                    }
                    if (b2 == 64) {
                        nveVar.h((byte) 64);
                        byte[] j = nveVar.j();
                        int length = j.length;
                        b(b, length);
                        return new jte(wpe.o(length, j));
                    }
                    if (b2 != 96) {
                        throw new vte("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    nveVar.h((byte) 96);
                    String str = new String(nveVar.j(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new nue(str);
                }
                long c = nveVar.c();
                if (c > 1000) {
                    throw new vte("Parser being asked to read a large CBOR map");
                }
                b(b, c);
                int i2 = (int) c;
                bza[] bzaVarArr = new bza[i2];
                yue yueVar = null;
                int i3 = 0;
                while (i3 < c) {
                    yue a2 = a(nveVar);
                    if (yueVar != null && a2.compareTo(yueVar) <= 0) {
                        throw new in2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + yueVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    bzaVarArr[i3] = new bza(a2, a(nveVar), (byte) 21);
                    i3++;
                    yueVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                while (i < i2) {
                    bza bzaVar = bzaVarArr[i];
                    if (treeMap.containsKey((yue) bzaVar.b)) {
                        throw new in2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((yue) bzaVar.b, (yue) bzaVar.c);
                    i++;
                }
                return new jue(vyd.c(treeMap));
            } catch (IOException | RuntimeException e) {
                throw new vte(e);
            }
        } catch (IOException e2) {
            throw new vte(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new in2(zs8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new in2(zs8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new in2(zs8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new in2(zs8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
