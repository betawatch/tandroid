// default package

import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class i8f {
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

    public static a79 b(byte[] bArr) {
        UUID[] uuidArr;
        v68 v68Var = new v68(bArr);
        if (v68Var.c < 32) {
            return null;
        }
        v68Var.N(0);
        int a = v68Var.a();
        int m = v68Var.m();
        if (m != a) {
            nqd.f("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = v68Var.m();
        if (m2 != 1886614376) {
            ft8.q(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = i01.e(v68Var.m());
        if (e > 1) {
            ft8.q(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(v68Var.u(), v68Var.u());
        if (e == 1) {
            int E = v68Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(v68Var.u(), v68Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = v68Var.E();
        int a2 = v68Var.a();
        if (E2 == a2) {
            byte[] bArr2 = new byte[E2];
            v68Var.k(0, E2, bArr2);
            return new a79(uuid, e, bArr2, uuidArr);
        }
        nqd.f("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
        return null;
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        a79 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (uuid.equals(uuid2)) {
            return b.b;
        }
        nqd.f("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
