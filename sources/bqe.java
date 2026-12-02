// default package

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class bqe implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static bqe d(byte... bArr) {
        bArr.getClass();
        qqe qqeVar = new qqe(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return ycf.a(qqeVar);
        } finally {
            try {
                qqeVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final bqe b(Class cls) {
        if (cls.isInstance(this)) {
            return (bqe) cls.cast(this);
        }
        throw new rpe(nf4.r("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
