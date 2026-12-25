// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class q61 {
    public final Object a;
    public final String b;

    public q61(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final String a() {
        return "[" + this.b + ", " + t61.i(this.a.getClass()) + "]";
    }

    public final String toString() {
        return a();
    }
}
