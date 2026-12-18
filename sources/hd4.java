// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hd4 {
    public final nkc a;
    public final int[] b;

    public hd4(nkc nkcVar, int... iArr) {
        if (iArr.length == 0) {
            v0e.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = nkcVar;
        this.b = iArr;
    }
}
