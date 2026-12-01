// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
