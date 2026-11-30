// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class uve {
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
                throw twe.b();
            }
            if (length > Integer.MAX_VALUE) {
                throw twe.a();
            }
        } catch (twe e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static bve b(Object obj, Object obj2) {
        bve bveVar = (bve) ((ele) obj);
        xue xueVar = (xue) bveVar.d(5);
        xueVar.a(bveVar);
        ele eleVar = (ele) obj2;
        if (xueVar.a.getClass().isInstance(eleVar)) {
            xueVar.a((bve) eleVar);
            return xueVar.e();
        }
        kr5.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
