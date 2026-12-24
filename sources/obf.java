// default package

import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class obf {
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

    public static u89 b(byte[] bArr) {
        UUID[] uuidArr;
        m88 m88Var = new m88(bArr);
        if (m88Var.c < 32) {
            return null;
        }
        m88Var.N(0);
        int a = m88Var.a();
        int m = m88Var.m();
        if (m != a) {
            rtd.f("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = m88Var.m();
        if (m2 != 1886614376) {
            vu8.q(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = f01.e(m88Var.m());
        if (e > 1) {
            vu8.q(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(m88Var.u(), m88Var.u());
        if (e == 1) {
            int E = m88Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(m88Var.u(), m88Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = m88Var.E();
        int a2 = m88Var.a();
        if (E2 == a2) {
            byte[] bArr2 = new byte[E2];
            m88Var.k(0, E2, bArr2);
            return new u89(uuid, e, bArr2, uuidArr);
        }
        rtd.f("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
        return null;
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        u89 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (uuid.equals(uuid2)) {
            return b.b;
        }
        rtd.f("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
