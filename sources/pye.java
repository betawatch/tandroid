// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class pye {
    public static final Object a(eo7 eo7Var, oq8 oq8Var, Serializable serializable) {
        eo7Var.getClass();
        oq8Var.getClass();
        Object obj = eo7Var.a.get(oq8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
