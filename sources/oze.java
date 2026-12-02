// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class oze {
    public static final Charset a = Charset.forName("UTF-8");
    public static final byte[] b;

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        b = bArr;
        ByteBuffer.wrap(bArr);
        int length = bArr.length;
        try {
            if (length < 0) {
                throw n0f.b();
            }
            if (length > Integer.MAX_VALUE) {
                throw n0f.a();
            }
        } catch (n0f e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static vye b(Object obj, Object obj2) {
        vye vyeVar = (vye) ((yoe) obj);
        rye ryeVar = (rye) vyeVar.d(5);
        ryeVar.a(vyeVar);
        yoe yoeVar = (yoe) obj2;
        if (ryeVar.a.getClass().isInstance(yoeVar)) {
            ryeVar.a((vye) yoeVar);
            return ryeVar.e();
        }
        of6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
