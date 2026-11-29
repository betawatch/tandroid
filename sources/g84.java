// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class g84 {
    public final u4c a;
    public final int[] b;

    public g84(u4c u4cVar, int... iArr) {
        if (iArr.length == 0) {
            rid.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = u4cVar;
        this.b = iArr;
    }
}
