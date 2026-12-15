// default package

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class kve implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static kve d(byte... bArr) {
        bArr.getClass();
        zve zveVar = new zve(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return uif.a(zveVar);
        } finally {
            try {
                zveVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final kve b(Class cls) {
        if (cls.isInstance(this)) {
            return (kve) cls.cast(this);
        }
        throw new ave(jo4.q("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
