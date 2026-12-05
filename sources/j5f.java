// default package

import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class j5f {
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

    public static l49 b(byte[] bArr) {
        UUID[] uuidArr;
        l48 l48Var = new l48(bArr);
        if (l48Var.c < 32) {
            return null;
        }
        l48Var.N(0);
        int a = l48Var.a();
        int m = l48Var.m();
        if (m != a) {
            qnd.f("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = l48Var.m();
        if (m2 != 1886614376) {
            a10.p(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = yz0.e(l48Var.m());
        if (e > 1) {
            a10.p(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(l48Var.u(), l48Var.u());
        if (e == 1) {
            int E = l48Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(l48Var.u(), l48Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = l48Var.E();
        int a2 = l48Var.a();
        if (E2 == a2) {
            byte[] bArr2 = new byte[E2];
            l48Var.k(0, E2, bArr2);
            return new l49(uuid, e, bArr2, uuidArr);
        }
        qnd.f("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
        return null;
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        l49 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (uuid.equals(uuid2)) {
            return b.b;
        }
        qnd.f("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
