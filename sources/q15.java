// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
