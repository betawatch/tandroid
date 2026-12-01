// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class ps {
    public static final int a;

    static {
        Object bj9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            bj9Var = nib.b(property);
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
