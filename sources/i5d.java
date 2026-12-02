// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
