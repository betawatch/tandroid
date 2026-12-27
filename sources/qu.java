// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class qu {
    public static final int a;

    static {
        Object ov9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            ov9Var = dxb.b(property);
        } catch (Throwable th) {
            ov9Var = new ov9(th);
        }
        if (ov9Var instanceof ov9) {
            ov9Var = null;
        }
        Integer num = (Integer) ov9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
