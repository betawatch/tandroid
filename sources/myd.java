// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class myd {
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
                throw new d0e("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if ((0 - 0) + length > Integer.MAX_VALUE) {
                throw d0e.a();
            }
        } catch (d0e e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static dyd a(Object obj, Object obj2) {
        dyd dydVar = (dyd) ((qod) obj);
        byd bydVar = (byd) dydVar.a(5);
        bydVar.a(dydVar);
        qod qodVar = (qod) obj2;
        if (bydVar.a.getClass().isInstance(qodVar)) {
            bydVar.a((dyd) qodVar);
            return bydVar.c();
        }
        ei6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
