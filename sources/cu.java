// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class cu {
    public static final int a;

    static {
        Object bo9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            bo9Var = pnb.b(property);
        } catch (Throwable th) {
            bo9Var = new bo9(th);
        }
        if (bo9Var instanceof bo9) {
            bo9Var = null;
        }
        Integer num = (Integer) bo9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
