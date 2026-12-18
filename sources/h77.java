// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class h77 {
    public final Object a;
    public final byte b;

    public h77(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof h87) {
            this.b = (byte) 2;
        } else {
            ce8.d();
            throw null;
        }
    }
}
