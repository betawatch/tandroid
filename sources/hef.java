// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class hef {
    public static final Object a(cx7 cx7Var, b09 b09Var, Serializable serializable) {
        cx7Var.getClass();
        b09Var.getClass();
        Object obj = cx7Var.a.get(b09Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
