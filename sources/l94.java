// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class l94 {
    public final z9c a;
    public final int[] b;

    public l94(z9c z9cVar, int... iArr) {
        if (iArr.length == 0) {
            hod.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = z9cVar;
        this.b = iArr;
    }
}
