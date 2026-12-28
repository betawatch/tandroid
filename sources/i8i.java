// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class i8i {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final thh a(iih iihVar) {
        try {
            k9f e = iihVar.e();
            if (e == null) {
                throw new qgh("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = e.b;
                byte b2 = e.a;
                ?? r6 = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = iihVar.a();
                    if (a > 1000) {
                        throw new qgh("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    thh[] thhVarArr = new thh[(int) a];
                    while (((long) r6) < a) {
                        thhVarArr[r6] = a(iihVar);
                        r6++;
                    }
                    return new yfh(dkg.B(thhVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new qgh("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new dgh(iihVar.f());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = iihVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new vgh(b3);
                    }
                    if (b2 == 64) {
                        iihVar.l((byte) 64);
                        byte[] n = iihVar.n();
                        int length = n.length;
                        b(b, length);
                        return new egh(rch.o(length, n));
                    }
                    if (b2 != 96) {
                        throw new qgh("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    iihVar.l((byte) 96);
                    String str = new String(iihVar.n(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new ihh(str);
                }
                long d = iihVar.d();
                if (d > 1000) {
                    throw new qgh("Parser being asked to read a large CBOR map");
                }
                b(b, d);
                int i = (int) d;
                cj9[] cj9VarArr = new cj9[i];
                thh thhVar = null;
                int i2 = 0;
                while (i2 < d) {
                    thh a2 = a(iihVar);
                    if (thhVar != null && a2.compareTo(thhVar) <= 0) {
                        throw new qm2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + thhVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    cj9VarArr[i2] = new cj9(a2, a(iihVar), r6, (byte) 28);
                    i2++;
                    thhVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                for (int i3 = 0; i3 < i; i3++) {
                    cj9 cj9Var = cj9VarArr[i3];
                    if (treeMap.containsKey((thh) cj9Var.b)) {
                        throw new qm2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((thh) cj9Var.b, (thh) cj9Var.c);
                }
                return new ehh(tlg.c(treeMap));
            } catch (IOException | RuntimeException e2) {
                throw new qgh(e2);
            }
        } catch (IOException e3) {
            throw new qgh(e3);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new qm2(vs8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new qm2(vs8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new qm2(vs8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new qm2(vs8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
