// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class omi {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final ush a(jth jthVar) {
        try {
            glf e = jthVar.e();
            if (e == null) {
                throw new rrh("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = e.b;
                byte b2 = e.a;
                ?? r6 = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = jthVar.a();
                    if (a > 1000) {
                        throw new rrh("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    ush[] ushVarArr = new ush[(int) a];
                    while (((long) r6) < a) {
                        ushVarArr[r6] = a(jthVar);
                        r6++;
                    }
                    return new zqh(fvg.B(ushVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new rrh("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new erh(jthVar.f());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = jthVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new wrh(b3);
                    }
                    if (b2 == 64) {
                        jthVar.l((byte) 64);
                        byte[] n = jthVar.n();
                        int length = n.length;
                        b(b, length);
                        return new frh(tnh.o(length, n));
                    }
                    if (b2 != 96) {
                        throw new rrh("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    jthVar.l((byte) 96);
                    String str = new String(jthVar.n(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new jsh(str);
                }
                long d = jthVar.d();
                if (d > 1000) {
                    throw new rrh("Parser being asked to read a large CBOR map");
                }
                b(b, d);
                int i = (int) d;
                ubg[] ubgVarArr = new ubg[i];
                ush ushVar = null;
                int i2 = 0;
                while (i2 < d) {
                    ush a2 = a(jthVar);
                    if (ushVar != null && a2.compareTo(ushVar) <= 0) {
                        throw new ik2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + ushVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    ubgVarArr[i2] = new ubg(a2, a(jthVar), r6, (byte) 12);
                    i2++;
                    ushVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                for (int i3 = 0; i3 < i; i3++) {
                    ubg ubgVar = ubgVarArr[i3];
                    if (treeMap.containsKey((ush) ubgVar.b)) {
                        throw new ik2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((ush) ubgVar.b, (ush) ubgVar.c);
                }
                return new fsh(uwg.c(treeMap));
            } catch (IOException | RuntimeException e2) {
                throw new rrh(e2);
            }
        } catch (IOException e3) {
            throw new rrh(e3);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new ik2(qm8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new ik2(qm8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new ik2(qm8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new ik2(qm8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
