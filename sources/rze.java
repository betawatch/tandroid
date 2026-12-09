// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class rze {
    public static final Object a(rp7 rp7Var, as8 as8Var, Serializable serializable) {
        rp7Var.getClass();
        as8Var.getClass();
        Object obj = rp7Var.a.get(as8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
