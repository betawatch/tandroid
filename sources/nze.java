// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class nze {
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
                throw m0f.b();
            }
            if (length > Integer.MAX_VALUE) {
                throw m0f.a();
            }
        } catch (m0f e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static uye b(Object obj, Object obj2) {
        uye uyeVar = (uye) ((xoe) obj);
        qye qyeVar = (qye) uyeVar.d(5);
        qyeVar.a(uyeVar);
        xoe xoeVar = (xoe) obj2;
        if (qyeVar.a.getClass().isInstance(xoeVar)) {
            qyeVar.a((uye) xoeVar);
            return qyeVar.e();
        }
        nf6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
