// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class pt {
    public static final int a;

    static {
        Object cm9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            cm9Var = ylb.b(property);
        } catch (Throwable th) {
            cm9Var = new cm9(th);
        }
        if (cm9Var instanceof cm9) {
            cm9Var = null;
        }
        Integer num = (Integer) cm9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
