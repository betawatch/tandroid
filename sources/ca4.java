// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ca4 {
    public final bcc a;
    public final int[] b;

    public ca4(bcc bccVar, int... iArr) {
        if (iArr.length == 0) {
            lqd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = bccVar;
        this.b = iArr;
    }
}
