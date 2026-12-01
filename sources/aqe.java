// default package

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class aqe implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static aqe d(byte... bArr) {
        bArr.getClass();
        pqe pqeVar = new pqe(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return xcf.a(pqeVar);
        } finally {
            try {
                pqeVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final aqe b(Class cls) {
        if (cls.isInstance(this)) {
            return (aqe) cls.cast(this);
        }
        throw new qpe(of4.r("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
