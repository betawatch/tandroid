// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class qt {
    public static final int a;

    static {
        Object ap9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            ap9Var = qpb.b(property);
        } catch (Throwable th) {
            ap9Var = new ap9(th);
        }
        if (ap9Var instanceof ap9) {
            ap9Var = null;
        }
        Integer num = (Integer) ap9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
