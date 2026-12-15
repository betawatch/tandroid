// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class n17 {
    public final Object a;
    public final byte b;

    public n17(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof n27) {
            this.b = (byte) 2;
        } else {
            jd8.h();
            throw null;
        }
    }
}
