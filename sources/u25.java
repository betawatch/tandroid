// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class u25 {
    public static final u25 b = new u25(-1);
    public final int a;

    public u25(int i) {
        if (i == -1 || i > 0) {
            this.a = i;
        } else {
            zf6.i("height must be positive or -1");
            throw null;
        }
    }
}
