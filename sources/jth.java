// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class jth {
    public static final Object a(nr7 nr7Var, eu8 eu8Var, Serializable serializable) {
        nr7Var.getClass();
        eu8Var.getClass();
        Object obj = nr7Var.a.get(eu8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
