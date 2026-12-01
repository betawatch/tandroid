// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class my6 {
    public final Object a;
    public final byte b;

    public my6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof nz6) {
            this.b = (byte) 2;
        } else {
            ze8.d();
            throw null;
        }
    }
}
