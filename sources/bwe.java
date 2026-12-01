// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
