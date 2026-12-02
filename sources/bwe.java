// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class bwe {
    public static final Object a(dn7 dn7Var, qo8 qo8Var, Serializable serializable) {
        dn7Var.getClass();
        qo8Var.getClass();
        Object obj = dn7Var.a.get(qo8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
