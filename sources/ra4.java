// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ra4 {
    public final a0f a;
    public final int[] b;

    public ra4(a0f a0fVar, int... iArr) {
        if (iArr.length == 0) {
            tgg.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = a0fVar;
        this.b = iArr;
    }
}
