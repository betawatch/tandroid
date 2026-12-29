// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class buh {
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
                throw bvh.b();
            }
            if (length > Integer.MAX_VALUE) {
                throw bvh.a();
            }
        } catch (bvh e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static ith b(Object obj, Object obj2) {
        ith ithVar = (ith) ((ljh) obj);
        eth ethVar = (eth) ithVar.d(5);
        ethVar.a(ithVar);
        ljh ljhVar = (ljh) obj2;
        if (ethVar.a.getClass().isInstance(ljhVar)) {
            ethVar.a((ith) ljhVar);
            return ethVar.e();
        }
        ej6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
