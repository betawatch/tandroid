// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class u4f {
    public static final Object a(ir7 ir7Var, mu8 mu8Var, Serializable serializable) {
        ir7Var.getClass();
        mu8Var.getClass();
        Object obj = ir7Var.a.get(mu8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
