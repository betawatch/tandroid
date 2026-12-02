// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
