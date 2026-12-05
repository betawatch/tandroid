// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ru5 implements k39, v8a {
    public final Object a;

    public /* synthetic */ ru5(Object obj) {
        this.a = obj;
    }

    public static ru5 a(Object obj) {
        if (obj != null) {
            return new ru5(obj);
        }
        b8d.i("instance cannot be null");
        return null;
    }

    @Override // l39
    public final Object get() {
        return this.a;
    }
}
