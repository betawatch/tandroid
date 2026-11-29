// default package

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class sne implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static sne d(byte... bArr) {
        bArr.getClass();
        hoe hoeVar = new hoe(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return maf.a(hoeVar);
        } finally {
            try {
                hoeVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final sne b(Class cls) {
        if (cls.isInstance(this)) {
            return (sne) cls.cast(this);
        }
        throw new ine(te4.q("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
