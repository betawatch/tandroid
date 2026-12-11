// default package

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class fte implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static fte d(byte... bArr) {
        bArr.getClass();
        ute uteVar = new ute(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return ogf.a(uteVar);
        } finally {
            try {
                uteVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final fte b(Class cls) {
        if (cls.isInstance(this)) {
            return (fte) cls.cast(this);
        }
        throw new vse(ah4.q("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
