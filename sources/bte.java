// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class bte {
    public static final Object a(bl7 bl7Var, bm8 bm8Var, Serializable serializable) {
        bl7Var.getClass();
        bm8Var.getClass();
        Object obj = bl7Var.a.get(bm8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
