// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class l25 {
    public static final l25 b = new l25(-1);
    public final int a;

    public l25(int i) {
        if (i == -1 || i > 0) {
            this.a = i;
        } else {
            of6.i("height must be positive or -1");
            throw null;
        }
    }
}
