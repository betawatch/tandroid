// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class j84 {
    public final y6c a;
    public final int[] b;

    public j84(y6c y6cVar, int... iArr) {
        if (iArr.length == 0) {
            bld.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = y6cVar;
        this.b = iArr;
    }
}
