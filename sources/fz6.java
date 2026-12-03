// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class fz6 {
    public final Object a;
    public final byte b;

    public fz6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof g07) {
            this.b = (byte) 2;
        } else {
            zf8.d();
            throw null;
        }
    }
}
