// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class i7f {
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
                throw h8f.b();
            }
            if (length > Integer.MAX_VALUE) {
                throw h8f.a();
            }
        } catch (h8f e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static p6f b(Object obj, Object obj2) {
        p6f p6fVar = (p6f) ((swe) obj);
        l6f l6fVar = (l6f) p6fVar.d(5);
        l6fVar.a(p6fVar);
        swe sweVar = (swe) obj2;
        if (l6fVar.a.getClass().isInstance(sweVar)) {
            l6fVar.a((p6f) sweVar);
            return l6fVar.e();
        }
        vi6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
