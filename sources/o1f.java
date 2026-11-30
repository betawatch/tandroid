// default package

import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class o1f {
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

    public static i19 b(byte[] bArr) {
        UUID[] uuidArr;
        i18 i18Var = new i18(bArr);
        if (i18Var.c < 32) {
            return null;
        }
        i18Var.N(0);
        int a = i18Var.a();
        int m = i18Var.m();
        if (m != a) {
            xjd.f("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = i18Var.m();
        if (m2 != 1886614376) {
            b00.p(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = az0.e(i18Var.m());
        if (e > 1) {
            b00.p(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(i18Var.u(), i18Var.u());
        if (e == 1) {
            int E = i18Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(i18Var.u(), i18Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = i18Var.E();
        int a2 = i18Var.a();
        if (E2 == a2) {
            byte[] bArr2 = new byte[E2];
            i18Var.k(0, E2, bArr2);
            return new i19(uuid, e, bArr2, uuidArr);
        }
        xjd.f("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
        return null;
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        i19 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (uuid.equals(uuid2)) {
            return b.b;
        }
        xjd.f("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
