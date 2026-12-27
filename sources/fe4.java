// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fe4 {
    public final v5e a;
    public final int[] b;

    public fe4(v5e v5eVar, int... iArr) {
        if (iArr.length == 0) {
            rmf.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = v5eVar;
        this.b = iArr;
    }
}
