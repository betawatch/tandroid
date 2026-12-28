// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class sph {
    public static final Object a(iq7 iq7Var, ms8 ms8Var, Serializable serializable) {
        iq7Var.getClass();
        ms8Var.getClass();
        Object obj = iq7Var.a.get(ms8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
