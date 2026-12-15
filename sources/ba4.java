// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ba4 {
    public final zbc a;
    public final int[] b;

    public ba4(zbc zbcVar, int... iArr) {
        if (iArr.length == 0) {
            jqd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = zbcVar;
        this.b = iArr;
    }
}
