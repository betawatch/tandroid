// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i5f implements Comparable {
    public final int a;
    public final e5f b;

    public i5f(int i, e5f e5fVar) {
        this.a = i;
        this.b = e5fVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((i5f) obj).a);
    }
}
