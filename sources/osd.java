// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class osd {
    public static final osd c;
    public static final osd d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (gtd.f) {
            d = null;
            c = null;
        } else {
            d = new osd(false, null);
            c = new osd(true, null);
        }
    }

    public osd(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
