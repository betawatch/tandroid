// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
