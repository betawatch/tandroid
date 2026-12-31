// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class du {
    public static final int a;

    static {
        Object oi9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            oi9Var = ggb.b(property);
        } catch (Throwable th) {
            oi9Var = new oi9(th);
        }
        if (oi9Var instanceof oi9) {
            oi9Var = null;
        }
        Integer num = (Integer) oi9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
