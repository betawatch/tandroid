// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class st {
    public static final int a;

    static {
        Object cu9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            cu9Var = jvb.b(property);
        } catch (Throwable th) {
            cu9Var = new cu9(th);
        }
        if (cu9Var instanceof cu9) {
            cu9Var = null;
        }
        Integer num = (Integer) cu9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
