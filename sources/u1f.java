// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class u1f {
    public static final Object a(gq7 gq7Var, ws8 ws8Var, Serializable serializable) {
        gq7Var.getClass();
        ws8Var.getClass();
        Object obj = gq7Var.a.get(ws8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
