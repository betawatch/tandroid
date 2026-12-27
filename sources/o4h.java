// default package

import java.math.BigInteger;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class o4h {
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

    public static byte[] b(byte[] bArr, g5c g5cVar) {
        byte[] bArr2 = g5cVar.p;
        int i = g5cVar.g;
        Pattern pattern = Utilities.a;
        if (!ConnectionsManager.native_isGoodPrime(bArr2, i)) {
            return null;
        }
        BigInteger valueOf = BigInteger.valueOf(g5cVar.g);
        a(valueOf);
        return a(valueOf.modPow(new BigInteger(1, c(bArr, g5cVar)), new BigInteger(1, g5cVar.p)));
    }

    public static byte[] c(byte[] bArr, g5c g5cVar) {
        byte[] bArr2 = g5cVar.salt1;
        byte[] q = Utilities.q(bArr2, bArr, bArr2);
        byte[] bArr3 = g5cVar.salt2;
        byte[] m = Utilities.m(Utilities.q(bArr3, q, bArr3), g5cVar.salt1);
        byte[] bArr4 = g5cVar.salt2;
        return Utilities.q(bArr4, m, bArr4);
    }

    public static w2c d(byte[] bArr, long j, byte[] bArr2, g5c g5cVar) {
        if (bArr == null || bArr2 == null || bArr2.length == 0) {
            return null;
        }
        byte[] bArr3 = g5cVar.p;
        int i = g5cVar.g;
        Pattern pattern = Utilities.a;
        if (!ConnectionsManager.native_isGoodPrime(bArr3, i)) {
            return null;
        }
        BigInteger valueOf = BigInteger.valueOf(g5cVar.g);
        byte[] a = a(valueOf);
        BigInteger bigInteger = new BigInteger(1, g5cVar.p);
        BigInteger bigInteger2 = new BigInteger(1, Utilities.q(g5cVar.p, a));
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
        byte[] o2 = Utilities.o(r3.length, g5cVar.p);
        byte[] o3 = Utilities.o(a.length, a);
        for (int i2 = 0; i2 < o2.length; i2++) {
            o2[i2] = (byte) (o3[i2] ^ o2[i2]);
        }
        w2c w2cVar = new w2c();
        w2cVar.M1 = Utilities.q(o2, Utilities.o(r5.length, g5cVar.salt1), Utilities.o(r2.length, g5cVar.salt2), a2, a3, o);
        w2cVar.A = a2;
        w2cVar.srp_id = j;
        return w2cVar;
    }
}
