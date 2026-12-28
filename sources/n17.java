// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class n17 {
    public final Object a;
    public final byte b;

    public n17(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof o27) {
            this.b = (byte) 2;
        } else {
            q78.d();
            throw null;
        }
    }
}
