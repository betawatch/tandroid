// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class ct {
    public static final int a;

    static {
        Object qj9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            qj9Var = gjb.b(property);
        } catch (Throwable th) {
            qj9Var = new qj9(th);
        }
        if (qj9Var instanceof qj9) {
            qj9Var = null;
        }
        Integer num = (Integer) qj9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
