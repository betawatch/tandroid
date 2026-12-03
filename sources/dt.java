// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class dt {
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
