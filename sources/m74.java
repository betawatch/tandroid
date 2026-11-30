// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class m74 {
    public final k4c a;
    public final int[] b;

    public m74(k4c k4cVar, int... iArr) {
        if (iArr.length == 0) {
            bid.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = k4cVar;
        this.b = iArr;
    }
}
