// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
