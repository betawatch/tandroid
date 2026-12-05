// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class r41 {
    public final Object a;
    public final String b;

    public r41(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final String a() {
        return "[" + this.b + ", " + u41.i(this.a.getClass()) + "]";
    }

    public final String toString() {
        return a();
    }
}
