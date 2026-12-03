// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
