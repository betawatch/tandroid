// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ca4 {
    public final dcc a;
    public final int[] b;

    public ca4(dcc dccVar, int... iArr) {
        if (iArr.length == 0) {
            nqd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = dccVar;
        this.b = iArr;
    }
}
