// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class qt {
    public static final int a;

    static {
        Object an9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            an9Var = mnb.b(property);
        } catch (Throwable th) {
            an9Var = new an9(th);
        }
        if (an9Var instanceof an9) {
            an9Var = null;
        }
        Integer num = (Integer) an9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
