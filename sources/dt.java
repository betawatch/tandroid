// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class dt {
    public static final int a;

    static {
        Object xk9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            xk9Var = ukb.b(property);
        } catch (Throwable th) {
            xk9Var = new xk9(th);
        }
        if (xk9Var instanceof xk9) {
            xk9Var = null;
        }
        Integer num = (Integer) xk9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
