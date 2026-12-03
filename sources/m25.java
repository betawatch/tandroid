// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class m25 {
    public static final m25 b = new m25(-1);
    public final int a;

    public m25(int i) {
        if (i == -1 || i > 0) {
            this.a = i;
        } else {
            pf6.i("height must be positive or -1");
            throw null;
        }
    }
}
