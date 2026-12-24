// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class s87 {
    public final Object a;
    public final byte b;

    public s87(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof t97) {
            this.b = (byte) 2;
        } else {
            qf8.d();
            throw null;
        }
    }
}
