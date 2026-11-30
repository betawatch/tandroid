// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class qs {
    public static final int a;

    static {
        Object qg9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            qg9Var = bgb.b(property);
        } catch (Throwable th) {
            qg9Var = new qg9(th);
        }
        if (qg9Var instanceof qg9) {
            qg9Var = null;
        }
        Integer num = (Integer) qg9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
