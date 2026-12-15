// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class qt {
    public static final int a;

    static {
        Object xm9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            xm9Var = fnb.b(property);
        } catch (Throwable th) {
            xm9Var = new xm9(th);
        }
        if (xm9Var instanceof xm9) {
            xm9Var = null;
        }
        Integer num = (Integer) xm9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
