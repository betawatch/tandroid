// default package

import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class o7i {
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

    public static iz8 b(byte[] bArr) {
        UUID[] uuidArr;
        r18 r18Var = new r18(bArr);
        if (r18Var.c < 32) {
            return null;
        }
        r18Var.N(0);
        int a = r18Var.a();
        int m = r18Var.m();
        if (m != a) {
            dog.g("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = r18Var.m();
        if (m2 != 1886614376) {
            qm8.q(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = a01.e(r18Var.m());
        if (e > 1) {
            qm8.q(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(r18Var.u(), r18Var.u());
        if (e == 1) {
            int E = r18Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(r18Var.u(), r18Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = r18Var.E();
        int a2 = r18Var.a();
        if (E2 == a2) {
            byte[] bArr2 = new byte[E2];
            r18Var.k(0, E2, bArr2);
            return new iz8(uuid, e, bArr2, uuidArr);
        }
        dog.g("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
        return null;
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        iz8 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (uuid.equals(uuid2)) {
            return (byte[]) b.b;
        }
        dog.g("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
