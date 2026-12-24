// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class bff {
    public static final Object a(qx7 qx7Var, a19 a19Var, Serializable serializable) {
        qx7Var.getClass();
        a19Var.getClass();
        Object obj = qx7Var.a.get(a19Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
