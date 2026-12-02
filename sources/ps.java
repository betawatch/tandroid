// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
