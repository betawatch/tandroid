// default package

import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class r2f {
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

    public static l29 b(byte[] bArr) {
        UUID[] uuidArr;
        m28 m28Var = new m28(bArr);
        if (m28Var.c < 32) {
            return null;
        }
        m28Var.N(0);
        int a = m28Var.a();
        int m = m28Var.m();
        if (m != a) {
            ald.f("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = m28Var.m();
        if (m2 != 1886614376) {
            m00.p(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = lz0.e(m28Var.m());
        if (e > 1) {
            m00.p(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(m28Var.u(), m28Var.u());
        if (e == 1) {
            int E = m28Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(m28Var.u(), m28Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = m28Var.E();
        int a2 = m28Var.a();
        if (E2 == a2) {
            byte[] bArr2 = new byte[E2];
            m28Var.k(0, E2, bArr2);
            return new l29(uuid, e, bArr2, uuidArr);
        }
        ald.f("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
        return null;
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        l29 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (uuid.equals(uuid2)) {
            return b.b;
        }
        ald.f("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
