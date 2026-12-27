// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ixg {
    public static final Object a(yw7 yw7Var, xz8 xz8Var, Serializable serializable) {
        yw7Var.getClass();
        xz8Var.getClass();
        Object obj = yw7Var.a.get(xz8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
