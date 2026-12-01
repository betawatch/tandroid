// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class qye {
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
                throw pze.b();
            }
            if (length > Integer.MAX_VALUE) {
                throw pze.a();
            }
        } catch (pze e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static xxe b(Object obj, Object obj2) {
        xxe xxeVar = (xxe) ((zne) obj);
        txe txeVar = (txe) xxeVar.d(5);
        txeVar.a(xxeVar);
        zne zneVar = (zne) obj2;
        if (txeVar.a.getClass().isInstance(zneVar)) {
            txeVar.a((xxe) zneVar);
            return txeVar.e();
        }
        te6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
