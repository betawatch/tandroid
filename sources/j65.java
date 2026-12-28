// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class j65 {
    public static final j65 b = new j65(-1);
    public final int a;

    public j65(int i) {
        if (i == -1 || i > 0) {
            this.a = i;
        } else {
            ji6.l("height must be positive or -1");
            throw null;
        }
    }
}
