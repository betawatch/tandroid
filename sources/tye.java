// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class tye {
    public static final Object a(ko7 ko7Var, vq8 vq8Var, Serializable serializable) {
        ko7Var.getClass();
        vq8Var.getClass();
        Object obj = ko7Var.a.get(vq8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
