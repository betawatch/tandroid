// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class jt {
    public static final int a;

    static {
        Object il9Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            il9Var = clb.b(property);
        } catch (Throwable th) {
            il9Var = new il9(th);
        }
        if (il9Var instanceof il9) {
            il9Var = null;
        }
        Integer num = (Integer) il9Var;
        a = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}
