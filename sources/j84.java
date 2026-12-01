// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class j84 {
    public final y6c a;
    public final int[] b;

    public j84(y6c y6cVar, int... iArr) {
        if (iArr.length == 0) {
            bld.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = y6cVar;
        this.b = iArr;
    }
}
