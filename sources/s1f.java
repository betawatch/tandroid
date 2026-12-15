// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class s1f {
    public static final Object a(eq7 eq7Var, us8 us8Var, Serializable serializable) {
        eq7Var.getClass();
        us8Var.getClass();
        Object obj = eq7Var.a.get(us8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
