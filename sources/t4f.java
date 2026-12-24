// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class t4f {
    public static final Object a(ir7 ir7Var, mu8 mu8Var, Serializable serializable) {
        ir7Var.getClass();
        mu8Var.getClass();
        Object obj = ir7Var.a.get(mu8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
