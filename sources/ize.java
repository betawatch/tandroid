// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class ize {
    public static final Object a(ep7 ep7Var, qr8 qr8Var, Serializable serializable) {
        ep7Var.getClass();
        qr8Var.getClass();
        Object obj = ep7Var.a.get(qr8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
