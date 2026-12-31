// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class p1i {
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
                throw p2i.b();
            }
            if (length > Integer.MAX_VALUE) {
                throw p2i.a();
            }
        } catch (p2i e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static w0i b(Object obj, Object obj2) {
        w0i w0iVar = (w0i) ((zqh) obj);
        s0i s0iVar = (s0i) w0iVar.d(5);
        s0iVar.a(w0iVar);
        zqh zqhVar = (zqh) obj2;
        if (s0iVar.a.getClass().isInstance(zqhVar)) {
            s0iVar.a((w0i) zqhVar);
            return s0iVar.e();
        }
        qf6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
