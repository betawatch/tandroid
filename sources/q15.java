// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class q15 {
    public static final q15 b = new q15(-1);
    public final int a;

    public q15(int i) {
        if (i == -1 || i > 0) {
            this.a = i;
        } else {
            te6.i("height must be positive or -1");
            throw null;
        }
    }
}
