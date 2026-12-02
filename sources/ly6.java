// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ly6 {
    public final Object a;
    public final byte b;

    public ly6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof mz6) {
            this.b = (byte) 2;
        } else {
            af8.d();
            throw null;
        }
    }
}
