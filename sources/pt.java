// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class pt {
    public static final int a;

    static {
        Object ul9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            ul9Var = tlb.b(property);
        } catch (Throwable th) {
            ul9Var = new ul9(th);
        }
        if (ul9Var instanceof ul9) {
            ul9Var = null;
        }
        Integer num = (Integer) ul9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
