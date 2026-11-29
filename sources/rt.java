// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class rt {
    public static final int a;

    static {
        Object ah9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            ah9Var = lgb.b(property);
        } catch (Throwable th) {
            ah9Var = new ah9(th);
        }
        if (ah9Var instanceof ah9) {
            ah9Var = null;
        }
        Integer num = (Integer) ah9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
