// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class s27 {
    public final Object a;
    public final byte b;

    public s27(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof s37) {
            this.b = (byte) 2;
        } else {
            ze8.h();
            throw null;
        }
    }
}
