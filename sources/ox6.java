// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ox6 {
    public final Object a;
    public final byte b;

    public ox6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof oy6) {
            this.b = (byte) 2;
        } else {
            vd8.d();
            throw null;
        }
    }
}
