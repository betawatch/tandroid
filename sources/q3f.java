// default package

import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class q3f {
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

    public static d39 b(byte[] bArr) {
        UUID[] uuidArr;
        d38 d38Var = new d38(bArr);
        if (d38Var.c < 32) {
            return null;
        }
        d38Var.N(0);
        int a = d38Var.a();
        int m = d38Var.m();
        if (m != a) {
            bmd.f("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = d38Var.m();
        if (m2 != 1886614376) {
            z00.p(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = xz0.e(d38Var.m());
        if (e > 1) {
            z00.p(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(d38Var.u(), d38Var.u());
        if (e == 1) {
            int E = d38Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(d38Var.u(), d38Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = d38Var.E();
        int a2 = d38Var.a();
        if (E2 == a2) {
            byte[] bArr2 = new byte[E2];
            d38Var.k(0, E2, bArr2);
            return new d39(uuid, e, bArr2, uuidArr);
        }
        bmd.f("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
        return null;
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        d39 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (uuid.equals(uuid2)) {
            return b.b;
        }
        bmd.f("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
