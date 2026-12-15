// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class g1f {
    public static final Object a(aq7 aq7Var, qs8 qs8Var, Serializable serializable) {
        aq7Var.getClass();
        qs8Var.getClass();
        Object obj = aq7Var.a.get(qs8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
