// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class g6d implements Comparable {
    public final int a;
    public final c6d b;

    public g6d(int i, c6d c6dVar) {
        this.a = i;
        this.b = c6dVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((g6d) obj).a);
    }
}
