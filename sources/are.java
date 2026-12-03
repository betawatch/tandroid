// default package

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
