// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qa4 {
    public final wwe a;
    public final int[] b;

    public qa4(wwe wweVar, int... iArr) {
        if (iArr.length == 0) {
            cdg.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = wweVar;
        this.b = iArr;
    }
}
