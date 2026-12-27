// default package

import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class a5h {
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

    public static hf9 b(byte[] bArr) {
        UUID[] uuidArr;
        te8 te8Var = new te8(bArr);
        if (te8Var.c < 32) {
            return null;
        }
        te8Var.N(0);
        int a = te8Var.a();
        int m = te8Var.m();
        if (m != a) {
            rmf.g("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = te8Var.m();
        if (m2 != 1886614376) {
            g19.q(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = r11.e(te8Var.m());
        if (e > 1) {
            g19.q(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(te8Var.u(), te8Var.u());
        if (e == 1) {
            int E = te8Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(te8Var.u(), te8Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = te8Var.E();
        int a2 = te8Var.a();
        if (E2 == a2) {
            byte[] bArr2 = new byte[E2];
            te8Var.k(0, E2, bArr2);
            return new hf9(uuid, e, bArr2, uuidArr);
        }
        rmf.g("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
        return null;
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        hf9 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (uuid.equals(uuid2)) {
            return (byte[]) b.b;
        }
        rmf.g("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
