// default package

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class uye implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static uye d(byte... bArr) {
        bArr.getClass();
        jze jzeVar = new jze(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return vlf.a(jzeVar);
        } finally {
            try {
                jzeVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final uye b(Class cls) {
        if (cls.isInstance(this)) {
            return (uye) cls.cast(this);
        }
        throw new kye(ho4.q("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
