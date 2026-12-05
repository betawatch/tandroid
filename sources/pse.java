// default package

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class pse implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static pse d(byte... bArr) {
        bArr.getClass();
        ete eteVar = new ete(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return pff.a(eteVar);
        } finally {
            try {
                eteVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final pse b(Class cls) {
        if (cls.isInstance(this)) {
            return (pse) cls.cast(this);
        }
        throw new fse(tg4.r("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
