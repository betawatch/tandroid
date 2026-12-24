// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class su {
    public static final int a;

    static {
        Object tv9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            tv9Var = kxb.b(property);
        } catch (Throwable th) {
            tv9Var = new tv9(th);
        }
        if (tv9Var instanceof tv9) {
            tv9Var = null;
        }
        Integer num = (Integer) tv9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
