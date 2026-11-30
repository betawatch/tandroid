// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class qs {
    public static final int a;

    static {
        Object xh9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            xh9Var = ihb.b(property);
        } catch (Throwable th) {
            xh9Var = new xh9(th);
        }
        if (xh9Var instanceof xh9) {
            xh9Var = null;
        }
        Integer num = (Integer) xh9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
