// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class r1i {
    public static final Object a(in7 in7Var, hp8 hp8Var, Serializable serializable) {
        in7Var.getClass();
        hp8Var.getClass();
        Object obj = in7Var.a.get(hp8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
