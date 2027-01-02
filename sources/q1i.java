// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class q1i {
    public static final Object a(tk7 tk7Var, hm8 hm8Var, Serializable serializable) {
        tk7Var.getClass();
        hm8Var.getClass();
        Object obj = tk7Var.a.get(hm8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
