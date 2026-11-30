// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class o74 {
    public final r5c a;
    public final int[] b;

    public o74(r5c r5cVar, int... iArr) {
        if (iArr.length == 0) {
            xjd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = r5cVar;
        this.b = iArr;
    }
}
