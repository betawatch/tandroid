// default package

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class mve implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static mve d(byte... bArr) {
        bArr.getClass();
        bwe bweVar = new bwe(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return wif.a(bweVar);
        } finally {
            try {
                bweVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final mve b(Class cls) {
        if (cls.isInstance(this)) {
            return (mve) cls.cast(this);
        }
        throw new cve(jo4.q("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
