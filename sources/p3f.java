// default package

import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class p3f {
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

    public static c39 b(byte[] bArr) {
        UUID[] uuidArr;
        c38 c38Var = new c38(bArr);
        if (c38Var.c < 32) {
            return null;
        }
        c38Var.N(0);
        int a = c38Var.a();
        int m = c38Var.m();
        if (m != a) {
            amd.f("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = c38Var.m();
        if (m2 != 1886614376) {
            z00.p(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = xz0.e(c38Var.m());
        if (e > 1) {
            z00.p(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(c38Var.u(), c38Var.u());
        if (e == 1) {
            int E = c38Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(c38Var.u(), c38Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = c38Var.E();
        int a2 = c38Var.a();
        if (E2 == a2) {
            byte[] bArr2 = new byte[E2];
            c38Var.k(0, E2, bArr2);
            return new c39(uuid, e, bArr2, uuidArr);
        }
        amd.f("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
        return null;
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        c39 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (uuid.equals(uuid2)) {
            return b.b;
        }
        amd.f("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
