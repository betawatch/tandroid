// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class e94 {
    public final q7c a;
    public final int[] b;

    public e94(q7c q7cVar, int... iArr) {
        if (iArr.length == 0) {
            amd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = q7cVar;
        this.b = iArr;
    }
}
