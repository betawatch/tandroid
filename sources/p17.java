// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class p17 {
    public final Object a;
    public final byte b;

    public p17(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof p27) {
            this.b = (byte) 2;
        } else {
            ld8.h();
            throw null;
        }
    }
}
