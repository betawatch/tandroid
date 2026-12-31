// default package

import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class k7i {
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

    public static r29 b(byte[] bArr) {
        UUID[] uuidArr;
        h48 h48Var = new h48(bArr);
        if (h48Var.c < 32) {
            return null;
        }
        h48Var.N(0);
        int a = h48Var.a();
        int m = h48Var.m();
        if (m != a) {
            log.g("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = h48Var.m();
        if (m2 != 1886614376) {
            qp8.q(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = f01.e(h48Var.m());
        if (e > 1) {
            qp8.q(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(h48Var.u(), h48Var.u());
        if (e == 1) {
            int E = h48Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(h48Var.u(), h48Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = h48Var.E();
        int a2 = h48Var.a();
        if (E2 == a2) {
            byte[] bArr2 = new byte[E2];
            h48Var.k(0, E2, bArr2);
            return new r29(uuid, e, bArr2, uuidArr);
        }
        log.g("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
        return null;
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        r29 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (uuid.equals(uuid2)) {
            return (byte[]) b.b;
        }
        log.g("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
