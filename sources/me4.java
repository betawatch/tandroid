// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class me4 {
    public final rmc a;
    public final int[] b;

    public me4(rmc rmcVar, int... iArr) {
        if (iArr.length == 0) {
            j3e.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = rmcVar;
        this.b = iArr;
    }
}
