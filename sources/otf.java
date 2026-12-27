// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class otf {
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
                throw new fvf("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if ((0 - 0) + length > Integer.MAX_VALUE) {
                throw fvf.a();
            }
        } catch (fvf e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static ftf a(Object obj, Object obj2) {
        ftf ftfVar = (ftf) ((sjf) obj);
        dtf dtfVar = (dtf) ftfVar.a(5);
        dtfVar.a(ftfVar);
        sjf sjfVar = (sjf) obj2;
        if (dtfVar.a.getClass().isInstance(sjfVar)) {
            dtfVar.a((ftf) sjfVar);
            return dtfVar.c();
        }
        no6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
