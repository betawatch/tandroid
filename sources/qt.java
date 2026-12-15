// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class qt {
    public static final int a;

    static {
        Object bn9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            bn9Var = pnb.b(property);
        } catch (Throwable th) {
            bn9Var = new bn9(th);
        }
        if (bn9Var instanceof bn9) {
            bn9Var = null;
        }
        Integer num = (Integer) bn9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
