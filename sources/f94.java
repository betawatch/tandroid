// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class f94 {
    public final r7c a;
    public final int[] b;

    public f94(r7c r7cVar, int... iArr) {
        if (iArr.length == 0) {
            amd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = r7cVar;
        this.b = iArr;
    }
}
