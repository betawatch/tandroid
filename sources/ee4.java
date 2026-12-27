// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ee4 {
    public final i4e a;
    public final int[] b;

    public ee4(i4e i4eVar, int... iArr) {
        if (iArr.length == 0) {
            flf.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = i4eVar;
        this.b = iArr;
    }
}
