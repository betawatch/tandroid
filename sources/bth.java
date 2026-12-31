// default package

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class bth implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static bth d(byte... bArr) {
        bArr.getClass();
        qth qthVar = new qth(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return gli.a(qthVar);
        } finally {
            try {
                qthVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final bth b(Class cls) {
        if (cls.isInstance(this)) {
            return (bth) cls.cast(this);
        }
        throw new rsh(zo6.p("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
