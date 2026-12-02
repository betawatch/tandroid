// default package

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class are implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static are d(byte... bArr) {
        bArr.getClass();
        pre preVar = new pre(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return ydf.a(preVar);
        } finally {
            try {
                preVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final are b(Class cls) {
        if (cls.isInstance(this)) {
            return (are) cls.cast(this);
        }
        throw new qqe(jg4.q("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
