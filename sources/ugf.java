// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class ugf {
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
                throw thf.b();
            }
            if (length > Integer.MAX_VALUE) {
                throw thf.a();
            }
        } catch (thf e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static bgf b(Object obj, Object obj2) {
        bgf bgfVar = (bgf) ((e6f) obj);
        xff xffVar = (xff) bgfVar.d(5);
        xffVar.a(bgfVar);
        e6f e6fVar = (e6f) obj2;
        if (xffVar.a.getClass().isInstance(e6fVar)) {
            xffVar.a((bgf) e6fVar);
            return xffVar.e();
        }
        wo6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
