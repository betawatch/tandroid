// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class cu {
    public static final int a;

    static {
        Object im9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            im9Var = plb.b(property);
        } catch (Throwable th) {
            im9Var = new im9(th);
        }
        if (im9Var instanceof im9) {
            im9Var = null;
        }
        Integer num = (Integer) im9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
