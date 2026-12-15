// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class q1f {
    public static final Object a(dq7 dq7Var, ts8 ts8Var, Serializable serializable) {
        dq7Var.getClass();
        ts8Var.getClass();
        Object obj = dq7Var.a.get(ts8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
