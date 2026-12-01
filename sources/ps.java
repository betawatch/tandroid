// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class ps {
    public static final int a;

    static {
        Object bj9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            bj9Var = oib.b(property);
        } catch (Throwable th) {
            bj9Var = new bj9(th);
        }
        if (bj9Var instanceof bj9) {
            bj9Var = null;
        }
        Integer num = (Integer) bj9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
