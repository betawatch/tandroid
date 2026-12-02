// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
