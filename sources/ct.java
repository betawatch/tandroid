// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class ct {
    public static final int a;

    static {
        Object rj9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            rj9Var = hjb.b(property);
        } catch (Throwable th) {
            rj9Var = new rj9(th);
        }
        if (rj9Var instanceof rj9) {
            rj9Var = null;
        }
        Integer num = (Integer) rj9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
