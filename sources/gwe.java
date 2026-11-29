// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class gwe {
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
                throw fxe.b();
            }
            if (length > Integer.MAX_VALUE) {
                throw fxe.a();
            }
        } catch (fxe e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static nve b(Object obj, Object obj2) {
        nve nveVar = (nve) ((qle) obj);
        jve jveVar = (jve) nveVar.d(5);
        jveVar.a(nveVar);
        qle qleVar = (qle) obj2;
        if (jveVar.a.getClass().isInstance(qleVar)) {
            jveVar.a((nve) qleVar);
            return jveVar.e();
        }
        no5.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
