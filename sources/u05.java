// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class u05 {
    public static final u05 b = new u05(-1);
    public final int a;

    public u05(int i) {
        if (i == -1 || i > 0) {
            this.a = i;
        } else {
            wd6.i("height must be positive or -1");
            throw null;
        }
    }
}
