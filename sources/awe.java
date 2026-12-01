// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class awe {
    public static final Object a(dn7 dn7Var, po8 po8Var, Serializable serializable) {
        dn7Var.getClass();
        po8Var.getClass();
        Object obj = dn7Var.a.get(po8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
