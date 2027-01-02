// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class du {
    public static final int a;

    static {
        Object te9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            te9Var = xab.b(property);
        } catch (Throwable th) {
            te9Var = new te9(th);
        }
        if (te9Var instanceof te9) {
            te9Var = null;
        }
        Integer num = (Integer) te9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
