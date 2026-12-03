// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ez6 {
    public final Object a;
    public final byte b;

    public ez6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof f07) {
            this.b = (byte) 2;
        } else {
            yf8.d();
            throw null;
        }
    }
}
