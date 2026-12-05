// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class pff {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final pse a(ete eteVar) {
        try {
            mlc d = eteVar.d();
            if (d == null) {
                throw new mre("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = d.b;
                byte b2 = d.a;
                ?? r6 = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = eteVar.a();
                    if (a > 1000) {
                        throw new mre("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    pse[] pseVarArr = new pse[(int) a];
                    while (((long) r6) < a) {
                        pseVarArr[r6] = a(eteVar);
                        r6++;
                    }
                    return new uqe(wud.B(pseVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new mre("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new zqe(eteVar.e());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = eteVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new rre(b3);
                    }
                    if (b2 == 64) {
                        eteVar.h((byte) 64);
                        byte[] j = eteVar.j();
                        int length = j.length;
                        b(b, length);
                        return new are(mne.o(length, j));
                    }
                    if (b2 != 96) {
                        throw new mre("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    eteVar.h((byte) 96);
                    String str = new String(eteVar.j(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new ese(str);
                }
                long c = eteVar.c();
                if (c > 1000) {
                    throw new mre("Parser being asked to read a large CBOR map");
                }
                b(b, c);
                int i = (int) c;
                dkb[] dkbVarArr = new dkb[i];
                pse pseVar = null;
                int i2 = 0;
                while (i2 < c) {
                    pse a2 = a(eteVar);
                    if (pseVar != null && a2.compareTo(pseVar) <= 0) {
                        throw new nm2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + pseVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    dkbVarArr[i2] = new dkb(a2, a(eteVar), r6, (byte) 19);
                    i2++;
                    pseVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                for (int i3 = 0; i3 < i; i3++) {
                    dkb dkbVar = dkbVarArr[i3];
                    if (treeMap.containsKey((pse) dkbVar.b)) {
                        throw new nm2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((pse) dkbVar.b, (pse) dkbVar.c);
                }
                return new ase(mwd.c(treeMap));
            } catch (IOException | RuntimeException e) {
                throw new mre(e);
            }
        } catch (IOException e2) {
            throw new mre(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new nm2(xq8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new nm2(xq8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new nm2(xq8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new nm2(xq8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
