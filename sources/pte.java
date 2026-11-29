// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class pte {
    public static final Object a(wl7 wl7Var, lm8 lm8Var, Serializable serializable) {
        wl7Var.getClass();
        lm8Var.getClass();
        Object obj = wl7Var.a.get(lm8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
