// default package

import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class u7f {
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

    public static u69 b(byte[] bArr) {
        UUID[] uuidArr;
        p68 p68Var = new p68(bArr);
        if (p68Var.c < 32) {
            return null;
        }
        p68Var.N(0);
        int a = p68Var.a();
        int m = p68Var.m();
        if (m != a) {
            zpd.f("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = p68Var.m();
        if (m2 != 1886614376) {
            zs8.q(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = i01.e(p68Var.m());
        if (e > 1) {
            zs8.q(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(p68Var.u(), p68Var.u());
        if (e == 1) {
            int E = p68Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(p68Var.u(), p68Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = p68Var.E();
        int a2 = p68Var.a();
        if (E2 == a2) {
            byte[] bArr2 = new byte[E2];
            p68Var.k(0, E2, bArr2);
            return new u69(uuid, e, bArr2, uuidArr);
        }
        zpd.f("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
        return null;
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        u69 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (uuid.equals(uuid2)) {
            return b.b;
        }
        zpd.f("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
