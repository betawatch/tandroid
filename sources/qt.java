// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class qt {
    public static final int a;

    static {
        Object dn9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            dn9Var = rnb.b(property);
        } catch (Throwable th) {
            dn9Var = new dn9(th);
        }
        if (dn9Var instanceof dn9) {
            dn9Var = null;
        }
        Integer num = (Integer) dn9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
