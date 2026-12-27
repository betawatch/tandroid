// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class lyg {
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
                throw kzg.b();
            }
            if (length > Integer.MAX_VALUE) {
                throw kzg.a();
            }
        } catch (kzg e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static sxg b(Object obj, Object obj2) {
        sxg sxgVar = (sxg) ((vng) obj);
        oxg oxgVar = (oxg) sxgVar.d(5);
        oxgVar.a(sxgVar);
        vng vngVar = (vng) obj2;
        if (oxgVar.a.getClass().isInstance(vngVar)) {
            oxgVar.a((sxg) vngVar);
            return oxgVar.e();
        }
        no6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
