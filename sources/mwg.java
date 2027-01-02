// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class mwg {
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
                throw new cyg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if ((0 - 0) + length > Integer.MAX_VALUE) {
                throw cyg.a();
            }
        } catch (cyg e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static dwg a(Object obj, Object obj2) {
        dwg dwgVar = (dwg) ((tmg) obj);
        bwg bwgVar = (bwg) dwgVar.a(5);
        bwgVar.a(dwgVar);
        tmg tmgVar = (tmg) obj2;
        if (bwgVar.a.getClass().isInstance(tmgVar)) {
            bwgVar.a((dwg) tmgVar);
            return bwgVar.c();
        }
        ld6.l("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
