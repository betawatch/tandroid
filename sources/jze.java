// default package

import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class jze {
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

    public static zz8 b(byte[] bArr) {
        UUID[] uuidArr;
        b08 b08Var = new b08(bArr);
        if (b08Var.c < 32) {
            return null;
        }
        b08Var.N(0);
        int a = b08Var.a();
        int m = b08Var.m();
        if (m != a) {
            bid.f("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = b08Var.m();
        if (m2 != 1886614376) {
            b00.p(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = az0.e(b08Var.m());
        if (e > 1) {
            b00.p(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(b08Var.u(), b08Var.u());
        if (e == 1) {
            int E = b08Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(b08Var.u(), b08Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = b08Var.E();
        int a2 = b08Var.a();
        if (E2 == a2) {
            byte[] bArr2 = new byte[E2];
            b08Var.k(0, E2, bArr2);
            return new zz8(uuid, e, bArr2, uuidArr);
        }
        bid.f("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
        return null;
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        zz8 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (uuid.equals(uuid2)) {
            return b.b;
        }
        bid.f("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
