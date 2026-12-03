// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
