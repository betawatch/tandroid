// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class su {
    public static final int a;

    static {
        Object tu9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            tu9Var = mwb.b(property);
        } catch (Throwable th) {
            tu9Var = new tu9(th);
        }
        if (tu9Var instanceof tu9) {
            tu9Var = null;
        }
        Integer num = (Integer) tu9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
