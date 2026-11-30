// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class nxe {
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
                throw mye.b();
            }
            if (length > Integer.MAX_VALUE) {
                throw mye.a();
            }
        } catch (mye e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static uwe b(Object obj, Object obj2) {
        uwe uweVar = (uwe) ((wme) obj);
        qwe qweVar = (qwe) uweVar.d(5);
        qweVar.a(uweVar);
        wme wmeVar = (wme) obj2;
        if (qweVar.a.getClass().isInstance(wmeVar)) {
            qweVar.a((uwe) wmeVar);
            return qweVar.e();
        }
        wd6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
