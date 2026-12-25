// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ke4 {
    public final hlc a;
    public final int[] b;

    public ke4(hlc hlcVar, int... iArr) {
        if (iArr.length == 0) {
            b2e.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = hlcVar;
        this.b = iArr;
    }
}
