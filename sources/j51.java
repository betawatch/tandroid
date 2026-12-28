// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j51 {
    public final Object a;
    public final String b;

    public j51(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final String a() {
        return "[" + this.b + ", " + m51.i(this.a.getClass()) + "]";
    }

    public final String toString() {
        return a();
    }
}
