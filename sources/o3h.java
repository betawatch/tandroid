// default package

import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class o3h {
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

    public static he9 b(byte[] bArr) {
        UUID[] uuidArr;
        td8 td8Var = new td8(bArr);
        if (td8Var.c < 32) {
            return null;
        }
        td8Var.N(0);
        int a = td8Var.a();
        int m = td8Var.m();
        if (m != a) {
            flf.g("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = td8Var.m();
        if (m2 != 1886614376) {
            g09.q(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = q11.e(td8Var.m());
        if (e > 1) {
            g09.q(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(td8Var.u(), td8Var.u());
        if (e == 1) {
            int E = td8Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(td8Var.u(), td8Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = td8Var.E();
        int a2 = td8Var.a();
        if (E2 == a2) {
            byte[] bArr2 = new byte[E2];
            td8Var.k(0, E2, bArr2);
            return new he9(uuid, e, bArr2, uuidArr);
        }
        flf.g("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
        return null;
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        he9 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (uuid.equals(uuid2)) {
            return (byte[]) b.b;
        }
        flf.g("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
