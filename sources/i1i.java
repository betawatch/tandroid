// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class i1i {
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
                throw i2i.b();
            }
            if (length > Integer.MAX_VALUE) {
                throw i2i.a();
            }
        } catch (i2i e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static p0i b(Object obj, Object obj2) {
        p0i p0iVar = (p0i) ((sqh) obj);
        l0i l0iVar = (l0i) p0iVar.d(5);
        l0iVar.a(p0iVar);
        sqh sqhVar = (sqh) obj2;
        if (l0iVar.a.getClass().isInstance(sqhVar)) {
            l0iVar.a((p0i) sqhVar);
            return l0iVar.e();
        }
        ld6.l("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
