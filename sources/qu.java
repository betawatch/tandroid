// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class qu {
    public static final int a;

    static {
        Object pu9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            pu9Var = fwb.b(property);
        } catch (Throwable th) {
            pu9Var = new pu9(th);
        }
        if (pu9Var instanceof pu9) {
            pu9Var = null;
        }
        Integer num = (Integer) pu9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
