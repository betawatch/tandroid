// default package

import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class izh {
    public static byte[] a(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length << 4) + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(length);
        allocate.putInt(length);
        allocate.putInt(1886614376);
        allocate.putInt(uuidArr != null ? 16777216 : 0);
        allocate.putLong(uuid.getMostSignificantBits());
        allocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            allocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                allocate.putLong(uuid2.getMostSignificantBits());
                allocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            allocate.putInt(0);
        } else {
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        }
        return allocate.array();
    }

    public static a89 b(byte[] bArr) {
        UUID[] uuidArr;
        r88 r88Var = new r88(bArr);
        if (r88Var.c < 32) {
            return null;
        }
        r88Var.N(0);
        int a = r88Var.a();
        int m = r88Var.m();
        if (m != a) {
            tgg.g("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = r88Var.m();
        if (m2 != 1886614376) {
            nu8.q(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = q01.e(r88Var.m());
        if (e > 1) {
            nu8.q(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(r88Var.u(), r88Var.u());
        if (e == 1) {
            int E = r88Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(r88Var.u(), r88Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = r88Var.E();
        int a2 = r88Var.a();
        if (E2 == a2) {
            byte[] bArr2 = new byte[E2];
            r88Var.k(0, E2, bArr2);
            return new a89(uuid, e, bArr2, uuidArr);
        }
        tgg.g("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
        return null;
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        a89 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (uuid.equals(uuid2)) {
            return (byte[]) b.b;
        }
        tgg.g("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
