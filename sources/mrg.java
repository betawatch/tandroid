// default package

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class mrg implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static mrg d(byte... bArr) {
        bArr.getClass();
        bsg bsgVar = new bsg(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return igh.a(bsgVar);
        } finally {
            try {
                bsgVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final mrg b(Class cls) {
        if (cls.isInstance(this)) {
            return (mrg) cls.cast(this);
        }
        throw new crg(qz6.o("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
