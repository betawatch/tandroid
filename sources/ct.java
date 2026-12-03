// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
