// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class i5d implements Comparable {
    public final int a;
    public final e5d b;

    public i5d(int i, e5d e5dVar) {
        this.a = i;
        this.b = e5dVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((i5d) obj).a);
    }
}
