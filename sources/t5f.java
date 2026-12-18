// default package

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class t5f implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static t5f d(byte... bArr) {
        bArr.getClass();
        i6f i6fVar = new i6f(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return huf.a(i6fVar);
        } finally {
            try {
                i6fVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final t5f b(Class cls) {
        if (cls.isInstance(this)) {
            return (t5f) cls.cast(this);
        }
        throw new j5f(ny6.n("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
