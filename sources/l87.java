// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class l87 {
    public final Object a;
    public final byte b;

    public l87(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof l97) {
            this.b = (byte) 2;
        } else {
            lf8.d();
            throw null;
        }
    }
}
