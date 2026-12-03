// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class k25 {
    public static final k25 b = new k25(-1);
    public final int a;

    public k25(int i) {
        if (i == -1 || i > 0) {
            this.a = i;
        } else {
            nf6.i("height must be positive or -1");
            throw null;
        }
    }
}
