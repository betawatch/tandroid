// default package

import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class n5f {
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

    public static u49 b(byte[] bArr) {
        UUID[] uuidArr;
        r48 r48Var = new r48(bArr);
        if (r48Var.c < 32) {
            return null;
        }
        r48Var.N(0);
        int a = r48Var.a();
        int m = r48Var.m();
        if (m != a) {
            vnd.f("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = r48Var.m();
        if (m2 != 1886614376) {
            f10.p(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = d01.e(r48Var.m());
        if (e > 1) {
            f10.p(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(r48Var.u(), r48Var.u());
        if (e == 1) {
            int E = r48Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(r48Var.u(), r48Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = r48Var.E();
        int a2 = r48Var.a();
        if (E2 == a2) {
            byte[] bArr2 = new byte[E2];
            r48Var.k(0, E2, bArr2);
            return new u49(uuid, e, bArr2, uuidArr);
        }
        vnd.f("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
        return null;
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        u49 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (uuid.equals(uuid2)) {
            return b.b;
        }
        vnd.f("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
