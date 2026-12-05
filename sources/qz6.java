// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qz6 {
    public final Object a;
    public final byte b;

    public qz6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof r07) {
            this.b = (byte) 2;
        } else {
            ab8.i();
            throw null;
        }
    }
}
