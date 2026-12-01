// default package

import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class s2f {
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

    public static m29 b(byte[] bArr) {
        UUID[] uuidArr;
        n28 n28Var = new n28(bArr);
        if (n28Var.c < 32) {
            return null;
        }
        n28Var.N(0);
        int a = n28Var.a();
        int m = n28Var.m();
        if (m != a) {
            bld.f("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = n28Var.m();
        if (m2 != 1886614376) {
            m00.p(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = lz0.e(n28Var.m());
        if (e > 1) {
            m00.p(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(n28Var.u(), n28Var.u());
        if (e == 1) {
            int E = n28Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(n28Var.u(), n28Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = n28Var.E();
        int a2 = n28Var.a();
        if (E2 == a2) {
            byte[] bArr2 = new byte[E2];
            n28Var.k(0, E2, bArr2);
            return new m29(uuid, e, bArr2, uuidArr);
        }
        bld.f("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
        return null;
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        m29 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (uuid.equals(uuid2)) {
            return b.b;
        }
        bld.f("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
