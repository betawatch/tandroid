// default package

import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class svh {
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

    public static h69 b(byte[] bArr) {
        UUID[] uuidArr;
        z68 z68Var = new z68(bArr);
        if (z68Var.c < 32) {
            return null;
        }
        z68Var.N(0);
        int a = z68Var.a();
        int m = z68Var.m();
        if (m != a) {
            cdg.g("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = z68Var.m();
        if (m2 != 1886614376) {
            vs8.q(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = p01.e(z68Var.m());
        if (e > 1) {
            vs8.q(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(z68Var.u(), z68Var.u());
        if (e == 1) {
            int E = z68Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(z68Var.u(), z68Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = z68Var.E();
        int a2 = z68Var.a();
        if (E2 == a2) {
            byte[] bArr2 = new byte[E2];
            z68Var.k(0, E2, bArr2);
            return new h69(uuid, e, bArr2, uuidArr);
        }
        cdg.g("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
        return null;
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        h69 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (uuid.equals(uuid2)) {
            return (byte[]) b.b;
        }
        cdg.g("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
