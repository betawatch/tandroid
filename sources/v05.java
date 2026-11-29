// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class v05 {
    public static final v05 b = new v05(-1);
    public final int a;

    public v05(int i) {
        if (i == -1 || i > 0) {
            this.a = i;
        } else {
            no5.i("height must be positive or -1");
            throw null;
        }
    }
}
