// default package

import java.math.BigInteger;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class c6h {
    public static byte[] a(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length > 256) {
            byte[] bArr = new byte[256];
            System.arraycopy(byteArray, 1, bArr, 0, 256);
            return bArr;
        }
        if (byteArray.length >= 256) {
            return byteArray;
        }
        byte[] bArr2 = new byte[256];
        System.arraycopy(byteArray, 0, bArr2, 256 - byteArray.length, byteArray.length);
        for (int i = 0; i < 256 - byteArray.length; i++) {
            bArr2[i] = 0;
        }
        return bArr2;
    }

    public static byte[] b(byte[] bArr, o6c o6cVar) {
        byte[] bArr2 = o6cVar.p;
        int i = o6cVar.g;
        Pattern pattern = Utilities.a;
        if (!ConnectionsManager.native_isGoodPrime(bArr2, i)) {
            return null;
        }
        BigInteger valueOf = BigInteger.valueOf(o6cVar.g);
        a(valueOf);
        return a(valueOf.modPow(new BigInteger(1, c(bArr, o6cVar)), new BigInteger(1, o6cVar.p)));
    }

    public static byte[] c(byte[] bArr, o6c o6cVar) {
        byte[] bArr2 = o6cVar.salt1;
        byte[] q = Utilities.q(bArr2, bArr, bArr2);
        byte[] bArr3 = o6cVar.salt2;
        byte[] m = Utilities.m(Utilities.q(bArr3, q, bArr3), o6cVar.salt1);
        byte[] bArr4 = o6cVar.salt2;
        return Utilities.q(bArr4, m, bArr4);
    }

    public static d4c d(byte[] bArr, long j, byte[] bArr2, o6c o6cVar) {
        if (bArr == null || bArr2 == null || bArr2.length == 0) {
            return null;
        }
        byte[] bArr3 = o6cVar.p;
        int i = o6cVar.g;
        Pattern pattern = Utilities.a;
        if (!ConnectionsManager.native_isGoodPrime(bArr3, i)) {
            return null;
        }
        BigInteger valueOf = BigInteger.valueOf(o6cVar.g);
        byte[] a = a(valueOf);
        BigInteger bigInteger = new BigInteger(1, o6cVar.p);
        BigInteger bigInteger2 = new BigInteger(1, Utilities.q(o6cVar.p, a));
        BigInteger bigInteger3 = new BigInteger(1, bArr);
        byte[] bArr4 = new byte[256];
        Utilities.b.nextBytes(bArr4);
        BigInteger bigInteger4 = new BigInteger(1, bArr4);
        byte[] a2 = a(valueOf.modPow(bigInteger4, bigInteger));
        BigInteger bigInteger5 = new BigInteger(1, bArr2);
        BigInteger bigInteger6 = BigInteger.ZERO;
        if (bigInteger5.compareTo(bigInteger6) <= 0 || bigInteger5.compareTo(bigInteger) >= 0) {
            return null;
        }
        byte[] a3 = a(bigInteger5);
        BigInteger bigInteger7 = new BigInteger(1, Utilities.q(a2, a3));
        if (bigInteger7.compareTo(bigInteger6) == 0) {
            return null;
        }
        BigInteger subtract = bigInteger5.subtract(bigInteger2.multiply(valueOf.modPow(bigInteger3, bigInteger)).mod(bigInteger));
        if (subtract.compareTo(bigInteger6) < 0) {
            subtract = subtract.add(bigInteger);
        }
        if (!Utilities.w(subtract, bigInteger)) {
            return null;
        }
        byte[] o = Utilities.o(r1.length, a(subtract.modPow(bigInteger4.add(bigInteger7.multiply(bigInteger3)), bigInteger)));
        byte[] o2 = Utilities.o(r3.length, o6cVar.p);
        byte[] o3 = Utilities.o(a.length, a);
        for (int i2 = 0; i2 < o2.length; i2++) {
            o2[i2] = (byte) (o3[i2] ^ o2[i2]);
        }
        d4c d4cVar = new d4c();
        d4cVar.M1 = Utilities.q(o2, Utilities.o(r5.length, o6cVar.salt1), Utilities.o(r2.length, o6cVar.salt2), a2, a3, o);
        d4cVar.A = a2;
        d4cVar.srp_id = j;
        return d4cVar;
    }
}
