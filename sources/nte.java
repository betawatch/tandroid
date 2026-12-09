// default package

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class nte implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static nte d(byte... bArr) {
        bArr.getClass();
        cue cueVar = new cue(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return wgf.a(cueVar);
        } finally {
            try {
                cueVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final nte b(Class cls) {
        if (cls.isInstance(this)) {
            return (nte) cls.cast(this);
        }
        throw new dte(bh4.q("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
