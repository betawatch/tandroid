// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ocf {
    public static final Object a(fw7 fw7Var, nz8 nz8Var, Serializable serializable) {
        fw7Var.getClass();
        nz8Var.getClass();
        Object obj = fw7Var.a.get(nz8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
