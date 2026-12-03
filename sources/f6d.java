// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class f6d implements Comparable {
    public final int a;
    public final b6d b;

    public f6d(int i, b6d b6dVar) {
        this.a = i;
        this.b = b6dVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((f6d) obj).a);
    }
}
