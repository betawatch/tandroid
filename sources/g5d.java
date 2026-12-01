// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class g5d implements Comparable {
    public final int a;
    public final c5d b;

    public g5d(int i, c5d c5dVar) {
        this.a = i;
        this.b = c5dVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((g5d) obj).a);
    }
}
